package m8;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimationDrawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import s9.i0;
import y7.q;
import y7.s;

@Metadata(bv = {}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\u0018\u0000 /2\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b-\u0010.J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J\u0018\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0016\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\bJ \u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J(\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0014\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\u00068\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010 R\u0016\u0010\u0012\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010!R\u0016\u0010$\u001a\u00020\"8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\n\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u00061"}, d2 = {"Lm8/a;", "Landroidx/recyclerview/widget/RecyclerView$o;", "Landroid/graphics/Canvas;", "canvas", "", "d", "Landroid/widget/ImageView;", "avatarView", "", "uriStr", "g", "Landroid/view/View;", "view", "Landroidx/recyclerview/widget/RecyclerView;", "parent", "e", "", "agentIsTyping", "agentAvatarUrl", "f", "c", "Landroidx/recyclerview/widget/RecyclerView$b0;", "state", "onDraw", "Landroid/graphics/Rect;", "outRect", "getItemOffsets", "b", "Landroid/view/View;", "typingIndicatorRoot", "Landroid/widget/ImageView;", "ellipsisView", "Z", "Ljava/lang/String;", "Landroid/graphics/drawable/AnimationDrawable;", "Landroid/graphics/drawable/AnimationDrawable;", "ellipsisDrawable", "", "h", "I", "currentDrawableIndex", "", "i", "J", "deltaTime", "<init>", "()V", "j", "a", "messaging_ui_release"}, k = 1, mv = {1, 6, 0})
public final class a extends RecyclerView.o {
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final C0263a f18708j = new C0263a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private View f18709b;

    /* renamed from: c  reason: collision with root package name */
    private ImageView f18710c;

    /* renamed from: d  reason: collision with root package name */
    private ImageView f18711d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f18712e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private String f18713f = "";

    /* renamed from: g  reason: collision with root package name */
    private AnimationDrawable f18714g;

    /* renamed from: h  reason: collision with root package name */
    private int f18715h;

    /* renamed from: i  reason: collision with root package name */
    private long f18716i;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\u0006R\u001a\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u0012\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lm8/a$a;", "", "", "TAG", "Ljava/lang/String;", "getTAG$annotations", "()V", "<init>", "messaging_ui_release"}, k = 1, mv = {1, 6, 0})
    /* renamed from: m8.a$a  reason: collision with other inner class name */
    public static final class C0263a {
        private C0263a() {
        }

        public /* synthetic */ C0263a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void d(Canvas canvas) {
        long uptimeMillis = SystemClock.uptimeMillis();
        long j10 = this.f18716i;
        AnimationDrawable animationDrawable = this.f18714g;
        AnimationDrawable animationDrawable2 = null;
        if (animationDrawable == null) {
            animationDrawable = null;
        }
        if (j10 + ((long) animationDrawable.getDuration(this.f18715h)) < uptimeMillis) {
            this.f18716i = uptimeMillis;
            int i10 = this.f18715h + 1;
            AnimationDrawable animationDrawable3 = this.f18714g;
            if (animationDrawable3 == null) {
                animationDrawable3 = null;
            }
            this.f18715h = i10 % animationDrawable3.getNumberOfFrames();
            ImageView imageView = this.f18711d;
            if (imageView == null) {
                imageView = null;
            }
            AnimationDrawable animationDrawable4 = this.f18714g;
            if (animationDrawable4 != null) {
                animationDrawable2 = animationDrawable4;
            }
            imageView.setImageDrawable(animationDrawable2.getFrame(this.f18715h));
        }
        this.f18709b.draw(canvas);
    }

