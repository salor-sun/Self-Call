package p103h3;

import Wc.C1573h;
import Wc.a0;
import Wc.b0;
import java.nio.ByteBuffer;
import p111hb.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final a0 a(ByteBuffer byteBuffer) {
        return new a(byteBuffer);
    }

    public static final class a implements a0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final ByteBuffer f37068q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f37069r;

        a(ByteBuffer byteBuffer) {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            this.f37068q = byteBufferSlice;
            this.f37069r = byteBufferSlice.capacity();
        }

        @Override // Wc.a0
        public b0 g() {
            return b0.f18324e;
        }

        @Override // Wc.a0
        public long x(C1573h c1573h, long j10) {
            if (this.f37068q.position() == this.f37069r) {
                return -1L;
            }
            this.f37068q.limit(g.i((int) (((long) this.f37068q.position()) + j10), this.f37069r));
            return c1573h.write(this.f37068q);
        }

        @Override // Wc.a0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}
