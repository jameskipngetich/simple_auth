import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import java.util.Arrays;
public class GUIPasswordInput {
    public static void main(String[] args) {
        JPasswordField pf = new JPasswordField();
        int okCxl = JOptionPane.showConfirmDialog(
            null, 
            pf, 
            "Enter Password", 
            JOptionPane.OK_CANCEL_OPTION, 
            JOptionPane.QUESTION_MESSAGE
        );

        if (okCxl == JOptionPane.OK_OPTION) {
            char[] passwordChars = pf.getPassword();
            String password = new String(passwordChars);
            // Process the password...
            System.out.println("Password accepted.");
            // For security, clear the sensitive data from the character array
            Arrays.fill(passwordChars, ' ');
        }
    }
}
