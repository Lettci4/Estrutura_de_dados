public class Fila {
    private int[] elementos;
    private int tamanho;
    private int capacidade;
    private int inicio;
    private int fim;

    public Fila(int capacidade){
        this.capacidade = capacidade;
        this.elementos = new int[capacidade];
        this.tamanho = 0;
        this.inicio = 0;
        this.fim = 0;
    }
    public void enqueue(int valor){
        if(tamanho == capacidade){
            System.out.println("Não é possível adicionar mais nenhum valor, a fila está cheia! " + valor);
            return;
        }
        elementos[fim] = valor;
        fim = (fim + 1) % capacidade;
        tamanho ++;
        return;
    }
        public int dequeue(){
            if(isEmpty()){
                System.out.println("Não será possivel remover elementos!");
                return -1; 
            }
            int valor = elementos[inicio];
            inicio = (inicio + 1) % capacidade;
            tamanho --;
            return valor;
        }
      public int peek() {
        if (isEmpty()) {
            System.out.println("Fila vazia!");
            return -1; 
        }
        return elementos[inicio];
    }
     public boolean isEmpty() {
        return tamanho == 0;
    }
}
