package ih;

import com.sumsub.sns.core.data.model.e;
import com.sumsub.sns.core.data.source.dynamic.b;
import kotlin.coroutines.d;

public final /* synthetic */ class a {
    public static /* synthetic */ Object a(b bVar, String str, boolean z10, d dVar, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return bVar.a(str, z10, dVar);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getApplicant");
    }

    public static /* synthetic */ Object b(b bVar, boolean z10, d dVar, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return bVar.c(z10, dVar);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getConfig");
    }

    public static /* synthetic */ Object c(b bVar, String str, boolean z10, d dVar, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                str = null;
            }
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return bVar.b(str, z10, dVar);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getApplicantAsResult");
    }

    public static /* synthetic */ Object d(b bVar, boolean z10, d dVar, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return bVar.b(z10, dVar);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRequiredIdDocStatus");
    }

    public static /* synthetic */ Object e(b bVar, boolean z10, d dVar, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return bVar.a(z10, (d<? super com.sumsub.sns.core.data.source.dynamic.d<e>>) dVar);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getConfigAsResult");
    }
}
