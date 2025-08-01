package com.cykj.myproject.whackmouse.interface1;

import com.cykj.myproject.whackmouse.player.Player;

public interface Irandomposition {

    void ranpos(Irandomposition map[][], Player player);
    int getX(int maxX);
    int getY(int maxY);
}
