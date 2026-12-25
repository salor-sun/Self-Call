package p070ec;

import Qb.b;
import p026bb.n;
import p251rb.N;
import p251rb.O;
import p251rb.T;

/* JADX INFO: renamed from: ec.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2375q implements InterfaceC2368j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O f34774a;

    public C2375q(O o10) {
        n.g(o10, "packageFragmentProvider");
        this.f34774a = o10;
    }

    @Override // p070ec.InterfaceC2368j
    public C2367i a(b bVar) {
        C2367i c2367iA;
        n.g(bVar, "classId");
        for (N n10 : T.c(this.f34774a, bVar.f())) {
            if ((n10 instanceof r) && (c2367iA = ((r) n10).M0().a(bVar)) != null) {
                return c2367iA;
            }
        }
        return null;
    }
}
