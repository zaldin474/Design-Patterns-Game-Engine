//storing grid coordinates 
//calculating distance between units
public class Position {

	private int x;
	private int y;
	
	public Position (int x, int y) {
		this.x = x;
		this.y= y;
	}
	
	public int get_x() {
		return x;
	}
	public int get_y() {
		return y;
	}
	
	public int distance_to(Position other) { // gets the distance between the objects
		return Math.abs(x - other.x) + Math.abs(y - other.y);
	}
}
