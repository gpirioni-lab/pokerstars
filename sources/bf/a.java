package bf;

import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.pokerstars.mf.w1;
import java.util.Iterator;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f29255a = new a();

    private a() {
    }

    private final String a(String str) {
        switch (str.hashCode()) {
            case 49:
                return !str.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? str : SessionDescription.SUPPORTED_SDP_VERSION;
            case 48658:
                return !str.equals("112") ? str : "121";
            case 48691:
                return !str.equals("124") ? str : "142";
            case 49621:
                return !str.equals("214") ? str : "241";
            case 1508419:
                return !str.equals("1114") ? str : "1411";
            default:
                return str;
        }
    }

    @NotNull
    public final Pair<Integer, String> b(JsonArray jsonArray) {
        int i10;
        if (jsonArray == null) {
            return new Pair<>(1, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it = jsonArray.iterator();
        int i11 = 1;
        while (it.hasNext()) {
            String N = w1.N((JsonElement) it.next());
            if (N != null) {
                i10 = N.length();
            } else {
                i10 = 0;
            }
            if (i10 > 1) {
                i11 = 2;
            }
            a aVar = f29255a;
            if (N == null) {
                N = "";
            }
            sb2.append(aVar.a(N));
        }
        return new Pair<>(Integer.valueOf(i11), sb2.toString());
    }

    @NotNull
    public final StaggeredGridLayoutManager.c c(Character ch2, int i10, int i11) {
        if (ch2 != null && ch2.charValue() == '1') {
            int i12 = i10 / i11;
            return new StaggeredGridLayoutManager.c(i12, i12);
        }
        boolean z10 = false;
        if (ch2 != null && ch2.charValue() == '2') {
            int i13 = i10 / i11;
            StaggeredGridLayoutManager.c cVar = new StaggeredGridLayoutManager.c(i13 * 2, i13);
            if (i11 == 1) {
                z10 = true;
            }
            cVar.b(z10);
            return cVar;
        } else if (ch2 != null && ch2.charValue() == '3') {
            StaggeredGridLayoutManager.c cVar2 = new StaggeredGridLayoutManager.c(i10 / 2, i10);
            cVar2.b(true);
            return cVar2;
        } else if (ch2 != null && ch2.charValue() == '4') {
            int i14 = i10 / i11;
            StaggeredGridLayoutManager.c cVar3 = new StaggeredGridLayoutManager.c(i14 * 3, i14);
            if (i11 == 1) {
                z10 = true;
            }
            cVar3.b(z10);
            return cVar3;
        } else if (ch2 != null && ch2.charValue() == '5') {
            StaggeredGridLayoutManager.c cVar4 = new StaggeredGridLayoutManager.c((i10 * 3) / 2, i10);
            cVar4.b(true);
            return cVar4;
        } else {
            StaggeredGridLayoutManager.c cVar5 = new StaggeredGridLayoutManager.c(i10, i10);
            cVar5.b(true);
            return cVar5;
        }
    }
}
