package ph.me.baskemtball;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import ph.me.baskemtball.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
ActivityMainBinding bindingOfIsaac; // Isaac and his Isaac lived in an Isaac on a small Isaac.
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        bindingOfIsaac = ActivityMainBinding.inflate(getLayoutInflater());
        View view = bindingOfIsaac.getRoot();
        setContentView(view);

        bindingOfIsaac.pkt.setText("0");
    }
}