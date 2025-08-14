package com.sumsub.sns.core.android;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.c;
import androidx.lifecycle.g;
import androidx.lifecycle.v;
import b0.d;
import com.sumsub.sns.core.analytics.Screen;
import com.sumsub.sns.core.analytics.f;
import com.sumsub.sns.core.analytics.h;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 .2\u00020\u0001:\u0002\u000e\u0012Bq\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\f\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0015\u0012\u001e\b\u0002\u0010\u001c\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0019\u0012$\b\u0002\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001d\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0019¢\u0006\u0004\b,\u0010-J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016J\u000e\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u000e\u0010\u0017R*\u0010\u001c\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001bR0\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001d\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR$\u0010!\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0015\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010 R$\u0010#\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u0015\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0013\u001a\u0004\b\u0012\u0010%\"\u0004\b\u0007\u0010&R\"\u0010+\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030(0'8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006/"}, d2 = {"Lcom/sumsub/sns/core/android/PickerLifecycleObserver;", "Landroidx/lifecycle/g;", "", "e", "d", "f", "", "c", "Landroidx/lifecycle/v;", "owner", "onCreate", "onDestroy", "", "requestId", "a", "Landroidx/activity/result/ActivityResultRegistry;", "Landroidx/activity/result/ActivityResultRegistry;", "registry", "b", "Ljava/lang/String;", "id", "", "[Ljava/lang/String;", "()[Ljava/lang/String;", "mimeTypes", "Lkotlin/Function2;", "Landroid/net/Uri;", "Lkotlin/jvm/functions/Function2;", "singlePickCallback", "", "multiplePickCallback", "Landroidx/activity/result/c;", "Landroidx/activity/result/c;", "getSingleContent", "g", "getMultipleContent", "h", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "", "Lcom/sumsub/sns/core/android/PickerLifecycleObserver$b;", "i", "Ljava/util/List;", "requestBuilders", "<init>", "(Landroidx/activity/result/ActivityResultRegistry;Ljava/lang/String;[Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "j", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class PickerLifecycleObserver implements g {
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final a f33389j = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final ActivityResultRegistry f33390a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f33391b;

    /* renamed from: c  reason: collision with root package name */
    private final String[] f33392c;

    /* renamed from: d  reason: collision with root package name */
    private final Function2<String, Uri, Unit> f33393d;

    /* renamed from: e  reason: collision with root package name */
    private final Function2<String, List<? extends Uri>, Unit> f33394e;

    /* renamed from: f  reason: collision with root package name */
    private c<String[]> f33395f;

    /* renamed from: g  reason: collision with root package name */
    private c<String[]> f33396g;

    /* renamed from: h  reason: collision with root package name */
    private String f33397h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final List<b<?, ?>> f33398i;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/sumsub/sns/core/android/PickerLifecycleObserver$a;", "", "", "MULTIPLE_PICKER_KEY", "Ljava/lang/String;", "SINGLE_PICKER_KEY", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003J\u0014\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0002J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H\u0002J\u0016\u0010\u0007\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\r\u001a\u00020\fR\u0017\u0010\u0011\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R#\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R+\u0010\u001e\u001a\u0016\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00028\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR#\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\f0\u00128\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u001e\u0010\"\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010!¨\u0006#"}, d2 = {"Lcom/sumsub/sns/core/android/PickerLifecycleObserver$b;", "I", "O", "", "Lb0/a;", "b", "Landroidx/activity/result/b;", "a", "Landroidx/activity/result/ActivityResultRegistry;", "registry", "", "uniqueId", "", "g", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "requestId", "Lkotlin/Function1;", "Landroid/content/Intent;", "Lkotlin/jvm/functions/Function1;", "d", "()Lkotlin/jvm/functions/Function1;", "intentBuilder", "Lkotlin/Function2;", "", "c", "Lkotlin/jvm/functions/Function2;", "f", "()Lkotlin/jvm/functions/Function2;", "resultParser", "callback", "Landroidx/activity/result/c;", "Landroidx/activity/result/c;", "requestLauncher", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class b<I, O> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f33399a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final Function1<I, Intent> f33400b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final Function2<Integer, Intent, O> f33401c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final Function1<O, Unit> f33402d;

        /* renamed from: e  reason: collision with root package name */
        private c<I> f33403e;

        @Metadata(bv = {}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00028\u00012\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/sumsub/sns/core/android/PickerLifecycleObserver$b$b", "Lb0/a;", "Landroid/content/Context;", "context", "input", "Landroid/content/Intent;", "createIntent", "(Landroid/content/Context;Ljava/lang/Object;)Landroid/content/Intent;", "", "resultCode", "intent", "parseResult", "(ILandroid/content/Intent;)Ljava/lang/Object;", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.sns.core.android.PickerLifecycleObserver$b$b  reason: collision with other inner class name */
        public static final class C0537b extends b0.a<I, O> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ b<I, O> f33404a;

            C0537b(b<I, O> bVar) {
                this.f33404a = bVar;
            }

            @NotNull
            public Intent createIntent(@NotNull Context context, I i10) {
                return this.f33404a.d().invoke(i10);
            }

            public O parseResult(int i10, Intent intent) {
                return this.f33404a.f().invoke(Integer.valueOf(i10), intent);
            }
        }

        private final androidx.activity.result.b<O> a() {
            return new dh.c(this);
        }

        private final b0.a<I, O> b() {
            return new C0537b(this);
        }

        @NotNull
        public final Function1<I, Intent> d() {
            return this.f33400b;
        }

        @NotNull
        public final Function2<Integer, Intent, O> f() {
            return this.f33401c;
        }

        public final void g() {
            c<I> cVar = this.f33403e;
            if (cVar != null) {
                cVar.c();
            }
            this.f33403e = null;
        }

        /* access modifiers changed from: private */
        public static final void a(b bVar, Object obj) {
            com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
            String a10 = com.sumsub.log.c.a(bVar);
            wg.a.d(aVar, a10, "PickerLifecycleObserver.callback: " + bVar.f33399a, (Throwable) null, 4, (Object) null);
            bVar.f33402d.invoke(obj);
        }

        public final void a(@NotNull ActivityResultRegistry activityResultRegistry, @NotNull String str) {
            this.f33403e = activityResultRegistry.j(this.f33399a + '_' + str, b(), a());
        }
    }

    public PickerLifecycleObserver(@NotNull ActivityResultRegistry activityResultRegistry, @NotNull String str, String[] strArr, Function2<? super String, ? super Uri, Unit> function2, Function2<? super String, ? super List<? extends Uri>, Unit> function22) {
        this.f33390a = activityResultRegistry;
        this.f33391b = str;
        this.f33392c = strArr;
        this.f33393d = function2;
        this.f33394e = function22;
        this.f33398i = new ArrayList();
    }

    private final void d() {
        Screen screen;
        h a10 = f.a(0, 1, (Object) null);
        if (c()) {
            screen = Screen.SystemImagePicker;
        } else {
            screen = Screen.SystemDocumentPicker;
        }
        ch.a.a(a10.a(screen).b().f().g(), false, 1, (Object) null);
    }

    private final void e() {
        Screen screen;
        h a10 = f.a(0, 1, (Object) null);
        if (c()) {
            screen = Screen.SystemImagePicker;
        } else {
            screen = Screen.SystemDocumentPicker;
        }
        ch.a.a(a10.a(screen).b().n().g(), false, 1, (Object) null);
    }

    private final void f() {
        Screen screen;
        h a10 = f.a(0, 1, (Object) null);
        if (c()) {
            screen = Screen.SystemImagePicker;
        } else {
            screen = Screen.SystemDocumentPicker;
        }
        ch.a.a(a10.a(screen).b().d().g(), false, 1, (Object) null);
    }

    public final String[] a() {
        return this.f33392c;
    }

    public final String b() {
        return this.f33397h;
    }

    public final void c(String str) {
        this.f33397h = str;
    }

    public void onCreate(@NotNull v vVar) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        String a10 = com.sumsub.log.c.a(this);
        wg.a.d(aVar, a10, "PickerLifecycleObserver.onCreate: requestId=" + this.f33397h, (Throwable) null, 4, (Object) null);
        ActivityResultRegistry activityResultRegistry = this.f33390a;
        this.f33395f = activityResultRegistry.j("singlePicker_" + this.f33391b, new b0.c(), new dh.a(this));
        ActivityResultRegistry activityResultRegistry2 = this.f33390a;
        this.f33396g = activityResultRegistry2.j("multiplePicker_" + this.f33391b, new d(), new dh.b(this));
        for (b a11 : this.f33398i) {
            a11.a(this.f33390a, this.f33391b);
        }
    }

    public void onDestroy(@NotNull v vVar) {
        androidx.lifecycle.f.b(this, vVar);
        c<String[]> cVar = this.f33395f;
        if (cVar != null) {
            cVar.c();
        }
        c<String[]> cVar2 = this.f33396g;
        if (cVar2 != null) {
            cVar2.c();
        }
        for (b g10 : this.f33398i) {
            g10.g();
        }
    }

    public /* synthetic */ void onPause(v vVar) {
        androidx.lifecycle.f.c(this, vVar);
    }

    public /* synthetic */ void onResume(v vVar) {
        androidx.lifecycle.f.d(this, vVar);
    }

    public /* synthetic */ void onStart(v vVar) {
        androidx.lifecycle.f.e(this, vVar);
    }

    public /* synthetic */ void onStop(v vVar) {
        androidx.lifecycle.f.f(this, vVar);
    }

    /* access modifiers changed from: private */
    public static final void a(PickerLifecycleObserver pickerLifecycleObserver, Uri uri) {
        if (uri == null) {
            pickerLifecycleObserver.d();
        } else {
            pickerLifecycleObserver.e();
        }
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        String a10 = com.sumsub.log.c.a(pickerLifecycleObserver);
        wg.a.d(aVar, a10, "PickerLifecycleObserver.getSingleContent.callback requestId=" + pickerLifecycleObserver.f33397h, (Throwable) null, 4, (Object) null);
        String str = pickerLifecycleObserver.f33397h;
        if (str != null) {
            Function2<String, Uri, Unit> function2 = pickerLifecycleObserver.f33393d;
            if (function2 != null) {
                function2.invoke(str, uri);
            }
            pickerLifecycleObserver.f33397h = null;
        }
    }

    private final boolean c() {
        String[] strArr = this.f33392c;
        if (strArr == null) {
            return false;
        }
        for (String W : strArr) {
            if (!s.W(W, "image", false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PickerLifecycleObserver(ActivityResultRegistry activityResultRegistry, String str, String[] strArr, Function2 function2, Function2 function22, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(activityResultRegistry, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? null : strArr, (i10 & 8) != 0 ? null : function2, (i10 & 16) != 0 ? null : function22);
    }

    /* access modifiers changed from: private */
    public static final void a(PickerLifecycleObserver pickerLifecycleObserver, List list) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        String a10 = com.sumsub.log.c.a(pickerLifecycleObserver);
        wg.a.d(aVar, a10, "PickerLifecycleObserver.getMultipleContent.callback requestId=" + pickerLifecycleObserver.f33397h, (Throwable) null, 4, (Object) null);
        if (list == null) {
            pickerLifecycleObserver.d();
        } else {
            pickerLifecycleObserver.e();
        }
        String str = pickerLifecycleObserver.f33397h;
        if (str != null) {
            Function2<String, List<? extends Uri>, Unit> function2 = pickerLifecycleObserver.f33394e;
            if (function2 != null) {
                function2.invoke(str, list);
            }
            pickerLifecycleObserver.f33397h = null;
        }
    }

    public final void a(@NotNull String str) {
        com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
        String a10 = com.sumsub.log.c.a(this);
        wg.a.d(aVar, a10, "PickerLifecycleObserver.selectFile: " + str, (Throwable) null, 4, (Object) null);
        f();
        this.f33397h = str;
        c<String[]> cVar = this.f33395f;
        if (cVar != null) {
            cVar.a(this.f33392c);
        }
    }
}
