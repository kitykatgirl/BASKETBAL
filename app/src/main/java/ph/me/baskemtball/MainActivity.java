package ph.me.baskemtball;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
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

        bindingOfIsaac.pkt1.setText(""+ pointViewModel.getPoints1());
        bindingOfIsaac.pkt2.setText(""+ pointViewModel.getPoints2());

        pointViewModel.getPoints1().observe(this,
                new Observer<Integer>(){
                    @Override
                    public void onChanged(Integer integer){
                        bindingOfIsaac.pkt1.setText(""+integer);
                    }
                }
        );

        pointViewModel.getPoints2().observe(this,
                new Observer<Integer>(){
                    @Override
                    public void onChanged(Integer integer){
                        bindingOfIsaac.pkt2.setText(""+integer);
                    }
                }
        );

        bindingOfIsaac.button1.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        pointViewModel.addPoints1(1);
                    }
                }
        );
        bindingOfIsaac.button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                pointViewModel.addPoints1(2);
            }
        });
        bindingOfIsaac.button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                pointViewModel.addPoints1(3);
            }
        });

        bindingOfIsaac.button4.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        pointViewModel.addPoints2(1);
                    }
                }
        );
        bindingOfIsaac.button5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                pointViewModel.addPoints2(2);
            }
        });
        bindingOfIsaac.button6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                pointViewModel.addPoints2(3);
            }
        });
    }
}