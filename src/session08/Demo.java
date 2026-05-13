package session08;

public class Demo {
    public static void main(String[] args) {
        RikkeiEducation user1 = new RikkeiEducation();
        //cntVisited = 0 --> lưu vào static pool --> được các đối tượng sử dụng chung
        user1.visiteWebsite();
        //cntVisited = 1
        System.out.println("Số lượt truy cập của website sau khi user1 truy cập là: " + RikkeiEducation.cntVisited);//1
        RikkeiEducation user2 = new RikkeiEducation();
        //cntVisited = 1 ở trong static pool
        user2.visiteWebsite();
        //cntVisited = 2
        System.out.println("Số lượt truy cập của website sau khi user2 truy cập là: " + RikkeiEducation.cntVisited);//2
        RikkeiEducation user3 = new RikkeiEducation();
        //cntVisited = 2
        user3.visiteWebsite();
        //cntVisited = 3
        System.out.println("Số lượt truy cập của website sau khi user3 truy cập là: " + RikkeiEducation.cntVisited);//3
        RikkeiEducation.hello();
    }
}
