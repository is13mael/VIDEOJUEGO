package survivor.stratergies;

import survivor.elements.Element;
import survivor.position.Position;

public class HunterStrategy implements MovementStrategy{
    private Element prey;

     public HunterStrategy(Element prey) {
        this.prey = prey;
    }

    public void setPrey(Element prey) {
        this.prey = prey;
    }

    @Override
    public Position move(Position current) {
        if (prey == null) return current;

        int x = current.getX();
        int y = current.getY();

        if (prey.getX() > x) x++;
        else if (prey.getX() < x) x--;

        if (prey.getY() > y) y++;
        else if (prey.getY() < y) y--;

        return new Position(x, y);
    }
}
