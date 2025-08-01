package com.cykj.myproject.whackmouse.props;


import com.cykj.myproject.whackmouse.common.Common;
import com.cykj.myproject.whackmouse.interface1.Irandomposition;
import com.cykj.myproject.whackmouse.player.Player;


/**
 * @className: Props
 * @author: ahatc
 * @date: 2025/7/17 18:41
 * @version: 1.0
 * @description: TODO
 */
public abstract class Props implements Irandomposition {
    int score;
    String name;
    public Props() {}


    /**
    * @Author Ahtac
    * @Description 产生位置放入道具
    * @Date 10:01
    * @Param [map, player]
    * @return void
    **/
    @Override
    public void ranpos(Irandomposition[][] map, Player player) {
        int maxX=player.getMapSize();
        int maxY=player.getMapSize();
        do{
            int randX = getX(maxX);
            int randY = getY(maxY);
            if(map[randX][randY]==null){
                map[randX][randY]=this;
                break;
            }
        }while(true);
    }

    /**
    * @Author Ahtac
    * @Description 获取随机位置的x值
    * @Date 10:01
    * @Param [maxX]
    * @return int
    **/
    @Override
    public int getX(int maxX) {
        int x = Common.rand.nextInt(maxX);
        return x;
    }

    /**
    * @Author Ahtac
    * @Description 获取随机位置的y值
    * @Date 10:04
    * @Param [maxY]
    * @return int
    **/
    @Override
    public int getY(int maxY) {
        int y = Common.rand.nextInt(maxY);
        return y;
    }
}
