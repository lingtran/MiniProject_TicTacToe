/****
 * Summer 2023 Course:
 *  EN.605.201.83
 * @author Ling Tran
 * Description:
 *  Game class responsible for running turns between the two players,
 *  facilitating interactions between the board and game master.
 *  Currently, Player X will always go first with this setup.
 */

import java.util.ArrayList;
import java.util.Scanner;

public class Game implements Formatter
{
    /****
     * Constructor instantiating relevant classes needed to execute a session
     * of play.
     *
     * @author Ling Tran
     */
    public Game()
    {
        setIsInSession(false);
        this.board = new Board();
        this.players.add(new PlayerX());
        this.players.add(new PlayerO());
        this.gameMaster = new GameMaster();
        this.scanner = new Scanner(System.in);
    }

    /****
     * Game attributes
     * @author Ling Tran
     */
    private Scanner scanner;
    private Board board;
    private GameMaster gameMaster;
    private ArrayList<Player> players = new ArrayList<>();
    private boolean isInSession;

    /****
     * Setter to encapsulate isInSession.
     * @param inSession = boolean game attribute.
     * @author Ling Tran
     */
    private void setIsInSession(boolean inSession)
    {
        this.isInSession = inSession;
    }

    /****
     * Getter to encapsulate isInSession.
     * @return boolean value of game attribute.
     * @author Ling Tran
     */
    private boolean getIsInSession()
    {
        return this.isInSession;
    }

    /****
     * Getter to encapsulate board instance.
     * @return a board instance
     * @author Ling Tran
     */
    private Board getBoard()
    {
        return this.board;
    }

    /****
     * Sets game attribute to a new Board instance.
     * @author Ling Tran
     */
    private void resetBoard()
    {
        this.board = new Board();
    }

    /****
     * Getter to encapsulate list of players in game.
     * @return list of players.
     * @author Ling Tran
     */
    public ArrayList<Player> getPlayers()
    {
        return this.players;
    }

    /****
     * Getter to encapsulate game master.
     * @return instance of game master.
     */
    public GameMaster getGameMaster()
    {
        return this.gameMaster;
    }

    /****
     * Core logic executing an active game session.
     * Facilitates prompting players when their respective turns, and
     * enabling players to mark their tokens accordingly.
     * Also calls on the game master to evaluate moves in order to make the
     * call for winner or if a draw.
     * Resets the board when active session ends.
     * @author Ling Tran
     */
    public void go()
    {
        setIsInSession(true);

        do
        {
            for (Player player : getPlayers())
            {
                getBoard().draw();
                Cell targetCell = runTurnFor(player);
                player.placeToken(targetCell);
                String result = getGameMaster().evaluate(getBoard());
                if (!result.isEmpty())
                {
                    getBoard().draw();
                    display(result);
                    stop();
                    break;
                }
            }
        } while (getIsInSession());

        resetBoard();
    }

    /****
     * Stops the game by setting game attribute isInSession to false.
     * @author Ling Tran
     */
    public void stop()
    {
        setIsInSession(false);
    }

    /****
     * Main turn logic for individual player. Game master prompts for inputs.
     * Validates if target cell is free or not.
     * @param player = instance of Player with name attribute.
     * @return a Cell instance if it is free, otherwise returns null.
     * @author Ling Tran
     */
    private Cell runTurnFor(Player player)
    {
        Cell targetCell = null;

        while (targetCell == null)
        {
            getGameMaster().prompt("row", player.getName());
            int rowInput = scanner.nextInt();
            getGameMaster().prompt("column", player.getName());
            int colInput = scanner.nextInt();

            targetCell = getBoard().getCell(rowInput, colInput);

            if (!targetCell.isNotOccupied())
            {
                getGameMaster().informNotPermittedMove();
                targetCell = null;
            }
        }
        return targetCell;
    }
}
