package B0;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
final class B implements y {
    private final Typeface c(String str, r rVar, int i10) {
        if (p.f(i10, p.f979b.b()) && p026bb.n.c(rVar, r.f1000r.c()) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int iC = AbstractC0685d.c(rVar, i10);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(iC) : Typeface.create(str, iC);
    }

    private final Typeface d(String str, r rVar, int i10) {
        if (str.length() == 0) {
            return null;
        }
        Typeface typefaceC = c(str, rVar, i10);
        if (p026bb.n.c(typefaceC, Typeface.create(Typeface.DEFAULT, AbstractC0685d.c(rVar, i10))) || p026bb.n.c(typefaceC, c(null, rVar, i10))) {
            return null;
        }
        return typefaceC;
    }

    @Override // B0.y
    public Typeface a(r rVar, int i10) {
        return c(null, rVar, i10);
    }

    @Override // B0.y
    public Typeface b(u uVar, r rVar, int i10) {
        Typeface typefaceD = d(C.b(uVar.b(), rVar), rVar, i10);
        return typefaceD == null ? c(uVar.b(), rVar, i10) : typefaceD;
    }
}
