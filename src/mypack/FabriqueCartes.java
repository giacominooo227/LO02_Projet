package mypack;
import java.util.*;

public class JeuCartes {
	
	// attributs d'un jeu de cartes
	private LinkedList<Carte> tasCartes;
	public static final int nbrCartes = Valeur.values().length * Couleur.values().length; // 8 x 4 = 32 cartes
	
	// constructeur du jeu de cartes
	public JeuCartes(){
		// instancie le jeu de cartes 
		this.tasCartes = new LinkedList<>(); 
		Valeur[] v=Valeur.values(); // ici values renvoie un tableau de Valeur
		Couleur[] c=Couleur.values(); // ici values renvoie un tableau de Couleur
		for(int i=0 ; i < v.length; i++){
			for(int j=0 ; j < c.length ; j++){
				Carte carte = new Carte(v[i] , c[j] );
				// on ajoute cette carte au tas de cartes
				this.tasCartes.add(carte);
			}
		}
	}
	
	// retire la premiére carte du tas de cartes (la carte du dessus)
	public Carte distribuerUneCarte(){ 
		Carte c;
		c = this.tasCartes.get(0);
		this.tasCartes.remove(0);
	return c;
		
	}
	
	// Mélange de toutes les cartes. Très simple ....Appel de shuffle de la classe Collections (à différencier de l'interface Collection)
	public void melanger(){
		Collections.shuffle(tasCartes);
	}
	
	
	// le tas de cartes est-il vide?
	public boolean estVide() {
		boolean toReturn = false;
		if (this.tasCartes.size() == 0) {
			toReturn = true;
		}
		return toReturn;
	}
	
	public String toString(){
		return tasCartes.toString();
	}
	
	public LinkedList<Carte> getTasCartes(){
		return tasCartes;
	}
}
