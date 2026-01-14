public class RouteManager<T extends Package<?> & Identifiable>
        implements IContainer<T> {

    // Nodo de la lista doblemente enlazada
    private class Node {
        T data;
        Node next;
        Node prev;

        Node(T data) {
            this.data = data;
        }
    }

    private Node head;     // Inicio de la ruta
    private Node tail;     // Fin de la ruta
    private Node current;  // Nodo actual

    public RouteManager() {
        head = null;
        tail = null;
        current = null;
    }

    // Agrega un elemento al final de la ruta
    @Override
    public void add(T element) {
        Node newNode = new Node(element);

        if (head == null) {
            head = tail = current = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    // Elimina un elemento de la ruta
    @Override
    public boolean remove(T element) {
        Node temp = head;

        while (temp != null) {
            if (temp.data.equals(element)) {

                if (temp.prev != null) {
                    temp.prev.next = temp.next;
                } else {
                    head = temp.next;
                }

                if (temp.next != null) {
                    temp.next.prev = temp.prev;
                } else {
                    tail = temp.prev;
                }
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    // Busca un elemento por su ID
    @Override
    public T get(String id) {
        Node temp = head;

        while (temp != null) {
            if (temp.data.getId().equals(id)) {
                return temp.data;
            }
            temp = temp.next;
        }
        return null;
    }

    // Avanza al siguiente nodo
    public void moveNext() {
        if (current != null && current.next != null) {
            current = current.next;
        }
    }

    // Retrocede al nodo anterior
    public void movePrev() {
        if (current != null && current.prev != null) {
            current = current.prev;
        }
    }
}
