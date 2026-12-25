package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.AbstractC1735a0;

/* JADX INFO: loaded from: classes2.dex */
class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f31923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f31924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f31925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f31926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f31927e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f31928f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f31929g = true;

    public g(View view) {
        this.f31923a = view;
    }

    void a() {
        View view = this.f31923a;
        AbstractC1735a0.X(view, this.f31926d - (view.getTop() - this.f31924b));
        View view2 = this.f31923a;
        AbstractC1735a0.W(view2, this.f31927e - (view2.getLeft() - this.f31925c));
    }

    public int b() {
        return this.f31926d;
    }

    void c() {
        this.f31924b = this.f31923a.getTop();
        this.f31925c = this.f31923a.getLeft();
    }

    public boolean d(int i10) {
        if (!this.f31929g || this.f31927e == i10) {
            return false;
        }
        this.f31927e = i10;
        a();
        return true;
    }

    public boolean e(int i10) {
        if (!this.f31928f || this.f31926d == i10) {
            return false;
        }
        this.f31926d = i10;
        a();
        return true;
    }
}
