package H;

import G.AbstractC0867w;
import G.C0805b;
import G.D1;
import G.InterfaceC0811d;
import Na.AbstractC1199u;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    public static final class a implements f {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ f f6509q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ D1 f6510r;

        a(f fVar, D1 d10) {
            this.f6509q = fVar;
            this.f6510r = d10;
        }

        @Override // H.f
        public List c(Integer num) {
            List listC = this.f6509q.c(null);
            int iA0 = this.f6510r.a0();
            if (iA0 < 0) {
                return listC;
            }
            D1 d10 = this.f6510r;
            return AbstractC1199u.F0(S.b.b(d10, num, iA0, Integer.valueOf(d10.C0(iA0))), listC);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable f(Throwable th, final f fVar, final D1 d10, final C0805b c0805b) {
        return fVar == null ? th : S.d.b(th, new p012ab.a() { // from class: H.g
            @Override // p012ab.a
            public final Object invoke() {
                return h.g(c0805b, d10, fVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g(C0805b c0805b, D1 d10, f fVar) {
        if (c0805b != null) {
            d10.P0(c0805b);
        }
        List listC = S.b.c(d10, null, 0, null, 7, null);
        S.c cVar = (S.c) AbstractC1199u.x0(listC);
        Integer numC = cVar != null ? cVar.c() : null;
        List listC2 = fVar.c(numC);
        if (numC != null && !listC2.isEmpty()) {
            listC2 = AbstractC1199u.F0(AbstractC1199u.e(S.c.b((S.c) AbstractC1199u.j0(listC2), null, numC, 1, null)), AbstractC1199u.d0(listC2, 1));
        }
        return AbstractC1199u.F0(listC, listC2);
    }

    private static final int h(D1 d10) {
        int iZ = d10.Z();
        int iA0 = d10.a0();
        while (iA0 >= 0 && !d10.p0(iA0)) {
            iA0 = d10.C0(iA0);
        }
        int iH0 = iA0 + 1;
        int iA1 = 0;
        while (iH0 < iZ) {
            if (d10.k0(iZ, iH0)) {
                if (d10.p0(iH0)) {
                    iA1 = 0;
                }
                iH0++;
            } else {
                iA1 += d10.p0(iH0) ? 1 : d10.A0(iH0);
                iH0 += d10.h0(iH0);
            }
        }
        return iA1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int i(D1 d10, C0805b c0805b, InterfaceC0811d interfaceC0811d) {
        int iC = d10.C(c0805b);
        if (!(d10.Z() < iC)) {
            AbstractC0867w.t("Check failed");
        }
        j(d10, interfaceC0811d, iC);
        int iH = h(d10);
        while (d10.Z() < iC) {
            if (d10.j0(iC)) {
                if (d10.o0()) {
                    interfaceC0811d.h(d10.y0(d10.Z()));
                    iH = 0;
                }
                d10.d1();
            } else {
                iH += d10.T0();
            }
        }
        if (!(d10.Z() == iC)) {
            AbstractC0867w.t("Check failed");
        }
        return iH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(D1 d10, InterfaceC0811d interfaceC0811d, int i10) {
        while (!d10.l0(i10)) {
            d10.U0();
            if (d10.p0(d10.a0())) {
                interfaceC0811d.k();
            }
            d10.R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f k(f fVar, D1 d10) {
        return new a(fVar, d10);
    }
}
