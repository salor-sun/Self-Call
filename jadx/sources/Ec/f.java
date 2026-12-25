package Ec;

import p336xc.AbstractC3158o0;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f extends AbstractC3158o0 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f4820t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f4821u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final long f4822v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final String f4823w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private a f4824x = Z0();

    public f(int i10, int i11, long j10, String str) {
        this.f4820t = i10;
        this.f4821u = i11;
        this.f4822v = j10;
        this.f4823w = str;
    }

    private final a Z0() {
        return new a(this.f4820t, this.f4821u, this.f4822v, this.f4823w);
    }

    @Override // p336xc.J
    public void V0(Qa.i iVar, Runnable runnable) {
        a.z(this.f4824x, runnable, false, false, 6, null);
    }

    public final void a1(Runnable runnable, boolean z10, boolean z11) {
        this.f4824x.u(runnable, z10, z11);
    }
}
