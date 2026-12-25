package X7;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
final class j extends Y7.j {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final /* synthetic */ A7.g f18610r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final /* synthetic */ m f18611s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    j(m mVar, A7.g gVar, A7.g gVar2) {
        super(gVar);
        this.f18611s = mVar;
        this.f18610r = gVar2;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [Y7.f, android.os.IInterface] */
    @Override // Y7.j
    protected final void a() {
        try {
            ?? E10 = this.f18611s.f18617a.e();
            String str = this.f18611s.f18618b;
            Bundle bundleA = n.a();
            m mVar = this.f18611s;
            E10.a0(str, bundleA, new l(mVar, this.f18610r, mVar.f18618b));
        } catch (RemoteException e10) {
            m.f18616c.c(e10, "error requesting in-app review for %s", this.f18611s.f18618b);
            this.f18610r.c(new RuntimeException(e10));
        }
    }
}
