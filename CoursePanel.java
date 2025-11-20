import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.DefaultListModel;
import javax.swing.JScrollPane;
import java.util.ArrayList;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import javax.swing.JButton;
import javax.swing.JComboBox;
public class CoursePanel extends JPanel {
    private JTextField name, code, credits;
    private JComboBox<Major> major;
    private JScrollPane prereqsScroller;
    private JList<Course> prereqs;
    private DefaultListModel<Course> p;
    // private JMenu<String> classes;
    private JLabel nameLabel, codeLabel, majorLabel, creditsLabel, prereqLabel;
    private JButton submit;
    private Panel panel;
    public CoursePanel(ArrayList<Course> courses, Panel panel) {
        this.panel = panel;
        nameLabel = new JLabel("Course Name: ");
        codeLabel = new JLabel("Course Code: ");
        majorLabel = new JLabel("Major: ");
        creditsLabel = new JLabel("Credit #: ");
        prereqLabel = new JLabel("PreRequisites: ");
        
        name = new JTextField(20);
        code = new JTextField(10);
        major = new JComboBox<Major>();
        for (Major m : Major.values()) {
            major.addItem(m);
        }

        p = new DefaultListModel<Course>();
        for (Course course : courses) {
            p.addElement(course);
        }
        prereqs = new JList<Course>(p);
        prereqs.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        prereqsScroller = new JScrollPane(prereqs);
        
        credits = new JTextField(3);

        submit = new JButton("Submit");
        submit.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                panel.addCourse(createCourse());
            }
            
        });
        this.add(nameLabel);
        this.add(name);
        this.add(codeLabel);
        this.add(code);
        this.add(majorLabel);
        this.add(major);
        this.add(creditsLabel);
        this.add(credits);
        this.add(prereqLabel);
        this.add(prereqsScroller);
        this.add(submit);

        Graph g = new Graph(courses);
        g.sortTopologically();
        g.print();
    }
    public Course createCourse() {
        String courseName = name.getText(), courseCode = code.getText();
        Major m = (Major) major.getSelectedItem();
        int credit;
        try {
            credit = Integer.parseInt(credits.getText());
        } catch (Exception e) {
            return null;
        }
        
        if (courseName != null && courseCode != null &&
        m != null) {
            Course c = new Course(courseName, courseCode, m, credit);
            for (Object prereq : prereqs.getSelectedValuesList()) {
                if (prereq instanceof Course) c.addPreRequisites((Course) prereq);
            }
            p.addElement(c);
            return c;
        }
        return null;
    }

}
