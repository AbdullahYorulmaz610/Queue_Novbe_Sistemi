import java.util.*;

public class Main {

    // Növbəyə adam əlavə etmək (enqueue)
    public static void enqueue(Queue<String> customerQueue, String customer) {
        customerQueue.add(customer);
        System.out.println(customer + " növbəyə qoşuldu");
        System.out.println("Cari növbə: " + customerQueue);
        System.out.println("Növbədə " + customerQueue.size() + " nəfər var");
        System.out.println("-------------------");
    }

    // Növbədən adam çıxarmaq (dequeue)
    public static void dequeue(Queue<String> customerQueue) {
        if (customerQueue.isEmpty()) {
            System.out.println("Növbə boşdur, heç kim yoxdur");
        } else {
            String customer = customerQueue.remove();
            System.out.println(customer + " xidmət alıb, növbədən çıxdı");
            System.out.println("Cari növbə: " + customerQueue);
            System.out.println("Növbədə " + customerQueue.size() + " nəfər qaldı");
        }
        System.out.println("-------------------");
    }

    // Növbənin cari vəziyyətini göstər
    public static void showQueue(Queue<String> customerQueue) {
        System.out.println("=== Növbənin Vəziyyəti ===");
        if (customerQueue.isEmpty()) {
            System.out.println("Növbə boşdur");
        } else {
            System.out.println("Növbə: " + customerQueue);
            System.out.println("İlk sırada: " + customerQueue.peek());
            System.out.println("Cəmi adam sayı: " + customerQueue.size());
        }
        System.out.println("========================");
    }

    public static void main(String[] args) {

        // Queue yaradırıq (LinkedList istifadə edirik)
        Queue<String> customerQueue = new LinkedList<>();

        System.out.println("🏪 MAĞAZA NÖVBƏ SİMULYATORU 🏪\n");

        // Başlanğıc vəziyyəti
        showQueue(customerQueue);

        // Müştərilər növbəyə qoşulur
        enqueue(customerQueue, "Ali");
        enqueue(customerQueue, "Fatimə");
        enqueue(customerQueue, "Rəşad");
        enqueue(customerQueue, "Ayşə");

        // Cari vəziyyət
        showQueue(customerQueue);

        // Bir neçə müştəri xidmət alır
        dequeue(customerQueue);
        dequeue(customerQueue);

        // Yeni müştəri qoşulur
        enqueue(customerQueue, "Məhəmməd");

        // Daha bir müştəri xidmət alır
        dequeue(customerQueue);
        dequeue(customerQueue);

        // Son vəziyyət
        showQueue(customerQueue);

        // Sonuncu müştəri də çıxır
        dequeue(customerQueue);

        // Boş növbə
        showQueue(customerQueue);

        // Boş növbədən çıxarmağa çalışırıq
        dequeue(customerQueue);
    }
}