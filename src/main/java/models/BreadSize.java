package models;

import java.math.BigDecimal;

public enum BreadSize{
    FOUR(4),
    EIGHT(8),
    TWELVE(12);

    private BigDecimal price;
    private int size;

    BreadSize(int size) {
        this.size = size;
        this.price = switch (this.size){
            case 4 ->  new BigDecimal("5.50");
            case 8 ->  new BigDecimal("7.00");
            case 12 ->  new BigDecimal("8.50");
            default -> throw new IllegalStateException("Unexpected value: " + this.size);
        };
    }
    public BigDecimal getPrice() {
        return this.price;
    }
    public int getSize(){
        return this.size;
    }
}
