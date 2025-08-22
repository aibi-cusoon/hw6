public class HW_6 {
    public static void main(String[] args) {
        Boss boss = new Boss(700, 50, WeaponType.SWORD);
        System.out.println(boss.info());


        Boss skeleton1 = new Skeleton(650, 45, WeaponType.BOW, 100);
        System.out.println(skeleton1.info());

        Boss skeleton2 = new Skeleton(500, 50, WeaponType.BOW, 30);
        System.out.println(skeleton2.info());


    }
}
