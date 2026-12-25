package p114i0;

import I.c;
import androidx.compose.ui.e;
import p026bb.n;
import p170m0.i;
import p225q.C2878x;
import p225q.L;

/* JADX INFO: renamed from: i0.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2518n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f37487a = new c(new C2517m[16], 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final L f37488b = new L(10);

    public boolean a(C2878x c2878x, i iVar, C2511g c2511g, boolean z10) {
        c cVar = this.f37487a;
        Object[] objArr = cVar.f7230q;
        int iO = cVar.o();
        boolean z11 = false;
        for (int i10 = 0; i10 < iO; i10++) {
            z11 = ((C2517m) objArr[i10]).a(c2878x, iVar, c2511g, z10) || z11;
        }
        return z11;
    }

    public void b(C2511g c2511g) {
        int iO = this.f37487a.o();
        while (true) {
            iO--;
            if (-1 >= iO) {
                return;
            }
            if (((C2517m) this.f37487a.f7230q[iO]).l().f()) {
                this.f37487a.t(iO);
            }
        }
    }

    public final void c() {
        this.f37487a.l();
    }

    public void d() {
        c cVar = this.f37487a;
        Object[] objArr = cVar.f7230q;
        int iO = cVar.o();
        for (int i10 = 0; i10 < iO; i10++) {
            ((C2517m) objArr[i10]).d();
        }
    }

    public boolean e(C2511g c2511g) {
        c cVar = this.f37487a;
        Object[] objArr = cVar.f7230q;
        int iO = cVar.o();
        boolean z10 = false;
        for (int i10 = 0; i10 < iO; i10++) {
            z10 = ((C2517m) objArr[i10]).e(c2511g) || z10;
        }
        b(c2511g);
        return z10;
    }

    public boolean f(C2878x c2878x, i iVar, C2511g c2511g, boolean z10) {
        c cVar = this.f37487a;
        Object[] objArr = cVar.f7230q;
        int iO = cVar.o();
        boolean z11 = false;
        for (int i10 = 0; i10 < iO; i10++) {
            z11 = ((C2517m) objArr[i10]).f(c2878x, iVar, c2511g, z10) || z11;
        }
        return z11;
    }

    public final c g() {
        return this.f37487a;
    }

    public void h(long j10, L l10) {
        c cVar = this.f37487a;
        Object[] objArr = cVar.f7230q;
        int iO = cVar.o();
        for (int i10 = 0; i10 < iO; i10++) {
            ((C2517m) objArr[i10]).h(j10, l10);
        }
    }

    public void i(e.c cVar) {
        this.f37488b.n();
        this.f37488b.k(this);
        while (this.f37488b.g()) {
            L l10 = this.f37488b;
            C2518n c2518n = (C2518n) l10.r(l10.d() - 1);
            int i10 = 0;
            while (i10 < c2518n.f37487a.o()) {
                C2517m c2517m = (C2517m) c2518n.f37487a.f7230q[i10];
                if (n.c(c2517m.k(), cVar)) {
                    c2518n.f37487a.r(c2517m);
                    c2517m.d();
                } else {
                    this.f37488b.k(c2517m);
                    i10++;
                }
            }
        }
    }
}
