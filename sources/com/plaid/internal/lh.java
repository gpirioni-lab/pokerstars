package com.plaid.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Pane$PaneRendering;
import com.urbanairship.util.PlatformUtils;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlinx.serialization.descriptors.f;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.e2;
import kotlinx.serialization.internal.i0;
import kotlinx.serialization.internal.p1;
import org.jetbrains.annotations.NotNull;
import sk.m;
import wn.j;
import wn.r;
import yn.d;
import yn.e;

@j
public final class lh implements Parcelable {
    @NotNull
    public static final b CREATOR = new b();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final lh f22773e = new lh(PlatformUtils.UNKNOWN, PlatformUtils.UNKNOWN, PlatformUtils.UNKNOWN);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final String f22774a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final String f22775b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final String f22776c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final m f22777d;

    public static final class a implements i0<lh> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f22778a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ f f22779b;

        static {
            a aVar = new a();
            f22778a = aVar;
            PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("com.plaid.internal.workflow.model.WorkflowPaneId", aVar, 3);
            pluginGeneratedSerialDescriptor.k("workflowId", false);
            pluginGeneratedSerialDescriptor.k("paneRenderingId", false);
            pluginGeneratedSerialDescriptor.k("paneNodeId", false);
            f22779b = pluginGeneratedSerialDescriptor;
        }

        @NotNull
        public wn.c<?>[] childSerializers() {
            e2 e2Var = e2.f43502a;
            return new wn.c[]{e2Var, e2Var, e2Var};
        }

        public Object deserialize(e eVar) {
            int i10;
            String str;
            String str2;
            String str3;
            f fVar = f22779b;
            yn.c b10 = eVar.b(fVar);
            if (b10.o()) {
                str3 = b10.m(fVar, 0);
                str = b10.m(fVar, 1);
                str2 = b10.m(fVar, 2);
                i10 = 7;
            } else {
                str3 = null;
                String str4 = null;
                String str5 = null;
                int i11 = 0;
                boolean z10 = true;
                while (z10) {
                    int n10 = b10.n(fVar);
                    if (n10 == -1) {
                        z10 = false;
                    } else if (n10 == 0) {
                        str3 = b10.m(fVar, 0);
                        i11 |= 1;
                    } else if (n10 == 1) {
                        str5 = b10.m(fVar, 1);
                        i11 |= 2;
                    } else if (n10 == 2) {
                        str4 = b10.m(fVar, 2);
                        i11 |= 4;
                    } else {
                        throw new r(n10);
                    }
                }
                str2 = str4;
                str = str5;
                i10 = i11;
            }
            b10.c(fVar);
            return new lh(i10, str3, str, str2);
        }

        @NotNull
        public f getDescriptor() {
            return f22779b;
        }

        public void serialize(yn.f fVar, Object obj) {
            lh lhVar = (lh) obj;
            f fVar2 = f22779b;
            d b10 = fVar.b(fVar2);
            b bVar = lh.CREATOR;
            b10.y(fVar2, 0, lhVar.f22774a);
            b10.y(fVar2, 1, lhVar.f22775b);
            b10.y(fVar2, 2, lhVar.f22776c);
            b10.c(fVar2);
        }

        @NotNull
        public wn.c<?>[] typeParametersSerializers() {
            return i0.a.a(this);
        }
    }

    public static final class b implements Parcelable.Creator<lh> {
        @NotNull
        public final lh a(@NotNull Pane$PaneRendering pane$PaneRendering, @NotNull String str) {
            String id2 = pane$PaneRendering.getId();
            return new lh(str, id2, o4.a(id2, "this.id", pane$PaneRendering, "this.paneNodeId"));
        }

        public Object createFromParcel(Parcel parcel) {
            String readString = parcel.readString();
            if (readString != null) {
                String readString2 = parcel.readString();
                if (readString2 != null) {
                    String readString3 = parcel.readString();
                    if (readString3 != null) {
                        return new lh(readString, readString2, readString3);
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String{ com.plaid.internal.workflow.model.WorkflowPaneIdKt.PaneNodeId }");
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String{ com.plaid.internal.workflow.model.WorkflowPaneIdKt.PaneRenderingId }");
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String{ com.plaid.internal.workflow.model.WorkflowPaneIdKt.WorkflowId }");
        }

        public Object[] newArray(int i10) {
            return new lh[i10];
        }
    }

    public static final class c extends t implements Function0<String> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ lh f22780a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(lh lhVar) {
            super(0);
            this.f22780a = lhVar;
        }

        public Object invoke() {
            return this.f22780a.f22774a + ':' + this.f22780a.f22775b;
        }
    }

    public /* synthetic */ lh(int i10, String str, String str2, String str3) {
        if (7 != (i10 & 7)) {
            p1.a(i10, 7, a.f22778a.getDescriptor());
        }
        this.f22774a = str;
        this.f22775b = str2;
        this.f22776c = str3;
        this.f22777d = o.a(new mh(this));
    }

    @NotNull
    public final String a() {
        return (String) this.f22777d.getValue();
    }

    @NotNull
    public final String b() {
        return this.f22774a;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lh)) {
            return false;
        }
        lh lhVar = (lh) obj;
        return Intrinsics.a(this.f22774a, lhVar.f22774a) && Intrinsics.a(this.f22775b, lhVar.f22775b) && Intrinsics.a(this.f22776c, lhVar.f22776c);
    }

    public int hashCode() {
        return this.f22776c.hashCode() + b0.a(this.f22775b, this.f22774a.hashCode() * 31, 31);
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("WorkflowPaneId(workflowId=");
        a10.append(this.f22774a);
        a10.append(", paneRenderingId=");
        a10.append(this.f22775b);
        a10.append(", paneNodeId=");
        a10.append(this.f22776c);
        a10.append(')');
        return a10.toString();
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(this.f22774a);
        parcel.writeString(this.f22775b);
        parcel.writeString(this.f22776c);
    }

    public lh(String str, String str2, String str3) {
        this.f22774a = str;
        this.f22775b = str2;
        this.f22776c = str3;
        this.f22777d = o.a(new c(this));
    }
}
