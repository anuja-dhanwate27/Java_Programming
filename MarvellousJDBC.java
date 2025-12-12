import java.sql.*;
class MarvellousJDBC
{
     public static void main(String A[])
    {
        try
        {
            // step 1 : load the database driver
            Class.forName("com.mysql.cj.jdbc.Driver");  // it may change

            // step 2: connect the driver with database
            Connection cobj = DriverManager.getConnection("jdbc:mysql://localhost:3306/MarvellousPPA","root","");

            // step 3: create statement class object
            Statement sobj = cobj.createStatement();
            //step 4 : exicute the query 
            ResultSet robj = sobj.executeQuery("select * from student");
            // step 5 : Display the result
            while(robj.next())
            {
                System.out.println("Roll no : "+robj.getInt("Rno"));
                System.out.println("Name : "+robj.getString("Name"));
                System.out.println("city : "+robj.getString("City"));
                System.out.println("Marks : "+robj.getInt("Marks"));
                System.out.println("------------------------------------------");
            }
            robj.close();
            sobj.close();
            cobj.close();
        }
        catch(Exception eobj)
        {
            System.out.println("Exception accured : "+eobj);
        }
     }
}






// com.mysql.cj.jdbc.Driver