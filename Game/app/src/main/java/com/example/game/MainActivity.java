package com.example.game;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
private Button btnRight,btnLeft,btnFoward,btnBackword;
private TextView count;
private ImageView img;
private int count2=0;

    @SuppressLint("MissingInflatedId")
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btnRight=findViewById(R.id.right);
        btnLeft=findViewById(R.id.left);
        btnBackword=findViewById(R.id.backward);
        btnFoward=findViewById(R.id.forward);
        img=findViewById(R.id.imageView3);
        count=findViewById(R.id.count);
btnFoward.setOnClickListener(new View.OnClickListener() {
    @Override
    public void onClick(View v) {
       img.setY(img.getY()-10);
        if(img.getY()==20){
            count2++;
            count.setText(count2+"");

        }
    }

});
        btnBackword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img.setY(img.getY()+10);

                if(img.getY()==310){
                    count2++;
                    count.setText(count2+"");

                }
            }

        });
        btnRight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                img.setX(img.getX()+10);
                if(img.getX()==355){
                    count2++;
                    count.setText(count2+"");
                    }

            }
        });


        btnLeft.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                img.setX(img.getX()-10);
                if(img.getX()==10){
                    count2++;
                    count.setText(count2+"");
                    }


            }

        });















    }
}
