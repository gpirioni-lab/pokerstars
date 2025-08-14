package org.cocos2dx.lib;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Cocos2dxEditBoxHelper {
    private static final String TAG = "Cocos2dxEditBoxHelper";
    /* access modifiers changed from: private */
    public static final ConcurrentHashMap<Long, Cocos2dxEditBoxHelper> mEditBoxArray = new ConcurrentHashMap<>();
    private static int mViewTag = 1;
    /* access modifiers changed from: private */
    public Activity mActivity;
    /* access modifiers changed from: private */
    public Cocos2dxEditBox mEditBox;
    private int mEditBoxIndex = 0;
    /* access modifiers changed from: private */
    public ResizeLayout mFrameLayout;
    private long mGameId;
    /* access modifiers changed from: private */
    public GLViewInterface mGlViewInterface;

    public Cocos2dxEditBoxHelper(long j10, ResizeLayout resizeLayout, GLViewInterface gLViewInterface) {
        this.mGameId = j10;
        this.mFrameLayout = resizeLayout;
        this.mGlViewInterface = gLViewInterface;
        this.mActivity = Cocos2dxHelper.getActivityForView(resizeLayout);
        mEditBoxArray.put(Long.valueOf(this.mGameId), this);
        Log.d(TAG, "edit box helper constructor");
    }

    public static void __editBoxEditingChanged(int i10, String str) {
        synchronized (Cocos2dxRenderer.class) {
            editBoxEditingChanged(i10, str);
        }
    }

    public static void __editBoxEditingDidBegin(int i10) {
        Log.d(TAG, "edit box __editBoxEditingDidBegin index:" + i10);
        synchronized (Cocos2dxRenderer.class) {
            editBoxEditingDidBegin(i10);
        }
    }

    public static void __editBoxEditingDidEnd(int i10, String str) {
        synchronized (Cocos2dxRenderer.class) {
            editBoxEditingDidEnd(i10, str);
        }
    }

    public static void __editBoxNativeControlDestroyed(int i10) {
        Log.d(TAG, "edit box __editBoxNativeControlDestroyed index: " + i10);
        synchronized (Cocos2dxRenderer.class) {
            editBoxNativeControlDestroyed(i10);
        }
    }

    public static int createEditBox(long j10, int i10, int i11, int i12, int i13, float f10) {
        final int i14 = mViewTag;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("edit box create with key");
        long j11 = j10;
        sb2.append(j10);
        Log.d(TAG, sb2.toString());
        Cocos2dxEditBoxHelper cocos2dxEditBoxHelper = mEditBoxArray.get(Long.valueOf(j10));
        if (cocos2dxEditBoxHelper != null) {
            cocos2dxEditBoxHelper.mEditBoxIndex = mViewTag;
            final long j12 = j10;
            final float f11 = f10;
            final int i15 = i13;
            final int i16 = i10;
            final int i17 = i11;
            final int i18 = i12;
            cocos2dxEditBoxHelper.runOnUiThread(new Runnable() {
                public void run() {
                    final Cocos2dxEditBoxHelper cocos2dxEditBoxHelper = (Cocos2dxEditBoxHelper) Cocos2dxEditBoxHelper.mEditBoxArray.get(Long.valueOf(j12));
                    if (cocos2dxEditBoxHelper != null) {
                        final Cocos2dxEditBox cocos2dxEditBox = new Cocos2dxEditBox(cocos2dxEditBoxHelper.mActivity, cocos2dxEditBoxHelper.mGlViewInterface);
                        cocos2dxEditBox.setFocusable(true);
                        cocos2dxEditBox.setFocusableInTouchMode(true);
                        cocos2dxEditBox.setInputFlag(4);
                        cocos2dxEditBox.setInputMode(6);
                        cocos2dxEditBox.setReturnType(0);
                        cocos2dxEditBox.setHintTextColor(-7829368);
                        cocos2dxEditBox.setVisibility(4);
                        cocos2dxEditBox.setBackgroundColor(0);
                        cocos2dxEditBox.setTextColor(-1);
                        cocos2dxEditBox.setSingleLine();
                        cocos2dxEditBox.setOpenGLViewScaleX(f11);
                        float f10 = cocos2dxEditBoxHelper.mActivity.getResources().getDisplayMetrics().density;
                        int convertToSP = cocos2dxEditBoxHelper.convertToSP(((float) ((int) ((((float) i15) * 0.33f) / f10))) - ((f11 * 5.0f) / f10)) / 2;
                        cocos2dxEditBox.setPadding(cocos2dxEditBoxHelper.convertToSP((float) ((int) ((f11 * 5.0f) / f10))), convertToSP, 0, convertToSP);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                        layoutParams.leftMargin = i16;
                        layoutParams.topMargin = i17;
                        layoutParams.width = i18;
                        layoutParams.height = i15;
                        layoutParams.gravity = 51;
                        cocos2dxEditBoxHelper.mFrameLayout.addView(cocos2dxEditBox, layoutParams);
                        cocos2dxEditBox.addTextChangedListener(new TextWatcher() {
                            public void afterTextChanged(Editable editable) {
                            }

                            public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
                            }

                            public void onTextChanged(final CharSequence charSequence, int i10, int i11, int i12) {
                                cocos2dxEditBoxHelper.runOnGLThread(new Runnable() {
                                    public void run() {
                                        Cocos2dxEditBoxHelper.__editBoxEditingChanged(i14, charSequence.toString());
                                    }
                                });
                            }
                        });
                        cocos2dxEditBox.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                            public void onFocusChange(View view, boolean z10) {
                                if (z10) {
                                    cocos2dxEditBoxHelper.runOnGLThread(new Runnable() {
                                        public void run() {
                                            Cocos2dxEditBoxHelper.__editBoxEditingDidBegin(i14);
                                            cocos2dxEditBox.post(new Runnable() {
                                                public void run() {
                                                    int i10;
                                                    Editable text = cocos2dxEditBox.getText();
                                                    Cocos2dxEditBox cocos2dxEditBox = cocos2dxEditBox;
                                                    if (text != null) {
                                                        i10 = text.length();
                                                    } else {
                                                        i10 = 0;
                                                    }
                                                    cocos2dxEditBox.setSelection(i10);
                                                }
                                            });
                                        }
                                    });
                                    cocos2dxEditBoxHelper.setFrameLayoutEnableForceDoLayout(true);
                                    cocos2dxEditBoxHelper.setGLSurfaceViewSoftKeyboardShown(true);
                                    Log.d(Cocos2dxEditBoxHelper.TAG, "edit box get focus");
                                    return;
                                }
                                cocos2dxEditBox.setVisibility(8);
                                cocos2dxEditBoxHelper.runOnGLThread(new Runnable() {
                                    public void run() {
                                        String str;
                                        Editable text = cocos2dxEditBox.getText();
                                        int i10 = i14;
                                        if (text != null) {
                                            str = text.toString();
                                        } else {
                                            str = "";
                                        }
                                        Cocos2dxEditBoxHelper.__editBoxEditingDidEnd(i10, str);
                                    }
                                });
                                cocos2dxEditBoxHelper.setFrameLayoutEnableForceDoLayout(false);
                                Log.d(Cocos2dxEditBoxHelper.TAG, "edit box lose focus");
                            }
                        });
                        cocos2dxEditBox.setOnKeyListener(new View.OnKeyListener() {
                            public boolean onKey(View view, int i10, KeyEvent keyEvent) {
                                if (keyEvent.getAction() != 0 || i10 != 66 || (cocos2dxEditBox.getInputType() & 131072) == 131072) {
                                    return false;
                                }
                                cocos2dxEditBoxHelper.closeKeyboard();
                                cocos2dxEditBoxHelper.requestGLSurfaceViewFocus();
                                return true;
                            }
                        });
                        cocos2dxEditBox.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                            public boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
                                if (i10 != 6) {
                                    return false;
                                }
                                cocos2dxEditBoxHelper.closeKeyboard();
                                cocos2dxEditBoxHelper.requestGLSurfaceViewFocus();
                                return false;
                            }
                        });
                        cocos2dxEditBoxHelper.mEditBox = cocos2dxEditBox;
                    }
                }
            });
        }
        int i19 = mViewTag;
        mViewTag = i19 + 1;
        return i19;
    }

    private static native void editBoxEditingChanged(int i10, String str);

    private static native void editBoxEditingDidBegin(int i10);

    private static native void editBoxEditingDidEnd(int i10, String str);

    private static native void editBoxNativeControlDestroyed(int i10);

    private static Cocos2dxEditBoxHelper getEditBoxHelper(int i10) {
        Log.d(TAG, "edit box helper get from array key:" + i10);
        for (Map.Entry<Long, Cocos2dxEditBoxHelper> value : mEditBoxArray.entrySet()) {
            Cocos2dxEditBoxHelper cocos2dxEditBoxHelper = (Cocos2dxEditBoxHelper) value.getValue();
            if (cocos2dxEditBoxHelper.mEditBoxIndex == i10) {
                return cocos2dxEditBoxHelper;
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static Cocos2dxEditBox getFromEditBoxArray(int i10) {
        Log.d(TAG, "edit box get from array key:" + i10);
        for (Map.Entry<Long, Cocos2dxEditBoxHelper> value : mEditBoxArray.entrySet()) {
            Cocos2dxEditBoxHelper cocos2dxEditBoxHelper = (Cocos2dxEditBoxHelper) value.getValue();
            if (cocos2dxEditBoxHelper.mEditBoxIndex == i10) {
                return cocos2dxEditBoxHelper.mEditBox;
            }
        }
        return null;
    }

    public static void removeEditBox(final int i10) {
        Cocos2dxEditBoxHelper editBoxHelper = getEditBoxHelper(i10);
        if (editBoxHelper != null) {
            editBoxHelper.runOnUiThread(new Runnable() {
                public void run() {
                    Cocos2dxEditBox k10 = Cocos2dxEditBoxHelper.removeFromEditBoxArray(i10);
                    if (k10 != null) {
                        ViewParent parent = k10.getParent();
                        if (parent instanceof ViewGroup) {
                            ((ViewGroup) parent).removeView(k10);
                        }
                        Log.e(Cocos2dxEditBoxHelper.TAG, "remove EditBox index:" + i10);
                    }
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public static Cocos2dxEditBox removeFromEditBoxArray(int i10) {
        Log.d(TAG, "edit box get from array key:" + i10);
        for (Map.Entry<Long, Cocos2dxEditBoxHelper> value : mEditBoxArray.entrySet()) {
            Cocos2dxEditBoxHelper cocos2dxEditBoxHelper = (Cocos2dxEditBoxHelper) value.getValue();
            if (cocos2dxEditBoxHelper.mEditBoxIndex == i10) {
                mEditBoxArray.remove(Long.valueOf(cocos2dxEditBoxHelper.mGameId));
                return cocos2dxEditBoxHelper.mEditBox;
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public void requestGLSurfaceViewFocus() {
        Cocos2dxGLSurfaceView gLSurfaceView;
        GLViewInterface gLViewInterface = this.mGlViewInterface;
        if (gLViewInterface != null && (gLSurfaceView = gLViewInterface.getGLSurfaceView()) != null) {
            gLSurfaceView.requestFocus();
        }
    }

    /* access modifiers changed from: private */
    public void runOnGLThread(Runnable runnable) {
        GLViewInterface gLViewInterface = this.mGlViewInterface;
        if (gLViewInterface != null) {
            gLViewInterface.runOnGLThread(runnable);
        }
    }

    private void runOnUiThread(Runnable runnable) {
        Activity activity = this.mActivity;
        if (activity != null) {
            activity.runOnUiThread(runnable);
        }
    }

    public static void setEditBoxViewRect(int i10, int i11, int i12, int i13, int i14) {
        Cocos2dxEditBoxHelper editBoxHelper = getEditBoxHelper(i10);
        if (editBoxHelper != null) {
            final int i15 = i10;
            final int i16 = i11;
            final int i17 = i12;
            final int i18 = i13;
            final int i19 = i14;
            editBoxHelper.runOnUiThread(new Runnable() {
                public void run() {
                    Cocos2dxEditBox j10 = Cocos2dxEditBoxHelper.getFromEditBoxArray(i15);
                    if (j10 != null) {
                        j10.setEditBoxViewRect(i16, i17, i18, i19);
                    }
                }
            });
        }
    }

    public static void setFont(final int i10, final String str, final float f10) {
        final Cocos2dxEditBoxHelper editBoxHelper = getEditBoxHelper(i10);
        if (editBoxHelper != null) {
            editBoxHelper.runOnUiThread(new Runnable() {
                public void run() {
                    Cocos2dxEditBox j10 = Cocos2dxEditBoxHelper.getFromEditBoxArray(i10);
                    if (j10 != null) {
                        Typeface typeface = Typeface.DEFAULT;
                        if (!str.isEmpty()) {
                            try {
                                typeface = Cocos2dxTypefaces.get(editBoxHelper.mActivity, str);
                            } catch (Exception unused) {
                                Log.e(Cocos2dxEditBoxHelper.TAG, "Font: " + str + " is not exist in the assets.");
                            }
                        }
                        if (f10 >= 0.0f && editBoxHelper.mActivity != null) {
                            j10.setTextSize(1, f10 / editBoxHelper.mActivity.getResources().getDisplayMetrics().density);
                        }
                        j10.setTypeface(typeface);
                    }
                }
            });
        }
    }

    public static void setFontColor(int i10, int i11, int i12, int i13, int i14) {
        Cocos2dxEditBoxHelper editBoxHelper = getEditBoxHelper(i10);
        if (editBoxHelper != null) {
            final int i15 = i10;
            final int i16 = i14;
            final int i17 = i11;
            final int i18 = i12;
            final int i19 = i13;
            editBoxHelper.runOnUiThread(new Runnable() {
                public void run() {
                    Cocos2dxEditBox j10 = Cocos2dxEditBoxHelper.getFromEditBoxArray(i15);
                    if (j10 != null) {
                        j10.setTextColor(Color.argb(i16, i17, i18, i19));
                    }
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void setFrameLayoutEnableForceDoLayout(boolean z10) {
        ResizeLayout resizeLayout = this.mFrameLayout;
        if (resizeLayout != null) {
            resizeLayout.setEnableForceDoLayout(z10);
        }
    }

    /* access modifiers changed from: private */
    public void setGLSurfaceViewSoftKeyboardShown(boolean z10) {
        Cocos2dxGLSurfaceView gLSurfaceView;
        GLViewInterface gLViewInterface = this.mGlViewInterface;
        if (gLViewInterface != null && (gLSurfaceView = gLViewInterface.getGLSurfaceView()) != null) {
            gLSurfaceView.setSoftKeyboardShown(z10);
        }
    }

    public static void setInputFlag(final int i10, final int i11) {
        Cocos2dxEditBoxHelper editBoxHelper = getEditBoxHelper(i10);
        if (editBoxHelper != null) {
            editBoxHelper.runOnUiThread(new Runnable() {
                public void run() {
                    Cocos2dxEditBox j10 = Cocos2dxEditBoxHelper.getFromEditBoxArray(i10);
                    if (j10 != null) {
                        j10.setInputFlag(i11);
                    }
                }
            });
        }
    }

    public static void setInputMode(final int i10, final int i11) {
        Cocos2dxEditBoxHelper editBoxHelper = getEditBoxHelper(i10);
        if (editBoxHelper != null) {
            editBoxHelper.runOnUiThread(new Runnable() {
                public void run() {
                    Cocos2dxEditBox j10 = Cocos2dxEditBoxHelper.getFromEditBoxArray(i10);
                    if (j10 != null) {
                        j10.setInputMode(i11);
                    }
                }
            });
        }
    }

    public static void setInputTextAlignment(final int i10, final int i11) {
        Cocos2dxEditBoxHelper editBoxHelper = getEditBoxHelper(i10);
        if (editBoxHelper != null) {
            editBoxHelper.runOnUiThread(new Runnable() {
                public void run() {
                    int i10;
                    Cocos2dxEditBox j10 = Cocos2dxEditBoxHelper.getFromEditBoxArray(i10);
                    if (j10 != null) {
                        int i11 = i11;
                        if (i11 == 0) {
                            i10 = 8388611;
                        } else if (i11 == 2) {
                            i10 = 8388613;
                        } else {
                            i10 = 17;
                        }
                        j10.setGravity(i10);
                    }
                }
            });
        }
    }

    public static void setMaxLength(final int i10, final int i11) {
        Cocos2dxEditBoxHelper editBoxHelper = getEditBoxHelper(i10);
        if (editBoxHelper != null) {
            editBoxHelper.runOnUiThread(new Runnable() {
                public void run() {
                    Cocos2dxEditBox j10 = Cocos2dxEditBoxHelper.getFromEditBoxArray(i10);
                    if (j10 != null) {
                        j10.setMaxLength(i11);
                    }
                }
            });
        }
    }

    public static void setPlaceHolderText(final int i10, final String str) {
        Cocos2dxEditBoxHelper editBoxHelper = getEditBoxHelper(i10);
        if (editBoxHelper != null) {
            editBoxHelper.runOnUiThread(new Runnable() {
                public void run() {
                    Cocos2dxEditBox j10 = Cocos2dxEditBoxHelper.getFromEditBoxArray(i10);
                    if (j10 != null) {
                        j10.setHint(str);
                    }
                }
            });
        }
    }

    public static void setPlaceHolderTextColor(int i10, int i11, int i12, int i13, int i14) {
        Cocos2dxEditBoxHelper editBoxHelper = getEditBoxHelper(i10);
        if (editBoxHelper != null) {
            final int i15 = i10;
            final int i16 = i14;
            final int i17 = i11;
            final int i18 = i12;
            final int i19 = i13;
            editBoxHelper.runOnUiThread(new Runnable() {
                public void run() {
                    Cocos2dxEditBox j10 = Cocos2dxEditBoxHelper.getFromEditBoxArray(i15);
                    if (j10 != null) {
                        j10.setHintTextColor(Color.argb(i16, i17, i18, i19));
                    }
                }
            });
        }
    }

    public static void setReturnType(final int i10, final int i11) {
        Cocos2dxEditBoxHelper editBoxHelper = getEditBoxHelper(i10);
        if (editBoxHelper != null) {
            editBoxHelper.runOnUiThread(new Runnable() {
                public void run() {
                    Cocos2dxEditBox j10 = Cocos2dxEditBoxHelper.getFromEditBoxArray(i10);
                    if (j10 != null) {
                        j10.setReturnType(i11);
                    }
                }
            });
        }
    }

    public static void setText(final int i10, final String str) {
        Cocos2dxEditBoxHelper editBoxHelper = getEditBoxHelper(i10);
        if (editBoxHelper != null) {
            editBoxHelper.runOnUiThread(new Runnable() {
                public void run() {
                    Cocos2dxEditBox j10 = Cocos2dxEditBoxHelper.getFromEditBoxArray(i10);
                    if (j10 != null) {
                        j10.setText(str);
                    }
                }
            });
        }
    }

    public static void setVisible(final int i10, final boolean z10) {
        final Cocos2dxEditBoxHelper editBoxHelper = getEditBoxHelper(i10);
        if (editBoxHelper != null) {
            editBoxHelper.runOnUiThread(new Runnable() {
                public void run() {
                    int i10;
                    Cocos2dxEditBox j10 = Cocos2dxEditBoxHelper.getFromEditBoxArray(i10);
                    if (j10 != null) {
                        if (z10) {
                            i10 = 0;
                        } else {
                            i10 = 8;
                        }
                        j10.setVisibility(i10);
                        if (z10) {
                            j10.requestFocus();
                            editBoxHelper.openKeyboard();
                            return;
                        }
                        editBoxHelper.requestGLSurfaceViewFocus();
                        editBoxHelper.closeKeyboard();
                        return;
                    }
                    Log.d(Cocos2dxEditBoxHelper.TAG, "edit box not found in set visible array index:" + i10);
                }
            });
        }
    }

    public void closeKeyboard() {
        Activity activity;
        if (this.mEditBox != null && (activity = this.mActivity) != null) {
            ((InputMethodManager) activity.getSystemService("input_method")).hideSoftInputFromWindow(this.mEditBox.getWindowToken(), 0);
            setGLSurfaceViewSoftKeyboardShown(false);
        }
    }

    public int convertToSP(float f10) {
        return (int) TypedValue.applyDimension(2, f10, this.mActivity.getResources().getDisplayMetrics());
    }

    public void destroy() {
        this.mFrameLayout = null;
        this.mGlViewInterface = null;
        this.mActivity = null;
        __editBoxNativeControlDestroyed(this.mEditBoxIndex);
        mEditBoxArray.remove(Long.valueOf(this.mGameId));
    }

    public void openKeyboard() {
        Activity activity;
        if (this.mEditBox != null && (activity = this.mActivity) != null) {
            ((InputMethodManager) activity.getSystemService("input_method")).showSoftInput(this.mEditBox, 0);
            setGLSurfaceViewSoftKeyboardShown(true);
        }
    }
}
