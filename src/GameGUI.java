import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class GameGUI extends JFrame {
    private Player player;
    private Enemy enemy;
    private BattlePanel battlePanel;
    
    private JProgressBar playerHealth;
    private JProgressBar enemyHealth;
    private JTextArea battleLog;
    private JPanel buttonPanel;
    private JButton fightBtn, healBtn;
    private JButton thunderboltBtn, quickAttackBtn, ironTailBtn, electroBallBtn, backBtn;
    private String gameState = "MAIN";

    public GameGUI() {
        player = new Player("Pikachu", 100);
        enemy = new Enemy("Charizard", 150);

        setTitle("Pokémon Style Battle Simulator");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen
        setLayout(new BorderLayout());

        battlePanel = new BattlePanel();
        add(battlePanel, BorderLayout.CENTER);

        // Top Panel for Health
        JPanel healthPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        healthPanel.setBorder(new EmptyBorder(10, 20, 10, 20));
        healthPanel.setBackground(Color.DARK_GRAY);
        
        // Player Health Bar
        JPanel pHealthPanel = new JPanel(new BorderLayout());
        pHealthPanel.setOpaque(false);
        JLabel pLabel = new JLabel(" " + player.getName() + " HP: ");
        pLabel.setFont(new Font("Arial", Font.BOLD, 14));
        pLabel.setForeground(Color.WHITE);
        pHealthPanel.add(pLabel, BorderLayout.WEST);
        
        playerHealth = new JProgressBar(0, player.getMaxHealth());
        playerHealth.setValue(player.getCurrentHealth());
        playerHealth.setStringPainted(true);
        playerHealth.setString(player.getCurrentHealth() + " / " + player.getMaxHealth());
        playerHealth.setForeground(new Color(50, 205, 50)); // Lime green
        pHealthPanel.add(playerHealth, BorderLayout.CENTER);

        // Enemy Health Bar
        JPanel eHealthPanel = new JPanel(new BorderLayout());
        eHealthPanel.setOpaque(false);
        JLabel eLabel = new JLabel(" " + enemy.getName() + " HP: ");
        eLabel.setFont(new Font("Arial", Font.BOLD, 14));
        eLabel.setForeground(Color.WHITE);
        eHealthPanel.add(eLabel, BorderLayout.WEST);
        
        enemyHealth = new JProgressBar(0, enemy.getMaxHealth());
        enemyHealth.setValue(enemy.getCurrentHealth());
        enemyHealth.setStringPainted(true);
        enemyHealth.setString(enemy.getCurrentHealth() + " / " + enemy.getMaxHealth());
        enemyHealth.setForeground(Color.RED);
        eHealthPanel.add(enemyHealth, BorderLayout.CENTER);

        healthPanel.add(pHealthPanel);
        healthPanel.add(eHealthPanel);
        add(healthPanel, BorderLayout.NORTH);

        // Bottom Panel
        JPanel bottomPanel = new JPanel(new BorderLayout());
        
        // Battle Log
        battleLog = new JTextArea(6, 40);
        battleLog.setEditable(false);
        battleLog.setFont(new Font("Monospaced", Font.BOLD, 14));
        battleLog.setBackground(Color.BLACK);
        battleLog.setForeground(Color.WHITE);
        JScrollPane scrollLog = new JScrollPane(battleLog);
        bottomPanel.add(scrollLog, BorderLayout.CENTER);

        // Action Buttons
        buttonPanel = new JPanel();
        buttonPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        buttonPanel.setBackground(Color.DARK_GRAY);
        
        fightBtn = new JButton("FIGHT");
        healBtn = new JButton("HEAL (" + player.getHealCount() + ")");
        
        thunderboltBtn = new JButton("Thunderbolt");
        quickAttackBtn = new JButton("Quick Attack");
        ironTailBtn = new JButton("Iron Tail");
        electroBallBtn = new JButton("Electro Ball");
        backBtn = new JButton("Back");

        Font btnFont = new Font("Arial", Font.BOLD, 16);
        fightBtn.setFont(btnFont);
        healBtn.setFont(btnFont);
        thunderboltBtn.setFont(btnFont);
        quickAttackBtn.setFont(btnFont);
        ironTailBtn.setFont(btnFont);
        electroBallBtn.setFont(btnFont);
        backBtn.setFont(btnFont);

        fightBtn.addActionListener(e -> showMoveSelect());
        healBtn.addActionListener(e -> executePlayerAction("HEAL"));
        
        thunderboltBtn.addActionListener(e -> executePlayerAction("Thunderbolt"));
        quickAttackBtn.addActionListener(e -> executePlayerAction("Quick Attack"));
        ironTailBtn.addActionListener(e -> executePlayerAction("Iron Tail"));
        electroBallBtn.addActionListener(e -> executePlayerAction("Electro Ball"));
        backBtn.addActionListener(e -> showMainMenu());

        showMainMenu();

        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(bottomPanel, BorderLayout.SOUTH);

        log("A wild " + enemy.getName() + " appeared!");
        setVisible(true);
    }

    private void showMainMenu() {
        gameState = "MAIN";
        buttonPanel.removeAll();
        buttonPanel.setLayout(new GridLayout(1, 2, 10, 10));
        buttonPanel.add(fightBtn);
        healBtn.setText("HEAL (" + player.getHealCount() + ")");
        buttonPanel.add(healBtn);
        buttonPanel.revalidate();
        buttonPanel.repaint();
    }

    private void showMoveSelect() {
        gameState = "MOVE_SELECT";
        buttonPanel.removeAll();
        buttonPanel.setLayout(new GridLayout(2, 3, 10, 10));
        buttonPanel.add(thunderboltBtn);
        buttonPanel.add(quickAttackBtn);
        buttonPanel.add(ironTailBtn);
        buttonPanel.add(electroBallBtn);
        buttonPanel.add(new JLabel("")); // Empty space for layout
        buttonPanel.add(backBtn);
        buttonPanel.revalidate();
        buttonPanel.repaint();
    }

    private void executePlayerAction(String action) {
        disableButtons();
        
        if (action.equals("HEAL")) {
            if (player.getHealCount() > 0) {
                int healed = player.heal();
                healBtn.setText("HEAL (" + player.getHealCount() + ")");
                log(">> " + player.getName() + " healed for " + healed + " HP!");
            } else {
                log(">> No heals left!");
                enableButtons();
                return;
            }
        } else {
            // It's an attack move
            int dmg = 0;
            switch(action) {
                case "Thunderbolt": dmg = player.useThunderbolt(); break;
                case "Quick Attack": dmg = player.useQuickAttack(); break;
                case "Iron Tail": dmg = player.useIronTail(); break;
                case "Electro Ball": dmg = player.useElectroBall(); break;
            }
            
            if (dmg > 0) {
                enemy.takeDamage(dmg);
                battlePanel.flashScreen();
                battlePanel.shakeEnemy();
                log(">> " + player.getName() + " used " + action + " for " + dmg + " damage!");
            } else {
                log(">> " + player.getName() + " used " + action + " but it missed!");
            }
        }

        updateHealthBars();

        if (enemy.getCurrentHealth() <= 0) {
            log(">> You defeated the " + enemy.getName() + "!");
            JOptionPane.showMessageDialog(this, "You Win! The " + enemy.getName() + " fainted.", "Victory", JOptionPane.INFORMATION_MESSAGE);
            return; // End game, leave buttons disabled
        }

        // Delay enemy turn for better UX
        Timer timer = new Timer(1500, e -> {
            enemyTurn();
            ((Timer)e.getSource()).stop();
        });
        timer.setRepeats(false);
        timer.start();
    }

    private void enemyTurn() {
        // Enemy logic
        if (enemy.getCurrentHealth() < 50 && Math.random() < 0.2) {
            int healed = enemy.heal();
            log("<< " + enemy.getName() + " healed itself for " + healed + " HP!");
        } else {
            int moveIdx = (int)(Math.random() * 4);
            int dmg = 0;
            String moveName = "";
            switch (moveIdx) {
                case 0: moveName = "Flamethrower"; dmg = enemy.useFlamethrower(); break;
                case 1: moveName = "Fire Blast"; dmg = enemy.useFireBlast(); break;
                case 2: moveName = "Slash"; dmg = enemy.useSlash(); break;
                case 3: moveName = "Dragon Claw"; dmg = enemy.useDragonClaw(); break;
            }
            
            if (dmg > 0) {
                player.takeDamage(dmg);
                battlePanel.flashScreen(); // flash screen to indicate player took damage
                log("<< " + enemy.getName() + " used " + moveName + " for " + dmg + " damage!");
            } else {
                log("<< " + enemy.getName() + " used " + moveName + " but it missed!");
            }
        }

        updateHealthBars();

        if (player.getCurrentHealth() <= 0) {
            log("<< You were defeated by " + enemy.getName() + "...");
            JOptionPane.showMessageDialog(this, "You Lost! You blacked out.", "Game Over", JOptionPane.ERROR_MESSAGE);
        } else {
            enableButtons();
            showMainMenu();
        }
    }

    private void updateHealthBars() {
        playerHealth.setValue(player.getCurrentHealth());
        playerHealth.setString(player.getCurrentHealth() + " / " + player.getMaxHealth());
        
        enemyHealth.setValue(enemy.getCurrentHealth());
        enemyHealth.setString(enemy.getCurrentHealth() + " / " + enemy.getMaxHealth());
    }

    private void log(String msg) {
        battleLog.append(msg + "\n");
        // Auto-scroll to bottom
        battleLog.setCaretPosition(battleLog.getDocument().getLength());
    }

    private void disableButtons() {
        fightBtn.setEnabled(false);
        healBtn.setEnabled(false);
        thunderboltBtn.setEnabled(false);
        quickAttackBtn.setEnabled(false);
        ironTailBtn.setEnabled(false);
        electroBallBtn.setEnabled(false);
        backBtn.setEnabled(false);
    }

    private void enableButtons() {
        fightBtn.setEnabled(true);
        if (player.getHealCount() > 0) {
            healBtn.setEnabled(true);
        }
        thunderboltBtn.setEnabled(true);
        quickAttackBtn.setEnabled(true);
        ironTailBtn.setEnabled(true);
        electroBallBtn.setEnabled(true);
        backBtn.setEnabled(true);
    }
}
