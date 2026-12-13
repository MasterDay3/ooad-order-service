package ua.edu.ucu.apps.orders.mail;

/** A customer. Ids are assigned automatically, in order, starting from 0. */
public class Client {
    private static int nextId;

    private final int id;
    private final String name;
    private final int age;
    private final Sex sex;
    private final String email;

    public Client(String name, int age, Sex sex, String email) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name is required");
        }
        if (age < 0) {
            throw new IllegalArgumentException("age must not be negative");
        }
        if (sex == null) {
            throw new IllegalArgumentException("sex is required");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("email is required");
        }
        this.id = newId();
        this.name = name;
        this.age = age;
        this.sex = sex;
        this.email = email;
    }

    private static synchronized int newId() {
        return nextId++;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Sex getSex() {
        return sex;
    }

    public String getEmail() {
        return email;
    }
}
