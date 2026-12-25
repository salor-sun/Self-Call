package Q5;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f13753a = new i();

    private i() {
    }

    public static final boolean a() {
        if (!I5.a.f7557f) {
            return b.f();
        }
        A5.a.b(b.f(), "ReactNativeFeatureFlags.enableBridgelessArchitecture() should be set to TRUE when Strict Mode is enabled");
        return true;
    }

    public static final boolean b() {
        if (!I5.a.f7557f) {
            return b.j();
        }
        A5.a.b(b.j(), "ReactNativeFeatureFlags.enableFabricRenderer() should be set to TRUE when Strict Mode is enabled");
        return true;
    }

    public static final boolean c() {
        if (!I5.a.f7557f) {
            return b.u();
        }
        A5.a.b(!b.u(), "ReactNativeFeatureFlags.useFabricInterop() should be set to FALSE when Strict Mode is enabled");
        return false;
    }

    public static final boolean d() {
        if (!I5.a.f7557f) {
            return b.z();
        }
        A5.a.b(!b.z(), "ReactNativeFeatureFlags.useTurboModuleInterop() should be set to FALSE when Strict Mode is enabled");
        return false;
    }

    public static final boolean e() {
        if (!I5.a.f7557f) {
            return b.A();
        }
        A5.a.b(b.A(), "ReactNativeFeatureFlags.useTurboModules() should be set to TRUE when Strict Mode is enabled");
        return true;
    }
}
