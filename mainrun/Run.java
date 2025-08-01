package com.cykj.myproject.whackmouse.mainrun;
import com.cykj.myproject.whackmouse.common.Common;
import com.cykj.myproject.whackmouse.interface1.Irandomposition;
import com.cykj.myproject.whackmouse.map.Map;
import com.cykj.myproject.whackmouse.mouse.MouseFather;
import com.cykj.myproject.whackmouse.player.Player;
import com.cykj.myproject.whackmouse.props.Blood;
import com.cykj.myproject.whackmouse.props.Bomb;

/**
 * @className: Run
 * @author: ahatc
 * @date: 2025/7/18 13:19
 * @version: 1.0
 * @description: TODO
 */
public class Run {
    public Run(){}

    public void start(){
        while (true){
            //新建用户对象
            Player player = new Player();
            //用户输入地图大小
            player.setMapSize();
            //用户输入老鼠数量
            player.setMouseNumber();
            //生成地图
            Map map = new Map(player.getMapSize());
            //初始化用户当前分数
            player.setCurrectScore(player.getSCORE());
            //游戏开始
            while(true){
                //清空地图
                map.clearMap(player);
                //根据数量放入老鼠
                for(int x = 0; x<player.getMouseNumber(); x++){
                    map.putMouse(player);
                }
                //放入道具
                map.putProp(player);
                //打印地图
                map.printMap(player.getMapSize());
                //获取用户打击位置
                player.setInput(map);
                //将用户打击对象放入randomposition 下的 target
                Irandomposition target = map.getMapValue(player.getInputX(),player.getInputY());
                //对target进行判断
                if(target==null) {
                    System.out.println("未击中");
                    player.setCurrectScore(player.getCurrectScore() - 1);
                    System.out.println("当前分数为:" + player.getCurrectScore());
                }else if(target instanceof MouseFather){
                    MouseFather mouse = (MouseFather) target;
                    System.out.println(mouse.cry());
                    player.setCurrectScore(player.getCurrectScore() + mouse.getType());
                    System.out.println("当前分数为:" + player.getCurrectScore());
                }else if(target instanceof Blood){
                    Blood blood = (Blood) target;
                    blood.blood(player);
                }else if(target instanceof Bomb){
                    Bomb bomb = (Bomb) target;
                    bomb.bomb(player);
                }

                //对当前分数进行判断 是否结束游戏
                if(player.getCurrectScore()<=0){
                    System.out.println("游戏失败");
                    break;
                }else if(player.getCurrectScore()>=10){
                    System.out.println("游戏胜利");
                    break;
                }

            }
            //判断用户是都继续游戏
            if(!isContinue()){
                break;
            }

        }
    }

    public boolean isContinue(){
        while(true){
            System.out.println("游戏结束 1-继续游戏 0-退出游戏");
            int number = Common.sc.nextInt();
            if(number==1){
                return true;
            }else if(number==0){
                return false;
            }else{
                System.out.println("输入错误");
            }
        }
    }


}
