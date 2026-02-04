package survivor.elements;

import survivor.stratergies.MovementStrategy;

public abstract class Player extends Element{
    protected Player(MovementStrategy movementStrategy, int x, int y, int accel){
        super(movementStrategy, x, y, accel);
}
}
