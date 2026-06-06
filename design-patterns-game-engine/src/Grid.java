//basically the battle filed (bunch of tiles)
// used chatgpt for this class 
public class Grid {

	private int width;
	private int height;
	private Tile[][] tiles ;
	
	private void intialize_grid() {
		for (int x=0; x<width ;x++) {
			for(int y=0; y<height ; y++) {
				
				tiles [x][y] = new Tile(new Position (x,y));
			}
		}
			
	 }

	
	public Grid (int width, int height) {
		this.height = height;
		this.width = width; 
		
		tiles = new Tile[width][height]; // 2d matrix form
		 intialize_grid();
		}
	
	public void place_unit (Unit unit, Position position) {
		
//		Tile tile = tiles[position.get_x()][position.get_y()];
		
		if(position.get_x() < 0 || position.get_x() >= width ||
				   position.get_y() < 0 || position.get_y() >= height){
				    System.out.println("Invalid position.");
				    return;
				}

				Tile tile = tiles[position.get_x()][position.get_y()];
				
				
		tile.set_unit(unit);
		unit.move(position);
	}
	
	public void move_unit(Unit unit, Position newposition) { //fill this
		Position oldPos = unit.get_Position();
		
		Tile oldTile = tiles[oldPos.get_x()][oldPos.get_y()];
		Tile newTile = tiles[newposition.get_x()][newposition.get_y()];
		
		if (! newTile.is_occupied()) {
			
			oldTile.remove_unit();
			
			newTile.set_unit(unit);
			
			unit.move(newposition);
		}
	}
	
	public int get_distance(Unit u1, Unit u2) {
		
		 return u1.get_Position().distance_to(u2.get_Position());
	 }
		
}
