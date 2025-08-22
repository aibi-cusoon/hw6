public class Boss extends GameEntity {
    private Weapon weapon;


    public Boss(int health, int damage, WeaponType weaponType){
            super(health, damage);
            this.weapon = new Weapon(weaponType, weaponType.name());
        }

    public Weapon getWeapon() {
        return weapon;
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;

    }
    public String info (){
        return "Health: " + this.health + " Damage: " + this.damage + " Weapon: " + weapon.getType() + "(" + weapon.getName() + ")";

    }

}

