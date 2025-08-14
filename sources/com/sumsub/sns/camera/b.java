package com.sumsub.sns.camera;

import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.v;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.sumsub.internal.R$string;
import com.sumsub.sns.camera.c;
import com.sumsub.sns.core.android.PickerLifecycleObserver;
import com.sumsub.sns.core.common.b0;
import com.sumsub.sns.core.common.g;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.common.i;
import com.sumsub.sns.core.common.k;
import com.sumsub.sns.core.common.x;
import com.sumsub.sns.core.data.listener.SNSIconHandler;
import com.sumsub.sns.core.presentation.helper.ThemeHelper;
import com.sumsub.sns.core.theme.SNSColorElement;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.u;
import zg.e;

@Metadata(bv = {}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\r\b&\u0018\u0000 +*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\tB\u0007¢\u0006\u0004\b)\u0010*J\u001c\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0002J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010\f\u001a\u00020\bH\u0002J\b\u0010\r\u001a\u00020\bH\u0002J\u001a\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0010H\u0016R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010\"\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u001f\u0018\u00010\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\u00058BX\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0016\u0010(\u001a\u0004\u0018\u00010\u000e8$X¤\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006,"}, d2 = {"Lcom/sumsub/sns/camera/b;", "Lcom/sumsub/sns/camera/c;", "VM", "Lcom/sumsub/sns/camera/a;", "", "", "", "grantResults", "", "a", "Landroid/net/Uri;", "uri", "s", "t", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "onDestroy", "outState", "onSaveInstanceState", "Lcom/sumsub/sns/core/android/PickerLifecycleObserver;", "k", "Lcom/sumsub/sns/core/android/PickerLifecycleObserver;", "pickerLifecycleObserver", "Landroidx/appcompat/app/c;", "l", "Landroidx/appcompat/app/c;", "lackOfPermissionsDialog", "Landroidx/activity/result/c;", "", "m", "Landroidx/activity/result/c;", "permissionLauncher", "q", "()Ljava/lang/String;", "pickerMimeType", "r", "()Landroid/view/View;", "takeGalleryView", "<init>", "()V", "n", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public abstract class b<VM extends c> extends a<VM> {
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final a f33041n = new a((DefaultConstructorMarker) null);

    /* renamed from: k  reason: collision with root package name */
    private PickerLifecycleObserver f33042k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public androidx.appcompat.app.c f33043l;

    /* renamed from: m  reason: collision with root package name */
    private androidx.activity.result.c<String[]> f33044m;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/sumsub/sns/camera/b$a;", "", "", "EXTRA_GALLERY_AVAILABLE", "Ljava/lang/String;", "LAST_PICKER_REQUEST_ID", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/sumsub/sns/camera/c;", "VM", "", "a", "()V"}, k = 3, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.camera.b$b  reason: collision with other inner class name */
    static final class C0517b extends t implements Function0<Unit> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b<VM> f33045a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0517b(b<VM> bVar) {
            super(0);
            this.f33045a = bVar;
        }

        public final void a() {
            this.f33045a.t();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/sumsub/sns/camera/c;", "VM", "", "id", "Landroid/net/Uri;", "uri", "", "a", "(Ljava/lang/String;Landroid/net/Uri;)V"}, k = 3, mv = {1, 7, 1})
    static final class c extends t implements Function2<String, Uri, Unit> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b<VM> f33046a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(b<VM> bVar) {
            super(2);
            this.f33046a = bVar;
        }

        public final void a(@NotNull String str, Uri uri) {
            this.f33046a.a(uri);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((String) obj, (Uri) obj2);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H@"}, d2 = {"Lcom/sumsub/sns/camera/c;", "VM", "Lcom/sumsub/sns/camera/c$a;", "it", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.camera.SNSCameraPhotoFragment$onViewCreated$4", f = "SNSCameraPhotoFragment.kt", l = {}, m = "invokeSuspend")
    static final class d extends l implements Function2<c.a, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33047a;

        /* renamed from: b  reason: collision with root package name */
        /* synthetic */ Object f33048b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ b<VM> f33049c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(b<VM> bVar, kotlin.coroutines.d<? super d> dVar) {
            super(2, dVar);
            this.f33049c = bVar;
        }

        /* access modifiers changed from: private */
        public static final void a(b bVar, DialogInterface dialogInterface, int i10) {
            h.a((Activity) bVar.requireActivity());
        }

        /* renamed from: a */
        public final Object invoke(@NotNull c.a aVar, kotlin.coroutines.d<? super Unit> dVar) {
            return ((d) create(aVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            d dVar2 = new d(this.f33049c, dVar);
            dVar2.f33048b = obj;
            return dVar2;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f33047a == 0) {
                u.b(obj);
                c.a aVar = (c.a) this.f33048b;
                this.f33049c.f33043l = new MaterialAlertDialogBuilder(this.f33049c.requireContext()).setMessage(aVar.f()).setPositiveButton(aVar.e(), (DialogInterface.OnClickListener) null).setNeutralButton(aVar.d(), (DialogInterface.OnClickListener) new e(this.f33049c)).create();
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final String q() {
        return getResources().getString(R$string.sns_gallery_type);
    }

    private final void s() {
        PickerLifecycleObserver pickerLifecycleObserver = this.f33042k;
        if (pickerLifecycleObserver != null) {
            pickerLifecycleObserver.a(String.valueOf(System.currentTimeMillis()));
        }
    }

    /* access modifiers changed from: private */
    public final void t() {
        int i10 = Build.VERSION.SDK_INT;
        if ((i10 < 33 && i.a(requireContext(), "android.permission.READ_EXTERNAL_STORAGE")) || (i10 >= 33 && i.a(requireContext(), "android.permission.READ_MEDIA_IMAGES"))) {
            s();
        } else if (i10 < 33) {
            androidx.activity.result.c<String[]> cVar = this.f33044m;
            if (cVar != null) {
                cVar.a(new String[]{"android.permission.READ_EXTERNAL_STORAGE"});
            }
        } else {
            androidx.activity.result.c<String[]> cVar2 = this.f33044m;
            if (cVar2 != null) {
                cVar2.a(new String[]{"android.permission.READ_MEDIA_IMAGES"});
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
        androidx.appcompat.app.c cVar = this.f33043l;
        if (cVar != null) {
            cVar.dismiss();
        }
        this.f33043l = null;
    }

    public void onSaveInstanceState(@NotNull Bundle bundle) {
        String b10;
        PickerLifecycleObserver pickerLifecycleObserver = this.f33042k;
        if (!(pickerLifecycleObserver == null || (b10 = pickerLifecycleObserver.b()) == null)) {
            bundle.putString("last_picker_request_id", b10);
        }
        super.onSaveInstanceState(bundle);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        boolean z10;
        String string;
        ImageView imageView;
        Integer color;
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        int i10 = 0;
        if (arguments != null) {
            z10 = arguments.getBoolean("EXTRA_GALLERY_AVAILABLE", false);
        } else {
            z10 = false;
        }
        View r10 = r();
        if (r10 != null) {
            if (!z10) {
                i10 = 8;
            }
            r10.setVisibility(i10);
            Drawable onResolveIcon = b0.f33428a.getIconHandler().onResolveIcon(requireContext(), SNSIconHandler.SNSCommonIcons.GALLERY.getImageName());
            ThemeHelper themeHelper = ThemeHelper.INSTANCE;
            SNSColorElement sNSColorElement = SNSColorElement.CAMERA_CONTENT;
            com.sumsub.sns.core.theme.d customTheme = themeHelper.getCustomTheme();
            if (!(customTheme == null || (color = themeHelper.getColor(customTheme, sNSColorElement, themeHelper.isDarkTheme(r10))) == null)) {
                int intValue = color.intValue();
                if (onResolveIcon != null) {
                    onResolveIcon.setColorFilter(new PorterDuffColorFilter(intValue, PorterDuff.Mode.SRC_IN));
                }
            }
            if (r10 instanceof ImageView) {
                imageView = (ImageView) r10;
            } else {
                imageView = null;
            }
            if (imageView != null) {
                imageView.setImageDrawable(onResolveIcon);
            }
            k.a(r10, (Function0<Unit>) new C0517b(this));
        }
        PickerLifecycleObserver pickerLifecycleObserver = new PickerLifecycleObserver(requireActivity().getActivityResultRegistry(), (String) null, g.a(q()), new c(this), (Function2) null, 18, (DefaultConstructorMarker) null);
        if (!(bundle == null || (string = bundle.getString("last_picker_request_id")) == null)) {
            pickerLifecycleObserver.c(string);
        }
        getLifecycle().a(pickerLifecycleObserver);
        this.f33042k = pickerLifecycleObserver;
        x.b(((c) getViewModel()).j(), (v) this, new d(this, (kotlin.coroutines.d<? super d>) null));
        this.f33044m = registerForActivityResult(new b0.f(), new e(this));
    }

    /* access modifiers changed from: protected */
    public abstract View r();

    /* access modifiers changed from: private */
    public static final void a(b bVar, Map map) {
        bVar.a((Map<String, Boolean>) map);
    }

    private final void a(Map<String, Boolean> map) {
        androidx.appcompat.app.c cVar;
        Boolean bool = map.get("android.permission.READ_EXTERNAL_STORAGE");
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.a(bool, bool2) || Intrinsics.a(map.get("android.permission.READ_MEDIA_IMAGES"), bool2)) {
            s();
            return;
        }
        Boolean bool3 = map.get("android.permission.READ_EXTERNAL_STORAGE");
        Boolean bool4 = Boolean.FALSE;
        if ((Intrinsics.a(bool3, bool4) || Intrinsics.a(map.get("android.permission.READ_MEDIA_IMAGES"), bool4)) && (cVar = this.f33043l) != null) {
            cVar.show();
        }
    }

    /* access modifiers changed from: private */
    public final void a(Uri uri) {
        if (uri != null) {
            try {
                ((c) getViewModel()).a(requireContext().getApplicationContext(), q(), uri);
            } catch (Exception e10) {
                com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                String a10 = com.sumsub.log.c.a(this);
                String message = e10.getMessage();
                if (message == null) {
                    message = "";
                }
                aVar.e(a10, message, e10);
            }
        }
    }
}
