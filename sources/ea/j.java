package ea;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.n0;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.MapsInitializer;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.liveperson.lp_structured_content.ui.customlayout.RoundedCornersLayout;
import com.liveperson.lp_structured_content.ui.quickreplies.QuickRepliesControl;
import com.liveperson.lp_structured_content.ui.viewpager.CustomViewPager;
import java.util.List;
import u9.d;
import u9.e;
import u9.f;
import u9.g;
import u9.h;
import w9.c;

public class j extends b {

    /* renamed from: g  reason: collision with root package name */
    private ViewGroup f25185g = null;

    /* renamed from: h  reason: collision with root package name */
    private da.a f25186h;

    class a implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ MapView f25187a;

        a(MapView mapView) {
            this.f25187a = mapView;
        }

        public boolean onPreDraw() {
            ViewGroup.LayoutParams layoutParams = this.f25187a.getLayoutParams();
            ba.a aVar = ba.a.f20422b;
            aVar.b("ViewBuilderVisitor", "onGlobalLayout: map dimensions: Height= " + this.f25187a.getHeight() + ", Width=" + this.f25187a.getWidth());
            layoutParams.height = (this.f25187a.getWidth() * 2) / 3;
            aVar.b("ViewBuilderVisitor", "onGlobalLayout: map dimensions (after change): Height= " + this.f25187a.getHeight() + ", Width=" + this.f25187a.getWidth());
            this.f25187a.setLayoutParams(layoutParams);
            this.f25187a.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
    }

    private class b extends View.AccessibilityDelegate {

        /* renamed from: a  reason: collision with root package name */
        private final int f25189a = Resources.getSystem().getDisplayMetrics().widthPixels;

        /* renamed from: b  reason: collision with root package name */
        private final int f25190b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f25191c = false;

        b(int i10) {
            this.f25190b = i10;
        }

        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            int i10;
            if (accessibilityEvent.getEventType() == 32768 && (viewGroup instanceof CustomViewPager)) {
                CustomViewPager customViewPager = (CustomViewPager) viewGroup;
                int width = customViewPager.getWidth();
                int left = view.getLeft();
                if (left > 0) {
                    i10 = this.f25189a - width;
                } else {
                    i10 = 0;
                }
                customViewPager.scrollTo(left - i10, 0);
                if (!this.f25191c) {
                    customViewPager.setOffscreenPageLimit(this.f25190b);
                    this.f25191c = true;
                }
            }
            return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
    }

    public j(Context context, ca.a aVar, e eVar, f fVar) {
        super(context, aVar, eVar, fVar);
    }

    private int A(int i10, int i11) {
        int i12 = i10 - i11;
        if (i12 < 0) {
            return 0;
        }
        return i10 - ((int) Math.sqrt(Math.pow((double) i10, 2.0d) - Math.pow((double) i12, 2.0d)));
    }

    private int B(int i10, int i11, int i12) {
        return Math.max(A(i12, i10), A(i12, i11));
    }

    private void C() {
        if (this.f25185g == null) {
            LinearLayout linearLayout = new LinearLayout(this.f25164a);
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            linearLayout.setOrientation(1);
            linearLayout.setBackground(this.f25164a.getResources().getDrawable(e.f28417c));
            this.f25185g = linearLayout;
            O(d.single_element_percent_width);
        }
    }

    private float D(c cVar, float f10) {
        if (cVar.b() == null) {
            return f10;
        }
        return f10 - this.f25164a.getResources().getDimension(d.structured_content_border_width);
    }

    private float E(c cVar) {
        if (!(cVar.b() instanceof y9.c) || !((y9.c) cVar.b()).k()) {
            return this.f25185g.getResources().getDimension(d.structured_content_border_width);
        }
        return 0.0f;
    }

