package com.zlf.studentsystem;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        ArrayList<User> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        loop:
        while (true) {
            System.out.println("欢迎来到学生管理系统");
            System.out.println("请输入你的选择(1.注册、2.登录、3.忘记密码、4退出)：");
            String choose = sc.next();
            switch (choose) {
                case "1" -> register(list);
                case "2" -> login(list);
                case "3" -> forgetCode(list);
                case "4" -> {
                    System.out.println("退出");
                    System.exit(0);
                }
                default -> System.out.println("没有这个选项，请重新输入：");

            }
        }


    }

    //忘记密码：

//2，键盘录入身份证号码和手机号码
//3，判断当前用户的身份证号码和手机号码是否一致，如果一致，则提示输入密码，进行修改。
// 如果不一致，则提示：账号信息不匹配，修改失败。
    private static void forgetCode(ArrayList<User> list) {
        Scanner sc=new Scanner(System.in);
        //1，键盘录入用户名，判断当前用户名是否存在，如不存在，直接结束方法，并提示：未注册
        System.out.println("请输入用户名:");
        String username = sc.next();
        //再判断用户名和密码是否正确，有3次机会
        //用户名如果未注册，直接结束方法，并提示：用户名未注册，请先注册
        boolean flag = containUser(list, username);
        //用户已经在集合中（true），不能重复添加,用户不在集合中(没注册过)，返回的是false，false的时候才可以注册
        if (!flag) {
            System.out.println("用户名未注册，请先注册");
            return;
        }


        //3，判断当前用户的身份证号码和手机号码是否一致，如果一致，则提示输入密码，进行修改。
        System.out.println("输入身份证号：");
        String idCard=sc.next();
        boolean flag1=containIdCard(list,idCard);
        System.out.println("输入电话号码：");
        String phone =sc.next();
        boolean flag2=containPhone(list,phone);
        //电话号码和身份信息都存在，再修改密码
        if(flag1&&flag2){
            System.out.println("新密码：");
            String newCode1=sc.next();
            System.out.println("再次输入密码：");
            String newCode2=sc.next();
            if(newCode1.equals(newCode2)) {
                //获取用户所在索引
                int index = getIndex(list, username);
                if (index >= 0) {
                    User u = list.get(index);
                    u.setPassword(newCode1);
                }
            }else{
                System.out.println("两次密码不一致");
            }
        }else{
            // 如果不一致，则提示：账号信息不匹配，修改失败。
            System.out.println("账号信息不匹配，修改失败");

        }


    }

    private static int getIndex(ArrayList<User> list, String username) {
        for (int i = 0; i < list.size(); i++) {
            User u=list.get(i);
            String name=u.getUsername();
            if(username.equals(name)){
                return i;
            }
        }
      return -1;
    }

    private static boolean containPhone(ArrayList<User> list, String phone) {
        User u;
        for (int i = 0; i < list.size(); i++) {
            u = list.get(i);
            String number= u.getPhoneNumber();
            if(phone.equals(number)){
                return true;
            }
        }
        return false;
    }

    private static boolean containIdCard(ArrayList<User> list, String idCard) {
        User u;
        for (int i = 0; i < list.size(); i++) {
            u = list.get(i);
           String number= u.getIdNumber();
            if(idCard.equals(number)){
                return true;
            }
        }
        return false;
    }


    //登录功能：
    private static void login(ArrayList<User> list) {
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 3; i++) {
            //1，键盘录入用户名
            System.out.println("请输入用户名:");
            String username = sc.next();

            //再判断用户名和密码是否正确，有3次机会
            //用户名如果未注册，直接结束方法，并提示：用户名未注册，请先注册
            boolean flag = containUser(list, username);
            //用户已经在集合中（true），不能重复添加,用户不在集合中(没注册过)，返回的是false，false的时候才可以注册
            if (!flag) {
                System.out.println("用户名未注册，请先注册");
                return;
            }

            //2，键盘录入密码
            System.out.println("请输入密码:");
            String password = sc.next();
            //判断密码是否正确
            boolean flag4 = passwordCheck(list, password);
            if (!flag4) {
                if (i == 2) {
                    System.out.println("您的账户被锁定！");
                    return;
                } else {
                    System.out.println("密码错误，您还有" + (2 - i) + "次机会,重新输入：");
                    continue;
                }
            }


            //生成验证码
            String s = creatSecurityCode();
            System.out.println("验证码：" + s);
            //3，键盘录入验证码
            System.out.println("请输入验证码:");
            String securityCode = sc.next();

            //判断验证码是否正确，如不正确，重新输入
            if (!(s.equalsIgnoreCase(securityCode))) {
                if (i == 2) {
                    System.out.println("您的账户被锁定！");
                    return;
                } else {
                    System.out.println("验证码错误，您还有" + (2 - i) + "次机会,重新输入：");
                    continue;
                }
            }
            //三个条件判断都通过了，就跳出循环
            break;
        }
        System.out.println("登陆成功！");
        StudentTest st=new StudentTest();
        st.startStudentSystem();



    }

    private static boolean passwordCheck(ArrayList<User> list, String password) {
        User u;
        for (int i = 0; i < list.size(); i++) {
            u = list.get(i);
            String p = u.getPassword();
            if (password.equals(p)) {
                return true;
            }
        }
        return false;

    }


    //生成验证码
    private static String creatSecurityCode() {
        StringBuilder sb = new StringBuilder();
        //长度为5，由4位大写或者小写字母和1位数字组成，同一个字母可重复,数字可以出现在任意位置
        ArrayList<Character> list = new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            list.add((char) ('a' + i));
            list.add((char) ('A' + i));
        }
        //4个字母，可重复
        Random r = new Random();

        for (int i = 0; i < 4; i++) {

            int index = r.nextInt(list.size());
            //生成4个随机字母
            sb.append(list.get(index));
        }

        //生成1个0~9的数字
        int number = r.nextInt(10);
        sb.append(number);
        // StringBuilder转字符类型
        String code = sb.toString();
        //打乱4个字母和1个数字的顺序
        char[] arr = code.toCharArray();
        //获得最后一个数组的索引
        int end = arr.length - 1;
        //获得整个验证码中某个字符的索引
        int randonIndex = r.nextInt(5);
        //交换数字和字母的顺序
        char temp = arr[randonIndex];
        arr[randonIndex] = arr[end];
        arr[end] = temp;
        return new String(arr);
    }


    //注册功能
    public static void register(ArrayList<User> list) {
        Scanner sc = new Scanner(System.in);
        //1，用户名需要满足以下要求：用户名唯一;用户名长度必须在3-15位之间;只能是字母加数字的组合，但是不能是纯数字
        String name;
        while (true) {
            System.out.println("请输入用户名：");
            name = sc.next();
            boolean format = userFormatCheck(list, name);
            if (!format) {
                System.out.println("用户名格式不正确，请重新输入：");
                continue;
            }
            //用户已经在集合中（true），不能重复添加,用户不在集合中(没注册过)，返回的是false，false的时候才可以注册
            boolean flag = containUser(list, name);
            //用户名唯一
            if (!flag) {
                //用户不在集合中（false），可以添加
                System.out.println("用户名可用！");
                break;
            } else {
                //用户已经在集合中（false），不能重复添加
                System.out.println("用户已存在,请重新输入：");
                continue;
            }

        }

        //2，密码键盘输入两次，两次一致才可以进行注册。
        String code = null;
        for (int i = 0; i < 3; i++) {
            System.out.println("请输入密码：");
            code = sc.next();
            System.out.println("请再次输入密码：");
            String againCode = sc.next();
            if (code.equals(againCode)) {
                System.out.println("密码符合要求");
                break;
            } else {
                if (i == 2) {
                    System.out.println("账户被锁定");
                    return;
                } else {
                    System.out.println("两次密码输入不一致，您还有" + (2 - i) + "次机会");
                }
            }
        }

        //3，身份证号码需要验证。长度为18位，不能以0为开头，前17位，必须都是数字，最为一位可以是数字，
        // 也可以是大写x或小写x 
        String idNumber;
        while (true) {
            System.out.println("请输入身份证号码:");

            idNumber = sc.next();
            boolean flag = idCardCheck(list, idNumber);
            if (flag == false) {
                System.out.println("身份证号码格式不对，请重新输入：");
                continue;
            } else {
                System.out.println("身份证号码核验通过！");
                break;
            }
        }
        String phone;
        while (true) {
            //4，手机号验证。长度为11位，不能以0为开头，必须都是数字
            System.out.println("请输入手机号：");

            phone = sc.next();
            boolean flag = phoneCheck(list, phone);
            if (flag) {
                System.out.println("电话号码符合要求");
                break;
            } else {
                System.out.println("手机号输入错误，请重新输入：");
            }
        }
        User u = new User(name, code, idNumber, phone);
        //把用户对象添加到集合中
        list.add(u);
        System.out.println("注册成功");

        //遍历集合
        printList(list);

    }

    private static void printList(ArrayList<User> list) {
        System.out.println("用户名\t密码\t身份证号码\t手机号码");
        User u;
        for (int i = 0; i < list.size(); i++) {
            u = list.get(i);
            System.out.println(u.getUsername() + "\t" + u.getPassword() + "\t" + u.getIdNumber() + "\t" + u.getPhoneNumber());
        }
    }

    //4，手机号验证。长度为11位，不能以0为开头，必须都是数字
    private static boolean phoneCheck(ArrayList<User> list, String phone) {
        if (phone.length() != 11) {
            return false;
        }

        char[] arr = phone.toCharArray();
        char first = phone.charAt(0);
        if (first == '0') {
            return false;
        }
        for (int i = 0; i < arr.length; i++) {
            if (!(arr[i] >= '0' && arr[i] <= '9')) {
                return false;
            }

        }
        return true;
    }


    //3，身份证号码需要验证。长度为18位，不能以0为开头，前17位，必须都是数字，最为一位可以是数字，
    // 也可以是大写x或小写x
    private static boolean idCardCheck(ArrayList<User> list, String idNumber) {
        //身份证号码长度为18位
        if (idNumber.length() != 18) {
            return false;
        }
        //身份证号码不能以0为开头
        char first = idNumber.charAt(0);
        if (first == '0') {
            return false;
        }
        char[] arr = idNumber.toCharArray();
        //身份证号码前17位，必须都是数字
        for (int i = 0; i < 17; i++) {
            if (!(arr[i] >= '0' && arr[i] <= '9')) {
                return false;
            }
        }
        int end = arr.length - 1;
        if (!((arr[end] >= '0' && arr[end] <= '9') || arr[end] == 'X' || arr[end] == 'x')) {
            return false;
        }
        return true;
    }

    private static boolean userFormatCheck(ArrayList<User> list, String name) {

        //用户名长度必须在3-15位之间
        if (!(name.length() >= 3 && name.length() <= 15)) {
            return false;

        }
//            System.out.println("用户名长度合法");

        //只能是字母加数字的组合，但是不能是纯数字
        for (int i = 0; i < name.length(); i++) {
            char ch = name.charAt(i);
            //只能是字母加数字的组合
            if (!((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9'))) {
                return false;
            }
        }

//      //判断输入的name是不是纯数字，如果是则返回false
//
        boolean flag2 = false;
        for (int i = 0; i < name.length(); i++) {
            char ch = name.charAt(i);
            if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
                flag2 = true;
                break;
            }
        }
        if (!flag2) {
            return false;
        }

        return true;
    }

    private static boolean containUser(ArrayList<User> list, String name) {
        String username;
        for (int i = 0; i < list.size(); i++) {
            User u = list.get(i);
            username = u.getUsername();
            if (name.equals(username)) {
                return true;//用户已经在集合中（true），不能重复添加
            }
        }
        return false;//用户不在集合中（false），可以添加
    }


}

