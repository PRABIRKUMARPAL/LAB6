public class UniversityMain {

    public static void main(String[] args) {

        University u = new University("KIIT University", "Bhubaneswar");
        u.createDepartment();
    }
}

class University {

    String universityName;
    String location;

    University(String name, String loc) {
        universityName = name;
        location = loc;
    }

    class Department {

        String deptName;
        String hodName;

        Department(String d, String h) {
            deptName = d;
            hodName = h;
        }

        void display() {

            System.out.println("University Name : " + universityName);
            System.out.println("Location : " + location);
            System.out.println("Department : " + deptName);
            System.out.println("HOD : " + hodName);
        }
    }

    void createDepartment() {

        Department d = new Department("CSE", "Dr. Rao");
        d.display();
    }
}
