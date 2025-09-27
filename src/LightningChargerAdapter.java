public class LightningChargerAdapter implements PhoneCharger {
    private LightningCharger lightningCharger;

    public LightningChargerAdapter(LightningCharger lightningCharger) {
        this.lightningCharger = lightningCharger;
    }

    @Override
    public void chargePhone() {
        lightningCharger.useLightning();
    }
}