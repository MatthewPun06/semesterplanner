import java.util.ArrayList;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.event.MouseEvent;
public class Course {
    public final static Color BLUE = new Color(200, 220, 255);
    public final static Color RED = new Color(255, 180, 200);
    public final static Color PURPLE = new Color(225, 180, 255);
    public final static Color GRAY = new Color(200, 200, 200);
    public final static Color GREEN = new Color(210, 255, 200);
    public final static Color TEAL = new Color(160, 235, 220);

    public final static int WIDTH = 100, HEIGHT = 50;
    private static Panel p;
    private int postNumber = -1;

    private String courseName, courseCode;
    private ArrayList<Course> prerequisites, postrequisites;
    private Course concurrent, concurrentDependency;
    private Major major;
    private int x = 0, y = 0, credits;
    private int selectx = 0, selecty = 0;
    private Color c;

    public Course(String name, String code, Major m, int credits, Course... prereqs) {
        this.courseName = name;
        this.courseCode = code;
        this.major = m;
        this.credits = credits;
        switch (m) {
            case MATHCS: c = PURPLE;
                break;
            case CMPSC: c = BLUE;
                break;
            case MATH: c = RED;
                break;     
            case PLA: c = TEAL;
                break;
            case GENED: c = GRAY;
                break;
        }
        prerequisites = new ArrayList<Course>();
        postrequisites = new ArrayList<Course>();
        for (Course course : prereqs) {
            this.prerequisites.add(course);
            course.addPostReq(this);
        }
    }
    private void addPostReq(Course c) {
        postrequisites.add(c);
    }
    public boolean containsMouse(MouseEvent e) {
        int x = e.getX(), y = e.getY();
        if (x >= this.x && x <= this.x + WIDTH &&
        y >= this.y && y <= this.y + HEIGHT) {
            return true;
        }
        return false;
    }
    public boolean containsMouse(int x, int y) {
        if (x >= this.x && x <= this.x + WIDTH &&
        y >= this.y && y <= this.y + HEIGHT) {
            return true;
        }
        return false;
    }
    public void move(MouseEvent e) {
        int x = e.getX(), y = e.getY();
        move(x, y);
    }
    public boolean move(int x, int y) {
        x = roundx(x - selectx);
        y = roundy(y - selecty);
        if (y < 0) {
            y = 0;
            return false;
        }
        else if (y + HEIGHT > Frame.h) {
            y = roundy(Frame.h - HEIGHT);
            return false;
        }
        else this.y = y;
        ArrayList<Course> prereqs = prerequisites;
        for (Course course : prereqs) {
            if (course.x + WIDTH > x) {
                if (p !=  null) p.setErrorLabel(course.courseName + " is a prerequisite");
                x = course.x + WIDTH;
            }
        }
        for (Course course : postrequisites) {
            if (x + WIDTH > course.x) {
                if (p !=  null) p.setErrorLabel(courseName + " must be taken before " + course.courseName);
                if (!course.move(roundx(x+WIDTH), course.y)) return false;
            }
        }
        
        if (x < 0) {
            x = 0;
            return false;
        }
        else if (x + WIDTH > Frame.w) {
            x = roundx(Frame.w - WIDTH);
            return false;
        }
        else {
            this.x = x;
            if (concurrent != null && this.x < concurrent.x) {
                if (p !=  null) p.setErrorLabel(courseName + " must be taken with or before " + concurrent.courseName);
                this.x = concurrent.x;
            }
            if (concurrentDependency != null && concurrentDependency.x < this.x) {
                concurrentDependency.x = x;
            }
        }
        return true;
    }
    public void paint(Graphics g) {
        g.setColor(Color.BLACK);
        // draw edges to prerequisites
        for (Course c : prerequisites) {
            g.drawLine(x + (WIDTH / 2), y + (HEIGHT / 2), c.x + (WIDTH / 2), c.y + (HEIGHT / 2));
            // draw arrow
            int arrowX = (x + (WIDTH / 2) + c.x + (WIDTH / 2)) / 2;
            int arrowY = (y + (HEIGHT / 2) + c.y + (HEIGHT / 2)) / 2;
            // angle of the arow
            double angle = Math.atan2(c.y - y, c.x - x);
            // angle - 45
            // angle + 45
            // draw mini lines at these locations
            g.drawLine(arrowX, arrowY, (int) (arrowX + 10 * Math.cos(angle + 60)), (int) (arrowY + 10 * Math.sin(angle + 60)));
            g.drawLine(arrowX, arrowY, (int) (arrowX + 10 * Math.cos(angle - 60)), (int) (arrowY + 10 * Math.sin(angle - 60)));
        }

        g.setColor(c);
        g.fillRect(x, y, WIDTH, HEIGHT);
        g.setColor(Color.BLACK);
        g.drawString(this.courseCode, x + 15, y + HEIGHT/2 + 5);
    }
    public void setConcurrent(Course c) {
        this.concurrent = c;
        c.concurrentDependency = this;
        for (Course course : concurrent.prerequisites) {
            if (!prerequisites.contains(course)) {
                prerequisites.add(course);
            }
        }
        for (Course course : concurrent.postrequisites) {
            if (!postrequisites.contains(course)) {
                postrequisites.add(course);
            }
        }
        
    }
    @Override
    public String toString() {
        return courseName+ ": " + courseCode + " (" +  credits + " credits)"; 
    }

    public int roundx(int a) {
        return (a/20) * 20;
    }
    public int roundy(int a) {
        return (a/20) * 20;
    }
    public void setSelectSpot(MouseEvent e) {
        int x = e.getX(), y = e.getY();
        selectx = x - this.x;
        selecty = y - this.y;
    }
    public void resetSelectSpot() {
        selectx = 0;
        selecty = 0;
    }
    public void addPreRequisites(Course... c) {
        for (Course course : c) {
            this.prerequisites.add(course);
            if (concurrent != null && !concurrent.prerequisites.contains(course)) {
                concurrent.prerequisites.add(course);
            }
            if (concurrent != null && !course.postrequisites.contains(concurrent)) {
                course.postrequisites.add(concurrent);
            }
        }
    }
    public String getCode() {
        return this.courseCode;
    }
    public String getCourseCSVFormat() {
        return courseName + "," + courseCode + "," + major + "," + credits + "," + x + "," + y + "\n";
    }
    public String getConcurrentsCSVFormat() {
        if (concurrent == null) return "";
        String output = courseCode + "," + concurrent.courseCode + "\n";
        return output;
    }
    public String getPreReqsCSVFormat() {
        if (prerequisites.size() == 0) return "";
        String output = courseCode;
        for (Course course : prerequisites) {
            output += "," + course.courseCode;
        }
        return output + "\n";
    }
    public static void setPanel(Panel p) {
        Course.p = p;
    }
    public int getNumPreReqs() {
        return prerequisites.size();
    }
    public ArrayList<Course> getPreReqs() {
        return prerequisites;
    }
    public ArrayList<Course> getPostReqs() {
        return postrequisites;
    }
    public int getX(){
        return x;
    }
    public int getY(){
        return y;
    }
    public void setPostNumber(int n) {
        this.postNumber = n;
    }
    public int getPostNumber() {
        return postNumber; 
    }
}