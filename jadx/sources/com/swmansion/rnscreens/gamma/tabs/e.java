package com.swmansion.rnscreens.gamma.tabs;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends androidx.fragment.app.i {

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private final a f33582t0;

    public e(a aVar) {
        p026bb.n.g(aVar, "tabScreen");
        this.f33582t0 = aVar;
    }

    @Override // androidx.fragment.app.i
    public View I0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        p026bb.n.g(layoutInflater, "inflater");
        return this.f33582t0;
    }

    @Override // androidx.fragment.app.i
    public void U0() {
        this.f33582t0.getEventEmitter$react_native_screens_release().g();
        super.U0();
    }

    public final a W1() {
        return this.f33582t0;
    }

    @Override // androidx.fragment.app.i
    public void Z0() {
        this.f33582t0.getEventEmitter$react_native_screens_release().d();
        super.Z0();
    }

    @Override // androidx.fragment.app.i
    public void b1() {
        this.f33582t0.getEventEmitter$react_native_screens_release().f();
        super.b1();
    }

    @Override // androidx.fragment.app.i
    public void c1() {
        this.f33582t0.getEventEmitter$react_native_screens_release().e();
        super.c1();
    }

    @Override // androidx.fragment.app.i, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        p026bb.n.g(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        this.f33582t0.c(this, configuration);
    }
}
