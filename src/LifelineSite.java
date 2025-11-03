public class LifelineSite extends Site{

    private double _units = 2.0;
    private double _rate = 0.5;

    public double getBillableAmount(){
        double base = _units * _rate;
        double tax = base * Site.TaxRate;
        return base + tax;
    }
}
