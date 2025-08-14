package zb;

import android.content.Context;
import bc.c;
import dc.b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 #2\u00020\u0001:\u0001\tB1\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010 \u001a\u00020\u001b¢\u0006\u0004\b!\u0010\"J\u001e\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002H\u0016R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010 \u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006$"}, d2 = {"Lzb/f;", "Lyb/a;", "", "", "", "args", "", "execute", "Landroid/content/Context;", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "", "Lbc/c;", "b", "Ljava/util/List;", "getIdentities", "()Ljava/util/List;", "identities", "Ldc/b;", "c", "Ldc/b;", "getMonitoringParams", "()Ldc/b;", "monitoringParams", "Lfc/a;", "d", "Lfc/a;", "getCallback", "()Lfc/a;", "callback", "<init>", "(Landroid/content/Context;Ljava/util/List;Ldc/b;Lfc/a;)V", "e", "monitoring_release"}, k = 1, mv = {1, 6, 0})
public final class f implements yb.a {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f29043e = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f29044a;

    /* renamed from: b  reason: collision with root package name */
    private final List<c> f29045b;

    /* renamed from: c  reason: collision with root package name */
    private final b f29046c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final fc.a f29047d;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lzb/f$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "monitoring_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public f(@NotNull Context context, List<c> list, b bVar, @NotNull fc.a aVar) {
        this.f29044a = context;
        this.f29045b = list;
        this.f29046c = bVar;
        this.f29047d = aVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0021, code lost:
        if (r0 != false) goto L_0x0025;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void execute(@org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, ? extends java.lang.Object> r8) {
        /*
            r7 = this;
            u7.c r0 = u7.c.f17176a
            java.lang.String r1 = "GetEngagementTask"
            java.lang.String r2 = "executeNextTask: Starting GetEngagementTask"
            r0.i(r1, r2)
            java.lang.String r0 = "token"
            java.lang.Object r8 = r8.get(r0)
            boolean r0 = r8 instanceof java.lang.String
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0024
            r0 = r8
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0020
            r0 = 1
            goto L_0x0021
        L_0x0020:
            r0 = 0
        L_0x0021:
            if (r0 == 0) goto L_0x0024
            goto L_0x0025
        L_0x0024:
            r1 = 0
        L_0x0025:
            if (r1 == 0) goto L_0x0028
            goto L_0x0029
        L_0x0028:
            r8 = 0
        L_0x0029:
            cc.e r6 = new cc.e
            android.content.Context r1 = r7.f29044a
            java.util.List<bc.c> r2 = r7.f29045b
            dc.b r3 = r7.f29046c
            r4 = r8
            java.lang.String r4 = (java.lang.String) r4
            fc.a r5 = r7.f29047d
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            r6.d()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: zb.f.execute(java.util.Map):void");
    }
}
