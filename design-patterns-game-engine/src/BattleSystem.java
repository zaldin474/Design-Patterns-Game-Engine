
public class BattleSystem {

	
	public boolean can_attack(Unit attacker, Unit target) {
		
		int distance = attacker.get_Position().distance_to(target.get_Position());
		
		return distance <= attacker.get_Type().get_Attackrange(); 
		// get attackrange() couldn't be used directly without get type because it wasn't defined for it 
	}
	
	public void perform_attack(Unit attacker, Unit target) {

	    if (!can_attack(attacker, target)) {
	        return;
	    }

	    double accuracy = calculate_accuracy(attacker , target);
	    double roll = Math.random();

	    if (roll <= accuracy) {

	        int damage = attacker.get_Type().get_Attackdamage();
	        target.TakeDamage(damage);

//	        System.out.println(attacker.get_Type().get_Name() + " hits target!");
	        System.out.println(attacker.get_Type().get_Name() +
	                " hits " + target.get_Type().get_Name() +
	                " for " + damage + " damage. Remaining HP: " +
	                target.get_Currenthealth());
	    } else {

	        System.out.println(attacker.get_Type().get_Name() + " missed!");

	    }
	}
	
	private double calculate_accuracy(Unit attacker, Unit target) {  // calculated based on distance penalty (made to be used in perform_attack())
	
		int distance = attacker.get_Position().distance_to(target.get_Position());

		double baseAccuracy = attacker.get_Type().get_Accuracy();
		
		double penalty = distance *0.05;
		
		double finalAccuracy = baseAccuracy - penalty; 
		
		if (finalAccuracy < 0) { 	finalAccuracy = 0; } // Accommodating for negative result
		if(finalAccuracy > 1) {finalAccuracy = 1; }
		return finalAccuracy;
	}
	
	
	
}
