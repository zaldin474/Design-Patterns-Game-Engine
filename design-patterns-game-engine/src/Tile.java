// a class to utilize the position and later turn it into a grid (tile is one square on the grid)
public class Tile {
	// the position and the unit occupying it
	private Position position;
	private Unit occupant; 
	
	public Tile (Position position) {
		this.position = position;
	}
	
	public boolean is_occupied() {
		return occupant != null;
	}
	
	public void set_unit(Unit unit) {
		this.occupant = unit;
	}
	public void remove_unit() {
		occupant = null;
	}
	
	public Unit get_unit() {
		return occupant;
	}
	
	public Position get_position() {
		return position;
	}
	
}
