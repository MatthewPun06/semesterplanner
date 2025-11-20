import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.io.FileWriter;
import java.util.stream.Collectors;
public class CSVReader{
    public static BufferedReader courseReader, relationReader, concurrentsReader;
    private static FileWriter fw1, fw2, fw3;
    
    public final static ArrayList<String> getLines(BufferedReader fileReader) {
        return fileReader.lines().collect(Collectors.toCollection(ArrayList::new));
    }
    public final static Course getCourse(String line) {
        String[] elements = line.split(",");
        Course c = new Course(elements[0], elements[1], Major.parseMajor(elements[2]), Integer.parseInt(elements[3]));
        c.move(Integer.parseInt(elements[4]), Integer.parseInt(elements[5]));
        return c;
    }
    public final static void setPreRequisites(ArrayList<Course> courses) {
        ArrayList<String> lines = getLines(relationReader);
        for (String line: lines) {
            String[] elements = line.split(",");
            Course from = findCourse(courses, elements[0]);
            for (int i = 1; i < elements.length; i++) {
                Course to = findCourse(courses, elements[i]);
                from.addPreRequisites(to);
            }
        }
    }
    public final static void setConcurrent(ArrayList<Course> courses) {
        ArrayList<String> lines = getLines(concurrentsReader);
        for (String line: lines) {
            String[] elements = line.split(",");
            for (int i = 1; i < elements.length; i++) {
                findCourse(courses, elements[0]).setConcurrent(findCourse(courses, elements[i]));
            }
        }
    }
    public final static Course findCourse(ArrayList<Course> courses, String code) {
        for (Course course : courses) {
            if (course.getCode().equals(code)) {
                return course;
            }
        }
        return null;
    }
    public final static ArrayList<Course> readCourses() {
        ArrayList<Course> courses = new ArrayList<Course>();
        // Adds each course
        setFileReaders();
        ArrayList<String> lines = getLines(courseReader);
        for (String line : lines) {
            courses.add(getCourse(line));
        }
        setPreRequisites(courses);
        setConcurrent(courses);
        // Adds each relationship
        return courses;
    }
    public final static void write(ArrayList<Course> courses) {
        setFileWriters();
        try {
            for (Course course : courses) {
                fw1.write(course.getCourseCSVFormat());
                fw2.write(course.getPreReqsCSVFormat());
                fw3.write(course.getConcurrentsCSVFormat());
                fw1.flush();
                fw2.flush();
                fw3.flush();
            }
        } catch (Exception e) {
            System.err.println(e);
        }
        
    }
    public static boolean setFileWriters() {
        while (true) {
            try {
                fw1 = new FileWriter("courses.csv");
                fw2 = new FileWriter("prereqs.csv");
                fw3 = new FileWriter("concurrents.csv");
                return true;
            } catch (Exception e) {
                System.err.println(e);
            }
        }
    }
    public static boolean setFileReaders() {
        while (true) {
            try{
                courseReader = new BufferedReader(new FileReader("courses.csv"));
                relationReader = new BufferedReader(new FileReader("prereqs.csv"));
                concurrentsReader = new BufferedReader(new FileReader("concurrents.csv"));
                return true;
            } catch (Exception e) {
                System.err.println(e);
            }
        }
    }
    

}
