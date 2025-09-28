public class Main {
    public static void main(String[] args) {
        Fila fila = new Fila(5);

        fila.enqueue(10);
        fila.enqueue(20);
        fila.enqueue(30);
        fila.enqueue(40);
        fila.enqueue(50);
        fila.enqueue(60);

        System.out.println("Elemento no início da fila: " + fila.peek());
        
        while(!fila.isEmpty()){
            System.out.println("Removendo elemento:" + fila. dequeue());
        }
    }
}
