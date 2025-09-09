package in.stl.staticdecay2;

import java.util.*;

public class GameLogic {

    private static final int MAX_LOG_MESSAGES = 10;
    private static final String INITIAL_ZONE_NAME = "Radio Tower";

    private final Player player;
    private final Sanctuary sanctuary;
    private final Map<String, GameZone> worldMap = new HashMap<>();
    private final GameZone currentZone;
    private int gameDay = 1;
    private boolean isNight = false;
    private final Random random = new Random();
    private final Scanner scanner = new Scanner(System.in);
    private final List<String> messageLog = new ArrayList<>();
    private boolean gameOver = false;

    public GameLogic() {
        sanctuary = new Sanctuary();
        initializeWorld();
        // BUG FIX: Player starting position now matches the map layout.
        player = new Player(3, 5);
        currentZone = worldMap.get(INITIAL_ZONE_NAME);
        currentZone.addCharacter(player);
        log("The broadcast is sent. Hope is a dangerous thing.");
    }

    private void log(String message) {
        messageLog.add(message);
        if (messageLog.size() > MAX_LOG_MESSAGES) {
            messageLog.remove(0);
        }
    }

    private String getLastLogMessage() {
        return messageLog.isEmpty() ? "All is quiet." : messageLog.get(messageLog.size() - 1);
    }

    private char[][] stringArrayToCharArray(String[] sa) {
        return Arrays.stream(sa)
                .map(String::toCharArray)
                .toArray(char[][]::new);
    }

    private void initializeWorld() {
        final String[] towerLayout = {
                "##########",
                "#........#",
                "#..S.....#",
                "#........#",
                "#...T....#",
                "#..@.....#",
                "#........#",
                "##########"
        };

        GameZone tower = new GameZone(INITIAL_ZONE_NAME, stringArrayToCharArray(towerLayout));
        tower.addCharacter(new Survivor("Ben", Skill.SCAVENGER, 3, 2));
        worldMap.put(INITIAL_ZONE_NAME, tower);
    }

    public void run() {
        while (!gameOver) {
            printGameState();
            handlePlayerInput();

            if (!gameOver) {
                handleNpcTurns();
            }
        }
        System.out.println("\nThe static claims another soul...");
        scanner.close();
    }

    private void handleNpcTurns() {
        // BUG FIX: Use getter for encapsulation.
        List<Character> charactersToProcess = new ArrayList<>(currentZone.getCharacters());

        for (Character character : charactersToProcess) {
            if (character instanceof Player || !character.isAlive()) {
                continue;
            }

            if (character instanceof Creature || character instanceof ChorusMember) {
                // BUG FIX: Use getters for encapsulation.
                int distance = Math.abs(player.getX() - character.getX()) + Math.abs(player.getY() - character.getY());

                if (distance == 1) {
                    int damage = character.getAttack();
                    player.takeDamage(damage);
                    log(character.getName() + " attacks you for " + damage + " damage!");

                    if (!player.isAlive()) {
                        log("Your vision fades to black.");
                        gameOver = true;
                        return;
                    }
                } else if (distance < 8) {
                    // BUG FIX: Improved NPC movement logic.
                    int dx = Integer.signum(player.getX() - character.getX());
                    int dy = Integer.signum(player.getY() - character.getY());

                    int newX = character.getX() + dx;
                    int newY = character.getY() + dy;

                    boolean canMoveX = dx != 0 && currentZone.getTile(newX, character.getY()) != '#';
                    boolean canMoveY = dy != 0 && currentZone.getTile(character.getX(), newY) != '#';

                    if (canMoveX && canMoveY) {
                        if (random.nextBoolean()) {
                            character.setX(newX);
                        } else {
                            character.setY(newY);
                        }
                    } else if (canMoveX) {
                        character.setX(newX);
                    } else if (canMoveY) {
                        character.setY(newY);
                    }
                }
            }
        }
    }

    private void printGameState() {
        System.out.println("\033[H\033[2J");
        System.out.flush();

        System.out.println("--- Static Decay 2: The Crimson Chorus ---");
        System.out.printf("Day %d (%s) | Location: %s\n", gameDay, isNight ? "Night" : "Day",
                currentZone.getName());
        System.out.println(sanctuary.getStatus());
        // BUG FIX: Use getters for encapsulation.
        System.out.printf("Player HP: %d/%d\n", player.getHp(), player.getMaxHp());
        System.out.println("-".repeat(60));

        char[][] displayGrid = new char[currentZone.getHeight()][currentZone.getWidth()];
        for (int y = 0; y < currentZone.getHeight(); y++) {
            for (int x = 0; x < currentZone.getWidth(); x++) {
                displayGrid[y][x] = currentZone.getTile(x, y);
            }
        }

        // BUG FIX: Use getter for encapsulation.
        for (Character character : currentZone.getCharacters()) {
            if (!character.isAlive()) {
                continue;
            }

            char symbol;
            if (character instanceof Player) {
                symbol = CharacterSymbol.PLAYER.getSymbol();
            } else if (character instanceof Survivor) {
                symbol = CharacterSymbol.SURVIVOR.getSymbol();
            } else if (character instanceof ChorusMember) {
                symbol = CharacterSymbol.CHORUS_MEMBER.getSymbol();
            } else if (character instanceof Creature) {
                symbol = CharacterSymbol.CREATURE.getSymbol();
            } else {
                symbol = CharacterSymbol.UNKNOWN.getSymbol();
            }
            // BUG FIX: Render characters on the display grid.
            if (character.getY() >= 0 && character.getY() < currentZone.getHeight()
                    && character.getX() >= 0 && character.getX() < currentZone.getWidth()) {
                displayGrid[character.getY()][character.getX()] = symbol;
            }
        }

        for (char[] row : displayGrid) {
            System.out.println(new String(row));
        }

        System.out.println("-".repeat(60));
        System.out.println("LOG: " + getLastLogMessage());
        System.out.println("-".repeat(60));
        System.out.print("COMMANDS: [W/A/S/D] Move | [T] Talk | [M] Manage Sanctuary | " +
                "[Q] Quit\n> ");
    }

