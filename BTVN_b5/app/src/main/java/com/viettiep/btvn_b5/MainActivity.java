package com.viettiep.btvn_b5;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Mảng chứa 3 ảnh trong drawable
    private final int[] images = {
            R.drawable.image1,
            R.drawable.image2,
            R.drawable.image3
    };

    private int currentIndex = 0;

    private ImageView imgView;
    private ImageButton btnNext, btnBack;
    private TextView tvCounter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imgView = findViewById(R.id.imgView);
        btnNext = findViewById(R.id.btnNext);
        btnBack = findViewById(R.id.btnBack);
        tvCounter = findViewById(R.id.tvCounter);

        showImage();

        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (currentIndex < images.length - 1) {
                    currentIndex++;
                    showImage();
                }
            }
        });

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (currentIndex > 0) {
                    currentIndex--;
                    showImage();
                }
            }
        });
    }

    // Cập nhật ảnh hiển thị + trạng thái ẩn/hiện nút
    private void showImage() {
        imgView.setImageResource(images[currentIndex]);
        tvCounter.setText((currentIndex + 1) + "/" + images.length);

        // Ở ảnh đầu tiên -> ẩn nút Back
        btnBack.setVisibility(currentIndex == 0 ? View.INVISIBLE : View.VISIBLE);

        // Ở ảnh cuối cùng -> ẩn nút Next
        btnNext.setVisibility(currentIndex == images.length - 1 ? View.INVISIBLE : View.VISIBLE);
    }
}
