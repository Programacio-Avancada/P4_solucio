package domini.estructuraSequencia;

import domini.Personatge;

public class SecuenciaEnllacada {
    private NodeSE primer;

    public SecuenciaEnllacada() {
        primer = null;
    }

    public void afegir(Comparable p) {
        if (primer == null || primer.info.compareTo(p) > 0) {
            primer = new NodeSE(p, primer);
            return;
        }
        if (primer.info.compareTo(p) == 0) {
            throw new RuntimeException("Ja existeix aquest personatge");
        }

        NodeSE aux = primer;
        while (aux.seg != null && aux.seg.info.compareTo(p) < 0) {
            aux = aux.seg;
        }
        if (aux.seg != null && aux.seg.info.compareTo(p) == 0)
            throw new RuntimeException("Ja existeix aquest personatge");

        aux.seg = new NodeSE(p, aux.seg);
    }

    public boolean teJoc(String joc) {
        NodeSE aux = primer;
        while (aux != null) {
            if (aux.info instanceof Personatge &&
                    ((Personatge)aux.info).getJoc().equalsIgnoreCase(joc))
                return true;
            aux = aux.seg;
        }
        return false;
    }

    @Override
    public String toString() {
        return totsToStringRec(primer);
    }

    private String totsToStringRec(NodeSE node) {
        if (node == null) return "";
        return totsToStringRec(node.seg) + node.info.toString() + "\n";
    }
}

