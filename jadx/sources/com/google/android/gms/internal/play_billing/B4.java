package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes2.dex */
public final class B4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object f31470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    F4 f31471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private H4 f31472c = H4.h();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f31473d;

    B4() {
    }

    final void a() {
        this.f31470a = null;
        this.f31471b = null;
        this.f31472c.c(null);
    }

    public final boolean b(Object obj) {
        this.f31473d = true;
        F4 f10 = this.f31471b;
        boolean z10 = f10 != null && f10.a(obj);
        if (z10) {
            this.f31470a = null;
            this.f31471b = null;
            this.f31472c = null;
        }
        return z10;
    }

    protected final void finalize() {
        H4 h10;
        F4 f10 = this.f31471b;
        if (f10 != null && !f10.isDone()) {
            f10.b(new C4("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.f31470a))));
        }
        if (this.f31473d || (h10 = this.f31472c) == null) {
            return;
        }
        h10.c(null);
    }
}
