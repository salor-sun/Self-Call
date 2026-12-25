package Q;

import java.util.Arrays;

/* JADX INFO: renamed from: Q.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1235p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p225q.H f13243a;

    public C1235p(long[] jArr) {
        p225q.H h10;
        if (jArr != null) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, jArr.length);
            h10 = new p225q.H(jArrCopyOf.length);
            h10.e(h10.f41802b, jArrCopyOf);
        } else {
            h10 = new p225q.H(0, 1, null);
        }
        this.f13243a = h10;
    }

    public final void a(long j10) {
        this.f13243a.d(j10);
    }

    public final long[] b() {
        p225q.H h10 = this.f13243a;
        int i10 = h10.f41802b;
        if (i10 == 0) {
            return null;
        }
        long[] jArr = new long[i10];
        long[] jArr2 = h10.f41801a;
        for (int i11 = 0; i11 < i10; i11++) {
            jArr[i11] = jArr2[i11];
        }
        return jArr;
    }
}
