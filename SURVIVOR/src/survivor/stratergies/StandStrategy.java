package survivor.stratergies;

import survivor.position.Position;

public class StandStrategy implements MovementStrategy{
    @Override
    public Position move(Position current){
        return current;
    }
}
