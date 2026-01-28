package service;

import bean.Student;
import exception.StudentDoesntExist;

import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;

import static java.lang.reflect.Array.get;

public class StudentManagementSystem implements StudentMgmtInterface{
    List<Student> st=new ArrayList<>();
    public boolean addStudent(Student s)
    {
       return st.add(s);
    }
    public boolean deleteStudent(long rollNo) throws StudentDoesntExist
    {
        int f=0;
        for(Student k:st)
            if(k.getRollNumber()==rollNo)
            {
                st.remove(st.indexOf(k));
                f=1;
                break;
            }
        if(f==1)
            return true;
        else
            throw new StudentDoesntExist("Student Does Not Exist");
    }
    public void listStudent()
    {
        for(Student k:st)
        {
            System.out.println( "Name : "+(k.getName()));
            System.out.println( "Address : "+(k.getAddress()));
            System.out.println( "Subject : "+(k.getSubject()));
            System.out.println( "Mark : "+(k.getMark()));
        }
    }
    public boolean updateStudent(long rollNo, Student std) throws StudentDoesntExist
    {
        int f=0;
            for(Student k:st)
                if(k.getRollNumber()==rollNo)
                {
                        st.add(std);
                        f=1;
                        break;
                }
            if(f==1)
            return true;
            else
                throw new StudentDoesntExist("Student Does Not Exist");
    }
    public Student findTopper()
    {
        int grt=Integer.MIN_VALUE;
        int s,i=0;
        for(Student k:st)
        {
            s=0;
            for(Integer m:k.getMark())
                s=s+m;
            if(s>grt)
            {
                grt = s;
                i = st.indexOf(k);
            }
        }
        return st.get(i);

    }

}
