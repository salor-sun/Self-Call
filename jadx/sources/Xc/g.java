package Xc;

import Wc.C1573h;
import Wc.a0;
import Wc.r;
import java.io.EOFException;
import java.io.IOException;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends r {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final long f18727r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f18728s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f18729t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(a0 a0Var, long j10, boolean z10) {
        super(a0Var);
        n.g(a0Var, "delegate");
        this.f18727r = j10;
        this.f18728s = z10;
    }

    private final void b(C1573h c1573h, long j10) throws EOFException {
        C1573h c1573h2 = new C1573h();
        c1573h2.K(c1573h);
        c1573h.C(c1573h2, j10);
        c1573h2.j();
    }

    @Override // Wc.r, Wc.a0
    public long x(C1573h c1573h, long j10) throws IOException {
        n.g(c1573h, "sink");
        long j11 = this.f18729t;
        long j12 = this.f18727r;
        if (j11 > j12) {
            j10 = 0;
        } else if (this.f18728s) {
            long j13 = j12 - j11;
            if (j13 == 0) {
                return -1L;
            }
            j10 = Math.min(j10, j13);
        }
        long jX = super.x(c1573h, j10);
        if (jX != -1) {
            this.f18729t += jX;
        }
        long j14 = this.f18729t;
        long j15 = this.f18727r;
        if ((j14 >= j15 || jX != -1) && j14 <= j15) {
            return jX;
        }
        if (jX > 0 && j14 > j15) {
            b(c1573h, c1573h.size() - (this.f18729t - this.f18727r));
        }
        throw new IOException("expected " + this.f18727r + " bytes but got " + this.f18729t);
    }
}
