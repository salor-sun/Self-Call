package K0;

/* JADX INFO: loaded from: classes.dex */
public interface l {
    default long M(float f10) {
        L0.b bVar = L0.b.f8453a;
        if (!bVar.f(P0())) {
            return w.c(f10 / P0());
        }
        L0.a aVarB = bVar.b(P0());
        return w.c(aVarB != null ? aVarB.a(f10) : f10 / P0());
    }

    default float O(long j10) {
        if (!x.g(v.g(j10), x.f8109b.b())) {
            m.b("Only Sp can convert to Px");
        }
        L0.b bVar = L0.b.f8453a;
        if (!bVar.f(P0())) {
            return h.j(v.h(j10) * P0());
        }
        L0.a aVarB = bVar.b(P0());
        float fH = v.h(j10);
        return aVarB == null ? h.j(fH * P0()) : h.j(aVarB.b(fH));
    }

    float P0();
}
