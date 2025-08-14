package com.pokerstars.mppoker.impl;

import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.a;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.pokerstars.mpcocos.CocosDirector;
import com.pokerstars.mppoker.R;
import com.pokerstars.mppoker.impl.SideGameViewHolder;
import com.pokerstars.mppoker.impl.TournDealViewHolder;
import com.pokerstars.mpsrv.Logger;
import com.pokerstars.mpsrv.Translation;
import com.pokerstars.mpsrv.api.SrvWebViewClient;
import com.pokerstars.mpsrv.impl.WebViewUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.cocos2dx.lib.ResizeLayout;

public class GameViewHolder {
    private static final String BACKGROUND_CHEVRON_PATH = "res/themes/landscape/controls/images/background_chevron.png";
    private static final int DARK_COLOR = Color.parseColor("#c0000000");
    private static final int DARK_COLOR_2 = Color.parseColor("#50000000");
    private static final int LAYOUT_TRANSITION_DURATION = 250;
    private static final int LIGHT_COLOR = Color.parseColor("#c0000000");
    private static final int TINT_COLOR = Color.parseColor("#c0b2b2b2");
    /* access modifiers changed from: private */
    public ArrayList<CharSequence> adapterChatLinesArray = new ArrayList<>();
    @Nullable
    private View baseView = null;
    @SuppressLint({"UseSparseArrays"})
    private final ArrayList<ChatTextLine> chatTextLines = new ArrayList<>();
    private ChatViewAdapter chatViewAdapter;
    /* access modifiers changed from: private */
    public final long gameId;
    private boolean handHistoryShown = false;
    /* access modifiers changed from: private */
    public boolean isMinimizedChat = true;
    private final ChatViewSetupData lastChatViewSetupData = new ChatViewSetupData();
    private RecyclerViewWithClickInterceptor recyclerView = null;
    private final SideGameViewHolder sideGameViewHolder = new SideGameViewHolder();
    private SideGameViewHolder.SideGameViewHolderListener sideGameViewHolderListener = null;
    private final TournDealViewHolder tournDealViewHolder = new TournDealViewHolder();
    private TournDealViewHolder.TournDealViewHolderListener tournDealViewHolderListener = null;

    public class ChatViewAdapter extends RecyclerView.h<ChatViewHolder> {

        class ChatViewHolder extends RecyclerView.f0 {
            TextView textView;

            ChatViewHolder(@NonNull View view) {
                super(view);
                this.textView = (TextView) view;
            }
        }

        public ChatViewAdapter() {
        }

        public String getChatString() {
            StringBuilder sb2 = new StringBuilder();
            Iterator it = GameViewHolder.this.adapterChatLinesArray.iterator();
            while (it.hasNext()) {
                sb2.append(((CharSequence) it.next()).toString());
                sb2.append("\n");
            }
            return sb2.toString();
        }

        public int getItemCount() {
            return GameViewHolder.this.adapterChatLinesArray.size();
        }

        public void onBindViewHolder(@NonNull ChatViewHolder chatViewHolder, int i10) {
            chatViewHolder.textView.setText((CharSequence) GameViewHolder.this.adapterChatLinesArray.get(i10));
        }

