//type object basically (mage-warrior / dragon-troll- goblin)...
public class UnitType {

	private String typename;
	private int maxhealth;
	private int attackdamage;
	private int attackspeed;
	private int attackrange;
	private double accuracy;
	private int stamina;
	
	public UnitType(String typename,int maxhealth, int attackdamage, int attackspeed, int attackrange, double accuracy, int stamina) {
		this.typename = typename;
		this.maxhealth =maxhealth;
		this.attackdamage = attackdamage;
		this.attackspeed = attackspeed;
		this.attackrange = attackrange;
		this.accuracy = accuracy;
		this.stamina = stamina;
		
	}
	public String get_Name() {
		return typename;
	}
	public int get_Maxhealth() {
		return maxhealth;
	}
	public int get_Attackdamage() {
		return attackdamage;
	}
	public int get_Attackspeed() {
		return attackspeed;
	}
	public int get_Attackrange() {
		return attackrange;
	}
	public double get_Accuracy() {
		return accuracy;
	}
	public int get_Stamina() {
		return stamina;
	}
	
}
