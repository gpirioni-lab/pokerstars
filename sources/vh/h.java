package vh;

import android.location.Location;
import android.location.LocationListener;
import com.sumsub.sns.geo.presentation.c;

public final /* synthetic */ class h implements LocationListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f40565a;

    public /* synthetic */ h(c cVar) {
        this.f40565a = cVar;
    }

    public final void onLocationChanged(Location location) {
        c.b(this.f40565a, location);
    }
}
