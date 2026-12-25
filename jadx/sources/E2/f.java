package E2;

import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.Y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p023b8.AbstractC1937u;
import p023b8.AbstractC1940x;
import p023b8.K;

/* JADX INFO: loaded from: classes.dex */
final class f implements j {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final K f4513s = K.c().d(new p009a8.e() { // from class: E2.e
        @Override // p009a8.e
        public final Object apply(Object obj) {
            return Long.valueOf(f.d(((d) obj).f4510b));
        }
    });

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC1937u f4514q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final long[] f4515r;

    /* JADX WARN: Code duplicated, block: B:24:0x00b0  */
    public f(List list) {
        if (list.size() == 1) {
            d dVar = (d) AbstractC1940x.g(list);
            long jD = d(dVar.f4510b);
            if (dVar.f4511c == -9223372036854775807L) {
                this.f4514q = AbstractC1937u.G(dVar.f4509a);
                this.f4515r = new long[]{jD};
                return;
            } else {
                this.f4514q = AbstractC1937u.H(dVar.f4509a, AbstractC1937u.F());
                this.f4515r = new long[]{jD, dVar.f4511c + jD};
                return;
            }
        }
        long[] jArr = new long[list.size() * 2];
        this.f4515r = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        AbstractC1937u abstractC1937uN = AbstractC1937u.N(f4513s, list);
        int i10 = 0;
        for (int i11 = 0; i11 < abstractC1937uN.size(); i11++) {
            d dVar2 = (d) abstractC1937uN.get(i11);
            long jD2 = d(dVar2.f4510b);
            long j10 = dVar2.f4511c + jD2;
            if (i10 != 0) {
                int i12 = i10 - 1;
                long j11 = this.f4515r[i12];
                if (j11 < jD2) {
                    this.f4515r[i10] = jD2;
                    arrayList.add(dVar2.f4509a);
                    i10++;
                } else if (j11 == jD2 && ((AbstractC1937u) arrayList.get(i12)).isEmpty()) {
                    arrayList.set(i12, dVar2.f4509a);
                } else {
                    AbstractC0899v.i("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                    this.f4515r[i12] = jD2;
                    arrayList.set(i12, dVar2.f4509a);
                }
            } else {
                this.f4515r[i10] = jD2;
                arrayList.add(dVar2.f4509a);
                i10++;
            }
            if (dVar2.f4511c != -9223372036854775807L) {
                this.f4515r[i10] = j10;
                arrayList.add(AbstractC1937u.F());
                i10++;
            }
        }
        this.f4514q = AbstractC1937u.z(arrayList);
    }

    private static long d(long j10) {
        if (j10 == -9223372036854775807L) {
            return 0L;
        }
        return j10;
    }

    @Override // E2.j
    public int a(long j10) {
        int iG = Y.g(this.f4515r, j10, false, false);
        if (iG < this.f4514q.size()) {
            return iG;
        }
        return -1;
    }

    @Override // E2.j
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC1937u f(long j10) {
        int iK = Y.k(this.f4515r, j10, true, false);
        return iK == -1 ? AbstractC1937u.F() : (AbstractC1937u) this.f4514q.get(iK);
    }

    @Override // E2.j
    public long g(int i10) {
        AbstractC0879a.a(i10 < this.f4514q.size());
        return this.f4515r[i10];
    }

    @Override // E2.j
    public int h() {
        return this.f4514q.size();
    }
}
