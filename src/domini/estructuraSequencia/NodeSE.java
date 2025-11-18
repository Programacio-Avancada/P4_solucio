package domini.estructuraSequencia;

public class NodeSE {
    public Comparable info;
    public NodeSE seg;
    public NodeSE(Comparable info, NodeSE seg) {
        this.info = info;
        this.seg = seg;
    }
    // pots afegir mètodes que t'ajudin a resoldre els exercicis


    @Override
    public String toString() {
        String aux = " - " + this.info.toString() + "\n";
        if(this.seg != null)
            aux +=  this.seg.toString();
        return  aux;
    }
}
