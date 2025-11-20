import java.util.ArrayList;
public class Graph {
    private static int clock = 0;
    private ArrayList<Course> nodes;
    public Graph(ArrayList<Course> nodes) {
        this.nodes = nodes;
    }
    public void addNode(Course node) {
        nodes.add(node);
    }
    public Course getNode(String courseCode) {
        for (Course node : nodes) {
            if (node.getCode().equals(courseCode)) {
                return node;
            }
        }
        return null;
    }
    public boolean sortTopologically() {
        clock = 0;
        postNumberDFS();
        mergesort(nodes);
        return true;
    }
    public void print() {
        for (Course c : nodes) {
            System.out.println(c.getCode() + " - Post Number: " + c.getPostNumber());
        }
    }
    public void printDFSTraversal() {
        ArrayList<Course> toVisit = new ArrayList<Course>();
        toVisit.add(nodes.get(0));
        while (!toVisit.isEmpty()) {
            Course current = toVisit.remove(toVisit.size() - 1);
            System.out.println(current.getCode());
            for (Course c : current.getPostReqs()) {
                toVisit.add(c);
            }
        }
    }
    private static void mergesort(ArrayList<Course> arr) {
        split(arr, 0, arr.size() - 1);
    }
    private static void split(ArrayList<Course> arr, int l, int r) {
        if (l < r) {
            int m = (l + r) / 2;
            split(arr, l, m);
            split(arr, m + 1, r);
            merge(arr, l, m, r);
        }
    }
    private static void merge(ArrayList<Course> arr, int l, int m, int r) {
        ArrayList<Course> left = new ArrayList<Course>();
        ArrayList<Course> right = new ArrayList<Course>();
        for (int i = l; i <= m; i++) {
            left.add(arr.get(i));
        }
        for (int j = m + 1; j <= r; j++) {
            right.add(arr.get(j));
        }
        int i = 0, j = 0;
        int k = l;
        while (i < left.size() && j < right.size()) {
            if (left.get(i).getPostNumber() > right.get(j).getPostNumber()) {
                arr.set(k, left.get(i));
                i++;
            }
            else {
                arr.set(k, right.get(j));
                j++;
            }
            k++;
        }
        while (i < left.size()) {
            arr.set(k, left.get(i));
            i++;
            k++;
        }
        while (j < right.size()) {
            arr.set(k, right.get(j));
            j++;
            k++;
        }
    }
    public boolean postNumberDFS() {
        int[] visited = new int[nodes.size()];
        ArrayList<Course> toVisit = new ArrayList<Course>();
        // iterates through all conencted components
        for (int i = 0; i < visited.length; i++) {
            if (visited[i] == 0) {
                toVisit.add(nodes.get(i));
            }
            while (!toVisit.isEmpty()) {
                Course current = toVisit.remove(toVisit.size() - 1);
                int index = nodes.indexOf(current);
                if (visited[index] == 0) {
                    visited[index] = 1; // Mark as visiting
                    for (Course node : current.getPostReqs()) {
                        if (visited[index] == 0) {
                            if (!postNumberDFSHelper(visited, node)) return false;
                        }
                        else if (visited[index] == 1) {
                            return false; // Cycle detected
                        }
                    }
                }
                else {
                    return false; // Cycle detected
                }
                current.setPostNumber(clock++);
            }
        }
        return false;
    }
    public boolean postNumberDFSHelper(int[] visited, Course node) {
        ArrayList<Course> toVisit = new ArrayList<Course>();
        toVisit.add(node);
        while (!toVisit.isEmpty()) {
            Course current = toVisit.remove(toVisit.size() - 1);
            int index = nodes.indexOf(current);
            if (visited[index] == 0) {
                visited[index] = 1; // Mark as visiting
                for (Course c : current.getPreReqs()) {
                    if (visited[index] == 0) {
                        postNumberDFSHelper(visited, c);
                    }
                    else if (visited[index] == 1) {
                        return false; // Cycle detected
                    }
                }
            }
            else {
                return false; // Cycle detected
            }
            current.setPostNumber(clock++);
        }
        return true;
    }

}