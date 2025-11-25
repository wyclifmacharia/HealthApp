package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.HashMap;

public class DoctorDetailsActivity extends AppCompatActivity {
    private String [][] doctor_details1=
            {
                    {"Doctor Name : Wycliffe Gachara","Hospital Address : General Hospital","Exp :5yrs","Mobile No: 0111841716","1000"},
                    {"Doctor Name : Joshua Gachara","Hospital Address : Wamagana Hospital","Exp :4yrs","Mobile No: 0752176813","1000"},
                    {"Doctor Name : Peter githae","Hospital Address :St Mary's Hospital","Exp :5yrs","Mobile No: 0707827284","1000"},
                    {"Doctor Name : Kanyeki Edwin","Hospital Address : Mathari Hospital","Exp :6yrs","Mobile No: 0796183780","1000"},
                    {"Doctor Name : Nyambura millicent","Hospital Address : Othaya Hospital","Exp :6yrs","Mobile No: 0796183780","1000"},

            };
    private String [][] doctor_details2=
            {
                    {"Doctor Name : Ann Mbari","Hospital Address : General Hospital","Exp :5yrs","Mobile No: 0111841716","1000"},
                    {"Doctor Name : Maureen Sticy","Hospital Address : Wamagana Hospital","Exp :4yrs","Mobile No: 0752176813","1000"},
                    {"Doctor Name : Mirriam Nyawira","Hospital Address :St Mary's Hospital","Exp :5yrs","Mobile No: 0707827284","1000"},
                    {"Doctor Name :Grace Njeri","Hospital Address : Mathari Hospital","Exp :6yrs","Mobile No: 0796183780","1000"},
                    {"Doctor Name : Caritus Muteshit","Hospital Address : Othaya Hospital","Exp :6yrs","Mobile No: 0796183780","1000"},

            };
    private String [][] doctor_details3=
            {
                    {"Doctor Name : Mark Vivian","Hospital Address : General Hospital","Exp :5yrs","Mobile No: 0111841716","1000"},
                    {"Doctor Name : Scholar Sticah","Hospital Address : Wamagana Hospital","Exp :4yrs","Mobile No: 0752176813","1000"},
                    {"Doctor Name :Joyce Mwangi","Hospital Address :St Mary's Hospital","Exp :5yrs","Mobile No: 0707827284","1000"},
                    {"Doctor Name : Judy Waweru","Hospital Address : Mathari Hospital","Exp :6yrs","Mobile No: 0796183780","1000"},
                    {"Doctor Name : Priscah millicent","Hospital Address : Othaya Hospital","Exp :6yrs","Mobile No: 0796183780","1000"},

            };
    private String [][] doctor_details4=
            {
                    {"Doctor Name :Sternly Mathenge","Hospital Address : General Hospital","Exp :5yrs","Mobile No: 0111841716","1000"},
                    {"Doctor Name : Cynthia Wanja","Hospital Address : Wamagana Hospital","Exp :4yrs","Mobile No: 0752176813","1000"},
                    {"Doctor Name : Peter Mwangi","Hospital Address :St Mary's Hospital","Exp :5yrs","Mobile No: 0707827284","1000"},
                    {"Doctor Name : Mary Wanjugu","Hospital Address : Mathari Hospital","Exp :6yrs","Mobile No: 0796183780","1000"},
                    {"Doctor Name : Ivy Wanjiru","Hospital Address : Othaya Hospital","Exp :6yrs","Mobile No: 0796183780","1000"},

            };
    private String [][] doctor_details5=
            {
                    {"Doctor Name : Olive ogire","Hospital Address : General Hospital","Exp :5yrs","Mobile No: 0111841716","1000"},
                    {"Doctor Name : Martin Murithi","Hospital Address : Wamagana Hospital","Exp :4yrs","Mobile No: 0752176813"," 1000"},
                    {"Doctor Name : Peter githae","Hospital Address :St Mary's Hospital","Exp :5yrs","Mobile No: 0707827284","1000"},
                    {"Doctor Name : Susan Mwende","Hospital Address : Mathari Hospital","Exp :6yrs","Mobile No: 0796183780","1000"},
                    {"Doctor Name : Mary olive","Hospital Address : Othaya Hospital","Exp :6yrs","Mobile No: 0796183780","1000"},

            };

    TextView tv;
    Button btn;
    String[][] doctor_details={};
    ArrayList List;
    SimpleAdapter sa;
    HashMap<String,String>item;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_details);
        tv = findViewById(R.id.textViewDDTitle);
        btn=findViewById(R.id.buttonDDBack);
        Intent it = getIntent();
        String title = it.getStringExtra("title");
        tv.setText(title);

        if(title.compareTo("Family Physician")==0)
            doctor_details=doctor_details1;
        else

        if(title.compareTo("Dietician")==0)
            doctor_details=doctor_details1;
        else
        if(title.compareTo("Dentist")==0)
            doctor_details=doctor_details2;
        else

        if(title.compareTo("Surgeon")==0)
            doctor_details=doctor_details4;
        else
            doctor_details=doctor_details5;
            btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(DoctorDetailsActivity.this,FindDoctorActivity.class));
            }
        });
            List=new ArrayList();
for (int i=0;i<doctor_details.length;i++){
    item=new HashMap<String,String>();
    item.put("line1", doctor_details[i][0]);
    item.put("line2", doctor_details[i][1]);
    item.put("line3", doctor_details[i][2]);
    item.put("line4", doctor_details[i][3]);
    item.put("line5","Cons Fees "+doctor_details[i][4]+"/-");
    List.add(item);

}
sa=new SimpleAdapter(this,List,
        R.layout.multi_lines,
         new String []{"line1","line2","line3","line4","line5"},
         new int []{R.id.line_a,R.id.line_b,R.id.line_c,R.id.line_d,R.id.line_e}
        );
        ListView lst=findViewById(R.id.listViewDD);
        lst.setAdapter(sa);
        lst.setOnItemClickListener(new AdapterView.OnItemClickListener(){
            @Override
            public void onItemClick(AdapterView<?> adapterView,View view,int i, long l){
                Intent it =new Intent(DoctorDetailsActivity.this,BookAppointmentActivity.class);

            it .putExtra("text1",title);
                it .putExtra("text2",doctor_details[i][0]);
                it .putExtra("text3",doctor_details[i][1]);
                it .putExtra("text4",doctor_details[i][3]);
                it .putExtra("text5",doctor_details[i][4]);
                startActivity(it);
            }

        });


    }
}