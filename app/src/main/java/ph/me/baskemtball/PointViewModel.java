package ph.me.baskemtball;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class PointViewModel extends ViewModel {

    private MutableLiveData<Integer> points1;
    private MutableLiveData<Integer> points2;

    public MutableLiveData<Integer> getPoints1() {
        if (points1 == null){
            points1 = new MutableLiveData<>();
            points1.setValue(0);
        }
        return points1;
    }

    public void setPoints1(MutableLiveData<Integer> points) {
        if (points1 == null){
            points1 = new MutableLiveData<>();
        }
        this.points1 = points;
    }
    public void addPoints1(int p) {
        if (points1 == null){
            points1 = new MutableLiveData<>();
            points1.setValue(0);
        }
        int currentPoints = points1.getValue();
        points1.setValue(currentPoints+p);
    }

    public MutableLiveData<Integer> getPoints2() {
        if (points2 == null){
            points2 = new MutableLiveData<>();
            points2.setValue(0);
        }
        return points1;
    }

    public void setPoints2(MutableLiveData<Integer> points) {
        if (points2 == null){
            points2 = new MutableLiveData<>();
        }
        this.points2 = points;
    }
    public void addPoints2(int p) {
        if (points2 == null){
            points2 = new MutableLiveData<>();
            points2.setValue(0);
        }
        int currentPoints = points2.getValue();
        points2.setValue(currentPoints+p);
    }
}
