package com.plaid.internal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$TextInput;
import com.plaid.internal.core.ui_components.PlaidInput;
import com.plaid.link.R;
import org.jetbrains.annotations.NotNull;

public final class ag extends LinearLayout {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final TextView f21503a = ((TextView) findViewById(R.id.prompt));
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final PlaidInput f21504b = ((PlaidInput) findViewById(R.id.input));

    public ag(@NotNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(R.layout.plaid_user_input_prompt, this, true);
        setOrientation(1);
    }

    @NotNull
    public final PlaidInput getInput() {
        return this.f21504b;
    }

    public final String getResponse() {
        return this.f21504b.getText();
    }

    public final void setInputModel(Common$TextInput common$TextInput) {
        jc.a(this.f21504b, common$TextInput);
    }

    public final void setPrompt(String str) {
        this.f21503a.setText(str);
    }

    public final void setValue(@NotNull String str) {
        this.f21504b.setText(str);
    }
}
