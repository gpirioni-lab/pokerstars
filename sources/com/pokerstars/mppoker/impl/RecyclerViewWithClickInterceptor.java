package com.pokerstars.mppoker.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.pokerstars.mppoker.impl.GameViewHolder;

public class RecyclerViewWithClickInterceptor extends RecyclerView {
    private final GestureDetector gestureDetector;
    /* access modifiers changed from: private */
    @Nullable
    public View.OnClickListener onClickListener;

    public RecyclerViewWithClickInterceptor(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public String getChatContent() {
        GameViewHolder.ChatViewAdapter chatViewAdapter = (GameViewHolder.ChatViewAdapter) getAdapter();
        if (chatViewAdapter != null) {
            return chatViewAdapter.getChatString();
        }
        return "";
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.gestureDetector.onTouchEvent(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setInterceptorClickListener(View.OnClickListener onClickListener2) {
        this.onClickListener = onClickListener2;
    }

    public RecyclerViewWithClickInterceptor(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, (AttributeSet) null, 0);
    }

    public RecyclerViewWithClickInterceptor(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.gestureDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() {
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                if (RecyclerViewWithClickInterceptor.this.onClickListener == null) {
                    return true;
                }
                RecyclerViewWithClickInterceptor.this.onClickListener.onClick(RecyclerViewWithClickInterceptor.this);
                return true;
            }
        });
    }
}
