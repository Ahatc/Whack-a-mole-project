package com.cykj.myproject.whackmouse.mouse;

import com.cykj.myproject.whackmouse.interface1.Irandomposition;
import com.cykj.myproject.whackmouse.player.Player;

/**
 * @className: FieldMouse
 * @author: ahatc
 * @date: 2025/7/16 15:30
 * @version: 1.0
 * @description: TODO
 */
public class FieldMouse extends MouseFather{
    private int age;

    public FieldMouse(Irandomposition map[][],Player player) {
        this.name = "田鼠";
        this.type = 2;
        this.age = 100;
    }

    public int getType() {
        return type;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override
    public String cry() {
        return "我是" + name + ",被你打到了"+",给你加2分";
    }

//    @Override
//    public void ranpos(Irandomposition map[][], Player player) {
//        super.ranpos(map, player);
//    }
}