    @Nullable
    private String F(@NonNull x9.c cVar, @NonNull Resources resources) {
        List<v9.a> j10 = cVar.j();
        if (j10 == null || j10.isEmpty()) {
            return "";
        }
        String f10 = j10.get(0).f();
        if (TextUtils.isEmpty(f10)) {
            return resources.getString(u9.j.lp_accessibility_sc_link);
        }
        return f10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(List list, x9.d dVar, View view) {
        i(list, dVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean I(List list, x9.d dVar, Marker marker) {
        i(list, dVar);
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(x9.d dVar, MapView mapView, GoogleMap googleMap) {
        MapsInitializer.initialize(this.f25164a.getApplicationContext());
        googleMap.setMapType(1);
        googleMap.getUiSettings().setMapToolbarEnabled(false);
        LatLng latLng = new LatLng((double) dVar.o(), (double) dVar.p());
        googleMap.addMarker(new MarkerOptions().position(latLng)).setTitle(mapView.getResources().getString(u9.j.lp_accessibility_sc_destination));
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(latLng, (float) this.f25185g.getResources().getInteger(g.structured_content_map_zoom)));
        List<v9.a> j10 = dVar.j();
        if (j10 != null) {
            mapView.setOnClickListener(new h(this, j10, dVar));
            googleMap.setOnMarkerClickListener(new i(this, j10, dVar));
        }
        CharSequence contentDescription = mapView.getContentDescription();
        if (contentDescription == null) {
            contentDescription = "";
        }
        googleMap.setContentDescription(contentDescription.toString());
    }

    private void K(TextView textView, x9.b bVar, boolean z10) {
        boolean z11 = textView.getResources().getBoolean(u9.b.f28415b);
        o(textView, bVar, true);
        if (!z10 && this.f25185g.getResources().getBoolean(u9.b.structured_content_button_background_enabled)) {
            int dimension = (int) this.f25164a.getResources().getDimension(d.lpui_sc_button_border_width);
            GradientDrawable gradientDrawable = (GradientDrawable) textView.getBackground();
            gradientDrawable.mutate();
            if (z11 && textView.getResources().getBoolean(u9.b.darkMode_SC_QR_override_colors_from_LE)) {
                gradientDrawable.setStroke(dimension, androidx.core.content.a.getColor(this.f25164a, u9.c.sc_buttonElement_text_color));
            } else if (bVar.b() != null) {
                gradientDrawable.setStroke(dimension, bVar.b().intValue());
            } else if (bVar.e() != null) {
                gradientDrawable.setStroke(dimension, bVar.e().intValue());
            } else {
                gradientDrawable.setStroke(dimension, androidx.core.content.a.getColor(this.f25164a, u9.c.sc_buttonElement_text_color));
            }
            if (bVar.c() != null) {
                gradientDrawable.setCornerRadius((float) bVar.c().intValue());
            }
        }
    }

    private void L(RelativeLayout relativeLayout, x9.b bVar) {
        boolean z10 = relativeLayout.getResources().getBoolean(u9.b.f28415b);
        GradientDrawable gradientDrawable = (GradientDrawable) relativeLayout.getBackground();
        gradientDrawable.mutate();
        if (z10 && relativeLayout.getResources().getBoolean(u9.b.darkMode_SC_QR_override_colors_from_LE)) {
            gradientDrawable.setColor(androidx.core.content.a.getColor(this.f25164a, u9.c.sc_buttonElement_background_color));
        } else if (bVar.a() != null) {
            gradientDrawable.setColor(bVar.a().intValue());
        } else {
            gradientDrawable.setColor(androidx.core.content.a.getColor(this.f25164a, u9.c.sc_buttonElement_background_color));
        }
    }

    private void N(c cVar, View view) {
        if (cVar.b() != null && (cVar.b() instanceof y9.c) && ((y9.c) cVar.b()) != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            layoutParams.setMargins(2, 2, 2, 2);
            view.setLayoutParams(layoutParams);
        }
    }

    private void O(int i10) {
        if (this.f25167d != null) {
            TypedValue typedValue = new TypedValue();
            this.f25164a.getResources().getValue(i10, typedValue, true);
            this.f25167d.a(typedValue.getFloat());
        }
    }

    private void s(View view, String str, String str2, String str3) {
        this.f25185g.setContentDescription(k(view, str, str2, str3));
    }

    private void t(TextView textView) {
        ViewGroup viewGroup = this.f25185g;
        View childAt = viewGroup.getChildAt(viewGroup.getChildCount() - 1);
        if (childAt == null) {
            return;
        }
        if ((childAt instanceof Button) || (childAt instanceof ImageView) || (childAt instanceof MapView)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop() * 3, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    private int u(LayoutInflater layoutInflater, int i10, boolean z10) {
        int i11;
        boolean z11;
        if (z10) {
            i11 = h.lp_structured_content_bubble_vertical_separator;
        } else {
            i11 = h.lp_structured_content_bubble_horizontal_separator;
        }
        View childAt = this.f25185g.getChildAt(i10);
        int i12 = i10 + 1;
        View childAt2 = this.f25185g.getChildAt(i12);
        if ((childAt2 == null || childAt2.getId() != f.button_element) && !(childAt2 instanceof Button) && !(childAt2 instanceof MapView) && !(childAt2 instanceof ImageView) && !(childAt2 instanceof LinearLayout) && ((!((z11 = childAt2 instanceof TextView)) || !z10) && ((childAt instanceof TextView) || !z11))) {
            return i10;
        }
        View inflate = layoutInflater.inflate(i11, this.f25185g, false);
        inflate.setBackgroundColor(inflate.getResources().getColor(u9.c.structured_content_border_color));
        this.f25185g.addView(inflate, i12);
        return i12;
    }

    private void v(View view) {
        LinearLayout.LayoutParams layoutParams;
        ViewGroup viewGroup = this.f25185g;
        if (viewGroup instanceof LinearLayout) {
            LinearLayout linearLayout = (LinearLayout) viewGroup;
            if (linearLayout.getOrientation() == 1) {
                layoutParams = new LinearLayout.LayoutParams(-1, -2);
            } else {
                layoutParams = new LinearLayout.LayoutParams(-1, -1);
            }
            layoutParams.weight = 1.0f;
            linearLayout.addView(view, layoutParams);
            return;
        }
        viewGroup.addView(view);
    }

    private void w(y9.c cVar, ViewGroup viewGroup) {
        viewGroup.setBackground(this.f25164a.getResources().getDrawable(e.f28417c));
        y(viewGroup);
        N(cVar, viewGroup);
    }

    private void x(int i10, boolean z10, int i11, c cVar) {
        if (i10 == 0) {
            if (z10) {
                cVar.d(false, true, true, true);
            } else {
                cVar.d(true, true, true, false);
            }
        } else if (i10 == i11 - 1) {
            if (z10) {
                cVar.d(true, true, false, true);
            } else {
                cVar.d(true, false, true, true);
            }
        } else if (z10) {
            cVar.d(false, true, false, true);
        } else {
            cVar.d(true, false, true, false);
        }
    }

    private void y(ViewGroup viewGroup) {
        int dimension = (int) this.f25164a.getResources().getDimension(d.structured_content_border_width);
        viewGroup.setPadding(dimension, dimension, dimension, dimension);
    }

    private void z(y9.c cVar, c cVar2, int i10, int i11) {
        boolean z10;
        boolean l10 = cVar.l();
        if (cVar.b() != null && (cVar.b() instanceof y9.c)) {
            y9.c cVar3 = (y9.c) cVar.b();
            if (!cVar3.k() || !cVar3.l() || cVar3.j().equalsIgnoreCase("borderLess")) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!cVar.l() && (cVar3.j().equalsIgnoreCase("border") || z10)) {
                List<c> g10 = cVar3.g();
                int indexOf = g10.indexOf(cVar);
                int size = g10.size();
                l10 = ((y9.c) cVar.b()).l();
                int i12 = indexOf;
                i11 = size;
                i10 = i12;
            }
        }
        if (i11 == 1) {
            cVar2.d(true, true, true, true);
        } else {
            x(i10, l10, i11, cVar2);
        }
    }

    public ViewGroup G() {
        return this.f25185g;
    }

    public void M(da.a aVar) {
        this.f25186h = aVar;
    }

    public void a(x9.c cVar) {
        float f10;
        float f11;
        float f12;
        C();
        RoundedCornersLayout roundedCornersLayout = (RoundedCornersLayout) LayoutInflater.from(this.f25164a).inflate(h.lp_structured_content_bubble_element_image, this.f25185g, false);
        ImageView imageView = (ImageView) roundedCornersLayout.findViewById(f.image_element);
        boolean z10 = cVar.f28554b;
        boolean z11 = cVar.f28555c;
        boolean z12 = cVar.f28556d;
        boolean z13 = cVar.f28557e;
        float f13 = 0.0f;
        if (z10) {
            f10 = D(cVar, this.f25164a.getResources().getDimension(d.structured_content_bottom_left_radius));
        } else {
            f10 = 0.0f;
        }
        if (z11) {
            f11 = D(cVar, this.f25164a.getResources().getDimension(d.structured_content_top_left_radius));
        } else {
            f11 = 0.0f;
        }
        if (z12) {
            f12 = D(cVar, this.f25164a.getResources().getDimension(d.structured_content_top_right_radius));
        } else {
            f12 = 0.0f;
        }
        if (z13) {
            f13 = D(cVar, this.f25164a.getResources().getDimension(d.structured_content_bottom_right_radius));
        }
        float E = E(cVar);
        int color = this.f25185g.getResources().getColor(u9.c.structured_content_border_color);
        roundedCornersLayout.d(f10, f11, f12, f13);
        roundedCornersLayout.c(z10, z11, z12, z13);
        roundedCornersLayout.setBorderColor(color);
        roundedCornersLayout.setBorderWidth(E);
        da.a aVar = this.f25186h;
        if (aVar != null) {
            aVar.a(imageView, cVar.o());
        } else {
            e eVar = this.f25166c;
            if (eVar != null) {
                eVar.a(imageView, cVar.o());
            }
        }
        m(cVar, roundedCornersLayout);
        String f14 = cVar.f();
        String F = F(cVar, this.f25164a.getResources());
        if (!TextUtils.isEmpty(f14) || !TextUtils.isEmpty(F)) {
            n0.G0(imageView, 1);
            s(imageView, this.f25164a.getString(u9.j.lp_accessibility_sc_image), F, cVar.f());
        } else {
            n0.G0(imageView, 2);
            n0.G0(roundedCornersLayout, 2);
        }
        v(roundedCornersLayout);
    }

    public void b(x9.e eVar) {
        float f10;
        float f11;
        float f12;
        C();
        TextView textView = (TextView) LayoutInflater.from(this.f25164a).inflate(h.lp_structured_content_bubble_element_text_view, this.f25185g, false);
        textView.setText(eVar.h());
        boolean z10 = eVar.f28554b;
        boolean z11 = eVar.f28555c;
        boolean z12 = eVar.f28556d;
        boolean z13 = eVar.f28557e;
        float f13 = 0.0f;
        if (z10 == z11) {
            f10 = D(eVar, this.f25164a.getResources().getDimension(d.structured_content_bottom_left_radius));
        } else {
            f10 = 0.0f;
        }
        if (z11 == z12) {
            f11 = D(eVar, this.f25164a.getResources().getDimension(d.structured_content_top_left_radius));
        } else {
            f11 = 0.0f;
        }
        if (z12 == z13) {
            f12 = D(eVar, this.f25164a.getResources().getDimension(d.structured_content_top_right_radius));
        } else {
            f12 = 0.0f;
        }
        if (z13 == z10) {
            f13 = D(eVar, this.f25164a.getResources().getDimension(d.structured_content_bottom_right_radius));
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.mutate();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(this.f25164a.getResources().getColor(u9.c.structured_content_background_color));
        gradientDrawable.setStroke(0, 0);
        gradientDrawable.setCornerRadii(new float[]{f11, f11, f12, f12, f13, f13, f10, f10});
        textView.setBackground(gradientDrawable);
        o(textView, eVar.g(), false);
        t(textView);
        String f14 = eVar.f();
        if (TextUtils.isEmpty(f14)) {
            f14 = eVar.h();
        }
        s(textView, this.f25164a.getString(u9.j.lp_accessibility_sc_text), "", f14);
        v(textView);
    }

    public void c(y9.c cVar) {
        int i10;
        ba.a.f20422b.b("ViewBuilderVisitor", "Visited LayoutElement element");
        String j10 = cVar.j();
        if (cVar.l()) {
            i10 = h.lp_structured_content_bubble_layout_vertical;
        } else {
            i10 = h.lp_structured_content_bubble_layout_horizontal;
        }
        LayoutInflater from = LayoutInflater.from(this.f25164a);
        int i11 = 0;
        LinearLayout linearLayout = (LinearLayout) from.inflate(i10, new LinearLayout(this.f25164a), false);
        ViewGroup viewGroup = this.f25185g;
        if (viewGroup == null) {
            if (cVar.l() && j10.equals("dropShadow")) {
                linearLayout.setBackground(this.f25164a.getResources().getDrawable(e.shadow));
            } else if (!j10.equals("borderLess")) {
                w(cVar, linearLayout);
            }
            this.f25185g = linearLayout;
            O(d.single_element_percent_width);
            viewGroup = null;
        } else {
            this.f25185g = linearLayout;
            if (j10.equals("dropShadow")) {
                linearLayout.setBackground(this.f25164a.getResources().getDrawable(e.shadow));
            } else if (j10.equals("border")) {
                w(cVar, linearLayout);
            }
        }
        for (int i12 = 0; i12 < cVar.g().size(); i12++) {
            c cVar2 = cVar.g().get(i12);
            if (j10.equals("borderLess") || j10.equals("dropShadow") || !cVar.k()) {
                cVar2.d(false, false, false, false);
            } else {
                z(cVar, cVar2, i12, cVar.g().size());
            }
            ba.a aVar = ba.a.f20422b;
            aVar.b("ViewBuilderVisitor", "ViewBuilderVisitorAccepting element. i = " + i12 + "Element type: " + cVar2.c());
            cVar2.a(this);
        }
        if (cVar.l()) {
            int i13 = 0;
            while (i13 < this.f25185g.getChildCount()) {
                if (!j10.equals("borderLess")) {
                    i13 = u(from, i13, false);
                }
                i13++;
            }
        } else {
            int i14 = 0;
            while (i11 < this.f25185g.getChildCount()) {
                View childAt = this.f25185g.getChildAt(i11);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                if (cVar.i().size() <= 0 || i14 >= cVar.i().size()) {
                    layoutParams.weight = 1.0f;
                } else {
                    layoutParams.weight = ((float) (100 - cVar.i().get(i14).intValue())) / 100.0f;
                }
                childAt.setLayoutParams(layoutParams);
                if ((j10.isEmpty() && cVar.k()) || (!j10.isEmpty() && !j10.equals("borderLess"))) {
                    i11 = u(from, i11, true);
                }
                i11++;
                i14++;
            }
        }
        if (viewGroup != null) {
            viewGroup.addView(this.f25185g);
            this.f25185g = viewGroup;
        }
        this.f25185g.setContentDescription(this.f25165b.toString());
    }

    public void d(x9.d dVar) {
        float f10;
        float f11;
        float f12;
        C();
        RoundedCornersLayout roundedCornersLayout = (RoundedCornersLayout) LayoutInflater.from(this.f25164a).inflate(h.lp_structured_content_bubble_element_map, this.f25185g, false);
        MapView mapView = (MapView) roundedCornersLayout.findViewById(f.map_view_element);
        boolean z10 = dVar.f28554b;
        boolean z11 = dVar.f28555c;
        boolean z12 = dVar.f28556d;
        boolean z13 = dVar.f28557e;
        float f13 = 0.0f;
        if (z10) {
            f10 = D(dVar, this.f25164a.getResources().getDimension(d.structured_content_bottom_left_radius));
        } else {
            f10 = 0.0f;
        }
        if (z11) {
            f11 = D(dVar, this.f25164a.getResources().getDimension(d.structured_content_top_left_radius));
        } else {
            f11 = 0.0f;
        }
        if (z12) {
            f12 = D(dVar, this.f25164a.getResources().getDimension(d.structured_content_top_right_radius));
        } else {
            f12 = 0.0f;
        }
        if (z13) {
            f13 = D(dVar, this.f25164a.getResources().getDimension(d.structured_content_bottom_right_radius));
        }
        float E = E(dVar);
        int color = this.f25185g.getResources().getColor(u9.c.structured_content_border_color);
        roundedCornersLayout.d(f10, f11, f12, f13);
        roundedCornersLayout.c(z10, z11, z12, z13);
        roundedCornersLayout.setBorderColor(color);
        roundedCornersLayout.setBorderWidth(E);
        if (mapView != null) {
            mapView.onCreate((Bundle) null);
            s(mapView, this.f25164a.getString(u9.j.lp_accessibility_sc_map), dVar.i(), dVar.f());
            mapView.getMapAsync(new g(this, dVar, mapView));
            ba.a.f20422b.b("ViewBuilderVisitor", "onGlobalLayout: setting PreDraw listener ");
            mapView.getViewTreeObserver().addOnPreDrawListener(new a(mapView));
            this.f25185g.addView(roundedCornersLayout);
        }
    }

    public void e(y9.a aVar) {
        int h10 = aVar.h();
        int i10 = 0;
        CustomViewPager customViewPager = (CustomViewPager) LayoutInflater.from(this.f25164a).inflate(h.lp_structured_content_bubble_carousel, new LinearLayout(this.f25164a), false);
        customViewPager.setClipToPadding(false);
        customViewPager.setPageMargin(j(customViewPager.getContext(), h10));
        if (aVar.g() != null) {
            i10 = aVar.g().size();
        }
        customViewPager.setAccessibilityDelegate(new b(i10));
        customViewPager.c(new da.c(this.f25166c));
        customViewPager.setActivated(true);
        ViewGroup viewGroup = this.f25185g;
        if (viewGroup == null) {
            this.f25185g = customViewPager;
            O(d.carousel_element_percent_width);
            viewGroup = null;
        } else {
            this.f25185g = customViewPager;
        }
        ba.a aVar2 = ba.a.f20422b;
        aVar2.b("ViewBuilderVisitor", "Creating CustomViewPagerAdapter in carousel. Total elements: " + aVar.g().size());
        customViewPager.setAdapter(new da.b(this.f25164a, aVar.g(), this.f25166c, this.f25168e));
        if (viewGroup != null) {
            viewGroup.addView(this.f25185g);
            this.f25185g = viewGroup;
        }
    }

    public void f(y9.d dVar) {
        QuickRepliesControl quickRepliesControl = (QuickRepliesControl) LayoutInflater.from(this.f25164a).inflate(h.lp_structured_content_bubble_element_quick_replies, new LinearLayout(this.f25164a), false);
        quickRepliesControl.j(dVar, 0, this.f25168e, this.f25169f);
        if (this.f25185g == null) {
            this.f25185g = quickRepliesControl;
            O(d.carousel_element_percent_width);
        }
        e eVar = this.f25166c;
        if (eVar != null) {
            eVar.j();
        }
    }

    public void g(x9.a aVar) {
        float f10;
        float f11;
        float f12;
        C();
        int i10 = 0;
        RelativeLayout relativeLayout = (RelativeLayout) LayoutInflater.from(this.f25164a).inflate(h.lp_structured_content_bubble_element_button, this.f25185g, false);
        TextView textView = (TextView) relativeLayout.findViewById(f.button_text);
        int integer = this.f25164a.getResources().getInteger(g.structured_content_button_no_text_lines);
        if (integer > 0) {
            textView.setLines(integer);
        }
        boolean z10 = aVar.f28554b;
        boolean z11 = aVar.f28555c;
        boolean z12 = aVar.f28556d;
        boolean z13 = aVar.f28557e;
        float f13 = 0.0f;
        if (z10 == z11) {
            f10 = D(aVar, this.f25164a.getResources().getDimension(d.structured_content_bottom_left_radius));
        } else {
            f10 = 0.0f;
        }
        if (z11 == z12) {
            f11 = D(aVar, this.f25164a.getResources().getDimension(d.structured_content_top_left_radius));
        } else {
            f11 = 0.0f;
        }
        if (z12 == z13) {
            f12 = D(aVar, this.f25164a.getResources().getDimension(d.structured_content_top_right_radius));
        } else {
            f12 = 0.0f;
        }
        if (z13 == z10) {
            f13 = D(aVar, this.f25164a.getResources().getDimension(d.structured_content_bottom_right_radius));
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.mutate();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(androidx.core.content.a.getColor(this.f25164a, u9.c.structured_content_background_color));
        gradientDrawable.setStroke(0, 0);
        gradientDrawable.setCornerRadii(new float[]{f11, f11, f12, f12, f13, f13, f10, f10});
        relativeLayout.setBackground(gradientDrawable);
        textView.setText(aVar.q());
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        int paddingTop = textView.getPaddingTop();
        int paddingBottom = textView.getPaddingBottom();
        if (aVar.r() && aVar.o().equals("text")) {
            textView.setPaintFlags(8 | textView.getPaintFlags());
            textView.setBackground(gradientDrawable2);
        } else if (this.f25185g.getResources().getBoolean(u9.b.structured_content_button_background_enabled) || aVar.o().equals("button")) {
            textView.setBackground(androidx.core.content.a.getDrawable(this.f25164a, e.lp_structured_content_button));
            i10 = B(paddingTop, paddingBottom, this.f25164a.getResources().getDimensionPixelSize(d.lpui_sc_button_border_radius));
        } else {
            textView.setBackground(gradientDrawable2);
        }
        textView.setPadding(i10, paddingTop, i10, paddingBottom);
        x9.b p10 = aVar.p();
        if (!aVar.o().equals("button")) {
            L(relativeLayout, p10);
        }
        K(textView, p10, aVar.r());
        m(aVar, relativeLayout);
        String f14 = aVar.f();
        if (TextUtils.isEmpty(f14)) {
            f14 = aVar.q();
        }
        s(relativeLayout, "", aVar.i(), f14);
        v(relativeLayout);
    }
}
