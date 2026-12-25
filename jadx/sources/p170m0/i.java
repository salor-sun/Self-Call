package p170m0;

import Z.g;

/* JADX INFO: loaded from: classes.dex */
public interface i {
    static /* synthetic */ g b0(i iVar, i iVar2, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: localBoundingBoxOf");
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return iVar.V(iVar2, z10);
    }

    long P(i iVar, long j10, boolean z10);

    long Q(long j10);

    g V(i iVar, boolean z10);

    i X();

    long Y(i iVar, long j10);

    boolean a();

    long d0(long j10);

    long g();

    long z(long j10);
}
