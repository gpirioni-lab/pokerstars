package com.plaid.link;

import aj.d;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.w;
import com.plaid.internal.ac;
import com.plaid.internal.bc;
import com.plaid.internal.gc;
import com.plaid.internal.h9;
import com.plaid.internal.k3;
import com.plaid.internal.l4;
import com.plaid.internal.rb;
import com.plaid.internal.sb;
import com.plaid.internal.wb;
import com.plaid.internal.wc;
import com.plaid.internal.x7;
import com.plaid.internal.xd;
import com.plaid.link.configuration.LinkPublicKeyConfiguration;
import com.plaid.link.configuration.LinkTokenConfiguration;
import com.plaid.link.configuration.PlaidEnvironment;
import com.plaid.link.event.LinkEvent;
import com.plaid.link.exception.LinkException;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import ln.c1;
import ln.i;
import ln.o0;
import ln.r1;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.r;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bP\u0010GJ \u0010\u0007\u001a\u00020\u00042\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005H\u0007J\b\u0010\b\u001a\u00020\u0004H\u0007J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J&\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016H\u0002J\u0018\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\u0010\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J\u0018\u0010!\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u001b\u0010\"\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H@ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J#\u0010'\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002j\u0004\u0018\u0001`\u0005H\u0000¢\u0006\u0004\b%\u0010&J\u0017\u0010+\u001a\u00020(2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b)\u0010*J\u001f\u00100\u001a\u00020\u00142\u0006\u0010-\u001a\u00020,2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020\u00142\u0006\u00102\u001a\u0002012\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b.\u00103J'\u0010:\u001a\u00020\u00042\u0006\u0010-\u001a\u00020,2\u0006\u00105\u001a\u0002042\u0006\u00107\u001a\u000206H\u0000¢\u0006\u0004\b8\u00109R\"\u0010<\u001a\u00020;8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR \u0010B\u001a\u00020\u001b8\u0006XD¢\u0006\u0012\n\u0004\bB\u0010C\u0012\u0004\bF\u0010G\u001a\u0004\bD\u0010ER(\u0010H\u001a\u00020(8\u0000@\u0000X.¢\u0006\u0018\n\u0004\bH\u0010I\u0012\u0004\bN\u0010G\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR&\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010O\u0002\u0004\n\u0002\b\u0019¨\u0006Q"}, d2 = {"Lcom/plaid/link/Plaid;", "", "Lkotlin/Function1;", "Lcom/plaid/link/event/LinkEvent;", "", "Lcom/plaid/link/event/LinkEventListener;", "linkEventListener", "setLinkEventListener", "clearLinkEventListener", "Landroid/app/Application;", "application", "Lcom/plaid/link/configuration/LinkTokenConfiguration;", "linkTokenConfiguration", "Lcom/plaid/link/PlaidHandler;", "create", "Lcom/plaid/link/configuration/LinkPublicKeyConfiguration;", "linkConfiguration", "initialize", "Landroid/content/Context;", "context", "", "checkLinkPreconditions", "Lkotlin/Function0;", "openActivity", "internalOpenLink", "Lcom/plaid/link/configuration/PlaidEnvironment;", "plaidEnvironment", "", "packageName", "shouldSendTestCrash", "Lcom/plaid/internal/h9;", "logLevel", "setPlogLevel", "setLinkConfiguration", "maybeSetWebviewDebugging", "(Landroid/content/Context;Lkotlin/coroutines/d;)Ljava/lang/Object;", "hasPortrait", "getLinkEventListenerInternal$link_sdk_release", "()Lkotlin/jvm/functions/Function1;", "getLinkEventListenerInternal", "Lcom/plaid/internal/wb;", "providePlaidComponent$link_sdk_release", "(Landroid/app/Application;)Lcom/plaid/internal/wb;", "providePlaidComponent", "Landroid/app/Activity;", "activity", "openLinkInternal$link_sdk_release", "(Landroid/app/Activity;Lcom/plaid/link/configuration/LinkPublicKeyConfiguration;)Z", "openLinkInternal", "Landroidx/fragment/app/Fragment;", "fragment", "(Landroidx/fragment/app/Fragment;Lcom/plaid/link/configuration/LinkPublicKeyConfiguration;)Z", "", "resultCode", "Landroid/os/Parcelable;", "data", "setLinkResultAndFinish$link_sdk_release", "(Landroid/app/Activity;ILandroid/os/Parcelable;)V", "setLinkResultAndFinish", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isCreated", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isCreated$link_sdk_release", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "setCreated$link_sdk_release", "(Ljava/util/concurrent/atomic/AtomicBoolean;)V", "VERSION_NAME", "Ljava/lang/String;", "getVERSION_NAME", "()Ljava/lang/String;", "getVERSION_NAME$annotations", "()V", "component", "Lcom/plaid/internal/wb;", "getComponent$link_sdk_release", "()Lcom/plaid/internal/wb;", "setComponent$link_sdk_release", "(Lcom/plaid/internal/wb;)V", "getComponent$link_sdk_release$annotations", "Lkotlin/jvm/functions/Function1;", "<init>", "link-sdk_release"}, k = 1, mv = {1, 6, 0})
@Keep
public final class Plaid {
    @NotNull
    public static final Plaid INSTANCE = new Plaid();
    @NotNull
    private static final String VERSION_NAME = BuildConfig.LINK_VERSION_NAME;
    public static wb component;
    @NotNull
    private static AtomicBoolean isCreated = new AtomicBoolean(false);
    @NotNull
    private static Function1<? super LinkEvent, Unit> linkEventListener = Plaid$linkEventListener$1.INSTANCE;

