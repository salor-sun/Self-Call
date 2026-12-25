package Q5;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f13750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f13751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f13752d;

    public h(boolean z10, boolean z11, boolean z12) {
        super(z11);
        this.f13750b = z10;
        this.f13751c = z11;
        this.f13752d = z12;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean enableFabricRenderer() {
        return this.f13751c || this.f13750b;
    }

    @Override // Q5.e, com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useFabricInterop() {
        return this.f13751c || this.f13750b;
    }

    @Override // Q5.e, com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useShadowNodeStateOnClone() {
        return true;
    }

    @Override // com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
    public boolean useTurboModules() {
        return this.f13751c || this.f13752d;
    }
}
