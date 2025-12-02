/****
 * Summer 2023 Course:
 *  EN.605.201.83
 * @author Ling Tran
 * Description:
 *  Playbook class responsible for analyzing the board for winning streaks.
 */

import java.util.ArrayList;

public abstract class Playbook
{
    /****
     * Abstract method for returning winning coordinates.
     * @return multidimensional array of int row-value paired positions.
     * @author Ling Tran
     */
    protected abstract ArrayList<int[][]> coordinates();

    /****
     * Core method to analyze the board for any winning streaks.
     * @param board = current state of the board instance for game in play.
     * @return string value representing winning token; empty string means
     * either the game continues or is a draw.
     * @author Ling Tran
     */
    public String analyze(Board board)
    {
        String winningToken = "";
        for (int[][] subset : coordinates())
        {
            ArrayList<Cell> cells = board.getCellsByCoordinates(subset);
            if (hasWinningStreak(cells))
            {
                winningToken = cells.get(0).getToken();
                break;
            }
        }

        return winningToken;
    }

    /****
     * Loops through each cell to build a string holding all the tokens
     * occupied each cell. Checks if all the tokens are the same and
     * if the total number of tokens match the required number of cells in a
     * winning streak on the board.
     * @param cells = list of cells representing a segment of the board in a
     *              particular direction.
     * @return boolean value for whether all the tokens are the same and
     * cover the required number of cells to win.
     */
    protected boolean hasWinningStreak(ArrayList<Cell> cells)
    {
        String tokens = "";
        for (Cell cell : cells)
        {
            tokens = tokens.concat(cell.getToken());
        }

        if (tokens.length() < cells.size())
        {
            return false;
        }

        return hasAllSame(cells);
    }

    /****
     * Loops through each cell to compare individual tokens to each other and
     * determine if completely identical.
     * @param cells = list of cells representing a segment of the board.
     * @return boolean value for whether all the tokens are the same.
     * @author Ling Tran
     */
    private boolean hasAllSame(ArrayList<Cell> cells)
    {
        boolean isAllSame = true;
        for (int i = 0; i < cells.size() - 1; i++)
        {
            Cell current = cells.get(i);
            Cell next = cells.get(i + 1);
            if (!current.getToken().equals(next.getToken()))
            {
                isAllSame = false;
                break;
            }
        }
        return isAllSame;
    }
}
