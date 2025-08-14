package com.sumsub.ml.facedetector.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0003B\u0011\b\u0002\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/sumsub/ml/facedetector/models/d;", "", "", "a", "F", "b", "()F", "minConfidence", "", "I", "()I", "maxNumberOfFaces", "Lcom/sumsub/ml/facedetector/models/d$a;", "builder", "<init>", "(Lcom/sumsub/ml/facedetector/models/d$a;)V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final float f32598a;

    /* renamed from: b  reason: collision with root package name */
    private final int f32599b;

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \n2\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0011\u0010\rJ\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u0004\u001a\u00020\u0007R*\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00028\u0006@BX\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\t\u0012\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR$\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00058\u0006@BX\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/sumsub/ml/facedetector/models/d$a;", "", "", "minConfidence", "a", "", "maxNumberOfFaces", "Lcom/sumsub/ml/facedetector/models/d;", "<set-?>", "F", "c", "()F", "getMinConfidence$annotations", "()V", "b", "I", "()I", "<init>", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final C0511a f32600c = new C0511a((DefaultConstructorMarker) null);

        /* renamed from: a  reason: collision with root package name */
        private float f32601a = 0.5f;

        /* renamed from: b  reason: collision with root package name */
        private int f32602b = -1;

        @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¨\u0006\b"}, d2 = {"Lcom/sumsub/ml/facedetector/models/d$a$a;", "", "Lcom/sumsub/ml/facedetector/models/d;", "options", "", "a", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
        /* renamed from: com.sumsub.ml.facedetector.models.d$a$a  reason: collision with other inner class name */
        public static final class C0511a {
            private C0511a() {
            }

            public /* synthetic */ C0511a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* access modifiers changed from: private */
            public final void a(d dVar) {
                boolean z10 = true;
                if (dVar.a() != 0 && dVar.a() >= -1) {
                    if (dVar.b() < 0.0f || dVar.b() > 1.0f) {
                        z10 = false;
                    }
                    if (!z10) {
                        throw new IllegalArgumentException("MinConfidence must be between 0 and 1".toString());
                    }
                    return;
                }
                throw new IllegalArgumentException(("MaxNumberOfFaces must be greater than 0 or -1, maxNumberOfFaces: " + dVar.a()).toString());
            }
        }

        @NotNull
        public final a a(float f10) {
            this.f32601a = f10;
            return this;
        }

        public final int b() {
            return this.f32602b;
        }

        public final float c() {
            return this.f32601a;
        }

        @NotNull
        public final a a(int i10) {
            this.f32602b = i10;
            return this;
        }

        @NotNull
        public final d a() {
            d dVar = new d(this, (DefaultConstructorMarker) null);
            f32600c.a(dVar);
            return dVar;
        }
    }

    private d(a aVar) {
        this.f32598a = aVar.c();
        this.f32599b = aVar.b();
    }

    public /* synthetic */ d(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    public final int a() {
        return this.f32599b;
    }

    public final float b() {
        return this.f32598a;
    }
}
