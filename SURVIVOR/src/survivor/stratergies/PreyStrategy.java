package survivor.stratergies;

import survivor.elements.Element;
import survivor.position.Position;

public class PreyStrategy implements MovementStrategy{
    
    private Element hunter;

    public PreyStrategy(Element hunter){
        this.hunter = hunter;
    }

    public void setHunter(Element hunter){
        this.hunter = hunter;
    }

    @Override
    public Position move(Position current){
        if(hunter == null) return current;

        int x = current.getX();
        int y = current.getY();

        if(hunter.getX() > x) x--;
        else if(hunter.getX() < x) x++;

        if(hunter.getY() > y) y--;
        else if(hunter.getY() < y) y++;

        return new Position(x, y);
    }
}
