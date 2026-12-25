package p336xc;

import Cc.z;
import Qa.e;

/* JADX INFO: loaded from: classes2.dex */
final class V0 extends z implements Runnable {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f45327u;

    public V0(long j10, e eVar) {
        super(eVar.a(), eVar);
        this.f45327u = j10;
    }

    @Override // java.lang.Runnable
    public void run() {
        s(W0.a(this.f45327u, Y.b(a()), this));
    }

    @Override // p336xc.AbstractC3129a, p336xc.C0
    public String w0() {
        return super.w0() + "(timeMillis=" + this.f45327u + ')';
    }
}
