package u3;

import android.os.Build;
import androidx.work.impl.model.a;
import androidx.work.p;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import r3.h;
import r3.i;
import r3.n;
import r3.u;
import r3.w;

@Metadata(bv = {}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\u001a.\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002\u001a1\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\"\u0014\u0010\u0014\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lr3/n;", "workNameDao", "Lr3/w;", "workTagDao", "Lr3/i;", "systemIdInfoDao", "", "Landroidx/work/impl/model/a;", "workSpecs", "", "d", "workSpec", "name", "", "systemId", "tags", "c", "(Landroidx/work/impl/model/a;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;", "a", "Ljava/lang/String;", "TAG", "work-runtime_release"}, k = 2, mv = {1, 7, 1})
public final class d {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final String f15389a = p.i("DiagnosticsWrkr");

    private static final String c(a aVar, String str, Integer num, String str2) {
        return 10 + aVar.f7609a + "\t " + aVar.f7611c + "\t " + num + "\t " + aVar.f7610b.name() + "\t " + str + "\t " + str2 + 9;
    }

    /* access modifiers changed from: private */
    public static final String d(n nVar, w wVar, i iVar, List<a> list) {
        String str;
        Integer num;
        StringBuilder sb2 = new StringBuilder();
        if (Build.VERSION.SDK_INT >= 23) {
            str = "Job Id";
        } else {
            str = "Alarm Id";
        }
        sb2.append("\n Id \t Class Name\t " + str + "\t State\t Unique Name\t Tags\t");
        for (a aVar : list) {
            h a10 = iVar.a(u.a(aVar));
            if (a10 != null) {
                num = Integer.valueOf(a10.f14216c);
            } else {
                num = null;
            }
            sb2.append(c(aVar, z.r0(nVar.b(aVar.f7609a), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), num, z.r0(wVar.a(aVar.f7609a), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null)));
        }
        return sb2.toString();
    }
}
