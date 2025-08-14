package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCharacteristics;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.d2;
import androidx.camera.core.impl.h0;
import androidx.camera.core.t;
import androidx.camera.core.v;
import androidx.camera.core.x;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import n0.j;
import n0.x0;

@RequiresApi
class k1 {
    private static String a(x0 x0Var, Integer num, List<String> list) throws j {
        if (num == null || !list.contains(SessionDescription.SUPPORTED_SDP_VERSION) || !list.contains(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            return null;
        }
        if (num.intValue() == 1) {
            if (((Integer) x0Var.c(SessionDescription.SUPPORTED_SDP_VERSION).a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                return IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
            }
            return null;
        } else if (num.intValue() == 0 && ((Integer) x0Var.c(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE).a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
            return SessionDescription.SUPPORTED_SDP_VERSION;
        } else {
            return null;
        }
    }

    static List<String> b(@NonNull v vVar, @Nullable v vVar2) throws d2 {
        String str;
        try {
            ArrayList arrayList = new ArrayList();
            List<String> asList = Arrays.asList(vVar.c().d());
            if (vVar2 == null) {
                for (String add : asList) {
                    arrayList.add(add);
                }
                return arrayList;
            }
            try {
                str = a(vVar.c(), vVar2.d(), asList);
            } catch (IllegalStateException unused) {
                str = null;
            }
            ArrayList arrayList2 = new ArrayList();
            for (String str2 : asList) {
                if (!str2.equals(str)) {
                    arrayList2.add(vVar.e(str2));
                }
            }
            Iterator<t> it = vVar2.b(arrayList2).iterator();
            while (it.hasNext()) {
                arrayList.add(((h0) it.next()).a());
            }
            return arrayList;
        } catch (j e10) {
            throw new d2(m1.a(e10));
        } catch (x e11) {
            throw new d2(e11);
        }
    }
}
