package com.facebook.react.views.textinput;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.events.EventDispatcher;

/* JADX INFO: loaded from: classes2.dex */
public final class J implements L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2141j f30843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EventDispatcher f30844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f30846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f30847e;

    public J(C2141j c2141j) {
        p026bb.n.g(c2141j, "editText");
        this.f30843a = c2141j;
        ReactContext reactContextD = C2121q0.d(c2141j);
        this.f30844b = C2121q0.c(reactContextD, c2141j.getId());
        this.f30845c = C2121q0.e(reactContextD);
    }

    @Override // com.facebook.react.views.textinput.L
    public void a(int i10, int i11) {
        double d10 = i10;
        double d11 = i11;
        int iMin = (int) Math.min(d10, d11);
        int iMax = (int) Math.max(d10, d11);
        if (this.f30846d == iMin && this.f30847e == iMax) {
            return;
        }
        EventDispatcher eventDispatcher = this.f30844b;
        if (eventDispatcher != null) {
            eventDispatcher.d(new E(this.f30845c, this.f30843a.getId(), iMin, iMax));
        }
        this.f30846d = iMin;
        this.f30847e = iMax;
    }
}
