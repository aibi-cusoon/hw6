public class Skeleton extends Boss {
    private int arrow;

    public Skeleton(int health, int damage, WeaponType weaponType, int arrow) {
        super(health, damage, weaponType);
        this.arrow = arrow;

    }

    public int getArrow() {
        return arrow;
    }

    public void setArrow(int arrow) {
        this.arrow = arrow;
    }

    public String info() {
        return super.info() + " Arrows left: " + this.arrow;

    }
}
