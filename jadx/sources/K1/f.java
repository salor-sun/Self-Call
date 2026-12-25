package K1;

import D1.C0739v;
import D1.F;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class f extends K1.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C0739v f8129r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final c f8130s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ByteBuffer f8131t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f8132u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f8133v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ByteBuffer f8134w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final int f8135x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final int f8136y;

    public static final class a extends IllegalStateException {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f8137q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final int f8138r;

        public a(int i10, int i11) {
            super("Buffer too small (" + i10 + " < " + i11 + ")");
            this.f8137q = i10;
            this.f8138r = i11;
        }
    }

    static {
        F.a("media3.decoder");
    }

    public f(int i10) {
        this(i10, 0);
    }

    public static f B() {
        return new f(0);
    }

    private ByteBuffer x(int i10) {
        int i11 = this.f8135x;
        if (i11 == 1) {
            return ByteBuffer.allocate(i10);
        }
        if (i11 == 2) {
            return ByteBuffer.allocateDirect(i10);
        }
        ByteBuffer byteBuffer = this.f8131t;
        throw new a(byteBuffer == null ? 0 : byteBuffer.capacity(), i10);
    }

    public final boolean A() {
        return m(1073741824);
    }

    public void C(int i10) {
        ByteBuffer byteBuffer = this.f8134w;
        if (byteBuffer == null || byteBuffer.capacity() < i10) {
            this.f8134w = ByteBuffer.allocate(i10);
        } else {
            this.f8134w.clear();
        }
    }

    @Override // K1.a
    public void l() {
        super.l();
        ByteBuffer byteBuffer = this.f8131t;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f8134w;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f8132u = false;
    }

    public void y(int i10) {
        int i11 = i10 + this.f8136y;
        ByteBuffer byteBuffer = this.f8131t;
        if (byteBuffer == null) {
            this.f8131t = x(i11);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i12 = i11 + iPosition;
        if (iCapacity >= i12) {
            this.f8131t = byteBuffer;
            return;
        }
        ByteBuffer byteBufferX = x(i12);
        byteBufferX.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferX.put(byteBuffer);
        }
        this.f8131t = byteBufferX;
    }

    public final void z() {
        ByteBuffer byteBuffer = this.f8131t;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f8134w;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    public f(int i10, int i11) {
        this.f8130s = new c();
        this.f8135x = i10;
        this.f8136y = i11;
    }
}
