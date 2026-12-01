package MyOppPrograms;
	



	import java.util.*;
	import java.io.*;
	public class Student_Management_System {



	    static Scanner sc = new Scanner(System.in);

	    // Abstraction
	    abstract static class Person {
	        private int id;
	        private String name;

	        Person(int id, String name) {
	            this.id = id;
	            this.name = name;
	        }

	        int getId() { return id; }
	        String getName() { return name; }

	        abstract void display();
	    }

	    // Inheritance and Encapsulation
	    static class Student extends Person {
	        private int roll;
	        private String dept, semester;
	        private double marks;

	        Student(int id, String name, int roll, String dept,
	                String semester, double marks) {
	            super(id, name);
	            this.roll = roll;
	            this.dept = dept;
	            this.semester = semester;
	            this.marks = marks;
	        }

	        int getRoll() { return roll; }

	        void display() {
	            System.out.println(getId() + " | " + getName() +
	                " | " + roll + " | " + dept + " | " +
	                semester + " | " + marks);
	        }

	        String toFile() {
	            return getId() + "," + getName() + "," + roll +
	                "," + dept + "," + semester + "," + marks;
	        }
	    }

	    // Interface
	    interface Operations {
	        void add(Student s) throws Exception;
	        void view();
	        void search(int roll) throws Exception;
	        void delete(int roll) throws Exception;
	        void update(int roll, Student s) throws Exception;
	    }

	    // Student Manager
	    static class Manager implements Operations {
	        ArrayList<Student> list = new ArrayList<>();

	        Manager() { load(); }

	        public void add(Student s) throws Exception {
	            for (Student x : list)
	                if (x.getRoll() == s.getRoll())
	                    throw new Exception("Roll Already Exists!");

	            list.add(s);
	            save();
	            System.out.println("Student Added!");
	        }

	        public void view() {
	            if (list.isEmpty()) {
	                System.out.println("No Students Found!");
	                return;
	            }
	            for (Student s : list) s.display();
	        }

	        public void search(int roll) throws Exception {
	            for (Student s : list)
	                if (s.getRoll() == roll) {
	                    s.display();
	                    return;
	                }
	            throw new Exception("Student Not Found!");
	        }

	        public void delete(int roll) throws Exception {
	            for (Student s : list)
	                if (s.getRoll() == roll) {
	                    list.remove(s);
	                    save();
	                    System.out.println("Student Deleted!");
	                    return;
	                }
	            throw new Exception("Student Not Found!");
	        }

	        public void update(int roll, Student s) throws Exception {
	            for (int i = 0; i < list.size(); i++) {
	                if (list.get(i).getRoll() == roll) {
	                    for (Student x : list)
	                        if (x.getRoll() == s.getRoll() &&
	                            x.getRoll() != roll)
	                            throw new Exception("Roll Already Exists!");

	                    list.set(i, s);
	                    save();
	                    System.out.println("Student Updated!");
	                    return;
	                }
	            }
	            throw new Exception("Student Not Found!");
	        }

	        // File Handling
	        void save() {
	            try (PrintWriter p = new PrintWriter("students.txt")) {
	                for (Student s : list) p.println(s.toFile());
	            } catch (IOException e) {
	                System.out.println("File Error!");
	            }
	        }

	        void load() {
	            try (BufferedReader b = new BufferedReader(
	                    new FileReader("students.txt"))) {
	                String line;
	                while ((line = b.readLine()) != null) {
	                    String[] d = line.split(",", -1);
	                    if (d.length == 6)
	                        list.add(new Student(
	                            Integer.parseInt(d[0]), d[1],
	                            Integer.parseInt(d[2]), d[3], d[4],
	                            Double.parseDouble(d[5])));
	                }
	            } catch (FileNotFoundException e) {
	                // First Run
	            } catch (IOException | NumberFormatException e) {
	                System.out.println("File Reading Error!");
	            }
	        }
	    }

	    // Main Method
	    public static void main(String[] args) {
	        Manager m = new Manager();

	        while (true) {
	            System.out.println("\n1.Add  2.View  3.Search");
	            System.out.println("4.Update  5.Delete  6.Exit");
	            System.out.print("Enter Choice: ");

	            try {
	                int ch = Integer.parseInt(sc.nextLine());

	                if (ch == 6) break;

	                if (ch == 2) {
	                    m.view();
	                    continue;
	                }

	                if (ch == 3 || ch == 5) {
	                    System.out.print("Enter Roll: ");
	                    int r = Integer.parseInt(sc.nextLine());
	                    if (ch == 3) m.search(r);
	                    else m.delete(r);
	                    continue;
	                }

	                if (ch == 1 || ch == 4) {
	                    int old = 0;
	                    if (ch == 4) {
	                        System.out.print("Old Roll: ");
	                        old = Integer.parseInt(sc.nextLine());
	                    }

	                    System.out.print("ID: ");
	                    int id = Integer.parseInt(sc.nextLine());

	                    System.out.print("Name: ");
	                    String name = sc.nextLine();

	                    System.out.print("Roll: ");
	                    int roll = Integer.parseInt(sc.nextLine());

	                    System.out.print("Department: ");
	                    String dept = sc.nextLine();

	                    System.out.print("Semester: ");
	                    String sem = sc.nextLine();

	                    System.out.print("Marks: ");
	                    double marks = Double.parseDouble(sc.nextLine());

	                    if (id <= 0 || roll <= 0 || marks < 0 ||
	                        marks > 100 || name.trim().isEmpty() ||
	                        dept.trim().isEmpty() || sem.trim().isEmpty())
	                        throw new Exception("Invalid Student Data!");

	                    Student s = new Student(
	                        id, name, roll, dept, sem, marks);

	                    if (ch == 1) m.add(s);
	                    else m.update(old, s);
	                } else {
	                    System.out.println("Invalid Choice!");
	                }

	            } catch (Exception e) {
	                System.out.println("Error: " + e.getMessage());
	            }
	        }

	        System.out.println("Program Ended!");
	    }
	}

