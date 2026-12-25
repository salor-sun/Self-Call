package Q5;

import com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f13686a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static p012ab.a f13687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f13688c;

    static {
        p012ab.a aVar = new p012ab.a() { // from class: Q5.a
            @Override // p012ab.a
            public final Object invoke() {
                return b.b();
            }
        };
        f13687b = aVar;
        f13688c = (c) aVar.invoke();
    }

    private b() {
    }

    public static final boolean A() {
        return f13688c.useTurboModules();
    }

    public static final double B() {
        return f13688c.virtualViewPrerenderRatio();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d b() {
        return new d();
    }

    public static final boolean c() {
        return f13688c.cxxNativeAnimatedEnabled();
    }

    public static final boolean d() {
        return f13688c.enableAccessibilityOrder();
    }

    public static final boolean e() {
        return f13688c.enableAndroidTextMeasurementOptimizations();
    }

    public static final boolean f() {
        return f13688c.enableBridgelessArchitecture();
    }

    public static final boolean g() {
        return f13688c.enableCustomFocusSearchOnClippedElementsAndroid();
    }

    public static final boolean h() {
        return f13688c.enableEagerRootViewAttachment();
    }

    public static final boolean i() {
        return f13688c.enableFabricLogs();
    }

    public static final boolean j() {
        return f13688c.enableFabricRenderer();
    }

    public static final boolean k() {
        return f13688c.enableFontScaleChangesUpdatingLayout();
    }

    public static final boolean l() {
        return f13688c.enableNewBackgroundAndBorderDrawables();
    }

    public static final boolean m() {
        return f13688c.enablePreparedTextLayout();
    }

    public static final boolean n() {
        return f13688c.enableViewRecycling();
    }

    public static final boolean o() {
        return f13688c.enableViewRecyclingForText();
    }

    public static final boolean p() {
        return f13688c.enableViewRecyclingForView();
    }

    public static final boolean q() {
        return f13688c.enableVirtualViewDebugFeatures();
    }

    public static final boolean r() {
        return f13688c.enableVirtualViewRenderState();
    }

    public static final boolean s() {
        return f13688c.enableVirtualViewWindowFocusDetection();
    }

    public static final void t(ReactNativeFeatureFlagsProvider reactNativeFeatureFlagsProvider) {
        n.g(reactNativeFeatureFlagsProvider, "provider");
        f13688c.a(reactNativeFeatureFlagsProvider);
    }

    public static final boolean u() {
        return f13688c.useFabricInterop();
    }

    public static final boolean v() {
        return f13688c.useNativeEqualsInNativeReadableArrayAndroid();
    }

    public static final boolean w() {
        return f13688c.useNativeTransformHelperAndroid();
    }

    public static final boolean x() {
        return f13688c.useNativeViewConfigsInBridgelessMode();
    }

    public static final boolean y() {
        return f13688c.useOptimizedEventBatchingOnAndroid();
    }

    public static final boolean z() {
        return f13688c.useTurboModuleInterop();
    }
}
