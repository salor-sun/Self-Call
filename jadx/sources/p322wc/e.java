package p322wc;

import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
abstract class e {
    public static final double a(double d10, d dVar, d dVar2) {
        n.g(dVar, "sourceUnit");
        n.g(dVar2, "targetUnit");
        long jConvert = dVar2.f().convert(1L, dVar.f());
        return jConvert > 0 ? d10 * jConvert : d10 / dVar.f().convert(1L, dVar2.f());
    }

    public static final long b(long j10, d dVar, d dVar2) {
        n.g(dVar, "sourceUnit");
        n.g(dVar2, "targetUnit");
        return dVar2.f().convert(j10, dVar.f());
    }

    public static final long c(long j10, d dVar, d dVar2) {
        n.g(dVar, "sourceUnit");
        n.g(dVar2, "targetUnit");
        return dVar2.f().convert(j10, dVar.f());
    }
}
