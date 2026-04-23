package com.fsrd.dealer.UI;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.google.gson.Gson;
import com.fsrd.dealer.Model.CustomProgressDialogue;
import com.fsrd.dealer.Model.GetDash.City;
import com.fsrd.dealer.Model.GetDash.District;
import com.fsrd.dealer.Model.GetDash.GetDashboardData;
import com.fsrd.dealer.Model.GetDash.Province;
import com.fsrd.dealer.Model.UIColors;
import com.fsrd.dealer.Model.UserModel.UserInfo;
import com.fsrd.dealer.R;
import com.fsrd.dealer.Services.SharedPrefApi;
import com.fsrd.dealer.Utility.SessionManager;
import com.fsrd.dealer.databinding.ActivityMySaleBinding;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class MySaleActivity extends AppCompatActivity {


    ActivityMySaleBinding binding;
    public GetDashboardData obj;
    Integer selectedspitem = 0;
    Integer selectedChild = 0;
    Integer selectedChilds = 0;
    public UserInfo userInfo;
    SessionManager sessionManager;
    CustomProgressDialogue dialog;
    List<Province> provinces = new ArrayList<>();
    private static final int TIME_INTERVAL = 2000; // Time interval for double press in milliseconds
    private long backPressedTime; // Variable to store the time of the last back button press

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = binding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
//        setContentView(R.layout.activity_my_sale);

       // isNetworkConnectionAvailable();
        transparentStatusAndNavigation();

        sessionManager = new SessionManager(this);
        dialog = new CustomProgressDialogue(this);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.setCanceledOnTouchOutside(false);

        userInfo = new UserInfo();


        UserInfo farmerinfo = (UserInfo) getIntent().getSerializableExtra("userInfo");

        if (farmerinfo != null)
        {

            setvalues(farmerinfo);
          //  Toast.makeText(this, ""+farmerinfo.getOrderno(), Toast.LENGTH_SHORT).show();
        }
        else {
          //  Toast.makeText(this, "null", Toast.LENGTH_SHORT).show();
        }


        SharedPrefApi sharedPrefApi = new SharedPrefApi(this, new Gson());
        // for retrieve
        List<Province> provinces = sharedPrefApi.getList("prov", Province.class);
        if (provinces != null) {
            setspprov(provinces);
        }


        // GetProv();

        binding.imgback.setOnClickListener(v -> {
           finish();
        });



        cheklength();

        binding.lyFarminfo.setOnClickListener(v -> {
            enableEditText(binding.etFarmername);
            enableEditText(binding.etCnic);
            enableEditText(binding.etPhonno);
            enableEditText(binding.etAddr);
            enableSpiner(binding.spProv);
            enableSpiner(binding.spDist);
            enableSpiner(binding.spCity);
            setSelectedView(binding.txtFrm, binding.frView);
            setUnSelectedView(binding.txtConfrm, binding.confrView);
            binding.btnPro.setVisibility(View.GONE);


        });


        binding.lyConfr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkvalue();

            }

        });

        binding.btnPro.setOnClickListener(v -> {


            userInfo.setFarmerName(binding.etFarmername.getText().toString());
            userInfo.setAddress(binding.etAddr.getText().toString());
            userInfo.setFarmerId(null);

            Intent intent = new Intent(MySaleActivity.this, ProductItemListActivity.class);
            intent.putExtra("userInfo", userInfo);
            startActivity(intent);


        });


