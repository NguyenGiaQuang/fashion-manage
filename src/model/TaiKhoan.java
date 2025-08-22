package model;

/**
 *
 * @author Nguyen Gia Quang
 */
public class TaiKhoan {
    
    private int id;
    private String username;
    private String password;
    private String passwordre;
    private String role;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public String getPasswordre() {
        return passwordre;
    }

    public void setPasswordre(String passwordre) {
        this.passwordre = passwordre;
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
    
    
}
