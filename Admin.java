public class Admin extends User {

    public Admin(String username, String password) {
        super(username, password);
    }

    @Override
    public void aksesMenu() {
        System.out.println("Admin berhasil login");
    }
}