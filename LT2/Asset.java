package Ss12Rikke;

public abstract class Asset {
    private String assetCode;
    private String name;
    private double purchasePrice;

    public Asset() {
    }

    public Asset(String assetCode, String name, double purchasePrice) {
        this.assetCode = assetCode;
        this.name = name;
        this.purchasePrice = purchasePrice;
    }

    public String getAssetCode() {

        return assetCode;
    }

    public void setAssetCode(String assetCode) {

        this.assetCode = assetCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {

        this.name = name;
    }

    public double getPurchasePrice() {

        return purchasePrice;
    }

    public void setPurchasePrice(double purchasePrice) {

        this.purchasePrice = purchasePrice;
    }

    public abstract double getMarketValue();

    public String toString() {
        return String.format("Mã: %s | Tên: %s |Giá mua: %.0f |Giá hiện tại: %.0f",assetCode,name,purchasePrice,getMarketValue());
    }
}
