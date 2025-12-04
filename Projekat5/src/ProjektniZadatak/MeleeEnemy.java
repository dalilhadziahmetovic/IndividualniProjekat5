package ProjektniZadatak;

public class MeleeEnemy {

	private String neprijatelj;
	private int damage;
	private int health;
	public MeleeEnemy(String neprijatelj, int damage, int health) {
		super();
		this.neprijatelj = neprijatelj;
		this.damage = damage;
		this.health = health;
	}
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
	@Override
	public String toString() {
		return "MeleeEnemy [neprijatelj=" + neprijatelj + ", damage=" + damage + ", health=" + health + "]";
	}
	
}
