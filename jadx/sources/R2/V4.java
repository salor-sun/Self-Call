package R2;

import G1.AbstractC0899v;
import G1.C0890l;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
class V4 extends S2.g {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final D3 f14797A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final C1309g f14798B;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final S2.q f14799z;

    public V4(D3 d10) {
        this.f14799z = S2.q.a(d10.a0());
        this.f14797A = d10;
        this.f14798B = new C1309g(d10);
    }

    public static /* synthetic */ void t(V4 v10, AtomicReference atomicReference, C1281c3.g gVar, C0890l c0890l) {
        atomicReference.set(v10.f14797A.x0(gVar));
        c0890l.f();
    }

    @Override // S2.g
    public S2.g.e g(String str, int i10, Bundle bundle) {
        S2.q.b bVarD = d();
        if (bundle == null) {
            bundle = Bundle.EMPTY;
        }
        final C1281c3.g gVarU = u(bVarD, bundle);
        final AtomicReference atomicReference = new AtomicReference();
        final C0890l c0890l = new C0890l();
        G1.Y.f1(this.f14797A.X(), new Runnable() { // from class: R2.U4
            @Override // java.lang.Runnable
            public final void run() {
                V4.t(this.f14766q, atomicReference, gVarU, c0890l);
            }
        });
        try {
            c0890l.a();
            C1281c3.e eVar = (C1281c3.e) atomicReference.get();
            if (!eVar.f14956a) {
                return null;
            }
            this.f14798B.e(bVarD, gVarU, eVar.f14957b, eVar.f14958c);
            return G6.f14244a;
        } catch (InterruptedException e10) {
            AbstractC0899v.e("MSSLegacyStub", "Couldn't get a result from onConnect", e10);
            return null;
        }
    }

    @Override // S2.g
    public void h(String str, S2.g.l lVar) {
        lVar.f(null);
    }

    public C1281c3.g u(S2.q.b bVar, Bundle bundle) {
        return new C1281c3.g(bVar, 0, 0, this.f14799z.b(bVar), null, bundle, AbstractC1412t.b0(bundle));
    }

    public void v(S2.n.j jVar) {
        c(this.f14797A.a0());
        onCreate();
        s(jVar);
    }
}
