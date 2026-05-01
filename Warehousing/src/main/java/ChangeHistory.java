import java.util.ArrayList;
import java.util.Collections;

public class ChangeHistory {

    private ArrayList<Double> historyValue;

    public ChangeHistory(){
        historyValue = new ArrayList<>();
    }

    public void add(double status){
        this.historyValue.add(status);
    }

    public void clear(){
        this.historyValue.clear();
    }

    public double maxValue(){
        if(historyValue.isEmpty()){
            return 0.0;
        }
        return Collections.max(historyValue);
    }

    public double minValue(){
        if(historyValue.isEmpty()){
            return 0.0;
        }
        return Collections.min(historyValue);
    }

    public double average(){
        double average = 0.0;

        if(historyValue.isEmpty()){
            return average;
        }
  
        for(Double history:historyValue){
            average += history;
        }
        average = average/historyValue.size();

        return average;

    }


    @Override
    public String toString(){
        return this.historyValue.toString();
    }



}
