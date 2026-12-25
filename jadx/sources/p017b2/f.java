package p017b2;

import E2.d;
import G1.AbstractC0879a;
import java.util.ArrayList;
import p023b8.AbstractC1937u;
import p023b8.AbstractC1940x;

/* JADX INFO: loaded from: classes.dex */
final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f26478a = new ArrayList();

    private int f(long j10) {
        for (int i10 = 0; i10 < this.f26478a.size(); i10++) {
            if (j10 < ((d) this.f26478a.get(i10)).f4510b) {
                return i10;
            }
        }
        return this.f26478a.size();
    }

    @Override // p017b2.a
    public AbstractC1937u a(long j10) {
        int iF = f(j10);
        if (iF == 0) {
            return AbstractC1937u.F();
        }
        d dVar = (d) this.f26478a.get(iF - 1);
        long j11 = dVar.f4512d;
        return (j11 == -9223372036854775807L || j10 < j11) ? dVar.f4509a : AbstractC1937u.F();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @Override // p017b2.a
    public boolean b(d dVar, long j10) {
        boolean z10;
        AbstractC0879a.a(dVar.f4510b != -9223372036854775807L);
        if (dVar.f4510b <= j10) {
            long j11 = dVar.f4512d;
            if (j11 == -9223372036854775807L || j10 < j11) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        for (int size = this.f26478a.size() - 1; size >= 0; size--) {
            if (dVar.f4510b >= ((d) this.f26478a.get(size)).f4510b) {
                this.f26478a.add(size + 1, dVar);
                return z10;
            }
            if (((d) this.f26478a.get(size)).f4510b <= j10) {
                z10 = false;
            }
        }
        this.f26478a.add(0, dVar);
        return z10;
    }

    @Override // p017b2.a
    public long c(long j10) {
        if (this.f26478a.isEmpty() || j10 < ((d) this.f26478a.get(0)).f4510b) {
            return -9223372036854775807L;
        }
        for (int i10 = 1; i10 < this.f26478a.size(); i10++) {
            long j11 = ((d) this.f26478a.get(i10)).f4510b;
            if (j10 == j11) {
                return j11;
            }
            if (j10 < j11) {
                d dVar = (d) this.f26478a.get(i10 - 1);
                long j12 = dVar.f4512d;
                return (j12 == -9223372036854775807L || j12 > j10) ? dVar.f4510b : j12;
            }
        }
        d dVar2 = (d) AbstractC1940x.d(this.f26478a);
        long j13 = dVar2.f4512d;
        return (j13 == -9223372036854775807L || j10 < j13) ? dVar2.f4510b : j13;
    }

    @Override // p017b2.a
    public void clear() {
        this.f26478a.clear();
    }

    @Override // p017b2.a
    public long d(long j10) {
        if (this.f26478a.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j10 < ((d) this.f26478a.get(0)).f4510b) {
            return ((d) this.f26478a.get(0)).f4510b;
        }
        for (int i10 = 1; i10 < this.f26478a.size(); i10++) {
            d dVar = (d) this.f26478a.get(i10);
            if (j10 < dVar.f4510b) {
                long j11 = ((d) this.f26478a.get(i10 - 1)).f4512d;
                return (j11 == -9223372036854775807L || j11 <= j10 || j11 >= dVar.f4510b) ? dVar.f4510b : j11;
            }
        }
        long j12 = ((d) AbstractC1940x.d(this.f26478a)).f4512d;
        if (j12 == -9223372036854775807L || j10 >= j12) {
            return Long.MIN_VALUE;
        }
        return j12;
    }

    @Override // p017b2.a
    public void e(long j10) {
        int iF = f(j10);
        if (iF == 0) {
            return;
        }
        long j11 = ((d) this.f26478a.get(iF - 1)).f4512d;
        if (j11 == -9223372036854775807L || j11 >= j10) {
            iF--;
        }
        this.f26478a.subList(0, iF).clear();
    }
}
