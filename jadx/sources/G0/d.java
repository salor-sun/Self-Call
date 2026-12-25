package G0;

import A0.h;
import A0.l;
import A0.m;
import A0.n;
import B0.AbstractC0689h;
import B0.r;
import I0.j;
import I0.q;
import K0.v;
import K0.w;
import K0.x;
import Ma.D;
import Na.AbstractC1193n;
import android.graphics.Typeface;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.MetricAffectingSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.ScaleXSpan;
import java.util.ArrayList;
import java.util.List;
import p001a0.AbstractC1629b0;
import p001a0.P;
import p001a0.v0;
import p001a0.w0;
import p012ab.o;
import p012ab.p;
import p029c0.g;
import p338y0.AbstractC3210f;
import p338y0.C3206d;
import p338y0.H0;
import p338y0.R0;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final void A(Spannable spannable, j jVar, int i10, int i11) {
        if (jVar != null) {
            j.a aVar = j.f7318b;
            x(spannable, new n(jVar.d(aVar.c()), jVar.d(aVar.a())), i10, i11);
        }
    }

    public static final void B(Spannable spannable, q qVar, float f10, K0.d dVar) {
        float fH;
        if (qVar != null) {
            if ((v.e(qVar.b(), w.d(0)) && v.e(qVar.c(), w.d(0))) || v.f(qVar.b()) == 0 || v.f(qVar.c()) == 0) {
                return;
            }
            long jG = v.g(qVar.b());
            x.a aVar = x.f8109b;
            float fH2 = 0.0f;
            if (x.g(jG, aVar.b())) {
                fH = dVar.m0(qVar.b());
            } else {
                fH = x.g(jG, aVar.a()) ? v.h(qVar.b()) * f10 : 0.0f;
            }
            long jG2 = v.g(qVar.c());
            if (x.g(jG2, aVar.b())) {
                fH2 = dVar.m0(qVar.c());
            } else if (x.g(jG2, aVar.a())) {
                fH2 = v.h(qVar.c()) * f10;
            }
            x(spannable, new LeadingMarginSpan.Standard((int) Math.ceil(fH), (int) Math.ceil(fH2)), 0, spannable.length());
        }
    }

    private static final MetricAffectingSpan b(long j10, K0.d dVar) {
        long jG = v.g(j10);
        x.a aVar = x.f8109b;
        if (x.g(jG, aVar.b())) {
            return new A0.f(dVar.m0(j10));
        }
        if (x.g(jG, aVar.a())) {
            return new A0.e(v.h(j10));
        }
        return null;
    }

    public static final void c(H0 h10, List list, o oVar) {
        if (list.size() <= 1) {
            if (list.isEmpty()) {
                return;
            }
            oVar.r(g(h10, (H0) ((C3206d.C0618d) list.get(0)).g()), Integer.valueOf(((C3206d.C0618d) list.get(0)).h()), Integer.valueOf(((C3206d.C0618d) list.get(0)).f()));
            return;
        }
        int size = list.size();
        int i10 = size * 2;
        int[] iArr = new int[i10];
        int size2 = list.size();
        for (int i11 = 0; i11 < size2; i11++) {
            C3206d.C0618d c0618d = (C3206d.C0618d) list.get(i11);
            iArr[i11] = c0618d.h();
            iArr[i11 + size] = c0618d.f();
        }
        AbstractC1193n.D(iArr);
        int iQ = AbstractC1193n.Q(iArr);
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = iArr[i12];
            if (i13 != iQ) {
                int size3 = list.size();
                H0 h0G = h10;
                for (int i14 = 0; i14 < size3; i14++) {
                    C3206d.C0618d c0618d2 = (C3206d.C0618d) list.get(i14);
                    if (c0618d2.h() != c0618d2.f() && AbstractC3210f.i(iQ, i13, c0618d2.h(), c0618d2.f())) {
                        h0G = g(h0G, (H0) c0618d2.g());
                    }
                }
                if (h0G != null) {
                    oVar.r(h0G, Integer.valueOf(iQ), Integer.valueOf(i13));
                }
                iQ = i13;
            }
        }
    }

    private static final boolean d(H0 h10) {
        long jG = v.g(h10.o());
        x.a aVar = x.f8109b;
        return x.g(jG, aVar.b()) || x.g(v.g(h10.o()), aVar.a());
    }

    private static final boolean e(R0 r10) {
        return e.d(r10.M()) || r10.n() != null;
    }

    private static final boolean f(K0.d dVar) {
        return ((double) dVar.P0()) > 1.05d;
    }

    private static final H0 g(H0 h10, H0 h11) {
        return h10 == null ? h11 : h10.x(h11);
    }

    private static final float h(long j10, float f10, K0.d dVar) {
        float fH;
        long jG = v.g(j10);
        x.a aVar = x.f8109b;
        if (x.g(jG, aVar.b())) {
            if (!f(dVar)) {
                return dVar.m0(j10);
            }
            fH = v.h(j10) / v.h(dVar.T(f10));
        } else {
            if (!x.g(jG, aVar.a())) {
                return Float.NaN;
            }
            fH = v.h(j10);
        }
        return fH * f10;
    }

    public static final void i(Spannable spannable, long j10, int i10, int i11) {
        if (j10 != 16) {
            x(spannable, new BackgroundColorSpan(AbstractC1629b0.g(j10)), i10, i11);
        }
    }

    private static final void j(Spannable spannable, I0.a aVar, int i10, int i11) {
        if (aVar != null) {
            x(spannable, new A0.a(aVar.h()), i10, i11);
        }
    }

    private static final void k(Spannable spannable, P p10, float f10, int i10, int i11) {
        if (p10 != null) {
            if (!(p10 instanceof v0)) {
                throw new Ma.n();
            }
            x(spannable, new H0.d((v0) p10, f10), i10, i11);
        }
    }

    public static final void l(Spannable spannable, List list, float f10, K0.d dVar, q qVar) {
        if (qVar != null) {
            long jG = v.g(qVar.b());
            x.a aVar = x.f8109b;
            if (x.g(jG, aVar.b())) {
                dVar.m0(qVar.b());
            } else if (x.g(jG, aVar.a())) {
                v.h(qVar.b());
            }
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((C3206d.C0618d) list.get(i10)).g();
        }
    }

    public static final void m(Spannable spannable, long j10, int i10, int i11) {
        if (j10 != 16) {
            x(spannable, new ForegroundColorSpan(AbstractC1629b0.g(j10)), i10, i11);
        }
    }

    private static final void n(Spannable spannable, g gVar, int i10, int i11) {
        if (gVar != null) {
            x(spannable, new H0.a(gVar), i10, i11);
        }
    }

    private static final void o(final Spannable spannable, R0 r10, List list, final p pVar) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            C3206d.C0618d c0618d = (C3206d.C0618d) list.get(i10);
            if ((c0618d.g() instanceof H0) && (e.d((H0) c0618d.g()) || ((H0) c0618d.g()).m() != null)) {
                p026bb.n.e(c0618d, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>");
                arrayList.add(c0618d);
            }
        }
        c(e(r10) ? new H0(0L, 0L, r10.o(), r10.m(), r10.n(), r10.j(), null, 0L, null, null, null, 0L, null, null, null, null, 65475, null) : null, arrayList, new o() { // from class: G0.c
            @Override // p012ab.o
            public final Object r(Object obj, Object obj2, Object obj3) {
                return d.p(spannable, pVar, (H0) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D p(Spannable spannable, p pVar, H0 h10, int i10, int i11) {
        AbstractC0689h abstractC0689hI = h10.i();
        r rVarN = h10.n();
        if (rVarN == null) {
            rVarN = r.f1000r.c();
        }
        B0.p pVarL = h10.l();
        B0.p pVarC = B0.p.c(pVarL != null ? pVarL.i() : B0.p.f979b.b());
        B0.q qVarM = h10.m();
        spannable.setSpan(new A0.o((Typeface) pVar.g(abstractC0689hI, rVarN, pVarC, B0.q.b(qVarM != null ? qVarM.h() : B0.q.f983b.a()))), i10, i11, 33);
        return D.f10906a;
    }

    private static final void q(Spannable spannable, String str, int i10, int i11) {
        if (str != null) {
            x(spannable, new A0.b(str), i10, i11);
        }
    }

    public static final void r(Spannable spannable, long j10, K0.d dVar, int i10, int i11) {
        long jG = v.g(j10);
        x.a aVar = x.f8109b;
        if (x.g(jG, aVar.b())) {
            x(spannable, new AbsoluteSizeSpan(p055db.a.c(dVar.m0(j10)), false), i10, i11);
        } else if (x.g(jG, aVar.a())) {
            x(spannable, new RelativeSizeSpan(v.h(j10)), i10, i11);
        }
    }

    private static final void s(Spannable spannable, I0.p pVar, int i10, int i11) {
        if (pVar != null) {
            x(spannable, new ScaleXSpan(pVar.b()), i10, i11);
            x(spannable, new m(pVar.c()), i10, i11);
        }
    }

    public static final void t(Spannable spannable, long j10, float f10, K0.d dVar, I0.g gVar) {
        float fH = h(j10, f10, dVar);
        if (Float.isNaN(fH)) {
            return;
        }
        x(spannable, new h(fH, 0, (spannable.length() == 0 || p308vc.q.l1(spannable) == '\n') ? spannable.length() + 1 : spannable.length(), I0.g.d.g(gVar.d()), I0.g.d.h(gVar.d()), gVar.b(), I0.g.c.f(gVar.c(), I0.g.c.f7295b.b())), 0, spannable.length());
    }

    public static final void u(Spannable spannable, long j10, float f10, K0.d dVar) {
        float fH = h(j10, f10, dVar);
        if (Float.isNaN(fH)) {
            return;
        }
        x(spannable, new A0.g(fH), 0, spannable.length());
    }

    public static final void v(Spannable spannable, E0.e eVar, int i10, int i11) {
        if (eVar != null) {
            x(spannable, a.f6087a.a(eVar), i10, i11);
        }
    }

    private static final void w(Spannable spannable, w0 w0Var, int i10, int i11) {
        if (w0Var != null) {
            x(spannable, new l(AbstractC1629b0.g(w0Var.c()), Float.intBitsToFloat((int) (w0Var.d() >> 32)), Float.intBitsToFloat((int) (w0Var.d() & 4294967295L)), e.b(w0Var.b())), i10, i11);
        }
    }

    public static final void x(Spannable spannable, Object obj, int i10, int i11) {
        spannable.setSpan(obj, i10, i11, 33);
    }

    private static final void y(Spannable spannable, H0 h10, int i10, int i11, K0.d dVar) {
        j(spannable, h10.e(), i10, i11);
        m(spannable, h10.g(), i10, i11);
        k(spannable, h10.f(), h10.c(), i10, i11);
        A(spannable, h10.s(), i10, i11);
        r(spannable, h10.k(), dVar, i10, i11);
        q(spannable, h10.j(), i10, i11);
        s(spannable, h10.u(), i10, i11);
        v(spannable, h10.p(), i10, i11);
        i(spannable, h10.d(), i10, i11);
        w(spannable, h10.r(), i10, i11);
        n(spannable, h10.h(), i10, i11);
    }

    public static final void z(Spannable spannable, R0 r10, List list, K0.d dVar, p pVar) {
        MetricAffectingSpan metricAffectingSpanB;
        o(spannable, r10, list, pVar);
        int size = list.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            C3206d.C0618d c0618d = (C3206d.C0618d) list.get(i10);
            if (c0618d.g() instanceof H0) {
                int iH = c0618d.h();
                int iF = c0618d.f();
                if (iH >= 0 && iH < spannable.length() && iF > iH && iF <= spannable.length()) {
                    y(spannable, (H0) c0618d.g(), iH, iF, dVar);
                    if (d((H0) c0618d.g())) {
                        z10 = true;
                    }
                }
            }
        }
        if (z10) {
            int size2 = list.size();
            for (int i11 = 0; i11 < size2; i11++) {
                C3206d.C0618d c0618d2 = (C3206d.C0618d) list.get(i11);
                C3206d.a aVar = (C3206d.a) c0618d2.g();
                if (aVar instanceof H0) {
                    int iH2 = c0618d2.h();
                    int iF2 = c0618d2.f();
                    if (iH2 >= 0 && iH2 < spannable.length() && iF2 > iH2 && iF2 <= spannable.length() && (metricAffectingSpanB = b(((H0) aVar).o(), dVar)) != null) {
                        x(spannable, metricAffectingSpanB, iH2, iF2);
                    }
                }
            }
        }
    }
}
