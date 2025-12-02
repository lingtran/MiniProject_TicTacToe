/****
 * Summer 2023 Course:
 *  EN.605.201.83
 * @author Ling Tran
 * Description:
 *  DiagonalCoordinates interface representing lists of coordinates
 *  on board that can win the game in diagonal fashion.
 */

public interface DiagonalCoordinates
{
    /****
     * Winning coordinates in diagonal starting from top left of the board.
     * @return multidimensional array of row-column int tuples.
     * @author Ling Tran
     */
    default int[][] fromTopLeft()
    {
        return new int[][]{{0, 0}, {1, 1}, {2, 2}, {3, 3}};
    };

    /****
     * Winning coordinates in diagonal starting from top right of the board.
     * @return multidimensional array of row-column int tuples.
     * @author Ling Tran
     */
    default int[][] fromTopRight()
    {
        return new int[][]{{0, 3}, {1, 2}, {2, 1}, {3, 0}};
    };
}
