package shop.model;
import java.util.regex.Pattern;


/** Pelanggan. Versi awal: dibuat dengan constructor lima parameter. */
public class Customer {
    private final String name;
    private final String phone;
    private final String email;
    private final String address;
    private final String memberLevel;

    private Customer(Builder b) {
        this.name = b.name;
        this.phone = b.phone;
        this.email = b.email;
        this.address = b.address;
        this.memberLevel = b.memberLevel;
    }

    public static class Builder {
        private final String name; // wajib
        private final String phone; // wajib
        private String email = ""; //pilihan
        private String address = ""; // pilihan
        private String memberLevel= "REGULAR"; // pilihan

        public Builder(String name, String phone) {
            this.name = name;
            this.phone = phone;
        }

        public Builder email (String email) {
            this.email = email;
            return this;
        }

        public Builder address (String address) {
            this.address = address;
            return this;
        }

        public Builder memberLevel (String memberLevel) {
            this.memberLevel = memberLevel;
            return this;
        }

        public Customer build() {
        final Pattern HP_PATTERN = Pattern.compile("^08\\d{8,11}$");
            if (name.isEmpty()) {
                throw new IllegalStateException("Nama pelanggan wajib diisi");
            }
            if (!HP_PATTERN.matcher(phone).matches()) {
                throw new IllegalStateException("Nomor HP harus diawali 08");
            }
            return new Customer(this);
        }
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    public String getMemberLevel() {
        return memberLevel;
    }

}
