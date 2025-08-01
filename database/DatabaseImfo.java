package com.cykj.myproject.whackmouse.database;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * @className: ConnectDatabase
 * @author: ahatc
 * @date: 2025/7/27 20:50
 * @version: 1.0
 * @description: TODO
 */
public class DatabaseImfo {
    private static String driver;
    private static String url ;
    private static String username;
    private static String password;




    public DatabaseImfo() {
    }
    //静态代码块 1.只执行一次 2.类加载的时候执行,在创建对象之前
     static {
        try{
            //创建一个properties对象
            Properties prop = new Properties();
            //打开文件输入流 加载属性文件内容
            //路径注意
            //如果只有一个项目  config/jdbc.properties
            //多个模块 : 模块名/config/jdbc.properties
            FileInputStream fis = new FileInputStream("config/jdbc.properties");
            //将属性文件内容加载到properties对象中
            prop.load(fis);
            //关闭文件输入流 释放资源
            fis.close();
            //获取对应值
            driver = prop.getProperty("driver");
            url = prop.getProperty("url");
            username = prop.getProperty("username");
            password = prop.getProperty("password");

        }catch(IOException e){
            throw new RuntimeException(e);
        }
    }

    public String getDriver() {
        return driver;
    }

    public String getUrl() {
        return url;
    }

    public String getPassword() {
        return password;
    }

    public String getUsername() {
        return username;
    }
}
