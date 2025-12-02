/****
 * Summer 2023 Course:
 *  EN.605.201.83
 * @author Ling Tran
 * Description:
 *  VerticalStrategy class responsible for strategy-specific coordinates and
 *  related behaviors. Inherits from Playbook and implements
 *  VerticalCoordinates interface.
 */

import java.util.ArrayList;

public class VerticalStrategy extends Playbook
        implements VerticalCoordinates
{
    /****
     * Constructor.
     * Calls super() because class extends Playbook.
     * @author Ling Tran
     */
    public VerticalStrategy()
    {
        super();
    }

    /****
     * Invokes VerticalCoordinates interface coordinates.
     * @return list of grouped coordinates for winning strategy.
     * @author Ling Tran
     */
    public ArrayList<int[][]> coordinates()
    {
        ArrayList<int[][]> positions = new ArrayList<>();
        positions.add(firstCol());
        positions.add(secondCol());
        positions.add(thirdCol());
        positions.add(fourthCol());
        return positions;
    }
}
