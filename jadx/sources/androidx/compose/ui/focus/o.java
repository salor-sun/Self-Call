package androidx.compose.ui.focus;

import java.util.Comparator;
import p198o0.AbstractC2703k;
import p198o0.I;

/* JADX INFO: loaded from: classes.dex */
final class o implements Comparator {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final o f21804q = new o();

    private o() {
    }

    private final I.c b(I i10) {
        I.c cVar = new I.c(new I[16], 0);
        while (i10 != null) {
            cVar.a(0, i10);
            i10 = i10.w0();
        }
        return cVar;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(k kVar, k kVar2) {
        int i10 = 0;
        if (!m.g(kVar) || !m.g(kVar2)) {
            if (m.g(kVar)) {
                return -1;
            }
            return m.g(kVar2) ? 1 : 0;
        }
        I iL = AbstractC2703k.l(kVar);
        I iL2 = AbstractC2703k.l(kVar2);
        if (p026bb.n.c(iL, iL2)) {
            return 0;
        }
        I.c cVarB = b(iL);
        I.c cVarB2 = b(iL2);
        int iMin = Math.min(cVarB.o() - 1, cVarB2.o() - 1);
        if (iMin >= 0) {
            while (p026bb.n.c(cVarB.f7230q[i10], cVarB2.f7230q[i10])) {
                if (i10 != iMin) {
                    i10++;
                }
            }
            return p026bb.n.h(((I) cVarB.f7230q[i10]).x0(), ((I) cVarB2.f7230q[i10]).x0());
        }
        throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
    }
}
