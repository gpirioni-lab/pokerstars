package com.arasthel.spannedgridlayoutmanager;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000 o2\u00020\u0001:\u0005\u000310/<B\u0017\u0012\u0006\u0010q\u001a\u00020m\u0012\u0006\u0010s\u001a\u00020\u0002¢\u0006\u0004\bw\u0010xJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u001c\u0010\f\u001a\u00020\u000b2\n\u0010\b\u001a\u00060\u0006R\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0014J\u0018\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0014J$\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\n\u0010\b\u001a\u00060\u0006R\u00020\u0007H\u0014J$\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\n\u0010\b\u001a\u00060\u0006R\u00020\u0007H\u0014J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014J\u001c\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\n\u0010\b\u001a\u00060\u0006R\u00020\u0007H\u0014J\u001c\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\n\u0010\b\u001a\u00060\u0006R\u00020\u0007H\u0014J\u001c\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\n\u0010\b\u001a\u00060\u0006R\u00020\u0007H\u0014J\u0018\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0014J\u0010\u0010\u001b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u001c\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u001d\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u001e\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u001f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010 \u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\"\u001a\u00020!H\u0016J\b\u0010#\u001a\u00020!H\u0016J$\u0010%\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u00022\n\u0010\b\u001a\u00060\u0006R\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J$\u0010'\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u00022\n\u0010\b\u001a\u00060\u0006R\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J$\u0010)\u001a\u00020\u00022\u0006\u0010(\u001a\u00020\u00022\n\u0010\b\u001a\u00060\u0006R\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0014J\u0018\u0010+\u001a\u00020\u00022\u0006\u0010*\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0014J\u0010\u0010,\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002H\u0016J \u0010.\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0002H\u0016J$\u0010/\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\n\u0010\b\u001a\u00060\u0006R\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0014J\u0014\u00100\u001a\u00020\u000b2\n\u0010\b\u001a\u00060\u0006R\u00020\u0007H\u0014J\u0014\u00101\u001a\u00020\u000b2\n\u0010\b\u001a\u00060\u0006R\u00020\u0007H\u0014J\u0010\u00103\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u000eH\u0016J\u0010\u00104\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u000eH\u0016J\u0010\u00105\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u000eH\u0016J\u0010\u00106\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u000eH\u0016J\u0010\u00107\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u000eH\u0016J\u0010\u00108\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u000eH\u0016J\b\u00109\u001a\u00020\u0002H\u0014J\b\u0010:\u001a\u00020\u0002H\u0014J\u0010\u0010;\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u000eH\u0014J\u0010\u0010<\u001a\u00020\u00022\u0006\u00102\u001a\u00020\u000eH\u0014J\n\u0010>\u001a\u0004\u0018\u00010=H\u0016J\u0010\u0010?\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020=H\u0016R\"\u0010D\u001a\u00020\u00028\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010K\u001a\u00020E8\u0004@\u0004X.¢\u0006\u0012\n\u0004\b1\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR\"\u0010N\u001a\u00020\u00028\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b0\u0010\u001a\u001a\u0004\bL\u0010A\"\u0004\bM\u0010CR\"\u0010Q\u001a\u00020\u00028\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b/\u0010\u001a\u001a\u0004\bO\u0010A\"\u0004\bP\u0010CR&\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020S0R8\u0004X\u0004¢\u0006\f\n\u0004\b<\u0010T\u001a\u0004\bU\u0010VR$\u0010]\u001a\u0004\u0018\u00010\u00028\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\bU\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010c\u001a\u00020!8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b;\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR.\u0010l\u001a\u0004\u0018\u00010d2\b\u0010e\u001a\u0004\u0018\u00010d8\u0006@FX\u000e¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u0017\u0010q\u001a\u00020m8\u0006¢\u0006\f\n\u0004\bO\u0010n\u001a\u0004\bo\u0010pR\u0017\u0010s\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bL\u0010\u001a\u001a\u0004\br\u0010AR\u0014\u0010t\u001a\u00020\u00028VX\u0004¢\u0006\u0006\u001a\u0004\bf\u0010AR\u0011\u0010v\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bu\u0010A¨\u0006y"}, d2 = {"Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager;", "Landroidx/recyclerview/widget/RecyclerView$p;", "", "a", "Landroidx/recyclerview/widget/RecyclerView$q;", "generateDefaultLayoutParams", "Landroidx/recyclerview/widget/RecyclerView$w;", "Landroidx/recyclerview/widget/RecyclerView;", "recycler", "Landroidx/recyclerview/widget/RecyclerView$b0;", "state", "", "onLayoutChildren", "position", "Landroid/view/View;", "view", "w", "t", "Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$b;", "direction", "u", "v", "H", "z", "y", "x", "I", "computeVerticalScrollOffset", "computeHorizontalScrollOffset", "computeVerticalScrollExtent", "computeHorizontalScrollExtent", "computeVerticalScrollRange", "computeHorizontalScrollRange", "", "canScrollVertically", "canScrollHorizontally", "dx", "scrollHorizontallyBy", "dy", "scrollVerticallyBy", "delta", "scrollBy", "distance", "A", "scrollToPosition", "recyclerView", "smoothScrollToPosition", "d", "c", "b", "child", "getDecoratedMeasuredWidth", "getDecoratedMeasuredHeight", "getDecoratedTop", "getDecoratedRight", "getDecoratedLeft", "getDecoratedBottom", "m", "l", "g", "e", "Landroid/os/Parcelable;", "onSaveInstanceState", "onRestoreInstanceState", "p", "()I", "F", "(I)V", "scroll", "Lcom/arasthel/spannedgridlayoutmanager/e;", "Lcom/arasthel/spannedgridlayoutmanager/e;", "o", "()Lcom/arasthel/spannedgridlayoutmanager/e;", "E", "(Lcom/arasthel/spannedgridlayoutmanager/e;)V", "rectsHelper", "j", "C", "layoutStart", "i", "B", "layoutEnd", "", "Landroid/graphics/Rect;", "Ljava/util/Map;", "f", "()Ljava/util/Map;", "childFrames", "Ljava/lang/Integer;", "n", "()Ljava/lang/Integer;", "D", "(Ljava/lang/Integer;)V", "pendingScrollToPosition", "Z", "getItemOrderIsStable", "()Z", "setItemOrderIsStable", "(Z)V", "itemOrderIsStable", "Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$e;", "newValue", "h", "Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$e;", "r", "()Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$e;", "G", "(Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$e;)V", "spanSizeLookup", "Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$c;", "Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$c;", "k", "()Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$c;", "orientation", "s", "spans", "firstVisiblePosition", "q", "size", "<init>", "(Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$c;I)V", "spannedgridlayoutmanager_release"}, k = 1, mv = {1, 4, 0})
public class SpannedGridLayoutManager extends RecyclerView.p {

