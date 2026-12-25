package B0;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
final class A implements y {
    private final Typeface c(String str, r rVar, int i10) {
        p.a aVar = p.f979b;
        if (p.f(i10, aVar.b()) && p026bb.n.c(rVar, r.f1000r.c()) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), rVar.l(), p.f(i10, aVar.a()));
    }

    @Override // B0.y
    public Typeface a(r rVar, int i10) {
        return c(null, rVar, i10);
    }

    @Override // B0.y
    public Typeface b(u uVar, r rVar, int i10) {
        return c(uVar.b(), rVar, i10);
    }
}
