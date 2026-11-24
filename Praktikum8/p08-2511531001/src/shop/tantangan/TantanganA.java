package shop.tantangan;

import shop.discount.NoDiscount;
import shop.model.*;
import shop.service.Bill;
import shop.service.OrderCalculator;
import shop.shipping.RegularRate;
import shop.shipping.SameDayRate;
import shop.util.Rupiah;
import tools.NimParams;

public class TantanganA {
    public static void main(String[] args) {
        PhysicalProduct rendang = new PhysicalProduct("RDG", "Rendang Kemasan 500g", 120_000, 500);
        Order order = new Order("ORD-A1", new Address("Tes", "Padang")).add(rendang, 9); // 4,5 kg

        Bill regular = new OrderCalculator(new RegularRate(NimParams.ratePerKg()))
                .calculate(order, new NoDiscount());
        Bill sameDay = new OrderCalculator(new SameDayRate())
                .calculate(order, new NoDiscount());

        System.out.println("Ongkir reguler : " + Rupiah.format(regular.shipping()));
        System.out.println("Ongkir same day: " + Rupiah.format(sameDay.shipping()));
    }
}