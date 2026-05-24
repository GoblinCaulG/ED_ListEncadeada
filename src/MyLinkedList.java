public class MyLinkedList<T> implements LinkedListTAD<T> {

    // ── Campos de controle ────────────────────────────────────────────────────

    private Node<T> head;
    private Node<T> tail;
    private int size;

    // ── Construtor ────────────────────────────────────────────────────────────

    public MyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    // ── Acesso ao head ────────────────────────────────────────────────────────

    public Node<T> getHead() { return head; }

    // ── Comparable (cast isolado aqui) ────────────────────────────────────────

    private int compare(T a, T b) {
        return ((Comparable<T>) a).compareTo(b);
    }

    // ── Básicos ───────────────────────────────────────────────────────────────

    @Override
    public void addFirst(T element) {
        Node<T> newNode = new Node<>(element);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
        size++;
    }

    @Override
    public void addLast(T element) {
        Node<T> newNode = new Node<>(element);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    @Override
    public T removeFirst() {
        if (isEmpty()) throw new java.util.NoSuchElementException("Lista vazia.");
        T value = head.element;
        head = head.next;
        if (head == null) tail = null;
        size--;
        return value;
    }

    @Override
    public T removeLast() {
        if (isEmpty()) throw new java.util.NoSuchElementException("Lista vazia.");
        T value = tail.element;
        if (head == tail) {
            head = null;
            tail = null;
        } else {
            Node<T> current = head;
            while (current.next != tail) {
                current = current.next;
            }
            current.next = null;
            tail = current;
        }
        size--;
        return value;
    }

    @Override
    public T peekFirst() {
        if (isEmpty()) throw new java.util.NoSuchElementException("Lista vazia.");
        return head.element;
    }

    @Override
    public T peekLast() {
        if (isEmpty()) throw new java.util.NoSuchElementException("Lista vazia.");
        return tail.element;
    }

    @Override
    public boolean isEmpty() {
        return head == null;
    }

    @Override
    public int size() {
        return size;
    }

    // ── Q1 – Sorted Insertion ─────────────────────────────────────────────────

    @Override
    public void addAscendingSorted(T element) {
        Node<T> newNode = new Node<>(element);

        // Caso 1: lista vazia
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
            size++;
            return;
        }

        // Caso 2: inserção no início (novo elemento é menor ou igual ao head)
        if (compare(element, head.element) <= 0) {
            newNode.next = head;
            head = newNode;
            size++;
            return;
        }

        // Caso 3: meio ou final
        Node<T> prev    = head;
        Node<T> current = head.next;
        while (current != null && compare(current.element, element) < 0) {
            prev    = current;
            current = current.next;
        }

        prev.next    = newNode;
        newNode.next = current;

        // se inseriu depois do último, atualiza tail
        if (current == null) {
            tail = newNode;
        }

        size++;
    }

    // ── Q2 – Delete Node without Predecessor ─────────────────────────────────



    @Override
    public void deleteWithoutPredecessor(Node<T> p) {
        if (p == null || p.next == null) {
            throw new IllegalArgumentException("P não pode ser nulo ou o último nó.");
        }

        Node<T> toRemove = p.next;

        // copia o element do próximo para p
        p.element = toRemove.element;

        // salta o próximo
        p.next = toRemove.next;

        // se o nó removido era o tail, atualiza tail para p
        if (toRemove == tail) {
            tail = p;
        }

        size--;
    }

    // ── Q3 – Linked List Reversal ─────────────────────────────────────────────

    @Override
    public void reverse() {
        if (isEmpty() || head == tail) return;

        Node<T> prev    = null;
        Node<T> current = head;
        Node<T> next;

        // o tail passa a ser o head antes de inverter
        tail = head;

        while (current != null) {
            next         = current.next; // guarda o próximo
            current.next = prev;         // inverte o ponteiro
            prev         = current;      // avança prev
            current      = next;         // avança current
        }

        // prev parou no último nó, que vira o novo head
        head = prev;
    }

    // ── Q4 – Merge Two Sorted Lists ───────────────────────────────────────────

    @Override
    public void mergeSorted(MyLinkedList<T> other) {
        if (other == null || other.isEmpty()) return;
        if (this.isEmpty()) {
            this.head = other.head;
            this.tail = other.tail;
            this.size = other.size;
            return;
        }

        // nó sentinela para simplificar o início da intercalação
        Node<T> dummy   = new Node<>(null);
        Node<T> current = dummy;

        Node<T> a = this.head;
        Node<T> b = other.head;

        while (a != null && b != null) {
            if (compare(a.element, b.element) <= 0) {
                current.next = a;
                a = a.next;
            } else {
                current.next = b;
                b = b.next;
            }
            current = current.next;
        }

        // encadeia o restante
        current.next = (a != null) ? a : b;

        // avança current até o último nó para atualizar tail
        while (current.next != null) {
            current = current.next;
        }

        this.head = dummy.next;
        this.tail = current;
        this.size = this.size + other.size;
    }

    // ── Q5 – Remove Nth Node From End ────────────────────────────────────────


    @Override
    public void removeNthFromEnd(int n) {
        if (isEmpty()) throw new java.util.NoSuchElementException("Lista vazia.");
        if (n <= 0)    throw new IllegalArgumentException("n deve ser maior que zero.");

        Node<T> fast = head;
        Node<T> slow = head;

        // avança fast n passos
        for (int i = 0; i < n; i++) {
            if (fast == null) throw new IllegalArgumentException("n maior que o tamanho da lista.");
            fast = fast.next;
        }

        // se fast é null, o nó a remover é o head
        if (fast == null) {
            head = head.next;
            if (head == null) tail = null;
            size--;
            return;
        }

        // anda junto até fast chegar ao último nó
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }

        // slow.next é o nó a remover
        Node<T> toRemove = slow.next;
        slow.next = toRemove.next;

        // se removeu o tail, atualiza
        if (toRemove == tail) {
            tail = slow;
        }

        size--;
    }

    // ── Utilitário ────────────────────────────────────────────────────────────

    @Override
    public String toString() {
        if (isEmpty()) return "[ ]";
        StringBuilder sb = new StringBuilder("[ ");
        Node<T> current = head;
        while (current != null) {
            sb.append(current.element);
            if (current.next != null) sb.append(" -> ");
            current = current.next;
        }
        sb.append(" ]");
        return sb.toString();
    }
}