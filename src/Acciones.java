public class Acciones {

private Cartas[]baraja = new Cartas[52];

     Cartas[] InicializarBaraja(){
        int cont = 0;
        String[] palo = {"Corazon","Picas","Trebol","Diamante"};
        String[] simbolo ={"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};
        //int[] valor ={"",}
        
      for (String asignar : palo) {
           for (int pos = 0; pos < simbolo.length; pos++) {
             baraja[cont] = new Cartas(simbolo[pos], asignar,pos +1);  //por cada palo, hacemos una vuelta en el for por lo que no podemos  usar pos ya que 
             //pos se reinicia cada vez que acaba el for, por lo cual, siempre queda en 0, y nostros necesitamos que llegue a 50
             cont++;
            }
        }
        return baraja;

    }

    public void MostrarBaraja(){

        for (Cartas b : baraja) {
            System.out.println(b.toString());
            
        }
    }

}
