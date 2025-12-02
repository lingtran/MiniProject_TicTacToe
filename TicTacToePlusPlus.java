/****
 * Summer 2023 Course:
 *  EN.605.201.83
 * @author Ling Tran
 * Submission:
 *  Project 1 -- Implements variation of class tic-tac-toe game.
 * Approach:
 *  When one player has placed four tokens in a horizontal, vertical, or
 *  diagonal row on the grid the game is over and that player wins.
 *  A draw occurs when all the cells on the grid are filled and neither
 *  player has achieved a win.
 *  The game proceeds until there is a winner or a draw.
 *  The program should display the starting grid.
 *  The program should alternatively prompt each player to enter a token, and
 *  determine if there is a winner, a draw, or the players should continue to
 *  be prompted.
 *  The program should display the final game status and display the winner
 *  if there is one.
 *  If a grid cell is already occupied, a player is not permitted to place a
 *  token there.
 */

import java.util.Scanner;

/****
 * main class
 */
public class TicTacToePlusPlus
{
    /****
     * Main method reads input and holds control flow logic with inputs
     * related to whether or not to play the game or quit session entirely.
     *
     * Also instantiates menu, game, and scanner to facilitate the flow.
     *
     * Has exceptions handling.
     *
     * @param args = null;
     * @author Ling Tran
     */
    public static void main(String[] args)
    {
        Game game = new Game();
        Menu menu = new Menu(game);
        Scanner scanner = new Scanner(System.in);
        int choice;

        do
        {
            try
            {
                menu.showPrompt();
                int input = scanner.nextInt();
                choice = menu.read(input);
            } catch (Exception e)
            {
                String message = e.getMessage();
                if (e.getMessage() == null)
                {
                    message = "Invalid entry";
                }
                System.out.println(String.format("Error: %s", message));
                break;
            }
        } while (choice != menu.getQuit());
    }


}
