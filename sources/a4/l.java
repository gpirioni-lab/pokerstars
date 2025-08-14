package a4;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import k4.c;
import k4.e;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.p;
import org.jetbrains.annotations.NotNull;
import sk.i;
import z3.g;
import z3.j;

@Metadata(bv = {}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\u0006\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J3\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, d2 = {"La4/l;", "La4/g;", "Landroid/net/Uri;", "data", "", "g", "", "e", "", "f", "Lx3/a;", "pool", "Lg4/g;", "size", "Lz3/j;", "options", "La4/f;", "d", "(Lx3/a;Landroid/net/Uri;Lg4/g;Lz3/j;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Landroid/content/Context;", "a", "Landroid/content/Context;", "context", "Lz3/g;", "b", "Lz3/g;", "drawableDecoder", "<init>", "(Landroid/content/Context;Lz3/g;)V", "c", "coil-base_release"}, k = 1, mv = {1, 4, 0})
public final class l implements g<Uri> {

    /* renamed from: c  reason: collision with root package name */
    public static final a f311c = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final Context f312a;

    /* renamed from: b  reason: collision with root package name */
    private final g f313b;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"La4/l$a;", "", "", "MIME_TYPE_XML", "Ljava/lang/String;", "<init>", "()V", "coil-base_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public l(@NotNull Context context, @NotNull g gVar) {
        this.f312a = context;
        this.f313b = gVar;
    }

    private final Void g(Uri uri) {
        throw new IllegalStateException("Invalid android.resource URI: " + uri);
    }

    /* renamed from: d */
    public Object c(@NotNull x3.a aVar, @NotNull Uri uri, @NotNull g4.g gVar, @NotNull j jVar, @NotNull d<? super f> dVar) {
        Integer q10;
        Drawable drawable;
        String authority = uri.getAuthority();
        if (authority != null) {
            if (!b.a(!r.E(authority)).booleanValue()) {
                authority = null;
            }
            if (authority != null) {
                String str = (String) z.v0(uri.getPathSegments());
                if (str == null || (q10 = q.q(str)) == null) {
                    g(uri);
                    throw new i();
                }
                int intValue = q10.intValue();
                Context e10 = jVar.e();
                Resources resourcesForApplication = e10.getPackageManager().getResourcesForApplication(authority);
                TypedValue typedValue = new TypedValue();
                resourcesForApplication.getValue(intValue, typedValue, true);
                CharSequence charSequence = typedValue.string;
                String e11 = e.e(MimeTypeMap.getSingleton(), charSequence.subSequence(s.p0(charSequence, '/', 0, false, 6, (Object) null), charSequence.length()).toString());
                if (!Intrinsics.a(e11, "text/xml")) {
                    return new m(p.d(p.k(resourcesForApplication.openRawResource(intValue))), e11, z3.b.MEMORY);
                }
                if (Intrinsics.a(authority, e10.getPackageName())) {
                    drawable = c.a(e10, intValue);
                } else {
                    drawable = c.d(e10, resourcesForApplication, intValue);
                }
                Drawable drawable2 = drawable;
                boolean k10 = e.k(drawable2);
                if (k10) {
                    drawable2 = new BitmapDrawable(e10.getResources(), this.f313b.a(drawable2, jVar.d(), gVar, jVar.i(), jVar.a()));
                }
                return new e(drawable2, k10, z3.b.MEMORY);
            }
        }
        g(uri);
        throw new i();
    }

    /* renamed from: e */
    public boolean a(@NotNull Uri uri) {
        return Intrinsics.a(uri.getScheme(), "android.resource");
    }

    @NotNull
    /* renamed from: f */
    public String b(@NotNull Uri uri) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(uri);
        sb2.append('-');
        sb2.append(e.f(this.f312a.getResources().getConfiguration()));
        return sb2.toString();
    }
}
