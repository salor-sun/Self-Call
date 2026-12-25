package O2;

import D1.C0739v;
import G1.AbstractC0879a;
import G1.Y;

/* JADX INFO: loaded from: classes.dex */
public final class x implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C0739v f12234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private G1.M f12235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p102h2.O f12236c;

    public x(String str, String str2) {
        this.f12234a = new C0739v.b().W(str2).y0(str).P();
    }

    private void c() {
        AbstractC0879a.i(this.f12235b);
        Y.l(this.f12236c);
    }

    @Override // O2.D
    public void a(G1.M m10, p102h2.r rVar, L.d dVar) {
        this.f12235b = m10;
        dVar.a();
        p102h2.O oF = rVar.f(dVar.c(), 5);
        this.f12236c = oF;
        oF.e(this.f12234a);
    }

    @Override // O2.D
    public void b(G1.H h10) {
        c();
        long jE = this.f12235b.e();
        long jF = this.f12235b.f();
        if (jE == -9223372036854775807L || jF == -9223372036854775807L) {
            return;
        }
        C0739v c0739v = this.f12234a;
        if (jF != c0739v.f3362t) {
            C0739v c0739vP = c0739v.b().C0(jF).P();
            this.f12234a = c0739vP;
            this.f12236c.e(c0739vP);
        }
        int iA = h10.a();
        this.f12236c.c(h10, iA);
        this.f12236c.a(jE, 1, iA, 0, null);
    }
}
