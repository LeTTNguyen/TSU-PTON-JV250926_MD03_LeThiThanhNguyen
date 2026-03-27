package presentation;

import business.DegreeBusiness;
import entity.Degree;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DegreeManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        do{
            System.out.println("*************DEGREES MANAGEMENT*************");
            System.out.println("1. Danh sách bằng cấp");
            System.out.println("2. Thêm mới một bằng cấp");
            System.out.println("3. Cập nhật bằng cấp");
            System.out.println("4. Xóa bằng cấp");
            System.out.println("5. Tìm kiếm bằng cấp theo tên");
            System.out.println("6. Thoát");
            try{
                System.out.print("Lựa chọn: ");
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice){
                    case 1:
                        displayDegrees();
                        break;
                    case 2:
                        addDegree(sc);
                        break;
                    case 3:
                        updateDegree(sc);
                        break;
                    case 4:
                        deleteDegree(sc);
                        break;
                    case 5:
                        searchDegreesByName(sc);
                        break;
                    case 6:
                        System.exit(0);
                    default:
                        System.out.println("Lựa chọn không hợp lệ.");
                }
            }catch(Exception e){
                System.out.println(e.getMessage());
            }
        }while(true);
    }

    public static void displayDegrees() throws SQLException, ClassNotFoundException {
        List<Degree> listDegrees = DegreeBusiness.getAllDegrees();
        if (!listDegrees.isEmpty()){
            listDegrees.forEach(System.out::println);
        }else{
            System.out.println("Danh sách trống.");
        }
    }

    public static void addDegree(Scanner sc) throws SQLException, ClassNotFoundException {
        Degree  degree = new Degree();
        degree.inputData(sc);
        boolean rs =  DegreeBusiness.addDegree(degree);
        if (rs){
            System.out.println("Thêm bằng cấp thành công.");
        }else{
            System.out.println("lỗi trong quá trình thêm.");
        }
    }

    public static void updateDegree (Scanner sc) throws SQLException, ClassNotFoundException {
        System.out.print("Nhập mã bằng cấp: ");
        int id = Integer.parseInt(sc.nextLine());
        Degree  degree = DegreeBusiness.getDegreeByDegreeId(id);
        if(degree!=null){
            boolean isExist = true;
            do{
                System.out.println("1. Cập nhật tên bằng cấp ");
                System.out.println("2. Cập nhật mã nhân viên ");
                System.out.println("3. Cập nhật ngày cấp bằng");
                System.out.println("4. Cập nhật tên trường cấp bằng");
                System.out.println("5. Cập nhật năm cấp bằng");
                System.out.println("6. Cập nhật xếp loại");
                System.out.println("7. Thoát");
                try{
                    System.out.print("Lựa chọn: ");
                    int choice =  Integer.parseInt(sc.nextLine());
                    switch (choice){
                        case 1:
                            System.out.print("Nhập tên bằng cấp mới: ");
                            degree.setDegree_name(sc.nextLine());
                            break;
                        case 2:
                            System.out.print("Nhập mã nhân viên mới:");
                            degree.setEmp_id(sc.nextLine());
                            break;
                        case 3:
                            DateTimeFormatter dft =  DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                            while(true){
                                try{
                                    System.out.print("Nhập ngày cấp bằng (yyyy-MM-dd HH:mm:ss): ");
                                    String dt  = sc.nextLine();
                                    degree.setDegree_date(LocalDateTime.parse(dt,dft));
                                    break;
                                }catch (Exception e){
                                    System.out.println("Sai định dạng. Vui lòng nhập lại.");
                                }
                            }
                            break;
                        case 4:
                            System.out.print("Nhập tên trường cấp bằng mới: ");
                            degree.setSchool_name(sc.nextLine());
                            break;
                        case 5:
                            System.out.print("Nhập năm cấp bằng mới: ");
                            degree.setDegree_year(Integer.parseInt(sc.nextLine()));
                            break;
                        case 6:
                            System.out.print("Nhập xếp loại mới: ");
                            degree.setDegree_classification(sc.nextLine());
                            break;
                        case 7:
                            isExist = false;
                    }
                }catch(Exception e){
                    System.out.println(e.getMessage());
                }
            }while(isExist);
            boolean rs = DegreeBusiness.updateDegree(degree);
            if (rs){
                System.out.println("Cập nhật thành công.");
            }else{
                System.out.println("Lỗi trong quá trình cập nhật.");
            }
        }else{
            System.out.println("Mã bằng cấp không tồn tại.");
        }
    }

    public static void deleteDegree(Scanner sc) throws SQLException, ClassNotFoundException {
        System.out.print("Nhập mã bằng cấp cần xóa: ");
        int id = Integer.parseInt(sc.nextLine());
        Degree  degree = DegreeBusiness.getDegreeByDegreeId(id);
        if(degree!=null){
            boolean rs = DegreeBusiness.deleteDegree(id);
            if (rs){
                System.out.println("Xóa bằng cấp thành công");
            }else{
                System.out.println("lỗi trong quá trình xóa.");
            }
        }else{
            System.out.println("Mã bằng cấp không tồn tại.");
        }
    }

    public static void searchDegreesByName(Scanner sc) throws SQLException, ClassNotFoundException {
        System.out.print("Nhập tên bằng cấp cần tìm: ");
        String name =  sc.nextLine();
        if(name.trim().isEmpty()){
            System.out.println("Bạn chưa nhập");
        }else{
            List<Degree> degrees = DegreeBusiness.searchDegreeByName(name);
            if(!degrees.isEmpty()){
                System.out.println("kết quả tìm kiếm: ");
                degrees.forEach(System.out::println);
            }else{
                System.out.println("Không tìm thấy bằng cấp có tên " + name);
            }

        }
    }
}
