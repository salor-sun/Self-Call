package p288u6;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.util.RCTLog;
import p026bb.n;
import p146k4.a;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f43503a = new d();

    private d() {
    }

    public static final void a(String str) {
        n.g(str, "message");
        a.m("ReactNative", str);
    }

    private final String b(int i10) {
        if (i10 == 2 || i10 == 3) {
            return "log";
        }
        if (i10 == 4 || i10 == 5) {
            return "warn";
        }
        return i10 != 6 ? "none" : "error";
    }

    private final void c(ReactContext reactContext, String str, int i10) {
        if (i10 < 5 || reactContext == null || !reactContext.hasActiveReactInstance() || str == null) {
            return;
        }
        ((RCTLog) reactContext.getJSModule(RCTLog.class)).logIfNoNativeHook(b(i10), str);
    }

    public static final void d(ReactContext reactContext, String str) {
        n.g(str, "message");
        f43503a.c(reactContext, str, 5);
        a.I("ReactNative", str);
    }
}