//        binding.etAddr.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                binding.scrollView.post(new Runnable() {
//                    public void run() {
//                        binding.scrollView.fullScroll(binding.scrollView.FOCUS_DOWN);
//                    }
//                });
//            }
//        });

    }





    private void checkvalue() {

        if (binding.etFarmername.getText().toString().isEmpty()) {
            binding.etFarmername.setError("The Name field cannot be empty");

        } else if (binding.etCnic.getText().toString().isEmpty()) {
            binding.etCnic.setError("The Cnic field cannot be empty");

        } else if (binding.etPhonno.getText().toString().isEmpty()) {
            binding.etPhonno.setError("The Phone Number field cannot be empty");

        }
        else if (binding.etAddr.getText().toString().isEmpty())
        {
            binding.etAddr.setError("The Address field cannot be empty");



        } else {
            cheklength();
            binding.btnPro.setVisibility(View.VISIBLE);
            setSelectedView(binding.txtConfrm, binding.confrView);
            setUnSelectedView(binding.txtFrm, binding.frView);

            userInfo.setFarmerName(binding.etFarmername.getText().toString());
            userInfo.setCnic(binding.etCnic.getText().toString());
            userInfo.setMobileNumber(binding.etPhonno.getText().toString());
            userInfo.setAddress(binding.etAddr.getText().toString());




            disableEditText(binding.etFarmername);
            disableEditText(binding.etCnic);
            disableEditText(binding.etPhonno);
            disableEditText(binding.etAddr);
            disableSpiner(binding.spProv);
            disableSpiner(binding.spDist);
            disableSpiner(binding.spCity);


        }


        binding.scrollView.post(new Runnable() {
            public void run() {
                binding.scrollView.fullScroll(binding.scrollView.FOCUS_DOWN);
            }
        });

    }

    private void cheklength()
    {

        binding.etPhonno.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(final CharSequence s, final int start, final int count, final int after) {

            }

            @Override
            public void onTextChanged(final CharSequence s, final int start, final int before, final int count) {

                // Toast.makeText(MySaleActivity.this, ""+s, Toast.LENGTH_SHORT).show();
                // userInfo.setMobileNumber(s.toString());

            }

            @Override
            public void afterTextChanged(final Editable s) {
                if (s.toString().length() > 11) {
                    binding.etPhonno.setError("Enter value is maximum form given lenght");
                    /// Your code here
                } else if (s.toString().length() < 11) {
                    binding.etPhonno.setError("Enter value is minimum form given lenght");

                } else {

                    userInfo.setMobileNumber(s.toString());
                }
            }
        });

        binding.etCnic.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(final CharSequence s, final int start, final int count, final int after) {

            }

            @Override
            public void onTextChanged(final CharSequence s, final int start, final int before, final int count) {
//
//                 Toast.makeText(MySaleActivity.this, ""+s, Toast.LENGTH_SHORT).show();
//                userInfo.setCnic(s.toString());

            }

            @Override
            public void afterTextChanged(final Editable s) {
                if (s.toString().length() > 13) {
                    binding.etCnic.setError("Enter value is maximum form given lenght");
                    /// Your code here
                } else if (s.toString().length() < 13) {
                    binding.etCnic.setError("Enter value is minimum form given lenght");

                } else {

                    //  Toast.makeText(MySaleActivity.this, ""+s, Toast.LENGTH_SHORT).show();
                    userInfo.setCnic(s.toString());
                }
            }
        });

    }
    private void setvalues(UserInfo farmerinfo)
    {

        if (farmerinfo.getFarmerName()!=null)
        {
            binding.etFarmername.setText(farmerinfo.getFarmerName().toString());
        }
        if (farmerinfo.getCnic()!=null)
        {
            binding.etCnic.setText(farmerinfo.getCnic().toString());
        }
        if (farmerinfo.getMobileNumber()!=null)
        {
            binding.etPhonno.setText(farmerinfo.getMobileNumber().toString());
        }
        if (farmerinfo.getAddress()!=null)
        {
            binding.etAddr.setText(farmerinfo.getAddress().toString());
        }


    }

