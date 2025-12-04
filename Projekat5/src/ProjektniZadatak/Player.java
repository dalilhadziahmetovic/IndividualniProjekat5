package ProjektniZadatak;

public class Player {

private String ime;
private int health;
		
public String getIme() {
			return ime;
		}
public void setIme(String ime) {
			this.ime = ime;
		}
public int getHealth() {
			return health;
		}
public void setHealth(int health) {
			this.health = health;
		}
public Player(String ime, int health) {
			super();
			this.ime = ime;
			this.health = health;
		
if (health < 0 || health > 100) {
		    System.out.println("Upozorenje : Health mora biti izmedju 0 i 100.");
		}

if (ime == null || ime.trim().length() == 0) {
	         System.out.println("IllegalArgumentException");

	}
	}
	}
