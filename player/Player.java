package com.cykj.myproject.whackmouse.player;

import com.cykj.myproject.whackmouse.common.Common;
import com.cykj.myproject.whackmouse.map.Map;

/**
 * @className: Player
 * @author: ahatc
 * @date: 2025/7/16 15:32
 * @version: 1.0
 * @description: TODO
 */
public class Player {
    private int inputX;
    private int inputY;
    private final int SCORE = 3 ;
    private int currectScore;
    private int blood;
    private int mapSize;
    private int mouseNumber;

    public Player() {}

    /**
    * @Author Ahtac
    * @Description 设置地图大小
    * @Date 10:06
    * @Param []
    * @return void
    **/
    public void setMapSize(){
        System.out.println("请输入地图大小(2-9):");
        mapSize = Common.sc.nextInt() ;
    }

    /**
    * @Author Ahtac
    * @Description 获取地图大小
    * @Date 10:06
    * @Param []
    * @return int
    **/
    public int getMapSize() {
        return mapSize;
    }

    /**
    * @Author Ahtac
    * @Description 设置老鼠数量
    * @Date 10:06
    * @Param []
    * @return void
    **/
    public void setMouseNumber(){
        System.out.println("请输入老鼠数量:");
        mouseNumber= Common.sc.nextInt() ;
    }

    /**
    * @Author Ahtac
    * @Description 获取老鼠数量
    * @Date 10:07
    * @Param []
    * @return int
    **/
    public int getMouseNumber() {
        return mouseNumber ;
    }

    /**
    * @Author Ahtac
    * @Description  获取用户打击的行列
    * @Date 10:05
    * @Param [map]
    * @return void
    **/
    public void setInput(Map map) {
        while(true){
            System.out.println("请输入打击位置的行:");
            this.inputX = Common.sc.nextInt();
            System.out.println("请输入打击位置的列:");
            this.inputY = Common.sc.nextInt();
            if(this.inputY >= getMapSize() || this.inputX < 0 || this.inputY < 0 || this.inputX >= getMapSize()) {
                System.out.println("输入超范围 请重新输入:");
            }else{
                break;
            }
        }

    }

    public int getBlood() {
        return blood;
    }

    public void setBlood(int blood) {
        this.blood = blood;
    }

    public int getSCORE() {
        return SCORE;
    }

    public int getCurrectScore() {
        return currectScore;
    }

    public void setCurrectScore(int currectScore) {
        this.currectScore = currectScore;
    }

    public int getInputX() {
        return inputX;
    }

    public void setInputLength(int inputLength) {
        this.inputX = inputLength;
    }

    public int getInputY() {
        return inputY;
    }

    public void setInputY(int inputY) {
        this.inputY = inputY;
    }
}
