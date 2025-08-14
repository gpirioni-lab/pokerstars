package com.pokerstars.mppoker.impl;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mppoker.R;
import com.pokerstars.mpsrv.Translation;

public class AddStacksView extends FrameLayout {

    public interface OnAddStacksClicked {
        void onAddStacks(int i10);
    }

    public AddStacksView(Context context) {
        super(context);
    }

    /* access modifiers changed from: private */
    public int getStackSize() {
        SeekBar seekBar = (SeekBar) findViewById(R.id.add_stacks_slider);
        if (seekBar != null) {
            return seekBar.getProgress() + 1;
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$setup$0(OnAddStacksClicked onAddStacksClicked, View view) {
        onAddStacksClicked.onAddStacks(getStackSize());
    }

    public void setStacksVisibility(boolean z10, boolean z11) {
        int i10;
        if (z11) {
            AnimationHelper.animateVerticalSlidingView(this, z10);
            return;
        }
        if (z10) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        setVisibility(i10);
    }

    public void setup(String str, String str2, long j10, @NonNull OnAddStacksClicked onAddStacksClicked, @NonNull View.OnClickListener onClickListener, boolean z10) {
        ((TextView) findViewById(R.id.add_stacks_title)).setText(str);
        ((TextView) findViewById(R.id.add_stacks_message)).setText(str2);
        TextView textView = (TextView) findViewById(R.id.add_stacks_close_button);
        textView.setText(Translation.translate("TXTCLI_Cancel"));
        textView.setOnClickListener(onClickListener);
        final TextView textView2 = (TextView) findViewById(R.id.add_stacks_add_button);
        textView2.setText(String.valueOf(1));
        textView2.setOnClickListener(new a(this, onAddStacksClicked));
        SeekBar seekBar = (SeekBar) findViewById(R.id.add_stacks_slider);
        seekBar.setMax(((int) j10) - 1);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
                textView2.setText(String.valueOf(AddStacksView.this.getStackSize()));
            }

            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });
        findViewById(R.id.add_stacks_plus).setOnClickListener(new b(seekBar));
        findViewById(R.id.add_stacks_minus).setOnClickListener(new c(seekBar));
        setStacksVisibility(true, z10);
    }

    public AddStacksView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AddStacksView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
