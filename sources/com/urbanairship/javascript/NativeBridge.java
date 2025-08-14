package com.urbanairship.javascript;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.urbanairship.AirshipExecutors;
import com.urbanairship.Cancelable;
import com.urbanairship.PendingResult;
import com.urbanairship.ResultCallback;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.actions.ActionArguments;
import com.urbanairship.actions.ActionCompletionCallback;
import com.urbanairship.actions.ActionResult;
import com.urbanairship.actions.ActionRunRequestExtender;
import com.urbanairship.actions.ActionRunRequestFactory;
import com.urbanairship.actions.ActionValue;
import com.urbanairship.actions.FetchDeviceInfoAction;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.UAStringUtil;
import com.urbanairship.util.UriUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;

public class NativeBridge {
    @NonNull
    public static final String UA_ACTION_SCHEME = "uairship";
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public ActionCompletionCallback f37394a;

    /* renamed from: b  reason: collision with root package name */
    private final Executor f37395b;

    /* renamed from: c  reason: collision with root package name */
    private final ActionRunRequestFactory f37396c;

    public interface CommandDelegate {
        void onAirshipCommand(@NonNull String str, @NonNull Uri uri);

        void onClose();
    }

    class a implements ResultCallback<String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ JavaScriptExecutor f37397a;

        a(JavaScriptExecutor javaScriptExecutor) {
            this.f37397a = javaScriptExecutor;
        }

        /* renamed from: a */
        public void onResult(@Nullable String str) {
            if (str != null) {
                this.f37397a.executeJavaScript(str);
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PendingResult f37399a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ JavaScriptEnvironment f37400b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Context f37401c;

        b(PendingResult pendingResult, JavaScriptEnvironment javaScriptEnvironment, Context context) {
            this.f37399a = pendingResult;
            this.f37400b = javaScriptEnvironment;
            this.f37401c = context;
        }

        public void run() {
            this.f37399a.setResult(this.f37400b.getJavaScript(this.f37401c));
        }
    }

    class c implements ActionCompletionCallback {
        c() {
        }

        public void onFinish(@NonNull ActionArguments actionArguments, @NonNull ActionResult actionResult) {
            ActionCompletionCallback a10 = NativeBridge.this.f37394a;
            if (a10 != null) {
                a10.onFinish(actionArguments, actionResult);
            }
        }
    }

    class d implements ActionCompletionCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f37404a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ JavaScriptExecutor f37405b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f37406c;

        d(String str, JavaScriptExecutor javaScriptExecutor, String str2) {
            this.f37404a = str;
            this.f37405b = javaScriptExecutor;
            this.f37406c = str2;
        }

        public void onFinish(@NonNull ActionArguments actionArguments, @NonNull ActionResult actionResult) {
            String str;
            int status = actionResult.getStatus();
            if (status == 2) {
                str = String.format("Action %s rejected its arguments", new Object[]{this.f37404a});
            } else if (status == 3) {
                str = String.format("Action %s not found", new Object[]{this.f37404a});
            } else if (status != 4) {
                str = null;
            } else if (actionResult.getException() != null) {
                str = actionResult.getException().getMessage();
            } else {
                str = String.format("Action %s failed with unspecified error", new Object[]{this.f37404a});
            }
            NativeBridge.this.g(this.f37405b, str, actionResult.getValue(), this.f37406c);
            synchronized (this) {
                if (NativeBridge.this.f37394a != null) {
                    NativeBridge.this.f37394a.onFinish(actionArguments, actionResult);
                }
            }
        }
    }

    public NativeBridge() {
        this(new ActionRunRequestFactory(), AirshipExecutors.newSerialExecutor());
    }

    private Map<String, List<ActionValue>> c(@NonNull Uri uri, boolean z10) {
        JsonValue jsonValue;
        Map<String, List<String>> queryParameters = UriUtils.getQueryParameters(uri);
        HashMap hashMap = new HashMap();
        for (String next : queryParameters.keySet()) {
            ArrayList arrayList = new ArrayList();
            if (queryParameters.get(next) == null) {
                UALog.w("No arguments to decode for actionName: %s", next);
                return null;
            }
            List<String> list = queryParameters.get(next);
            if (list != null) {
                for (String str : list) {
                    if (z10) {
                        try {
                            jsonValue = JsonValue.wrap(str);
                        } catch (JsonException e10) {
                            UALog.w(e10, "Invalid json. Unable to create action argument " + next + " with args: " + str, new Object[0]);
                            return null;
                        }
                    } else {
                        jsonValue = JsonValue.parseString(str);
                    }
                    arrayList.add(new ActionValue(jsonValue));
                }
                hashMap.put(next, arrayList);
            }
        }
        if (!hashMap.isEmpty()) {
            return hashMap;
        }
        UALog.w("Error no action names are present in the actions key set", new Object[0]);
        return null;
    }

    private void d(@NonNull ActionRunRequestExtender actionRunRequestExtender, @NonNull JavaScriptExecutor javaScriptExecutor, @NonNull String str, @Nullable String str2, @Nullable String str3) {
        try {
            actionRunRequestExtender.extend(this.f37396c.createActionRequest(str).setValue(new ActionValue(JsonValue.parseString(str2))).setSituation(3)).run(new d(str, javaScriptExecutor, str3));
        } catch (JsonException e10) {
            UALog.e(e10, "Unable to parse action argument value: %s", str2);
            g(javaScriptExecutor, "Unable to decode arguments payload", new ActionValue(), str3);
        }
    }

