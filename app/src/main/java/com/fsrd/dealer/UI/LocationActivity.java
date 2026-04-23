package com.fsrd.dealer.UI;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MapStyleOptions;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.fsrd.dealer.Model.GetDash.UserAddress;
import com.fsrd.dealer.R;
import com.fsrd.dealer.Utility.SessionManager;
import com.fsrd.dealer.databinding.ActivityLocationBinding;

public class LocationActivity extends AppCompatActivity implements OnMapReadyCallback {


    ActivityLocationBinding binding;

    LocationManager locationManager;
    private static final int REQUEST_LOCATION_PERMISSION = 1;
    LocationListener locationListener;


    private static final int MY_PERMISSIONS_REQUEST_ACCESS_FINE_LOCATION = 5445;

    private GoogleMap googleMap;
    // private FusedLocationProviderClient fusedLocationProviderClient;
    private Marker currentLocationMarker;
    private Location currentLocation;
    private boolean firstTimeFlag = true;

    private Marker marker;
    private GoogleMap mMap;


    SessionManager sessionManager;
    private Double latitude = null;
    private Double longitude = null;
    private String name = null;

    UserAddress  addr=new UserAddress();



    LatLngBounds.Builder builder = new LatLngBounds.Builder();



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = binding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
        //   setContentView(R.layout.activity_location);


        isNetworkConnectionAvailable();

        transparentStatusAndNavigation();

        sessionManager=new SessionManager(this);

//
//        name = (String) getIntent().getSerializableExtra("name");
        addr = (UserAddress) getIntent().getSerializableExtra("addr");
//        latitude = (Double) getIntent().getSerializableExtra("lat");
//        longitude = (Double) getIntent().getSerializableExtra("lng");


        setcarddetails(addr);


        // Obtain the SupportMapFragment and get notified when the map is ready to be used.
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map);
        mapFragment.getMapAsync(this);
        locationManager = (LocationManager) getSystemService(LOCATION_SERVICE);
        if (ActivityCompat.checkSelfPermission(this,
                android.Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]
                            {Manifest.permission.ACCESS_FINE_LOCATION},
                    REQUEST_LOCATION_PERMISSION);
        }

//        locationListener = new android.location.LocationListener() {
//            @Override
//            public void onLocationChanged(Location location)
//            {
//                //get the location name from latitude and longitude
//                Geocoder geocoder = new Geocoder(getApplicationContext());
//                try {
//                    List<Address> addresses =
//                            geocoder.getFromLocation(addr.getLat(), addr.getLng(), 1);
//                    String result = addresses.get(0).getLocality()+":";
//                    result += addresses.get(0).getCountryName();
//                    LatLng latLng = new LatLng(addr.getLat(), addr.getLng());
//                    if (marker != null)
//                    {
//                        marker.remove();
//                        marker =mMap.addMarker(new MarkerOptions()
//                                .position(latLng).title(result).icon(BitmapDescriptorFactory
//                                        .fromResource(R.drawable.ic_baseline_location)));
//                        mMap.setMaxZoomPreference(20);
//                        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, 12.0f));
//                    }
//                    else{
//                        marker = mMap.addMarker(new MarkerOptions().position(latLng).title(result));
//                        mMap.setMaxZoomPreference(20);
//                        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, 21.0f));
//                    }
//
//
//                } catch (IOException e) {
//                    e.printStackTrace();
//                }
//            }
//
//            @Override
//            public void onStatusChanged(String provider, int status, Bundle extras) {
//
//            }
//
//            @Override
//            public void onProviderEnabled(String provider) {
//
//            }
//
//            @Override
//            public void onProviderDisabled(String provider) {
//
//            }
//        };
//        locationManager.requestLocationUpdates(LocationManager.NETWORK_PROVIDER, 0, 0, locationListener);
//        locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 0, 0, locationListener);


