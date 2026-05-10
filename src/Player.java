public class Player extends Character {

    private int healCount;

    public Player(String name, int maxHealth) {
        super(name, maxHealth);
        this.healCount = 3;
    }

    public int getHealCount() {
        return healCount;
    }

    public int useThunderbolt() {
        if (Math.random() > 0.2) {
            return (int) (Math.random() * 15) + 25;
        }
        return 0;
    }

    public int useQuickAttack() {
        return (int) (Math.random() * 8) + 10;
    }

    public int useIronTail() {
        if (Math.random() > 0.25) {
            return (int) (Math.random() * 15) + 15;
        }
        return 0;
    }

    public int useElectroBall() {
        return (int) (Math.random() * 35) + 5;
    }

    public int heal() {
        if (healCount > 0) {
            int healAmount = 40;
            currentHealth += healAmount;

            if (currentHealth > maxHealth) {
                healAmount -= (currentHealth - maxHealth);
                currentHealth = maxHealth;
            }

            healCount--;
            return healAmount;
        }
        return 0;
    }

    // POLYMORPHISM
    @Override
    public int attack() {
        return useThunderbolt();
    }
}