package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleAdapter;

import java.util.ArrayList;
import java.util.HashMap;

public class LabTestActivity extends AppCompatActivity {


    private String [][] packages =
            {
                    {"Package 1:Full Body Checkup","","","","999"},
                    {"Package 2:Full Blood Screening","","","","1000"},
                    {"Package 3:Covid_19 Antibody","","","","500"},
                    {"Package 4:Thyroid Check","","","","1500"},
                    {"Package 5:Immunity Check","","","","800"},
            };
    private  String[] package_details={
            "Blood Glucose Fasting\n" +
                    "Complete Hemogram\n"+
                    "HbA1c\n"+
                    "Iron Studies\n"+
                    "Kidney Function test\n"+
                    "Lactate Dehydrogenase,serum\n"+
                    "Lipid Profile\n"+
                    "Liver Function Test",
            "Blood Glucose Fasting",
            "COVID_19 Antibody -igG",
            "Thyroid Profile-Total(T3 T4 & TSH Ultral-sensitive)",
            "Complete Hemogram\n"+
                    "C Reactive Protein Quantitative, Serum\n"+
                    "Iron Studies\n"+
                    "Kidney Function Test\n"+
                    "Vitamin D Total-25 Hodroxy\n"+
                    "Liver Function Test\n"+
                    "Lipid profile"
    };
    HashMap<String,String>item;
    ArrayList list;
    SimpleAdapter sa;
    Button btnBack,btnGoToCart;
    ListView listView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab_test);
        btnGoToCart = findViewById(R.id.buttonLTGoToCart);
        btnBack = findViewById(R.id.buttonLTBack);
        listView = findViewById(R.id.listViewLT);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(LabTestActivity.this, HomeActivity.class));
            }
        });

        list = new ArrayList();
        for (int i = 0; i < packages.length; i++) {
            item = new HashMap<String, String>();
            item.put("line1", packages[i][0]);
            item.put("line2", packages[i][1]);
            item.put("line3", packages[i][2]);
            item.put("line4", packages[i][3]);
            item.put("line5", "Total cost:" + packages[i][4] + "/-");
            list.add(item);
        }
        sa = new SimpleAdapter(this, list,
                R.layout.multi_lines,
                new String[]{"line1", "line2", "line3", "line4", "line5",},
                new int[]{R.id.line_a, R.id.line_b, R.id.line_c, R.id.line_d, R.id.line_e,});
        listView.setAdapter(sa);
listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
    @Override
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
        Intent it=new Intent(LabTestActivity.this,LabTestDetailsActivity.class);
        it.putExtra("text1",packages[i][0]);
        it.putExtra("text2",package_details[i]);
        it.putExtra("text3",packages[i][4]);
        startActivity(it);

    }
});


    }
}

