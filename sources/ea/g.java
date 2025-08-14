package ea;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import x9.d;

public final /* synthetic */ class g implements OnMapReadyCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f25176a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f25177b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MapView f25178c;

    public /* synthetic */ g(j jVar, d dVar, MapView mapView) {
        this.f25176a = jVar;
        this.f25177b = dVar;
        this.f25178c = mapView;
    }

    public final void onMapReady(GoogleMap googleMap) {
        this.f25176a.J(this.f25177b, this.f25178c, googleMap);
    }
}