    private final void e(View view, RecyclerView recyclerView) {
        if (view.getLayoutParams() == null) {
            view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        }
        view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), recyclerView.getPaddingLeft() + recyclerView.getPaddingRight(), view.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 0), recyclerView.getPaddingTop() + recyclerView.getPaddingBottom(), view.getLayoutParams().height));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    private final void g(ImageView imageView, String str) {
        if (TextUtils.isEmpty(str)) {
            imageView.setImageResource(s.lp_messaging_ui_ic_agent_avatar);
            imageView.setColorFilter(androidx.core.content.a.getColor(imageView.getContext(), q.agent_avatar_icon_color), PorterDuff.Mode.MULTIPLY);
            return;
        }
        imageView.setImageResource(s.lp_messaging_ui_ic_agent_avatar);
        imageView.setColorFilter((ColorFilter) null);
        i0.a(imageView.getContext()).p(str).p().x(new r9.a()).k(imageView);
    }

    public final void f(boolean z10, @NotNull String str) {
        this.f18712e = z10;
        this.f18713f = str;
        if (this.f18709b != null && z10) {
            ImageView imageView = this.f18710c;
            if (imageView == null) {
                imageView = null;
            }
            g(imageView, str);
        }
    }

    public void getItemOffsets(@NotNull Rect rect, @NotNull View view, @NotNull RecyclerView recyclerView, @NotNull RecyclerView.b0 b0Var) {
        super.getItemOffsets(rect, view, recyclerView, b0Var);
        if (recyclerView.getAdapter() != null) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            if (!this.f18712e || childAdapterPosition != recyclerView.getAdapter().getItemCount() - 1) {
                rect.bottom = 0;
            } else {
                rect.bottom = this.f18709b.getHeight() + 2;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r3v2, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onDraw(@org.jetbrains.annotations.NotNull android.graphics.Canvas r6, @org.jetbrains.annotations.NotNull androidx.recyclerview.widget.RecyclerView r7, @org.jetbrains.annotations.NotNull androidx.recyclerview.widget.RecyclerView.b0 r8) {
        /*
            r5 = this;
            super.onDraw(r6, r7, r8)
            androidx.recyclerview.widget.RecyclerView$h r8 = r7.getAdapter()
            if (r8 != 0) goto L_0x000a
            return
        L_0x000a:
            android.view.View r0 = r5.f18709b
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 != 0) goto L_0x0069
            android.content.Context r0 = r7.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            int r4 = y7.v.lpmessaging_ui_chat_bubble_agent_is_typing
            android.view.View r0 = r0.inflate(r4, r7, r2)
            r5.f18709b = r0
            int r4 = y7.t.lpui_agent_bubbleAvatar
            android.view.View r0 = r0.findViewById(r4)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r5.f18710c = r0
            java.lang.String r0 = r5.f18713f
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0035
            r0 = 1
            goto L_0x0036
        L_0x0035:
            r0 = 0
        L_0x0036:
            if (r0 == 0) goto L_0x0042
            android.widget.ImageView r0 = r5.f18710c
            if (r0 != 0) goto L_0x003d
            r0 = r3
        L_0x003d:
            java.lang.String r4 = r5.f18713f
            r5.g(r0, r4)
        L_0x0042:
            android.view.View r0 = r5.f18709b
            int r4 = y7.t.lpui_agent_is_typing_animated_indicator
            android.view.View r0 = r0.findViewById(r4)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r5.f18711d = r0
            if (r0 != 0) goto L_0x0051
            r0 = r3
        L_0x0051:
            android.graphics.drawable.Drawable r0 = r0.getDrawable()
            if (r0 == 0) goto L_0x0061
            android.graphics.drawable.AnimationDrawable r0 = (android.graphics.drawable.AnimationDrawable) r0
            r5.f18714g = r0
            android.view.View r0 = r5.f18709b
            r5.e(r0, r7)
            goto L_0x0069
        L_0x0061:
            java.lang.NullPointerException r6 = new java.lang.NullPointerException
            java.lang.String r7 = "null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable"
            r6.<init>(r7)
            throw r6
        L_0x0069:
            boolean r0 = r5.f18712e
            if (r0 != 0) goto L_0x0079
            android.widget.ImageView r6 = r5.f18711d
            if (r6 != 0) goto L_0x0072
            goto L_0x0073
        L_0x0072:
            r3 = r6
        L_0x0073:
            r6 = 8
            r3.setVisibility(r6)
            return
        L_0x0079:
            android.widget.ImageView r0 = r5.f18711d
            if (r0 != 0) goto L_0x007e
            r0 = r3
        L_0x007e:
            r0.setVisibility(r2)
            androidx.recyclerview.widget.RecyclerView$p r0 = r7.getLayoutManager()
            if (r0 == 0) goto L_0x0090
            int r8 = r8.getItemCount()
            int r8 = r8 - r1
            android.view.View r3 = r0.findViewByPosition(r8)
        L_0x0090:
            if (r3 == 0) goto L_0x00a4
            r6.save()
            r8 = 0
            int r0 = r3.getBottom()
            float r0 = (float) r0
            r6.translate(r8, r0)
            r5.d(r6)
            r6.restore()
        L_0x00a4:
            r7.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m8.a.onDraw(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView, androidx.recyclerview.widget.RecyclerView$b0):void");
    }
}
