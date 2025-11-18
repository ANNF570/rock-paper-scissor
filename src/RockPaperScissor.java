import java.util.Random;

public class RockPaperScissor {

    private static final String[] computerChoices = {"Rock", "Paper", "Scissors"};
    private String computerChoice;
    private int computerScore, playerScore;
    private Random random;

    public RockPaperScissor() {
        random = new Random();
    }

    public String playRockPaperScissor(String playerChoice) {
        computerChoice = computerChoices[random.nextInt(computerChoices.length)];
        String result;

        if (computerChoice.equals(playerChoice)) {
            result = "Draw";
        } else if (
                (playerChoice.equals("Rock") && computerChoice.equals("Scissors")) ||
                        (playerChoice.equals("Paper") && computerChoice.equals("Rock")) ||
                        (playerChoice.equals("Scissors") && computerChoice.equals("Paper"))
        ) {
            result = "Player Wins";
            playerScore++;
        } else {
            result = "Computer Wins";
            computerScore++;
        }

        return result;
    }

    public String getComputerChoice() {
        return computerChoice;
    }

    public int getComputerScore() {
        return computerScore;
    }

    public int getPlayerScore() {
        return playerScore;
    }
}
