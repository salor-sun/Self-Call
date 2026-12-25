package p140jc;

import p026bb.n;
import p126ic.u0;

/* JADX INFO: renamed from: jc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2585a {
    public static final u0 a(boolean z10, boolean z11, b bVar, f fVar, g gVar) {
        n.g(bVar, "typeSystemContext");
        n.g(fVar, "kotlinTypePreparator");
        n.g(gVar, "kotlinTypeRefiner");
        return new u0(z10, z11, false, true, bVar, fVar, gVar);
    }

    public static /* synthetic */ u0 b(boolean z10, boolean z11, b bVar, f fVar, g gVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        if ((i10 & 4) != 0) {
            bVar = s.f38434a;
        }
        if ((i10 & 8) != 0) {
            fVar = f.a.f38408a;
        }
        if ((i10 & 16) != 0) {
            gVar = g.a.f38409a;
        }
        return a(z10, z11, bVar, fVar, gVar);
    }
}
