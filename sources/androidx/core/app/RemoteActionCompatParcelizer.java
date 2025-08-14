package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.a;

public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f4213a = (IconCompat) aVar.v(remoteActionCompat.f4213a, 1);
        remoteActionCompat.f4214b = aVar.l(remoteActionCompat.f4214b, 2);
        remoteActionCompat.f4215c = aVar.l(remoteActionCompat.f4215c, 3);
        remoteActionCompat.f4216d = (PendingIntent) aVar.r(remoteActionCompat.f4216d, 4);
        remoteActionCompat.f4217e = aVar.h(remoteActionCompat.f4217e, 5);
        remoteActionCompat.f4218f = aVar.h(remoteActionCompat.f4218f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        aVar.x(false, false);
        aVar.M(remoteActionCompat.f4213a, 1);
        aVar.D(remoteActionCompat.f4214b, 2);
        aVar.D(remoteActionCompat.f4215c, 3);
        aVar.H(remoteActionCompat.f4216d, 4);
        aVar.z(remoteActionCompat.f4217e, 5);
        aVar.z(remoteActionCompat.f4218f, 6);
    }
}
