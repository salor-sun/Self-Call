package N1;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends E1.q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f11311i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f11312j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f11313k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f11314l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f11315m = G1.Y.f6145f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f11316n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f11317o;

    @Override // E1.q, E1.o
    public boolean c() {
        return super.c() && this.f11316n == 0;
    }

    @Override // E1.q, E1.o
    public ByteBuffer d() {
        int i10;
        if (super.c() && (i10 = this.f11316n) > 0) {
            l(i10).put(this.f11315m, 0, this.f11316n).flip();
            this.f11316n = 0;
        }
        return super.d();
    }

    @Override // E1.o
    public void f(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i10 = iLimit - iPosition;
        if (i10 == 0) {
            return;
        }
        int iMin = Math.min(i10, this.f11314l);
        this.f11317o += (long) (iMin / this.f4463b.f4461d);
        this.f11314l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.f11314l > 0) {
            return;
        }
        int i11 = i10 - iMin;
        int length = (this.f11316n + i11) - this.f11315m.length;
        ByteBuffer byteBufferL = l(length);
        int iR = G1.Y.r(length, 0, this.f11316n);
        byteBufferL.put(this.f11315m, 0, iR);
        int iR2 = G1.Y.r(length - iR, 0, i11);
        byteBuffer.limit(byteBuffer.position() + iR2);
        byteBufferL.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i12 = i11 - iR2;
        int i13 = this.f11316n - iR;
        this.f11316n = i13;
        byte[] bArr = this.f11315m;
        System.arraycopy(bArr, iR, bArr, 0, i13);
        byteBuffer.get(this.f11315m, this.f11316n, i12);
        this.f11316n += i12;
        byteBufferL.flip();
    }

    @Override // E1.q
    public E1.o.a h(E1.o.a aVar) throws E1.o.b {
        if (!G1.Y.K0(aVar.f4460c)) {
            throw new E1.o.b(aVar);
        }
        this.f11313k = true;
        return (this.f11311i == 0 && this.f11312j == 0) ? E1.o.a.f4457e : aVar;
    }

    @Override // E1.q
    protected void i() {
        if (this.f11313k) {
            this.f11313k = false;
            int i10 = this.f11312j;
            int i11 = this.f4463b.f4461d;
            this.f11315m = new byte[i10 * i11];
            this.f11314l = this.f11311i * i11;
        }
        this.f11316n = 0;
    }

    @Override // E1.q
    protected void j() {
        if (this.f11313k) {
            int i10 = this.f11316n;
            if (i10 > 0) {
                this.f11317o += (long) (i10 / this.f4463b.f4461d);
            }
            this.f11316n = 0;
        }
    }

    @Override // E1.q
    protected void k() {
        this.f11315m = G1.Y.f6145f;
    }

    public long m() {
        return this.f11317o;
    }

    public void n() {
        this.f11317o = 0L;
    }

    public void o(int i10, int i11) {
        this.f11311i = i10;
        this.f11312j = i11;
    }
}
