package p229q3;

import Na.AbstractC1193n;
import Na.O;
import android.graphics.Bitmap;
import androidx.lifecycle.AbstractC1803k;
import p061e3.C2354a;
import p061e3.l;
import p061e3.r;
import p159l3.d;
import p243r3.c;
import p243r3.e;
import p243r3.f;
import p243r3.h;
import p313w3.A;
import p313w3.AbstractC3091b;
import p313w3.AbstractC3093d;
import p313w3.F;
import p313w3.m;
import p313w3.n;
import p313w3.s;
import p336xc.InterfaceC3173w0;

/* JADX INFO: loaded from: classes.dex */
public final class a implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f41897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A f41898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f41899c = n.a(null);

    public a(r rVar, A a10, s sVar) {
        this.f41897a = rVar;
        this.f41898b = a10;
    }

    private final AbstractC1803k f(f fVar) {
        fVar.y();
        return AbstractC3093d.e(fVar.c());
    }

    private final boolean g(f fVar, f fVar2) {
        return (i.l(fVar).isEmpty() || AbstractC1193n.M(F.e(), i.f(fVar))) && (!AbstractC3091b.d(i.f(fVar)) || (i(fVar, i.f(fVar)) && this.f41899c.b(fVar2)));
    }

    private final boolean h(o oVar) {
        return !AbstractC3091b.d(i.g(oVar)) || this.f41899c.a();
    }

    private final boolean i(f fVar, Bitmap.Config config) {
        if (!AbstractC3091b.d(config)) {
            return true;
        }
        if (!i.b(fVar)) {
            return false;
        }
        fVar.y();
        return true;
    }

    private final l j(f fVar, f fVar2) {
        Bitmap.Config configF = i.f(fVar);
        boolean zD = i.d(fVar);
        if (!g(fVar, fVar2)) {
            configF = Bitmap.Config.ARGB_8888;
        }
        boolean z10 = zD && i.l(fVar).isEmpty() && configF != Bitmap.Config.ALPHA_8;
        l.a aVar = new l.a(O.o(fVar.g().f().b(), fVar.k().b()));
        if (configF != i.f(fVar)) {
            aVar = aVar.b(i.h(l.c.f34447b), configF);
        }
        if (z10 != i.d(fVar)) {
            aVar = aVar.b(i.c(l.c.f34447b), Boolean.valueOf(z10));
        }
        return aVar.a();
    }

    private final c k(f fVar, h hVar) {
        if (fVar.h().m() == null && p026bb.n.c(hVar, h.f42318b)) {
            return c.INEXACT;
        }
        fVar.y();
        return c.EXACT;
    }

    private final e l(f fVar) {
        fVar.y();
        return fVar.w();
    }

    private final h m(f fVar) {
        fVar.y();
        return h.f42318b;
    }

    @Override // p229q3.q
    public boolean a(f fVar, d.c cVar) {
        p061e3.n nVarB = cVar.b();
        C2354a c2354a = nVarB instanceof C2354a ? (C2354a) nVarB : null;
        if (c2354a == null) {
            return true;
        }
        return i(fVar, AbstractC3091b.c(c2354a.d()));
    }

    @Override // p229q3.q
    public p b(f fVar, InterfaceC3173w0 interfaceC3173w0, boolean z10) {
        fVar.y();
        AbstractC1803k abstractC1803kJ = i.j(fVar);
        if (abstractC1803kJ == null) {
            abstractC1803kJ = z10 ? f(fVar) : null;
        }
        return abstractC1803kJ != null ? new k(abstractC1803kJ, interfaceC3173w0) : b.e(b.f(interfaceC3173w0));
    }

    @Override // p229q3.q
    public o c(o oVar) {
        boolean z10;
        l lVarF = oVar.f();
        if (h(oVar)) {
            z10 = false;
        } else {
            lVarF = lVarF.d().b(i.h(l.c.f34447b), Bitmap.Config.ARGB_8888).a();
            z10 = true;
        }
        return z10 ? o.b(oVar, null, null, null, null, null, null, null, null, null, lVarF, 511, null) : oVar;
    }

    @Override // p229q3.q
    public f d(f fVar) {
        f.a aVarC = f.A(fVar, null, 1, null).c(this.f41897a.b());
        h hVarM = fVar.h().m();
        if (hVarM == null) {
            hVarM = m(fVar);
            aVarC.g(hVarM);
        }
        if (fVar.h().l() == null) {
            aVarC.f(l(fVar));
        }
        if (fVar.h().k() == null) {
            aVarC.e(k(fVar, hVarM));
        }
        return aVarC.a();
    }

    @Override // p229q3.q
    public o e(f fVar, f fVar2) {
        return new o(fVar.c(), fVar2, fVar.w(), fVar.v(), fVar.i(), fVar.n(), fVar.s(), fVar.j(), fVar.t(), j(fVar, fVar2));
    }
}
