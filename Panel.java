import java.util.ArrayList;
import java.util.Comparator;

import javax.swing.JPanel;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Dimension;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;


public class Panel extends JPanel {
    private ArrayList<Course> courses;
    private boolean courseSelected;
    private Frame f;
    public Panel(Frame f) {
        this.f = f;
        this.setPreferredSize(new Dimension(1000, 2000));
        this.addCourses();
        this.setBackground(new Color(255, 255, 255));
        MouseTracker m = new MouseTracker();
        this.addMouseListener(m);
        this.addMouseMotionListener(m);
        courseSelected = false;

    }
    @Override
    public void paintComponent(Graphics g) {
        for (Course course : courses) {
            course.paint(g);
        }
        repaint();
    }
    private class MouseTracker implements MouseListener, MouseMotionListener {

        @Override
        public void mouseDragged(MouseEvent e) {
            if (courseSelected) {
                courses.get(courses.size() - 1).move(e);
            }

        }

        @Override
        public void mouseMoved(MouseEvent e) {
            Course c = findCourse(e);
            if (c != null) f.getLabelPanel().setCourseLabel(c.toString());
            f.updateWH();
        }

        @Override
        public void mouseClicked(MouseEvent e) {}

        @Override
        public void mousePressed(MouseEvent e) {
            Course c = findCourse(e);
            if (c != null) {
                c.setSelectSpot(e);
                courses.remove(c);
                courses.add(c);
                courseSelected = true;
            } else {
                courseSelected = false;
            }
        }

        @Override
        public void mouseReleased(MouseEvent e) {
            courseSelected = false;
            courses.get(courses.size() - 1).resetSelectSpot();
            setErrorLabel("");
        }

        @Override
        public void mouseEntered(MouseEvent e) {}

        @Override
        public void mouseExited(MouseEvent e) {}
        
    }
    public Course findCourse(MouseEvent e) {
        for (int i = courses.size() - 1; i >= 0; i--) {
            Course c = courses.get(i);
            if (c.containsMouse(e)) {
                return c;
            }
        }
        return null;
    }
    public void setErrorLabel(String s) {
        f.getLabelPanel().setErrorLabel(s);
    }

    private void addCourses() {
        courses = read();
        sortCourses();
    }
    public void addCourse(Course c) {
        courses.add(c);
        sortCourses();
    }
    public void save() {
        CSVReader.write(courses);
    }
    public ArrayList<Course> read() {
        return CSVReader.readCourses();
    }
    public ArrayList<Course> getCourses() {
        return courses;
    }
    public void sortCourses() {
        courses.sort(new Comparator<Course>() {

            @Override
            public int compare(Course o1, Course o2) {
                // if (o1.getNumPreReqs() > o2.getNumPreReqs()) {
                //     return 1;
                // }
                // else if (o1.getNumPreReqs() < o2.getNumPreReqs()) {
                //     return -1;
                // }
                // return 0;
                return o1.getCode().compareTo(o2.getCode());
            }

        });
    }
}
