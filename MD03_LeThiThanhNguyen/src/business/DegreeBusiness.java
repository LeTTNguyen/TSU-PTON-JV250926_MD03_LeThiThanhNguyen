package business;

import entity.Degree;
import util.ConnectionDB;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DegreeBusiness {
    public static List<Degree> getAllDegrees() throws SQLException, ClassNotFoundException {
        Connection conn = null;
        CallableStatement callstmt = null;
        List<Degree> degrees = null;
        try{
            conn = ConnectionDB.openConnection();
            callstmt = conn.prepareCall("{call getAllDegrees()}");
            ResultSet rs = callstmt.executeQuery();
            degrees = new ArrayList<>();
            while(rs.next()){
                Degree degree = new Degree();
                degree.setDegree_id(rs.getInt("degree_id"));
                degree.setDegree_name(rs.getString("degree_name"));
                degree.setEmp_id(rs.getString("emp_id"));
                degree.setDegree_date(rs.getObject("degree_date", LocalDateTime.class));
                degree.setSchool_name(rs.getString("school_name"));
                degree.setDegree_year(rs.getInt("degree_year"));
                degree.setDegree_classification(rs.getString("degree_classification"));
                degrees.add(degree);
            }

        }catch(SQLException e){
            throw new RuntimeException(e);
        }finally {
            ConnectionDB.closeConnection(conn,callstmt);
        }
        return degrees;
    }

    public static boolean addDegree(Degree degree) throws SQLException, ClassNotFoundException {
        Connection conn = null;
        CallableStatement callstmt = null;
        try{
            conn = ConnectionDB.openConnection();
            callstmt = conn.prepareCall("{call addDegree(?, ?, ?, ?, ?,?)}");
            callstmt.setString(1, degree.getDegree_name());
            callstmt.setString(2, degree.getEmp_id());
            callstmt.setObject(3, degree.getDegree_date());
            callstmt.setString(4,degree.getSchool_name());
            callstmt.setInt(5, degree.getDegree_year());
            callstmt.setString(6, degree.getDegree_classification());
            callstmt.executeUpdate();
            return true;
        }catch(SQLException e){
            throw new RuntimeException(e);
        }finally {
            ConnectionDB.closeConnection(conn,callstmt);
        }
    }

    public static Degree getDegreeByEmpId(String emp_id) throws SQLException, ClassNotFoundException {
        Connection conn =  null;
        CallableStatement callstmt = null;
        Degree degree = null;
        try{
            conn = ConnectionDB.openConnection();
            callstmt = conn.prepareCall("{call getDegreeByEmpId(?)}");
            callstmt.setString(1, emp_id);
            ResultSet rs = callstmt.executeQuery();
            while(rs.next()){
                degree = new Degree();
                degree.setDegree_id(rs.getInt("degree_id"));
                degree.setDegree_name(rs.getString("degree_name"));
                degree.setEmp_id(rs.getString("emp_id"));
                degree.setDegree_date(rs.getObject("degree_date", LocalDateTime.class));
                degree.setSchool_name(rs.getString("school_name"));
                degree.setDegree_year(rs.getInt("degree_year"));
                degree.setDegree_classification(rs.getString("degree_classification"));
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }finally {
            ConnectionDB.closeConnection(conn,callstmt);
        }
        return degree;
    }

    public static Degree getDegreeByDegreeId(int id) throws SQLException, ClassNotFoundException {
        Connection conn =  null;
        CallableStatement callstmt = null;
        Degree degree = null;
        try{
            conn = ConnectionDB.openConnection();
            callstmt = conn.prepareCall("{call getDegreeById(?)}");
            callstmt.setInt(1, id);
            ResultSet rs = callstmt.executeQuery();
            while(rs.next()){
                degree = new Degree();
                degree.setDegree_id(rs.getInt("degree_id"));
                degree.setDegree_name(rs.getString("degree_name"));
                degree.setEmp_id(rs.getString("emp_id"));
                degree.setDegree_date(rs.getObject("degree_date", LocalDateTime.class));
                degree.setSchool_name(rs.getString("school_name"));
                degree.setDegree_year(rs.getInt("degree_year"));
                degree.setDegree_classification(rs.getString("degree_classification"));
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }finally {
            ConnectionDB.closeConnection(conn,callstmt);
        }
        return degree;
    }

    public static boolean updateDegree(Degree degree) throws SQLException, ClassNotFoundException {
        Connection conn =  null;
        CallableStatement callstmt = null;
        try{
            conn = ConnectionDB.openConnection();
            callstmt = conn.prepareCall("{call updateDegree(?,?,?,?,?,?,?)}");
            callstmt.setInt(1, degree.getDegree_id());
            callstmt.setString(2, degree.getDegree_name());
            callstmt.setString(3, degree.getEmp_id());
            callstmt.setObject(4, degree.getDegree_date());
            callstmt.setString(5, degree.getSchool_name());
            callstmt.setInt(6, degree.getDegree_year());
            callstmt.setString(7, degree.getDegree_classification());
            callstmt.executeUpdate();
            return true;
        }catch (SQLException e){
            throw new RuntimeException(e);
        }finally {
            ConnectionDB.closeConnection(conn,callstmt);
        }
    }

    public static boolean deleteDegree(int id){
        Connection conn =  null;
        CallableStatement callstmt = null;
        try{
            conn = ConnectionDB.openConnection();
            callstmt = conn.prepareCall("{call deleteDegree(?)}");
            callstmt.setInt(1, id);
            callstmt.executeUpdate();
            return true;
        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }finally {
            ConnectionDB.closeConnection(conn,callstmt);
        }
    }

    public static List<Degree> searchDegreeByName(String name ) throws SQLException, ClassNotFoundException {
        Connection conn =  null;
        CallableStatement callstmt = null;
        List<Degree> degrees = new ArrayList<>();
        try{
            conn = ConnectionDB.openConnection();
            callstmt = conn.prepareCall("{call findByDegreeName(?)}");
            callstmt.setString(1, name);
            ResultSet rs = callstmt.executeQuery();
            while(rs.next()){
                Degree degree = new Degree();
                degree.setDegree_id(rs.getInt("degree_id"));
                degree.setDegree_name(rs.getString("degree_name"));
                degree.setEmp_id(rs.getString("emp_id"));
                degree.setDegree_date(rs.getObject("degree_date", LocalDateTime.class));
                degree.setSchool_name(rs.getString("school_name"));
                degree.setDegree_year(rs.getInt("degree_year"));
                degree.setDegree_classification(rs.getString("degree_classification"));
                degrees.add(degree);
            }
        }catch (SQLException e){
            throw new RuntimeException(e);
        }finally {
            ConnectionDB.closeConnection(conn,callstmt);
        }
        return degrees;
    }

}
