/****
 * Summer 2023 Course:
 *  EN.605.201.83
 * @author Ling Tran
 * Description:
 *  DiagonalStrategy class responsible for strategy-specific coordinates and
 *  related behaviors. Inherits from Playbook and implements
 *  DiagonalCoordinates interface.
 */

import java.util.ArrayList;

public class DiagonalStrategy extends Playbook implements DiagonalCoordinates
{
    /****
     * Constructor.
     * Calls super() because class extends Playbook.
     * @author Ling Tran
     */
    public DiagonalStrategy()
    {
        super();
    }

    /****
     * Invokes DiagonalCoordinates interface coordinates.
     * @return list of grouped coordinates for winning strategy.
     * @author Ling Tran
     */
    public ArrayList<int[][]> coordinates()
    {
        ArrayList<int[][]> positions = new ArrayList<>();
        positions.add(fromTopLeft());
        positions.add(fromTopRight());
        return positions;
    }
}
