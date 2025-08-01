package com.cykj.myproject.whackmouse.mouse;

import com.cykj.myproject.whackmouse.interface1.Irandomposition;
import com.cykj.myproject.whackmouse.player.Player;

/**
 * @className: YellowMouse
 * @author: ahatc
 * @date: 2025/7/16 15:29
 * @version: 1.0
 * @description: TODO
 */
public class YellowMouse extends MouseFather{
    private String color;

    public YellowMouse(Irandomposition map[][],Player player) {
        this.name = "黄毛鼠";
        this.type = 1;
        this.color = "黄色";
    }
    @Override
    public String cry() {
        return "我是" + name + ",被你打到了"+",给你加1分";
    }

    @Override
//    public void ranpos(Irandomposition map[][], Player player) {
//        super.ranpos(map, player);
//    }

    public int getType() {
        return type;
    }
}
