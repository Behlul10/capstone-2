package models.enums;

import java.math.BigDecimal;

public enum BreadSize{
    FOUR(4),
    EIGHT(8),
    TWELVE(12);

    private BigDecimal price;
    private int size;
    private int multiplier;

    BreadSize(int size) {
        this.size = size;
        switch (this.size){
            case 4 ->  {
                this.price = new BigDecimal("5.50");
                this.multiplier = 1;
            }
            case 8 ->  {
                this.multiplier = 2;
                this.price = new BigDecimal("7.00");
            }
            case 12 ->  {
                this.multiplier = 3;
                this.price = new BigDecimal("8.50");
            }
            default -> throw new IllegalStateException("Unexpected value: " + this.size);
        };
    }
    public BigDecimal getPrice() {
        return this.price;
    }
    public int getSize(){
        return this.size;
    }
    public int getMultiplier() {return this.multiplier;}
}
