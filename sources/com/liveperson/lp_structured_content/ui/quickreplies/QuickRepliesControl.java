package com.liveperson.lp_structured_content.ui.quickreplies;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.Nullable;
import ea.c;
import ea.e;
import u9.f;
import y9.d;

public class QuickRepliesControl extends ScrollView {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public ViewGroup f21005a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public View f21006b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public boolean f21007c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public boolean f21008d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public HorizontalScrollView f21009e;

    /* renamed from: f  reason: collision with root package name */
    private e f21010f = new c();

    private class b extends View.AccessibilityDelegate {
        private b() {
        }

        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            int i10 = Resources.getSystem().getDisplayMetrics().widthPixels;
            if (accessibilityEvent.getEventType() == 65536) {
                LinearLayout linearLayout = (LinearLayout) viewGroup;
                if (linearLayout.getChildAt(0) == view && linearLayout.getChildCount() > 1) {
                    boolean unused = QuickRepliesControl.this.f21007c = true;
                    boolean unused2 = QuickRepliesControl.this.f21008d = false;
                } else if (linearLayout.getChildAt(linearLayout.getChildCount() - 1) != view || linearLayout.getChildCount() <= 1) {
                    boolean unused3 = QuickRepliesControl.this.f21008d = false;
                    boolean unused4 = QuickRepliesControl.this.f21007c = false;
                } else {
                    boolean unused5 = QuickRepliesControl.this.f21008d = true;
                    boolean unused6 = QuickRepliesControl.this.f21007c = false;
                }
            }
            if (accessibilityEvent.getEventType() == 128) {
                View unused7 = QuickRepliesControl.this.f21006b = view;
                ViewGroup unused8 = QuickRepliesControl.this.f21005a = viewGroup;
            } else if (accessibilityEvent.getEventType() == 256) {
                View unused9 = QuickRepliesControl.this.f21006b = null;
            } else if (QuickRepliesControl.this.f21006b == null && accessibilityEvent.getEventType() == 32768) {
                if (QuickRepliesControl.this.f21005a != viewGroup) {
                    ViewGroup unused10 = QuickRepliesControl.this.f21005a = viewGroup;
                    if (QuickRepliesControl.this.f21008d) {
                        QuickRepliesControl.this.f21009e.scrollTo(-QuickRepliesControl.this.f21005a.getWidth(), 0);
                        QuickRepliesControl.this.f21005a.getChildAt(0).sendAccessibilityEvent(8);
                    } else if (QuickRepliesControl.this.f21007c && QuickRepliesControl.this.f21005a.getChildAt(QuickRepliesControl.this.f21005a.getChildCount() - 1).getRight() > i10) {
                        QuickRepliesControl.this.f21009e.scrollTo(QuickRepliesControl.this.f21005a.getWidth() - (i10 / 2), 0);
                        QuickRepliesControl.this.f21005a.getChildAt(QuickRepliesControl.this.f21005a.getChildCount() - 1).sendAccessibilityEvent(8);
                    }
                } else if (viewGroup.getChildAt(0) != view) {
                    QuickRepliesControl.this.f21009e.scrollTo((view.getLeft() - (i10 / 3)) + (view.getWidth() / 2), 0);
                }
            }
            return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
    }

    public QuickRepliesControl(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void j(d dVar, int i10, ca.a aVar, ca.b bVar) {
        int i11;
        QuickRepliesControl quickRepliesControl = this;
        quickRepliesControl.setContentDescription(fa.b.c(getContext(), dVar));
        int ceil = (int) Math.ceil(((double) dVar.g().size()) / ((double) dVar.h()));
        int dimension = (int) getResources().getDimension(u9.d.lpui_quick_reply_button_vertical_margin);
        int min = Math.min(ceil, 3);
        ba.a aVar2 = ba.a.f20422b;
        aVar2.b("QuickRepliesControl: QUICK_REPLIES", "numberOfRows = " + min);
        quickRepliesControl.f21009e = (HorizontalScrollView) quickRepliesControl.findViewById(f.buttons_horizontal_scroll_view);
        LinearLayout linearLayout = (LinearLayout) quickRepliesControl.findViewById(f.buttons_row_layout);
        int i12 = 0;
        linearLayout.setPadding(i10, 0, 0, 0);
        int i13 = 1;
        int i14 = 0;
        int i15 = 0;
        while (i14 < min) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(i12, i12, i12, dimension);
            linearLayout2.setLayoutParams(layoutParams);
            linearLayout2.setOrientation(i12);
            linearLayout2.setAccessibilityDelegate(new b());
            if (i14 == min - 1) {
                i11 = dVar.g().size();
            } else {
                i11 = dVar.h();
            }
            int i16 = i11;
            ba.a aVar3 = ba.a.f20422b;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Adding buttons to row ");
            i14++;
            sb2.append(i14);
            aVar3.b("QuickRepliesControl: QUICK_REPLIES", sb2.toString());
            int i17 = 0;
            while (i17 < i16) {
                int i18 = i13 + 1;
                ea.d dVar2 = r10;
                int i19 = i17;
                int i20 = i16;
                LinearLayout linearLayout3 = linearLayout2;
                ea.d dVar3 = new ea.d(getContext(), linearLayout2, aVar, bVar, i13, dVar.g().size(), quickRepliesControl.f21010f, (ea.f) null);
                w9.c cVar = dVar.g().get(i15);
                cVar.a(dVar2);
                try {
                    ba.a aVar4 = ba.a.f20422b;
                    aVar4.b("QuickRepliesControl: QUICK_REPLIES", "Adding button: '" + ((x9.a) cVar).q() + "'");
                } catch (Exception e10) {
                    ba.a aVar5 = ba.a.f20422b;
                    aVar5.e("QuickRepliesControl: QUICK_REPLIES", "setQuickRepliesElement: element is not ButtonElement. Cannot log: " + e10);
                }
                linearLayout3.addView(dVar2.p());
                i17 = i19 + 1;
                i15++;
                if (i15 == dVar.g().size()) {
                    linearLayout.addView(linearLayout3);
                    return;
                }
                linearLayout2 = linearLayout3;
                i13 = i18;
                i16 = i20;
                quickRepliesControl = this;
            }
            linearLayout.addView(linearLayout2);
            i12 = 0;
            quickRepliesControl = this;
        }
    }
}
