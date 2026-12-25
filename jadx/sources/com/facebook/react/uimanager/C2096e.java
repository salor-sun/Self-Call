package com.facebook.react.uimanager;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.AbstractC1735a0;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.swmansion.reanimated.layoutReanimation.Snapshot;

/* JADX INFO: renamed from: com.facebook.react.uimanager.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2096e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2096e f30174a = new C2096e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static DisplayMetrics f30175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static DisplayMetrics f30176c;

    private C2096e() {
    }

    public static final WritableMap a(double d10) {
        if (f30175b == null) {
            throw new IllegalStateException("DisplayMetricsHolder must be initialized with initDisplayMetricsIfNotInitialized or initDisplayMetrics");
        }
        if (f30176c == null) {
            throw new IllegalStateException("DisplayMetricsHolder must be initialized with initDisplayMetricsIfNotInitialized or initDisplayMetrics");
        }
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        C2096e c2096e = f30174a;
        DisplayMetrics displayMetrics = f30175b;
        p026bb.n.e(displayMetrics, "null cannot be cast to non-null type android.util.DisplayMetrics");
        writableNativeMap.putMap("windowPhysicalPixels", c2096e.b(displayMetrics, d10));
        DisplayMetrics displayMetrics2 = f30176c;
        p026bb.n.e(displayMetrics2, "null cannot be cast to non-null type android.util.DisplayMetrics");
        writableNativeMap.putMap("screenPhysicalPixels", c2096e.b(displayMetrics2, d10));
        return writableNativeMap;
    }

    private final WritableMap b(DisplayMetrics displayMetrics, double d10) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putInt(Snapshot.WIDTH, displayMetrics.widthPixels);
        writableNativeMap.putInt(Snapshot.HEIGHT, displayMetrics.heightPixels);
        writableNativeMap.putDouble("scale", displayMetrics.density);
        writableNativeMap.putDouble("fontScale", d10);
        writableNativeMap.putDouble("densityDpi", displayMetrics.densityDpi);
        return writableNativeMap;
    }

    public static final DisplayMetrics c() {
        DisplayMetrics displayMetrics = f30176c;
        if (displayMetrics == null) {
            throw new IllegalStateException("DisplayMetricsHolder must be initialized with initDisplayMetricsIfNotInitialized or initDisplayMetrics");
        }
        p026bb.n.e(displayMetrics, "null cannot be cast to non-null type android.util.DisplayMetrics");
        return displayMetrics;
    }

    public static final DisplayMetrics e() {
        DisplayMetrics displayMetrics = f30175b;
        if (displayMetrics == null) {
            throw new IllegalStateException("DisplayMetricsHolder must be initialized with initDisplayMetricsIfNotInitialized or initDisplayMetrics");
        }
        p026bb.n.e(displayMetrics, "null cannot be cast to non-null type android.util.DisplayMetrics");
        return displayMetrics;
    }

    public static final void f(Context context) {
        p026bb.n.g(context, "context");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        f30175b = displayMetrics;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        displayMetrics2.setTo(displayMetrics);
        Object systemService = context.getSystemService("window");
        p026bb.n.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics2);
        f30176c = displayMetrics2;
    }

    public static final void g(Context context) {
        p026bb.n.g(context, "context");
        if (f30176c != null) {
            return;
        }
        f(context);
    }

    public final int d(Activity activity) {
        Window window;
        View decorView;
        androidx.core.view.D0 d0G;
        if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null || (d0G = AbstractC1735a0.G(decorView)) == null) {
            return 0;
        }
        return d0G.f(androidx.core.view.D0.n.g() | androidx.core.view.D0.n.f() | androidx.core.view.D0.n.b()).f18410b;
    }
}
