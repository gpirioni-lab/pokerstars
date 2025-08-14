package org.cocos2dx.lib;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.widget.FrameLayout;
import com.chukong.cocosplay.client.CocosPlayClient;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class Cocos2dxWebViewHelper {
    private static final String TAG = "Cocos2dxWebViewHelper";
    /* access modifiers changed from: private */
    public static Cocos2dxActivity sCocos2dxActivity;
    private static Handler sHandler;
    /* access modifiers changed from: private */
    public static FrameLayout sLayout;
    private static int viewTag;
    /* access modifiers changed from: private */
    public static SparseArray<Cocos2dxWebView> webViews;

    public Cocos2dxWebViewHelper(FrameLayout frameLayout) {
        sLayout = frameLayout;
        sHandler = new Handler(Looper.myLooper());
        sCocos2dxActivity = (Cocos2dxActivity) Cocos2dxActivity.getContext();
        webViews = new SparseArray<>();
    }

    public static void _didFailLoading(int i10, String str) {
        didFailLoading(i10, str);
    }

    public static void _didFinishLoading(int i10, String str) {
        didFinishLoading(i10, str);
    }

    public static void _onJsCallback(int i10, String str) {
        onJsCallback(i10, str);
    }

    public static boolean _shouldStartLoading(int i10, String str) {
        return !shouldStartLoading(i10, str);
    }

    public static <T> T callInMainThread(Callable<T> callable) throws ExecutionException, InterruptedException {
        FutureTask futureTask = new FutureTask(callable);
        sHandler.post(futureTask);
        return futureTask.get();
    }

    public static boolean canGoBack(final int i10) {
        try {
            return ((Boolean) callInMainThread(new Callable<Boolean>() {
                public Boolean call() throws Exception {
                    Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(i10);
                    return Boolean.valueOf(cocos2dxWebView != null && cocos2dxWebView.canGoBack());
                }
            })).booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            return false;
        }
    }

    public static boolean canGoForward(final int i10) {
        try {
            return ((Boolean) callInMainThread(new Callable<Boolean>() {
                public Boolean call() throws Exception {
                    Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(i10);
                    return Boolean.valueOf(cocos2dxWebView != null && cocos2dxWebView.canGoForward());
                }
            })).booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            return false;
        }
    }

    public static int createWebView() {
        final int i10 = viewTag;
        sCocos2dxActivity.runOnUiThread(new Runnable() {
            public void run() {
                Cocos2dxWebView cocos2dxWebView = new Cocos2dxWebView(Cocos2dxWebViewHelper.sCocos2dxActivity, i10);
                Cocos2dxWebViewHelper.sLayout.addView(cocos2dxWebView, new FrameLayout.LayoutParams(-2, -2));
                Cocos2dxWebViewHelper.webViews.put(i10, cocos2dxWebView);
            }
        });
        int i11 = viewTag;
        viewTag = i11 + 1;
        return i11;
    }

    private static native void didFailLoading(int i10, String str);

    private static native void didFinishLoading(int i10, String str);

    public static void evaluateJS(final int i10, final String str) {
        sCocos2dxActivity.runOnUiThread(new Runnable() {
            public void run() {
                Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(i10);
                if (cocos2dxWebView != null) {
                    cocos2dxWebView.loadUrl(WebComponentsConstants.JAVASCRIPT_PREFIX + str);
                }
            }
        });
    }

    public static void goBack(final int i10) {
        sCocos2dxActivity.runOnUiThread(new Runnable() {
            public void run() {
                Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(i10);
                if (cocos2dxWebView != null) {
                    cocos2dxWebView.goBack();
                }
            }
        });
    }

    public static void goForward(final int i10) {
        sCocos2dxActivity.runOnUiThread(new Runnable() {
            public void run() {
                Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(i10);
                if (cocos2dxWebView != null) {
                    cocos2dxWebView.goForward();
                }
            }
        });
    }

    public static void loadData(int i10, String str, String str2, String str3, String str4) {
        final int i11 = i10;
        final String str5 = str4;
        final String str6 = str;
        final String str7 = str2;
        final String str8 = str3;
        sCocos2dxActivity.runOnUiThread(new Runnable() {
            public void run() {
                Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(i11);
                if (cocos2dxWebView != null) {
                    cocos2dxWebView.loadDataWithBaseURL(str5, str6, str7, str8, (String) null);
                }
            }
        });
    }

    public static void loadFile(final int i10, final String str) {
        if (CocosPlayClient.isEnabled() && !CocosPlayClient.isDemo()) {
            CocosPlayClient.updateAssets(str);
        }
        CocosPlayClient.notifyFileLoaded(str);
        sCocos2dxActivity.runOnUiThread(new Runnable() {
            public void run() {
                Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(i10);
                if (cocos2dxWebView != null) {
                    cocos2dxWebView.loadUrl(str);
                }
            }
        });
    }

    public static void loadHTMLString(final int i10, final String str, final String str2) {
        sCocos2dxActivity.runOnUiThread(new Runnable() {
            public void run() {
                Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(i10);
                if (cocos2dxWebView != null) {
                    cocos2dxWebView.loadDataWithBaseURL(str2, str, (String) null, (String) null, (String) null);
                }
            }
        });
    }

    public static void loadUrl(final int i10, final String str) {
        sCocos2dxActivity.runOnUiThread(new Runnable() {
            public void run() {
                Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(i10);
                if (cocos2dxWebView != null) {
                    cocos2dxWebView.loadUrl(str);
                }
            }
        });
    }

    private static native void onJsCallback(int i10, String str);

    public static void reload(final int i10) {
        sCocos2dxActivity.runOnUiThread(new Runnable() {
            public void run() {
                Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(i10);
                if (cocos2dxWebView != null) {
                    cocos2dxWebView.reload();
                }
            }
        });
    }

    public static void removeWebView(final int i10) {
        sCocos2dxActivity.runOnUiThread(new Runnable() {
            public void run() {
                Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(i10);
                if (cocos2dxWebView != null) {
                    Cocos2dxWebViewHelper.webViews.remove(i10);
                    Cocos2dxWebViewHelper.sLayout.removeView(cocos2dxWebView);
                }
            }
        });
    }

    public static void setJavascriptInterfaceScheme(final int i10, final String str) {
        sCocos2dxActivity.runOnUiThread(new Runnable() {
            public void run() {
                Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(i10);
                if (cocos2dxWebView != null) {
                    cocos2dxWebView.setJavascriptInterfaceScheme(str);
                }
            }
        });
    }

    public static void setScalesPageToFit(final int i10, final boolean z10) {
        sCocos2dxActivity.runOnUiThread(new Runnable() {
            public void run() {
                Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(i10);
                if (cocos2dxWebView != null) {
                    cocos2dxWebView.setScalesPageToFit(z10);
                }
            }
        });
    }

    public static void setVisible(final int i10, final boolean z10) {
        sCocos2dxActivity.runOnUiThread(new Runnable() {
            public void run() {
                int i10;
                Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(i10);
                if (cocos2dxWebView != null) {
                    if (z10) {
                        i10 = 0;
                    } else {
                        i10 = 8;
                    }
                    cocos2dxWebView.setVisibility(i10);
                }
            }
        });
    }

    public static void setWebViewRect(int i10, int i11, int i12, int i13, int i14) {
        final int i15 = i10;
        final int i16 = i11;
        final int i17 = i12;
        final int i18 = i13;
        final int i19 = i14;
        sCocos2dxActivity.runOnUiThread(new Runnable() {
            public void run() {
                Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(i15);
                if (cocos2dxWebView != null) {
                    cocos2dxWebView.setWebViewRect(i16, i17, i18, i19);
                }
            }
        });
    }

    private static native boolean shouldStartLoading(int i10, String str);

    public static void stopLoading(final int i10) {
        sCocos2dxActivity.runOnUiThread(new Runnable() {
            public void run() {
                Cocos2dxWebView cocos2dxWebView = (Cocos2dxWebView) Cocos2dxWebViewHelper.webViews.get(i10);
                if (cocos2dxWebView != null) {
                    cocos2dxWebView.stopLoading();
                }
            }
        });
    }
}
