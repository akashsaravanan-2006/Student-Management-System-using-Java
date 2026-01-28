package bean;

import javax.xml.crypto.dsig.spec.XSLTTransformParameterSpec;
import java.util.List;

public class Student {
    private long rollNumber;
    private String name;
    private String address;
    private String subject;
    List<Integer>mark;

    public Student( long rollNumber, String name, String address, String subject,List<Integer> mark) {
        this.mark = mark;
        this.subject = subject;
        this.address = address;
        this.name = name;
        this.rollNumber = rollNumber;
    }

    public Student() {
    }

    public long getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(long rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public List<Integer> getMark() {
        return mark;
    }

    public void setMark(List<Integer> mark) {
        this.mark = mark;
    }

    @Override
    public String toString() {
        return "Student{" +
                "rollNumber=" + rollNumber +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", subject='" + subject + '\'' +
                ", mark=" + mark +
                '}';
    }
}