//
//        // Obtain the SupportMapFragment and get notified when the map is ready to be used.
//        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
//                .findFragmentById(R.id.map);
//        mapFragment.getMapAsync(this);
//
//
//
//        locationManager = (LocationManager) getSystemService(LOCATION_SERVICE);
//        if (ActivityCompat.checkSelfPermission(this,
//                android.Manifest.permission.ACCESS_FINE_LOCATION)
//                != PackageManager.PERMISSION_GRANTED) {
//            ActivityCompat.requestPermissions(this, new String[]
//                            {Manifest.permission.ACCESS_FINE_LOCATION},
//                    REQUEST_LOCATION_PERMISSION);
//        }
//        locationListener = new LocationListener() {
//            @Override
//            public void onLocationChanged(Location location) {
//                //get the location name from latitude and longitude
//                Geocoder geocoder = new Geocoder(getApplicationContext());
//                try {
//                    List<Address> addresses =
//                            geocoder.getFromLocation(latitude, longitude, 1);
//                    String result = addresses.get(0).getLocality()+":";
//                    result += addresses.get(0).getCountryName();
//
//
//
//
//                    if (currentLocationMarker != null)
//                    {
//                        LatLng latLng = new LatLng(latitude, longitude);
//                        currentLocationMarker = googleMap.addMarker(new MarkerOptions().position(latLng).title(result));
//                        // marker = mMap.addMarker(new MarkerOptions().position(latLng).title(result));
//                        googleMap.setMaxZoomPreference(15);
//                        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, 12.0f));
//
//                        builder.include(latLng);
//                        /// new changing bound
//                        builder.include(new LatLng(latitude, longitude));
//                        LatLngBounds bounds = builder.build();
//
//                        int width = getResources().getDisplayMetrics().widthPixels;
//                        int height = getResources().getDisplayMetrics().heightPixels;
//                        int padding = (int) (width * 0.10); // offset from edges of the map 10% of screen
//
//                        CameraUpdate cu = CameraUpdateFactory.newLatLngBounds(bounds, width, height, padding);
//                        googleMap.animateCamera(cu);
//
//
//                    }
//                    else{
//
//                        LatLng latLng = new LatLng(latitude, longitude);
//                        currentLocationMarker = googleMap.addMarker(new MarkerOptions().position(latLng).title(result));
//                        googleMap.setMaxZoomPreference(15);
//                        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, 21.0f));
//
//
//
//                    }
//
//
//                } catch (IOException e) {
//                    e.printStackTrace();
//                }
//            }
//
//
//        };


        binding.imgback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                Intent intent = new Intent(LocationActivity.this, MainActivity.class);
//                startActivity(intent);
                finish();
            }
        });
    }

    private void setcarddetails(UserAddress addr) {
        binding.txtName.setText(isEmptyOrValue(sessionManager.getUserName()));
        binding.txtDesg.setText(isEmptyOrValue(addr.getAddress()));
    }

//    private final View.OnClickListener clickListener = view -> {
//        if (view.getId() == R.id.currentLocationImageButton && googleMap != null && currentLocation != null)
//            animateCamera(currentLocation);
//    };


//    private final LocationCallback mLocationCallback = new LocationCallback() {
//
//        @Override
//        public void onLocationResult(LocationResult locationResult) {
//            super.onLocationResult(locationResult);
//            if (locationResult.getLastLocation() == null)
//                return;
//            currentLocation = locationResult.getLastLocation();
//            if (firstTimeFlag && googleMap != null) {
//                animateCamera(currentLocation);
//                firstTimeFlag = false;
//            }
//            // showMarker(currentLocation);
//            marker(googleMap);
//
//            // googleMap.clear();
//            //check();
//
//
//        }
//    };


//
//    private void marker(GoogleMap googleMap) {
//
//
//        Toast.makeText(this, ""+latitude, Toast.LENGTH_SHORT).show();
//        LatLng latLng = new LatLng(latitude, longitude);
////                            CameraPosition googlePlex = CameraPosition.builder()
////                                    .target(latLng)
////                                    .zoom(10)
////                                    .bearing(0)
////                                    .tilt(45)
////                                    .build();
//
//        //    mMap.animateCamera(CameraUpdateFactory.newCameraPosition(googlePlex), 10000, null);
//        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
//            // TODO: Consider calling
//            //    ActivityCompat#requestPermissions
//            // here to request the missing permissions, and then overriding
//            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
//            //                                          int[] grantResults)
//            // to handle the case where the user grants the permission. See the documentation
//            // for ActivityCompat#requestPermissions for more details.
//            return;
//        }
//        googleMap.setMyLocationEnabled(true);
//        // marker = mMap.addMarker(new MarkerOptions().position(latLng).title(result));
//        googleMap.setMaxZoomPreference(15);
//        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, 12.0f));
//
//        builder.include(latLng);
//        googleMap.addMarker(new MarkerOptions()
//                .position(latLng).icon(bitmapDescriptorFromVector(LocationActivity.this, R.drawable.ic_maps)));
//
//
//        /// new changing bound
//        builder.include(new LatLng(latitude, longitude));
//        LatLngBounds bounds = builder.build();
//
//        int width = getResources().getDisplayMetrics().widthPixels;
//        int height = getResources().getDisplayMetrics().heightPixels;
//        int padding = (int) (width * 0.10); // offset from edges of the map 10% of screen
//
//        CameraUpdate cu = CameraUpdateFactory.newLatLngBounds(bounds, width, height, padding);
//        googleMap.animateCamera(cu);
//
//    }
//


