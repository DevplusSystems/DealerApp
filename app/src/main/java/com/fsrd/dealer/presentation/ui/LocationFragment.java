package com.fsrd.dealer.presentation.ui;

import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.fsrd.dealer.Model.GetDash.UserAddress;
import com.fsrd.dealer.R;
import com.fsrd.dealer.Utility.SessionManager;
import com.fsrd.dealer.databinding.ActivityLocationBinding;
import com.fsrd.dealer.presentation.base.BaseFragment;

import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MapStyleOptions;
import com.google.android.gms.maps.model.MarkerOptions;

public class LocationFragment extends BaseFragment implements OnMapReadyCallback {

    private ActivityLocationBinding binding;
    private GoogleMap googleMap;
    private LatLngBounds.Builder builder = new LatLngBounds.Builder();

    private SessionManager sessionManager;

    private UserAddress addr;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = ActivityLocationBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        addr = (UserAddress) getArguments() != null ? 
                (UserAddress) getArguments().getSerializable("addr") : null;

        if (addr != null) {
            setCardDetails(addr);
        }

        SupportMapFragment mapFragment = (SupportMapFragment) getChildFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);

        if (ActivityCompat.checkSelfPermission(requireContext(),
                android.Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(requireActivity(), new String[]{
                            android.Manifest.permission.ACCESS_FINE_LOCATION},
                    1);
        }

        binding.imgback.setOnClickListener(v -> {
            requireActivity().onBackPressed();
        });
    }

    private void setCardDetails(UserAddress addr) {
        binding.txtName.setText(isEmptyOrValue(sessionManager.getUserName()));
        binding.txtDesg.setText(isEmptyOrValue(addr.getAddress()));
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        this.googleMap = googleMap;
        googleMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);
        googleMap.setTrafficEnabled(false);
        googleMap.setIndoorEnabled(false);
        googleMap.setBuildingsEnabled(false);
        googleMap.getUiSettings().setZoomControlsEnabled(false);
        googleMap.getUiSettings().setAllGesturesEnabled(true);
        googleMap.getUiSettings().setZoomGesturesEnabled(true);

        if (addr != null) {
            LatLng latLng = new LatLng(addr.getLat(), addr.getLng());
            googleMap.addMarker(new MarkerOptions().position(latLng).title("Shop location"));
            googleMap.setMaxZoomPreference(20);
            googleMap.moveCamera(CameraUpdateFactory.newLatLng(latLng));

            googleMap.moveCamera(CameraUpdateFactory.newCameraPosition(new CameraPosition.Builder()
                    .target(googleMap.getCameraPosition().target)
                    .zoom(10)
                    .bearing(30)
                    .tilt(45)
                    .build()));

            try {
                boolean success = googleMap.setMapStyle(
                        MapStyleOptions.loadRawResourceStyle(requireContext(), R.raw.mapstyle));
                if (!success) {
                    android.util.Log.e("Map", "Style parsing failed.");
                }
            } catch (Exception e) {
                android.util.Log.e("Map", "Can't find style. Error: ", e);
            }

            builder.include(new LatLng(addr.getLat(), addr.getLng()));
            LatLngBounds bounds = builder.build();

            int width = getResources().getDisplayMetrics().widthPixels;
            int height = getResources().getDisplayMetrics().heightPixels;
            int padding = (int) (width * 0.10);

            CameraUpdate cu = CameraUpdateFactory.newLatLngBounds(bounds, width, height, padding);
            googleMap.animateCamera(cu);
        }
    }
}
