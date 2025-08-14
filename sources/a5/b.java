package a5;

import b5.f;
import b5.i;
import b5.o;
import b5.s;
import b5.v;
import b5.w;
import c5.e;
import c5.g;
import cl.n;
import i5.d;
import j5.f;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ln.j0;
import ln.n0;
import m5.c;
import m5.g;
import n5.f;
import n5.h;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ?2\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0002\u0014\u001cB\u0001\b\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u0016\u0012\u0006\u0010 \u001a\u00020\u001b\u0012\u0006\u0010#\u001a\u00020\u0016\u0012\f\u0010*\u001a\b\u0012\u0004\u0012\u00020%0$\u0012\u0006\u0010/\u001a\u00020+\u0012\b\u00103\u001a\u0004\u0018\u000100\u0012\b\u00109\u001a\u0004\u0018\u000104\u0012\u000e\u0010<\u001a\n\u0012\u0004\u0012\u00020:\u0018\u00010$\u0012\b\u0010A\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010D\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010F\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010I\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010L\u001a\u00020J¢\u0006\u0004\bU\u0010VJ$\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0004*\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0004*\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tJ\b\u0010\f\u001a\u00020\u000bH\u0016J;\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\u0012\"\b\b\u0000\u0010\u0004*\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001a\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010 \u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010#\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\u0019R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020%0$8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010/\u001a\u00020+8\u0016X\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b&\u0010.R\u0016\u00103\u001a\u0004\u0018\u0001008\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001c\u00109\u001a\u0004\u0018\u0001048\u0016X\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\"\u0010<\u001a\n\u0012\u0004\u0012\u00020:\u0018\u00010$8\u0016X\u0004¢\u0006\f\n\u0004\b;\u0010'\u001a\u0004\b5\u0010)R\u001c\u0010A\u001a\u0004\u0018\u00010\u00108\u0016X\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001c\u0010D\u001a\u0004\u0018\u00010\u00108\u0016X\u0004¢\u0006\f\n\u0004\bB\u0010>\u001a\u0004\bC\u0010@R\u001c\u0010F\u001a\u0004\u0018\u00010\u00108\u0016X\u0004¢\u0006\f\n\u0004\bE\u0010>\u001a\u0004\b\u001c\u0010@R\u001c\u0010I\u001a\u0004\u0018\u00010\u00108\u0016X\u0004¢\u0006\f\n\u0004\bG\u0010>\u001a\u0004\bH\u0010@R\u0014\u0010L\u001a\u00020J8\u0002X\u0004¢\u0006\u0006\n\u0004\b7\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8\u0002X\u0004¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006W"}, d2 = {"La5/b;", "", "Ljava/io/Closeable;", "Lokio/Closeable;", "D", "Lb5/v;", "query", "La5/a;", "A", "Lb5/w;", "subscription", "", "close", "Lb5/s$a;", "Lb5/f;", "apolloRequest", "", "ignoreApolloClientHttpHeaders", "Lon/f;", "Lb5/g;", "a", "(Lb5/f;Z)Lon/f;", "Ll5/a;", "Ll5/a;", "getNetworkTransport", "()Ll5/a;", "networkTransport", "Lb5/i;", "b", "Lb5/i;", "getCustomScalarAdapters", "()Lb5/i;", "customScalarAdapters", "c", "getSubscriptionNetworkTransport", "subscriptionNetworkTransport", "", "Li5/a;", "d", "Ljava/util/List;", "getInterceptors", "()Ljava/util/List;", "interceptors", "Lb5/o;", "e", "Lb5/o;", "()Lb5/o;", "executionContext", "Lln/j0;", "f", "Lln/j0;", "dispatcher", "Lc5/g;", "g", "Lc5/g;", "m", "()Lc5/g;", "httpMethod", "Lc5/e;", "h", "httpHeaders", "i", "Ljava/lang/Boolean;", "p", "()Ljava/lang/Boolean;", "sendApqExtensions", "j", "u", "sendDocument", "k", "enableAutoPersistedQueries", "l", "getCanBeBatched", "canBeBatched", "La5/b$a;", "La5/b$a;", "builder", "La5/c;", "n", "La5/c;", "concurrencyInfo", "Li5/d;", "o", "Li5/d;", "networkInterceptor", "<init>", "(Ll5/a;Lb5/i;Ll5/a;Ljava/util/List;Lb5/o;Lln/j0;Lc5/g;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;La5/b$a;)V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
public final class b implements Closeable {
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final C0008b f327p = new C0008b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final l5.a f328a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final i f329b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final l5.a f330c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final List<i5.a> f331d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final o f332e;

