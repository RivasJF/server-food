package dev.rivasjf.food.server.Exeptions;

public class NotFoundException extends RuntimeException {

    public NotFoundException (String mgs) {
        super(mgs);
    }
}