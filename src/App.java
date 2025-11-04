public class App {
    public static void main(String[] args) throws Exception {
        ArrayQueue<Customer> queue = new ArrayQueue<>();

        queue.offer(new Customer(1, "Ana"));
        queue.offer(new Customer(2, "Luis"));
        queue.offer(new Customer(3, "Maya"));

        System.out.println("Antes de invertir:");
        queue.println();
        int before = queue.size();
        System.out.println("\n");

        queue.reverse();

        System.out.println("Despues de invertir:");
        queue.println();
        int after = queue.size();

        System.out.println("Elementos antes = " + before + ", elementos despues = " + after);
    }
}
