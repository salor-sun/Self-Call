package com.facebook.react.devsupport;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.provider.Settings;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.facebook.react.devsupport.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2059m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f29475d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReactContext f29476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WindowManager f29477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FrameLayout f29478c;

    /* JADX INFO: renamed from: com.facebook.react.devsupport.m$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean b(Context context, Intent intent) {
            PackageManager packageManager = context.getPackageManager();
            return (packageManager == null || intent.resolveActivity(packageManager) == null) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean c(Context context) {
            return Settings.canDrawOverlays(context);
        }

        public final void d(Context context) {
            p026bb.n.g(context, "context");
            if (Settings.canDrawOverlays(context)) {
                return;
            }
            Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + context.getPackageName()));
            intent.setFlags(268435456);
            p146k4.a.I("ReactNative", "Overlay permissions needs to be granted in order for react native apps to run in dev mode");
            if (b(context, intent)) {
                context.startActivity(intent);
            }
        }

        private a() {
        }
    }

    public C2059m(ReactContext reactContext) {
        p026bb.n.g(reactContext, "reactContext");
        this.f29476a = reactContext;
        Object systemService = reactContext.getSystemService("window");
        p026bb.n.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.f29477b = (WindowManager) systemService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(boolean z10, C2059m c2059m) {
        FrameLayout frameLayout;
        if (z10 && c2059m.f29478c == null) {
            if (!f29475d.c(c2059m.f29476a)) {
                p146k4.a.b("ReactNative", "Wait for overlay permission to be set");
                return;
            } else {
                c2059m.f29478c = new V(c2059m.f29476a);
                c2059m.f29477b.addView(c2059m.f29478c, new WindowManager.LayoutParams(-1, -1, v0.f29565b, 24, -3));
                return;
            }
        }
        if (z10 || (frameLayout = c2059m.f29478c) == null) {
            return;
        }
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        c2059m.f29477b.removeView(c2059m.f29478c);
        c2059m.f29478c = null;
    }

    public final void b(final boolean z10) {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.l
            @Override // java.lang.Runnable
            public final void run() {
                C2059m.c(z10, this);
            }
        });
    }
}
