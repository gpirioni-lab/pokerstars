package com.pokerstars.mpbba.api.utils;

import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class NoSelectionLinkMovementMethod extends LinkMovementMethod {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull
    public static final NoSelectionLinkMovementMethod instance = new NoSelectionLinkMovementMethod();

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getInstance$annotations() {
        }

        @NotNull
        public final NoSelectionLinkMovementMethod getInstance() {
            return NoSelectionLinkMovementMethod.instance;
        }
    }

    @NotNull
    public static final NoSelectionLinkMovementMethod getInstance() {
        return Companion.getInstance();
    }

    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        int action;
        boolean onTouchEvent = super.onTouchEvent(textView, spannable, motionEvent);
        if (!(motionEvent == null || (action = motionEvent.getAction()) == 0 || action == 2 || spannable == null)) {
            Selection.removeSelection(spannable);
        }
        return onTouchEvent;
    }
}
