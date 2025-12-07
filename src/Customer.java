// "implements Serializable" kaydetme işlemi için şart
public class Customer implements java.io.Serializable {
    private String id;
    private String name;

    public Customer(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Bu metodu arıyordu, bulamayınca hata verdi
    public String getName() {
        return this.name;
    }

    public String getId() {
        return this.id;
    }

    public String getInfo() {
        return this.id + " - " + this.name;
    }
}