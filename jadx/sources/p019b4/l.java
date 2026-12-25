package p019b4;

import java.util.Iterator;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(g.N n10, int i10, boolean z10) {
        n.g(n10, "element");
        if (n10 instanceof g.C1910s) {
            return;
        }
        if (n10 instanceof g.L) {
            z10 = z10 || d((g.L) n10);
            g.L l10 = (g.L) n10;
            f(l10.f26730e, i10);
            f(l10.f26731f, i10);
            c(l10, i10, z10);
        }
        if (n10 instanceof g.J) {
            for (g.N n11 : ((g.J) n10).e()) {
                n.d(n11);
                a(n11, i10, z10);
            }
        }
    }

    public static final void b(g gVar, int i10) {
        n.g(gVar, "svg");
        g.F fM = gVar.m();
        List listD = gVar.d();
        if (listD != null) {
            Iterator it = listD.iterator();
            while (it.hasNext()) {
                f(((b.p) it.next()).f26574b, i10);
            }
        }
        f(fM.f26730e, i10);
        f(fM.f26731f, i10);
        n.d(fM);
        boolean zD = d(fM);
        for (g.N n10 : fM.f26716i) {
            n.d(n10);
            a(n10, i10, zD);
        }
    }

    public static final void c(g.L l10, int i10, boolean z10) {
        n.g(l10, "element");
        if (z10) {
            return;
        }
        g.E e10 = l10.f26731f;
        if (e10 == null) {
            e10 = new g.E();
            l10.f26731f = e10;
        }
        g.C1898f c1898f = new g.C1898f(i10);
        if ((l10 instanceof g.C1913v) || (l10 instanceof g.C1896d) || (l10 instanceof g.C1900i) || (l10 instanceof g.B) || (l10 instanceof g.C) || (l10 instanceof g.C1908q) || (l10 instanceof g.A) || (l10 instanceof g.C1917z)) {
            e10.f26667r = c1898f;
            e10.f26666q = 1L;
        } else if (l10 instanceof g.Z) {
            e10.f26640D = c1898f;
            e10.f26666q = 4096L;
        }
    }

    public static final boolean d(g.L l10) {
        g.O o10;
        n.g(l10, "element");
        g.E e10 = l10.f26731f;
        if (e10 == null && l10.f26730e == null) {
            return false;
        }
        if (e10 != null && (e10.f26640D != null || e10.f26667r != null || (o10 = e10.f26670u) != null || o10 != null || e10.f26655S != null || e10.f26660X != null)) {
            return true;
        }
        g.E e11 = l10.f26730e;
        if (e11 == null) {
            return false;
        }
        return (e11.f26640D == null && e11.f26667r == null && e11.f26670u == null && e11.f26662Z == null && e11.f26655S == null && e11.f26660X == null) ? false : true;
    }

    public static final void e(g.O o10, int i10) {
        if (!(o10 instanceof g.C1898f) || o10 == g.C1898f.f26788s) {
            return;
        }
        ((g.C1898f) o10).f26789q = i10;
    }

    public static final void f(g.E e10, int i10) {
        if (e10 == null) {
            return;
        }
        e(e10.f26640D, i10);
        e(e10.f26667r, i10);
        e(e10.f26670u, i10);
        e(e10.f26655S, i10);
        e(e10.f26660X, i10);
        e(e10.f26662Z, i10);
    }
}
