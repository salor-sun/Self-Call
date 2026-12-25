package O2;

import D1.C0739v;
import G1.AbstractC0879a;
import java.util.List;
import p102h2.AbstractC2462f;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f11863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f11864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p102h2.O[] f11865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final H1.k f11866d = new H1.k(new H1.k.b() { // from class: O2.F
        @Override // H1.k.b
        public final void a(long j10, G1.H h10) {
            AbstractC2462f.a(j10, h10, this.f11862a.f11865c);
        }
    });

    public G(List list, String str) {
        this.f11863a = list;
        this.f11864b = str;
        this.f11865c = new p102h2.O[list.size()];
    }

    public void b() {
        this.f11866d.d();
    }

    public void c(long j10, G1.H h10) {
        this.f11866d.a(j10, h10);
    }

    public void d(p102h2.r rVar, L.d dVar) {
        for (int i10 = 0; i10 < this.f11865c.length; i10++) {
            dVar.a();
            p102h2.O oF = rVar.f(dVar.c(), 3);
            C0739v c0739v = (C0739v) this.f11863a.get(i10);
            String str = c0739v.f3357o;
            AbstractC0879a.b("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: " + str);
            String strB = c0739v.f3343a;
            if (strB == null) {
                strB = dVar.b();
            }
            oF.e(new C0739v.b().j0(strB).W(this.f11864b).y0(str).A0(c0739v.f3347e).n0(c0739v.f3346d).Q(c0739v.f3337L).k0(c0739v.f3360r).P());
            this.f11865c[i10] = oF;
        }
    }

    public void e() {
        this.f11866d.d();
    }

    public void f(int i10) {
        this.f11866d.g(i10);
    }
}
