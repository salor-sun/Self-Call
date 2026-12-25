package com.swmansion.rnscreens;

import android.content.Context;
import android.view.ViewGroup;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.InterfaceC2111l0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.swmansion.rnscreens.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2309f extends ViewGroup {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a f33544v = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private InterfaceC2111l0 f33545q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f33546r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f33547s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f33548t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f33549u;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.f$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public AbstractC2309f(Context context) {
        super(context);
    }

    public final void a(int i10, int i11, int i12, int i13) {
        float fG = com.facebook.react.uimanager.J.g(i10);
        float fG2 = com.facebook.react.uimanager.J.g(i11);
        float fG3 = com.facebook.react.uimanager.J.g(i12);
        float fG4 = com.facebook.react.uimanager.J.g(i13);
        if (Math.abs(this.f33546r - fG) >= 0.9f || Math.abs(this.f33547s - fG2) >= 0.9f || Math.abs(this.f33548t - fG3) >= 0.9f || Math.abs(this.f33549u - fG4) >= 0.9f) {
            this.f33546r = fG;
            this.f33547s = fG2;
            this.f33548t = fG3;
            this.f33549u = fG4;
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putDouble("frameWidth", fG);
            writableNativeMap.putDouble("frameHeight", fG2);
            writableNativeMap.putDouble("contentOffsetX", fG3);
            writableNativeMap.putDouble("contentOffsetY", fG4);
            InterfaceC2111l0 interfaceC2111l0 = this.f33545q;
            if (interfaceC2111l0 != null) {
                interfaceC2111l0.updateState(writableNativeMap);
            }
        }
    }

    protected final void b(int i10, int i11, int i12, int i13) {
        a(i10, i11, i12, i13);
    }

    public final void setStateWrapper(InterfaceC2111l0 interfaceC2111l0) {
        this.f33545q = interfaceC2111l0;
    }
}
