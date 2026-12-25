package O2;

import D1.C0739v;
import G1.AbstractC0879a;
import java.util.List;
import p102h2.AbstractC2462f;

/* JADX INFO: loaded from: classes.dex */
final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f11923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p102h2.O[] f11925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final H1.k f11926d;

    public O(List list, String str) {
        this.f11923a = list;
        this.f11924b = str;
        this.f11925c = new p102h2.O[list.size()];
        H1.k kVar = new H1.k(new H1.k.b() { // from class: O2.N
            @Override // H1.k.b
            public final void a(long j10, G1.H h10) {
                AbstractC2462f.b(j10, h10, this.f11922a.f11925c);
            }
        });
        this.f11926d = kVar;
        kVar.g(3);
    }

    public void b(long j10, G1.H h10) {
        if (h10.a() < 9) {
            return;
        }
        int iV = h10.v();
        int iV2 = h10.v();
        int iM = h10.M();
        if (iV == 434 && iV2 == 1195456820 && iM == 3) {
            this.f11926d.a(j10, h10);
        }
    }

    public void c(p102h2.r rVar, L.d dVar) {
        for (int i10 = 0; i10 < this.f11925c.length; i10++) {
            dVar.a();
            p102h2.O oF = rVar.f(dVar.c(), 3);
            C0739v c0739v = (C0739v) this.f11923a.get(i10);
            String str = c0739v.f3357o;
            AbstractC0879a.b("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: " + str);
            oF.e(new C0739v.b().j0(dVar.b()).W(this.f11924b).y0(str).A0(c0739v.f3347e).n0(c0739v.f3346d).Q(c0739v.f3337L).k0(c0739v.f3360r).P());
            this.f11925c[i10] = oF;
        }
    }
}
