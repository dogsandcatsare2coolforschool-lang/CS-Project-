import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class Main {
    static ArrayList<Student> Studentsfile = new ArrayList<>();

    public static void main(String[] args) {
        checkifotherexists();

        String prompt = """
                    Choose one option:
                    1. Show all student
                    2. Call singler student info
                    3. Add a student
                    4. Delete a student
                    5. Exit
                """;
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println(prompt);
            int num = scanner.nextInt();
            if (num < 1 || num > 5) {
                continue;
            }
            if (num == 1) {
                // show all
                showAllStudents();
            } else if (num == 2) {
                callStudent();
            } else if (num == 3) {
                // add student
                addStudent();
            } else if (num == 4) {
                // delete student
                deleteStudent();
            } else {
                System.out.println("Exit...");
                break;
            }
        }
        scanner.close();

    }

    private static void showAllStudents() {
        try {

            Path filePath = Path.of("StudentsRecords.txt");

            String clear = "";
            Files.writeString(filePath, clear);
            for (int LI = 0; LI < Studentsfile.size(); LI++) {

                String NewStudent = Studentsfile.get(LI).getId() + "," + Studentsfile.get(LI).getName() + ","
                        + Studentsfile.get(LI).getGrade() + "\n";

                Files.writeString(filePath, NewStudent,
                        StandardOpenOption.CREATE, StandardOpenOption.APPEND);

            }
            System.out.println("File written successfully!");
        } catch (FileNotFoundException a) {
            System.out.println("file not found?");
        } catch (IOException b) {
            System.out.println("Fail to read");
        }
        try {
            File file = new File("StudentsRecords.txt");
            Scanner scanfile = new Scanner(file);
            System.out.println("");
            while (scanfile.hasNextLine()) {
                String line = scanfile.nextLine();
                System.out.println(line);
            }
            scanfile.close();
        } catch (FileNotFoundException a) {
            System.out.println("file not found?");
        }
    }

    private static void callStudent() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Call a student info by Entering there Id ");
        int get = scan.nextInt();
        for (Student s : Studentsfile) {
            if (s.getId() == get) {
                System.out.println("this Id belongs to " + s.getName() + " they have a grade of " + s.getGrade() + "%");
            }
        }
    }

    private static void addStudent() {
        Scanner scanstudent = new Scanner(System.in);
        Student newstudent = new Student();
        System.out.println("Enter the new students credentials.");
        System.out.println("Name");
        String nombre = scanstudent.nextLine();
        newstudent.SetName(nombre);
        System.out.println("ID");
        int i = scanstudent.nextInt();
        while (isidtaken(i)) {
            System.out.println("The Id you enterd is already taken enter somthing else.");
            i = scanstudent.nextInt();
        }
        newstudent.SetID(i);

        System.out.println("Grade");
        int g = scanstudent.nextInt();
        newstudent.SetGrade(g);
        Studentsfile.add(newstudent);
        try {

            Path filePath = Path.of("StudentsRecords.txt");

            String clear = "";
            Files.writeString(filePath, clear);
            for (int LI = 0; LI < Studentsfile.size(); LI++) {

                String NewStudent = Studentsfile.get(LI).getId() + "," + Studentsfile.get(LI).getName() + ","
                        + Studentsfile.get(LI).getGrade() + "\n";

                Files.writeString(filePath, NewStudent,
                        StandardOpenOption.CREATE, StandardOpenOption.APPEND);

            }
            System.out.println("File written successfully!");
        } catch (FileNotFoundException a) {
            System.out.println("file not found?");
        } catch (IOException b) {
            System.out.println("Fail to read");
        }
    }

    private static void deleteStudent() {
        System.out.println("Type the students ID");
        Scanner delete = new Scanner(System.in);
        if (delete.hasNextInt()) {
            int ed = delete.nextInt();
            for (int w = 0; w < Studentsfile.size(); w++) {
                if (ed == Studentsfile.get(w).getId()) {
                    Studentsfile.remove(w);
                }
            }
        }
        try {

            Path filePath = Path.of("StudentsRecords.txt");

            String clear = "";
            Files.writeString(filePath, clear);
            for (int LI = 0; LI < Studentsfile.size(); LI++) {

                String NewStudent = Studentsfile.get(LI).getId() + "," + Studentsfile.get(LI).getName() + ","
                        + Studentsfile.get(LI).getGrade() + "\n";

                Files.writeString(filePath, NewStudent,
                        StandardOpenOption.CREATE, StandardOpenOption.APPEND);

            }
            System.out.println("File written successfully!");
        } catch (FileNotFoundException a) {
            System.out.println("file not found?");
        } catch (IOException b) {
            System.out.println("Fail to read");
        }
    }

    public void addstudent(Student adstu) {
        Studentsfile.add(adstu);
    }

    public static boolean isidtaken(int id) {
        for (Student s : Studentsfile) {
            if (s.getId() == id) {
                return true;
            }
        }
        return false;
    }

    public static void checkifotherexists() {
        Path file = Path.of("StudentsRecords.txt");
        try {
            for (String line : Files.readAllLines(file)) {
                String[] segments = line.split(",");
                if (segments.length != 3) {
                    continue;
                }

                Student oldstudents = new Student();
                oldstudents.SetID(Integer.parseInt(segments[0]));
                oldstudents.SetName(segments[1]);
                oldstudents.SetGrade(Integer.parseInt(segments[2]));
                Studentsfile.add(oldstudents);
            }
        } catch (IOException c) {
            System.out.println("couldn't read");
        }

        try {

            Path filePath = Path.of("StudentsRecords.txt");

            String clear = "";
            Files.writeString(filePath, clear);
            for (int LI = 0; LI < Studentsfile.size(); LI++) {

                String NewStudent = Studentsfile.get(LI).getId() + "," + Studentsfile.get(LI).getName() + ","
                        + Studentsfile.get(LI).getGrade() + "\n";

                Files.writeString(filePath, NewStudent,
                        StandardOpenOption.CREATE, StandardOpenOption.APPEND);

            }
            System.out.println("File written successfully!");
        } catch (FileNotFoundException a) {
            System.out.println("file not found?");
        } catch (IOException b) {
            System.out.println("Fail to read");
        }

    }

}