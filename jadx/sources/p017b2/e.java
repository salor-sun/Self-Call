package p017b2;

import E2.d;
import G1.AbstractC0879a;
import java.util.ArrayList;
import java.util.List;
import p023b8.AbstractC1937u;
import p023b8.K;

/* JADX INFO: loaded from: classes.dex */
final class e implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final K f26476b = K.c().d(new p009a8.e() { // from class: b2.c
        @Override // p009a8.e
        public final Object apply(Object obj) {
            return Long.valueOf(((d) obj).f4510b);
        }
    }).a(K.c().e().d(new p009a8.e() { // from class: b2.d
        @Override // p009a8.e
        public final Object apply(Object obj) {
            return Long.valueOf(((E2.d) obj).f4511c);
        }
    }));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f26477a = new ArrayList();

    @Override // p017b2.a
    public AbstractC1937u a(long j10) {
        if (!this.f26477a.isEmpty()) {
            if (j10 >= ((d) this.f26477a.get(0)).f4510b) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < this.f26477a.size(); i10++) {
                    d dVar = (d) this.f26477a.get(i10);
                    if (j10 >= dVar.f4510b && j10 < dVar.f4512d) {
                        arrayList.add(dVar);
                    }
                    if (j10 < dVar.f4510b) {
                        break;
                    }
                }
                AbstractC1937u abstractC1937uN = AbstractC1937u.N(f26476b, arrayList);
                AbstractC1937u.a aVarS = AbstractC1937u.s();
                for (int i11 = 0; i11 < abstractC1937uN.size(); i11++) {
                    aVarS.j(((d) abstractC1937uN.get(i11)).f4509a);
                }
                return aVarS.k();
            }
        }
        return AbstractC1937u.F();
    }

    @Override // p017b2.a
    public boolean b(d dVar, long j10) {
        AbstractC0879a.a(dVar.f4510b != -9223372036854775807L);
        AbstractC0879a.a(dVar.f4511c != -9223372036854775807L);
        boolean z10 = dVar.f4510b <= j10 && j10 < dVar.f4512d;
        for (int size = this.f26477a.size() - 1; size >= 0; size--) {
            if (dVar.f4510b >= ((d) this.f26477a.get(size)).f4510b) {
                this.f26477a.add(size + 1, dVar);
                return z10;
            }
        }
        this.f26477a.add(0, dVar);
        return z10;
    }

    @Override // p017b2.a
    public long c(long j10) {
        if (this.f26477a.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j10 < ((d) this.f26477a.get(0)).f4510b) {
            return -9223372036854775807L;
        }
        long jMax = ((d) this.f26477a.get(0)).f4510b;
        for (int i10 = 0; i10 < this.f26477a.size(); i10++) {
            long j11 = ((d) this.f26477a.get(i10)).f4510b;
            long j12 = ((d) this.f26477a.get(i10)).f4512d;
            if (j12 > j10) {
                if (j11 > j10) {
                    break;
                }
                jMax = Math.max(jMax, j11);
            } else {
                jMax = Math.max(jMax, j12);
            }
        }
        return jMax;
    }

    @Override // p017b2.a
    public void clear() {
        this.f26477a.clear();
    }

    @Override // p017b2.a
    public long d(long j10) {
        long jMin = -9223372036854775807L;
        for (int i10 = 0; i10 < this.f26477a.size(); i10++) {
            long j11 = ((d) this.f26477a.get(i10)).f4510b;
            long j12 = ((d) this.f26477a.get(i10)).f4512d;
            if (j10 < j11) {
                if (jMin != -9223372036854775807L) {
                    jMin = Math.min(jMin, j11);
                    break;
                }
                jMin = j11;
                break;
            }
            if (j10 < j12) {
                jMin = jMin == -9223372036854775807L ? j12 : Math.min(jMin, j12);
            }
        }
        if (jMin != -9223372036854775807L) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // p017b2.a
    public void e(long j10) {
        int i10 = 0;
        while (i10 < this.f26477a.size()) {
            long j11 = ((d) this.f26477a.get(i10)).f4510b;
            if (j10 > j11 && j10 > ((d) this.f26477a.get(i10)).f4512d) {
                this.f26477a.remove(i10);
                i10--;
            } else if (j10 < j11) {
                return;
            }
            i10++;
        }
    }
}
