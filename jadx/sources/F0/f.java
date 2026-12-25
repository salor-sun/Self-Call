package F0;

import B0.AbstractC0689h;
import java.util.List;
import java.util.Locale;
import p338y0.C3214h;
import p338y0.D;
import p338y0.F;
import p338y0.InterfaceC3244x;
import p338y0.R0;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final InterfaceC3244x a(String str, R0 r10, List list, List list2, K0.d dVar, AbstractC0689h.b bVar) {
        return new e(str, r10, list, list2, bVar, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(R0 r10) {
        D dA;
        F fW = r10.w();
        C3214h c3214hD = (fW == null || (dA = fW.a()) == null) ? null : C3214h.d(dA.a());
        return !(c3214hD == null ? false : C3214h.g(c3214hD.j(), C3214h.f45614b.c()));
    }

    public static final int d(int i10, E0.e eVar) {
        Locale localeA;
        I0.k.a aVar = I0.k.f7323b;
        if (I0.k.j(i10, aVar.b())) {
            return 2;
        }
        if (I0.k.j(i10, aVar.c())) {
            return 3;
        }
        if (I0.k.j(i10, aVar.d())) {
            return 0;
        }
        if (I0.k.j(i10, aVar.e())) {
            return 1;
        }
        if (!I0.k.j(i10, aVar.a()) && !I0.k.j(i10, aVar.f())) {
            throw new IllegalStateException("Invalid TextDirection.");
        }
        if (eVar == null || (localeA = eVar.n(0).a()) == null) {
            localeA = Locale.getDefault();
        }
        int iA = p059e1.o.a(localeA);
        return (iA == 0 || iA != 1) ? 2 : 3;
    }
}
