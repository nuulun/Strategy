class Duck {
    private FlyBehavior flyBehavior;

    public Duck(FlyBehavior fb) {
        this.flyBehavior = fb;
    }
    public void performFly() { flyBehavior.fly(); }

    public void setFlyBehavior(FlyBehavior fb) {
        this.flyBehavior = fb;
    }
}