public class Chambre {
    private int numero;
    private String type;
    private int prixNuit;
    boolean dispo;

    public Chambre(int numero, String type, int prixNuit) {
        dispo = true;
        this.numero = numero;
        this.type = type;
        this.prixNuit = prixNuit;
    }

    public int Chambres(int numero) {

        if (numero >= 101 && numero <= 110) {
            this.prixNuit = 80;
        } else if (numero >= 201 && numero <= 210) {
            this.prixNuit = 120;
        } else if (numero >= 301 && numero <= 305) {
            this.prixNuit = 250;
        } else {
            this.prixNuit = 0;
        }

        return prixNuit;

    }

    public int calculerPrix(int nbNuits, int prixNuit, int indice) {

        int prixBase = Chambres(numero);

        indice = (int) (Math.random() * 6) + 1;

        double multiplicateur = 1.0;

        switch (indice) {
            case 1:
                multiplicateur = 0.70;
                break;
            case 2:
                multiplicateur = 0.85;
                break;
            case 3:
                multiplicateur = 1.00;
                break;
            case 4:
                multiplicateur = 1.20;
                break;
            case 5:
                multiplicateur = 1.40;
                break;
            case 6:
                multiplicateur = 1.60;
                break;
            default:
                return -1;
        }

        return (int) (prixBase * multiplicateur * nbNuits);

    }

    public boolean reserver() {
        dispo = false;
        return dispo;
    }

    public boolean liberer() {
        dispo = true;
        return dispo;
    }

    public int getNumero() {
        return this.numero;
    }

    public String getType() {
        return this.type;
    }

    public int getPrix() {
        return prixNuit;
    }

    public boolean getDispo() {
        return dispo;
    }

    public void afficherInfos(int numero, String type, boolean dispo, int prixNuit) {
        System.out.println(" VOici les infos de la chambre: " + numero + " , " + type
                + " , " + dispo + " , " + prixNuit);
    }



}
