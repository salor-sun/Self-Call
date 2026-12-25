package Wc;

import java.io.Closeable;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: Wc.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1578m implements Closeable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f18371q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f18372r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f18373s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final ReentrantLock f18374t = e0.b();

    /* JADX INFO: renamed from: Wc.m$a */
    private static final class a implements a0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final AbstractC1578m f18375q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private long f18376r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f18377s;

        public a(AbstractC1578m abstractC1578m, long j10) {
            p026bb.n.g(abstractC1578m, "fileHandle");
            this.f18375q = abstractC1578m;
            this.f18376r = j10;
        }

        @Override // Wc.a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f18377s) {
                return;
            }
            this.f18377s = true;
            ReentrantLock reentrantLockM = this.f18375q.m();
            reentrantLockM.lock();
            try {
                this.f18375q.f18373s--;
                if (this.f18375q.f18373s == 0 && this.f18375q.f18372r) {
                    Ma.D d10 = Ma.D.f10906a;
                    reentrantLockM.unlock();
                    this.f18375q.o();
                    return;
                }
                reentrantLockM.unlock();
            } catch (Throwable th) {
                reentrantLockM.unlock();
                throw th;
            }
        }

        @Override // Wc.a0
        public b0 g() {
            return b0.f18324e;
        }

        @Override // Wc.a0
        public long x(C1573h c1573h, long j10) {
            p026bb.n.g(c1573h, "sink");
            if (this.f18377s) {
                throw new IllegalStateException("closed");
            }
            long jZ = this.f18375q.z(this.f18376r, c1573h, j10);
            if (jZ != -1) {
                this.f18376r += jZ;
            }
            return jZ;
        }
    }

    public AbstractC1578m(boolean z10) {
        this.f18371q = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long z(long j10, C1573h c1573h, long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
        }
        long j12 = j11 + j10;
        long j13 = j10;
        while (j13 < j12) {
            V vG0 = c1573h.G0(1);
            byte[] bArr = vG0.f18305a;
            int i10 = vG0.f18307c;
            int iS = s(j13, bArr, i10, (int) Math.min(j12 - j13, 8192 - i10));
            if (iS == -1) {
                if (vG0.f18306b == vG0.f18307c) {
                    c1573h.f18352q = vG0.b();
                    W.b(vG0);
                }
                if (j10 != j13) {
                    break;
                }
                return -1L;
            }
            vG0.f18307c += iS;
            long j14 = iS;
            j13 += j14;
            c1573h.v0(c1573h.size() + j14);
        }
        return j13 - j10;
    }

    public final a0 B(long j10) {
        ReentrantLock reentrantLock = this.f18374t;
        reentrantLock.lock();
        try {
            if (this.f18372r) {
                throw new IllegalStateException("closed");
            }
            this.f18373s++;
            reentrantLock.unlock();
            return new a(this, j10);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.f18374t;
        reentrantLock.lock();
        try {
            if (this.f18372r) {
                reentrantLock.unlock();
                return;
            }
            this.f18372r = true;
            if (this.f18373s != 0) {
                reentrantLock.unlock();
                return;
            }
            Ma.D d10 = Ma.D.f10906a;
            reentrantLock.unlock();
            o();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final ReentrantLock m() {
        return this.f18374t;
    }

    protected abstract void o();

    protected abstract int s(long j10, byte[] bArr, int i10, int i11);

    public final long size() {
        ReentrantLock reentrantLock = this.f18374t;
        reentrantLock.lock();
        try {
            if (this.f18372r) {
                throw new IllegalStateException("closed");
            }
            Ma.D d10 = Ma.D.f10906a;
            reentrantLock.unlock();
            return u();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    protected abstract long u();
}
