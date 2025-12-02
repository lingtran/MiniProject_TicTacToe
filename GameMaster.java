/****
 * Summer 2023 Course:
 *  EN.605.201.83
 * @author Ling Tran
 * Description:
 *  GameMaster class responsible for giving prompts to players, calls on
 *  Playbook strategies to evaluate Board state in order to determine if
 *  winner or draw exists.
 *  Announces messages accordingly.
 */

import java.util.ArrayList;

public class GameMaster implements Formatter
{
    /****
     * Constructor.
     * @author Ling Tran
     */
    public GameMaster()
    {
        setPlays();
    }

    private ArrayList<Playbook> plays;

    /****
     * Sets up GameMaster instance with list of strategy plays to evaluate if
     * winner or draw exists.
     * @author Ling Tran
     */
    private void setPlays()
    {
        this.plays = new ArrayList<Playbook>();
        plays.add(new DiagonalStrategy());
        plays.add(new HorizontalStrategy());
        plays.add(new VerticalStrategy());
    }

    /****
     * Getter for plays attribute.
     * @return array list of playbook instances.
     * @author Ling Tran
     */
    private ArrayList<Playbook> getPlays()
    {
        return this.plays;
    }

    /****
     * Instruction prompt for entering a cell attribute, addressing the
     * current turn's player.
     * @param cellAttribute = string value for cell property (row or column).
     * @param player = player's name/token.
     * @author Ling Tran
     */
    public void prompt(String cellAttribute, String player)
    {
        String template = "Enter a %1$s [0, 1, 2, 3] for player %2$s: ";
        String instruction = String.format(template, cellAttribute, player);
        displayInline(instruction);
    }

    /****
     * Prompt informing that an entered cell position is already occupied.
     * @author Ling Tran
     */
    public void informNotPermittedMove()
    {
        display("Cell is occupied. Try a different position.");
    }

    /****
     * Evaluates the board for winner, draw, or the game remains in progress;
     * also determines if spots are open for the game to continue.
     * @param board = current state of board instance in session.
     * @return string value of result.
     * @author Ling Tran
     */
    public String evaluate(Board board)
    {
        boolean hasOpenSpots = board.hasOpenSpots();
        String result = runsResult(board);
        boolean noWinner = result.isEmpty();

        if (!hasOpenSpots && noWinner)
        {
            return "It's a draw!!";
        }

        return result;
    }

    /****
     * Loop through list of strategies against current state of the board.
     * @param board = current state of board instance in session.
     * @return string value of result of current state (winner, draw, or none).
     * @author Ling Tran
     */
    private String runsResult(Board board)
    {
        String result = "";
        for (Playbook strategy : getPlays())
        {
            String winner = strategy.analyze(board);
            if (!winner.isEmpty())
            {
                result = announceWinner(winner);
                break;
            }
        }

        return result;
    }

    /****
     * Formats announcement of winner into a string.
     * @param token = string value of winner's token.
     * @return Decorated winner announcement with player's token.
     * @author Ling Tran
     */
    private String announceWinner(String token)
    {
        return String.format("Player %s wins!!", token);
    }
}
