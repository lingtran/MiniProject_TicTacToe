/****
 * Summer 2023 Course:
 *  EN.605.201.83
 * @author Ling Tran
 * Description:
 *  HorizontalStrategy class responsible for strategy-specific coordinates and
 *  related behaviors. Inherits from Playbook and implements
 *  HorizontalCoordinates interface.
 */

import java.util.ArrayList;

public class HorizontalStrategy extends Playbook
        implements HorizontalCoordinates
{
    /****
     * Constructor.
     * Calls super() because class extends Playbook.
     * @author Ling Tran
     */
    public HorizontalStrategy()
    {
        super();
    }

    /****
     * Invokes HorizontalCoordinates interface coordinates.
     * @return list of grouped coordinates for winning strategy.
     * @author Ling Tran
     */
    public ArrayList<int[][]> coordinates()
    {
        ArrayList<int[][]> positions = new ArrayList<>();
        positions.add(firstRow());
        positions.add(secondRow());
        positions.add(thirdRow());
        positions.add(fourthRow());
        return positions;
    }
}
