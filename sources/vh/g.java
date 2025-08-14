package vh;

import android.location.Location;
import android.location.LocationListener;
import com.sumsub.sns.geo.presentation.c;

public final /* synthetic */ class g implements LocationListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f40564a;

    public /* synthetic */ g(c cVar) {
        this.f40564a = cVar;
    }

    public final void onLocationChanged(Location location) {
        c.a(this.f40564a, location);
    }
}