    private Plaid() {
    }

    private final boolean checkLinkPreconditions(Context context, LinkPublicKeyConfiguration linkPublicKeyConfiguration) {
        boolean z10;
        if (!hasPortrait(context)) {
            throw new LinkException("Device does not support portrait mode");
        } else if (isCreated.get()) {
            String token = linkPublicKeyConfiguration.getToken();
            if (token == null || token.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                xd.f23628b.b("public_key is deprecated. Please use token.", Arrays.copyOf(new Object[0], 0), false);
            }
            return true;
        } else {
            throw new LinkException("Plaid has not been initialized, please create a PlaidLink instance by calling Plaid.createLinkWith(application, linkTokenConfiguration)");
        }
    }

    public static final void clearLinkEventListener() {
        linkEventListener = Plaid$clearLinkEventListener$1.INSTANCE;
    }

    @NotNull
    public static final PlaidHandler create(@NotNull Application application, @NotNull LinkTokenConfiguration linkTokenConfiguration) {
        PlaidHandler create = create(application, new LinkPublicKeyConfiguration.Builder().token(linkTokenConfiguration.getToken()).environment(PlaidEnvironment.Companion.fromLinkToken(linkTokenConfiguration.getToken())).logLevel(linkTokenConfiguration.getLogLevel()).extraParams(linkTokenConfiguration.getExtraParams()).build());
        sb a10 = ((l4) getComponent$link_sdk_release()).a();
        boolean noLoadingState = linkTokenConfiguration.getNoLoadingState();
        rb rbVar = a10.f23270b;
        if (rbVar != null) {
            a10.f23270b = rb.a(rbVar, noLoadingState, (String) null, false, 6);
        }
        a10.f23269a.a("plaid_no_loading_ui", String.valueOf(noLoadingState));
        return create;
    }

    @NotNull
    public static final wb getComponent$link_sdk_release() {
        wb wbVar = component;
        if (wbVar != null) {
            return wbVar;
        }
        return null;
    }

    public static /* synthetic */ void getComponent$link_sdk_release$annotations() {
    }

    @NotNull
    public static final String getVERSION_NAME() {
        return VERSION_NAME;
    }

    public static /* synthetic */ void getVERSION_NAME$annotations() {
    }

    private final boolean hasPortrait(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.screen.portrait");
    }

    private final synchronized void initialize(Application application) {
        if (!isCreated.get()) {
            Application application2 = (Application) d.b(application);
            wc wcVar = (wc) d.b(new wc());
            d.a(application2, Application.class);
            d.a(wcVar, wc.class);
            setComponent$link_sdk_release(new l4(new wc(), application2, wcVar));
            isCreated.getAndSet(true);
        }
    }

    private final boolean internalOpenLink(Context context, LinkPublicKeyConfiguration linkPublicKeyConfiguration, Function0<Unit> function0) {
        function0.invoke();
        return true;
    }

    /* access modifiers changed from: private */
    public final Object maybeSetWebviewDebugging(Context context, kotlin.coroutines.d<? super Unit> dVar) {
        if ((context.getApplicationInfo().flags & 2) == 0) {
            return Unit.f39065a;
        }
        Object g10 = i.g(c1.c(), new Plaid$maybeSetWebviewDebugging$2((kotlin.coroutines.d<? super Plaid$maybeSetWebviewDebugging$2>) null), dVar);
        if (g10 == d.f()) {
            return g10;
        }
        return Unit.f39065a;
    }

    public static final void setComponent$link_sdk_release(@NotNull wb wbVar) {
        component = wbVar;
    }

