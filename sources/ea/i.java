package ea;

import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.Marker;
import java.util.List;
import x9.d;

public final /* synthetic */ class i implements GoogleMap.OnMarkerClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f25182a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f25183b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ d f25184c;

    public /* synthetic */ i(j jVar, List list, d dVar) {
        this.f25182a = jVar;
        this.f25183b = list;
        this.f25184c = dVar;
    }

    public final boolean onMarkerClick(Marker marker) {
        return this.f25182a.I(this.f25183b, this.f25184c, marker);
    }
}
