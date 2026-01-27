package dev.rivasjf.food.server.Debts.service;

import dev.rivasjf.food.server.Debts.dto.DebtCreateDto;
import dev.rivasjf.food.server.Debts.dto.DebtDataResponseDto;
import dev.rivasjf.food.server.Debts.dto.DebtorResponseDto;
import dev.rivasjf.food.server.Debts.entity.Debt;
import dev.rivasjf.food.server.Debts.entity.Debtor;
import dev.rivasjf.food.server.Debts.entity.DebtsStatus;
import dev.rivasjf.food.server.Debts.mapper.mapper;
import dev.rivasjf.food.server.Debts.repository.DebtRepository;
import dev.rivasjf.food.server.Debts.repository.DebtorRepository;
import dev.rivasjf.food.server.Sales.dto.SaleCreateDto;
import dev.rivasjf.food.server.Sales.dto.SaleResponseDto;
import dev.rivasjf.food.server.Sales.entity.Sale;
import dev.rivasjf.food.server.Sales.repository.SaleRepository;
import dev.rivasjf.food.server.Sales.service.SaleService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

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
    public DebtorResponseDto getAllDebtors() {
        return null;
    }
}