    private void handlePlayerInput() {
        String input = scanner.nextLine().trim().toUpperCase();
        if (input.isEmpty()) return;

        char command = input.charAt(0);
        boolean turnTaken = false;

        switch (command) {
            case 'W', 'A', 'S', 'D' -> {
                movePlayer(command);
                turnTaken = true;
            }
            case 'T' -> talkToSurvivor();
            case 'M' -> manageSanctuary();
            case 'Q' -> {
                log("You give up.");
                gameOver = true;
            }
            default -> log("Unknown command.");
        }

        if (turnTaken && !gameOver) {
            advanceTime();
        }
    }

    private void movePlayer(char dir) {
        // BUG FIX: Use getters for encapsulation.
        int newX = player.getX();
        int newY = player.getY();

        switch (dir) {
            case 'W' -> newY--;
            case 'A' -> newX--;
            case 'S' -> newY++;
            case 'D' -> newX++;
        }

        // BUG FIX: Use getter for encapsulation.
        for (Character target : currentZone.getCharacters()) {
            if (target.getX() == newX && target.getY() == newY && target.isAlive() &&
                    !(target instanceof Player)) {

                int damage = player.getAttack();
                target.takeDamage(damage);
                log("You strike the " + target.getName() + " for " + damage + " damage!");

                if (!target.isAlive()) {
                    log("You defeated the " + target.getName() + "!");
                }
                return;
            }
        }

        if (currentZone.getTile(newX, newY) != '#') {
            player.setX(newX);
            player.setY(newY);
            log("You move.");
        } else {
            log("A wall blocks your path.");
        }
    }

    private void talkToSurvivor() {
        // BUG FIX: Use getters for encapsulation.
        currentZone.getCharacters().stream()
                .filter(c -> c instanceof Survivor && Math.abs(c.getX() - player.getX()) <= 1
                        && Math.abs(c.getY() - player.getY()) <= 1)
                .findFirst()
                .ifPresentOrElse(c -> {
                    Survivor s = (Survivor) c;
                    if (sanctuary.isMember(s)) {
                        log(s.getName() + ": 'Good to see you. Stay safe.'");
                    } else {
                        sanctuary.addSurvivor(s);
                        log(s.getName() + " (Skill: " + s.getSkill() + ") has joined the Sanctuary!");
                    }
                }, () -> log("No one is close enough to talk to."));
    }

    private void manageSanctuary() {
        System.out.println("\n--- SANCTUARY REPORT ---");
        System.out.println("SURVIVORS: ");

        sanctuary.getCommunity().forEach(s -> {
            System.out.printf("- %s (%s), Morale: %d\n", s.getName(), s.getSkill(), s.getMorale());
        });

        System.out.println("\nDEFENSES: ");
        // BUG FIX: Use getter for encapsulation and correct format string.
        sanctuary.getDefenses().values().forEach(d -> {
            System.out.printf("- %s (Lvl %d/%d)\n", d.getName(), d.getLevel(), d.getMaxLevel());
        });

        System.out.println("\nPress Enter to return...");
        scanner.nextLine();
    }

    private void advanceTime() {
        isNight = !isNight;
        log(isNight ? "Darkness falls. The air grows cold." : "The sun rises, burning away the shadows.");

        if (!isNight) {
            gameDay++;
            log(sanctuary.dailyUpdate());
            if (gameDay > 2 && random.nextDouble() < 0.3) {
                handleRaid();
            }
        }
    }

    private void handleRaid() {
        log("RAID! The Crimson Chorus is at the gates!");
        int raidStrength = (2 + gameDay / 2) * 20;
        int defense = sanctuary.getDefenseRating();

        if (defense > raidStrength) {
            log("Your defenses held up! The Chorus is repelled... for now.");
        } else {
            log("The barricades splinter under their assault! They've breached the walls!");
            sanctuary.getCommunity().forEach(s -> s.changeMorale(-20));
            log("The raid was costly. Morale has plummeted.");
        }
    }
}
