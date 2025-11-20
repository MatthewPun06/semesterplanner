import javax.swing.JFrame;
import java.awt.event.WindowListener;
import java.awt.event.WindowEvent;
import java.awt.BorderLayout;
import java.awt.Dimension;
// NOTE MATH467 IS FALL ONLY
public class Frame extends JFrame {
    private Panel p;
    private LabelPanel lp;
    private CoursePanel cp;
    public static int w = 2000, h = 1000;
    public Frame() {
        super("Course Scheduler");
        BorderLayout layout = new BorderLayout();
        this.setLayout(layout);
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        this.setPreferredSize(new Dimension(w, h));
        lp = new LabelPanel();
        p = new Panel(this);
        Course.setPanel(p);
        cp = new CoursePanel(p.getCourses(), p);
        this.getContentPane().add(lp, BorderLayout.NORTH);
        this.getContentPane().add(p, BorderLayout.CENTER);
        this.getContentPane().add(cp, BorderLayout.SOUTH);
        this.pack();
        this.setVisible(true);
        this.addWindowListener(new WindowListener() {

            @Override
            public void windowOpened(WindowEvent e) {}

            @Override
            public void windowClosing(WindowEvent e) {
                p.save();
                close();
            }

            @Override
            public void windowClosed(WindowEvent e) {}

            @Override
            public void windowIconified(WindowEvent e) {}

            @Override
            public void windowDeiconified(WindowEvent e) {}

            @Override
            public void windowActivated(WindowEvent e) {}

            @Override
            public void windowDeactivated(WindowEvent e) {}
            
        });
    }
    public void close() {
        this.setDefaultCloseOperation(3);
    }
    public Panel getPanel() {
        return p;
    }
    public CoursePanel getCoursePanel() {
        return cp;
    }
    public LabelPanel getLabelPanel() {
        return lp;
    }
    
    public static void main(String[] args) {
        new Frame();
    }
    public void updateWH() {
        Frame.w = this.getWidth();
        Frame.h = this.getHeight();
    }
}