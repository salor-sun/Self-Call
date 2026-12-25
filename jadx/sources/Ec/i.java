package Ec;

import p336xc.S;

/* JADX INFO: loaded from: classes2.dex */
final class i extends h {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Runnable f4827s;

    public i(Runnable runnable, long j10, boolean z10) {
        super(j10, z10);
        this.f4827s = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f4827s.run();
    }

    public String toString() {
        return "Task[" + S.a(this.f4827s) + '@' + S.b(this.f4827s) + ", " + this.f4825q + ", " + j.c(this.f4826r) + ']';
    }
}
