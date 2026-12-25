package p102h2;

import D1.F;
import D1.InterfaceC0730l;
import G1.Y;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: renamed from: h2.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2466j implements InterfaceC2473q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0730l f36994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f36995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f36996d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f36998f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f36999g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f36997e = new byte[65536];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f36993a = new byte[4096];

    static {
        F.a("media3.extractor");
    }

    public C2466j(InterfaceC0730l interfaceC0730l, long j10, long j11) {
        this.f36994b = interfaceC0730l;
        this.f36996d = j10;
        this.f36995c = j11;
    }

    private void p(int i10) {
        if (i10 != -1) {
            this.f36996d += (long) i10;
        }
    }

    private void q(int i10) {
        int i11 = this.f36998f + i10;
        byte[] bArr = this.f36997e;
        if (i11 > bArr.length) {
            this.f36997e = Arrays.copyOf(this.f36997e, Y.r(bArr.length * 2, 65536 + i11, i11 + 524288));
        }
    }

    private int r(byte[] bArr, int i10, int i11) {
        int i12 = this.f36999g;
        if (i12 == 0) {
            return 0;
        }
        int iMin = Math.min(i12, i11);
        System.arraycopy(this.f36997e, 0, bArr, i10, iMin);
        u(iMin);
        return iMin;
    }

    private int s(byte[] bArr, int i10, int i11, int i12, boolean z10) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i13 = this.f36994b.read(bArr, i10 + i12, i11 - i12);
        if (i13 != -1) {
            return i12 + i13;
        }
        if (i12 == 0 && z10) {
            return -1;
        }
        throw new EOFException();
    }

    private int t(int i10) {
        int iMin = Math.min(this.f36999g, i10);
        u(iMin);
        return iMin;
    }

    private void u(int i10) {
        int i11 = this.f36999g - i10;
        this.f36999g = i11;
        this.f36998f = 0;
        byte[] bArr = this.f36997e;
        byte[] bArr2 = i11 < bArr.length - 524288 ? new byte[65536 + i11] : bArr;
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        this.f36997e = bArr2;
    }

    @Override // p102h2.InterfaceC2473q
    public int a(int i10) throws EOFException, InterruptedIOException {
        int iT = t(i10);
        if (iT == 0) {
            byte[] bArr = this.f36993a;
            iT = s(bArr, 0, Math.min(i10, bArr.length), 0, true);
        }
        p(iT);
        return iT;
    }

    @Override // p102h2.InterfaceC2473q
    public boolean b(int i10, boolean z10) throws EOFException, InterruptedIOException {
        int iT = t(i10);
        while (iT < i10 && iT != -1) {
            iT = s(this.f36993a, -iT, Math.min(i10, this.f36993a.length + iT), iT, z10);
        }
        p(iT);
        return iT != -1;
    }

    @Override // p102h2.InterfaceC2473q
    public boolean c(byte[] bArr, int i10, int i11, boolean z10) {
        if (!n(i11, z10)) {
            return false;
        }
        System.arraycopy(this.f36997e, this.f36998f - i11, bArr, i10, i11);
        return true;
    }

    @Override // p102h2.InterfaceC2473q
    public void d() {
        this.f36998f = 0;
    }

    @Override // p102h2.InterfaceC2473q
    public boolean e(byte[] bArr, int i10, int i11, boolean z10) throws EOFException, InterruptedIOException {
        int iR = r(bArr, i10, i11);
        while (iR < i11 && iR != -1) {
            iR = s(bArr, i10, i11, iR, z10);
        }
        p(iR);
        return iR != -1;
    }

    @Override // p102h2.InterfaceC2473q
    public long getLength() {
        return this.f36995c;
    }

    @Override // p102h2.InterfaceC2473q
    public long getPosition() {
        return this.f36996d;
    }

    @Override // p102h2.InterfaceC2473q
    public long j() {
        return this.f36996d + ((long) this.f36998f);
    }

    @Override // p102h2.InterfaceC2473q
    public void k(int i10) throws EOFException, InterruptedIOException {
        n(i10, false);
    }

    @Override // p102h2.InterfaceC2473q
    public int l(byte[] bArr, int i10, int i11) throws EOFException, InterruptedIOException {
        C2466j c2466j;
        int iMin;
        q(i11);
        int i12 = this.f36999g;
        int i13 = this.f36998f;
        int i14 = i12 - i13;
        if (i14 == 0) {
            c2466j = this;
            iMin = c2466j.s(this.f36997e, i13, i11, 0, true);
            if (iMin == -1) {
                return -1;
            }
            c2466j.f36999g += iMin;
        } else {
            c2466j = this;
            iMin = Math.min(i11, i14);
        }
        System.arraycopy(c2466j.f36997e, c2466j.f36998f, bArr, i10, iMin);
        c2466j.f36998f += iMin;
        return iMin;
    }

    @Override // p102h2.InterfaceC2473q
    public void m(int i10) throws EOFException, InterruptedIOException {
        b(i10, false);
    }

    @Override // p102h2.InterfaceC2473q
    public boolean n(int i10, boolean z10) throws EOFException, InterruptedIOException {
        q(i10);
        int iS = this.f36999g - this.f36998f;
        while (iS < i10) {
            int i11 = i10;
            boolean z11 = z10;
            iS = s(this.f36997e, this.f36998f, i11, iS, z11);
            if (iS == -1) {
                return false;
            }
            this.f36999g = this.f36998f + iS;
            i10 = i11;
            z10 = z11;
        }
        this.f36998f += i10;
        return true;
    }

    @Override // p102h2.InterfaceC2473q
    public void o(byte[] bArr, int i10, int i11) {
        c(bArr, i10, i11, false);
    }

    @Override // p102h2.InterfaceC2473q, D1.InterfaceC0730l
    public int read(byte[] bArr, int i10, int i11) throws EOFException, InterruptedIOException {
        int iR = r(bArr, i10, i11);
        if (iR == 0) {
            iR = s(bArr, i10, i11, 0, true);
        }
        p(iR);
        return iR;
    }

    @Override // p102h2.InterfaceC2473q
    public void readFully(byte[] bArr, int i10, int i11) throws EOFException, InterruptedIOException {
        e(bArr, i10, i11, false);
    }
}
