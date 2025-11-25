package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class loginactivity extends AppCompatActivity {
    //setting some objects inorder to access them in onCreate method
    EditText edUsername,edPassword;
    Button btn;
    TextView tv;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loginactivity);
        // Accessing objects using find view by id....
        edPassword=findViewById(R.id.editTextLoginPassword);
        edUsername=findViewById(R.id.editTextLoginUsername);
        btn=findViewById(R.id.buttonLogin);
        tv=findViewById(R.id.textViewNewUser);
        //Setting event onclick listener
        btn.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View view) {

                //getting username and password from user interface
                String username=edUsername.getText().toString();
                String password=edPassword.getText().toString();
                Database db=new Database(getApplicationContext(),"Healthcare",null,1);
                if(username.length()==0 || password.length()==0){

                    Toast.makeText(getApplicationContext(),"Please fill All details",Toast.LENGTH_SHORT).show();

                }else {
                    if(db.login(username,password)==1){
                        Toast.makeText(getApplicationContext(),"Login successful",Toast.LENGTH_SHORT).show();
                        SharedPreferences sharedPreferences=getSharedPreferences("shared_prefs", Context.MODE_PRIVATE);
                        SharedPreferences.Editor editor= sharedPreferences.edit();
                        editor.putString("username",username);
                         //to save our data with key and values
                        editor.apply();
                        startActivity(new Intent(loginactivity.this,HomeActivity.class));
                    }else {
                        Toast.makeText(getApplicationContext(),"Invalid username and password",Toast.LENGTH_SHORT).show();
                    }

                }


                // function executes when button is clicked
               //Toast.makeText(getApplicationContext(),"Login success",Toast.LENGTH_SHORT).show();
            }
        });
        // function to redirect to page of registering when you click register for new user
        tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//intent explicit to call user defined activity: to redirect from login page to register page
                startActivity(new Intent(loginactivity.this,RegisterActivity.class));

            }
        });



    }
}