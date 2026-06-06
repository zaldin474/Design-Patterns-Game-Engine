// //factory
//public class UnitFactory {
//	private PrototypeRegistry registry;
//
//	public UnitFactory (PrototypeRegistry registry) {
//		this.registry = registry;
//	}
//	
//	// a factory that makes copies of the original object
//	public Unit create_Character(String typename) { 
//		
//		Unit unit = registry.clone_Unit(typename);
//		
//		return unit;
//	}
//	
//	public Unit create_Monster(String typename) {
//		
//		Unit unit = registry.clone_Unit(typename);
//	
//		return unit;
//	}
//
//	
//	
//	public Goblin create_goblin(String typename) {
//		
//		Goblin unit = registry.clone_Unit(typename);
//	
//		return Unit;
//	}
//
//	public Dragon create_dragon(String typename) {
//		
//		Dragon unit = registry.clone_Unit(typename);
//	
//		return Dragon;
//	
//}
//	
//public Archer create_archer(String typename) {
//		
//		Archer unit = registry.clone_Unit(typename);
//	
//		return Archer;
//	
//}
//	
//	}

public class UnitFactory {

    private PrototypeRegistry registry;

    public UnitFactory(PrototypeRegistry registry) {
        this.registry = registry;
    }

    // Generic character
    public Unit create_Character(String typename) {
        return registry.clone_Unit(typename);
    }

    // Generic monster
    public Unit create_Monster(String typename) {
        return registry.clone_Unit(typename);
    }

    // Specific units
    public Goblin create_goblin(String typename) {
        return (Goblin) registry.clone_Unit(typename);
    }

    public Dragon create_dragon(String typename) {
        return (Dragon) registry.clone_Unit(typename);
    }

    public Archer create_archer(String typename) {
        return (Archer) registry.clone_Unit(typename);
    }
}