public class Cartas {
   private String simbolo;
   private String palo;
   private int valor;

    public Cartas(String simbolo, String palo, int valor) {
        this.simbolo = simbolo;
        this.palo = palo;
        this.valor = valor;
    }


   public String getSimbolo() {
    return simbolo;
   }
   public String getPalo() {
    return palo;
   }
   public void setSimbolo(String simbolo) {
    this.simbolo = simbolo;
}
   public void setPalo(String palo) {
    this.palo = palo;
   }
   public void setValor(int valor) {
    this.valor = valor;
   }
   public int getValor() {
    return valor;
   }


   @Override
   public String toString() {
    return "Cartas [simbolo=" + simbolo + ", palo=" + palo + ", valor=" + valor + "]";
   }

   
}
