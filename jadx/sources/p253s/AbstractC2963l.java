package p253s;

/* JADX INFO: renamed from: s.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2963l {
    public static final C2962k a(C2962k c2962k, Object obj, AbstractC2968q abstractC2968q, long j10, long j11, boolean z10) {
        return new C2962k(c2962k.o(), obj, abstractC2968q, j10, j11, z10);
    }

    public static /* synthetic */ C2962k b(C2962k c2962k, Object obj, AbstractC2968q abstractC2968q, long j10, long j11, boolean z10, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = c2962k.getValue();
        }
        if ((i10 & 2) != 0) {
            abstractC2968q = r.e(c2962k.q());
        }
        if ((i10 & 4) != 0) {
            j10 = c2962k.n();
        }
        if ((i10 & 8) != 0) {
            j11 = c2962k.m();
        }
        if ((i10 & 16) != 0) {
            z10 = c2962k.r();
        }
        boolean z11 = z10;
        long j12 = j11;
        return a(c2962k, obj, abstractC2968q, j10, j12, z11);
    }

    public static final AbstractC2968q c(V v10, Object obj) {
        AbstractC2968q abstractC2968q = (AbstractC2968q) v10.a().c(obj);
        abstractC2968q.d();
        return abstractC2968q;
    }
}
