package domini.estructuraArbre;

import domini.Jugador;
import domini.estructuraSequencia.NodeSE;

public class NodeArbre implements Cloneable{
    public Comparable info;
    public NodeArbre esq, dret;

    public NodeArbre(Comparable info) {
        this.info = info;
        this.esq = null;
        this.dret = null;
    }

    // Genera una seqüència enllaçada amb tots els jugadors que tenen personatges del joc indicat
    public NodeSE buscarTotsPerJocRec(String joc, NodeSE seq) {
        if( this.info == null || !(this.info instanceof Jugador))
            return null;
        if (dret != null) seq = dret.buscarTotsPerJocRec(joc, seq);

        if (((Jugador)info).getPersonatges().teJoc(joc)) {
            seq = new NodeSE(info, seq);
        }
        if (esq != null) seq = esq.buscarTotsPerJocRec(joc, seq);
        return seq;
    }

    // Cerca recursiva d’un jugador pel seu nom
    public Comparable buscar(String nom) {
        int cmp = info.compareTo(nom);
        if (cmp == 0) return info;
        if (cmp > 0 && esq != null) return esq.buscar(nom);
        if (cmp < 0 && dret != null) return dret.buscar(nom);
        return null;
    }

    public void inserirRecursive(Comparable element) {
        int num = element.compareTo(this.info);

        if(num == 0)
            throw new RuntimeException("L'element ja existeix");

        else if(num < 0)
            if(this.esq == null)
                this.esq = new NodeArbre(element);
            else
                this.esq.inserirRecursive(element);
        else
        if(this.dret == null)
            this.dret = new NodeArbre(element);
        else
            this.dret.inserirRecursive(element);
    }

    public boolean membreRecursive(Comparable element) {
        int num = element.compareTo(this.info);

        if(num == 0)
            return true;
        if(num < 0) {
            if (this.esq == null) return false;
            return this.esq.membreRecursive(element);
        }else {
            if (this.dret == null) return false;
            return this.dret.membreRecursive(element);
        }
    }


    public Comparable esborrarMinim(NodeArbre node) {
        if( node.esq == null) return node.info;
        //Elimina l'element més petit i el retorna
        while(node.esq.esq != null)
            node = node.esq;

        Comparable resultat = node.esq.info;

        node.esq = node.esq.dret;

        return resultat;
    }

    public NodeArbre esborrarRecursive(Comparable element) throws Exception {
        int num = element.compareTo(this.info);

        if(num == 0) {
            if(this.esq == null && this.dret == null ) return null;
            if(this.esq == null) return this.dret;
            if(this.dret == null) return this.esq;

            Comparable substitut;
            if(this.dret.esq == null) {
                substitut = this.dret.info;
                this.dret = this.dret.dret;
            } else
                substitut = esborrarMinim(this.dret);
            this.info = substitut;
            return this;
        }
        else if(num < 0) {
            if(this.esq == null)
                throw new RuntimeException("L'element no es troba a l'arbre");
            this.esq = this.esq.esborrarRecursive(element);
        }
        else {
            if(this.dret == null)
                throw new RuntimeException("L'element no es troba a l'arbre");
            this.dret = this.dret.esborrarRecursive(element);
        }
        return this;
    }


    public int cardinalitatRecursive() {
        int resultat = 1;
        if(this.esq != null)
            resultat += this.esq.cardinalitatRecursive();
        if(this.dret != null)
            resultat += this.dret.cardinalitatRecursive();
        return resultat;
    }

    @SuppressWarnings("unchecked")
    public NodeArbre clone() throws CloneNotSupportedException {
        NodeArbre clon = (NodeArbre)super.clone();
        if(clon.esq != null)
            clon.esq = clon.esq.clone();
        if(clon.dret != null)
            clon.dret = clon.dret.clone();
        return clon;
    }

    @Override
    public String toString(){
        String aux = "";
        if(this.esq != null) aux += this.esq.toString();    //petit
        aux += this.info.toString() + ",";                  //actual
        if(this.dret != null) aux += this.dret.toString();  //gran
        return aux;
    }
}
