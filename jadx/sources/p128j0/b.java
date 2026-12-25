package p128j0;

import java.util.Arrays;
import p026bb.n;
import p114i0.B;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f37951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f37952b = new long[2];

    private final long[] i(int i10) {
        long[] jArr = this.f37952b;
        long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i10, jArr.length * 2));
        n.f(jArrCopyOf, "copyOf(...)");
        this.f37952b = jArrCopyOf;
        return jArrCopyOf;
    }

    public final boolean a(long j10) {
        if (c(j10)) {
            return false;
        }
        j(this.f37951a, j10);
        return true;
    }

    public final void b() {
        this.f37951a = 0;
    }

    public final boolean c(long j10) {
        int i10 = this.f37951a;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f37952b[i11] == j10) {
                return true;
            }
        }
        return false;
    }

    public final long d(int i10) {
        return B.a(this.f37952b[i10]);
    }

    public final int e() {
        return this.f37951a;
    }

    public final boolean f() {
        return this.f37951a == 0;
    }

    public final boolean g(long j10) {
        int i10 = this.f37951a;
        int i11 = 0;
        while (i11 < i10) {
            if (j10 == this.f37952b[i11]) {
                int i12 = this.f37951a - 1;
                while (i11 < i12) {
                    long[] jArr = this.f37952b;
                    int i13 = i11 + 1;
                    jArr[i11] = jArr[i13];
                    i11 = i13;
                }
                this.f37951a--;
                return true;
            }
            i11++;
        }
        return false;
    }

    public final boolean h(int i10) {
        int i11 = this.f37951a;
        if (i10 >= i11) {
            return false;
        }
        int i12 = i11 - 1;
        while (i10 < i12) {
            long[] jArr = this.f37952b;
            int i13 = i10 + 1;
            jArr[i10] = jArr[i13];
            i10 = i13;
        }
        this.f37951a--;
        return true;
    }

    public final void j(int i10, long j10) {
        long[] jArrI = this.f37952b;
        if (i10 >= jArrI.length) {
            jArrI = i(i10 + 1);
        }
        jArrI[i10] = j10;
        if (i10 >= this.f37951a) {
            this.f37951a = i10 + 1;
        }
    }
}
