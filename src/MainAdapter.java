public class MainAdapter {
    public static void main(String[] args) {
        TypeCCharger typeC = new TypeCCharger();
        PhoneCharger typeCAdapter = new TypeCChargerAdapter(typeC);
        typeCAdapter.chargePhone();

        LightningCharger lightning = new LightningCharger();
        PhoneCharger lightningAdapter = new LightningChargerAdapter(lightning);
        lightningAdapter.chargePhone();
    }
}