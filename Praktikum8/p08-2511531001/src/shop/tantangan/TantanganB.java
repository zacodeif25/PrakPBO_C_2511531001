package shop.tantangan;

import java.util.List;
import shop.model.*;
import shop.notify.SmsChannel;
import shop.notify.WhatsAppChannel;
import shop.service.Notifier;

public class TantanganB {
    public static void main(String[] args) {
        Order order = new Order("ORD-B1", new Address("Tes", "Padang"));
        Notifier notifier = new Notifier(List.of(new SmsChannel(), new WhatsAppChannel()));
        notifier.notifyPaid(order, 85_000);
    }
}