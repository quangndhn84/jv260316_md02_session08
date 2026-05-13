package practice;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Student {
    private String studentId;
    private String studentName;
    private int age;

    public Student() {
    }

    public Student(String studentId, String studentName, int age) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void inputData(Scanner scanner) {
        //Mã sinh viên có định dạng SVxx - xx là số, không được trùng lặp
        this.studentId = inputStudentId(scanner);
        System.out.println("Nhập vào tên sinh viên:");
        this.studentName = scanner.nextLine();
        //Tuổi sinh viên phải là số nguyên và có giá trị lớn hơn hoặc bằng 18
        this.age = inputAge(scanner);
    }

    public String inputStudentId(Scanner scanner) {
//        String studentIdRegex = "SV\\d{2}";
        String studentIdRegex = "SV[0-9]{2}";
        System.out.println("Nhập vào mã sinh viên:");
        do {
            String studentId = scanner.nextLine();
            if (Pattern.matches(studentIdRegex, studentId)) {
                //Kiểm tra có phải duy nhất không
                boolean isExists = false;//Không trùng
                for (int i = 0; i < StudentManagement.currentIndex; i++) {
                    if (StudentManagement.students[i].getStudentId().equals(studentId)) {
                        isExists = true;
                        break;
                    }
                }
                if (!isExists) {
                    return studentId;
                }
                System.err.println("Mã sinh viên đã tồn tại, vui lòng nhập lại");
            } else {
                System.err.println("Mã sinh viên không đúng định dạng, vui lòng nhập lại");
            }
        } while (true);
    }

    public int inputAge(Scanner scanner) {
        System.out.println("Nhập vào tuổi sinh viên:");
        do {
            if (scanner.hasNextInt()) {
                int studentId = Integer.parseInt(scanner.nextLine());
                if (studentId >= 18) {
                    return studentId;
                }
                System.err.println("Tuổi sinh viên phải lớn hơn hoặc bằng 18, vui lòng nhập lại");
            } else {
                scanner.nextLine();
                System.err.println("Tuổi sinh viên phải là số nguyên, vui lòng nhập lại");
            }
        } while (true);
    }

    public void displayData() {
        System.out.printf("Mã SV: %s - Tên SV: %s - Tuổi: %d\n",
                this.studentId, this.studentName, this.age);
    }
}
