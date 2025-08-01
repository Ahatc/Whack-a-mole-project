package com.cykj.myproject.whackmouse.mouse;


import com.cykj.myproject.whackmouse.interface1.Irandomposition;
import com.cykj.myproject.whackmouse.player.Player;

/**
 * @className: TarabaganeMouse
 * @author: ahatc
 * @date: 2025/7/16 15:30
 * @version: 1.0
 * @description: TODO
 */
public class TarabaganeMouse extends MouseFather{
    private String gender;

    public TarabaganeMouse(Irandomposition map[][],Player player){
        this.name = "土拨鼠";
        this.type = 3;
        this.gender = "公";
    }



    @Override
    public String cry() {
        return "我是" + name + ",被你打到了"+",给你加3分";
    }
//    @Override
//    public void ranpos(Irandomposition map[][], Player player) {
//        super.ranpos(map, player);
//    }

    public int getType() {
        return type;
    }
}
