package com.pokerstars.casinog.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.casinog.views.EditTextAnimatedHint;
import com.pokerstars.casinog.views.d;
import com.pokerstars.mf.t6;
import com.pokerstars.mf.w1;
import com.pokerstars.mf.y7;
import com.pokerstars.mf.z2;
import com.pokerstars.mpbba.api.NavigationBarDelegate;
import com.pokerstars.mpbba.api.e;
import com.pokerstars.mpsrv.Authentication;
import com.pokerstars.mpsrv.VectorString;
import java.util.List;
import ld.m1;
import ld.o1;

public class l8 extends q implements NavigationBarDelegate {
    private String[] O;

    /* access modifiers changed from: private */
    public static /* synthetic */ void F0(EditTextAnimatedHint editTextAnimatedHint, EditTextAnimatedHint editTextAnimatedHint2, View view) {
        String str;
        String str2 = "";
        if (editTextAnimatedHint == null || editTextAnimatedHint.getText() == null) {
            str = str2;
        } else {
            str = editTextAnimatedHint.getText().toString();
        }
        if (!(editTextAnimatedHint2 == null || editTextAnimatedHint2.getText() == null)) {
            str2 = editTextAnimatedHint2.getText().toString();
        }
        VectorString vectorString = new VectorString();
        vectorString.add(str);
        vectorString.add(str2);
        Authentication.revalidateUserChallengeQuestions(vectorString);
    }

    @NonNull
    public static l8 G0(String[] strArr) {
        l8 l8Var = new l8();
        Bundle bundle = new Bundle();
        bundle.putStringArray("questions", strArr);
        l8Var.setArguments(bundle);
        return l8Var;
    }

    public /* synthetic */ List getLeftButtons() {
        return e.a(this);
    }

    public NavigationBarDelegate getNavigationBarDelegate() {
        return this;
    }

    public /* synthetic */ List getRightButtons() {
        return e.b(this);
    }

    @Nullable
    public String getTitleText() {
        return z2.n("TXTCLI_Security_Questions");
    }

    public /* synthetic */ View getTitleView() {
        return e.d(this);
    }

    @NonNull
    public String i0() {
        return "sn.revalidation.questions";
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.O = getArguments().getStringArray("questions");
        }
    }

    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(o1.fragment_mf_revalidation_questions, viewGroup, false);
    }

    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) view.findViewById(m1.mainLbl);
        if (textView != null) {
            textView.setText(z2.n("TXTCLI_Answer_security_questionsX_whi_ELL"));
        }
        Button button = (Button) view.findViewById(m1.actionBtn);
        if (button != null) {
            button.setText(z2.n("TXTCLI_Proceed"));
        }
        EditTextAnimatedHint editTextAnimatedHint = (EditTextAnimatedHint) view.findViewById(m1.textField);
        EditTextAnimatedHint editTextAnimatedHint2 = (EditTextAnimatedHint) view.findViewById(m1.textField2);
        String[] strArr = this.O;
        if (strArr != null && strArr.length > 0) {
            if (editTextAnimatedHint != null) {
                editTextAnimatedHint.setHintText(strArr[0]);
            }
            String[] strArr2 = this.O;
            if (strArr2.length < 2) {
                if (editTextAnimatedHint2 != null) {
                    editTextAnimatedHint2.setVisibility(8);
                }
            } else if (editTextAnimatedHint2 != null) {
                editTextAnimatedHint2.setHintText(strArr2[1]);
            }
        }
        if (button != null) {
            button.setOnClickListener(new k8(editTextAnimatedHint, editTextAnimatedHint2));
        }
    }

    public boolean shouldClose() {
        return true;
    }

    public void y0(@NonNull View view) {
        super.y0(view);
        d.L(view.findViewById(m1.mainLayout), w1.L(y7.e().h("revalidation-secondary-style")), true);
    }

    /* access modifiers changed from: protected */
    public t6 z0() {
        return null;
    }
}