    private void e(@NonNull ActionRunRequestExtender actionRunRequestExtender, @Nullable Map<String, List<ActionValue>> map) {
        if (map != null) {
            for (String next : map.keySet()) {
                List<ActionValue> list = map.get(next);
                if (list != null) {
                    for (ActionValue value : list) {
                        actionRunRequestExtender.extend(this.f37396c.createActionRequest(next).setValue(value).setSituation(3)).run(new c());
                    }
                }
            }
        }
    }

    private void f(String str) {
        if (str != null) {
            str = str.trim();
        }
        if (UAStringUtil.isEmpty(str)) {
            UAirship.shared().getContact().reset();
        } else {
            UAirship.shared().getContact().identify(str);
        }
    }

    /* access modifiers changed from: private */
    public void g(@NonNull JavaScriptExecutor javaScriptExecutor, @Nullable String str, @NonNull ActionValue actionValue, @Nullable String str2) {
        String str3;
        String format = String.format("'%s'", new Object[]{str2});
        if (str == null) {
            str3 = "null";
        } else {
            str3 = String.format(Locale.US, "new Error(%s)", new Object[]{JSONObject.quote(str)});
        }
        String actionValue2 = actionValue.toString();
        javaScriptExecutor.executeJavaScript(String.format(Locale.US, "UAirship.finishAction(%s, %s, %s);", new Object[]{str3, actionValue2, format}));
    }

    @NonNull
    public Cancelable loadJavaScriptEnvironment(@NonNull Context context, @NonNull JavaScriptEnvironment javaScriptEnvironment, @NonNull JavaScriptExecutor javaScriptExecutor) {
        UALog.i("Loading Airship Javascript interface.", new Object[0]);
        PendingResult pendingResult = new PendingResult();
        pendingResult.addResultCallback(Looper.myLooper(), new a(javaScriptExecutor));
        this.f37395b.execute(new b(pendingResult, javaScriptEnvironment, context));
        return pendingResult;
    }

    @SuppressLint({"LambdaLast"})
    public boolean onHandleCommand(@Nullable String str, @NonNull JavaScriptExecutor javaScriptExecutor, @NonNull ActionRunRequestExtender actionRunRequestExtender, @NonNull CommandDelegate commandDelegate) {
        if (str == null) {
            return false;
        }
        Uri parse = Uri.parse(str);
        if (parse.getHost() == null || !"uairship".equals(parse.getScheme())) {
            return false;
        }
        UALog.v("Intercepting: %s", str);
        String host = parse.getHost();
        host.hashCode();
        char c10 = 65535;
        switch (host.hashCode()) {
            case -1507513413:
                if (host.equals("run-actions")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1316475244:
                if (host.equals("run-action-cb")) {
                    c10 = 1;
                    break;
                }
                break;
            case -280467183:
                if (host.equals(FetchDeviceInfoAction.NAMED_USER_ID_KEY)) {
                    c10 = 2;
                    break;
                }
                break;
            case -189575524:
                if (host.equals("run-basic-actions")) {
                    c10 = 3;
                    break;
                }
                break;
            case 94756344:
                if (host.equals("close")) {
                    c10 = 4;
                    break;
                }
                break;
            case 104256825:
                if (host.equals("multi")) {
                    c10 = 5;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                UALog.i("Running run actions command for URL: %s", str);
                e(actionRunRequestExtender, c(parse, false));
                break;
            case 1:
                UALog.i("Running run actions command with callback for URL: %s", str);
                List<String> pathSegments = parse.getPathSegments();
                if (pathSegments.size() != 3) {
                    UALog.e("Unable to run action, invalid number of arguments.", new Object[0]);
                    break;
                } else {
                    UALog.i("Action: %s, Args: %s, Callback: %s", pathSegments.get(0), pathSegments.get(1), pathSegments.get(2));
                    d(actionRunRequestExtender, javaScriptExecutor, pathSegments.get(0), pathSegments.get(1), pathSegments.get(2));
                    break;
                }
            case 2:
                UALog.i("Running set Named User command for URL: %s", parse);
                Map<String, List<String>> queryParameters = UriUtils.getQueryParameters(parse);
                if (queryParameters.get(TtmlNode.ATTR_ID) == null) {
                    if (queryParameters.get(TtmlNode.ATTR_ID).get(0) == null) {
                        f((String) null);
                        break;
                    }
                } else {
                    f((String) queryParameters.get(TtmlNode.ATTR_ID).get(0));
                    break;
                }
                break;
            case 3:
                UALog.i("Running run basic actions command for URL: %s", str);
                e(actionRunRequestExtender, c(parse, true));
                break;
            case 4:
                UALog.i("Running close command for URL: %s", str);
                commandDelegate.onClose();
                break;
            case 5:
                for (String decode : parse.getEncodedQuery().split("&")) {
                    onHandleCommand(Uri.decode(decode), javaScriptExecutor, actionRunRequestExtender, commandDelegate);
                }
                break;
            default:
                commandDelegate.onAirshipCommand(parse.getHost(), parse);
                break;
        }
        return true;
    }

    public void setActionCompletionCallback(@Nullable ActionCompletionCallback actionCompletionCallback) {
        this.f37394a = actionCompletionCallback;
    }

    public NativeBridge(@NonNull ActionRunRequestFactory actionRunRequestFactory) {
        this(actionRunRequestFactory, AirshipExecutors.newSerialExecutor());
    }

    @VisibleForTesting
    NativeBridge(ActionRunRequestFactory actionRunRequestFactory, @NonNull Executor executor) {
        this.f37396c = actionRunRequestFactory;
        this.f37395b = executor;
    }
}
