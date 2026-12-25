package p336xc;

import Qa.f;
import Qa.i;
import Qa.j;
import Sa.e;
import kotlin.jvm.functions.Function2;
import p026bb.D;

/* JADX INFO: loaded from: classes2.dex */
public abstract class H {
    private static final i d(i iVar, i iVar2, final boolean z10) {
        boolean zH = h(iVar);
        boolean zH2 = h(iVar2);
        if (!zH && !zH2) {
            return iVar.R0(iVar2);
        }
        final D d10 = new D();
        d10.f27317q = iVar2;
        j jVar = j.f13810q;
        i iVar3 = (i) iVar.M0(jVar, new Function2() { // from class: xc.E
            @Override // kotlin.jvm.functions.Function2
            public final Object w(Object obj, Object obj2) {
                return H.e(d10, z10, (i) obj, (i.b) obj2);
            }
        });
        if (zH2) {
            d10.f27317q = ((i) d10.f27317q).M0(jVar, new Function2() { // from class: xc.F
                @Override // kotlin.jvm.functions.Function2
                public final Object w(Object obj, Object obj2) {
                    return H.f((i) obj, (i.b) obj2);
                }
            });
        }
        return iVar3.R0((i) d10.f27317q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i e(D d10, boolean z10, i iVar, i.b bVar) {
        return iVar.R0(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i f(i iVar, i.b bVar) {
        return iVar.R0(bVar);
    }

    public static final String g(i iVar) {
        return null;
    }

    private static final boolean h(i iVar) {
        return ((Boolean) iVar.M0(Boolean.FALSE, new Function2() { // from class: xc.G
            @Override // kotlin.jvm.functions.Function2
            public final Object w(Object obj, Object obj2) {
                return Boolean.valueOf(H.i(((Boolean) obj).booleanValue(), (i.b) obj2));
            }
        })).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(boolean z10, i.b bVar) {
        return z10;
    }

    public static final i j(i iVar, i iVar2) {
        return !h(iVar2) ? iVar.R0(iVar2) : d(iVar, iVar2, false);
    }

    public static final i k(N n10, i iVar) {
        i iVarD = d(n10.getCoroutineContext(), iVar, true);
        return (iVarD == C3134c0.a() || iVarD.m(f.f13808c) != null) ? iVarD : iVarD.R0(C3134c0.a());
    }

    public static final Y0 l(e eVar) {
        while (!(eVar instanceof Z) && (eVar = eVar.f()) != null) {
            if (eVar instanceof Y0) {
                return (Y0) eVar;
            }
        }
        return null;
    }

    public static final Y0 m(Qa.e eVar, i iVar, Object obj) {
        if (!(eVar instanceof e) || iVar.m(Z0.f45336q) == null) {
            return null;
        }
        Y0 y0L = l((e) eVar);
        if (y0L != null) {
            y0L.c1(iVar, obj);
        }
        return y0L;
    }
}
