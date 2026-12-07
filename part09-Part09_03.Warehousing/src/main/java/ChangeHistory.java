import java.util.ArrayList;
import java.util.Collections;

public class ChangeHistory {
    
    private ArrayList<Double> changeHistory;

    public ChangeHistory() {
        changeHistory = new ArrayList<Double>();
    }

    public void add(double status) {
        changeHistory.add(status);
    }

    public void clear() {
        changeHistory.clear();
    }

    public double maxValue() {
        if (changeHistory.isEmpty()) {
            return 0;
        }

        return Collections.max(changeHistory);
    }

    public double minValue() {
        if (changeHistory.isEmpty()) {
            return 0;
        }

        return Collections.min(changeHistory);
    }

    public double average() {
        if (changeHistory.isEmpty()) {
            return 0;
        }

        double sum = 0;

        for (double number : changeHistory) {
            sum += number;
        }

        return sum / changeHistory.size();
    }

    @Override
    public String toString() {
        return changeHistory.toString();
    }
}
