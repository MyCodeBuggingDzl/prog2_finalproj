import java.util.Comparator;

/** Alternative ordering: calculated pay descending, then employee name ascending. */
public class PayComparator implements Comparator<Employee> {
    @Override
    public int compare(Employee first, Employee second) {
        int byPay = Double.compare(second.calculatePay(), first.calculatePay());
        if (byPay != 0) return byPay;
        return first.getName().compareToIgnoreCase(second.getName());
    }
}
