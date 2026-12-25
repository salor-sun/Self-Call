package com.swmansion.rnscreens;

import android.view.ViewGroup;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.InterfaceC2111l0;

/* JADX INFO: renamed from: com.swmansion.rnscreens.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2310g extends ViewGroup {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private InterfaceC2111l0 f33551q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f33552r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f33553s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f33554t;

    public AbstractC2310g(ReactContext reactContext) {
        super(reactContext);
    }

    protected final void b(int i10, int i11, int i12) {
        c(i10, i11, i12);
    }

    public final void c(int i10, int i11, int i12) {
        float fG = com.facebook.react.uimanager.J.g(i10);
        float fG2 = com.facebook.react.uimanager.J.g(i11);
        float fG3 = com.facebook.react.uimanager.J.g(i12);
        if (Math.abs(this.f33552r - fG) >= 0.9f || Math.abs(this.f33553s - fG2) >= 0.9f || Math.abs(this.f33554t - fG3) >= 0.9f) {
            this.f33552r = fG;
            this.f33553s = fG2;
            this.f33554t = fG3;
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putDouble("frameWidth", fG);
            writableNativeMap.putDouble("frameHeight", fG2);
            writableNativeMap.putDouble("contentOffsetX", 0.0d);
            writableNativeMap.putDouble("contentOffsetY", fG3);
            InterfaceC2111l0 interfaceC2111l0 = this.f33551q;
            if (interfaceC2111l0 != null) {
                interfaceC2111l0.updateState(writableNativeMap);
            }
        }
    }

    public final void setStateWrapper(InterfaceC2111l0 interfaceC2111l0) {
        this.f33551q = interfaceC2111l0;
    }
}