    private final boolean setLinkConfiguration(Context context, LinkPublicKeyConfiguration linkPublicKeyConfiguration) {
        h9 h9Var;
        if (!checkLinkPreconditions(context, linkPublicKeyConfiguration)) {
            return false;
        }
        y1 unused = k.d(r1.f43825a, c1.b(), (o0) null, new Plaid$setLinkConfiguration$1(UUID.randomUUID().toString(), linkPublicKeyConfiguration, context, (kotlin.coroutines.d<? super Plaid$setLinkConfiguration$1>) null), 2, (Object) null);
        switch (x7.f23608a[linkPublicKeyConfiguration.getLogLevel().ordinal()]) {
            case 1:
                h9Var = h9.ASSERT;
                break;
            case 2:
                h9Var = h9.DEBUG;
                break;
            case 3:
                h9Var = h9.ERROR;
                break;
            case 4:
                h9Var = h9.INFO;
                break;
            case 5:
                h9Var = h9.VERBOSE;
                break;
            case 6:
                h9Var = h9.WARN;
                break;
            default:
                throw new r();
        }
        setPlogLevel(h9Var);
        gc f10 = ((l4) getComponent$link_sdk_release()).f();
        PlaidEnvironment environment = linkPublicKeyConfiguration.getEnvironment();
        f10.getClass();
        ((SharedPreferences) f10.f22213b.getValue()).edit().putString("plaid_environment", environment.getJson()).apply();
        if (!shouldSendTestCrash(linkPublicKeyConfiguration.getEnvironment(), ((l4) getComponent$link_sdk_release()).f22664a.getPackageName())) {
            return true;
        }
        bc i10 = ((l4) getComponent$link_sdk_release()).i();
        i10.getClass();
        try {
            i10.f21536a.a("Proguard crash test");
            return true;
        } catch (RuntimeException e10) {
            y1 unused2 = k.d(r1.f43825a, (CoroutineContext) null, (o0) null, new ac(i10, e10, (kotlin.coroutines.d<? super ac>) null), 3, (Object) null);
            return true;
        }
    }

    public static final void setLinkEventListener(@NotNull Function1<? super LinkEvent, Unit> function1) {
        linkEventListener = new Plaid$setLinkEventListener$1(function1);
    }

    private final void setPlogLevel(h9 h9Var) {
        xd.a aVar = xd.f23627a;
        xd.f23628b = new k3(h9Var, Plaid$setPlogLevel$1.INSTANCE);
    }

    private final boolean shouldSendTestCrash(PlaidEnvironment plaidEnvironment, String str) {
        return plaidEnvironment == PlaidEnvironment.SANDBOX && r.R(str, "com.plaid.", false, 2, (Object) null);
    }

    public final Function1<LinkEvent, Unit> getLinkEventListenerInternal$link_sdk_release() {
        return linkEventListener;
    }

    @NotNull
    public final AtomicBoolean isCreated$link_sdk_release() {
        return isCreated;
    }

    public final boolean openLinkInternal$link_sdk_release(@NotNull Activity activity, @NotNull LinkPublicKeyConfiguration linkPublicKeyConfiguration) {
        y1 unused = k.d(r1.f43825a, (CoroutineContext) null, (o0) null, new Plaid$openLinkInternal$1(activity, (kotlin.coroutines.d<? super Plaid$openLinkInternal$1>) null), 3, (Object) null);
        return true;
    }

    @NotNull
    public final wb providePlaidComponent$link_sdk_release(@NotNull Application application) {
        initialize(application);
        return getComponent$link_sdk_release();
    }

    public final void setCreated$link_sdk_release(@NotNull AtomicBoolean atomicBoolean) {
        isCreated = atomicBoolean;
    }

    public final void setLinkResultAndFinish$link_sdk_release(@NotNull Activity activity, int i10, @NotNull Parcelable parcelable) {
        Intent intent = new Intent();
        intent.putExtra("link_result", parcelable);
        activity.setResult(i10, intent);
        activity.finish();
    }

    public final boolean openLinkInternal$link_sdk_release(@NotNull Fragment fragment, @NotNull LinkPublicKeyConfiguration linkPublicKeyConfiguration) {
        y1 unused = k.d(w.a(fragment), (CoroutineContext) null, (o0) null, new Plaid$openLinkInternal$2(fragment, (kotlin.coroutines.d<? super Plaid$openLinkInternal$2>) null), 3, (Object) null);
        return true;
    }

    @NotNull
    public static final PlaidHandler create(@NotNull Application application, @NotNull LinkPublicKeyConfiguration linkPublicKeyConfiguration) {
        Plaid plaid = INSTANCE;
        plaid.initialize(application);
        plaid.setLinkConfiguration(application, linkPublicKeyConfiguration);
        String str = linkPublicKeyConfiguration.getExtraParams().get("status_bar_hex_color");
        String str2 = linkPublicKeyConfiguration.getExtraParams().get("flag_secure");
        boolean z10 = true;
        if (str2 == null || !str2.toLowerCase(Locale.ROOT).equals(mpsrvConstants.PYRC2LTrue)) {
            z10 = false;
        }
        y1 unused = k.d(r1.f43825a, (CoroutineContext) null, (o0) null, new Plaid$create$1(str, z10, (kotlin.coroutines.d<? super Plaid$create$1>) null), 3, (Object) null);
        return new PlaidHandler(linkPublicKeyConfiguration);
    }
}
