package com.facebook.react.views.textinput;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.events.EventDispatcher;

/* JADX INFO: loaded from: classes2.dex */
public final class I implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2141j f30838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EventDispatcher f30839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f30841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f30842e;

    public I(C2141j c2141j) {
        p026bb.n.g(c2141j, "editText");
        this.f30838a = c2141j;
        ReactContext reactContextD = C2121q0.d(c2141j);
        this.f30839b = C2121q0.c(reactContextD, c2141j.getId());
        this.f30840c = C2121q0.e(reactContextD);
    }

    @Override // com.facebook.react.views.textinput.K
    public void a(int i10, int i11, int i12, int i13) {
        if (this.f30841d == i10 && this.f30842e == i11) {
            return;
        }
        com.facebook.react.views.scroll.p pVarA = com.facebook.react.views.scroll.p.f30600s.a(this.f30840c, this.f30838a.getId(), com.facebook.react.views.scroll.q.SCROLL, i10, i11, 0.0f, 0.0f, 0, 0, this.f30838a.getWidth(), this.f30838a.getHeight());
        EventDispatcher eventDispatcher = this.f30839b;
        if (eventDispatcher != null) {
            eventDispatcher.d(pVarA);
        }
        this.f30841d = i10;
        this.f30842e = i11;
    }
}
