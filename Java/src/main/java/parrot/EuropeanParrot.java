package parrot;

public class EuropeanParrot extends Parrot {
    public EuropeanParrot() {
        // Pasa valores neutros al constructor padre
        super(ParrotTypeEnum.EUROPEAN, 0, 0, false);
    }

    @Override
    public double getSpeed() {
        return getBaseSpeed();
    }

    @Override
    public String getCry() {
        return "Sqoork!";
    }
}
