package com.cykj.myproject.whackmouse.database;

import com.cykj.myproject.whackmouse.common.Common;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * @className: Signin
 * @author: ahatc
 * @date: 2025/7/27 21:30
 * @version: 1.0
 * @description: TODO
 */
public class Signin {
    private String account;
    private String password;
    public Signin() {}


    public boolean signin(Connection connection, PreparedStatement preparedStatement,ResultSet resultSet) {
        String sqlSignin = "insert into userimfo(account,password) values(?,?)";
        String sqlFind = "select * from userimfo where account=?";
        while (true) {
            System.out.println("请输入账号:");
            account = Common.sc.next();

            try {
                preparedStatement = connection.prepareStatement(sqlFind);
                preparedStatement.setString(1, account);
                resultSet = preparedStatement.executeQuery();
                if (!resultSet.next()) {
                    System.out.println("请输入密码:");
                    password = Common.sc.next();
                    preparedStatement = connection.prepareStatement(sqlSignin);
                    preparedStatement.setString(1,account);
                    preparedStatement.setString(2,password);
                    preparedStatement.executeUpdate();
                    return true;
                }else {
                    System.out.println("账号已存在");
                    return  false;
                }

            } catch (Exception e) {
                throw new RuntimeException(e);
            }





        }



    }
}
