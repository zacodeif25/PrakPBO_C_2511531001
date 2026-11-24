package shop.discount;

public class GoldMemberDiscount implements DiscountStrategy{
    private final int persent;

    @Override
    public long discountFor(long subtotal) {
        return subtotal * persent / 100;
    }

    public GoldMemberDiscount(int persent){
        this.persent = persent;
    }

}
