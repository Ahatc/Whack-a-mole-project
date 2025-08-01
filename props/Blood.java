package com.cykj.myproject.whackmouse.props;

import com.cykj.myproject.whackmouse.interface1.Irandomposition;
import com.cykj.myproject.whackmouse.player.Player;

/**
 * @className: Blood
 * @author: ahatc
 * @date: 2025/7/17 18:41
 * @version: 1.0
 * @description: TODO
 */
public class Blood extends Props {

    public Blood(){}

    public void blood(Player player){
        player.setBlood(player.getBlood()+1);
        System.out.println("血包+1");
    }

//    @Override
//    public void ranpos(Irandomposition[][] map, Player player) {
//        super.ranpos(map, player);
//
//    }
}