        @NonNull
        public ChatViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new ChatViewHolder((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mppoker_chat_line_text_view, viewGroup, false));
        }
    }

    private static class ChatViewSetupData {
        float height;
        boolean show;
        float width;

        /* renamed from: x  reason: collision with root package name */
        float f32100x;

        /* renamed from: y  reason: collision with root package name */
        float f32101y;

        private ChatViewSetupData() {
            this.f32100x = 0.0f;
            this.f32101y = 0.0f;
            this.width = 0.0f;
            this.height = 0.0f;
            this.show = false;
        }
    }

    private class HandHistoryWebViewClient extends SrvWebViewClient {
        private HandHistoryWebViewClient() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void lambda$onRenderProcessGone$0(WebView webView, View view) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() > 0 && webView == viewGroup.getChildAt(0)) {
                GameViewHolder.this.showHandHistory(false, false);
                viewGroup.removeAllViews();
                webView.destroy();
            }
        }

        @TargetApi(26)
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            try {
                super.onRenderProcessGone(webView, renderProcessGoneDetail);
                GameViewHolder.this.voidFindViewByIdAndRun(R.id.hand_history_summary_web_view_container, new t0(this, webView));
                return true;
            } catch (Throwable th2) {
                WebViewUtils.reportWebViewException(th2, "HandHistoryWebViewClient.onRenderProcessGone()");
                return true;
            }
        }
    }

    private class TransitionListener implements LayoutTransition.TransitionListener {
        private TransitionListener() {
        }

        public void endTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i10) {
        }

        public void startTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i10) {
        }
    }

    private interface ViewRunnable<V extends View, RET> {
        RET run(@NonNull V v10);
    }

    private interface VoidViewRunnable<V extends View> {
        void run(@NonNull V v10);
    }

    public GameViewHolder(long j10) {
        this.gameId = j10;
    }

    private native void bringStacksToPlay(long j10, int i10);

    private Boolean closeAskForStacksView(boolean z10) {
        return (Boolean) findViewByIdAndRun(R.id.add_stacks_view, new d(z10));
    }

    private Drawable createHorizontalDrawable(boolean z10) {
        float f10;
        float f11;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        float dpToPx = dpToPx(3);
        float f12 = 0.0f;
        if (z10) {
            f11 = dpToPx;
            f10 = 0.0f;
        } else {
            f10 = dpToPx;
            f12 = f10;
            dpToPx = 0.0f;
            f11 = 0.0f;
        }
        gradientDrawable.setCornerRadii(new float[]{dpToPx, dpToPx, f12, f12, f10, f10, f11, f11});
        int[][] iArr = {new int[]{16842919}, new int[]{16842913}, new int[0]};
        int i10 = TINT_COLOR;
        gradientDrawable.setColor(new ColorStateList(iArr, new int[]{i10, i10, DARK_COLOR}));
        gradientDrawable.setStroke((int) dpToPx(1), i10);
        return gradientDrawable;
    }

    private LayoutTransition createLayoutTransition() {
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(250);
        layoutTransition.enableTransitionType(4);
        return layoutTransition;
    }

    private void destroyHandHistoryWebView() {
        voidFindViewByIdAndRun(R.id.hand_history_summary_web_view_container, new d0());
    }

    private float dpToPx(int i10) {
        View view = this.baseView;
        if (view != null) {
            return TypedValue.applyDimension(1, (float) i10, view.getResources().getDisplayMetrics());
        }
        return 0.0f;
    }

    @Nullable
    private <T extends View> T findViewById(int i10) {
        View view = this.baseView;
        if (view != null) {
            return view.findViewById(i10);
        }
        return null;
    }

    @Nullable
    private <V extends View, RET> RET findViewByIdAndRun(int i10, @NonNull ViewRunnable<V, RET> viewRunnable) {
        View findViewById = findViewById(i10);
        if (findViewById != null) {
            return viewRunnable.run(findViewById);
        }
        return null;
    }

    private Drawable getDrawableFromAssets(String str) {
        View view = this.baseView;
        if (view == null) {
            return null;
        }
        try {
            return Drawable.createFromStream(view.getContext().getAssets().open(str), (String) null);
        } catch (IOException e10) {
            log("getDrawableFromAssets() caught IOException " + e10.getMessage());
            return null;
        }
    }

    private native int getGameCurrentOrientation(long j10);

    private native float getMaxRatio(long j10);

    private native float getMinRatio(long j10);

    private native String getPreviousHandHTML(long j10);

    private native String getPreviousHandPlainText(long j10);

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$askForStacks$25(int i10) {
        bringStacksToPlay(this.gameId, i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$askForStacks$26(View view) {
        closeAskForStacksView(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$askForStacks$27(boolean z10, String str, String str2, long j10, AddStacksView addStacksView) {
        boolean z11;
        if (z10) {
            if (addStacksView.getVisibility() != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            addStacksView.setup(str, str2, j10, new v(this), new w(this), z11);
            return;
        }
        closeAskForStacksView(true);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$attach$11(View view, MotionEvent motionEvent) {
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$attach$12(ViewGroup viewGroup) {
        ViewParent parent = viewGroup.getParent();
        if (parent instanceof ViewGroup) {
            View view = new View(this.baseView.getContext());
            view.setVisibility(0);
            view.setAlpha(0.0f);
            view.setFocusable(false);
            view.setOnTouchListener(new u());
            view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            ViewGroup viewGroup2 = (ViewGroup) parent;
            viewGroup2.addView(view, viewGroup2.indexOfChild(viewGroup) + 1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$attach$13(View view) {
        if (this.isMinimizedChat) {
            setChatMode(false, true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$attach$14(ViewGroup viewGroup) {
        viewGroup.setTag("MaxChat");
        viewGroup.addView(this.recyclerView, -1, -1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean lambda$attach$15(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            return false;
        }
        String charSequence = textView.getText().toString();
        sendChatText(this.gameId, charSequence, charSequence.length());
        textView.setText("");
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$attach$16(EditText editText) {
        editText.setOnEditorActionListener(new c0(this));
        editText.setHint(Translation.translate("TXTCLI_Enter_your_chat_text_here"));
        editText.setTag("EditChat");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$attach$17(View view) {
        setChatMode(true, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$attach$18(ImageView imageView) {
        imageView.setTag("MinChat");
        imageView.setOnClickListener(new m(this));
        imageView.setImageDrawable(getDrawableFromAssets(BACKGROUND_CHEVRON_PATH));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$closeAskForStacksView$28(boolean z10, AddStacksView addStacksView) {
        if (addStacksView.getVisibility() == 8) {
            return Boolean.FALSE;
        }
        addStacksView.setStacksVisibility(false, z10);
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$destroyHandHistoryWebView$34(View view) {
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getChildCount() > 0) {
            viewGroup.removeAllViews();
            ((WebView) viewGroup.getChildAt(0)).destroy();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$setChatMode$30(View view) {
        view.setVisibility(this.isMinimizedChat ? 8 : 0);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$setHandVisibilityMode$31(boolean z10, View view) {
        view.setVisibility(z10 ? 0 : 8);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$setHandVisibilityMode$32(boolean z10, View view) {
        view.setVisibility(z10 ? 8 : 0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$setupSideGameView$20(final boolean z10, final boolean z11, String str, final ViewGroup viewGroup) {
        AnonymousClass4 r52 = new SideGameViewHolder.SideGameViewHolderListener() {
            public void onDidFinishNavigation() {
                boolean z10 = z10;
                if (z10) {
                    GameViewHolder.setVerticalSlidingViewVisibility(viewGroup, z10, z11);
                } else {
                    viewGroup.setVisibility(8);
                }
            }

            public void onPostMessage(long j10, String str, String str2) {
                GameViewHolder.this.sendSideGameJavascriptNative(j10, str, str2);
            }

            public void onRenderProcessGone() {
                GameViewHolder.setVerticalSlidingViewVisibility(viewGroup, false, false);
            }
        };
        this.sideGameViewHolderListener = r52;
        this.sideGameViewHolder.attach(viewGroup, this.gameId, str, r52);
        if (this.baseView != null) {
            viewGroup.getLayoutParams().width = Math.min((int) dpToPx(500), this.baseView.getMeasuredWidth());
        }
        ((ViewGroup) findViewById(R.id.side_game_frame_layout)).setOnTouchListener(new View.OnTouchListener() {
            public boolean onTouch(View view, MotionEvent motionEvent) {
                GameViewHolder.this.sideGameShow(false);
                return false;
            }
        });
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$showChatView$8(boolean z10, View view) {
        int i10 = 0;
        if (!z10 && !this.isMinimizedChat) {
            setChatMode(true, false);
        }
        if (!z10) {
            i10 = 8;
        }
        view.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$showChatViewFullScreen$9(View view) {
        if (this.isMinimizedChat) {
            setChatMode(false, false);
        }
        view.setVisibility(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$showHandHistory$0(HorizontalMenuSelectorView horizontalMenuSelectorView, TextView textView, TextView textView2, View view) {
        setDetailsViewSelected(horizontalMenuSelectorView, textView, textView2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$showHandHistory$1(HorizontalMenuSelectorView horizontalMenuSelectorView, TextView textView, TextView textView2, View view) {
        lambda$showHandHistory$3(horizontalMenuSelectorView, textView, textView2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$showHandHistory$2(View view) {
        showHandHistory(false, true);
        notifyUserActionReported(0, "PYR_82422_Cocos_Table_Events", "tap", "view_previous_hand_close");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$showHandHistory$4(HorizontalMenuSelectorView horizontalMenuSelectorView) {
        if (horizontalMenuSelectorView.getContainer() != null && horizontalMenuSelectorView.getContainer().getChildCount() == 0) {
            horizontalMenuSelectorView.setUnderlineColor(0);
            LayoutInflater from = LayoutInflater.from(this.baseView.getContext());
            if (from != null) {
                ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{16842919}, new int[]{16842913}, new int[0]}, new int[]{DARK_COLOR_2, LIGHT_COLOR, TINT_COLOR});
                int i10 = R.layout.mppoker_hand_details_horizontal_menu_item;
                TextView textView = (TextView) from.inflate(i10, horizontalMenuSelectorView, false);
                textView.setBackground(createHorizontalDrawable(true));
                TextView textView2 = (TextView) from.inflate(i10, horizontalMenuSelectorView, false);
                textView2.setBackground(createHorizontalDrawable(false));
                ImageView imageView = (ImageView) from.inflate(R.layout.mppoker_hand_history_minimize, horizontalMenuSelectorView, false);
                textView2.setText(Translation.translate("TXTCLI_Details"));
                textView2.setTextColor(colorStateList);
                textView2.setOnClickListener(new x(this, horizontalMenuSelectorView, textView, textView2));
                textView.setText(Translation.translate("TXTCLI_Summary"));
                textView.setTextColor(colorStateList);
                textView.setOnClickListener(new y(this, horizontalMenuSelectorView, textView, textView2));
                imageView.setOnClickListener(new a0(this));
                imageView.setImageDrawable(getDrawableFromAssets(BACKGROUND_CHEVRON_PATH));
                horizontalMenuSelectorView.addItem(textView, 1.0f);
                horizontalMenuSelectorView.addItem(textView2, 1.0f);
                horizontalMenuSelectorView.addItem(imageView, 0.1f);
                horizontalMenuSelectorView.setWeightSum(2.1f);
                textView.post(new b0(this, horizontalMenuSelectorView, textView, textView2));
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$showHandHistory$5(TextView textView) {
        textView.setText(getPreviousHandPlainText(this.gameId));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$showHandHistory$6(boolean z10, final boolean z11, ViewGroup viewGroup) {
        int i10;
        if (z10) {
            LayoutTransition createLayoutTransition = createLayoutTransition();
            createLayoutTransition.addTransitionListener(new LayoutTransition.TransitionListener() {
                public void endTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i10) {
                    layoutTransition.disableTransitionType(4);
                    GameViewHolder.this.voidFindViewByIdAndRun(R.id.hand_history_container, new n0());
                }

                public void startTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i10) {
                    if (z11) {
                        GameViewHolder.this.voidFindViewByIdAndRun(R.id.hand_history_container, new m0());
                    }
                }
            });
            viewGroup.setLayoutTransition(createLayoutTransition);
        }
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (z11) {
            i10 = -1;
        } else {
            i10 = 0;
        }
        layoutParams.height = i10;
        viewGroup.setLayoutParams(layoutParams);
    }

    /* JADX WARNING: type inference failed for: r6v2, types: [android.view.View] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void lambda$showHandHistoryWebView$33(android.view.View r6) {
        /*
            r5 = this;
            r0 = r6
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            int r1 = r0.getChildCount()
            r2 = 0
            r3 = 0
            if (r1 != 0) goto L_0x0029
            android.webkit.WebView r1 = new android.webkit.WebView
            android.content.Context r6 = r6.getContext()
            r1.<init>(r6)
            r1.setBackgroundColor(r3)
            com.pokerstars.mppoker.impl.GameViewHolder$HandHistoryWebViewClient r6 = new com.pokerstars.mppoker.impl.GameViewHolder$HandHistoryWebViewClient
            r6.<init>()
            r1.setWebViewClient(r6)
            android.widget.FrameLayout$LayoutParams r6 = new android.widget.FrameLayout$LayoutParams
            r3 = -1
            r6.<init>(r3, r3)
            r0.addView(r1, r6)
            goto L_0x0030
        L_0x0029:
            android.view.View r6 = r0.getChildAt(r3)
            r1 = r6
            android.webkit.WebView r1 = (android.webkit.WebView) r1
        L_0x0030:
            long r3 = r5.gameId
            java.lang.String r6 = r5.getPreviousHandHTML(r3)
            java.lang.String r0 = "text/html"
            r1.loadData(r6, r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mppoker.impl.GameViewHolder.lambda$showHandHistoryWebView$33(android.view.View):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$showTournDealView$19(boolean z10, final boolean z11, long j10, String str, final FrameLayout frameLayout) {
        if (z10) {
            AnonymousClass3 r52 = new TournDealViewHolder.TournDealViewHolderListener() {
                public void onDidFinishNavigation() {
                    GameViewHolder.setVerticalSlidingViewVisibility(frameLayout, true, z11);
                }

                public void onRenderProcessGone() {
                    GameViewHolder.setVerticalSlidingViewVisibility(frameLayout, false, false);
                }
            };
            this.tournDealViewHolderListener = r52;
            this.tournDealViewHolder.attach(frameLayout, j10, str, r52);
            return;
        }
        setVerticalSlidingViewVisibility(frameLayout, false, z11);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$sideGameExecuteJS$22(String str, ViewGroup viewGroup) {
        SideGameViewHolder sideGameViewHolder2;
        if (viewGroup.getChildCount() != 0 && (sideGameViewHolder2 = this.sideGameViewHolder) != null) {
            sideGameViewHolder2.executeJavascript(str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$sideGameLoadUrl$21(String str, boolean z10, boolean z11, ViewGroup viewGroup) {
        if (viewGroup.getChildCount() != 0) {
            SideGameViewHolder sideGameViewHolder2 = this.sideGameViewHolder;
            if (sideGameViewHolder2 != null) {
                sideGameViewHolder2.setUrl(str);
                return;
            }
            return;
        }
        setupSideGameView(z10, str, z11);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$sideGameShow$23(boolean z10, ViewGroup viewGroup) {
        int i10;
        if (viewGroup.getChildCount() != 0 && this.sideGameViewHolder != null) {
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            viewGroup.setVisibility(i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$sideGameToggle$24(ViewGroup viewGroup) {
        if (viewGroup.getChildCount() != 0 && this.sideGameViewHolder != null) {
            int i10 = 8;
            if (viewGroup.getVisibility() == 8) {
                i10 = 0;
            }
            viewGroup.setVisibility(i10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$updateTableSize$10(ViewGroup viewGroup) {
        if (viewGroup.getChildCount() != 0 && this.sideGameViewHolder != null) {
            viewGroup.getLayoutParams().width = Math.min((int) dpToPx(500), this.baseView.getMeasuredWidth());
        }
    }

    private native void loadSideGame(long j10);

    private void log(String str) {
        Logger.log(true, GameViewHolder.class.getSimpleName() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + str);
    }

    private native void notifyChatWindowOpen(long j10);

    private native void notifyUserActionReported(long j10, String str, String str2, String str3);

    private native void requestHideReplayer(long j10);

    /* access modifiers changed from: private */
    public void scrollChatToBottom() {
        RecyclerViewWithClickInterceptor recyclerViewWithClickInterceptor = this.recyclerView;
        if (recyclerViewWithClickInterceptor != null) {
            recyclerViewWithClickInterceptor.smoothScrollToPosition(this.adapterChatLinesArray.size());
        }
    }

    private native void sendChatText(long j10, String str, int i10);

    /* access modifiers changed from: private */
    public native void sendSideGameJavascriptNative(long j10, String str, String str2);

    private void setChatMode(boolean z10, boolean z11) {
        float f10;
        float f11;
        log("setChatMode() requestMinimize " + z10 + " animate " + z11);
        if (this.baseView != null) {
            if (this.isMinimizedChat && !z10) {
                notifyChatWindowOpen(this.gameId);
            }
            if (z10) {
                boolean z12 = this.isMinimizedChat;
            }
            this.isMinimizedChat = z10;
            ViewGroup viewGroup = (ViewGroup) findViewById(R.id.table_chat_container);
            ViewGroup.LayoutParams layoutParams = null;
            if (viewGroup != null) {
                layoutParams = viewGroup.getLayoutParams();
            }
            float f12 = 0.0f;
            float f13 = -1.0f;
            if (this.isMinimizedChat) {
                ChatViewSetupData chatViewSetupData = this.lastChatViewSetupData;
                f13 = chatViewSetupData.height;
                float f14 = chatViewSetupData.width;
                float f15 = chatViewSetupData.f32100x;
                f11 = chatViewSetupData.f32101y;
                float f16 = f15;
                f10 = f14;
                f12 = f16;
            } else {
                f11 = 0.0f;
                f10 = -1.0f;
            }
            InputMethodManager inputMethodManager = (InputMethodManager) this.baseView.getContext().getSystemService("input_method");
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(viewGroup.getWindowToken(), 0);
            }
            if (z11) {
                if (this.isMinimizedChat) {
                    voidFindViewByIdAndRun(R.id.table_chat_edit_text_container, new s());
                }
                LayoutTransition createLayoutTransition = createLayoutTransition();
                createLayoutTransition.addTransitionListener(new TransitionListener() {
                    /* access modifiers changed from: private */
                    public /* synthetic */ void lambda$endTransition$1(View view) {
                        view.setVisibility(GameViewHolder.this.isMinimizedChat ? 8 : 0);
                    }

                    public void endTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i10) {
                        layoutTransition.disableTransitionType(4);
                        GameViewHolder.this.voidFindViewByIdAndRun(R.id.table_chat_container, new q0());
                        GameViewHolder.this.voidFindViewByIdAndRun(R.id.table_chat_edit_text_container, new r0(this));
                        GameViewHolder.this.scrollChatToBottom();
                    }
                });
                viewGroup.setLayoutTransition(createLayoutTransition);
            } else {
                voidFindViewByIdAndRun(R.id.table_chat_edit_text_container, new t(this));
                scrollChatToBottom();
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.height = (int) f13;
                marginLayoutParams.width = (int) f10;
                marginLayoutParams.leftMargin = (int) f12;
                marginLayoutParams.topMargin = (int) f11;
                viewGroup.setLayoutParams(marginLayoutParams);
            }
        }
    }

    private void setDetailsViewSelected(HorizontalMenuSelectorView horizontalMenuSelectorView, TextView textView, TextView textView2) {
        setHandVisibilityMode(true);
        horizontalMenuSelectorView.setSelectedItem(textView2, false);
        textView2.setSelected(true);
        textView.setSelected(false);
        notifyUserActionReported(0, "PYR_82422_Cocos_Table_Events", "tap", "view_previous_hand_details");
    }

    private void setHandVisibilityMode(boolean z10) {
        voidFindViewByIdAndRun(R.id.hand_history_details_container, new h(z10));
        voidFindViewByIdAndRun(R.id.hand_history_summary_web_view_container, new i(z10));
    }

    /* access modifiers changed from: private */
    /* renamed from: setSummaryViewSelected */
    public void lambda$showHandHistory$3(HorizontalMenuSelectorView horizontalMenuSelectorView, TextView textView, TextView textView2) {
        setHandVisibilityMode(false);
        horizontalMenuSelectorView.setSelectedItem(textView, false);
        textView.setSelected(true);
        textView2.setSelected(false);
        notifyUserActionReported(0, "PYR_82422_Cocos_Table_Events", "tap", "view_previous_hand_summary");
    }

    /* access modifiers changed from: private */
    public static void setVerticalSlidingViewVisibility(View view, boolean z10, boolean z11) {
        int i10;
        if (z11) {
            AnimationHelper.animateVerticalSlidingView(view, z10);
            return;
        }
        if (z10) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        view.setVisibility(i10);
    }

    private void showHandHistoryWebView() {
        voidFindViewByIdAndRun(R.id.hand_history_summary_web_view_container, new j(this));
    }

    /* access modifiers changed from: private */
    public <V extends View> void voidFindViewByIdAndRun(int i10, @NonNull VoidViewRunnable<V> voidViewRunnable) {
        View findViewById = findViewById(i10);
        if (findViewById != null) {
            voidViewRunnable.run(findViewById);
        }
    }

    public void askForStacks(String str, String str2, long j10, boolean z10) {
        voidFindViewByIdAndRun(R.id.add_stacks_view, new e(this, z10, str, str2, j10));
    }

    public void attach(ViewGroup viewGroup) {
        View view = this.baseView;
        if (view != null) {
            if (view.getParent().getParent() == viewGroup) {
                loadSideGame(this.gameId);
                return;
            }
            detach();
        }
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mppoker_game_view_holder_layout, viewGroup, false);
        viewGroup.addView(inflate);
        this.baseView = inflate.findViewById(R.id.game_view_holder_layout_base_view);
        final View view2 = new View(viewGroup.getContext());
        view2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        view2.setBackgroundColor(-16777216);
        view2.setVisibility(0);
        View view3 = this.baseView;
        if (view3 instanceof ViewGroup) {
            ((ViewGroup) view3).addView(view2);
        }
        inflate.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
            /* access modifiers changed from: private */
            public static /* synthetic */ void lambda$onLayoutChange$0() {
            }

            public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                boolean z10;
                if (i13 - i11 > i12 - i10) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                CocosDirector.setOrientation(GameViewHolder.this.gameId, z10, new Runnable() {
                    public void run() {
                        GameViewHolder.this.updateTableSize();
                        if (view2.getVisibility() != 8) {
                            View view = view2;
                            view.postDelayed(new p0(view), 333);
                        }
                    }
                });
                ReplayerGameViewHolder replayerGameViewHolder = ReplayerGameViewHolder.getReplayerGameViewHolder(GameViewHolder.this.gameId);
                if (replayerGameViewHolder != null) {
                    CocosDirector.setOrientation(replayerGameViewHolder.getGameId(), z10, new o0());
                }
            }
        });
        loadSideGame(this.gameId);
        int i10 = R.id.cocos_game_container;
        voidFindViewByIdAndRun(i10, new g0(this));
        this.chatViewAdapter = new ChatViewAdapter();
        RecyclerViewWithClickInterceptor recyclerViewWithClickInterceptor = new RecyclerViewWithClickInterceptor(this.baseView.getContext());
        this.recyclerView = recyclerViewWithClickInterceptor;
        recyclerViewWithClickInterceptor.setBackground(a.getDrawable(this.baseView.getContext(), R.drawable.mppoker_chat_background));
        this.recyclerView.setInterceptorClickListener(new h0(this));
        int dpToPx = (int) dpToPx(5);
        this.recyclerView.setPadding(dpToPx, dpToPx, dpToPx, dpToPx);
        this.recyclerView.setAdapter(this.chatViewAdapter);
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.baseView.getContext(), 1, false));
        voidFindViewByIdAndRun(R.id.table_chat_container, new i0(this));
        voidFindViewByIdAndRun(R.id.table_chat_edit_text, new j0(this));
        voidFindViewByIdAndRun(R.id.table_chat_minimize, new k0(this));
        CocosDirector.attachGame(this.gameId, (ResizeLayout) this.baseView.findViewById(i10));
        attachReplayer();
    }

    public void attachReplayer() {
        View view;
        ReplayerGameViewHolder replayerGameViewHolder = ReplayerGameViewHolder.getReplayerGameViewHolder(this.gameId);
        if (replayerGameViewHolder != null && (view = this.baseView) != null) {
            replayerGameViewHolder.attach(view);
        }
    }

    public void chatChanged(@Nullable String str) {
        voidFindViewByIdAndRun(R.id.table_chat_edit_text, new e0(str));
    }

    public void chatLinesChanged(ChatTextLine[] chatTextLineArr, @Nullable int[] iArr) {
        if (iArr == null) {
            this.chatTextLines.clear();
        } else if (iArr.length > 0) {
            ArrayList arrayList = new ArrayList();
            long size = (long) this.chatTextLines.size();
            for (int i10 : iArr) {
                if (size > ((long) i10)) {
                    arrayList.add(this.chatTextLines.get(i10));
                }
            }
            this.chatTextLines.removeAll(arrayList);
        }
        this.chatTextLines.addAll(Arrays.asList(chatTextLineArr));
        this.adapterChatLinesArray = new ArrayList<>();
        Iterator<ChatTextLine> it = this.chatTextLines.iterator();
        while (it.hasNext()) {
            ChatTextLine next = it.next();
            if (!next.hidden && !TextUtils.isEmpty(next.text)) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append(next.text);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(next.color), 0, next.text.length(), 33);
                this.adapterChatLinesArray.add(spannableStringBuilder);
            }
        }
        ChatViewAdapter chatViewAdapter2 = this.chatViewAdapter;
        if (chatViewAdapter2 != null) {
            chatViewAdapter2.notifyDataSetChanged();
        }
        scrollChatToBottom();
    }

    public void detach() {
        if (this.baseView != null) {
            detachReplayer();
            CocosDirector.detachGame(this.gameId, (ResizeLayout) this.baseView.findViewById(R.id.cocos_game_container));
            setChatMode(true, false);
            showHandHistory(false, false);
            destroyHandHistoryWebView();
            closeAskForStacksView(false);
            showTournDealView(this.gameId, false, (String) null, false);
            this.tournDealViewHolder.detach();
            this.sideGameViewHolder.detach();
            View view = (View) this.baseView.getParent();
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view);
            }
            this.baseView = null;
            RecyclerViewWithClickInterceptor recyclerViewWithClickInterceptor = this.recyclerView;
            if (recyclerViewWithClickInterceptor != null) {
                recyclerViewWithClickInterceptor.setAdapter((RecyclerView.h) null);
                this.recyclerView = null;
            }
            this.chatViewAdapter = null;
        }
    }

    public void detachReplayer() {
        ReplayerGameViewHolder replayerGameViewHolder = ReplayerGameViewHolder.getReplayerGameViewHolder(this.gameId);
        if (replayerGameViewHolder != null) {
            replayerGameViewHolder.detach();
        }
    }

    public boolean isVisible() {
        View view = this.baseView;
        if (view != null && view.isShown()) {
            Rect rect = new Rect();
            if (this.baseView.getGlobalVisibleRect(rect)) {
                DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
                return Rect.intersects(rect, new Rect(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels));
            }
        }
        return false;
    }

    public boolean onBackPressed() {
        if (ReplayerGameViewHolder.getReplayerGameViewHolder(this.gameId) != null) {
            requestHideReplayer(this.gameId);
            return true;
        } else if (!this.isMinimizedChat) {
            setChatMode(true, true);
            return true;
        } else if (this.handHistoryShown) {
            showHandHistory(false, true);
            return true;
        } else if (Boolean.TRUE.equals(closeAskForStacksView(true))) {
            return true;
        } else {
            return false;
        }
    }

    public void setupChatView(float f10, float f11, float f12, float f13, boolean z10) {
        ChatViewSetupData chatViewSetupData = this.lastChatViewSetupData;
        chatViewSetupData.f32100x = f10;
        chatViewSetupData.f32101y = f11;
        chatViewSetupData.width = f12;
        chatViewSetupData.height = f13;
        chatViewSetupData.show = z10;
        setChatMode(this.isMinimizedChat, false);
        showChatView(this.lastChatViewSetupData.show);
    }

    public void setupSideGameView(boolean z10, String str, boolean z11) {
        voidFindViewByIdAndRun(R.id.side_game_web_view_container, new p(this, z10, z11, str));
    }

    public void showChatView(boolean z10) {
        voidFindViewByIdAndRun(R.id.table_chat_container, new f(this, z10));
    }

    public void showChatViewFullScreen() {
        voidFindViewByIdAndRun(R.id.table_chat_container, new k(this));
    }

    public void showHandHistory(boolean z10, boolean z11) {
        this.handHistoryShown = z10;
        voidFindViewByIdAndRun(R.id.hand_history_horizontal_menu_view, new o(this));
        if (z10) {
            voidFindViewByIdAndRun(R.id.hand_history_details_text_view, new z(this));
            showHandHistoryWebView();
        }
        voidFindViewByIdAndRun(R.id.hand_history_container, new f0(this, z11, z10));
    }

    public void showTournDealView(long j10, boolean z10, String str, boolean z11) {
        voidFindViewByIdAndRun(R.id.tourn_deal_web_view_container, new q(this, z10, z11, j10, str));
    }

    public void sideGameExecuteJS(String str) {
        voidFindViewByIdAndRun(R.id.side_game_web_view_container, new n(this, str));
    }

    public void sideGameLoadUrl(String str, boolean z10, boolean z11) {
        voidFindViewByIdAndRun(R.id.side_game_web_view_container, new g(this, str, z11, z10));
    }

    public void sideGameShow(boolean z10) {
        voidFindViewByIdAndRun(R.id.side_game_web_view_container, new r(this, z10));
    }

    public void sideGameToggle() {
        voidFindViewByIdAndRun(R.id.side_game_web_view_container, new l(this));
    }

    public void updateTableSize() {
        int i10;
        FrameLayout.LayoutParams layoutParams;
        int i11;
        int i12;
        if (this.baseView != null) {
            float minRatio = getMinRatio(this.gameId);
            float maxRatio = getMaxRatio(this.gameId);
            int i13 = 0;
            if (!(minRatio == 0.0f || maxRatio == 0.0f)) {
                ViewGroup viewGroup = (ViewGroup) this.baseView.getParent();
                float height = ((float) viewGroup.getHeight()) / ((float) viewGroup.getWidth());
                if (height > maxRatio) {
                    i12 = (viewGroup.getHeight() - ((int) (((float) viewGroup.getWidth()) * maxRatio))) + 1;
                } else {
                    i12 = 0;
                }
                if (height < minRatio) {
                    i10 = (viewGroup.getWidth() - ((int) (((float) viewGroup.getHeight()) / minRatio))) + 1;
                    i13 = i12;
                    layoutParams = (FrameLayout.LayoutParams) this.baseView.getLayoutParams();
                    i11 = i13 / 2;
                    if (!((layoutParams.bottomMargin + layoutParams.topMargin) / 2 == i11 && (layoutParams.leftMargin + layoutParams.rightMargin) / 2 == i10 / 2)) {
                        int i14 = i10 / 2;
                        layoutParams.setMargins(i14, i11, i14, i11);
                        this.baseView.setLayoutParams(layoutParams);
                    }
                    voidFindViewByIdAndRun(R.id.side_game_web_view_container, new l0(this));
                }
                i13 = i12;
            }
            i10 = 0;
            layoutParams = (FrameLayout.LayoutParams) this.baseView.getLayoutParams();
            i11 = i13 / 2;
            int i142 = i10 / 2;
            layoutParams.setMargins(i142, i11, i142, i11);
            this.baseView.setLayoutParams(layoutParams);
            voidFindViewByIdAndRun(R.id.side_game_web_view_container, new l0(this));
        }
    }
}
