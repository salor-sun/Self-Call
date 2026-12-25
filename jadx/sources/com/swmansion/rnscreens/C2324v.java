package com.swmansion.rnscreens;

import com.facebook.react.bridge.ReactContext;

/* JADX INFO: renamed from: com.swmansion.rnscreens.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2324v extends com.facebook.react.views.view.g {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private a f33814L;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.v$a */
    public interface a {
        void a(boolean z10, int i10, int i11, int i12, int i13);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2324v(ReactContext reactContext) {
        super(reactContext);
        p026bb.n.g(reactContext, "reactContext");
    }

    public final a getDelegate$react_native_screens_release() {
        return this.f33814L;
    }

    @Override // com.facebook.react.views.view.g, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        a aVar = this.f33814L;
        if (aVar != null) {
            aVar.a(z10, i10, i11, i12, i13);
        }
    }

    public final void setDelegate$react_native_screens_release(a aVar) {
        this.f33814L = aVar;
    }
}
