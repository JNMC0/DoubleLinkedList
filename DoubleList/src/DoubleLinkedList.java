public class DoubleLinkedList {
Node head;
    public void add(int data){
    Node newNode= new Node(data);
    if(head==null){
    head=newNode;
    return;
    }
    Node current=head;
    while(current.next!=null){
    current=current.next;
    }
    current.next=newNode; //guarda el nuevo nodo
    newNode.prev=current; //en el nuevo nodo guarda la referencia del anterior
    }
//imprimir normal
public void imprimir(){
if(head==null){
System.out.println("La lista esta vacia");
return;
}
 Node current=head;
while(current!=null){
System.out.println(current.data);
current=current.next;
}
System.out.println("null");

}
//imprimir alrevez
public void imprimirB(){
if(head==null){
System.out.println("La lista esta vacia");
return;
}
 Node current=head;
    while(current.next!=null){
    current=current.next;
    }
    while(current!=null){
    System.out.println(current.data);
    current=current.prev;
    }
System.out.println("null");

}
}

