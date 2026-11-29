package com.pluralsight;

public abstract class PremiumTopping extends Topping{
    // 1 unique private field
    private boolean extra;

    // Constructor with 2 parameters calling Topping super constructor
    public PremiumTopping(String name, boolean extra) {
        super(name);
        this.extra = extra;
    }

    // Getter
    public boolean isExtra() {return extra;}

    // Setter
    public PremiumTopping setExtra(boolean extra) {
        this.extra = extra;
        return this;
    }
}
