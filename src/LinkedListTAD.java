public interface LinkedListTAD<T> {

    // ── Básicos ───────────────────────────────────────────────────────────────

    void addFirst(T element);
    void addLast(T element);
    T removeFirst();
    T removeLast();
    T peekFirst();
    T peekLast();
    boolean isEmpty();
    int size();

    // ── Q1 – Sorted Insertion ─────────────────────────────────────────────────
    void addAscendingSorted(T element);

    // ── Q2 – Delete Node without Predecessor ─────────────────────────────────
    void deleteWithoutPredecessor(Node<T> p);

    // ── Q3 – Linked List Reversal ─────────────────────────────────────────────
    void reverse();

    // ── Q4 – Merge Two Sorted Lists ───────────────────────────────────────────
    void mergeSorted(MyLinkedList<T> other);

    // ── Q5 – Remove Nth Node From End ────────────────────────────────────────
    void removeNthFromEnd(int n);
}