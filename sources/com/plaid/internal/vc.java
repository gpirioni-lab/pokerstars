package com.plaid.internal;

import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.plaid.link.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

public final class vc extends BottomSheetDialogFragment {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final a f23463a;

    public static final class b extends t implements Function1<View, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vc f23471a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(vc vcVar) {
            super(1);
            this.f23471a = vcVar;
        }

        public Object invoke(Object obj) {
            View view = (View) obj;
            vc vcVar = this.f23471a;
            vcVar.f23463a.f23468e.invoke(vcVar);
            return Unit.f39065a;
        }
    }

    public static final class c extends t implements Function1<View, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ vc f23472a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(vc vcVar) {
            super(1);
            this.f23472a = vcVar;
        }

        public Object invoke(Object obj) {
            View view = (View) obj;
            vc vcVar = this.f23472a;
            vcVar.f23463a.f23470g.invoke(vcVar);
            return Unit.f39065a;
        }
    }

    public vc(@NotNull a aVar) {
        this.f23463a = aVar;
    }

    @NotNull
    public Dialog onCreateDialog(Bundle bundle) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext(), R.style.PlaidBottomSheetDialogTheme);
        fb fbVar = new fb(bottomSheetDialog.getContext(), (AttributeSet) null, 0);
        fbVar.setImage(this.f23463a.f23464a);
        fbVar.setTitle(this.f23463a.f23465b);
        String str = this.f23463a.f23466c;
        if (str != null) {
            fbVar.setSummary(str);
        }
        fbVar.a(this.f23463a.f23467d, (Function1<? super View, Unit>) new b(this));
        String str2 = this.f23463a.f23469f;
        if (str2 != null) {
            fbVar.b(str2, (Function1<? super View, Unit>) new c(this));
        }
        bottomSheetDialog.setContentView((View) fbVar);
        return bottomSheetDialog;
    }

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final Drawable f23464a;

        /* renamed from: b  reason: collision with root package name */
        public final String f23465b;

        /* renamed from: c  reason: collision with root package name */
        public final String f23466c;

        /* renamed from: d  reason: collision with root package name */
        public final String f23467d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public final Function1<vc, Unit> f23468e;

        /* renamed from: f  reason: collision with root package name */
        public final String f23469f;
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        public final Function1<vc, Unit> f23470g;

        public a() {
            this((Drawable) null, (String) null, (String) null, (String) null, (Function1) null, (String) null, (Function1) null, 127);
        }

        public a(Drawable drawable, String str, String str2, String str3, @NotNull Function1<? super vc, Unit> function1, String str4, @NotNull Function1<? super vc, Unit> function12) {
            this.f23464a = drawable;
            this.f23465b = str;
            this.f23466c = str2;
            this.f23467d = str3;
            this.f23468e = function1;
            this.f23469f = str4;
            this.f23470g = function12;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f23464a, aVar.f23464a) && Intrinsics.a(this.f23465b, aVar.f23465b) && Intrinsics.a(this.f23466c, aVar.f23466c) && Intrinsics.a(this.f23467d, aVar.f23467d) && Intrinsics.a(this.f23468e, aVar.f23468e) && Intrinsics.a(this.f23469f, aVar.f23469f) && Intrinsics.a(this.f23470g, aVar.f23470g);
        }

        public int hashCode() {
            Drawable drawable = this.f23464a;
            int i10 = 0;
            int hashCode = (drawable == null ? 0 : drawable.hashCode()) * 31;
            String str = this.f23465b;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f23466c;
            int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f23467d;
            int hashCode4 = (this.f23468e.hashCode() + ((hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
            String str4 = this.f23469f;
            if (str4 != null) {
                i10 = str4.hashCode();
            }
            return this.f23470g.hashCode() + ((hashCode4 + i10) * 31);
        }

        @NotNull
        public String toString() {
            StringBuilder a10 = da.a("Attributes(image=");
            a10.append(this.f23464a);
            a10.append(", title=");
            a10.append(this.f23465b);
            a10.append(", summary=");
            a10.append(this.f23466c);
            a10.append(", primaryButtonTitle=");
            a10.append(this.f23467d);
            a10.append(", primaryButtonListener=");
            a10.append(this.f23468e);
            a10.append(", secondaryButtonTitle=");
            a10.append(this.f23469f);
            a10.append(", secondaryButtonListener=");
            a10.append(this.f23470g);
            a10.append(')');
            return a10.toString();
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ a(Drawable drawable, String str, String str2, String str3, Function1 function1, String str4, Function1 function12, int i10) {
            this((Drawable) null, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? tc.f23323a : function1, (i10 & 32) == 0 ? str4 : null, (i10 & 64) != 0 ? uc.f23385a : function12);
        }
    }
}