//    private void GetProv() {
//
//        dialog.show();
//        Call<BaseApiModel<List<Province>>> modelCall = ApiHandler.getApiInterface().getprov("Bearer " + sessionManager.getToken());
////        Log.e("Tag", "response" + modelCall.toString());
//        Log.e(" HTTP ", "Request " + modelCall.request().toString());
//
//        modelCall.enqueue(new Callback<BaseApiModel<List<Province>>>() {
//            @Override
//            public void onResponse(Call<BaseApiModel<List<Province>>> baseApiModelCall, Response<BaseApiModel<List<Province>>> response) {
//
//                Log.e(" HTTP ", " Response " + baseApiModelCall.request().toString());
//                dialog.dismiss();
//                try {
//                    if (response.isSuccessful()) {
//                        boolean status = response.body().getData().getSuccess();
//                        if (status) {
//                            List<Province> provinceList = response.body().getData().getData();
//                            if (provinceList != null) {
//                                provinces = provinceList;
//                                setProvinces(provinces);
//                            } else {
//                                ShowMsg("No Data Found Server!");
//                            }
//                        }
//                    } else {
//                        if (response.code() == 401) {
//                            String msg = "Your session is expired please login again!";
//                            ShowMsg(msg);
//                            Intent intent = new Intent(MySaleActivity.this, SignInActivity.class);
//                            startActivity(intent);
//                            dialog.dismiss();
//                        } else if (response.code() == 500) {
//                            String msg = "Internal server error!";
//                            ShowMsg(msg);
//                            dialog.dismiss();
//                        } else {
//
//                            ShowMsg(response.body().getData().getMessage());
//                            dialog.dismiss();
//                        }
//
//
//                    }
//
//
//                } catch (Exception e) {
//                    e.printStackTrace();
//
//                    Log.e("Tag", "error=" + e.toString());
//                    Toast.makeText(MySaleActivity.this, "" + e.toString(), Toast.LENGTH_SHORT).show();
//                    // dialog.dismiss();
//
//                }
//            }
//
//            @Override
//            public void onFailure(Call<BaseApiModel<List<Province>>> call, Throwable t) {
//                dialog.dismiss();
//                Log.e("Tag", "error" + t.toString());
//                Toast.makeText(MySaleActivity.this, "" + t.toString(), Toast.LENGTH_SHORT).show();
//            }
//        });
//
//
//    }
//
//    public void setProvinces(List<Province> provinces) {
//        this.provinces = provinces;
//        setspprov(provinces);
//    }


    public void ShowMsg(String msg) {
        Toast.makeText(MySaleActivity.this, "" + msg, Toast.LENGTH_SHORT).show();
    }

    private void setSelectedView(TextView sender, View view) {
        view.setBackgroundColor(UIColors.ColorApp);
        sender.setTextColor(UIColors.ColorApp);
    }

    private void setUnSelectedView(TextView sender, View view) {
        view.setBackgroundColor(getResources().getColor(R.color.textcolor));
        sender.setTextColor(getResources().getColor(R.color.textcolor));
    }

    private void disableEditText(EditText editText) {
        editText.setEnabled(false);
    }

    private void enableEditText(EditText editText) {
        editText.setEnabled(true);
    }

    private void disableSpiner(Spinner spinner) {
        spinner.setEnabled(false);
    }

    private void enableSpiner(Spinner spinner) {
        spinner.setEnabled(true);
    }
    // editText.setBackgroundColor(Color.TRANSPARENT);


    private void setspprov(List<Province> serviceData) {
        String[] com_items = new String[serviceData.size()];
        for (int i = 0; i < serviceData.size(); i++) {

            //    binding.txtsername.setText(serviceData.get(i).getName());

            com_items[i] = serviceData.get(i).getName();

        }

        ArrayAdapter<Serializable> aadapter = new ArrayAdapter<Serializable>(this, R.layout.wk_ly, com_items) {
            @Override
            public View getDropDownView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                View v;
                v = super.getDropDownView(position, null, parent);
                // If this is the selected item position
                if (position == selectedspitem) {
                    v.setBackgroundColor(getResources().getColor(R.color.colorApp));
                    ((TextView) v).setTextColor(Color.WHITE);
                } else {
                    // for other views
                    v.setBackgroundColor(Color.WHITE);

                }

                return v;


            }

        };


        aadapter.setDropDownViewResource(R.layout.spinner_text);
        binding.spProv.setAdapter(aadapter);
        binding.spProv.setSelection(selectedspitem);

        binding.spProv.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//                if (selectedspitem == position) {
//                    return;
//                } else {

                // Your code here

                selectedspitem = position;


                userInfo.setProvinceId(serviceData.get(position).getId());


                setspdist(serviceData.get(position).getDistrict());


                //callfilterdata();
                // }


            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

                // sometimes you need nothing here
            }
        });


    }

    private void setspdist(List<District> district) {

        String[] com_items = new String[district.size()];


        for (int i = 0; i < district.size(); i++) {
            com_items[i] = district.get(i).getName();

        }

        ArrayAdapter<Serializable> aadapter = new ArrayAdapter<Serializable>(this, R.layout.wk_ly, com_items) {
            @Override
            public View getDropDownView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                View v;
                v = super.getDropDownView(position, null, parent);
                // If this is the selected item position
                if (position == selectedChild) {
                    v.setBackgroundColor(getResources().getColor(R.color.colorApp));
                    ((TextView) v).setTextColor(Color.WHITE);
                } else {
                    // for other views
                    v.setBackgroundColor(Color.WHITE);

                }

                return v;


            }

        };


        aadapter.setDropDownViewResource(R.layout.spinner_text);
        binding.spDist.setAdapter(aadapter);
        binding.spDist.setSelection(selectedChild);

        binding.spDist.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//                if (selectedspitem == position) {
