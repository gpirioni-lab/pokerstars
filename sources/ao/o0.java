package ao;

import cl.n;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.k;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.jetbrains.annotations.NotNull;
import sk.c;
import sk.i;
import sk.u;
import zn.o;

@Metadata(bv = {}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J#\u0010\u0006\u001a\u00020\u0002*\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u0004H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\u0002H\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\r\u001a\u00020\u0002H\u0002J\u0006\u0010\u000e\u001a\u00020\u0002R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, d2 = {"Lao/o0;", "", "Lkotlinx/serialization/json/JsonElement;", "i", "Lsk/c;", "", "h", "(Lsk/c;Lkotlin/coroutines/d;)Ljava/lang/Object;", "f", "", "isString", "Lkotlinx/serialization/json/JsonPrimitive;", "j", "g", "e", "Lao/a;", "a", "Lao/a;", "lexer", "b", "Z", "isLenient", "", "c", "I", "stackDepth", "Lzn/f;", "configuration", "<init>", "(Lzn/f;Lao/a;)V", "kotlinx-serialization-json"}, k = 1, mv = {1, 7, 1})
public final class o0 {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final a f41218a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f41219b;

    /* renamed from: c  reason: collision with root package name */
    private int f41220c;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0002*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0001H@"}, d2 = {"Lsk/c;", "", "Lkotlinx/serialization/json/JsonElement;", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "kotlinx.serialization.json.internal.JsonTreeReader$readDeepRecursive$1", f = "JsonTreeReader.kt", l = {112}, m = "invokeSuspend")
    static final class a extends k implements n<c<Unit, JsonElement>, Unit, d<? super JsonElement>, Object> {

        /* renamed from: r  reason: collision with root package name */
        int f41221r;

        /* renamed from: s  reason: collision with root package name */
        private /* synthetic */ Object f41222s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ o0 f41223t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(o0 o0Var, d<? super a> dVar) {
            super(3, dVar);
            this.f41223t = o0Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f41221r;
            if (i10 == 0) {
                u.b(obj);
                c cVar = (c) this.f41222s;
                byte E = this.f41223t.f41218a.E();
                if (E == 1) {
                    return this.f41223t.j(true);
                }
                if (E == 0) {
                    return this.f41223t.j(false);
                }
                if (E == 6) {
                    o0 o0Var = this.f41223t;
                    this.f41221r = 1;
                    obj = o0Var.h(cVar, this);
                    if (obj == f10) {
                        return f10;
                    }
                } else if (E == 8) {
                    return this.f41223t.f();
                } else {
                    a.y(this.f41223t.f41218a, "Can't begin reading element, unexpected token", 0, (String) null, 6, (Object) null);
                    throw new i();
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return (JsonElement) obj;
        }

        /* renamed from: l */
        public final Object invoke(@NotNull c<Unit, JsonElement> cVar, @NotNull Unit unit, d<? super JsonElement> dVar) {
            a aVar = new a(this.f41223t, dVar);
            aVar.f41222s = cVar;
            return aVar.invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "kotlinx.serialization.json.internal.JsonTreeReader", f = "JsonTreeReader.kt", l = {23}, m = "readObject")
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f41224q;

        /* renamed from: r  reason: collision with root package name */
        Object f41225r;

        /* renamed from: s  reason: collision with root package name */
        Object f41226s;

        /* renamed from: t  reason: collision with root package name */
        Object f41227t;

        /* renamed from: u  reason: collision with root package name */
        /* synthetic */ Object f41228u;

        /* renamed from: v  reason: collision with root package name */
        final /* synthetic */ o0 f41229v;

        /* renamed from: w  reason: collision with root package name */
        int f41230w;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(o0 o0Var, d<? super b> dVar) {
            super(dVar);
            this.f41229v = o0Var;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f41228u = obj;
            this.f41230w |= Integer.MIN_VALUE;
            return this.f41229v.h((c<Unit, JsonElement>) null, this);
        }
    }

    public o0(@NotNull zn.f fVar, @NotNull a aVar) {
        this.f41218a = aVar;
        this.f41219b = fVar.l();
    }

    /* access modifiers changed from: private */
    public final JsonElement f() {
        boolean z10;
        byte m10 = this.f41218a.m();
        if (this.f41218a.E() != 4) {
            ArrayList arrayList = new ArrayList();
            while (this.f41218a.f()) {
                arrayList.add(e());
                m10 = this.f41218a.m();
                if (m10 != 4) {
                    a aVar = this.f41218a;
                    if (m10 == 9) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    int a10 = aVar.f41169a;
                    if (!z10) {
                        a.y(aVar, "Expected end of the array or comma", a10, (String) null, 4, (Object) null);
                        throw new i();
                    }
                }
            }
            if (m10 == 8) {
                this.f41218a.n((byte) 9);
            } else if (m10 == 4) {
                a.y(this.f41218a, "Unexpected trailing comma", 0, (String) null, 6, (Object) null);
                throw new i();
            }
            return new JsonArray(arrayList);
        }
        a.y(this.f41218a, "Unexpected leading comma", 0, (String) null, 6, (Object) null);
        throw new i();
    }

    private final JsonElement g() {
        return (JsonElement) sk.b.b(new sk.a(new a(this, (d<? super a>) null)), Unit.f39065a);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00ca  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object h(sk.c<kotlin.Unit, kotlinx.serialization.json.JsonElement> r21, kotlin.coroutines.d<? super kotlinx.serialization.json.JsonElement> r22) {
        /*
            r20 = this;
            r0 = r20
            r1 = r22
            boolean r2 = r1 instanceof ao.o0.b
            if (r2 == 0) goto L_0x0017
            r2 = r1
            ao.o0$b r2 = (ao.o0.b) r2
            int r3 = r2.f41230w
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0017
            int r3 = r3 - r4
            r2.f41230w = r3
            goto L_0x001c
        L_0x0017:
            ao.o0$b r2 = new ao.o0$b
            r2.<init>(r0, r1)
        L_0x001c:
            java.lang.Object r1 = r2.f41228u
            java.lang.Object r3 = vk.d.f()
            int r4 = r2.f41230w
            r5 = 7
            r6 = 6
            r7 = 1
            r8 = 4
            if (r4 == 0) goto L_0x004d
            if (r4 != r7) goto L_0x0045
            java.lang.Object r4 = r2.f41227t
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r9 = r2.f41226s
            java.util.LinkedHashMap r9 = (java.util.LinkedHashMap) r9
            java.lang.Object r10 = r2.f41225r
            ao.o0 r10 = (ao.o0) r10
            java.lang.Object r11 = r2.f41224q
            sk.c r11 = (sk.c) r11
            sk.u.b(r1)
            r18 = r3
            r3 = r2
            r2 = r18
            goto L_0x00a6
        L_0x0045:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x004d:
            sk.u.b(r1)
            ao.a r1 = r0.f41218a
            byte r1 = r1.n(r6)
            ao.a r4 = r0.f41218a
            byte r4 = r4.E()
            if (r4 == r8) goto L_0x00ef
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            r10 = r0
            r9 = r4
            r4 = r3
            r3 = r2
            r2 = r1
            r1 = r21
        L_0x006a:
            ao.a r11 = r10.f41218a
            boolean r11 = r11.f()
            if (r11 == 0) goto L_0x00ce
            boolean r2 = r10.f41219b
            if (r2 == 0) goto L_0x007d
            ao.a r2 = r10.f41218a
            java.lang.String r2 = r2.s()
            goto L_0x0083
        L_0x007d:
            ao.a r2 = r10.f41218a
            java.lang.String r2 = r2.q()
        L_0x0083:
            ao.a r11 = r10.f41218a
            r12 = 5
            r11.n(r12)
            kotlin.Unit r11 = kotlin.Unit.f39065a
            r3.f41224q = r1
            r3.f41225r = r10
            r3.f41226s = r9
            r3.f41227t = r2
            r3.f41230w = r7
            java.lang.Object r11 = r1.a(r11, r3)
            if (r11 != r4) goto L_0x009c
            return r4
        L_0x009c:
            r18 = r11
            r11 = r1
            r1 = r18
            r19 = r4
            r4 = r2
            r2 = r19
        L_0x00a6:
            kotlinx.serialization.json.JsonElement r1 = (kotlinx.serialization.json.JsonElement) r1
            r9.put(r4, r1)
            ao.a r1 = r10.f41218a
            byte r1 = r1.m()
            if (r1 == r8) goto L_0x00ca
            if (r1 != r5) goto L_0x00b7
            r2 = r1
            goto L_0x00ce
        L_0x00b7:
            ao.a r12 = r10.f41218a
            r14 = 0
            r15 = 0
            r16 = 6
            r17 = 0
            java.lang.String r13 = "Expected end of the object or comma"
            ao.a.y(r12, r13, r14, r15, r16, r17)
            sk.i r1 = new sk.i
            r1.<init>()
            throw r1
        L_0x00ca:
            r4 = r2
            r2 = r1
            r1 = r11
            goto L_0x006a
        L_0x00ce:
            if (r2 != r6) goto L_0x00d6
            ao.a r1 = r10.f41218a
            r1.n(r5)
            goto L_0x00d8
        L_0x00d6:
            if (r2 == r8) goto L_0x00de
        L_0x00d8:
            kotlinx.serialization.json.JsonObject r1 = new kotlinx.serialization.json.JsonObject
            r1.<init>(r9)
            return r1
        L_0x00de:
            ao.a r2 = r10.f41218a
            r4 = 0
            r5 = 0
            r6 = 6
            r7 = 0
            java.lang.String r3 = "Unexpected trailing comma"
            ao.a.y(r2, r3, r4, r5, r6, r7)
            sk.i r1 = new sk.i
            r1.<init>()
            throw r1
        L_0x00ef:
            ao.a r2 = r0.f41218a
            r4 = 0
            r5 = 0
            r6 = 6
            r7 = 0
            java.lang.String r3 = "Unexpected leading comma"
            ao.a.y(r2, r3, r4, r5, r6, r7)
            sk.i r1 = new sk.i
            r1.<init>()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ao.o0.h(sk.c, kotlin.coroutines.d):java.lang.Object");
    }

    private final JsonElement i() {
        String str;
        byte n10 = this.f41218a.n((byte) 6);
        if (this.f41218a.E() != 4) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (true) {
                if (!this.f41218a.f()) {
                    break;
                }
                if (this.f41219b) {
                    str = this.f41218a.s();
                } else {
                    str = this.f41218a.q();
                }
                this.f41218a.n((byte) 5);
                linkedHashMap.put(str, e());
                n10 = this.f41218a.m();
                if (n10 != 4) {
                    if (n10 != 7) {
                        a.y(this.f41218a, "Expected end of the object or comma", 0, (String) null, 6, (Object) null);
                        throw new i();
                    }
                }
            }
            if (n10 == 6) {
                this.f41218a.n((byte) 7);
            } else if (n10 == 4) {
                a.y(this.f41218a, "Unexpected trailing comma", 0, (String) null, 6, (Object) null);
                throw new i();
            }
            return new JsonObject(linkedHashMap);
        }
        a.y(this.f41218a, "Unexpected leading comma", 0, (String) null, 6, (Object) null);
        throw new i();
    }

    /* access modifiers changed from: private */
    public final JsonPrimitive j(boolean z10) {
        String str;
        if (this.f41219b || !z10) {
            str = this.f41218a.s();
        } else {
            str = this.f41218a.q();
        }
        if (z10 || !Intrinsics.a(str, "null")) {
            return new o(str, z10);
        }
        return JsonNull.INSTANCE;
    }

    @NotNull
    public final JsonElement e() {
        JsonElement jsonElement;
        byte E = this.f41218a.E();
        if (E == 1) {
            return j(true);
        }
        if (E == 0) {
            return j(false);
        }
        if (E == 6) {
            int i10 = this.f41220c + 1;
            this.f41220c = i10;
            if (i10 == 200) {
                jsonElement = g();
            } else {
                jsonElement = i();
            }
            this.f41220c--;
            return jsonElement;
        } else if (E == 8) {
            return f();
        } else {
            a.y(this.f41218a, "Cannot begin reading element, unexpected token: " + E, 0, (String) null, 6, (Object) null);
            throw new i();
        }
    }
}
