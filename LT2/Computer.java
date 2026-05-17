package Ss12Rikke;

public class Computer extends Asset {
    private int ram;
    private String cpu;

    public Computer(String assetCode, String name, double purchasePrice, int ram, String cpu) {
        super(assetCode,name,purchasePrice);
        this.ram =ram;
        this.cpu = cpu;
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public String getCpu() {
        return cpu;
    }

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    @Override
    public double getMarketValue() {
        return getPurchasePrice()*0.8;
    }
    public String toString() {
        return super.toString() + String.format("RAM:"+ram+"CPU"+cpu);
    }

}