    /* renamed from: f  reason: collision with root package name */
    private final j0 f333f;

    /* renamed from: g  reason: collision with root package name */
    private final g f334g;

    /* renamed from: h  reason: collision with root package name */
    private final List<e> f335h;

    /* renamed from: i  reason: collision with root package name */
    private final Boolean f336i;

    /* renamed from: j  reason: collision with root package name */
    private final Boolean f337j;

    /* renamed from: k  reason: collision with root package name */
    private final Boolean f338k;

    /* renamed from: l  reason: collision with root package name */
    private final Boolean f339l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final a f340m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final c f341n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final d f342o;

    @Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\bh\u0010iJ\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0002J\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\rJ:\u0010\u0016\u001a\u00020\u00002(\u0010\u0015\u001a$\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0006\u0010\u0019\u001a\u00020\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002X\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020$0+8\u0006¢\u0006\f\n\u0004\b,\u0010&\u001a\u0004\b-\u0010.R\u001a\u00102\u001a\b\u0012\u0004\u0012\u0002000#8\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u0010&R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\"\u0010<\u001a\u0002078\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0007\u00108\u001a\u0004\b%\u00109\"\u0004\b:\u0010;R\u0018\u0010>\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010=R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010?R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010=R\u0018\u0010A\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010@R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010BR\u0018\u0010E\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bF\u0010GR=\u0010\u0015\u001a&\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00108\u0002@\u0002X\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\bH\u0010IR1\u0010M\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010J8\u0002@\u0002X\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\bK\u0010LR$\u0010T\u001a\u0004\u0018\u00010N8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\b,\u0010Q\"\u0004\bR\u0010SR*\u0010Y\u001a\n\u0012\u0004\u0012\u00020U\u0018\u00010+8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\bV\u0010&\u001a\u0004\b(\u0010.\"\u0004\bW\u0010XR$\u0010^\u001a\u0004\u0018\u00010\u00148\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\bZ\u0010D\u001a\u0004\b1\u0010[\"\u0004\b\\\u0010]R$\u0010a\u001a\u0004\u0018\u00010\u00148\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b_\u0010D\u001a\u0004\b4\u0010[\"\u0004\b`\u0010]R$\u0010d\u001a\u0004\u0018\u00010\u00148\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\bb\u0010D\u001a\u0004\b \u0010[\"\u0004\bc\u0010]R$\u0010g\u001a\u0004\u0018\u00010\u00148\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\be\u0010D\u001a\u0004\b\u001d\u0010[\"\u0004\bf\u0010]\u0002\u0004\n\u0002\b\u0019¨\u0006j"}, d2 = {"La5/b$a;", "", "", "serverUrl", "j", "Lm5/c;", "httpEngine", "i", "webSocketServerUrl", "m", "Ln5/h$a;", "wsProtocolFactory", "n", "Ln5/e;", "webSocketEngine", "k", "Lkotlin/Function3;", "", "", "Lkotlin/coroutines/d;", "", "webSocketReopenWhen", "l", "(Lcl/n;)La5/b$a;", "La5/b;", "a", "Ll5/a;", "Ll5/a;", "_networkTransport", "b", "subscriptionNetworkTransport", "Lb5/i$a;", "c", "Lb5/i$a;", "customScalarAdaptersBuilder", "", "Li5/a;", "d", "Ljava/util/List;", "_interceptors", "e", "Li5/a;", "apqInterceptor", "", "f", "getInterceptors", "()Ljava/util/List;", "interceptors", "Lm5/e;", "g", "httpInterceptors", "Lln/j0;", "h", "Lln/j0;", "dispatcher", "Lb5/o;", "Lb5/o;", "()Lb5/o;", "setExecutionContext", "(Lb5/o;)V", "executionContext", "Ljava/lang/String;", "httpServerUrl", "Lm5/c;", "Ljava/lang/Long;", "webSocketIdleTimeoutMillis", "Ln5/h$a;", "o", "Ljava/lang/Boolean;", "httpExposeErrorBody", "p", "Ln5/e;", "q", "Lcl/n;", "Lkotlin/Function1;", "r", "Lkotlin/jvm/functions/Function1;", "webSocketReopenServerUrl", "Lc5/g;", "s", "Lc5/g;", "()Lc5/g;", "setHttpMethod", "(Lc5/g;)V", "httpMethod", "Lc5/e;", "t", "setHttpHeaders", "(Ljava/util/List;)V", "httpHeaders", "u", "()Ljava/lang/Boolean;", "setSendApqExtensions", "(Ljava/lang/Boolean;)V", "sendApqExtensions", "v", "setSendDocument", "sendDocument", "w", "setEnableAutoPersistedQueries", "enableAutoPersistedQueries", "x", "setCanBeBatched", "canBeBatched", "<init>", "()V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private l5.a f343a;

        /* renamed from: b  reason: collision with root package name */
        private l5.a f344b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final i.a f345c = new i.a();
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final List<i5.a> f346d;

        /* renamed from: e  reason: collision with root package name */
        private i5.a f347e;
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        private final List<i5.a> f348f;
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        private final List<m5.e> f349g;

        /* renamed from: h  reason: collision with root package name */
        private j0 f350h;
        @NotNull

        /* renamed from: i  reason: collision with root package name */
        private o f351i;

        /* renamed from: j  reason: collision with root package name */
        private String f352j;

        /* renamed from: k  reason: collision with root package name */
        private c f353k;

        /* renamed from: l  reason: collision with root package name */
        private String f354l;

        /* renamed from: m  reason: collision with root package name */
        private Long f355m;

        /* renamed from: n  reason: collision with root package name */
        private h.a f356n;

        /* renamed from: o  reason: collision with root package name */
        private Boolean f357o;

        /* renamed from: p  reason: collision with root package name */
        private n5.e f358p;

        /* renamed from: q  reason: collision with root package name */
        private n<? super Throwable, ? super Long, ? super kotlin.coroutines.d<? super Boolean>, ? extends Object> f359q;

        /* renamed from: r  reason: collision with root package name */
        private Function1<? super kotlin.coroutines.d<? super String>, ? extends Object> f360r;

        /* renamed from: s  reason: collision with root package name */
        private g f361s;

        /* renamed from: t  reason: collision with root package name */
        private List<e> f362t;

        /* renamed from: u  reason: collision with root package name */
        private Boolean f363u;

        /* renamed from: v  reason: collision with root package name */
        private Boolean f364v;

        /* renamed from: w  reason: collision with root package name */
        private Boolean f365w;

        /* renamed from: x  reason: collision with root package name */
        private Boolean f366x;

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f346d = arrayList;
            this.f348f = arrayList;
            this.f349g = new ArrayList();
            this.f351i = o.f8116b;
            f.a();
        }