//    @Override
//    public void onMapReady(@NonNull GoogleMap googleMap) {
//        mMap = googleMap;
//    }
//
//    @Override
//    public void onPointerCaptureChanged(boolean hasCapture) {
//        super.onPointerCaptureChanged(hasCapture);
//    }
//    @Override
//    protected void onStop() {
//        super.onStop();
//        locationManager.removeUpdates(locationListener);
//    }
//

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap)
    {
        mMap = googleMap;
        mMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);
        mMap.setTrafficEnabled(false);
        mMap.setIndoorEnabled(false);
        mMap.setBuildingsEnabled(false);
        mMap.getUiSettings().setZoomControlsEnabled(false);
        mMap.getUiSettings().setAllGesturesEnabled(true);
        mMap.getUiSettings().setZoomGesturesEnabled(true);
        //    Add a marker in Home and move the camera
        LatLng latLng= new LatLng(addr.getLat(), addr.getLng());
        mMap.addMarker(new MarkerOptions().position(latLng).title("Shop location"));
        mMap.setMaxZoomPreference(20);
        mMap.moveCamera(CameraUpdateFactory.newLatLng(latLng));
      //  mMap.setMapStyle(MapStyleOptions.loadRawResourceStyle(this, R.raw.mapstyle));
        mMap.moveCamera(CameraUpdateFactory.newCameraPosition(new CameraPosition.Builder()
                .target(googleMap.getCameraPosition().target)
                .zoom(10)
                .bearing(30)
                .tilt(45)
                .build()));

        try {
            boolean success = googleMap.setMapStyle(
                    MapStyleOptions.loadRawResourceStyle(
                            this, R.raw.mapstyle));
            if (!success) {
                Log.e("Map", "Style parsing failed.");
            }
        } catch (Resources.NotFoundException e) {
            Log.e("Map", "Can't find style. Error: ", e);
        }
//        googleMap.getUiSettings().setRotateGesturesEnabled(false);
//        googleMap.getUiSettings().setCompassEnabled(false);
//        googleMap.getUiSettings().setMapToolbarEnabled(false);

        /// new changing bound
        builder.include(new LatLng(addr.getLat(), addr.getLng()));
        LatLngBounds bounds = builder.build();

        int width = getResources().getDisplayMetrics().widthPixels;
        int height = getResources().getDisplayMetrics().heightPixels;
        int padding = (int) (width * 0.10); // offset from edges of the map 10% of screen

        CameraUpdate cu = CameraUpdateFactory.newLatLngBounds(bounds, width, height, padding);

        mMap.animateCamera(cu);

    }

    private void animateCamera(@NonNull Location location) {
        LatLng latLng = new LatLng(location.getLatitude(), location.getLongitude());
        googleMap.animateCamera(CameraUpdateFactory.newCameraPosition(getCameraPositionWithBearing(latLng)));
    }

    @NonNull
    private CameraPosition getCameraPositionWithBearing(LatLng latLng) {
        return new CameraPosition.Builder().target(latLng).zoom(10).build();
    }
    private BitmapDescriptor bitmapDescriptorFromVector(Context context, int vectorResId) {
        Drawable vectorDrawable = ContextCompat.getDrawable(context, vectorResId);
        vectorDrawable.setBounds(0, 0, vectorDrawable.getIntrinsicWidth(), vectorDrawable.getIntrinsicHeight());
        Bitmap bitmap = Bitmap.createBitmap(vectorDrawable.getIntrinsicWidth(), vectorDrawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        vectorDrawable.draw(canvas);
        return BitmapDescriptorFactory.fromBitmap(bitmap);
    }


    public String isEmptyOrValue(String obj) {
        if (obj == null || obj.isEmpty()) {
            return "--";
        }
//        String[] sp = obj.split("\\.");
        return obj;
    }


    public boolean isNetworkConnectionAvailable() {
        ConnectivityManager cm =
                (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);

        NetworkInfo activeNetwork = cm.getActiveNetworkInfo();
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
        builder.setNegativeButton("close", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                finish();
            }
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


}