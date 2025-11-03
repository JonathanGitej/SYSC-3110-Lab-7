public class ResidentialSite extends Site {

    private double _units = 2.0;
    private double _rate = 0.5;

    public double getBillableAmount(){
        double base = _units * _rate * 0.5;
        double tax = base * Site.TaxRate * 0.2;
        return base + tax;
    }
}
