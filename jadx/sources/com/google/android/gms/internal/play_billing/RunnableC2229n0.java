package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class RunnableC2229n0 implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final AbstractC2248r0 f31718q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final O0 f31719r;

    RunnableC2229n0(AbstractC2248r0 abstractC2248r0, O0 o10) {
        this.f31718q = abstractC2248r0;
        this.f31719r = o10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f31718q.f31831q != this) {
            return;
        }
        if (AbstractC2278x0.i(this.f31718q, this, AbstractC2248r0.t(this.f31719r))) {
            AbstractC2248r0.w(this.f31718q, false);
        }
    }
}
