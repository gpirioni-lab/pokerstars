package com.pokerstars.mpbba.impl.components;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.c;
import androidx.core.content.a;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.m;
import androidx.fragment.app.s;
import com.pokerstars.mpbba.R;
import com.pokerstars.mpbba.api.AlertDialogBuilderFactory;
import com.pokerstars.mpbba.api.MessageBoxFragmentData;
import com.pokerstars.mpbba.api.Navigator;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.api.StyleManager;
import com.pokerstars.mpbba.api.components.MessageBoxFragment;
import com.pokerstars.mpbba.api.utils.NoSelectionLinkMovementMethod;
import com.pokerstars.mpbba.impl.PlatformApplicationImpl;
import com.pokerstars.mpbba.impl.activities.BaseActivityImpl;
import com.pokerstars.mpbba.impl.utils.HtmlCompat;
import com.pokerstars.mpbba.impl.utils.Notifications;
import com.pokerstars.mpbba.mpbbaConstants;
import com.pokerstars.mpsrv.Translation;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public class MessageBoxFragmentImpl extends m {
    public static final MessageBoxFragment.AlertScreenButton CLOSE_ALERT_SCREEN_BUTTON = new MessageBoxFragment.AlertScreenButton(Translation.translate("TXTCLI_Close"), "close", (Runnable) null);
    private int customViewId = View.generateViewId();
    private Notifications.Listener onLogoutListener = createOnLogoutListener();
    /* access modifiers changed from: private */
    @Nullable
    public DialogOnPresentationChangeListener onPresentationChangeListener = null;

    public static class DialogOnPresentationChangeListener implements Navigator.OnPresentationChangeListener {
        private final WeakReference<MessageBoxFragmentImpl> fragmentWeakReference;
        /* access modifiers changed from: private */
        public final MessageBoxFragmentData messageBoxFragmentData;

        public DialogOnPresentationChangeListener(WeakReference<MessageBoxFragmentImpl> weakReference, MessageBoxFragmentData messageBoxFragmentData2) {
            this.fragmentWeakReference = weakReference;
            this.messageBoxFragmentData = messageBoxFragmentData2;
        }

        public void onPresentationChange(@NonNull Navigator.PresentationChange presentationChange) {
            MessageBoxFragmentImpl messageBoxFragmentImpl = this.fragmentWeakReference.get();
            if (messageBoxFragmentImpl != null && presentationChange.getType() == Navigator.PresentationChangeType.PRESENT && presentationChange.getScreenTag().equals(messageBoxFragmentImpl.getTag())) {
                PlatformApplicationImpl.navigator().setFragmentData(messageBoxFragmentImpl, this.messageBoxFragmentData);
                if (messageBoxFragmentImpl.onPresentationChangeListener != null) {
                    PlatformApplicationImpl.navigator().removeOnPresentationChangeListener(messageBoxFragmentImpl.onPresentationChangeListener);
                    messageBoxFragmentImpl.onPresentationChangeListener = null;
                }
            }
        }
    }

    public static class MessageBoxHtmlStyle {
        public String borderBottomColor = "rgba(0,0,0,0.4)";
        @Nullable
        public String htmlTextColor = null;
        public String navBarBgColor = "black";
        public String navBarTextColor = "white";
    }

    public static class MessageBoxSimpleHtmlWebViewHolderView extends SimpleHtmlWebViewHolderView {
        public MessageBoxSimpleHtmlWebViewHolderView(@NonNull Context context) {
            super(context);
        }

        @NonNull
        public BaseWebViewContainer getWebViewContainer() {
            return new MessageBoxWebContainer();
        }

        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                PlatformApplicationImpl.navigator().handleUserInteraction();
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
    }

    private Notifications.Listener createOnLogoutListener() {
        return new t(this);
    }

    @NonNull
    private DialogOnPresentationChangeListener createOnPresentationChangeListener(MessageBoxFragmentData messageBoxFragmentData) {
        return new DialogOnPresentationChangeListener(new WeakReference(this), messageBoxFragmentData);
    }

    @NonNull
    private DialogInterface.OnClickListener getAlertScreenOnClickListener(@Nullable Runnable runnable, @NonNull String str) {
        return new u(this, runnable, str);
    }

    private static String getHex2DigitColor(int i10) {
        String hexString = Integer.toHexString(i10);
        if (hexString.length() != 1) {
            return hexString;
        }
        return SessionDescription.SUPPORTED_SDP_VERSION + hexString;
    }

    private String getHtmlColorString(@NonNull Activity activity, int i10) {
        int color = a.getColor(activity, i10);
        return getHex2DigitColor(Color.red(color)) + getHex2DigitColor(Color.green(color)) + getHex2DigitColor(Color.blue(color)) + getHex2DigitColor(Color.alpha(color));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$createOnLogoutListener$1(Bundle bundle, Fragment fragment) {
        MessageBoxFragmentData fragmentData = getFragmentData();
        if (fragmentData != null && fragmentData.isAutoDismissOnLogout()) {
            fragmentData.setLogoutOccurred(true);
            removeLogoutListener();
            s activity = getActivity();
            if (!(activity instanceof BaseActivityImpl) || ((BaseActivityImpl) activity).isSaveInstanceStatePerformed()) {
                PlatformApplicationImpl.navigator().dismiss((Fragment) this, getDismissAnimation(), (Navigator.OnCompletedListener) null);
            } else {
                dismissAllowingStateLoss();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$getAlertScreenOnClickListener$0(Runnable runnable, String str, DialogInterface dialogInterface, int i10) {
        if (runnable != null) {
            runnable.run();
        }
        PlatformApplication.getInstance().onButtonClicked(getScreenName(), str);
        PlatformApplicationImpl.navigator().handleUserInteraction();
        dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$removeLogoutListener$2() {
        Notifications.removeListener(Notifications.NotificationType.LOG_OUT, this.onLogoutListener);
    }

    @NonNull
    private String plainNavBarStyle(MessageBoxHtmlStyle messageBoxHtmlStyle) {
        return "<style>h1.navbar {color: " + messageBoxHtmlStyle.navBarTextColor + ";background: " + messageBoxHtmlStyle.navBarBgColor + ";border-bottom: 1px solid rgba(0,0,0,0.2);border-bottom-color: " + messageBoxHtmlStyle.borderBottomColor + ";}</style>";
    }

    private void removeLogoutListener() {
        PlatformApplication.getInstance().post(new v(this));
    }

    private void setAlertScreenButton(c.a aVar, int i10, DialogInterface.OnClickListener onClickListener, String str) {
        if (i10 == 0) {
            aVar.setPositiveButton((CharSequence) str, onClickListener);
        } else if (i10 == 1) {
            aVar.setNegativeButton((CharSequence) str, onClickListener);
        } else if (i10 == 2) {
            aVar.setNeutralButton((CharSequence) str, onClickListener);
        } else {
            throw new IllegalArgumentException("Only 3 buttons are allowed for message box");
        }
    }

    private void setGravity(Dialog dialog) {
        MessageBoxFragmentData fragmentData;
        Window window = dialog.getWindow();
        if (window != null && (fragmentData = getFragmentData()) != null) {
            window.setGravity(fragmentData.getGravity());
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    public c.a createAlertDialogBuilder(@NonNull Context context) {
        c.a aVar;
        AlertDialogBuilderFactory alertDialogBuilderFactory = PlatformApplicationImpl.navigator().getAlertDialogBuilderFactory();
        if (alertDialogBuilderFactory != null) {
            aVar = alertDialogBuilderFactory.createAlertDialogBuilder(context);
        } else {
            aVar = null;
        }
        if (aVar == null) {
            return new c.a(context);
        }
        return aVar;
    }

    public void dismiss() {
        super.dismiss();
        PlatformApplicationImpl.navigator().dismiss((Fragment) this, getDismissAnimation(), (Navigator.OnCompletedListener) null);
    }

    public void dismissAllowingStateLoss() {
        if (isAdded()) {
            super.dismissAllowingStateLoss();
        }
        PlatformApplicationImpl.navigator().dismiss((Fragment) this, getDismissAnimation(), (Navigator.OnCompletedListener) null);
    }

    /* access modifiers changed from: protected */
    @NonNull
    public Navigator.AnimationType getDismissAnimation() {
        return Navigator.AnimationType.SYMMETRIC;
    }

    @Nullable
    public MessageBoxFragmentData getFragmentData() {
        Object obj;
        DialogOnPresentationChangeListener dialogOnPresentationChangeListener = this.onPresentationChangeListener;
        if (dialogOnPresentationChangeListener != null) {
            obj = dialogOnPresentationChangeListener.messageBoxFragmentData;
        } else {
            obj = null;
        }
        if (obj == null) {
            obj = PlatformApplicationImpl.navigator().getFragmentData((Fragment) this);
        }
        if (obj instanceof MessageBoxFragmentData) {
            return (MessageBoxFragmentData) obj;
        }
        return null;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public MessageBoxHtmlStyle getMessageBoxHtmlStyle() {
        MessageBoxHtmlStyle messageBoxHtmlStyle = new MessageBoxHtmlStyle();
        StyleManager.applyStyle((StyleManager.Style) null, "@message_box_html_style", messageBoxHtmlStyle, getContext());
        return messageBoxHtmlStyle;
    }

    @NonNull
    public String getScreenName() {
        MessageBoxFragmentData fragmentData = getFragmentData();
        if (fragmentData != null) {
            return fragmentData.getScreenName();
        }
        return mpbbaConstants.PYRScreenId_Unknown;
    }

    /* access modifiers changed from: protected */
    public MessageBoxFragmentImpl init(String str, String str2, @NonNull String str3) {
        return init(str, str2, CLOSE_ALERT_SCREEN_BUTTON, str3);
    }

    /* access modifiers changed from: protected */
    public MessageBoxFragmentImpl initPlain(String str, @NonNull String str2) {
        return init(new MessageBoxFragmentData().setMessage(str).setWithPadding(false).setScreenName(str2).setAutoDismissOnLogout(true).setStyleHyperLinkColor(false).setPlainMessage(true));
    }

    public void onCancel(@NonNull DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        PlatformApplicationImpl.navigator().handleUserInteraction();
        PlatformApplicationImpl.navigator().dismiss((Fragment) this, getDismissAnimation(), (Navigator.OnCompletedListener) null);
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (this.onLogoutListener == null) {
            this.onLogoutListener = createOnLogoutListener();
        }
    }

    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        int i10;
        s activity = getActivity();
        MessageBoxFragmentData fragmentData = getFragmentData();
        if (fragmentData == null || activity == null) {
            Dialog dialog = new Dialog(activity);
            PlatformApplication.getInstance().post(new w(this));
            return dialog;
        }
        try {
            c.a createAlertDialogBuilder = createAlertDialogBuilder(activity);
            if (fragmentData.isLogoutOccurred()) {
                PlatformApplication.getInstance().post(new w(this));
            } else {
                createAlertDialogBuilder.setTitle((CharSequence) fragmentData.getTitle());
                if (fragmentData.isUseWebView()) {
                    MessageBoxSimpleHtmlWebViewHolderView messageBoxSimpleHtmlWebViewHolderView = new MessageBoxSimpleHtmlWebViewHolderView(activity);
                    messageBoxSimpleHtmlWebViewHolderView.setId(this.customViewId);
                    String message = fragmentData.getMessage();
                    MessageBoxHtmlStyle messageBoxHtmlStyle = getMessageBoxHtmlStyle();
                    String str = message + "<meta name='viewport' content='initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0, user-scalable=no, shrink-to-fit=no'/>";
                    if (!TextUtils.isEmpty(messageBoxHtmlStyle.htmlTextColor)) {
                        str = str + "<style>body{color : " + messageBoxHtmlStyle.htmlTextColor + " }</style>";
                    }
                    if (fragmentData.isStyleHyperLinkColor()) {
                        str = str + "<style>a{color:#" + getHtmlColorString(activity, R.color.colorAccent) + "; text-decoration:none}</style>";
                    }
                    if (fragmentData.isPlainMessage()) {
                        str = str + plainNavBarStyle(messageBoxHtmlStyle);
                    }
                    messageBoxSimpleHtmlWebViewHolderView.setHtmlText(str);
                    messageBoxSimpleHtmlWebViewHolderView.setFragment(this);
                    if (fragmentData.hasPadding()) {
                        int dimensionPixelSize = activity.getResources().getDimensionPixelSize(R.dimen.dialog_webview_padding);
                        messageBoxSimpleHtmlWebViewHolderView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
                    }
                    createAlertDialogBuilder.setView((View) messageBoxSimpleHtmlWebViewHolderView);
                } else {
                    createAlertDialogBuilder.setMessage((CharSequence) HtmlCompat.fromHtml(this, fragmentData.getMessage(), fragmentData.getCustomURLSpanFactory()));
                }
                List<MessageBoxFragment.AlertScreenButton> buttons = fragmentData.getButtons();
                boolean z10 = false;
                if (buttons != null) {
                    i10 = buttons.size();
                    for (int i11 = 0; i11 < i10; i11++) {
                        MessageBoxFragment.AlertScreenButton alertScreenButton = buttons.get(i11);
                        setAlertScreenButton(createAlertDialogBuilder, i11, getAlertScreenOnClickListener(alertScreenButton.getAction(), alertScreenButton.getBusinessEventButtonName()), alertScreenButton.getText());
                    }
                } else {
                    i10 = 0;
                }
                Boolean isCancelable = fragmentData.isCancelable();
                if (isCancelable == null) {
                    if (i10 == 0) {
                        z10 = true;
                    }
                    isCancelable = Boolean.valueOf(z10);
                }
                setCancelable(isCancelable.booleanValue());
            }
            c create = createAlertDialogBuilder.create();
            setGravity(create);
            return create;
        } catch (Throwable th2) {
            PlatformApplicationImpl.navigator().reportExceptionAndRestart("MessageBoxFragmentImpl onCreateDialog() failed", th2);
            return new Dialog(activity);
        }
    }

    public void onDestroy() {
        super.onDestroy();
        removeLogoutListener();
    }

    public void onStart() {
        Window window;
        View decorView;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            View findViewById = decorView.findViewById(16908299);
            if (findViewById instanceof TextView) {
                ((TextView) findViewById).setMovementMethod(NoSelectionLinkMovementMethod.getInstance());
            }
            View findViewById2 = decorView.findViewById(this.customViewId);
            if (findViewById2 instanceof SimpleHtmlWebViewHolderView) {
                ((SimpleHtmlWebViewHolderView) findViewById2).setWindowWidth(window);
            }
        }
    }

    /* access modifiers changed from: protected */
    public MessageBoxFragmentImpl init(String str, String str2, MessageBoxFragment.AlertScreenButton alertScreenButton, @NonNull String str3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(alertScreenButton);
        return init(str, str2, (List<MessageBoxFragment.AlertScreenButton>) arrayList, str3);
    }

    /* access modifiers changed from: protected */
    public MessageBoxFragmentImpl init(String str, String str2, List<MessageBoxFragment.AlertScreenButton> list, @NonNull String str3) {
        return init(str, str2, list, true, str3);
    }

    public MessageBoxFragmentImpl init(String str, String str2, List<MessageBoxFragment.AlertScreenButton> list, boolean z10, @NonNull String str3) {
        if (z10 && list == null) {
            list = new ArrayList<>();
            list.add(CLOSE_ALERT_SCREEN_BUTTON);
        }
        return init(new MessageBoxFragmentData().setTitle(str).setMessage(str2).setButtons(list).setScreenName(str3));
    }

    public MessageBoxFragmentImpl init(@NonNull MessageBoxFragmentData messageBoxFragmentData) {
        Notifications.addListener(Notifications.NotificationType.LOG_OUT, this.onLogoutListener);
        this.onPresentationChangeListener = createOnPresentationChangeListener(messageBoxFragmentData);
        PlatformApplicationImpl.navigator().addOnPresentationChangeListener(this.onPresentationChangeListener);
        return this;
    }
}
