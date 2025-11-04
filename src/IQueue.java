//Contrato
public interface IQueue<T> {
    //Métodos
    T poll();
    void offer(T data);
    T peek();
    void println();
    boolean isEmpty();
    int size();
}   