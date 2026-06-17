package com.example.calculator;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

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
    }
    // power off operator - '^'
    // 2^3 = 8 = 2*2*2
    // '^' XoR operator

    // Mathh.pow(2,3) = 8

    //Workings = "2+3*3^5"
                //0123456
    String workings = "";
    String formula ="";
    String tempFormula = "";
    private void checkForPower() {
        ArrayList<Integer> indexOfPower = new ArrayList<>();
        for (int i=0;i < workings.length();i++) {
            if (workings.charAt(i) == '^') {
                indexOfPower.add(i);
            }
        }
        formula = workings;
        tempFormula = workings;
        for (Integer index: indexOfPower) {
            changeFormula(index);
        }
        formula = tempFormula;
    }
    1 usage
    private void changeFormula(Integer index) {
        string numberLeft = "";
        string numberRight = "";

        for (int i = index+1; i<workings.length(); i++) {
            if (isNumeric(workings.charAt(i))) {
                numberRight = numberRight + workings.charAt(i);
            }
            else {
                break;
            }
        }
        for (int i = index-1; i>=0; i--) {
            if (isNumeric(workings.charAt(i))) {
                numberLeft = numberLeft + working.charAt(i);
            }
            else {
                break;
            }
        }

        String original = numberLeft + "^" + numberRight; //55^23
        String changed = "Math.pow("+numberLeft+","+numberRight+")"; //Math.pow(55, 23);
        tempFormula = tempFormula.replace(original, changed);
    }

    private boolean isNumeric(char, ch) {
        if ((ch <= '9' && ch >= '0') || ch == '.') {
            return true;
        }
        return false;
    }
}
