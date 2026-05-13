package session08;

public class RikkeiEducation {
    /*
    *   cntVisited thuộc phạm vi của lớp RikkeiEducation, chứ không thuộc đối tượng
    *   Khởi tạo 1 lần duy nhất khi lớp RikkeiEducation được gọi lần đầu tiên, lưu giá trị vào
    *   static pool
    *   Giá trị của cntVisited được sử dụng chung cho tất cả các đối tượng được khởi tạo từ RikkeiEducation
    * */
    public static int cntVisited = 0;


    public void visiteWebsite() {
        cntVisited++;
    }
    /*
    * Trong phương thức static chỉ gọi được các phương thức static khác
    * */
    public static void hello(){
        System.out.println("Xin chào các bạn");
    }
}
