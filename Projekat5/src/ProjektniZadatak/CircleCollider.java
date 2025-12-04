package ProjektniZadatak;

public class CircleCollider {
	

private int precnik;
private int poluprecnik;

public int getPrecnik() {
			return precnik;
		}
public void setPrecnik(int precnik) {
			this.precnik = precnik;
		}
public int getPoluprecnik() {
			return poluprecnik;
		}
public void setPoluprecnik(int poluprecnik) {
			this.poluprecnik = poluprecnik;
		}
public CircleCollider(int precnik, int poluprecnik) {
			super();
			this.precnik = precnik;
			this.poluprecnik = poluprecnik;

if (poluprecnik > 0) {
		    System.out.println("IllegalArgumentException");
		}
		}
		}



