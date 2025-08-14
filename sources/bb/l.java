package bb;

import android.content.Context;
import com.liveperson.infra.g;
import gb.f;
import java.util.HashMap;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sa.r0;
import sa.z;
import u7.c;
import w8.d;

@Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0013B\u001f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lbb/l;", "Lbb/c;", "", "execute", "", "d", "Ljava/lang/String;", "csdsDomain", "Lcb/a;", "e", "Lcb/a;", "mAccountsController", "Landroid/content/Context;", "context", "accountsController", "brandId", "<init>", "(Landroid/content/Context;Lcb/a;Ljava/lang/String;)V", "f", "a", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class l extends c {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f20477f = new a((DefaultConstructorMarker) null);

    /* renamed from: d  reason: collision with root package name */
    private String f20478d;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final cb.a f20479e;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lbb/l$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "messaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002(\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\f\u0012\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00050\u0001J\"\u0010\b\u001a\u00020\u00072\u0018\u0010\u0006\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016J\u0018\u0010\n\u001a\u00020\u00072\u000e\u0010\t\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u0005H\u0016¨\u0006\u000b"}, d2 = {"bb/l$b", "Lcom/liveperson/infra/g;", "Ljava/util/HashMap;", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cSDSUrls", "", "b", "e", "a", "messaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class b implements g<HashMap<String, String>, Exception> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ l f20480a;

        b(l lVar) {
            this.f20480a = lVar;
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            if (exc instanceof SSLPeerUnverifiedException) {
                this.f20480a.f20439b.b(r0.INVALID_CERTIFICATE, z.INVALID_CERTIFICATE, exc);
            } else {
                this.f20480a.f20439b.b(r0.CSDS, z.CSDS, exc);
            }
        }

        /* renamed from: b */
        public void onSuccess(HashMap<String, String> hashMap) {
            if (this.f20480a.f20479e.r(this.f20480a.f20451a, hashMap)) {
                c.f17176a.a("CsdsTask", "onSuccess: One of the CSDS values had changed. Return error");
                f.j();
                this.f20480a.f20439b.b(r0.CSDS, z.CSDS, new Exception("New CSDS values were set."));
                return;
            }
            f.j();
            this.f20480a.f20439b.a();
        }
    }

    public l(@NotNull Context context, @NotNull cb.a aVar, @NotNull String str) {
        String str2;
        if (r.R(str, "qa", false, 2, (Object) null) || r.R(str, "le", false, 2, (Object) null)) {
            str2 = context.getResources().getString(x7.g.f18887a);
        } else {
            str2 = context.getResources().getString(x7.g.f18888b);
        }
        this.f20478d = str2;
        this.f20479e = aVar;
    }

    @NotNull
    public String d() {
        return "CsdsTask";
    }

    public void execute() {
        c.f17176a.a("CsdsTask", "Running CSDS task...");
        f.k();
        new d(this.f20478d, this.f20451a, this.f20479e.d(this.f20451a), new b(this)).execute();
    }
}
