package com.sumsub.ff;

import com.sumsub.ff.core.b;
import com.sumsub.sns.core.data.source.dynamic.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b \bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b8\u00109J\u0006\u0010\u0003\u001a\u00020\u0002J \u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nJ\u000f\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\u00020\u000f8\u0000X\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R.\u0010\u0019\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00160\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001f\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\"\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001eR\u0017\u0010$\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b \u0010\u001eR\u0017\u0010'\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b&\u0010\u001eR\u0017\u0010)\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b(\u0010\u001c\u001a\u0004\b#\u0010\u001eR\u0017\u0010*\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b%\u0010\u001eR\u0017\u0010,\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b+\u0010\u001c\u001a\u0004\b(\u0010\u001eR\u0017\u0010.\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b-\u0010\u001c\u001a\u0004\b\u0010\u0010\u001eR\u0017\u00100\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b/\u0010\u001eR\u0017\u00101\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b/\u0010\u001c\u001a\u0004\b+\u0010\u001eR\u0017\u00103\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b2\u0010\u001c\u001a\u0004\b2\u0010\u001eR\u0017\u00104\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u0017\u0010\u001eR\u0017\u00105\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\u001b\u0010\u001eR\u0017\u00106\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\r\u0010\u001c\u001a\u0004\b-\u0010\u001eR\u0017\u00107\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\t\u0010\u001e¨\u0006:"}, d2 = {"Lcom/sumsub/ff/a;", "", "", "r", "", "name", "", "isEnabled", "value", "a", "Lcom/sumsub/sns/core/data/source/dynamic/b$b;", "featureFlags", "Lcom/sumsub/ff/model/a;", "q", "()Lcom/sumsub/ff/model/a;", "Lcom/sumsub/ff/core/b;", "b", "Lcom/sumsub/ff/core/b;", "i", "()Lcom/sumsub/ff/core/b;", "manager", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlin/Pair;", "c", "Ljava/util/concurrent/ConcurrentHashMap;", "overriddenValues", "Lcom/sumsub/ff/core/a;", "d", "Lcom/sumsub/ff/core/a;", "o", "()Lcom/sumsub/ff/core/a;", "VideoIdentConfig", "e", "p", "VideoIdentSkipNotificationPermission", "f", "FaceDetector", "g", "l", "SkipGeolocationForm", "h", "FullScreenCamera", "LivenessFaceDetectionDebug", "j", "LivenessShowSettings", "k", "AllowCountryStateDropdownBecomeAutoRequired", "m", "StringResourcesKeys", "ShowBadPhotosDebugInfo", "n", "unsatisfactoryPhotosMobileConfig", "dontLimitCountriesOnAppDataStep", "ekycMasksConfig", "skipAgreementSigning", "agreementsCount", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f32415a = new a();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final b f32416b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final ConcurrentHashMap<String, Pair<Boolean, String>> f32417c = new ConcurrentHashMap<>();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final com.sumsub.ff.core.a f32418d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final com.sumsub.ff.core.a f32419e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final com.sumsub.ff.core.a f32420f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final com.sumsub.ff.core.a f32421g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final com.sumsub.ff.core.a f32422h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private static final com.sumsub.ff.core.a f32423i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private static final com.sumsub.ff.core.a f32424j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private static final com.sumsub.ff.core.a f32425k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private static final com.sumsub.ff.core.a f32426l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private static final com.sumsub.ff.core.a f32427m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private static final com.sumsub.ff.core.a f32428n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private static final com.sumsub.ff.core.a f32429o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private static final com.sumsub.ff.core.a f32430p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private static final com.sumsub.ff.core.a f32431q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private static final com.sumsub.ff.core.a f32432r;

    static {
        b bVar = new b();
        f32416b = bVar;
        f32418d = bVar.a("androidVideoIdentConfig", "Video ident config.\n\nPreferred video encoding codec used in VI.\nKey: 'codec'. Values: h264 or vp8", "{\"codec\":\"h264\"}");
        f32419e = b.b(bVar, "videoIdentSkipNotificationPermission", "Disables notification permission request for Android 13 or later", (String) null, 4, (Object) null);
        f32420f = bVar.a("androidFaceDetector", "Face detector config in liveness step.\n\nEnable or disable MLKit face detector.\nKey: 'mlkit'. Values: 'true' or 'false'.\n\nAddition delay between frames in liveness.\nKey: 'frameDelay'. Values: any reasonable integer.", "{\"mlkit\":\"true\", \"frameDelay\":500}");
        f32421g = b.b(bVar, "skipGeolocationForm", "Skip address confirmation form", (String) null, 4, (Object) null);
        f32422h = b.b(bVar, "livenessFullscreenCamera", "Full-screen camera in liveness check (transparent status bar)", (String) null, 4, (Object) null);
        f32423i = b.b(bVar, "enableFaceDetectionDebug", "Draw a box around face during liveness", (String) null, 4, (Object) null);
        f32424j = b.b(bVar, "enableFaceShowSettings", "Display a dialog asking for edit settings, in order to change the brightness to full during liveness to highlight the face", (String) null, 4, (Object) null);
        f32425k = b.a(bVar, "makeCountryStateDropdownRequiredIfNeeded", "On the Applicant Data screen, set the State (StateOfBirth) field required if the corresponding field (Country or CountryOfBirth) is required and there is a list of states for the selected country", (String) null, 4, (Object) null);
        f32426l = b.b(bVar, "stringResourcesKeys", "Show string key instead of empty value, or show only keys (value = key)", (String) null, 4, (Object) null);
        f32427m = b.b(bVar, "showBadPhotosDebugInfo", "Show technical info on screen after analyzing photo quality)", (String) null, 4, (Object) null);
        f32428n = bVar.a("unsatisfactoryPhotosMobileConfig", "Config for unsatisfactory photos detector in document capture.                ", "{\n  \"android_v127\":{\n    \"enabled\":false,\n    \"model\":\"unsatisfactory_photos_v2.tflite\",\n    \"high_quality_threshold\":0.75,\n    \"low_quality_threshold\":0.2,\n    \"execution_timeout_ms\":3000,\n    \"allow_cache\":true,\n    \"max_blocked_attempts\": 1,\n    \"allowed_steps\":[\n      \"IDENTITY\",\n      \"IDENTITY2\",\n      \"IDENTITY3\",\n      \"IDENTITY4\"\n    ]\n  }\n}");
        f32429o = b.a(bVar, "dontLimitCountriesOnAppDataStep", "Don't limit country field list on applicant data step", (String) null, 4, (Object) null);
        f32430p = b.b(bVar, "ekycTestMasks", "Ekyc masks configuration", (String) null, 4, (Object) null);
        f32431q = b.a(bVar, "msdkSkipAgreementSigning", "Don't show agreement selector screen if multiple agreements available, or skip signing the agreement on status screen if only one agreement available.", (String) null, 4, (Object) null);
        f32432r = b.b(bVar, "agreementsCount", "Specify agreements count for the agreement selector screen. Random countries with random agreements will be generated.", (String) null, 4, (Object) null);
    }

    private a() {
    }

    public final void a(@NotNull String str, boolean z10, String str2) {
        f32417c.put(str, new Pair(Boolean.valueOf(z10), str2));
        com.sumsub.ff.core.a a10 = f32416b.a(str);
        if (a10 != null) {
            a10.b(z10, str2);
        }
    }

    @NotNull
    public final com.sumsub.ff.core.a b() {
        return f32425k;
    }

    @NotNull
    public final com.sumsub.ff.core.a c() {
        return f32429o;
    }

    @NotNull
    public final com.sumsub.ff.core.a d() {
        return f32430p;
    }

    @NotNull
    public final com.sumsub.ff.core.a e() {
        return f32420f;
    }

    @NotNull
    public final com.sumsub.ff.core.a f() {
        return f32422h;
    }

    @NotNull
    public final com.sumsub.ff.core.a g() {
        return f32423i;
    }

    @NotNull
    public final com.sumsub.ff.core.a h() {
        return f32424j;
    }

    @NotNull
    public final b i() {
        return f32416b;
    }

    @NotNull
    public final com.sumsub.ff.core.a j() {
        return f32427m;
    }

    @NotNull
    public final com.sumsub.ff.core.a k() {
        return f32431q;
    }

    @NotNull
    public final com.sumsub.ff.core.a l() {
        return f32421g;
    }

    @NotNull
    public final com.sumsub.ff.core.a m() {
        return f32426l;
    }

    @NotNull
    public final com.sumsub.ff.core.a n() {
        return f32428n;
    }

    @NotNull
    public final com.sumsub.ff.model.a q() {
        Collection<com.sumsub.ff.core.a> b10 = f32416b.b();
        ArrayList arrayList = new ArrayList(s.u(b10, 10));
        for (com.sumsub.ff.core.a e10 : b10) {
            arrayList.add(e10.e());
        }
        return new com.sumsub.ff.model.a(arrayList);
    }

    public final void r() {
        f32416b.c();
        for (Map.Entry entry : f32417c.entrySet()) {
            com.sumsub.ff.core.a a10 = f32416b.a((String) entry.getKey());
            if (a10 != null) {
                a10.b(((Boolean) ((Pair) entry.getValue()).c()).booleanValue(), (String) ((Pair) entry.getValue()).d());
            }
        }
    }

    public final void a(@NotNull String str) {
        f32417c.remove(str);
        com.sumsub.ff.core.a a10 = f32416b.a(str);
        if (a10 != null) {
            a10.a();
        }
    }

    public final void a(@NotNull b.C0575b bVar) {
        f32416b.a(bVar);
    }

    @NotNull
    public final com.sumsub.ff.core.a a() {
        return f32432r;
    }
}
