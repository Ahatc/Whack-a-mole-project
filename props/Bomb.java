package com.cykj.myproject.whackmouse.props;
import com.cykj.myproject.whackmouse.interface1.Irandomposition;
import com.cykj.myproject.whackmouse.player.Player;

/**
 * @className: Bomb
 * @author: ahatc
 * @date: 2025/7/17 18:41
 * @version: 1.0
 * @description: TODO
 */
public class Bomb extends Props{

    public Bomb(){}

    public void bomb(Player player){
        if(player.getBlood() == 0){
            player.setCurrectScore(0);
            System.out.println("bomb.....");
        }else{
            System.out.println("免伤 血包-1");
            player.setBlood(player.getBlood() - 1);
        }
    }


//    @Override
//    public void ranpos(Irandomposition[][] map, Player player) {
//        super.ranpos(map, player);
//    }
}
