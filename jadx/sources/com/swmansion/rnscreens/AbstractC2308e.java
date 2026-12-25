package com.swmansion.rnscreens;

import android.content.Context;
import android.view.ViewGroup;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.InterfaceC2111l0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.swmansion.rnscreens.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2308e extends ViewGroup {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a f33537v = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private InterfaceC2111l0 f33538q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f33539r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f33540s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f33541t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f33542u;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public AbstractC2308e(Context context) {
        super(context);
    }

    private final void b(int i10, int i11, int i12, int i13) {
        float fG = com.facebook.react.uimanager.J.g(i10);
        float fG2 = com.facebook.react.uimanager.J.g(i11);
        float fG3 = com.facebook.react.uimanager.J.g(i12);
        float fG4 = com.facebook.react.uimanager.J.g(i13);
        if (Math.abs(this.f33539r - fG) >= 0.9f || Math.abs(this.f33540s - fG2) >= 0.9f || Math.abs(this.f33541t - fG3) >= 0.9f || Math.abs(this.f33542u - fG4) >= 0.9f) {
            this.f33539r = fG;
            this.f33540s = fG2;
            this.f33541t = fG3;
            this.f33542u = fG4;
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putDouble("frameWidth", fG);
            writableNativeMap.putDouble("frameHeight", fG2);
            writableNativeMap.putDouble("paddingStart", fG3);
            writableNativeMap.putDouble("paddingEnd", fG4);
            InterfaceC2111l0 interfaceC2111l0 = this.f33538q;
            if (interfaceC2111l0 != null) {
                interfaceC2111l0.updateState(writableNativeMap);
            }
        }
    }

    public final void a(int i10, int i11, int i12, int i13) {
        b(i10, i11, i12, i13);
    }

    public final void setStateWrapper(InterfaceC2111l0 interfaceC2111l0) {
        this.f33538q = interfaceC2111l0;
    }
}
