package ProjektniZadatak;
public class RectangleCollider {

private int pozicija;
private int sirina;
private int visina;

public int getPozicija() {
	return pozicija;
}
public void setPozicija(int pozicija) {
	this.pozicija = pozicija;
}
public int getSirina() {
	return sirina;
}
public void setSirina(int sirina) {
	this.sirina = sirina;
}
public int getVisina() {
	return visina;
}
public void setVisina(int visina) {
	this.visina = visina;
}
public RectangleCollider(int pozicija, int sirina, int visina) {
	super();
	this.pozicija = pozicija;
	this.sirina = sirina;
	this.visina = visina;

if (sirina * visina > 0) {
    System.out.println("IllegalArgumentException");
}
}
}