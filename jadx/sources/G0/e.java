package G0;

import B0.AbstractC0689h;
import B0.q;
import B0.r;
import F0.i;
import K0.v;
import K0.x;
import Z.k;
import android.graphics.Typeface;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p001a0.Z;
import p012ab.p;
import p026bb.n;
import p338y0.H0;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final H0 a(i iVar, H0 h10, p pVar, K0.d dVar, boolean z10) {
        long jG = v.g(h10.k());
        x.a aVar = x.f8109b;
        if (x.g(jG, aVar.b())) {
            iVar.setTextSize(dVar.m0(h10.k()));
        } else if (x.g(jG, aVar.a())) {
            iVar.setTextSize(iVar.getTextSize() * v.h(h10.k()));
        }
        if (d(h10)) {
            AbstractC0689h abstractC0689hI = h10.i();
            r rVarN = h10.n();
            if (rVarN == null) {
                rVarN = r.f1000r.c();
            }
            B0.p pVarL = h10.l();
            B0.p pVarC = B0.p.c(pVarL != null ? pVarL.i() : B0.p.f979b.b());
            q qVarM = h10.m();
            iVar.setTypeface((Typeface) pVar.g(abstractC0689hI, rVarN, pVarC, q.b(qVarM != null ? qVarM.h() : q.f983b.a())));
        }
        if (h10.p() != null && !n.c(h10.p(), E0.e.f4426s.a())) {
            a.f6087a.b(iVar, h10.p());
        }
        if (h10.j() != null && !n.c(h10.j(), "")) {
            iVar.setFontFeatureSettings(h10.j());
        }
        if (h10.u() != null && !n.c(h10.u(), I0.p.f7336c.a())) {
            iVar.setTextScaleX(iVar.getTextScaleX() * h10.u().b());
            iVar.setTextSkewX(iVar.getTextSkewX() + h10.u().c());
        }
        iVar.h(h10.g());
        iVar.f(h10.f(), k.f19070b.a(), h10.c());
        iVar.j(h10.r());
        iVar.k(h10.s());
        iVar.i(h10.h());
        if (x.g(v.g(h10.o()), aVar.b()) && v.h(h10.o()) != 0.0f) {
            float textSize = iVar.getTextSize() * iVar.getTextScaleX();
            float fM0 = dVar.m0(h10.o());
            if (textSize != 0.0f) {
                iVar.setLetterSpacing(fM0 / textSize);
            }
        } else if (x.g(v.g(h10.o()), aVar.a())) {
            iVar.setLetterSpacing(v.h(h10.o()));
        }
        return c(h10.o(), z10, h10.d(), h10.e());
    }

    public static final float b(float f10) {
        if (f10 == 0.0f) {
            return Float.MIN_VALUE;
        }
        return f10;
    }

    private static final H0 c(long j10, boolean z10, long j11, I0.a aVar) {
        long jE = j11;
        boolean z11 = false;
        boolean z12 = z10 && x.g(v.g(j10), x.f8109b.b()) && v.h(j10) != 0.0f;
        Z.a aVar2 = Z.f19739b;
        boolean z13 = (Z.m(jE, aVar2.e()) || Z.m(jE, aVar2.d())) ? false : true;
        if (aVar != null) {
            if (!I0.a.e(aVar.h(), I0.a.f7250b.a())) {
                z11 = true;
            }
        }
        if (!z12 && !z13 && !z11) {
            return null;
        }
        long jA = z12 ? j10 : v.f8105b.a();
        if (!z13) {
            jE = aVar2.e();
        }
        return new H0(0L, 0L, null, null, null, null, null, jA, z11 ? aVar : null, null, null, jE, null, null, null, null, 63103, null);
    }

    public static final boolean d(H0 h10) {
        return (h10.i() == null && h10.l() == null && h10.n() == null) ? false : true;
    }

    public static final void e(i iVar, I0.r rVar) {
        if (rVar == null) {
            rVar = I0.r.f7344c.a();
        }
        iVar.setFlags(rVar.c() ? iVar.getFlags() | IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT : iVar.getFlags() & (-129));
        int iB = rVar.b();
        I0.r.b.a aVar = I0.r.b.f7349b;
        if (I0.r.b.g(iB, aVar.b())) {
            iVar.setFlags(iVar.getFlags() | 64);
            iVar.setHinting(0);
        } else if (I0.r.b.g(iB, aVar.a())) {
            iVar.getFlags();
            iVar.setHinting(1);
        } else if (!I0.r.b.g(iB, aVar.c())) {
            iVar.getFlags();
        } else {
            iVar.getFlags();
            iVar.setHinting(0);
        }
    }
}
