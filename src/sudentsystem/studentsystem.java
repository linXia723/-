package sudentsystem;
import java.util.ArrayList;
import java.util.Scanner;
public class studentsystem {
    public static void main(String[] args) {
        ArrayList<student> list = new ArrayList<>();
        loop:while (true) {
            System.out.println("---------Welcome to student manage System-------");
            System.out.println("1.adding student");
            System.out.println("2.deleting student");
            System.out.println("3.updating student");
            System.out.println("4.query student");
            System.out.println("5.exiting program");
            System.out.println("please enter your choice:");
            Scanner sc = new Scanner(System.in);
            String choice = sc.next();
            switch (choice) {
                case "1":
                    addStudent(list);
                    break;
                case "2":
                    deleteStudent(list);
                    break;
                case "3":
                    updateStudent(list);
                    break;
                case "4":
                    queryStudent(list);
                    break;
                case "5":
                    System.out.println("exiting program");
                    break loop;
                    //System.exit(status:0)
                    // 虚拟机停止运行
                default:
                    System.out.println("wrong choice");
                    break;
            }
        }
    }

    //adding students
    public static void addStudent(ArrayList<student> list) {
        student s = new student();
        Scanner sc = new Scanner(System.in);
        String id = null;
        while (true) {
            System.out.println("Enter student id:");
            id = sc.next();
            boolean flag = contains(list, id);
            if (flag) {
                //已存在
                System.out.println("StudentId already exists");
            } else {
                //不存在
                s.setId(id);
                break;
            }
        }


        System.out.println("Enter student name:");
        String name = sc.next();
        s.setName(name);

        System.out.println("Enter student age:");
        int age = sc.nextInt();
        s.setAge(age);

        System.out.println("Enter student address:");
        String address = sc.next();
        s.setAddress(address);
        //添加集合
        list.add(s);
        //添加成功
        System.out.println("success");
    }
    //adding students
    public static void deleteStudent(ArrayList<student> list) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter student id:");
        String id = sc.next();
        //找
        int index = getIndex(list, id);
        //判断存在/不存在
        if (index >=0) {
            list.remove(index);
            System.out.println("success");
        }
        else {
            System.out.println("false,studentId not found");
        }

    }
    //update students
    public static void updateStudent(ArrayList<student> list) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter student id:");
        String id = sc.next();
        int index = getIndex(list, id);
        if (index == -1) {
            System.out.println("studentId not found.Please try again.");
            return;
        }
        student stu = list.get(index);
        System.out.println("Enter student name:");
        String newname = sc.next();
        stu.setName(newname);

        System.out.println("Enter student age:");
        int newage = sc.nextInt();
        stu.setAge(newage);

        System.out.println("Enter student address:");
        String newaddress = sc.next();
        stu.setAddress(newaddress);

        System.out.println("success");
    }
    //query students
    public static void queryStudent(ArrayList<student> list) {
        System.out.println("querying student");
        if (list.size() == 0) {
            System.out.println("nothing to query");
            return;
        }
        //表头
        System.out.println("id\t\tname\tage\taddress");

        //有数据
        for (int i = 0; i < list.size(); i++) {
            student stu = list.get(i);
            System.out.println(stu.getId() + "\t\t" + stu.getName() + "\t\t" + stu.getAge() + "\t\t" + stu.getAddress());
        }




    }



    //id是否存在
    public static boolean contains(ArrayList<student> list, String id) {
//        for (int i = 0; i < list.size(); i++) {
//            student stu = list.get(i);
//            String sid = stu.getId();
//            if (sid.equals(id)) {
//                return true;
//            }
//        }
//        return false;
        return getIndex(list, id)>=0;
    }

    //id获取索引
    public static int getIndex(ArrayList<student> list, String id) {
        //遍历集合
        for (int i = 0; i < list.size(); i++) {
            //找到对象
            student stu = list.get(i);
            //获取id
            String sid = stu.getId();
            //进行比较
            if (sid.equals(id)) {
                //一样则返回索引
                return i;
            }
        }
        //没找到，不存在
        return -1;
    }

}
