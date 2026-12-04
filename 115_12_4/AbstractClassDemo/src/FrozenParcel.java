public class FrozenParcel extends Parcel{

    private int extraFee;

    public FrozenParcel(String name, int weight) {
        super(name, weight);
    }
    @Override
    protected int ratePerKg() {
        return 30;
    }

    @Override
    public int fee() {
        return super.fee() + extraFee;
    }
}
