package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class RegisterActivity extends AppCompatActivity {
    //Creating some objects so as to be accessed using find by id....
    EditText edUsername,edEmail,edPassword,edConfirm;
    Button btn;
    TextView tv;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        //Accessing the objects using their id
        edUsername = findViewById(R.id.editTextRegUsername);
        edEmail = findViewById(R.id.editTextRegEmail);
        edPassword = findViewById(R.id.editTextRegPassword);
        edConfirm = findViewById(R.id.editTextRegConfirmPassword);
        btn = findViewById(R.id.buttonRegister);
        tv = findViewById(R.id.textViewExistingUser);
        //Function to redirect from the register page to login page
        tv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(RegisterActivity.this, loginactivity.class));
            }
        });
        //setting onclick listener to get data from edit text(password, username, email) and push it to database
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String username = edUsername.getText().toString();
                String email = edEmail.getText().toString();
                String password = edPassword.getText().toString();
                String confirm = edConfirm.getText().toString();
                Database db=new Database(getApplicationContext(),"Healthcare",null,1);
                //Validating that the user has filled all the field required and that password matches each other and strong one
                if (username.length() == 0 || email.length() == 0 || password.length() == 0 || confirm.length() == 0) {
                    Toast.makeText(getApplicationContext(), "Fill all details", Toast.LENGTH_SHORT).show();
                } else {
                    if (password.compareTo(confirm) == 0) {
                        if (isValid(password)) {
                            db.register( username,email,password);//calling the register function
                            Toast.makeText(getApplicationContext(), "Record Inserted", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(RegisterActivity.this,loginactivity.class));
                        } else {
                            Toast.makeText(getApplicationContext(), "Password must at least contain 8 characters,having letters, digits and special character", Toast.LENGTH_SHORT).show();

                        }

                    } else {
                        Toast.makeText(getApplicationContext(), "Password and Confirm password didn't match", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

    }

        // Build in function to validate password
            public static boolean isValid(String passwordhere){
                int f1=0,f2=0,f3=0;
                if(passwordhere.length()<8){
                    return false;
                }else{
                    for(int p=0; p<passwordhere.length(); p++){
                        if(Character.isLetter(passwordhere.charAt(p))){
                            f1=1;
                        }

                    }

                    for(int r=0; r<passwordhere.length(); r++){
                        if(Character.isDigit(passwordhere.charAt(r))){
                            f2=1;

                        }

                    }


                    for(int s=0; s<passwordhere.length(); s++){
                        char c= passwordhere.charAt(s);
                        if (c>=33&&c<=46||c==64){
                            f3=1;
                        }

                    }

                    if(f1==1 && f2==1 && f3==1)
                        return true;

                    return false;
                }
            }









        }
