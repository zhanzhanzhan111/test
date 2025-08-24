package com.zlf.studentsystem;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentTest {
    public static void startStudentSystem() {
        Scanner sc = new Scanner(System.in);

        ArrayList<Student> list = new ArrayList<>();
        loop:
        while (true) {
            System.out.println("——————————欢迎来到学生管理系统——————————");
            System.out.println("1.增加学生");
            System.out.println("2.删除学生");
            System.out.println("3.修改学生");
            System.out.println("4.查询学生");
            System.out.println("5.退出");
            System.out.println("请输入你的选择：");

            String choose = sc.next();
            switch (choose) {
                case "1" -> addStudent(list);
                case "2" -> deleteStudent(list);
                case "3" -> updateStudent(list);
                case "4" -> selectStudent(list);
                case "5" -> {
                    System.out.println("退出");
                    // break loop;
                    System.exit(0);
                }
                default -> System.out.println("没有这个选项，请重新输入：");
            }
        }
    }

    //添加功能：
    //键盘录入每一个学生信息并添加，需要满足以下要求：
    //·id唯一
    //id 姓名 年龄 家庭住址
    public static void addStudent(ArrayList<Student> list) {
        Student s = new Student();
        Scanner sc = new Scanner(System.in);
        String id;
        while (true) {
            System.out.println("请输入id:");
            id = sc.next();
            boolean flag = containId(list, id);
//            System.out.println(flag);
            //id重了(id存在)，返回true，id不存在，返回false
            if (flag) {
                System.out.println("id已存在，请重新输入：");
            } else {
                s.setId(id);
                break;

            }
        }
        System.out.println("请输入姓名:");
        s.setName(sc.next());
        System.out.println("请输入年龄:");
        s.setAge(sc.nextInt());
        System.out.println("请输入家庭住址:");
        s.setAddress(sc.next());
        list.add(s);

    }

    public static boolean containId(ArrayList<Student> list, String id) {
        for (int i = 0; i < list.size(); i++) {
            Student s = list.get(i);
            String existId = s.getId();
            //id重了(id存在)，返回true，id不存在，返回false
            if (id.equals(existId)) {
                return true;
            }
        }
        return false;

    }

    //删除功能：
    //键盘录入要删除的学生id，需要满足以下要求：
    public static void deleteStudent(ArrayList<Student> list) {
        Scanner sc = new Scanner(System.in);
        System.out.println("输入要删除学生的id:");
        String deleteId = sc.next();
        int index = getIndex(list, deleteId);
        //学生存在
        if(index>=0){
            String  sid=list.get(index).getId();
            list.remove(index);
            System.out.println("id为："+sid+"的学生已删除");
        }else{
            //·id不存在，需要提示不存在，并回到初始菜单
            System.out.println("学生不存在，删除失败！");
        }
    }


    //修改功能
    public static void updateStudent(ArrayList<Student> list) {
        Scanner sc = new Scanner(System.in);
        //键盘录入要修改的学生id
        System.out.println("输入要修改学生的id:");
        String updateId = sc.next();
        //判断id是否存在
        int updateIndex=getIndex(list,updateId);
        if(updateIndex>=0){
            //·id存在，继续录入其他信息
            Student s=list.get(updateIndex);
            System.out.println("更新id：");
            s.setId(sc.next());
            System.out.println("更新姓名：");
            s.setName(sc.next());
            System.out.println("更新年龄：");
            s.setAge(sc.nextInt());
            System.out.println("更新地址：");
            s.setAddress(sc.next());
        }else{
            //·id不存在，需要提示不存在，并回到初始菜单
            System.out.println("学生不存在，更新失败！");

        }

    }


    //删除，修改要返回索引
    public static int getIndex(ArrayList<Student> list, String deleteId) {

        for (int i = 0; i < list.size(); i++) {
            Student s = list.get(i);
            String id = s.getId();
            //·id存在,返回要操作（删除、修改）索引
            if (deleteId.equals(id)){
             return i;
            }
        }
        //·id不存在，返回不存在的索引-1
        return -1;

    }

    //查询功能：
    //打印所有的学生信息，需要满足以下要求
    //·如果没有学生信息，提示：当前无学生信息，请添加后再查询
    //·如果有学生信息，需要按照以下格式输出。（不用过于纠结对齐的问题）
    //id 姓名 年龄 家庭住址
    //heima001 张三 23 南京
    //heima002 李四 24 北京
    //heima003 王五 25 广州
    //heima004 赵六 26 深圳
    public static void selectStudent(ArrayList<Student> list) {
        if (list.size() == 0) {
            System.out.println("当前无学生信息，请添加后再查询");
            return;
        }
        System.out.println("id\t姓名\t年龄\t家庭住址");
        for (int i = 0; i < list.size(); i++) {
            Student s = list.get(i);
            System.out.println(s.getId() + "\t" + s.getName() + "\t" + s.getAge() + "\t" + s.getAddress());

        }

    }


}