    /* renamed from: k  reason: collision with root package name */
    public static final a f8798k = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private int f8799a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    protected e f8800b;

    /* renamed from: c  reason: collision with root package name */
    private int f8801c;

    /* renamed from: d  reason: collision with root package name */
    private int f8802d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Map<Integer, Rect> f8803e = new LinkedHashMap();

    /* renamed from: f  reason: collision with root package name */
    private Integer f8804f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f8805g;

    /* renamed from: h  reason: collision with root package name */
    private e f8806h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final c f8807i;

    /* renamed from: j  reason: collision with root package name */
    private final int f8808j;

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$a;", "", "", "message", "", "a", "", "DEBUG", "Z", "TAG", "Ljava/lang/String;", "<init>", "()V", "spannedgridlayoutmanager_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@NotNull String str) {
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$b;", "", "<init>", "(Ljava/lang/String;I)V", "START", "END", "spannedgridlayoutmanager_release"}, k = 1, mv = {1, 4, 0})
    public enum b {
        START,
        END
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$c;", "", "<init>", "(Ljava/lang/String;I)V", "VERTICAL", "HORIZONTAL", "spannedgridlayoutmanager_release"}, k = 1, mv = {1, 4, 0})
    public enum c {
        VERTICAL,
        HORIZONTAL
    }

    @Metadata(bv = {}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016R\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$d;", "Landroid/os/Parcelable;", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "describeContents", "a", "I", "()I", "firstVisibleItem", "<init>", "(I)V", "b", "spannedgridlayoutmanager_release"}, k = 1, mv = {1, 4, 0})
    public static final class d implements Parcelable {
        @NotNull
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* renamed from: b  reason: collision with root package name */
        public static final b f8809b = new b((DefaultConstructorMarker) null);

        /* renamed from: a  reason: collision with root package name */
        private final int f8810a;

        @Metadata(bv = {}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$d$a", "Landroid/os/Parcelable$Creator;", "Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$d;", "Landroid/os/Parcel;", "source", "a", "", "size", "", "b", "(I)[Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$d;", "spannedgridlayoutmanager_release"}, k = 1, mv = {1, 4, 0})
        public static final class a implements Parcelable.Creator<d> {
            a() {
            }

            @NotNull
            /* renamed from: a */
            public d createFromParcel(@NotNull Parcel parcel) {
                return new d(parcel.readInt());
            }

            @NotNull
            /* renamed from: b */
            public d[] newArray(int i10) {
                return new d[i10];
            }
        }

        @Metadata(bv = {}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$d$b;", "", "Landroid/os/Parcelable$Creator;", "Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$d;", "CREATOR", "Landroid/os/Parcelable$Creator;", "<init>", "()V", "spannedgridlayoutmanager_release"}, k = 1, mv = {1, 4, 0})
        public static final class b {
            private b() {
            }

            public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public d(int i10) {
            this.f8810a = i10;
        }

        public final int a() {
            return this.f8810a;
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(@NotNull Parcel parcel, int i10) {
            parcel.writeInt(this.f8810a);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0019\u0010\u0017J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0014R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\tR\"\u0010\u0011\u001a\u00020\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R0\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$e;", "", "", "position", "Lcom/arasthel/spannedgridlayoutmanager/f;", "c", "b", "a", "Landroid/util/SparseArray;", "Landroid/util/SparseArray;", "cache", "", "Z", "getUsesCache", "()Z", "setUsesCache", "(Z)V", "usesCache", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "getLookupFunction", "()Lkotlin/jvm/functions/Function1;", "setLookupFunction", "(Lkotlin/jvm/functions/Function1;)V", "lookupFunction", "<init>", "spannedgridlayoutmanager_release"}, k = 1, mv = {1, 4, 0})
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        private SparseArray<f> f8811a = new SparseArray<>();

        /* renamed from: b  reason: collision with root package name */
        private boolean f8812b;

        /* renamed from: c  reason: collision with root package name */
        private Function1<? super Integer, f> f8813c;

        public e(Function1<? super Integer, f> function1) {
            this.f8813c = function1;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
            r2 = r0.invoke(java.lang.Integer.valueOf(r2));
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final com.arasthel.spannedgridlayoutmanager.f c(int r2) {
            /*
                r1 = this;
                kotlin.jvm.functions.Function1<? super java.lang.Integer, com.arasthel.spannedgridlayoutmanager.f> r0 = r1.f8813c
                if (r0 == 0) goto L_0x0011
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                java.lang.Object r2 = r0.invoke(r2)
                com.arasthel.spannedgridlayoutmanager.f r2 = (com.arasthel.spannedgridlayoutmanager.f) r2
                if (r2 == 0) goto L_0x0011
                goto L_0x0015
            L_0x0011:
                com.arasthel.spannedgridlayoutmanager.f r2 = r1.a()
            L_0x0015:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.arasthel.spannedgridlayoutmanager.SpannedGridLayoutManager.e.c(int):com.arasthel.spannedgridlayoutmanager.f");
        }

        /* access modifiers changed from: protected */
        @NotNull
        public f a() {
            return new f(1, 1);
        }

        @NotNull
        public final f b(int i10) {
            if (!this.f8812b) {
                return c(i10);
            }
            f fVar = this.f8811a.get(i10);
            if (fVar != null) {
                return fVar;
            }
            f c10 = c(i10);
            this.f8811a.put(i10, c10);
            return c10;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0014¨\u0006\u0007"}, d2 = {"com/arasthel/spannedgridlayoutmanager/SpannedGridLayoutManager$f", "Landroidx/recyclerview/widget/m;", "", "targetPosition", "Landroid/graphics/PointF;", "computeScrollVectorForPosition", "getVerticalSnapPreference", "spannedgridlayoutmanager_release"}, k = 1, mv = {1, 4, 0})
    public static final class f extends m {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SpannedGridLayoutManager f8814a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ RecyclerView f8815b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(SpannedGridLayoutManager spannedGridLayoutManager, RecyclerView recyclerView, Context context) {
            super(context);
            this.f8814a = spannedGridLayoutManager;
            this.f8815b = recyclerView;
        }

        public PointF computeScrollVectorForPosition(int i10) {
            int i11;
            if (getChildCount() == 0) {
                return null;
            }
            if (i10 < this.f8814a.h()) {
                i11 = -1;
            } else {
                i11 = 1;
            }
            return new PointF(0.0f, (float) i11);
        }

        /* access modifiers changed from: protected */
        public int getVerticalSnapPreference() {
            return -1;
        }
    }

    public SpannedGridLayoutManager(@NotNull c cVar, int i10) {
        this.f8807i = cVar;
        this.f8808j = i10;
        if (i10 < 1) {
            throw new a(i10);
        }
    }

    private final int a() {
        if (getChildCount() == 0) {
            return 0;
        }
        return h();
    }

    /* access modifiers changed from: protected */
    public int A(int i10, @NotNull RecyclerView.b0 b0Var) {
        int d10 = this.f8802d + this.f8800b.d() + l();
        int i11 = this.f8799a - i10;
        this.f8799a = i11;
        if (i11 < 0) {
            i10 += i11;
            this.f8799a = 0;
        }
        if (this.f8799a + q() > d10 && h() + getChildCount() + this.f8808j >= b0Var.b()) {
            i10 -= (d10 - this.f8799a) - q();
            this.f8799a = d10 - q();
        }
        if (this.f8807i == c.VERTICAL) {
            offsetChildrenVertical(i10);
        } else {
            offsetChildrenHorizontal(i10);
        }
        return i10;
    }

    /* access modifiers changed from: protected */
    public final void B(int i10) {
        this.f8802d = i10;
    }

    /* access modifiers changed from: protected */
    public final void C(int i10) {
        this.f8801c = i10;
    }

    /* access modifiers changed from: protected */
    public final void D(Integer num) {
        this.f8804f = num;
    }

    /* access modifiers changed from: protected */
    public final void E(@NotNull e eVar) {
        this.f8800b = eVar;
    }

    /* access modifiers changed from: protected */
    public final void F(int i10) {
        this.f8799a = i10;
    }

    public final void G(e eVar) {
        this.f8806h = eVar;
        requestLayout();
    }

    /* access modifiers changed from: protected */
    public void H(@NotNull View view) {
        int g10 = g(view) + this.f8799a + m();
        if (g10 < this.f8801c) {
            this.f8801c = g10;
        }
        int d10 = g10 + this.f8800b.d();
        if (d10 > this.f8802d) {
            this.f8802d = d10;
        }
    }

    /* access modifiers changed from: protected */
    public void I(@NotNull View view, @NotNull b bVar) {
        int g10 = g(view) + this.f8799a;
        int e10 = e(view) + this.f8799a;
        if (bVar == b.END) {
            this.f8801c = m() + e10;
        } else if (bVar == b.START) {
            this.f8802d = m() + g10;
        }
    }

    /* access modifiers changed from: protected */
    public void b(@NotNull RecyclerView.w wVar) {
        int q10 = this.f8799a + q();
        int d10 = this.f8802d / this.f8800b.d();
        int d11 = q10 / this.f8800b.d();
        if (d10 <= d11) {
            while (true) {
                Set<Number> set = this.f8800b.f().get(Integer.valueOf(d10));
                if (set != null) {
                    for (Number intValue : set) {
                        int intValue2 = intValue.intValue();
                        if (findViewByPosition(intValue2) == null) {
                            u(intValue2, b.END, wVar);
                        }
                    }
                }
                if (d10 != d11) {
                    d10++;
                } else {
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void c(@NotNull RecyclerView.w wVar) {
        int m10 = (this.f8799a - m()) / this.f8800b.d();
        int q10 = (((this.f8799a + q()) - m()) / this.f8800b.d()) - 1;
        if (q10 >= m10) {
            while (true) {
                for (Number intValue : z.F0(this.f8800b.a(q10))) {
                    int intValue2 = intValue.intValue();
                    if (findViewByPosition(intValue2) == null) {
                        u(intValue2, b.START, wVar);
                    }
                }
                if (q10 != m10) {
                    q10--;
                } else {
                    return;
                }
            }
        }
    }

    public boolean canScrollHorizontally() {
        return this.f8807i == c.HORIZONTAL;
    }

    public boolean canScrollVertically() {
        return this.f8807i == c.VERTICAL;
    }

    public int computeHorizontalScrollExtent(@NotNull RecyclerView.b0 b0Var) {
        return getChildCount();
    }

    public int computeHorizontalScrollOffset(@NotNull RecyclerView.b0 b0Var) {
        return a();
    }

    public int computeHorizontalScrollRange(@NotNull RecyclerView.b0 b0Var) {
        return b0Var.b();
    }

    public int computeVerticalScrollExtent(@NotNull RecyclerView.b0 b0Var) {
        return getChildCount();
    }

    public int computeVerticalScrollOffset(@NotNull RecyclerView.b0 b0Var) {
        return a();
    }

    public int computeVerticalScrollRange(@NotNull RecyclerView.b0 b0Var) {
        return b0Var.b();
    }

    /* access modifiers changed from: protected */
    public void d(@NotNull b bVar, @NotNull RecyclerView.w wVar, @NotNull RecyclerView.b0 b0Var) {
        if (bVar == b.END) {
            b(wVar);
        } else {
            c(wVar);
        }
    }

    /* access modifiers changed from: protected */
    public int e(@NotNull View view) {
        if (this.f8807i == c.VERTICAL) {
            return getDecoratedBottom(view);
        }
        return getDecoratedRight(view);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final Map<Integer, Rect> f() {
        return this.f8803e;
    }

    /* access modifiers changed from: protected */
    public int g(@NotNull View view) {
        if (this.f8807i == c.VERTICAL) {
            return getDecoratedTop(view);
        }
        return getDecoratedLeft(view);
    }

    @NotNull
    public RecyclerView.q generateDefaultLayoutParams() {
        return new RecyclerView.q(-1, -2);
    }

    public int getDecoratedBottom(@NotNull View view) {
        int position = getPosition(view);
        int topDecorationHeight = getTopDecorationHeight(view) + getBottomDecorationHeight(view);
        Rect rect = this.f8803e.get(Integer.valueOf(position));
        if (rect == null) {
            Intrinsics.j();
        }
        int i10 = rect.bottom + topDecorationHeight;
        if (this.f8807i == c.VERTICAL) {
            return i10 - (this.f8799a - m());
        }
        return i10;
    }

    public int getDecoratedLeft(@NotNull View view) {
        int position = getPosition(view);
        int leftDecorationWidth = getLeftDecorationWidth(view);
        Rect rect = this.f8803e.get(Integer.valueOf(position));
        if (rect == null) {
            Intrinsics.j();
        }
        int i10 = rect.left + leftDecorationWidth;
        if (this.f8807i == c.HORIZONTAL) {
            return i10 - this.f8799a;
        }
        return i10;
    }

    public int getDecoratedMeasuredHeight(@NotNull View view) {
        Rect rect = this.f8803e.get(Integer.valueOf(getPosition(view)));
        if (rect == null) {
            Intrinsics.j();
        }
        return rect.height();
    }

    public int getDecoratedMeasuredWidth(@NotNull View view) {
        Rect rect = this.f8803e.get(Integer.valueOf(getPosition(view)));
        if (rect == null) {
            Intrinsics.j();
        }
        return rect.width();
    }

    public int getDecoratedRight(@NotNull View view) {
        int position = getPosition(view);
        int leftDecorationWidth = getLeftDecorationWidth(view) + getRightDecorationWidth(view);
        Rect rect = this.f8803e.get(Integer.valueOf(position));
        if (rect == null) {
            Intrinsics.j();
        }
        int i10 = rect.right + leftDecorationWidth;
        if (this.f8807i == c.HORIZONTAL) {
            return i10 - (this.f8799a - m());
        }
        return i10;
    }

    public int getDecoratedTop(@NotNull View view) {
        int position = getPosition(view);
        int topDecorationHeight = getTopDecorationHeight(view);
        Rect rect = this.f8803e.get(Integer.valueOf(position));
        if (rect == null) {
            Intrinsics.j();
        }
        int i10 = rect.top + topDecorationHeight;
        if (this.f8807i == c.VERTICAL) {
            return i10 - this.f8799a;
        }
        return i10;
    }

    public int h() {
        if (getChildCount() == 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        if (childAt == null) {
            Intrinsics.j();
        }
        return getPosition(childAt);
    }

    /* access modifiers changed from: protected */
    public final int i() {
        return this.f8802d;
    }

    /* access modifiers changed from: protected */
    public final int j() {
        return this.f8801c;
    }

    @NotNull
    public final c k() {
        return this.f8807i;
    }

    /* access modifiers changed from: protected */
    public int l() {
        if (this.f8807i == c.VERTICAL) {
            return getPaddingBottom();
        }
        return getPaddingRight();
    }

    /* access modifiers changed from: protected */
    public int m() {
        if (this.f8807i == c.VERTICAL) {
            return getPaddingTop();
        }
        return getPaddingLeft();
    }

    /* access modifiers changed from: protected */
    public final Integer n() {
        return this.f8804f;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final e o() {
        return this.f8800b;
    }

    public void onLayoutChildren(@NotNull RecyclerView.w wVar, @NotNull RecyclerView.b0 b0Var) {
        int i10;
        f fVar;
        this.f8800b = new e(this, this.f8807i);
        int m10 = m();
        this.f8801c = m10;
        int i11 = this.f8799a;
        if (i11 != 0) {
            i10 = ((i11 - m10) / this.f8800b.d()) * this.f8800b.d();
        } else {
            i10 = l();
        }
        this.f8802d = i10;
        this.f8803e.clear();
        detachAndScrapAttachedViews(wVar);
        System.currentTimeMillis();
        int b10 = b0Var.b();
        boolean z10 = false;
        for (int i12 = 0; i12 < b10; i12++) {
            e eVar = this.f8806h;
            if (eVar == null || (fVar = eVar.b(i12)) == null) {
                fVar = new f(1, 1);
            }
            this.f8800b.h(i12, this.f8800b.b(i12, fVar));
        }
        Integer num = this.f8804f;
        if (!(getItemCount() == 0 || num == null || num.intValue() < this.f8808j)) {
            Map<Integer, Set<Integer>> f10 = this.f8800b.f();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry next : f10.entrySet()) {
                if (((Set) next.getValue()).contains(num)) {
                    linkedHashMap.put(next.getKey(), next.getValue());
                }
            }
            Integer num2 = (Integer) z.i0(linkedHashMap.keySet());
            if (num2 != null) {
                this.f8799a = m() + (num2.intValue() * this.f8800b.d());
            }
            this.f8804f = null;
        }
        b bVar = b.END;
        d(bVar, wVar, b0Var);
        z(bVar, wVar);
        int q10 = ((this.f8799a + q()) - this.f8802d) - l();
        IntRange r10 = m.r(0, getChildCount());
        ArrayList arrayList = new ArrayList(s.u(r10, 10));
        Iterator it = r10.iterator();
        while (it.hasNext()) {
            View childAt = getChildAt(((h0) it).nextInt());
            if (childAt == null) {
                Intrinsics.j();
            }
            arrayList.add(Integer.valueOf(getPosition(childAt)));
        }
        boolean contains = arrayList.contains(Integer.valueOf(getItemCount() - 1));
        if (getItemCount() == 0 || (h() == 0 && contains)) {
            z10 = true;
        }
        if (!z10 && q10 > 0) {
            A(q10, b0Var);
            if (q10 > 0) {
                c(wVar);
            } else {
                b(wVar);
            }
        }
    }

    public void onRestoreInstanceState(@NotNull Parcelable parcelable) {
        f8798k.a("Restoring state");
        if (!(parcelable instanceof d)) {
            parcelable = null;
        }
        d dVar = (d) parcelable;
        if (dVar != null) {
            scrollToPosition(dVar.a());
        }
    }

    public Parcelable onSaveInstanceState() {
        if (!this.f8805g || getChildCount() <= 0) {
            return null;
        }
        a aVar = f8798k;
        aVar.a("Saving first visible position: " + h());
        return new d(h());
    }

    /* access modifiers changed from: protected */
    public final int p() {
        return this.f8799a;
    }

    public final int q() {
        return this.f8807i == c.VERTICAL ? getHeight() : getWidth();
    }

    public final e r() {
        return this.f8806h;
    }

    public final int s() {
        return this.f8808j;
    }

    /* access modifiers changed from: protected */
    public int scrollBy(int i10, @NotNull RecyclerView.w wVar, @NotNull RecyclerView.b0 b0Var) {
        boolean z10;
        b bVar;
        if (i10 == 0) {
            return 0;
        }
        boolean z11 = true;
        if (h() < 0 || this.f8799a <= 0 || i10 >= 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (h() + getChildCount() > b0Var.b() || this.f8799a + q() >= this.f8802d + this.f8800b.d() + l()) {
            z11 = false;
        }
        if (!z10 && !z11) {
            return 0;
        }
        int A = A(-i10, b0Var);
        if (i10 > 0) {
            bVar = b.END;
        } else {
            bVar = b.START;
        }
        z(bVar, wVar);
        d(bVar, wVar, b0Var);
        return -A;
    }

    public int scrollHorizontallyBy(int i10, @NotNull RecyclerView.w wVar, @NotNull RecyclerView.b0 b0Var) {
        return scrollBy(i10, wVar, b0Var);
    }

    public void scrollToPosition(int i10) {
        this.f8804f = Integer.valueOf(i10);
        requestLayout();
    }

    public int scrollVerticallyBy(int i10, @NotNull RecyclerView.w wVar, @NotNull RecyclerView.b0 b0Var) {
        return scrollBy(i10, wVar, b0Var);
    }

    public void smoothScrollToPosition(@NotNull RecyclerView recyclerView, @NotNull RecyclerView.b0 b0Var, int i10) {
        f fVar = new f(this, recyclerView, recyclerView.getContext());
        fVar.setTargetPosition(i10);
        startSmoothScroll(fVar);
    }

    /* access modifiers changed from: protected */
    public void t(int i10, @NotNull View view) {
        Rect rect = this.f8803e.get(Integer.valueOf(i10));
        if (rect != null) {
            int i11 = this.f8799a;
            int m10 = m();
            if (this.f8807i == c.VERTICAL) {
                layoutDecorated(view, rect.left + getPaddingLeft(), (rect.top - i11) + m10, rect.right + getPaddingLeft(), (rect.bottom - i11) + m10);
            } else {
                layoutDecorated(view, (rect.left - i11) + m10, rect.top + getPaddingTop(), (rect.right - i11) + m10, rect.bottom + getPaddingTop());
            }
        }
        H(view);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public View u(int i10, @NotNull b bVar, @NotNull RecyclerView.w wVar) {
        View v10 = v(i10, bVar, wVar);
        if (bVar == b.END) {
            addView(v10);
        } else {
            addView(v10, 0);
        }
        return v10;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public View v(int i10, @NotNull b bVar, @NotNull RecyclerView.w wVar) {
        View p10 = wVar.p(i10);
        w(i10, p10);
        t(i10, p10);
        return p10;
    }

    /* access modifiers changed from: protected */
    public void w(int i10, @NotNull View view) {
        f fVar;
        int i11;
        e eVar = this.f8800b;
        int d10 = eVar.d();
        int d11 = eVar.d();
        e eVar2 = this.f8806h;
        if (eVar2 == null || (fVar = eVar2.b(i10)) == null) {
            fVar = new f(1, 1);
        }
        if (this.f8807i == c.HORIZONTAL) {
            i11 = fVar.a();
        } else {
            i11 = fVar.b();
        }
        if (i11 > this.f8808j || i11 < 1) {
            throw new b(i11, this.f8808j);
        }
        Rect b10 = eVar.b(i10, fVar);
        int i12 = b10.left * d10;
        int i13 = b10.right * d10;
        int i14 = b10.top * d11;
        int i15 = b10.bottom * d11;
        Rect rect = new Rect();
        calculateItemDecorationsForChild(view, rect);
        int i16 = ((i13 - i12) - rect.left) - rect.right;
        int i17 = ((i15 - i14) - rect.top) - rect.bottom;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = i16;
        layoutParams.height = i17;
        measureChildWithMargins(view, i16, i17);
        this.f8803e.put(Integer.valueOf(i10), new Rect(i12, i14, i13, i15));
    }

    /* access modifiers changed from: protected */
    public void x(@NotNull b bVar, @NotNull RecyclerView.w wVar) {
        int childCount = getChildCount();
        int q10 = q() + l();
        ArrayList<View> arrayList = new ArrayList<>();
        while (true) {
            childCount--;
            if (childCount < 0) {
                break;
            }
            View childAt = getChildAt(childCount);
            if (childAt == null) {
                Intrinsics.j();
            }
            if (g(childAt) > q10) {
                arrayList.add(childAt);
            }
        }
        for (View view : arrayList) {
            removeAndRecycleView(view, wVar);
            I(view, bVar);
        }
    }

    /* access modifiers changed from: protected */
    public void y(@NotNull b bVar, @NotNull RecyclerView.w wVar) {
        int childCount = getChildCount();
        int m10 = m();
        ArrayList<View> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt == null) {
                Intrinsics.j();
            }
            if (e(childAt) < m10) {
                arrayList.add(childAt);
            }
        }
        for (View view : arrayList) {
            removeAndRecycleView(view, wVar);
            I(view, bVar);
        }
    }

    /* access modifiers changed from: protected */
    public void z(@NotNull b bVar, @NotNull RecyclerView.w wVar) {
        if (bVar == b.END) {
            y(bVar, wVar);
        } else {
            x(bVar, wVar);
        }
    }
}
