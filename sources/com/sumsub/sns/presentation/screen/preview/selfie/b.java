package com.sumsub.sns.presentation.screen.preview.selfie;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.MediaController;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.x0;
import androidx.lifecycle.a1;
import androidx.lifecycle.b1;
import androidx.lifecycle.x0;
import com.sumsub.internal.R$id;
import com.sumsub.internal.R$layout;
import com.sumsub.sns.camera.video.presentation.a;
import com.sumsub.sns.core.analytics.Control;
import com.sumsub.sns.core.common.LifecycleAwareFindView;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.common.w;
import com.sumsub.sns.core.data.model.Document;
import com.sumsub.sns.core.presentation.base.SNSViewModel;
import com.sumsub.sns.presentation.screen.preview.selfie.c;
import hi.e;
import hi.f;
import hi.g;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 >2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b=\u0010\u001dJ\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\tH\u0014J\u0012\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u001a\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0014J\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0014J\b\u0010\u0018\u001a\u00020\u0006H\u0016R!\u0010\u001e\u001a\u00020\u00038TX\u0002¢\u0006\u0012\n\u0004\b\u0007\u0010\u0019\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010$\u001a\u0004\u0018\u00010\u001f8BX\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010(\u001a\u0004\u0018\u00010%8BX\u0002¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b&\u0010'R\u001d\u0010,\u001a\u0004\u0018\u00010)8BX\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b*\u0010+R\u001d\u0010.\u001a\u0004\u0018\u00010)8BX\u0002¢\u0006\f\n\u0004\b-\u0010!\u001a\u0004\b-\u0010+R\u001d\u00101\u001a\u0004\u0018\u00010/8BX\u0002¢\u0006\f\n\u0004\b*\u0010!\u001a\u0004\b\u0007\u00100R\u001d\u00102\u001a\u0004\u0018\u00010/8BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010!\u001a\u0004\b \u00100R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00108\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\b\u00107R\u0014\u0010<\u001a\u0002098\u0002X\u0004¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006?"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/selfie/b;", "Lcom/sumsub/sns/presentation/screen/preview/a;", "Lcom/sumsub/sns/presentation/screen/preview/selfie/c$d;", "Lcom/sumsub/sns/presentation/screen/preview/selfie/c;", "Ljava/io/File;", "file", "", "a", "i", "", "getLayoutId", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/View;", "view", "onViewCreated", "state", "Lcom/sumsub/sns/core/presentation/base/SNSViewModel$SNSViewModelEvent;", "event", "handleEvent", "", "hideLogo", "updatePoweredByVisibility", "onStop", "Lsk/m;", "g", "()Lcom/sumsub/sns/presentation/screen/preview/selfie/c;", "getViewModel$annotations", "()V", "viewModel", "Landroidx/constraintlayout/widget/Group;", "b", "Lcom/sumsub/sns/core/common/LifecycleAwareFindView;", "c", "()Landroidx/constraintlayout/widget/Group;", "gContent", "Landroid/widget/VideoView;", "d", "()Landroid/widget/VideoView;", "playerView", "Landroid/widget/TextView;", "f", "()Landroid/widget/TextView;", "tvTitle", "e", "tvSubtitle", "Landroid/widget/Button;", "()Landroid/widget/Button;", "btnReadableVideo", "btnTakeAnotherVideo", "Landroid/widget/MediaController;", "h", "Landroid/widget/MediaController;", "mediaController", "Ljava/io/File;", "videoFile", "Ljava/lang/Runnable;", "j", "Ljava/lang/Runnable;", "showControlsCallback", "<init>", "k", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class b extends com.sumsub.sns.presentation.screen.preview.a<c.d, c> {
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final a f35922k = new a((DefaultConstructorMarker) null);

    /* renamed from: l  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f35923l = {n0.j(new e0(b.class, "gContent", "getGContent()Landroidx/constraintlayout/widget/Group;", 0)), n0.j(new e0(b.class, "playerView", "getPlayerView()Landroid/widget/VideoView;", 0)), n0.j(new e0(b.class, "tvTitle", "getTvTitle()Landroid/widget/TextView;", 0)), n0.j(new e0(b.class, "tvSubtitle", "getTvSubtitle()Landroid/widget/TextView;", 0)), n0.j(new e0(b.class, "btnReadableVideo", "getBtnReadableVideo()Landroid/widget/Button;", 0)), n0.j(new e0(b.class, "btnTakeAnotherVideo", "getBtnTakeAnotherVideo()Landroid/widget/Button;", 0))};
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final m f35924a = x0.c(this, n0.b(c.class), new c(new C0630b(this)), new x0.a(this), new d(this));
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final LifecycleAwareFindView f35925b = w.a(this, R$id.sns_content);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final LifecycleAwareFindView f35926c = w.a(this, R$id.sns_player);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final LifecycleAwareFindView f35927d = w.a(this, R$id.sns_title);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final LifecycleAwareFindView f35928e = w.a(this, R$id.sns_subtitle);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final LifecycleAwareFindView f35929f = w.a(this, R$id.sns_primary_button);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final LifecycleAwareFindView f35930g = w.a(this, R$id.sns_secondary_button);

    /* renamed from: h  reason: collision with root package name */
    private MediaController f35931h;

    /* renamed from: i  reason: collision with root package name */
    private File f35932i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final Runnable f35933j = new hi.a(this);

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\r\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/sumsub/sns/presentation/screen/preview/selfie/b$a;", "", "Lcom/sumsub/sns/core/data/model/Document;", "document", "Landroidx/fragment/app/Fragment;", "a", "", "ARGS_DOCUMENT", "Ljava/lang/String;", "", "MEDIA_CONTROLLER_DELAY", "I", "REQUEST_VIDEO_SELFIE", "TAG", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Fragment a(@NotNull Document document) {
            b bVar = new b();
            Bundle bundle = new Bundle();
            bundle.putParcelable("ARGS_DOCUMENT", document);
            bVar.setArguments(bundle);
            return bVar;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/fragment/app/Fragment;", "a", "()Landroidx/fragment/app/Fragment;"}, k = 3, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.presentation.screen.preview.selfie.b$b  reason: collision with other inner class name */
    public static final class C0630b extends t implements Function0<Fragment> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f35934a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0630b(Fragment fragment) {
            super(0);
            this.f35934a = fragment;
        }

        @NotNull
        /* renamed from: a */
        public final Fragment invoke() {
            return this.f35934a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/u0;", "VM", "Landroidx/lifecycle/a1;", "a", "()Landroidx/lifecycle/a1;"}, k = 3, mv = {1, 7, 1})
    public static final class c extends t implements Function0<a1> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Function0 f35935a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(Function0 function0) {
            super(0);
            this.f35935a = function0;
        }

        @NotNull
        /* renamed from: a */
        public final a1 invoke() {
            return ((b1) this.f35935a.invoke()).getViewModelStore();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/lifecycle/x0$b;", "a", "()Landroidx/lifecycle/x0$b;"}, k = 3, mv = {1, 7, 1})
    static final class d extends t implements Function0<x0.b> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b f35936a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(b bVar) {
            super(0);
            this.f35936a = bVar;
        }

        @NotNull
        /* renamed from: a */
        public final x0.b invoke() {
            Bundle arguments = this.f35936a.getArguments();
            Document document = arguments != null ? (Document) arguments.getParcelable("ARGS_DOCUMENT") : null;
            b bVar = this.f35936a;
            return new d(document, bVar, bVar.getServiceLocator(), this.f35936a.getArguments());
        }
    }

    private final Button b() {
        return (Button) this.f35930g.a(this, f35923l[5]);
    }

    private final Group c() {
        return (Group) this.f35925b.a(this, f35923l[0]);
    }

    private final VideoView d() {
        return (VideoView) this.f35926c.a(this, f35923l[1]);
    }

    private final TextView e() {
        return (TextView) this.f35928e.a(this, f35923l[3]);
    }

    private final TextView f() {
        return (TextView) this.f35927d.a(this, f35923l[2]);
    }

    private final void i() {
        VideoView d10 = d();
        if (d10 != null) {
            if (d10.isPlaying() || this.f35932i != null) {
                a.a("SumSubPreviewSelfie", "stopPlayback", (Throwable) null, 4, (Object) null);
                this.f35932i = null;
                d10.stopPlayback();
            }
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: g */
    public c getViewModel() {
        return (c) this.f35924a.getValue();
    }

    /* access modifiers changed from: protected */
    public int getLayoutId() {
        return R$layout.sns_fragment_preview_selfie;
    }

    /* access modifiers changed from: protected */
    public void handleEvent(@NotNull SNSViewModel.SNSViewModelEvent sNSViewModelEvent) {
        a.a("SumSubPreviewSelfie", "handleEvent: " + sNSViewModelEvent, (Throwable) null, 4, (Object) null);
        super.handleEvent(sNSViewModelEvent);
        if (sNSViewModelEvent instanceof c.b) {
            a.C0531a aVar = com.sumsub.sns.camera.video.presentation.a.f33280o;
            c.b bVar = (c.b) sNSViewModelEvent;
            String c10 = bVar.b().c();
            String d10 = bVar.b().d();
            if (d10 == null) {
                d10 = "";
            }
            navigateTo(aVar.a(c10, d10).forResult("video_selfie"), com.sumsub.log.c.a(aVar));
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requireActivity().getSupportFragmentManager().C1("video_selfie", this, new g(this));
    }

    public void onStop() {
        a.a("SumSubPreviewSelfie", "onStop", (Throwable) null, 4, (Object) null);
        i();
        VideoView d10 = d();
        if (d10 != null) {
            d10.removeCallbacks(this.f35933j);
        }
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Button a10 = a();
        if (a10 != null) {
            a10.setOnClickListener(new hi.b(this));
        }
        Button b10 = b();
        if (b10 != null) {
            b10.setOnClickListener(new hi.c(this));
        }
        VideoView d10 = d();
        if (d10 != null) {
            MediaController mediaController = new MediaController(requireContext());
            this.f35931h = mediaController;
            d10.setMediaController(mediaController);
            d10.setOnCompletionListener(new hi.d());
            d10.setOnPreparedListener(new e());
            d10.setOnErrorListener(new f());
            d10.post(this.f35933j);
        }
    }

    /* access modifiers changed from: protected */
    public void updatePoweredByVisibility(boolean z10) {
        View findViewById = requireView().findViewById(R$id.sns_powered);
        if (findViewById != null) {
            h.a(findViewById, z10);
        }
    }

    private final Button a() {
        return (Button) this.f35929f.a(this, f35923l[4]);
    }

    /* access modifiers changed from: private */
    public static final void b(b bVar) {
        MediaController mediaController = bVar.f35931h;
        if (mediaController != null) {
            mediaController.show(2000);
        }
    }

    /* access modifiers changed from: private */
    public static final void a(b bVar, String str, Bundle bundle) {
        String string = bundle.getString("EXTRA_FILE");
        bVar.getViewModel().a(string == null || string.length() == 0 ? null : new File(string), bundle.getString("EXTRA_PHRASE"));
    }

    /* access modifiers changed from: private */
    public static final void b(b bVar, View view) {
        com.sumsub.sns.core.analytics.c.a(bVar.getAnalyticsDelegate(), bVar.getScreen(), Control.RetakeButton, (Map) null, 4, (Object) null);
        bVar.i();
        bVar.getViewModel().h();
    }

    /* access modifiers changed from: private */
    public static final void b(MediaPlayer mediaPlayer) {
        a.a("SumSubPreviewSelfie", "player prepared: " + mediaPlayer, (Throwable) null, 4, (Object) null);
        mediaPlayer.setLooping(true);
    }

    /* access modifiers changed from: private */
    public static final void a(b bVar, View view) {
        com.sumsub.sns.core.analytics.c.a(bVar.getAnalyticsDelegate(), bVar.getScreen(), Control.AcceptButton, (Map) null, 4, (Object) null);
        bVar.i();
        bVar.getViewModel().a(0);
    }

    /* access modifiers changed from: private */
    public static final void a(MediaPlayer mediaPlayer) {
        a.a("SumSubPreviewSelfie", "playback completed: " + mediaPlayer, (Throwable) null, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final boolean a(MediaPlayer mediaPlayer, int i10, int i11) {
        a.a("SumSubPreviewSelfie", "player error: " + mediaPlayer + ", what=" + i10 + ", extra=" + i11, (Throwable) null, 4, (Object) null);
        return true;
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void handleState(@NotNull c.d dVar, Bundle bundle) {
        a.a("SumSubPreviewSelfie", "handleState: " + dVar, (Throwable) null, 4, (Object) null);
        TextView f10 = f();
        if (f10 != null) {
            h.a(f10, dVar.k());
        }
        TextView e10 = e();
        if (e10 != null) {
            h.a(e10, dVar.j());
        }
        Button a10 = a();
        if (a10 != null) {
            h.a((TextView) a10, dVar.h());
        }
        Button b10 = b();
        if (b10 != null) {
            h.a((TextView) b10, dVar.g());
        }
        Group c10 = c();
        if (c10 != null) {
            c10.setVisibility(dVar.i() ? 0 : 8);
        }
        updatePoweredByVisibility(getViewModel().shouldHideLogo());
        if (!dVar.i() || dVar.l() == null) {
            i();
        }
        a(dVar.l());
    }

    private final void a(File file) {
        if (file != null) {
            i();
        }
        if (!Intrinsics.a(this.f35932i, file) && file != null) {
            this.f35932i = file;
            VideoView d10 = d();
            if (d10 != null) {
                d10.setVideoPath(file.getAbsolutePath());
                d10.requestFocus();
            }
        }
    }
}
