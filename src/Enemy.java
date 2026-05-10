public class Enemy extends Character {

    public Enemy(String name, int maxHealth) {
        super(name, maxHealth);
    }

    public int useFlamethrower() {
        return (int) (Math.random() * 10) + 15;
    }

    public int useFireBlast() {
        if (Math.random() > 0.3) {
            return (int) (Math.random() * 20) + 25;
        }
        return 0;
    }

    public int useSlash() {
        return (int) (Math.random() * 10) + 10;
    }

    public int useDragonClaw() {
        return (int) (Math.random() * 12) + 12;
    }

    public int heal() {
        int healAmount = 30;
        currentHealth += healAmount;

        if (currentHealth > maxHealth) {
            healAmount -= (currentHealth - maxHealth);
            currentHealth = maxHealth;
        }

        return healAmount;
    }

    // POLYMORPHISM
    @Override
    public int attack() {
        int move = (int) (Math.random() * 4);

        switch (move) {
            case 0:
                return useFlamethrower();
            case 1:
                return useFireBlast();
            case 2:
                return useSlash();
            case 3:
                return useDragonClaw();
        }
        return 0;
    }
}