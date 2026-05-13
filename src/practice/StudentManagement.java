package practice;

import java.util.Scanner;

public class StudentManagement {
    //Khai báo mảng sinh viên lưu trữ thông tin sinh viên
    /*
     * - Khai báo ngoài lớp --> toàn cục --> các phương thức trong lớp đều truy cập được
     * - public: truy cập ở mọi nơi
     * - static: thuộc lớp và có thể truy cập thông qua lớp
     * */
    public static Student[] students = new Student[1000];
    public static int currentIndex = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //Quản lý thông tin sinh viên, biết rằng hệ thống quản lý tối đa 1000 sinh viên
        do {
            System.out.println("*************MENU******************");
            System.out.println("1. Nhập thông tin sinh viên");
            System.out.println("2. Hiển thị thông tin sinh viên");
            System.out.println("3. Cập nhật thông tin sinh viên");
            System.out.println("4. Xóa thông tin sinh viên");
            System.out.println("5. Sắp xếp nhân viên theo tuổi giảm dần");
            System.out.println("6. Tìm kiếm sinh viên theo tên");
            System.out.println("7. Thoát");
            System.out.print("Lựa chọn của bạn:");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    //Nhập thông tin sinh viên nhiều lần, mỗi lần nhập với số lượng khác nhau
                    inputListStudent(scanner);
                    break;
                case 2:
                    displayListStudent();
                    break;
                case 3:
                    updateStudent(scanner);
                    break;
                case 4:
                    deleteStudent(scanner);
                    break;
                case 5:
                    sortStudentByAgeDESC();
                    break;
                case 6:
                    searchStudentByName(scanner);
                    break;
                case 7:
                    System.exit(0);
                default:
                    System.err.println("Vui lòng chọn từ 1-5");
            }
        } while (true);
    }

    //Phương thức cho nhập thông tin nhiều sinh viên
    public static void inputListStudent(Scanner scanner) {
        System.out.println("Nhập vào số lượng sinh viên cần nhập thông tin:");
        int n = Integer.parseInt(scanner.nextLine());
        for (int i = 0; i < n; i++) {
            students[currentIndex] = new Student();
            students[currentIndex].inputData(scanner);
            currentIndex++;
        }
    }

    public static void displayListStudent() {
        for (int i = 0; i < currentIndex; i++) {
            students[i].displayData();
        }
    }

    public static int getIndexById(String studentId) {
        for (int i = 0; i < currentIndex; i++) {
            if (students[i].getStudentId().equals(studentId)) {
                return i;
            }
        }
        return -1;
    }

    public static void updateStudent(Scanner scanner) {
        System.out.println("Nhập vào mã sinh viên cần cập nhật:");
        String studentId = scanner.nextLine();
        int indexUpdate = getIndexById(studentId);
        if (indexUpdate != -1) {
            //Tiến hành cập nhật
            boolean isNotExit = true;
            do {
                System.out.println("1. Cập nhật tên sinh viên");
                System.out.println("2. Cập nhật tuổi  sinh viên");
                System.out.println("3. Thoát");
                System.out.print("Lựa chọn của bạn:");
                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        System.out.println("Nhập vào tên mới của sinh viên:");
                        students[indexUpdate].setStudentName(scanner.nextLine());
                        break;
                    case 2:
                        System.out.println("Nhập vào tuổi mới của sinh viên:");
                        students[indexUpdate].setAge(Integer.parseInt(scanner.nextLine()));
                        break;
                    case 3:
                        isNotExit = false;
                        break;
                    default:
                        System.err.println("Vui lòng chọn từ 1-3");
                }

            } while (isNotExit);
        } else {
            System.err.println("Mã sinh viên không tồn tại");
        }
    }

    public static void deleteStudent(Scanner scanner) {
        System.out.println("Nhập vào mã sinh viên cần xóa:");
        String studentId = scanner.nextLine();
        int indexDelete = getIndexById(studentId);
        if (indexDelete == -1) {
            System.err.println("Mã sinh viên không tồn tại");
            return;
        }
        //Thực hiện xóa sinh viên
        for (int i = indexDelete; i < currentIndex - 1; i++) {
            students[i] = students[i + 1];
        }
        //Phần tử cuối chứa thông tin sinh viên = null
        students[currentIndex - 1] = null;
        currentIndex--;
    }

    public static void sortStudentByAgeDESC() {
        for (int i = 0; i < currentIndex - 1; i++) {
            for (int j = i + 1; j < currentIndex; j++) {
                if (students[i].getAge() < students[j].getAge()) {
                    Student temp = students[i];
                    students[i] = students[j];
                    students[j] = temp;
                }
            }
        }
        System.out.println("Đã sắp xếp xong các sinh viên theo tuổi giảm dần");
    }

    public static void searchStudentByName(Scanner scanner) {
        System.out.println("Nhập vào tên sinh viên cần tìm:");
        String studentNameSearch = scanner.nextLine();
        for (int i = 0; i < currentIndex; i++) {
            if (students[i].getStudentName().toLowerCase().contains(studentNameSearch.toLowerCase())) {
                students[i].displayData();
            }
        }
    }
}
