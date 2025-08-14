package com.sumsub.sns.presentation.screen.error.common;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.sumsub.internal.R$id;
import com.sumsub.internal.R$layout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import yh.b;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\r\u0010\u000eJ&\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u001a\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0010"}, d2 = {"Lcom/sumsub/sns/presentation/screen/error/common/d;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "", "onViewCreated", "<init>", "()V", "a", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
public final class d extends BottomSheetDialogFragment {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f35246a = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final String f35247c = "arg_message";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final String f35248d = "arg_button";

    @Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\b\u001a\u00020\u00078\u0002XD¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002XD¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00078\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/sumsub/sns/presentation/screen/error/common/d$a;", "", "", "message", "buttonText", "Lcom/sumsub/sns/presentation/screen/error/common/d;", "a", "", "ARG_BUTTON", "Ljava/lang/String;", "ARG_MESSAGE", "TAG", "<init>", "()V", "idensic-mobile-sdk-internal_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final d a(CharSequence charSequence, CharSequence charSequence2) {
            d dVar = new d();
            Bundle bundle = new Bundle();
            bundle.putCharSequence(d.f35247c, charSequence);
            bundle.putCharSequence(d.f35248d, charSequence2);
            dVar.setArguments(bundle);
            return dVar;
        }
    }

    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R$layout.sns_fragment_error_dialog, viewGroup, false);
    }

    public void onViewCreated(@NotNull View view, Bundle bundle) {
        CharSequence charSequence;
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) view.findViewById(R$id.sns_text);
        CharSequence charSequence2 = null;
        if (textView != null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                charSequence = arguments.getCharSequence(f35247c);
            } else {
                charSequence = null;
            }
            textView.setText(charSequence);
        }
        Button button = (Button) view.findViewById(R$id.sns_button);
        if (button != null) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                charSequence2 = arguments2.getCharSequence(f35248d);
            }
            button.setText(charSequence2);
            button.setOnClickListener(new b(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void a(d dVar, View view) {
        dVar.dismiss();
    }
}
