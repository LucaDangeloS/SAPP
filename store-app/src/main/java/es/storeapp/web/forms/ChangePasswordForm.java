package es.storeapp.web.forms;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
public class ChangePasswordForm {
    @NotBlank
    private String oldPassword;
    @NotBlank
    @Size(min = 4)
    private String password;

    public String getOldPassword() {
        return oldPassword;
    }

    public void setOldPassword(String oldPassword) {
        this.oldPassword = oldPassword;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}
