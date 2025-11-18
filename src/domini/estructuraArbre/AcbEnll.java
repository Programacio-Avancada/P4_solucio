package domini.estructuraArbre;

import domini.estructuraSequencia.NodeSE;

public class AcbEnll implements Acb {
    private NodeArbre arrel;
    public AcbEnll() {
        arrel = null;
    }
    public AcbEnll(NodeArbre arrel){
        this.arrel = arrel;
    }

    @Override
    public void Inserir(Comparable element) throws Exception {
        if(element == null)
            throw new IllegalArgumentException("El paràmetre és nul");
        if(this.arrel == null)
            this.arrel = new NodeArbre(element);
        else
            this.arrel.inserirRecursive(element);
    }

    @Override
    public void Esborrar(Comparable element) throws Exception {
        if(element == null)
            throw new IllegalArgumentException("El paràmetre és nul");

        if(this.arrel == null)
            throw new RuntimeException("L'arbre és buit");

        this.arrel = this.arrel.esborrarRecursive(element);
    }

    @Override
    public boolean Membre(Comparable element) {
        if(element == null || this.arrel == null)
            return false;
        return this.arrel.membreRecursive(element);
    }

    @Override
    public Comparable Arrel() throws Exception {
        if(this.arrel == null)
            throw new RuntimeException("L'arbre és buit");
        return this.arrel.info;
    }

    @Override
    public Acb FillEsquerre() throws Exception {
        if(this.arrel == null)
            throw new RuntimeException("L'arbre és buit");
        if(this.arrel.esq == null)
            return new AcbEnll();
        return new AcbEnll(this.arrel.esq.clone());
    }

    @Override
    public Acb FillDret() throws Exception {
        if(this.arrel == null)
            throw new RuntimeException("L'arbre és buit");
        if(this.arrel.dret == null)
            return new AcbEnll();
        return new AcbEnll(this.arrel.dret.clone());
    }

    @Override
    public boolean ArbreBuit()  {
        return this.arrel == null;
    }

    @Override
    public void Buidar() {
        this.arrel = null;
    }

    // --- mètode implementat pels testos ---

    @Override
    public String toString() {
        if( this.arrel == null) return "";
        return this.arrel.toString();
    }

    public int cardinalitat() {
        int resultat = 0;
        if(this.arrel != null)
            resultat = this.arrel.cardinalitatRecursive();
        return resultat;
    }

    // --- Mètodes específics de la temàtica ---
    public Comparable buscarPerNom(String nom) {
        if (arrel == null) return null;
        return arrel.buscar(nom);
    }

    public NodeSE buscarTotsPerJoc(String joc) {
        if (arrel == null) return null;
        return arrel.buscarTotsPerJocRec(joc, null);
    }


}