        @NotNull
        public final b a() {
            l5.a aVar;
            l5.a aVar2;
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            boolean z16;
            boolean z17;
            boolean z18;
            boolean z19 = true;
            if (this.f343a != null) {
                if (this.f352j == null) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (z16) {
                    if (this.f353k == null) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    if (!z17) {
                        throw new IllegalStateException("Apollo: 'httpEngine' has no effect if 'networkTransport' is set".toString());
                    } else if (this.f349g.isEmpty()) {
                        if (this.f357o == null) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        if (z18) {
                            aVar = this.f343a;
                        } else {
                            throw new IllegalStateException("Apollo: 'httpExposeErrorBody' has no effect if 'networkTransport' is set".toString());
                        }
                    } else {
                        throw new IllegalStateException("Apollo: 'addHttpInterceptor' has no effect if 'networkTransport' is set".toString());
                    }
                } else {
                    throw new IllegalStateException("Apollo: 'httpServerUrl' has no effect if 'networkTransport' is set".toString());
                }
            } else {
                if (this.f352j != null) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                if (z15) {
                    g.a e10 = new g.a().e(this.f352j);
                    c cVar = this.f353k;
                    if (cVar != null) {
                        e10.c(cVar);
                    }
                    Boolean bool = this.f357o;
                    if (bool != null) {
                        e10.b(bool.booleanValue());
                    }
                    aVar = e10.d(this.f349g).a();
                } else {
                    throw new IllegalStateException("Apollo: 'serverUrl' is required".toString());
                }
            }
            l5.a aVar3 = aVar;
            l5.a aVar4 = this.f344b;
            if (aVar4 != null) {
                if (this.f354l == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    if (this.f358p == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        if (this.f355m == null) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            if (this.f356n == null) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                if (this.f359q == null) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    if (this.f360r != null) {
                                        z19 = false;
                                    }
                                    if (!z19) {
                                        throw new IllegalStateException("Apollo: 'webSocketReopenServerUrl' has no effect if 'subscriptionNetworkTransport' is set".toString());
                                    }
                                } else {
                                    throw new IllegalStateException("Apollo: 'webSocketReopenWhen' has no effect if 'subscriptionNetworkTransport' is set".toString());
                                }
                            } else {
                                throw new IllegalStateException("Apollo: 'wsProtocolFactory' has no effect if 'subscriptionNetworkTransport' is set".toString());
                            }
                        } else {
                            throw new IllegalStateException("Apollo: 'webSocketIdleTimeoutMillis' has no effect if 'subscriptionNetworkTransport' is set".toString());
                        }
                    } else {
                        throw new IllegalStateException("Apollo: 'webSocketEngine' has no effect if 'subscriptionNetworkTransport' is set".toString());
                    }
                } else {
                    throw new IllegalStateException("Apollo: 'webSocketServerUrl' has no effect if 'subscriptionNetworkTransport' is set".toString());
                }
            } else {
                String str = this.f354l;
                if (str == null) {
                    str = this.f352j;
                }
                if (str == null) {
                    aVar2 = aVar3;
                    i c10 = this.f345c.c();
                    List C0 = z.C0(this.f346d, r.n(this.f347e));
                    j0 j0Var = this.f350h;
                    return new b(aVar3, c10, aVar2, C0, d(), j0Var, f(), e(), g(), h(), c(), b(), this, (DefaultConstructorMarker) null);
                }
                f.b e11 = new f.b().e(str);
                n5.e eVar = this.f358p;
                if (eVar != null) {
                    e11.g(eVar);
                }
                Long l10 = this.f355m;
                if (l10 != null) {
                    e11.b(l10.longValue());
                }
                h.a aVar5 = this.f356n;
                if (aVar5 != null) {
                    e11.c(aVar5);
                }
                n<? super Throwable, ? super Long, ? super kotlin.coroutines.d<? super Boolean>, ? extends Object> nVar = this.f359q;
                if (nVar != null) {
                    e11.d(nVar);
                }
                Function1<? super kotlin.coroutines.d<? super String>, ? extends Object> function1 = this.f360r;
                if (function1 != null) {
                    e11.f(function1);
                }
                aVar4 = e11.a();
            }
            aVar2 = aVar4;
            i c102 = this.f345c.c();
            List C02 = z.C0(this.f346d, r.n(this.f347e));
            j0 j0Var2 = this.f350h;
            return new b(aVar3, c102, aVar2, C02, d(), j0Var2, f(), e(), g(), h(), c(), b(), this, (DefaultConstructorMarker) null);
        }

        public Boolean b() {
            return this.f366x;
        }

        public Boolean c() {
            return this.f365w;
        }

        @NotNull
        public o d() {
            return this.f351i;
        }

        public List<e> e() {
            return this.f362t;
        }

        public c5.g f() {
            return this.f361s;
        }

        public Boolean g() {
            return this.f363u;
        }

        public Boolean h() {
            return this.f364v;
        }

        @NotNull
        public final a i(@NotNull c cVar) {
            this.f353k = cVar;
            return this;
        }

        @NotNull
        public final a j(@NotNull String str) {
            this.f352j = str;
            return this;
        }

        @NotNull
        public final a k(@NotNull n5.e eVar) {
            this.f358p = eVar;
            return this;
        }

        @NotNull
        public final a l(@NotNull n<? super Throwable, ? super Long, ? super kotlin.coroutines.d<? super Boolean>, ? extends Object> nVar) {
            this.f359q = nVar;
            return this;
        }

        @NotNull
        public final a m(@NotNull String str) {
            this.f354l = str;
            return this;
        }

        @NotNull
        public final a n(@NotNull h.a aVar) {
            this.f356n = aVar;
            return this;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"La5/b$b;", "", "<init>", "()V", "apollo-runtime"}, k = 1, mv = {1, 5, 1})
    /* renamed from: a5.b$b  reason: collision with other inner class name */
    public static final class C0008b {
        private C0008b() {
        }

        public /* synthetic */ C0008b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private b(l5.a aVar, i iVar, l5.a aVar2, List<? extends i5.a> list, o oVar, j0 j0Var, c5.g gVar, List<e> list2, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, a aVar3) {
        this.f328a = aVar;
        this.f329b = iVar;
        this.f330c = aVar2;
        this.f331d = list;
        this.f332e = oVar;
        this.f333f = j0Var;
        this.f334g = gVar;
        this.f335h = list2;
        this.f336i = bool;
        this.f337j = bool2;
        this.f338k = bool3;
        this.f339l = bool4;
        this.f340m = aVar3;
        j0Var = j0Var == null ? j5.f.b() : j0Var;
        c cVar = new c(j0Var, n0.a(j0Var));
        this.f341n = cVar;
        this.f342o = new d(aVar, aVar2, cVar.e());
    }

    public /* synthetic */ b(l5.a aVar, i iVar, l5.a aVar2, List list, o oVar, j0 j0Var, c5.g gVar, List list2, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, a aVar3, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, iVar, aVar2, list, oVar, j0Var, gVar, list2, bool, bool2, bool3, bool4, aVar3);
    }

    @NotNull
    public final <D> a<D> A(@NotNull v<D> vVar) {
        return new a<>(this, vVar);
    }

    @NotNull
    public final <D> a<D> D(@NotNull w<D> wVar) {
        return new a<>(this, wVar);
    }

    @NotNull
    public final <D extends s.a> on.f<b5.g<D>> a(@NotNull b5.f<D> fVar, boolean z10) {
        List<e> list;
        f.a e10 = new f.a(fVar.f()).a(this.f341n).a(this.f329b).a(this.f341n.b(this.f329b).b(d()).b(fVar.c())).a(fVar.c()).o(m()).p(p()).q(u()).e(b());
        if (fVar.d() == null) {
            list = g();
        } else if (z10) {
            list = fVar.d();
        } else {
            List<e> g10 = g();
            if (g10 == null) {
                g10 = r.j();
            }
            list = z.C0(g10, fVar.d());
        }
        f.a<D> n10 = e10.n(list);
        if (fVar.e() != null) {
            n10.o(fVar.e());
        }
        if (fVar.h() != null) {
            n10.p(fVar.h());
        }
        if (fVar.i() != null) {
            n10.q(fVar.i());
        }
        if (fVar.b() != null) {
            n10.e(fVar.b());
        }
        if (fVar.a() != null) {
            n10.b("X-APOLLO-CAN-BE-BATCHED", String.valueOf(fVar.a()));
        }
        return new i5.c(z.D0(this.f331d, this.f342o), 0).a(n10.c());
    }

    public Boolean b() {
        return this.f338k;
    }

    public void close() {
        n0.e(this.f341n.d(), (CancellationException) null, 1, (Object) null);
        this.f328a.dispose();
        this.f330c.dispose();
    }

    @NotNull
    public o d() {
        return this.f332e;
    }

    public List<e> g() {
        return this.f335h;
    }

    public c5.g m() {
        return this.f334g;
    }

    public Boolean p() {
        return this.f336i;
    }

    public Boolean u() {
        return this.f337j;
    }
}
