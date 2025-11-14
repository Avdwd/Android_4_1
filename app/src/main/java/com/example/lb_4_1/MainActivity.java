package com.example.lb_4_1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.lb_4_1.R;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ArrayList<Integer> images = new ArrayList();
    Button changeButton;
    ImageView imageView;
    CheckBox img1, img2, img3, img4, img5;
    int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        imageView =(ImageView) findViewById(R.id.imageView);

        CheckBox img1 = (CheckBox) findViewById(R.id.checkBox);
        CheckBox img2 = (CheckBox) findViewById(R.id.checkBox2);
        CheckBox img3 = (CheckBox) findViewById(R.id.checkBox3);
        CheckBox img4 = (CheckBox) findViewById(R.id.checkBox4);
        CheckBox img5 = (CheckBox) findViewById(R.id.checkBox5);

        img1.setChecked(true);
        images.add(R.drawable.img1);
        imageView.setImageDrawable(getResources().getDrawable((int)images.get(0)));

        changeButton = (Button) findViewById(R.id.button);
        changeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (images.isEmpty()) {

                    imageView.setImageDrawable(null);
                    return;
                }
                count = (count + 1) % images.size();
                imageView.setImageResource(images.get(count));

            }
        });

        View.OnClickListener checkBoxListener = new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                checkImage(view);
            }
        };


        img1.setOnClickListener(checkBoxListener);
        img2.setOnClickListener(checkBoxListener);
        img3.setOnClickListener(checkBoxListener);
        img4.setOnClickListener(checkBoxListener);
        img5.setOnClickListener(checkBoxListener);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v   .setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void checkImage(View view) {

        int id = view.getId();

        boolean ch = ((CheckBox) view).isChecked();

        if (id == R.id.checkBox) {
            if (ch)
                images.add(R.drawable.img1);
            else
                images.remove(Integer.valueOf(R.drawable.img1));

        } else if (id == R.id.checkBox2) {
            if (ch)
                images.add(R.drawable.img2);
            else
                images.remove(Integer.valueOf(R.drawable.img2));

        } else if (id == R.id.checkBox3) {
            if (ch)
                images.add(R.drawable.img3);
            else
                images.remove(Integer.valueOf(R.drawable.img3));

        } else if (id == R.id.checkBox4) {
            if (ch)
                images.add(R.drawable.img4);
            else
                images.remove(Integer.valueOf(R.drawable.img4));

        } else if (id == R.id.checkBox5) {
            if (ch)
                images.add(R.drawable.img5);
            else
                images.remove(Integer.valueOf(R.drawable.img5));
        }


        count = 0;


        if (!images.isEmpty()) {
            imageView.setImageResource(images.get(0));
        } else {

            imageView.setImageDrawable(null);
        }
    }

}