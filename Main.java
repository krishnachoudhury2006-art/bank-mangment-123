import java.sql.*;
import java.util.Scanner;
public class Main {
    private static final String url = "jdbc:mysql://localhost:3306/manage";
    private static final String userName = "root";
    private static final String password = "gietu";
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");

        }catch(ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
        try{
            Connection con= DriverManager.getConnection(url,userName,password);
            System.out.println("Connection done");
            System.out.println("enter emp_id :");
            int Emp_id=sc.nextInt();
            sc.nextLine();
            System.out.println("enter the user_name :");
            String User_name=sc.nextLine();
            String query="select* from Employee where Emp_id=? and User_name=?;";
            //Statement statement=con.createStatement();
            PreparedStatement PS=con.prepareStatement(query);
            PS.setInt(1,Emp_id);
            PS.setString(2,User_name);
            ResultSet rs=PS.executeQuery();
            if(rs.next()){
                System.out.println("you are logged in");
                System.out.printf("enter your account Number :");
                int acc_no=sc.nextInt();
                String query1="{call.getAccdetails(?)}";
                CallableStatement CS=con.prepareCall(query1);
                CS.setInt(1,acc_no);
                ResultSet RS=CS.executeQuery();
                while(RS.next()){
                    int acc_balance=RS.getInt("acc_balance");
                    String IFSC_code=RS.getString("IFSC_code");
                    String Branch=RS.getString("Branch");
                    System.out.println("customers account balance is :"+acc_balance);
                    System.out.println("customers account IFSC code is :"+IFSC_code);
                    System.out.println("customers Branch is :"+Branch);
                }
            }else{
                System.out.println("sorry your id is wrong try again");
            }

        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
