public class ModelCourier {

    private String login;
    private String password;
    private String firstName;

      public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

    public String getFirstName() {
        return firstName;
    }

    public ModelCourier(String login, String password, String firstName) {
        this.login = login;
        this.password = password;
        this.firstName = firstName;
    }

    public ModelCourier(String login, String password) {
        this.login = login;
        this.password = password;
    }

    public ModelCourier(String login) {
        this.login = login;
    }
}


