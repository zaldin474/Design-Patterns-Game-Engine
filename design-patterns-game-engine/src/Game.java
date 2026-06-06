import java.util.*;

public class Game {

    // =========================
    // GRID
    // =========================
    private int width;
    private int height;
    private int[][] grid; // stores index of unit occupying tile (-1 = empty)

    // =========================
    // UNIT STORAGE
    // =========================
    private int maxUnits = 100;

    private String[] unitNames = new String[maxUnits];
    private int[] unitHealth = new int[maxUnits];
    private int[] unitStamina = new int[maxUnits];
    private int[] unitX = new int[maxUnits];
    private int[] unitY = new int[maxUnits];

    // unit type stats
    private int[] attackDamage = new int[maxUnits];
    private int[] attackSpeed = new int[maxUnits];
    private int[] attackRange = new int[maxUnits];
    private double[] accuracy = new double[maxUnits];

    private int unitCount = 0;

    // =========================
    // PROTOTYPE STORAGE
    // =========================
    private Map<String, Integer> prototypes = new HashMap<>();

    // =========================
    // TURN SYSTEM
    // =========================
    private int currentIndex = 0;

    Random rand = new Random();

    // =========================
    // CONSTRUCTOR
    // =========================
    public Game(int width, int height) {

        this.width = width;
        this.height = height;

        grid = new int[width][height];

        for(int x=0;x<width;x++){
            for(int y=0;y<height;y++){
                grid[x][y] = -1;
            }
        }
    }

    // =========================
    // PROTOTYPE REGISTRATION
    // =========================
    public void registerPrototype(String name,
                                  int maxHealth,
                                  int damage,
                                  int speed,
                                  int range,
                                  double acc) {

        int index = unitCount;

        unitNames[index] = name;
        unitHealth[index] = maxHealth;

        attackDamage[index] = damage;
        attackSpeed[index] = speed;
        attackRange[index] = range;
        accuracy[index] = acc;

        prototypes.put(name,index);

        unitCount++;
    }

    // =========================
    // CREATE UNIT FROM PROTOTYPE
    // =========================
    public int createUnit(String prototypeName, int x, int y){

        Integer protoIndex = prototypes.get(prototypeName);

        if(protoIndex == null){
            return -1;
        }

        int index = unitCount;

        unitNames[index] = prototypeName;
        unitHealth[index] = unitHealth[protoIndex];
        attackDamage[index] = attackDamage[protoIndex];
        attackSpeed[index] = attackSpeed[protoIndex];
        attackRange[index] = attackRange[protoIndex];
        accuracy[index] = accuracy[protoIndex];

        unitX[index] = x;
        unitY[index] = y;

        grid[x][y] = index;

        unitCount++;

        return index;
    }

    // =========================
    // DISTANCE CALCULATION
    // =========================
    public int distance(int u1, int u2){

        return Math.abs(unitX[u1] - unitX[u2]) +
               Math.abs(unitY[u1] - unitY[u2]);
    }

    // =========================
    // MOVE UNIT
    // =========================
    public void moveUnit(int unitIndex, int newX, int newY){

        if(grid[newX][newY] != -1){
            return;
        }

        int oldX = unitX[unitIndex];
        int oldY = unitY[unitIndex];

        grid[oldX][oldY] = -1;

        unitX[unitIndex] = newX;
        unitY[unitIndex] = newY;

        grid[newX][newY] = unitIndex;
    }

    // =========================
    // ATTACK SYSTEM
    // =========================
    public void performAttack(int attacker, int target){

        int distance = distance(attacker,target);

        if(distance > attackRange[attacker]){
            return;
        }

        double roll = Math.random();

        if(roll <= accuracy[attacker]){

            unitHealth[target] -= attackDamage[attacker];

            System.out.println(
                unitNames[attacker] +
                " hits " +
                unitNames[target] +
                " for " +
                attackDamage[attacker] +
                " damage"
            );

        }else{

            System.out.println(
                unitNames[attacker] + " missed!"
            );
        }
    }

    // =========================
    // SORT BY SPEED
    // =========================
    public void sortUnitsBySpeed(){

        Integer[] indices = new Integer[unitCount];

        for(int i=0;i<unitCount;i++){
            indices[i] = i;
        }

        Arrays.sort(indices,(a,b) ->
            attackSpeed[b] - attackSpeed[a]
        );
    }

    // =========================
    // TURN MANAGEMENT
    // =========================
    public int nextTurn(){

        if(unitCount == 0){
            return -1;
        }

        int unit = currentIndex;

        currentIndex = (currentIndex + 1) % unitCount;

        return unit;
    }

    // =========================
    // GAME LOOP
    // =========================
    public void runGame(int turns){

        for(int i=0;i<turns;i++){

            int attacker = nextTurn();

            if(attacker == -1){
                return;
            }

            for(int target=0; target<unitCount; target++){

                if(target != attacker){

                    if(distance(attacker,target) <= attackRange[attacker]){

                        performAttack(attacker,target);
                        break;

                    }

                }

            }

        }
    }
}