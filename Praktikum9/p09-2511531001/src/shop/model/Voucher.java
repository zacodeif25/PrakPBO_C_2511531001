package shop.model;

public class Voucher {
    private final String code;
    private final int percent;
    private final long minimumPurchase;
    private final String description;

    private Voucher (Builder b){
        this.code = b.code;
        this.percent = b.percent;
        this. minimumPurchase = b.minimumPurchase;
        this.description = b.description;
    }

    public String getCode() {return code;}
    public int getpercent() { return percent;}
    public long getMinimumPurchase() { return minimumPurchase;};
    public String getDescription() { return description;}

    public static class Builder {
        private final String code; //wajib
        private final int percent; //wajib
        private long minimumPurchase = 0; //pilihan (nilai awal = 0)
        private String description = ""; //pilihan (nilai awal "")

        public Builder (String code, int percent) {
            this.code = code;
            this.percent = percent;
        }

        public Builder minimumPurchase(long minimumPurchase) {
            this.minimumPurchase = minimumPurchase;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Voucher build(){
            if (code == null || code.isBlank()){
                throw new IllegalStateException("Kode voucher wajib diisi");
            }

            if(percent < 1 || percent > 50){
                throw new IllegalStateException("Persantase diskon harus antara 1 sampai 50");
            }

            if (minimumPurchase < 0){
                throw new IllegalStateException("Minimum pembelian tidak boleh negatif");
            }

            return new Voucher(this);
        }
    }
}