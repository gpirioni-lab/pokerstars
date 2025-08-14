package b0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import androidx.activity.result.f;
import androidx.annotation.RequiresApi;
import b0.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.r;

@RequiresApi
public class e extends a<f, Uri> {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final a f7746d = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ResolveInfo a(@NotNull Context context) {
            return context.getPackageManager().resolveActivity(new Intent("com.google.android.gms.provider.action.PICK_IMAGES"), 1114112);
        }

        public final ResolveInfo b(@NotNull Context context) {
            return context.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112);
        }

        public final String c(@NotNull C0118e eVar) {
            if (eVar instanceof c) {
                return "image/*";
            }
            if (eVar instanceof d) {
                return ((d) eVar).a();
            }
            if (eVar instanceof b) {
                return null;
            }
            throw new r();
        }

        public final boolean d(@NotNull Context context) {
            return a(context) != null;
        }

        public final boolean e(@NotNull Context context) {
            return b(context) != null;
        }

        @SuppressLint({"ClassVerificationFailure", "NewApi"})
        public final boolean f() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 < 33 && (i10 < 30 || SdkExtensions.getExtensionVersion(30) < 2)) {
                return false;
            }
            return true;
        }
    }

    public static final class b implements C0118e {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final b f7747a = new b();

        private b() {
        }
    }

    public static final class c implements C0118e {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final c f7748a = new c();

        private c() {
        }
    }

    public static final class d implements C0118e {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f7749a;

        @NotNull
        public final String a() {
            return this.f7749a;
        }
    }

    /* renamed from: b0.e$e  reason: collision with other inner class name */
    public interface C0118e {
    }

    @NotNull
    /* renamed from: a */
    public Intent createIntent(@NotNull Context context, @NotNull f fVar) {
        Intent intent;
        a aVar = f7746d;
        if (aVar.f()) {
            Intent intent2 = new Intent("android.provider.action.PICK_IMAGES");
            intent2.setType(aVar.c(fVar.a()));
            return intent2;
        }
        if (aVar.e(context)) {
            ResolveInfo b10 = aVar.b(context);
            if (b10 != null) {
                ActivityInfo activityInfo = b10.activityInfo;
                intent = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
                intent.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
                intent.setType(aVar.c(fVar.a()));
            } else {
                throw new IllegalStateException("Required value was null.".toString());
            }
        } else if (aVar.d(context)) {
            ResolveInfo a10 = aVar.a(context);
            if (a10 != null) {
                ActivityInfo activityInfo2 = a10.activityInfo;
                intent = new Intent("com.google.android.gms.provider.action.PICK_IMAGES");
                intent.setClassName(activityInfo2.applicationInfo.packageName, activityInfo2.name);
                intent.setType(aVar.c(fVar.a()));
            } else {
                throw new IllegalStateException("Required value was null.".toString());
            }
        } else {
            Intent intent3 = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent3.setType(aVar.c(fVar.a()));
            if (intent3.getType() != null) {
                return intent3;
            }
            intent3.setType("*/*");
            intent3.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
            return intent3;
        }
        return intent;
    }

    /* renamed from: b */
    public final a.C0117a<Uri> getSynchronousResult(@NotNull Context context, @NotNull f fVar) {
        return null;
    }

    /* renamed from: c */
    public final Uri parseResult(int i10, Intent intent) {
        if (!(i10 == -1)) {
            intent = null;
        }
        if (intent == null) {
            return null;
        }
        Uri data = intent.getData();
        if (data == null) {
            data = (Uri) z.j0(b.f7745d.a(intent));
        }
        return data;
    }
}
