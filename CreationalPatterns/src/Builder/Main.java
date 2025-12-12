package Builder;

public class Main {

    public static void main(String[] args) {

        User u1 = new User.Builder("emirhan", "emirhan@mail.com")
                .age(22)
                .phone("0555 000 00 00")
                .build();

        User u2 = new User.Builder("test", "test@mail.com")
                .build();

        System.out.println(u1);
        System.out.println(u2);
    }
}
