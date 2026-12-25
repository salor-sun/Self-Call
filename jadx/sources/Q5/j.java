package Q5;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f13754a;

    public j(boolean z10) {
        this.f13754a = z10;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableBridgelessArchitecture() {
        return this.f13754a;
    }

    @Override // Q5.e, com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useNativeViewConfigsInBridgelessMode() {
        return this.f13754a || super.useNativeViewConfigsInBridgelessMode();
    }

    @Override // Q5.e, com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useTurboModuleInterop() {
        return this.f13754a || super.useTurboModuleInterop();
    }
}
