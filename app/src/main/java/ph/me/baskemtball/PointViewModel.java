package ph.me.baskemtball;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class PointViewModel extends ViewModel {

    private MutableLiveData<Integer> points;

    public MutableLiveData<Integer> getPoints() {
        if (points == null){
            points = new MutableLiveData<>();
            points.setValue(0);
        }
        return points;
    }

    public void setPoints(MutableLiveData<Integer> points) {
        if (points == null){
            points = new MutableLiveData<>();
        }
        this.points = points;
    }
    public void addPoints(int p) {
        if (points == null){
            points = new MutableLiveData<>();
            points.setValue(0);
        }
        int currentPoints = points.getValue();
        points.setValue(currentPoints+p);
    }
}
