package com.facebook.react.views.textinput;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.events.EventDispatcher;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements InterfaceC2132a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2141j f30908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EventDispatcher f30909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f30910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f30911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f30912e;

    public m(C2141j c2141j) {
        p026bb.n.g(c2141j, "editText");
        this.f30908a = c2141j;
        ReactContext reactContextD = C2121q0.d(c2141j);
        this.f30909b = C2121q0.c(reactContextD, c2141j.getId());
        this.f30910c = C2121q0.e(reactContextD);
    }

    @Override // com.facebook.react.views.textinput.InterfaceC2132a
    public void a() {
        int width = this.f30908a.getWidth();
        int height = this.f30908a.getHeight();
        if (this.f30908a.getLayout() != null) {
            width = this.f30908a.getCompoundPaddingLeft() + this.f30908a.getLayout().getWidth() + this.f30908a.getCompoundPaddingRight();
            height = this.f30908a.getCompoundPaddingTop() + this.f30908a.getLayout().getHeight() + this.f30908a.getCompoundPaddingBottom();
        }
        if (width == this.f30911d && height == this.f30912e) {
            return;
        }
        this.f30912e = height;
        this.f30911d = width;
        EventDispatcher eventDispatcher = this.f30909b;
        if (eventDispatcher != null) {
            eventDispatcher.d(new C2133b(this.f30910c, this.f30908a.getId(), com.facebook.react.uimanager.J.g(width), com.facebook.react.uimanager.J.g(height)));
        }
    }
}
