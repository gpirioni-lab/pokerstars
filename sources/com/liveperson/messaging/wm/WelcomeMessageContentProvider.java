package com.liveperson.messaging.wm;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.UriMatcher;
import android.database.Cursor;
import android.net.Uri;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;
import sk.m;

@Metadata(bv = {}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0001\u001eB\u0007¢\u0006\u0004\b&\u0010'J\b\u0010\u0004\u001a\u00020\u0003H\u0016JQ\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0010\u0010\t\u001a\f\u0012\u0006\b\u0001\u0012\u00020\b\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0010\u0010\u000b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\b\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J3\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0010\u0010\u000b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\b\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J=\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0010\u0010\u000b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\b\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001c\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\bH\u0016R\u001b\u0010!\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u001b\u0010%\u001a\u00020\"8BX\u0002¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b#\u0010$¨\u0006)"}, d2 = {"Lcom/liveperson/messaging/wm/WelcomeMessageContentProvider;", "Landroid/content/ContentProvider;", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "", "onCreate", "Landroid/net/Uri;", "uri", "", "", "projection", "selection", "selectionArgs", "sortOrder", "Landroid/database/Cursor;", "query", "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "getType", "Landroid/content/ContentValues;", "values", "insert", "", "delete", "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I", "update", "(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I", "Landroid/content/SharedPreferences;", "sharedPreferences", "key", "", "onSharedPreferenceChanged", "a", "Lsk/m;", "()Landroid/content/SharedPreferences;", "localSharedPreferences", "Landroid/content/UriMatcher;", "b", "()Landroid/content/UriMatcher;", "uriMatcher", "<init>", "()V", "c", "messaging_release"}, k = 1, mv = {1, 6, 0})
public final class WelcomeMessageContentProvider extends ContentProvider implements SharedPreferences.OnSharedPreferenceChangeListener {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f21151c = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final m f21152a = o.a(new b(this));
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final m f21153b = o.a(new c(this));

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/liveperson/messaging/wm/WelcomeMessageContentProvider$a;", "", "", "LOCAL_SHARED_PREFERENCES_NAME", "Ljava/lang/String;", "<init>", "()V", "messaging_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "b", "()Landroid/content/SharedPreferences;"}, k = 3, mv = {1, 6, 0})
    static final class b extends t implements Function0<SharedPreferences> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ WelcomeMessageContentProvider f21154l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(WelcomeMessageContentProvider welcomeMessageContentProvider) {
            super(0);
            this.f21154l = welcomeMessageContentProvider;
        }

        /* renamed from: b */
        public final SharedPreferences invoke() {
            return this.f21154l.getContext().getSharedPreferences("welcome.message.preferences.local", 0);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/content/UriMatcher;", "b", "()Landroid/content/UriMatcher;"}, k = 3, mv = {1, 6, 0})
    static final class c extends t implements Function0<UriMatcher> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ WelcomeMessageContentProvider f21155l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(WelcomeMessageContentProvider welcomeMessageContentProvider) {
            super(0);
            this.f21155l = welcomeMessageContentProvider;
        }

        @NotNull
        /* renamed from: b */
        public final UriMatcher invoke() {
            return vb.c.f(this.f21155l.getContext());
        }
    }

    private final SharedPreferences a() {
        return (SharedPreferences) this.f21152a.getValue();
    }

    private final UriMatcher b() {
        return (UriMatcher) this.f21153b.getValue();
    }

    public int delete(@NotNull Uri uri, String str, String[] strArr) {
        boolean z10;
        boolean z11;
        if (b().match(uri) == 65536) {
            z10 = true;
        } else {
            z10 = false;
        }
        Boolean bool = null;
        if (!z10) {
            uri = null;
        }
        if (uri != null) {
            List<String> pathSegments = uri.getPathSegments();
            Object h02 = z.h0(pathSegments);
            String str2 = (String) z.t0(pathSegments);
            String str3 = (String) h02;
            if (Intrinsics.a(str3, "key")) {
                z11 = a().edit().clear().commit();
            } else {
                z11 = a().edit().remove(str3).commit();
            }
            bool = Boolean.valueOf(z11);
        }
        if (bool != null) {
            return bool.booleanValue() ? 1 : 0;
        }
        return 0;
    }

    @NotNull
    public String getType(@NotNull Uri uri) {
        return vb.c.d(getContext());
    }

    public Uri insert(@NotNull Uri uri, ContentValues contentValues) {
        boolean z10;
        if (b().match(uri) == 65536) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            uri = null;
        }
        if (uri == null) {
            return null;
        }
        if (contentValues != null) {
            rb.c.a(a().edit(), contentValues).commit();
        }
        return uri;
    }

    public boolean onCreate() {
        a().registerOnSharedPreferenceChangeListener(this);
        return true;
    }

    public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        Context context = getContext();
        if (context != null) {
            sb.a.f28101b.d(context, "action.welcome.message.changed", str);
        }
    }

    public Cursor query(@NotNull Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        boolean z10;
        if (b().match(uri) == 65536) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            uri = null;
        }
        if (uri == null) {
            return null;
        }
        List<String> pathSegments = uri.getPathSegments();
        return vb.c.c(a(), (String) z.h0(pathSegments), (String) z.t0(pathSegments));
    }

    public int update(@NotNull Uri uri, ContentValues contentValues, String str, String[] strArr) {
        boolean z10;
        boolean z11;
        if (b().match(uri) == 65536) {
            z10 = true;
        } else {
            z10 = false;
        }
        Integer num = null;
        if (!z10) {
            uri = null;
        }
        if (uri != null) {
            if (contentValues != null) {
                z11 = rb.c.a(a().edit(), contentValues).commit();
            } else {
                z11 = false;
            }
            num = Integer.valueOf(z11 ? 1 : 0);
        }
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }
}
