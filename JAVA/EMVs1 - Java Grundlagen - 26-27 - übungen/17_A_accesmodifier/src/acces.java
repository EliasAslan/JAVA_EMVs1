public class acces {

    private int health = 20;
    private int strength;
    private int damage = 2;

    public void takeDamage() {
        health = health - damage;
    }
    public void showHealth(){
        System.out.println(health);
    }



}
