package com.viettiep.btvn_01;

import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    private Button btnTabA, btnTabB, btnTabC, btnTabD;
    private Button[] allTabs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnTabA = findViewById(R.id.btn_tab_a);
        btnTabB = findViewById(R.id.btn_tab_b);
        btnTabC = findViewById(R.id.btn_tab_c);
        btnTabD = findViewById(R.id.btn_tab_d);
        allTabs = new Button[]{btnTabA, btnTabB, btnTabC, btnTabD};

        btnTabA.setOnClickListener(v -> selectTab(0));
        btnTabB.setOnClickListener(v -> selectTab(1));
        btnTabC.setOnClickListener(v -> selectTab(2));
        btnTabD.setOnClickListener(v -> selectTab(3));


        if (savedInstanceState == null) {
            selectTab(0);
        }
    }

    private void selectTab(int index) {
        // Doi mau nut de highlight tab dang chon
        for (int i = 0; i < allTabs.length; i++) {
            allTabs[i].setBackgroundTintList(getColorStateList(
                    i == index ? R.color.tab_selected : R.color.tab_unselected));
        }


        Fragment fragment;
        switch (index) {
            case 0:
                fragment = FragmentA.newInstance("", "");
                break;
            case 1:
                fragment = FragmentB.newInstance("", "");
                break;
            case 2:
                fragment = FragmentC.newInstance("", "");
                break;
            default:
                fragment = FragmentD.newInstance("", "");
                break;
        }

        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.replace(R.id.fragment_container, fragment);
        ft.commit();
    }
}
