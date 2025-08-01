package com.cykj.myproject.whackmouse.database;

import com.cykj.myproject.whackmouse.common.Common;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * @className: Login
 * @author: ahatc
 * @date: 2025/7/27 21:30
 * @version: 1.0
 * @description: TODO
 */
public class Login {
    public Login() {}



    public boolean login(Connection connection, PreparedStatement preparedStatement, ResultSet resultSet) {
        String sqlLogin = "select * from userimfo where account = ? and password = ?";
        System.out.println("请输入你的账号:");
        String account = Common.sc.next();
        System.out.println("请输入你的密码:");
        String password = Common.sc.next();

        try {
            preparedStatement = connection.prepareStatement(sqlLogin);
            preparedStatement.setString(1,account);
            preparedStatement.setString(2,password);
            resultSet = preparedStatement.executeQuery();
            return resultSet.next();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
