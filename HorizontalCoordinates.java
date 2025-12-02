/****
 * Summer 2023 Course:
 *  EN.605.201.83
 * @author Ling Tran
 * Description:
 *  HorizontalCoordinates interface representing lists of coordinates
 *  on board that can win the game in horizontal fashion.
 */

public interface HorizontalCoordinates
{
    /****
     * Winning coordinates in horizontal via first row of the board.
     * @return multidimensional array of row-column int tuples.
     * @author Ling Tran
     */
    default int[][] firstRow()
    {
        return new int[][]{{0, 0}, {0, 1}, {0, 2}, {0, 3}};
    }

    /****
     * Winning coordinates in horizontal via second row of the board.
     * @return multidimensional array of row-column int tuples.
     * @author Ling Tran
     */
    default int[][] secondRow()
    {
        return new int[][]{{1, 0}, {1, 1}, {1, 2}, {1, 3}};
    }

    /****
     * Winning coordinates in horizontal via third row of the board.
     * @return multidimensional array of row-column int tuples.
     * @author Ling Tran
     */
    default int[][] thirdRow()
    {
        return new int[][]{{2, 0}, {2, 1}, {2, 2}, {2, 3}};
    }

    /****
     * Winning coordinates in horizontal via fourth row of the board.
     * @return multidimensional array of row-column int tuples.
     * @author Ling Tran
     */
    default int[][] fourthRow()
    {
        return new int[][]{{3, 0}, {3, 1}, {3, 2}, {3, 3}};
    }
}
