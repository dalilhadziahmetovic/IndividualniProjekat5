package ProjektniZadatak;

public class Enemy {

		private String neprijatelj;
		private int damage;
		private int health;

public String getNeprijatelj() {
			return neprijatelj;
		}
public void setNeprijatelj(String neprijatelj) {
			this.neprijatelj = neprijatelj;
		}
public int getDamage() {
			return damage;
		}
public void setDamage(int damage) {
			this.damage = damage;
		}
public int getHealth() {
			return health;
		}
public void setHealth(int health) {
			this.health = health;
		}
public Enemy(String neprijatelj, int damage, int health) {
			super();
			this.neprijatelj = neprijatelj;
			this.damage = damage;
			this.health = health;

if (health < 0 || health > 100) {
		    System.out.println("Upozorenje : Health mora biti izmedju 0 i 100.");
		}
if (damage < 0 || damage > 100) {
		    System.out.println("Upozorenje : Damage mora biti izmedju 0 i 100.");
		    

if (neprijatelj == null || neprijatelj.trim().length() == 0) {
		     System.out.println("IllegalArgumentException");

}
}
}
}
