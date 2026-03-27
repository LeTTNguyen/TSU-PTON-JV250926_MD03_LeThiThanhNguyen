package entity;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Degree {
    private int degree_id ;
    private String degree_name;
    private String emp_id;
    private LocalDateTime degree_date;
    private String school_name;
    private int degree_year;
    private String degree_classification;

    public Degree() {
    }

    public Degree(String degree_name, String emp_id, LocalDateTime degree_date, String school_name, int degree_year, String degree_classification) {
        this.degree_name = degree_name;
        this.emp_id = emp_id;
        this.degree_date = degree_date;
        this.school_name = school_name;
        this.degree_year = degree_year;
        this.degree_classification = degree_classification;
    }

    public int getDegree_id() {
        return degree_id;
    }

    public void setDegree_id(int degree_id) {
        this.degree_id = degree_id;
    }

    public String getDegree_name() {
        return degree_name;
    }

    public void setDegree_name(String degree_name) {
        this.degree_name = degree_name;
    }

    public String getEmp_id() {
        return emp_id;
    }

    public void setEmp_id(String emp_id) {
        this.emp_id = emp_id;
    }

    public LocalDateTime getDegree_date() {
        return degree_date;
    }

    public void setDegree_date(LocalDateTime degree_date) {
        this.degree_date = degree_date;
    }

    public String getSchool_name() {
        return school_name;
    }

    public void setSchool_name(String school_name) {
        this.school_name = school_name;
    }

    public int getDegree_year() {
        return degree_year;
    }

    public void setDegree_year(int degree_year) {
        this.degree_year = degree_year;
    }

    public String getDegree_classification() {
        return degree_classification;
    }

    public void setDegree_classification(String degree_classification) {
        this.degree_classification = degree_classification;
    }

    public void inputData(Scanner scanner) {
        System.out.print("Nhập tên bằng cấp: ");
        degree_name = scanner.nextLine();
        System.out.print("Nhập mã nhân viên: ");
        emp_id = scanner.nextLine();
        System.out.print("Nhập ngày cấp bằng (yyyy-MM-dd HH:mm:ss):  ");
        DateTimeFormatter dft = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        degree_date = LocalDateTime.parse(scanner.nextLine(), dft);
        System.out.print("Nhập tên trường cấp bằng: ");
        school_name = scanner.nextLine();
        System.out.print("Nhập năm cấp bằng: ");
        degree_year = Integer.parseInt(scanner.nextLine());
        System.out.print("Nhập xếp loại: ");
        degree_classification = scanner.nextLine();
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Tên bằng cấp: %s| Mã nhân viên: %s|" +
                " Ngày cấp bằng: %tF %tT| Tên trường cấp bằng: %s | Năm cấp bằng: %d| Xếp loại: %s\n",
                this.degree_id,this.degree_name,this.emp_id,this.degree_date,this.degree_date,this.school_name,this.degree_year,this.degree_classification);
    }
}
