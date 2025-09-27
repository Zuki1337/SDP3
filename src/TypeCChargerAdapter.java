public class TypeCChargerAdapter implements PhoneCharger {
    private TypeCCharger typeCCharger;

    public TypeCChargerAdapter(TypeCCharger typeCCharger) {
        this.typeCCharger = typeCCharger;
    }

    @Override
    public void chargePhone() {
        typeCCharger.useTypeC();
    }
}
