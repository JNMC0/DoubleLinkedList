public class App {
    public static void main(String[] args) throws Exception {
        DoubleLinkedList DoubleList= new DoubleLinkedList();
         DoubleList.imprimir();
        
        DoubleList.add(1);
        DoubleList.add(2);
        DoubleList.add(3);
        DoubleList.add(5);
        DoubleList.imprimir();
        DoubleList.imprimirB();
    }
}
