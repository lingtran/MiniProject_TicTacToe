/****
 * Summer 2023 Course:
 *  EN.605.201.83
 * @author Ling Tran
 * Description:
 *  VerticalCoordinates interface representing lists of coordinates
 *  on board that can win the game in vertical fashion.
 */

public interface VerticalCoordinates
{
    /****
     * Winning coordinates in vertical via first column of the board.
     * @return multidimensional array of row-column int tuples.
     * @author Ling Tran
     */
    default int[][] firstCol()
    {
        return new int[][]{{0, 0}, {1, 0}, {2, 0}, {3, 0}};
    }

    /****
     * Winning coordinates in vertical via second column of the board.
     * @return multidimensional array of row-column int tuples.
     * @author Ling Tran
     */
    default int[][] secondCol()
    {
        return new int[][]{{0, 1}, {1, 1}, {2, 1}, {3, 1}};
    }

    /****
     * Winning coordinates in vertical via third column of the board.
     * @return multidimensional array of row-column int tuples.
     * @author Ling Tran
     */
    default int[][] thirdCol()
    {
        return new int[][]{{0, 2}, {1, 2}, {2, 2}, {3, 2}};
    }

    /****
     * Winning coordinates in vertical via fourth column of the board.
     * @return multidimensional array of row-column int tuples.
     * @author Ling Tran
     */
    default int[][] fourthCol()
    {
        return new int[][]{{0, 3}, {1, 3}, {2, 3}, {3, 3}};
    }
}