//                    return;
//                } else {

                // Your code here

                selectedChild = position;

                userInfo.setDistrictId(district.get(position).getId());


                setspcity(district.get(selectedChild).getCity());


                //callfilterdata();
                // }


            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

                // sometimes you need nothing here
            }
        });

    }

    private void setspcity(List<City> serviceData) {


        String[] com_items = new String[serviceData.size()];
        for (int i = 0; i < serviceData.size(); i++) {

            //    binding.txtsername.setText(serviceData.get(i).getName());

            com_items[i] = serviceData.get(i).getName();

        }

        ArrayAdapter<Serializable> aadapter = new ArrayAdapter<Serializable>(this, R.layout.wk_ly, com_items) {
            @Override
            public View getDropDownView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                View v;
                v = super.getDropDownView(position, null, parent);
                // If this is the selected item position
                if (position == selectedChilds) {
                    v.setBackgroundColor(getResources().getColor(R.color.colorApp));
                    ((TextView) v).setTextColor(Color.WHITE);
                } else {
                    // for other views
                    v.setBackgroundColor(Color.WHITE);

                }

                return v;


            }

        };


        aadapter.setDropDownViewResource(R.layout.spinner_text);
        binding.spCity.setAdapter(aadapter);
        binding.spCity.setSelection(selectedChilds);

        binding.spCity.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//                if (selectedspitem == position) {
//                    return;
//                } else {

                // Your code here

                selectedChilds = position;

                userInfo.setCityId(serviceData.get(position).getId());

                //  setspcity();


                //callfilterdata();
                // }


            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

                // sometimes you need nothing here
            }
        });


    }

    public boolean isNetworkConnectionAvailable() {
        ConnectivityManager cm =
                (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);

        @SuppressLint("MissingPermission") NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
        boolean isConnected = activeNetwork != null &&
                activeNetwork.isConnected();
        if (isConnected) {
            Log.d("Network", "Connected");
            return true;
        } else {
            checkNetworkConnection();
            Log.d("Network", "Not Connected");
            return false;
        }
    }

    public void checkNetworkConnection() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("No internet Connection");
        builder.setMessage("Please turn on internet connection to continue");
        builder.setIcon(android.R.drawable.ic_dialog_alert);
        builder.setNegativeButton("close", (dialog, which) -> {
            dialog.dismiss();
            finish();
        });
        AlertDialog alertDialog = builder.create();
        alertDialog.show();
    }


    private void transparentStatusAndNavigation() {
        //make full transparent statusBar
        if (Build.VERSION.SDK_INT >= 19 && Build.VERSION.SDK_INT < 21) {
            setWindowFlag(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS, true);
        }
        if (Build.VERSION.SDK_INT >= 19) {
            getWindow().getDecorView().setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                            | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
            );
        }
        if (Build.VERSION.SDK_INT >= 21) {
            setWindowFlag(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS, false);
            getWindow().setStatusBarColor(Color.TRANSPARENT);
        }
    }

    private void setWindowFlag(final int bits, boolean on) {
        Window win = getWindow();
        WindowManager.LayoutParams winParams = win.getAttributes();
        if (on) {
            winParams.flags |= bits;
        } else {
            winParams.flags &= ~bits;
        }
        win.setAttributes(winParams);
    }

    @Override
    public void onBackPressed() {
        if (backPressedTime + TIME_INTERVAL > System.currentTimeMillis()) {
            // If the time interval between two back button presses is less than TIME_INTERVAL, close the app
            super.onBackPressed();
        } else {
            // If the time interval is greater than TIME_INTERVAL, show a toast message indicating to press back again to exit
            Toast.makeText(getBaseContext(), "Press back again to exit", Toast.LENGTH_SHORT).show();
        }

        // Update the backPressedTime variable with the current time
        backPressedTime = System.currentTimeMillis();
    }

}