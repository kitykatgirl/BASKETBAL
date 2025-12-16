package ph.me.baskemtball;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import ph.me.baskemtball.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    PointViewModel pointViewModel;
ActivityMainBinding bindingOfIsaac; // Isaac and his Isaac lived in an Isaac on a small Isaac.
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        bindingOfIsaac = ActivityMainBinding.inflate(getLayoutInflater());
        View view = bindingOfIsaac.getRoot();
        setContentView(view);

        pointViewModel = new ViewModelProvider(this).get(PointViewModel.class);

        bindingOfIsaac.pkt.setText(""+pointViewModel.getPoints());

        pointViewModel.getPoints().observe(this,
                new Observer<Integer>(){
                    @Override
                    public void onChanged(Integer integer){
                        bindingOfIsaac.pkt.setText(""+integer);
                    }
                }
        );

        bindingOfIsaac.button1.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        pointViewModel.addPoints(1);
                    }
                }
        );
        bindingOfIsaac.button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                pointViewModel.addPoints(2);
            }
        });
        bindingOfIsaac.button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                pointViewModel.addPoints(3);
            }
        });
    }
}