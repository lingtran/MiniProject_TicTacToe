/****
 * Summer 2023 Course:
 *  EN.605.201.83
 * @author Ling Tran
 * Description:
 *  Menu class contains source of truth for options to play or quit the game.
 *  Constructor accepts an instance of Game.
 */

import java.io.IOException;

public class Menu implements Formatter
{
    /****
     * Constructor
     * @param game = Instance of game received to start or stop a session.
     * @author Ling Tran
     */
    public Menu(Game game)
    {
        this.game = game;
    }

    /****
     * Constants representing int values.
     * @author Ling Tran
     */
    private final int PLAY = 1;
    private final int QUIT = 2;

    /****
     * Encapsulate access to Game instance.
     * @author Ling Tran
     */
    private Game game;
    private Game getGame()
    {
        return this.game;
    }

    /****
     * Getter for QUIT constant.
     * @return int value representing QUIT.
     * @author Ling Tran
     */
    public int getQuit()
    {
        return QUIT;
    }

    /****
     * Displays options to guide user interaction with program.
     *
     * @author Ling Tran
     */
    public void showPrompt()
    {
        display("""
                          \nHello there! Menu:
                              1 - to play tic-tac-toe
                              2 - to quit
                          """);
        displayInline("Enter option >> ");
    }

    /****
     * Core control flow based on user-provided input choice.
     *
     * @param choice = user-provided integer representing 'play' or 'quit' game.
     * @return user-provided choice
     * @throws IOException when invalid value given.
     */
    public int read(int choice) throws IOException
    {
        switch (Integer.valueOf(choice))
        {
            case PLAY:
                getGame().go();
                break;
            case QUIT:
                getGame().stop();
                break;
            default:
                String errorMessage = "Invalid value " + choice;
                throw new IOException(errorMessage);
        }
        return choice;
    }
}
