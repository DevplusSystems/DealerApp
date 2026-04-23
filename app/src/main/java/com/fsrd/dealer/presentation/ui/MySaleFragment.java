package com.fsrd.dealer.presentation.ui;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;

import com.fsrd.dealer.Model.GetDash.City;
import com.fsrd.dealer.Model.GetDash.District;
import com.fsrd.dealer.Model.GetDash.Province;
import com.fsrd.dealer.Model.UIColors;
import com.fsrd.dealer.Model.UserModel.UserInfo;
import com.fsrd.dealer.R;
import com.fsrd.dealer.Services.SharedPrefApi;
import com.fsrd.dealer.Utility.SessionManager;
import com.fsrd.dealer.databinding.ActivityMySaleBinding;
import com.fsrd.dealer.presentation.base.BaseFragment;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class MySaleFragment extends BaseFragment {

    private ActivityMySaleBinding binding;
    private NavController navController;
    private UserInfo userInfo;
    private List<Province> provinces = new ArrayList<>();
    private Integer selectedspitem = 0;
    private Integer selectedChild = 0;
    private Integer selectedChilds = 0;
    private static final int TIME_INTERVAL = 2000;
    private long backPressedTime;

    private SessionManager sessionManager;
    private SharedPrefApi sharedPrefApi;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        userInfo = new UserInfo();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = ActivityMySaleBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        navController = Navigation.findNavController(view);
        initializeData();
        setupClickListeners();
    }

    private void initializeData() {
        UserInfo farmerinfo = (UserInfo) getArguments() != null ? 
                (UserInfo) getArguments().getSerializable("userInfo") : null;

        if (farmerinfo != null) {
            setValues(farmerinfo);
        }

        List<Province> provinces = sharedPrefApi.getList("prov", Province.class);
        if (provinces != null) {
            this.provinces = provinces;
            setSpinnerProvinces(provinces);
        }

        binding.imgback.setOnClickListener(v -> {
            navController.navigateUp();
        });

        checkLength();
    }

    private void setValues(UserInfo farmerinfo) {
        if (farmerinfo.getFarmerName() != null) {
            binding.etFarmername.setText(farmerinfo.getFarmerName());
        }
        if (farmerinfo.getCnic() != null) {
            binding.etCnic.setText(farmerinfo.getCnic());
        }
        if (farmerinfo.getMobileNumber() != null) {
            binding.etPhonno.setText(farmerinfo.getMobileNumber());
        }
        if (farmerinfo.getAddress() != null) {
            binding.etAddr.setText(farmerinfo.getAddress());
        }
    }

    private void setupClickListeners() {
        binding.lyFarminfo.setOnClickListener(v -> {
            enableEditText(binding.etFarmername);
            enableEditText(binding.etCnic);
            enableEditText(binding.etPhonno);
            enableEditText(binding.etAddr);
            enableSpinner(binding.spProv);
            enableSpinner(binding.spDist);
            enableSpinner(binding.spCity);
            setSelectedView(binding.txtFrm, binding.frView);
            setUnSelectedView(binding.txtConfrm, binding.confrView);
            binding.btnPro.setVisibility(View.GONE);
        });

        binding.lyConfr.setOnClickListener(v -> checkValue());

        binding.btnPro.setOnClickListener(v -> {
            userInfo.setFarmerName(binding.etFarmername.getText().toString());
            userInfo.setAddress(binding.etAddr.getText().toString());
            userInfo.setFarmerId(null);

            Bundle bundle = new Bundle();
            bundle.putSerializable("userInfo", userInfo);
            navController.navigate(R.id.action_mySaleFragment_to_productListFragment, bundle);
        });
    }

    private void checkValue() {
        if (binding.etFarmername.getText().toString().isEmpty()) {
            binding.etFarmername.setError("The Name field cannot be empty");
        } else if (binding.etCnic.getText().toString().isEmpty()) {
            binding.etCnic.setError("The Cnic field cannot be empty");
        } else if (binding.etPhonno.getText().toString().isEmpty()) {
            binding.etPhonno.setError("The Phone Number field cannot be empty");
        } else if (binding.etAddr.getText().toString().isEmpty()) {
            binding.etAddr.setError("The Address field cannot be empty");
        } else {
            checkLength();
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
            disableSpinner(binding.spProv);
            disableSpinner(binding.spDist);
            disableSpinner(binding.spCity);
        }

        binding.scrollView.post(() -> binding.scrollView.fullScroll(View.FOCUS_DOWN));
    }

    private void checkLength() {
        binding.etPhonno.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (s.toString().length() > 11) {
                    binding.etPhonno.setError("Enter value is maximum from given length");
                } else if (s.toString().length() < 11) {
                    binding.etPhonno.setError("Enter value is minimum from given length");
                } else {
                    userInfo.setMobileNumber(s.toString());
                }
            }
        });

        binding.etCnic.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                if (s.toString().length() > 13) {
                    binding.etCnic.setError("Enter value is maximum from given length");
                } else if (s.toString().length() < 13) {
                    binding.etCnic.setError("Enter value is minimum from given length");
                } else {
                    userInfo.setCnic(s.toString());
                }
            }
        });
    }

    private void setSpinnerProvinces(List<Province> serviceData) {
        String[] items = new String[serviceData.size()];
        for (int i = 0; i < serviceData.size(); i++) {
            items[i] = serviceData.get(i).getName();
        }

        ArrayAdapter<Serializable> adapter = new ArrayAdapter<Serializable>(requireContext(), R.layout.wk_ly, items) {
            @Override
            public View getDropDownView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                View v = super.getDropDownView(position, null, parent);
                if (position == selectedspitem) {
                    v.setBackgroundColor(getResources().getColor(R.color.colorApp));
                    ((TextView) v).setTextColor(android.graphics.Color.WHITE);
                } else {
                    v.setBackgroundColor(android.graphics.Color.WHITE);
                }
                return v;
            }
        };

        adapter.setDropDownViewResource(R.layout.spinner_text);
        binding.spProv.setAdapter(adapter);
        binding.spProv.setSelection(selectedspitem);

        binding.spProv.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedspitem = position;
                userInfo.setProvinceId(serviceData.get(position).getId());
                setSpinnerDistrict(serviceData.get(position).getDistrict());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void setSpinnerDistrict(List<District> district) {
        String[] items = new String[district.size()];
        for (int i = 0; i < district.size(); i++) {
            items[i] = district.get(i).getName();
        }

        ArrayAdapter<Serializable> adapter = new ArrayAdapter<Serializable>(requireContext(), R.layout.wk_ly, items) {
            @Override
            public View getDropDownView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                View v = super.getDropDownView(position, null, parent);
                if (position == selectedChild) {
                    v.setBackgroundColor(getResources().getColor(R.color.colorApp));
                    ((TextView) v).setTextColor(android.graphics.Color.WHITE);
                } else {
                    v.setBackgroundColor(android.graphics.Color.WHITE);
                }
                return v;
            }
        };

        adapter.setDropDownViewResource(R.layout.spinner_text);
        binding.spDist.setAdapter(adapter);
        binding.spDist.setSelection(selectedChild);

        binding.spDist.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedChild = position;
                userInfo.setDistrictId(district.get(position).getId());
                setSpinnerCity(district.get(selectedChild).getCity());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void setSpinnerCity(List<City> serviceData) {
        String[] items = new String[serviceData.size()];
        for (int i = 0; i < serviceData.size(); i++) {
            items[i] = serviceData.get(i).getName();
        }

        ArrayAdapter<Serializable> adapter = new ArrayAdapter<Serializable>(requireContext(), R.layout.wk_ly, items) {
            @Override
            public View getDropDownView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                View v = super.getDropDownView(position, null, parent);
                if (position == selectedChilds) {
                    v.setBackgroundColor(getResources().getColor(R.color.colorApp));
                    ((TextView) v).setTextColor(android.graphics.Color.WHITE);
                } else {
                    v.setBackgroundColor(android.graphics.Color.WHITE);
                }
                return v;
            }
        };

        adapter.setDropDownViewResource(R.layout.spinner_text);
        binding.spCity.setAdapter(adapter);
        binding.spCity.setSelection(selectedChilds);

        binding.spCity.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedChilds = position;
                userInfo.setCityId(serviceData.get(position).getId());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void enableEditText(EditText editText) {
        editText.setEnabled(true);
    }

    private void disableEditText(EditText editText) {
        editText.setEnabled(false);
    }

    private void enableSpinner(Spinner spinner) {
        spinner.setEnabled(true);
    }

    private void disableSpinner(Spinner spinner) {
        spinner.setEnabled(false);
    }
}
