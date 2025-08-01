package com.cykj.myproject.whackmouse.mouse;

import com.cykj.myproject.whackmouse.common.Common;
import com.cykj.myproject.whackmouse.interface1.Irandomposition;
import com.cykj.myproject.whackmouse.player.Player;

/**
 * @className: MouseFather
 * @author: ahatc
 * @date: 2025/7/16 15:29
 * @version: 1.0
 * @description: TODO
 */
public abstract class MouseFather implements Irandomposition {
    String name;
    int type;

    public MouseFather() {}
    public abstract String cry();

    /**
    * @Author Ahtac
    * @Description 产生位置并放入老鼠
    * @Date 10:00
    * @Param [map, player]
    * @return void
    **/
    public void ranpos(Irandomposition map[][], Player player) {
        int maxX =player.getMapSize(), maxY = maxX;
        do {
            int randX = getX(maxX);
            int randY = getY(maxY);
            if (map[randX][randY] == null) {
                map[randX][randY] = this;
                break;
            }
        }while (true);
    }

    public int getType() {
        return type;
    }

    @Override
    public int getX(int maxX){
        int x = Common.rand.nextInt(maxX);
        return x;
    }

    @Override
    public int getY(int maxY){
        int y = Common.rand.nextInt(maxY);
        return y;
    }




}
