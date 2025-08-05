package controller;
import java.sql.*;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) throws SQLException {
        String url="jdbc:mysql://localhost:3306/todo";
        String username="root";
        String password="7032015829";
        try (Scanner sc = new Scanner(System.in);
             Connection con = DriverManager.getConnection(url, username, password)) {
            int choice;
            do { 
            System.out.println("*********************Welcome to To_do List*********************");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Delete Task");
            System.out.println("4. update Task");
            System.out.println("5. Exit");
            System.out.println("***********************************************************");
            System.out.println("enter your choice by number");
            choice = sc.nextInt();
            if(choice ==1){
                sc.nextLine();
                System.out.println("***************add task*****************");
                System.out.println("Enter the Id:");
                int Id = sc.nextInt();
                sc.nextLine();
                System.out.println("Enter the taskname:");
                String task_name = sc.nextLine();
                System.out.println("Enter the authorname:");
                String author_name = sc.nextLine();
                System.out.println("Enter the status of the task:");
                String status = sc.nextLine();
                String query = "insert into todoList  values (?,?,?,?)";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setInt(1,Id);
                ps.setString(2, task_name);
                ps.setString(3, author_name);
                ps.setString(4, status);
                ps.executeUpdate();
                System.out.println("Task Coompleted");
                }
                else if(choice ==2){
                    System.out.println("***************view task*****************");
                    System.out.println("Task ID\tTask Name\tAuthor Name\tStatus");
                    //query execution
                    Statement s=con.createStatement();
                    ResultSet rs=s.executeQuery("select * from todoList");
                    while(rs.next()){
                        System.out.println(rs.getInt(1)+"\t"+rs.getString(2)+"\t"+rs.getString(3)+"\t"+rs.getString(4));
                    }
                
                }else if(choice ==3){

                    System.out.println("****************delete task*****************");
                    System.out.println("Enter the Id of the task to delete:");
                    int Id = sc.nextInt();
                    //query execution
                    String query = "delete from todoList where tid=?";
                    PreparedStatement ps = con.prepareStatement(query);
                    ps.setInt(1, Id);
                    ps.executeUpdate();
                    System.out.println("Task Deleted Successfully");
                }
                else if(choice ==4){
                    System.out.println("****************update task*****************");
                    System.out.println("Enter the Id of the task to update:");
                    int Id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter the updated status:");
                    String status = sc.nextLine();  
                    //query execution
                    String query = "update todoList set task_status=? where tid=?";
                    PreparedStatement ps = con.prepareStatement(query);
                    ps.setString(1, status);
                    ps.setInt(2, Id);
                    ps.executeUpdate();
                    System.out.println("Task Updated Successfully");
                }
            }while(choice !=5);
        } 
        }
        
    }
