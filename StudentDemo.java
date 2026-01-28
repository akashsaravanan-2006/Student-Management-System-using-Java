package test;

import bean.Student;
import service.StudentManagementSystem;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.*;

public class StudentDemo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
                StudentManagementSystem sms=new StudentManagementSystem();
                int ch=0;
                long roll=1120;
                do {
                    System.out.println("WELCOME TO STUDENT DASHBOAD");
                    System.out.println("1-------------> ADD STUDENT");
                    System.out.println("2-------------> REMOVE STUDENT");
                    System.out.println("3-------------> DISPLAY STUDENT");
                    System.out.println("4-------------> UPDATE STUDENT DETAILS");
                    System.out.println("5-------------> VIEW TOPPER STUDENT");
                    System.out.println("6-------------> EXIT");
                    System.out.println("ENTER YOUR CHOICE : ");
                    ch = sc.nextInt();
                    switch (ch) {
                        case 1:
                            List<Integer>mark=new ArrayList<>();
                            System.out.println("Enter Name : ");
                            String name=sc.next();
                            System.out.println("Enter Address : ");
                            String address=sc.next();
                            System.out.println("Enter Subject : ");
                            String sub=sc.next();
                            System.out.println("Enter you Mark");
                            for(int i=0;i<5;i++)
                            {
                                System.out.println("Enter "+(i+1)+" Mark : ");
                                int m=sc.nextInt();
                                mark.add(m);
                            }
                            Student s=new Student(roll,name,address,sub,mark);
                            roll++;
                            sms. addStudent(s);
                            System.out.println("SUCCESSFULLY ADDED");
                            System.out.println("Your Reg No: "+(roll));
                            roll++;
                            break;

                        case 2:
                            System.out.println("Enter Roll No : ");
                            long roll1=sc.nextInt();
                            sms.deleteStudent(roll1);
                            System.out.println("SUCCESSFULLY REMOVED");
                            break;

                        case 3:
                            sms.listStudent();
                            break;

                        case 4:
                            List<Integer>mark1=new ArrayList<>();
                            System.out.println("Enter Updated Reg No : ");
                            long reg=sc.nextLong();
                            System.out.println("Enter Name : ");
                            String name1=sc.next();
                            System.out.println("Enter Address : ");
                            String address1=sc.next();
                            System.out.println("Enter Subject : ");
                            String sub1=sc.next();
                            System.out.println("Enter you Mark");
                            for(int i=0;i<5;i++)
                            {
                                System.out.println("Enter "+(i+1)+" Mark : ");
                                int m=sc.nextInt();
                                mark1.add(m);
                            }
                            Student s1=new Student(reg,name1,address1,sub1,mark1);
                            sms.updateStudent(reg,s1);
                            System.out.println("SUCCESSFULLY UPDATED");
                            break;

                        case 5:
                            System.out.println(sms.findTopper());
                            break;

                        case 6:
                            break;

                        default:
                            System.out.println("Invalid Input !!!");


                    }
                }while(ch!=6);

    }
}
