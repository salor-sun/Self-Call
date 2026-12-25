package com.facebook.react;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.views.view.WindowUtilKt;
import java.util.Objects;

/* JADX INFO: renamed from: com.facebook.react.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2087u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Activity f29912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Z5.g f29914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Callback f29915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private C2146y f29916e;

    /* JADX INFO: renamed from: com.facebook.react.u$a */
    class a extends C2146y {
        a(Activity activity, O o10, String str, Bundle bundle, boolean z10) {
            super(activity, o10, str, bundle, z10);
        }

        @Override // com.facebook.react.C2146y
        protected Z b() {
            Z zCreateRootView = C2087u.this.createRootView();
            return zCreateRootView == null ? super.b() : zCreateRootView;
        }
    }

    @Deprecated
    public C2087u(Activity activity, String str) {
        this.f29912a = activity;
        this.f29913b = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        Window window;
        String mainComponentName = getMainComponentName();
        Bundle bundleComposeLaunchOptions = composeLaunchOptions();
        Activity activity = this.f29912a;
        if (activity != null && (window = activity.getWindow()) != null) {
            if (WindowUtilKt.isEdgeToEdgeFeatureFlagOn()) {
                WindowUtilKt.enableEdgeToEdge(window);
            }
            if (Build.VERSION.SDK_INT >= 26 && isWideColorGamutEnabled()) {
                window.setColorMode(1);
            }
        }
        if (Q5.i.a()) {
            this.f29916e = new C2146y(getPlainActivity(), getReactHost(), mainComponentName, bundleComposeLaunchOptions);
        } else {
            this.f29916e = new a(getPlainActivity(), getReactNativeHost(), mainComponentName, bundleComposeLaunchOptions, isFabricEnabled());
        }
        if (mainComponentName != null) {
            loadApp(mainComponentName);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(int i10, String[] strArr, int[] iArr, Object[] objArr) {
        Z5.g gVar = this.f29914c;
        if (gVar == null || !gVar.onRequestPermissionsResult(i10, strArr, iArr)) {
            return;
        }
        this.f29914c = null;
    }

    protected Bundle composeLaunchOptions() {
        return getLaunchOptions();
    }

    protected Z createRootView() {
        return null;
    }

    protected Context getContext() {
        return (Context) A5.a.c(this.f29912a);
    }

    public ReactContext getCurrentReactContext() {
        C2146y c2146y = this.f29916e;
        Objects.requireNonNull(c2146y);
        return c2146y.c();
    }

    protected Bundle getLaunchOptions() {
        return null;
    }

    public String getMainComponentName() {
        return this.f29913b;
    }

    protected Activity getPlainActivity() {
        return (Activity) getContext();
    }

    protected AbstractActivityC2084q getReactActivity() {
        return (AbstractActivityC2084q) getContext();
    }

    protected C2146y getReactDelegate() {
        return this.f29916e;
    }

    public InterfaceC2147z getReactHost() {
        return ((InterfaceC2144w) getPlainActivity().getApplication()).b();
    }

    public I getReactInstanceManager() {
        C2146y c2146y = this.f29916e;
        Objects.requireNonNull(c2146y);
        return c2146y.e();
    }

    @Deprecated
    protected O getReactNativeHost() {
        return ((InterfaceC2144w) getPlainActivity().getApplication()).a();
    }

    protected boolean isFabricEnabled() {
        return Q5.i.b();
    }

    protected boolean isWideColorGamutEnabled() {
        return false;
    }

    protected void loadApp(String str) {
        C2146y c2146y = this.f29916e;
        Objects.requireNonNull(c2146y);
        Objects.requireNonNull(str);
        c2146y.g(str);
        getPlainActivity().setContentView(this.f29916e.f());
    }

    public void onActivityResult(int i10, int i11, Intent intent) {
        C2146y c2146y = this.f29916e;
        Objects.requireNonNull(c2146y);
        c2146y.h(i10, i11, intent, true);
    }

    public boolean onBackPressed() {
        C2146y c2146y = this.f29916e;
        Objects.requireNonNull(c2146y);
        return c2146y.i();
    }

    public void onConfigurationChanged(Configuration configuration) {
        C2146y c2146y = this.f29916e;
        Objects.requireNonNull(c2146y);
        c2146y.j(configuration);
    }

    public void onCreate(Bundle bundle) {
        E6.a.o(0L, "ReactActivityDelegate.onCreate::init", new Runnable() { // from class: com.facebook.react.s
            @Override // java.lang.Runnable
            public final void run() {
                this.f29906q.c();
            }
        });
    }

    public void onDestroy() {
        C2146y c2146y = this.f29916e;
        Objects.requireNonNull(c2146y);
        c2146y.k();
    }

    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        C2146y c2146y = this.f29916e;
        Objects.requireNonNull(c2146y);
        return c2146y.n(i10, keyEvent);
    }

    public boolean onKeyLongPress(int i10, KeyEvent keyEvent) {
        C2146y c2146y = this.f29916e;
        Objects.requireNonNull(c2146y);
        return c2146y.o(i10);
    }

    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        C2146y c2146y = this.f29916e;
        Objects.requireNonNull(c2146y);
        return c2146y.w(i10, keyEvent);
    }

    public boolean onNewIntent(Intent intent) {
        C2146y c2146y = this.f29916e;
        Objects.requireNonNull(c2146y);
        Objects.requireNonNull(intent);
        return c2146y.p(intent);
    }

    public void onPause() {
        C2146y c2146y = this.f29916e;
        Objects.requireNonNull(c2146y);
        c2146y.l();
    }

    public void onRequestPermissionsResult(final int i10, final String[] strArr, final int[] iArr) {
        LifecycleState lifecycleStateG;
        Callback callback = new Callback() { // from class: com.facebook.react.t
            @Override // com.facebook.react.bridge.Callback
            public final void invoke(Object[] objArr) {
                this.f29908q.d(i10, strArr, iArr, objArr);
            }
        };
        if (isFabricEnabled()) {
            InterfaceC2147z reactHost = getReactHost();
            lifecycleStateG = reactHost != null ? reactHost.m() : LifecycleState.BEFORE_CREATE;
        } else {
            O reactNativeHost = getReactNativeHost();
            lifecycleStateG = !reactNativeHost.g() ? LifecycleState.BEFORE_CREATE : reactNativeHost.c().G();
        }
        if (lifecycleStateG == LifecycleState.RESUMED) {
            callback.invoke(new Object[0]);
        } else {
            this.f29915d = callback;
        }
    }

    public void onResume() {
        C2146y c2146y = this.f29916e;
        Objects.requireNonNull(c2146y);
        c2146y.m();
        Callback callback = this.f29915d;
        if (callback != null) {
            callback.invoke(new Object[0]);
            this.f29915d = null;
        }
    }

    public void onUserLeaveHint() {
        C2146y c2146y = this.f29916e;
        Objects.requireNonNull(c2146y);
        c2146y.q();
    }

    public void onWindowFocusChanged(boolean z10) {
        C2146y c2146y = this.f29916e;
        Objects.requireNonNull(c2146y);
        c2146y.r(z10);
    }

    public void requestPermissions(String[] strArr, int i10, Z5.g gVar) {
        this.f29914c = gVar;
        getPlainActivity().requestPermissions(strArr, i10);
    }

    public void setReactRootView(Z z10) {
        C2146y c2146y = this.f29916e;
        Objects.requireNonNull(c2146y);
        c2146y.u(z10);
    }

    public void setReactSurface(O5.a aVar) {
        C2146y c2146y = this.f29916e;
        Objects.requireNonNull(c2146y);
        c2146y.v(aVar);
    }

    public C2087u(AbstractActivityC2084q abstractActivityC2084q, String str) {
        this.f29912a = abstractActivityC2084q;
        this.f29913b = str;
    }
}
