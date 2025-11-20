import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.JLabel;
import java.awt.GridLayout;
public class LabelPanel extends JPanel {
    private JLabel course, error;
    private GridLayout layout;
    public LabelPanel() {
        course = new JLabel(" ");
        error = new JLabel(" ");
        course.setHorizontalAlignment(SwingConstants.CENTER);
        error.setHorizontalAlignment(SwingConstants.CENTER);
        layout = new GridLayout(2, 1);
        this.setLayout(layout);
        this.add(course);
        this.add(error);
    }
    public void setCourseLabel(String s) {
        course.setText(s);
    }
    public void setErrorLabel(String s) {
        error.setText(s);
    }
}
