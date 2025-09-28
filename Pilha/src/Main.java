public class Main {
    public static void main (String [] args ) throws Exception {
        Pilha pilha = new Pilha(5);
        pilha.push(15);
        pilha.push(10);
        pilha.push(25);

        System.out.println("Topo da Pilha:" + pilha.peek());

        while(!pilha.isEmpty()){
            System.out.println("Removido:" + pilha.pop());
        }
    }
}