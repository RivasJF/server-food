package dev.rivasjf.food.server.Debts.service;

import dev.rivasjf.food.server.Debts.dto.*;
import dev.rivasjf.food.server.Debts.entity.Debt;
import dev.rivasjf.food.server.Debts.entity.Debtor;
import dev.rivasjf.food.server.Debts.entity.DebtsStatus;
import dev.rivasjf.food.server.Debts.mapper.mapper;
import dev.rivasjf.food.server.Debts.repository.DebtRepository;
import dev.rivasjf.food.server.Debts.repository.DebtorRepository;
import dev.rivasjf.food.server.Exeptions.NotFoundException;
import dev.rivasjf.food.server.Sales.dto.SaleCreateDto;
import dev.rivasjf.food.server.Sales.dto.SaleResponseDto;
import dev.rivasjf.food.server.Sales.entity.Sale;
import dev.rivasjf.food.server.Sales.repository.SaleRepository;
import dev.rivasjf.food.server.Sales.service.SaleService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DebtService implements IDebtService{

    private final SaleService saleService;
    private final DebtorRepository debtorRepository;
    private final DebtRepository debtRepository;
    private final SaleRepository saleRepository;

    public DebtService (SaleService saleService, DebtorRepository debtorRepository, DebtRepository debtRepository, SaleRepository saleRepository) {
        this.debtorRepository = debtorRepository;
        this.debtRepository = debtRepository;
        this.saleService = saleService;
        this.saleRepository = saleRepository;
    }

    @Override
    public DebtDataResponseDto createDebt(DebtCreateDto debtCreateDto) {
        //mapper debtCreate Dto to SaleCreateDto

        SaleCreateDto saleCreateDto = SaleCreateDto.builder()
                .products(debtCreateDto.products())
                .discount(debtCreateDto.discount())
                .build();
        //create sale
        SaleResponseDto saleResponseDto = saleService.createSale(saleCreateDto);

        //get data from SaleCreateDto
        Sale sale = saleRepository.getReferenceById(saleResponseDto.id());

        //create debtor || get a debtor by name
        Debtor debtor = debtorRepository.getByName(debtCreateDto.nameDebtor());

        if (debtor == null) {
            debtor = Debtor.builder()
                    .name(debtCreateDto.nameDebtor())
                    .active(true)
                    .build();
        }else {
            debtor.setActive(true);
            debtorRepository.save(debtor);
        }
        debtor = debtorRepository.save(debtor);

        BigDecimal amount = sale.getTotal().subtract(debtCreateDto.amountPaid());
        DebtsStatus status;
        if (amount.compareTo(sale.getTotal()) < 0) {
            status = DebtsStatus.PARTIAL;
        }else {
            status = DebtsStatus.PENDING;
        }
        //create debt
        Debt debt = debtRepository.save(Debt.builder()
                .amount(amount)
                .status(status)
                .date(LocalDate.now())
                .debtor(debtor)
                .sale(sale)
                .build());


        DebtDataResponseDto debtDataResponseDto = DebtDataResponseDto.builder()
                .sale(saleResponseDto)
                .debtor(mapper.toDto(debtor))
                .debt(mapper.toDto(debt))
                .build();
        return debtDataResponseDto;
    }

    @Override
    public List<DebtorResponseDto> getAllDebtors() {
        return debtorRepository.findAll().stream()
                .map(mapper::toDto)
                .toList();
    }

    @Override
    public DebtTotalResponseDto getTotalDebts() {
        List<Debtor> activeDebtors = debtorRepository.findAllActive();

        List<DebtsStatus> statuses = List.of(DebtsStatus.PENDING, DebtsStatus.PARTIAL);

        List<Debt> allDebts = debtRepository.findByDebtorInAndStatusIn(activeDebtors, statuses);

        Map<Long, List<Debt>> debtsByDebtorId = allDebts.stream()
                .collect(Collectors.groupingBy(debt -> debt.getDebtor().getId()));

        List<DebtorAmountResponseDto> debtors = activeDebtors.stream()
                .map(debtor -> {
                    List<Debt> debts = debtsByDebtorId.get(debtor.getId());
                    BigDecimal amount = debts.stream()
                            .map(Debt::getAmount)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);
                    return DebtorAmountResponseDto.builder()
                            .id(debtor.getId())
                            .name(debtor.getName())
                            .active(debtor.getActive())
                            .amount(amount)
                            .build();
                })
                .collect(Collectors.toList());

        BigDecimal totalDebts = allDebts.stream()
                .map(Debt::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return DebtTotalResponseDto.builder()
                .debtors(debtors)
                .total(totalDebts)
                .build();
    }

    @Override
    public List<DebtorWithDebtsResponseDto> getAllActiveDebtorsWithPendingOrPartialDebts() {
        List<Debtor> activeDebtors = debtorRepository.findAllActive();
        List<DebtsStatus> statuses = List.of(DebtsStatus.PENDING, DebtsStatus.PARTIAL);

        // Optimize by fetching all relevant debts in one query if possible, or iterate.
        // Given the previous implementation was N+1, let's try to improve it or keep it simple if volume is low.
        // However, to be safe and efficient, let's fetch debts for these debtors.
        
        List<Debt> allDebts = debtRepository.findByDebtorInAndStatusIn(activeDebtors, statuses);

        Map<Long, List<Debt>> debtsByDebtorId = allDebts.stream()
                .collect(Collectors.groupingBy(debt -> debt.getDebtor().getId()));

        return activeDebtors.stream()
                .filter(debtor -> debtsByDebtorId.containsKey(debtor.getId()))
                .map(debtor -> {
                    List<Debt> debts = debtsByDebtorId.get(debtor.getId());
                    List<DebtResponseDto> debtDtos = debts.stream()
                            .map(mapper::toDto)
                            .collect(Collectors.toList());

                    return DebtorWithDebtsResponseDto.builder()
                            .id(debtor.getId())
                            .name(debtor.getName())
                            .active(debtor.getActive())
                            .debts(debtDtos)
                            .build();
                })
                .collect(Collectors.toList());
    }

    @Override
    public DebtorWithDebtsResponseDto getDebtorWithDebts(Long debtorId) {
        Debtor debtor = debtorRepository.findById(debtorId)
                .orElseThrow(() -> new NotFoundException("Debtor not found"));
        List<DebtsStatus> statuses = List.of(DebtsStatus.PENDING, DebtsStatus.PARTIAL);

        List<Debt> allDebts = debtRepository.findByDebtorIdAndStatusInOrderByDateAsc(debtor.getId(), statuses);

        return  DebtorWithDebtsResponseDto.builder()
                .id(debtor.getId())
                .name(debtor.getName())
                .active(debtor.getActive())
                .debts(allDebts.stream()
                        .map(mapper::toDto)
                        .toList())
                .build();
    }

    @Override
    public DebtorWithDebtsResponseDto paidDebts(DebtsPayCreateDto debtsPayCreateDto) {
        Debtor debtor = debtorRepository.findById(debtsPayCreateDto.debtorId())
                .orElseThrow(() -> new NotFoundException("Debtor not found"));
        List<DebtsStatus> statuses = List.of(DebtsStatus.PENDING, DebtsStatus.PARTIAL);

        List<Debt> allDebts = debtRepository.findByDebtorIdAndStatusInOrderByDateAsc(debtor.getId(), statuses);

        BigDecimal amountPay = debtsPayCreateDto.amount();

        for ( Debt debt: allDebts){
            if (amountPay.compareTo(debt.getAmount()) >= 0) {
                amountPay = amountPay.subtract(debt.getAmount());
                debt.setStatus(DebtsStatus.PAID);
                debtRepository.save(debt);
            } else {
                debt.setAmount(debt.getAmount().subtract(amountPay));
                debt.setStatus(DebtsStatus.PARTIAL);
                debtRepository.save(debt);
                break;
            }
        }

        List<DebtResponseDto> remainingDebts = allDebts.stream()
                .filter(debt -> debt.getStatus() != DebtsStatus.PAID)
                .map(mapper::toDto)
                .toList();

        if (remainingDebts.isEmpty()) {
            debtor.setActive(false);
            debtor = debtorRepository.save(debtor);
        }

        return DebtorWithDebtsResponseDto.builder()
                .id(debtor.getId())
                .name(debtor.getName())
                .active(debtor.getActive())
                .debts(remainingDebts)
                .build();
    }
}