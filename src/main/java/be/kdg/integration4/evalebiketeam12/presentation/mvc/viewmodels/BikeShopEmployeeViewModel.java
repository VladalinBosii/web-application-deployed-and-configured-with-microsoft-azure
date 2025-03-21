package be.kdg.integration4.evalebiketeam12.presentation.mvc.viewmodels;

public class BikeShopEmployeeViewModel{
    String email;
    String firstName;
    String lastName;
    String password;
    String role;
    long bikeShopId;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public long getBikeShopId() {
        return bikeShopId;
    }

    public void setBikeShopId(long bikeShopId) {
        this.bikeShopId = bikeShopId;
    }
}
