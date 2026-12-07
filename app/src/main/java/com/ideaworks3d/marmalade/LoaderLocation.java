package com.ideaworks3d.marmalade;

import android.location.GpsSatellite;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import defpackage.s3eTapjoy;

/* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderLocation.smali */
public class LoaderLocation {
    private GpsStatus m_GpsStatus;
    private LocationUpdateHandler m_LocationListener;
    private LocationManager m_LocationManager;
    private int m_LocationUpdateInterval = s3eTapjoy.ERROR_NETWORK_ERROR;
    private int m_LocationUpdateDistance = 2;

    private native void locationSatellite(int i, float f, float f2, int i2, float f3, boolean z);

    public native void locationUpdate(int i, long j, double d, double d2, double d3, float f, float f2, float f3);

    /* JADX INFO: loaded from: /home/student/Downloads/Shadow_Fight_PvP_decompiled/smali/com/ideaworks3d/marmalade/LoaderLocation$LocationUpdateHandler.smali */
    class LocationUpdateHandler implements LocationListener, GpsStatus.Listener {
        LocationUpdateHandler() {
        }

        @Override // android.location.GpsStatus.Listener
        public void onGpsStatusChanged(int i) {
            if (LoaderLocation.this.m_LocationManager != null) {
                if (LoaderLocation.this.m_GpsStatus != null) {
                    LoaderLocation.this.m_LocationManager.getGpsStatus(LoaderLocation.this.m_GpsStatus);
                } else {
                    LoaderLocation loaderLocation = LoaderLocation.this;
                    loaderLocation.m_GpsStatus = loaderLocation.m_LocationManager.getGpsStatus(null);
                }
            }
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (location != null) {
                LoaderLocation.this.locationUpdate(location.getProvider().equals("gps") ? 1 : 3, location.getTime(), location.getLatitude(), location.getLongitude(), location.getAltitude(), location.getAccuracy(), location.hasBearing() ? location.getBearing() : -1.0f, location.getSpeed());
            }
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
        }
    }

    public boolean locationStart(LoaderActivity loaderActivity) {
        int i;
        if (this.m_LocationManager != null) {
            return false;
        }
        LocationManager locationManager = (LocationManager) loaderActivity.getSystemService("location");
        this.m_LocationManager = locationManager;
        if (locationManager == null) {
            return false;
        }
        int[] iArr = {s3eTapjoy.ERROR_NETWORK_ERROR};
        int[] iArr2 = {2};
        if (LoaderAPI.s3eConfigGetInt("s3e", "LocUpdateInterval", iArr) == 0) {
            this.m_LocationUpdateInterval = iArr[0];
        }
        if (LoaderAPI.s3eConfigGetInt("s3e", "LocUpdateDistance", iArr2) == 0) {
            this.m_LocationUpdateDistance = iArr2[0];
        }
        loaderActivity.LoaderThread().runOnOSThread(new Runnable() { // from class: com.ideaworks3d.marmalade.LoaderLocation.1
            @Override // java.lang.Runnable
            public void run() {
                LoaderLocation loaderLocation = LoaderLocation.this;
                loaderLocation.getClass();
                loaderLocation.m_LocationListener = loaderLocation.new LocationUpdateHandler();
                LoaderLocation.this.m_LocationManager.requestLocationUpdates("gps", LoaderLocation.this.m_LocationUpdateInterval, LoaderLocation.this.m_LocationUpdateDistance, LoaderLocation.this.m_LocationListener);
                LoaderLocation.this.m_LocationManager.addGpsStatusListener(LoaderLocation.this.m_LocationListener);
            }
        });
        Location lastKnownLocation = this.m_LocationManager.getLastKnownLocation("gps");
        if (lastKnownLocation == null) {
            lastKnownLocation = this.m_LocationManager.getLastKnownLocation("network");
            i = 3;
        } else {
            i = 1;
        }
        if (lastKnownLocation != null) {
            locationUpdate(i, lastKnownLocation.getTime(), lastKnownLocation.getLatitude(), lastKnownLocation.getLongitude(), lastKnownLocation.getAltitude(), lastKnownLocation.getAccuracy(), lastKnownLocation.hasBearing() ? lastKnownLocation.getBearing() : -1.0f, lastKnownLocation.getSpeed());
        }
        return true;
    }

    public boolean locationStop() {
        LocationManager locationManager = this.m_LocationManager;
        if (locationManager == null) {
            return false;
        }
        locationManager.removeGpsStatusListener(this.m_LocationListener);
        this.m_LocationManager.removeUpdates(this.m_LocationListener);
        this.m_LocationListener = null;
        this.m_LocationManager = null;
        return true;
    }

    public boolean locationGpsData() {
        GpsStatus gpsStatus = this.m_GpsStatus;
        int i = 0;
        if (gpsStatus == null) {
            return false;
        }
        for (GpsSatellite gpsSatellite : gpsStatus.getSatellites()) {
            locationSatellite(i, gpsSatellite.getAzimuth(), gpsSatellite.getElevation(), gpsSatellite.getPrn(), gpsSatellite.getSnr(), gpsSatellite.usedInFix());
            i++;
        }
        return true;
    }
}
