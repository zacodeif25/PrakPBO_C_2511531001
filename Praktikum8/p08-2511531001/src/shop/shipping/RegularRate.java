package shop.shipping;

public class RegularRate implements ShippingRate {
    private final long ratePerKg;

    public RegularRate(long ratePerKg) {
        this.ratePerKg = ratePerKg;
    }

    @Override
    public long costFor(int grams) {
        long kg = (grams + 999) / 1000;   // samakan dengan rumus lama milikmu
        return kg * ratePerKg;
    }
}