package com.google.android.gms.maps.internal;

import android.location.Location;
import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.maps.zzaa;
import com.google.android.gms.internal.maps.zzad;
import com.google.android.gms.internal.maps.zzag;
import com.google.android.gms.internal.maps.zzaj;
import com.google.android.gms.internal.maps.zzl;
import com.google.android.gms.internal.maps.zzo;
import com.google.android.gms.internal.maps.zzr;
import com.google.android.gms.internal.maps.zzx;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.GroundOverlayOptions;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MapStyleOptions;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolygonOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.maps.model.TileOverlayOptions;

public interface IGoogleMapDelegate extends IInterface {
    zzl addCircle(CircleOptions circleOptions) throws RemoteException;

    zzo addGroundOverlay(GroundOverlayOptions groundOverlayOptions) throws RemoteException;

    zzaa addMarker(MarkerOptions markerOptions) throws RemoteException;

    void addOnMapCapabilitiesChangedListener(zzak zzak) throws RemoteException;

    zzad addPolygon(PolygonOptions polygonOptions) throws RemoteException;

    zzag addPolyline(PolylineOptions polylineOptions) throws RemoteException;

    zzaj addTileOverlay(TileOverlayOptions tileOverlayOptions) throws RemoteException;

    void animateCamera(@NonNull IObjectWrapper iObjectWrapper) throws RemoteException;

    void animateCameraWithCallback(IObjectWrapper iObjectWrapper, zzd zzd) throws RemoteException;

    void animateCameraWithDurationAndCallback(IObjectWrapper iObjectWrapper, int i10, zzd zzd) throws RemoteException;

    void clear() throws RemoteException;

    @NonNull
    CameraPosition getCameraPosition() throws RemoteException;

    zzr getFocusedBuilding() throws RemoteException;

    void getMapAsync(zzas zzas) throws RemoteException;

    zzx getMapCapabilities() throws RemoteException;

    int getMapType() throws RemoteException;

    float getMaxZoomLevel() throws RemoteException;

    float getMinZoomLevel() throws RemoteException;

    @NonNull
    Location getMyLocation() throws RemoteException;

    @NonNull
    IProjectionDelegate getProjection() throws RemoteException;

    @NonNull
    IUiSettingsDelegate getUiSettings() throws RemoteException;

    boolean isBuildingsEnabled() throws RemoteException;

    boolean isIndoorEnabled() throws RemoteException;

    boolean isMyLocationEnabled() throws RemoteException;

    boolean isTrafficEnabled() throws RemoteException;

    void moveCamera(@NonNull IObjectWrapper iObjectWrapper) throws RemoteException;

    void onCreate(@NonNull Bundle bundle) throws RemoteException;

    void onDestroy() throws RemoteException;

    void onEnterAmbient(@NonNull Bundle bundle) throws RemoteException;

    void onExitAmbient() throws RemoteException;

    void onLowMemory() throws RemoteException;

    void onPause() throws RemoteException;

    void onResume() throws RemoteException;

    void onSaveInstanceState(@NonNull Bundle bundle) throws RemoteException;

    void onStart() throws RemoteException;

    void onStop() throws RemoteException;

    void removeOnMapCapabilitiesChangedListener(zzak zzak) throws RemoteException;

    void resetMinMaxZoomPreference() throws RemoteException;

    void setBuildingsEnabled(boolean z10) throws RemoteException;

    void setContentDescription(String str) throws RemoteException;

    boolean setIndoorEnabled(boolean z10) throws RemoteException;

    void setInfoWindowAdapter(zzi zzi) throws RemoteException;

    void setLatLngBoundsForCameraTarget(LatLngBounds latLngBounds) throws RemoteException;

    void setLocationSource(ILocationSourceDelegate iLocationSourceDelegate) throws RemoteException;

    boolean setMapStyle(MapStyleOptions mapStyleOptions) throws RemoteException;

    void setMapType(int i10) throws RemoteException;

    void setMaxZoomPreference(float f10) throws RemoteException;

    void setMinZoomPreference(float f10) throws RemoteException;

    void setMyLocationEnabled(boolean z10) throws RemoteException;

    void setOnCameraChangeListener(zzn zzn) throws RemoteException;

    void setOnCameraIdleListener(zzp zzp) throws RemoteException;

    void setOnCameraMoveCanceledListener(zzr zzr) throws RemoteException;

    void setOnCameraMoveListener(zzt zzt) throws RemoteException;

    void setOnCameraMoveStartedListener(zzv zzv) throws RemoteException;

    void setOnCircleClickListener(zzx zzx) throws RemoteException;

    void setOnGroundOverlayClickListener(zzz zzz) throws RemoteException;

    void setOnIndoorStateChangeListener(zzab zzab) throws RemoteException;

    void setOnInfoWindowClickListener(zzad zzad) throws RemoteException;

    void setOnInfoWindowCloseListener(zzaf zzaf) throws RemoteException;

    void setOnInfoWindowLongClickListener(zzah zzah) throws RemoteException;

    void setOnMapClickListener(zzam zzam) throws RemoteException;

    void setOnMapLoadedCallback(zzao zzao) throws RemoteException;

    void setOnMapLongClickListener(zzaq zzaq) throws RemoteException;

    void setOnMarkerClickListener(zzau zzau) throws RemoteException;

    void setOnMarkerDragListener(zzaw zzaw) throws RemoteException;

    void setOnMyLocationButtonClickListener(zzay zzay) throws RemoteException;

    void setOnMyLocationChangeListener(zzba zzba) throws RemoteException;

    void setOnMyLocationClickListener(zzbc zzbc) throws RemoteException;

    void setOnPoiClickListener(zzbe zzbe) throws RemoteException;

    void setOnPolygonClickListener(zzbg zzbg) throws RemoteException;

    void setOnPolylineClickListener(zzbi zzbi) throws RemoteException;

    void setPadding(int i10, int i11, int i12, int i13) throws RemoteException;

    void setTrafficEnabled(boolean z10) throws RemoteException;

    void setWatermarkEnabled(boolean z10) throws RemoteException;

    void snapshot(zzbv zzbv, IObjectWrapper iObjectWrapper) throws RemoteException;

    void snapshotForTest(zzbv zzbv) throws RemoteException;

    void stopAnimation() throws RemoteException;

    boolean useViewLifecycleWhenInFragment() throws RemoteException;
}
