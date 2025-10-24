package gestion;

public abstract class Employe {
	protected String nom;
	protected String prenom;

	public Employe(String nom, String prenom) {
		this.nom = nom;
		this.prenom = prenom;
	}

	protected abstract double calculerSalaire();

	@Override
	public String toString() {
		return nom + " " + prenom + " → Salaire = " + String.format("%.2f", calculerSalaire()) + "€";

	}

}
