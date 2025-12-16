package ph.me.baskemtball;

import androidx.lifecycle.ViewModel;

public class PointViewModel extends ViewModel {
    private int points = 0;

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }
    public void addPoints(int p){
        points+=p;
    }
}
