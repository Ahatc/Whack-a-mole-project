package com.cykj.myproject.whackmouse.map;
import com.cykj.myproject.whackmouse.player.Player;
import com.cykj.myproject.whackmouse.common.Common;
import com.cykj.myproject.whackmouse.interface1.Irandomposition;
import com.cykj.myproject.whackmouse.mouse.FieldMouse;
import com.cykj.myproject.whackmouse.mouse.MouseFather;
import com.cykj.myproject.whackmouse.mouse.TarabaganeMouse;
import com.cykj.myproject.whackmouse.mouse.YellowMouse;
import com.cykj.myproject.whackmouse.props.Blood;
import com.cykj.myproject.whackmouse.props.Bomb;
import com.cykj.myproject.whackmouse.props.Props;

/**
 * @className: Map
 * @author: ahatc
 * @date: 2025/7/17 18:00
 * @version: 1.0
 * @description: TODO
 */
public class Map {
    public Map(){}
    private Irandomposition[][] map;
    public Map(int mapSize){
        this.map = new Irandomposition[mapSize][mapSize];
    }

    /**
    * @Author Ahtac
    * @Description 地图中放入老鼠
    * @Date 9:59
    * @Param [player]
    * @return void
    **/
    public void putMouse(Player player){
        int temp = Common.rand.nextInt(3);
        MouseFather mouse ;
        switch (temp){
            case 0:
                mouse = new FieldMouse(map,player);
                break;
            case 1:
                mouse = new TarabaganeMouse(map,player);
                break;
            case 2:
                mouse = new YellowMouse(map,player);
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + temp);
        }
        //多态接收
        mouse.ranpos(map,player);
    }

    /**
    * @Author Ahtac
    * @Description 地图中放入道具  (暂时一个血包一个炸弹)
    * @Date 9:59
    * @Param [player]
    * @return void
    **/
    public void putProp(Player player){
        Props Blood = new Blood();
        Props Bomb = new Bomb();
        Blood.ranpos(map,player);
        Bomb.ranpos(map,player);
    }

    /**
    * @Author Ahtac
    * @Description 获取数组中对应位置的值
    * @Date 9:59
    * @Param [x, y]
    * @return com.cykj.myproject.whackmouse.interface1.Irandomposition
    **/
    public Irandomposition getMapValue(int x,int y) {
        return map[x][y];
    }


    /**
    * @Author Ahtac
    * @Description 打印地图
    * @Date 9:58
    * @Param [maxSize]
    * @return void
    **/
    public void printMap(int maxSize){
        System.out.print(" ");
        for (int i = 0; i < maxSize; i++) {
            System.out.print(i+" ");
        }
        System.out.println();
        for (int i = 0; i < maxSize ; i++) {
            System.out.print(i+" ");
            for (int j = 0; j < maxSize; j++) {
                if(map[i][j]==null){
                    System.out.print("ö ");
                }else if(map[i][j] instanceof Props){
                    System.out.print("℗ ");
                }else if(map[i][j] instanceof MouseFather){
                    System.out.print("• ");
                }

            }
            System.out.println();
        }
    }
    /**
    * @Author Ahtac
    * @Description 清除地图
    * @Date 9:58
    * @Param [player]
    * @return void
    **/
    public void clearMap(Player player){
        for (int i = 0; i < player.getMapSize() ; i++) {
            for (int j = 0; j < player.getMapSize(); j++) {
                map[i][j] = null;
            }
        }
    }


}
