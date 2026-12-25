package p205o7;

import p359z7.l;

/* JADX INFO: loaded from: classes2.dex */
final class L implements Runnable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ l f40559q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final /* synthetic */ N f40560r;

    L(N n10, l lVar) {
        this.f40560r = n10;
        this.f40559q = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        N.q2(this.f40560r, this.f40559q);
    }
}
