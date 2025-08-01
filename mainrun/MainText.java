package com.cykj.myproject.whackmouse.mainrun;

import com.cykj.myproject.whackmouse.common.Common;
import com.cykj.myproject.whackmouse.database.DatabaseImfo;
import com.cykj.myproject.whackmouse.database.Login;
import com.cykj.myproject.whackmouse.database.Signin;

import java.sql.*;
import java.util.ResourceBundle;

/**
 * @className: MainText
 * @author: ahatc
 * @date: 2025/7/18 14:14
 * @version: 1.0
 * @description: TODO
 */
public class MainText {
    public static Connection connect(){
        Connection connection = null;
        try {
            DatabaseImfo databaseImfo = new DatabaseImfo();
            Class.forName(databaseImfo.getDriver());
            connection = DriverManager.getConnection(databaseImfo.getUrl(), databaseImfo.getUsername(), databaseImfo.getPassword());
            return connection;
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public static void main(String[] args) {
        int userChoice;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        Connection connection = connect();


        System.out.println("----------欢迎进入打地鼠游戏----------");

        while (true) {
            System.out.println("输入1-登录游戏 输入2-注册游戏 3-退出游戏");
            userChoice = Common.sc.nextInt();
            if (userChoice > 0 && userChoice <= 3) {
                switch (userChoice) {
                    case 1:
                        if(new Login().login(connection, preparedStatement, resultSet)){
                            System.out.println("登录成功");
                            Run run = new Run();
                            run.start();
                            if (!run.isContinue()){
                                exitGame(resultSet,preparedStatement,connection);
                            }
                        }else{
                            System.out.println("账号或密码错误");
                        }
                        break;
                    case 2:
                        if(new Signin().signin(connection, preparedStatement, resultSet)){
                            System.out.println("注册成功");
                        }
                        break;
                    case 3:
                        exitGame(resultSet,preparedStatement,connection);
                }
            } else {
                System.out.println("输入错误,请重新输入");
            }
        }
    }


    public static void exitGame(ResultSet resultSet, PreparedStatement preparedStatement, Connection connection)  {
        try {
            if(resultSet != null){
                resultSet.close();
            }
            if(preparedStatement != null){
                preparedStatement.close();
            }
            if(connection != null){
                connection.close();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        System.exit(0);
    }
}
