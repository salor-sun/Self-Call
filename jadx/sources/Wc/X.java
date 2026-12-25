package Wc;

import Na.AbstractC1193n;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes2.dex */
public final class X extends C1576k {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final transient byte[][] f18317v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final transient int[] f18318w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(byte[][] bArr, int[] iArr) {
        super(C1576k.f18364u.m());
        p026bb.n.g(bArr, "segments");
        p026bb.n.g(iArr, "directory");
        this.f18317v = bArr;
        this.f18318w = iArr;
    }

    private final C1576k T() {
        return new C1576k(O());
    }

    @Override // Wc.C1576k
    public int A(byte[] bArr, int i10) {
        p026bb.n.g(bArr, "other");
        return T().A(bArr, i10);
    }

    @Override // Wc.C1576k
    public boolean D(int i10, C1576k c1576k, int i11, int i12) {
        p026bb.n.g(c1576k, "other");
        if (i10 < 0 || i10 > J() - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int iB = Xc.e.b(this, i10);
        while (i10 < i13) {
            int i14 = iB == 0 ? 0 : R()[iB - 1];
            int i15 = R()[iB] - i14;
            int i16 = R()[S().length + iB];
            int iMin = Math.min(i13, i15 + i14) - i10;
            if (!c1576k.E(i11, S()[iB], i16 + (i10 - i14), iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iB++;
        }
        return true;
    }

    @Override // Wc.C1576k
    public boolean E(int i10, byte[] bArr, int i11, int i12) {
        p026bb.n.g(bArr, "other");
        if (i10 < 0 || i10 > J() - i12 || i11 < 0 || i11 > bArr.length - i12) {
            return false;
        }
        int i13 = i12 + i10;
        int iB = Xc.e.b(this, i10);
        while (i10 < i13) {
            int i14 = iB == 0 ? 0 : R()[iB - 1];
            int i15 = R()[iB] - i14;
            int i16 = R()[S().length + iB];
            int iMin = Math.min(i13, i15 + i14) - i10;
            if (!AbstractC1570e.a(S()[iB], i16 + (i10 - i14), bArr, i11, iMin)) {
                return false;
            }
            i11 += iMin;
            i10 += iMin;
            iB++;
        }
        return true;
    }

    @Override // Wc.C1576k
    public C1576k L(int i10, int i11) {
        int iE = AbstractC1570e.e(this, i11);
        if (i10 < 0) {
            throw new IllegalArgumentException(("beginIndex=" + i10 + " < 0").toString());
        }
        if (iE > J()) {
            throw new IllegalArgumentException(("endIndex=" + iE + " > length(" + J() + ')').toString());
        }
        int i12 = iE - i10;
        if (i12 < 0) {
            throw new IllegalArgumentException(("endIndex=" + iE + " < beginIndex=" + i10).toString());
        }
        if (i10 == 0 && iE == J()) {
            return this;
        }
        if (i10 == iE) {
            return C1576k.f18364u;
        }
        int iB = Xc.e.b(this, i10);
        int iB2 = Xc.e.b(this, iE - 1);
        byte[][] bArr = (byte[][]) AbstractC1193n.s(S(), iB, iB2 + 1);
        int[] iArr = new int[bArr.length * 2];
        if (iB <= iB2) {
            int i13 = iB;
            int i14 = 0;
            while (true) {
                iArr[i14] = Math.min(R()[i13] - i10, i12);
                int i15 = i14 + 1;
                iArr[i14 + bArr.length] = R()[S().length + i13];
                if (i13 == iB2) {
                    break;
                }
                i13++;
                i14 = i15;
            }
        }
        int i16 = iB != 0 ? R()[iB - 1] : 0;
        int length = bArr.length;
        iArr[length] = iArr[length] + (i10 - i16);
        return new X(bArr, iArr);
    }

    @Override // Wc.C1576k
    public C1576k N() {
        return T().N();
    }

    @Override // Wc.C1576k
    public byte[] O() {
        byte[] bArr = new byte[J()];
        int length = S().length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            int i13 = R()[length + i10];
            int i14 = R()[i10];
            int i15 = i14 - i11;
            AbstractC1193n.h(S()[i10], bArr, i12, i13, i13 + i15);
            i12 += i15;
            i10++;
            i11 = i14;
        }
        return bArr;
    }

    @Override // Wc.C1576k
    public void Q(C1573h c1573h, int i10, int i11) {
        p026bb.n.g(c1573h, "buffer");
        int i12 = i10 + i11;
        int iB = Xc.e.b(this, i10);
        while (i10 < i12) {
            int i13 = iB == 0 ? 0 : R()[iB - 1];
            int i14 = R()[iB] - i13;
            int i15 = R()[S().length + iB];
            int iMin = Math.min(i12, i14 + i13) - i10;
            int i16 = i15 + (i10 - i13);
            V v10 = new V(S()[iB], i16, i16 + iMin, true, false);
            V v11 = c1573h.f18352q;
            if (v11 == null) {
                v10.f18311g = v10;
                v10.f18310f = v10;
                c1573h.f18352q = v10;
            } else {
                p026bb.n.d(v11);
                V v12 = v11.f18311g;
                p026bb.n.d(v12);
                v12.c(v10);
            }
            i10 += iMin;
            iB++;
        }
        c1573h.v0(c1573h.size() + ((long) i11));
    }

    public final int[] R() {
        return this.f18318w;
    }

    public final byte[][] S() {
        return this.f18317v;
    }

    @Override // Wc.C1576k
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1576k) {
            C1576k c1576k = (C1576k) obj;
            if (c1576k.J() == J() && D(0, c1576k, 0, J())) {
                return true;
            }
        }
        return false;
    }

    @Override // Wc.C1576k
    public String f() {
        return T().f();
    }

    @Override // Wc.C1576k
    public C1576k h(String str) throws NoSuchAlgorithmException {
        p026bb.n.g(str, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        int length = S().length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = R()[length + i10];
            int i13 = R()[i10];
            messageDigest.update(S()[i10], i12, i13 - i11);
            i10++;
            i11 = i13;
        }
        byte[] bArrDigest = messageDigest.digest();
        p026bb.n.d(bArrDigest);
        return new C1576k(bArrDigest);
    }

    @Override // Wc.C1576k
    public int hashCode() {
        int iN = n();
        if (iN != 0) {
            return iN;
        }
        int length = S().length;
        int i10 = 0;
        int i11 = 1;
        int i12 = 0;
        while (i10 < length) {
            int i13 = R()[length + i10];
            int i14 = R()[i10];
            byte[] bArr = S()[i10];
            int i15 = (i14 - i12) + i13;
            while (i13 < i15) {
                i11 = (i11 * 31) + bArr[i13];
                i13++;
            }
            i10++;
            i12 = i14;
        }
        F(i11);
        return i11;
    }

    @Override // Wc.C1576k
    public int o() {
        return R()[S().length - 1];
    }

    @Override // Wc.C1576k
    public String q() {
        return T().q();
    }

    @Override // Wc.C1576k
    public int s(byte[] bArr, int i10) {
        p026bb.n.g(bArr, "other");
        return T().s(bArr, i10);
    }

    @Override // Wc.C1576k
    public String toString() {
        return T().toString();
    }

    @Override // Wc.C1576k
    public byte[] x() {
        return O();
    }

    @Override // Wc.C1576k
    public byte y(int i10) {
        AbstractC1570e.b(R()[S().length - 1], i10, 1L);
        int iB = Xc.e.b(this, i10);
        return S()[iB][(i10 - (iB == 0 ? 0 : R()[iB - 1])) + R()[S().length + iB]];
    }
}
