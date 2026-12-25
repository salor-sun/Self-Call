package Wc;

import Na.AbstractC1193n;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Wc.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1576k implements Serializable, Comparable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f18363t = new a(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final C1576k f18364u = new C1576k(new byte[0]);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final byte[] f18365q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private transient int f18366r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private transient String f18367s;

    /* JADX INFO: renamed from: Wc.k$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ C1576k j(a aVar, byte[] bArr, int i10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            if ((i12 & 2) != 0) {
                i11 = AbstractC1570e.c();
            }
            return aVar.i(bArr, i10, i11);
        }

        public final C1576k a(String str) {
            p026bb.n.g(str, "string");
            return d(str);
        }

        public final C1576k b(String str) {
            p026bb.n.g(str, "string");
            return g(str);
        }

        public final C1576k c(ByteBuffer byteBuffer) {
            p026bb.n.g(byteBuffer, "buffer");
            return h(byteBuffer);
        }

        public final C1576k d(String str) {
            p026bb.n.g(str, "<this>");
            byte[] bArrA = AbstractC1566a.a(str);
            if (bArrA != null) {
                return new C1576k(bArrA);
            }
            return null;
        }

        public final C1576k e(String str) {
            p026bb.n.g(str, "<this>");
            if (str.length() % 2 != 0) {
                throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
            }
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = i10 * 2;
                bArr[i10] = (byte) ((Xc.b.e(str.charAt(i11)) << 4) + Xc.b.e(str.charAt(i11 + 1)));
            }
            return new C1576k(bArr);
        }

        public final C1576k f(String str, Charset charset) {
            p026bb.n.g(str, "<this>");
            p026bb.n.g(charset, "charset");
            byte[] bytes = str.getBytes(charset);
            p026bb.n.f(bytes, "getBytes(...)");
            return new C1576k(bytes);
        }

        public final C1576k g(String str) {
            p026bb.n.g(str, "<this>");
            C1576k c1576k = new C1576k(e0.a(str));
            c1576k.G(str);
            return c1576k;
        }

        public final C1576k h(ByteBuffer byteBuffer) {
            p026bb.n.g(byteBuffer, "<this>");
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            return new C1576k(bArr);
        }

        public final C1576k i(byte[] bArr, int i10, int i11) {
            p026bb.n.g(bArr, "<this>");
            int iF = AbstractC1570e.f(bArr, i11);
            AbstractC1570e.b(bArr.length, i10, iF);
            return new C1576k(AbstractC1193n.r(bArr, i10, iF + i10));
        }

        private a() {
        }
    }

    public C1576k(byte[] bArr) {
        p026bb.n.g(bArr, "data");
        this.f18365q = bArr;
    }

    public static /* synthetic */ int B(C1576k c1576k, C1576k c1576k2, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
        }
        if ((i11 & 2) != 0) {
            i10 = AbstractC1570e.c();
        }
        return c1576k.z(c1576k2, i10);
    }

    public static /* synthetic */ C1576k M(C1576k c1576k, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: substring");
        }
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = AbstractC1570e.c();
        }
        return c1576k.L(i10, i11);
    }

    public static /* synthetic */ int w(C1576k c1576k, C1576k c1576k2, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return c1576k.r(c1576k2, i10);
    }

    public int A(byte[] bArr, int i10) {
        p026bb.n.g(bArr, "other");
        for (int iMin = Math.min(AbstractC1570e.e(this, i10), m().length - bArr.length); -1 < iMin; iMin--) {
            if (AbstractC1570e.a(m(), iMin, bArr, 0, bArr.length)) {
                return iMin;
            }
        }
        return -1;
    }

    public final C1576k C() {
        return h("MD5");
    }

    public boolean D(int i10, C1576k c1576k, int i11, int i12) {
        p026bb.n.g(c1576k, "other");
        return c1576k.E(i11, m(), i10, i12);
    }

    public boolean E(int i10, byte[] bArr, int i11, int i12) {
        p026bb.n.g(bArr, "other");
        return i10 >= 0 && i10 <= m().length - i12 && i11 >= 0 && i11 <= bArr.length - i12 && AbstractC1570e.a(m(), i10, bArr, i11, i12);
    }

    public final void F(int i10) {
        this.f18366r = i10;
    }

    public final void G(String str) {
        this.f18367s = str;
    }

    public final C1576k H() {
        return h("SHA-1");
    }

    public final C1576k I() {
        return h("SHA-256");
    }

    public final int J() {
        return o();
    }

    public final boolean K(C1576k c1576k) {
        p026bb.n.g(c1576k, "prefix");
        return D(0, c1576k, 0, c1576k.J());
    }

    public C1576k L(int i10, int i11) {
        int iE = AbstractC1570e.e(this, i11);
        if (i10 < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        if (iE <= m().length) {
            if (iE - i10 >= 0) {
                return (i10 == 0 && iE == m().length) ? this : new C1576k(AbstractC1193n.r(m(), i10, iE));
            }
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        throw new IllegalArgumentException(("endIndex > length(" + m().length + ')').toString());
    }

    public C1576k N() {
        for (int i10 = 0; i10 < m().length; i10++) {
            byte b10 = m()[i10];
            if (b10 >= 65 && b10 <= 90) {
                byte[] bArrM = m();
                byte[] bArrCopyOf = Arrays.copyOf(bArrM, bArrM.length);
                p026bb.n.f(bArrCopyOf, "copyOf(...)");
                bArrCopyOf[i10] = (byte) (b10 + 32);
                for (int i11 = i10 + 1; i11 < bArrCopyOf.length; i11++) {
                    byte b11 = bArrCopyOf[i11];
                    if (b11 >= 65 && b11 <= 90) {
                        bArrCopyOf[i11] = (byte) (b11 + 32);
                    }
                }
                return new C1576k(bArrCopyOf);
            }
        }
        return this;
    }

    public byte[] O() {
        byte[] bArrM = m();
        byte[] bArrCopyOf = Arrays.copyOf(bArrM, bArrM.length);
        p026bb.n.f(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }

    public String P() {
        String strP = p();
        if (strP != null) {
            return strP;
        }
        String strC = e0.c(x());
        G(strC);
        return strC;
    }

    public void Q(C1573h c1573h, int i10, int i11) {
        p026bb.n.g(c1573h, "buffer");
        Xc.b.d(this, c1573h, i10, i11);
    }

    public final int a() {
        return J();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1576k) {
            C1576k c1576k = (C1576k) obj;
            if (c1576k.J() == m().length && c1576k.E(0, m(), 0, m().length)) {
                return true;
            }
        }
        return false;
    }

    public String f() {
        return AbstractC1566a.c(m(), null, 1, null);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public int compareTo(C1576k c1576k) {
        p026bb.n.g(c1576k, "other");
        int iJ = J();
        int iJ2 = c1576k.J();
        int iMin = Math.min(iJ, iJ2);
        for (int i10 = 0; i10 < iMin; i10++) {
            int iL = l(i10) & 255;
            int iL2 = c1576k.l(i10) & 255;
            if (iL != iL2) {
                return iL < iL2 ? -1 : 1;
            }
        }
        if (iJ == iJ2) {
            return 0;
        }
        return iJ < iJ2 ? -1 : 1;
    }

    public C1576k h(String str) throws NoSuchAlgorithmException {
        p026bb.n.g(str, "algorithm");
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(this.f18365q, 0, J());
        byte[] bArrDigest = messageDigest.digest();
        p026bb.n.d(bArrDigest);
        return new C1576k(bArrDigest);
    }

    public int hashCode() {
        int iN = n();
        if (iN != 0) {
            return iN;
        }
        int iHashCode = Arrays.hashCode(m());
        F(iHashCode);
        return iHashCode;
    }

    public final boolean j(C1576k c1576k) {
        p026bb.n.g(c1576k, "suffix");
        return D(J() - c1576k.J(), c1576k, 0, c1576k.J());
    }

    public final byte l(int i10) {
        return y(i10);
    }

    public final byte[] m() {
        return this.f18365q;
    }

    public final int n() {
        return this.f18366r;
    }

    public int o() {
        return m().length;
    }

    public final String p() {
        return this.f18367s;
    }

    public String q() {
        char[] cArr = new char[m().length * 2];
        int i10 = 0;
        for (byte b10 : m()) {
            int i11 = i10 + 1;
            cArr[i10] = Xc.b.f()[(b10 >> 4) & 15];
            i10 += 2;
            cArr[i11] = Xc.b.f()[b10 & 15];
        }
        return p308vc.q.s(cArr);
    }

    public final int r(C1576k c1576k, int i10) {
        p026bb.n.g(c1576k, "other");
        return s(c1576k.x(), i10);
    }

    public int s(byte[] bArr, int i10) {
        p026bb.n.g(bArr, "other");
        int length = m().length - bArr.length;
        int iMax = Math.max(i10, 0);
        if (iMax > length) {
            return -1;
        }
        while (!AbstractC1570e.a(m(), iMax, bArr, 0, bArr.length)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    public String toString() {
        if (m().length == 0) {
            return "[size=0]";
        }
        int iC = Xc.b.c(m(), 64);
        if (iC != -1) {
            String strP = P();
            String strSubstring = strP.substring(0, iC);
            p026bb.n.f(strSubstring, "substring(...)");
            String strH = p308vc.q.H(p308vc.q.H(p308vc.q.H(strSubstring, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
            if (iC >= strP.length()) {
                return "[text=" + strH + ']';
            }
            return "[size=" + m().length + " text=" + strH + "…]";
        }
        if (m().length <= 64) {
            return "[hex=" + q() + ']';
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[size=");
        sb2.append(m().length);
        sb2.append(" hex=");
        int iE = AbstractC1570e.e(this, 64);
        if (iE <= m().length) {
            if (iE < 0) {
                throw new IllegalArgumentException("endIndex < beginIndex");
            }
            sb2.append((iE == m().length ? this : new C1576k(AbstractC1193n.r(m(), 0, iE))).q());
            sb2.append("…]");
            return sb2.toString();
        }
        throw new IllegalArgumentException(("endIndex > length(" + m().length + ')').toString());
    }

    public byte[] x() {
        return m();
    }

    public byte y(int i10) {
        return m()[i10];
    }

    public final int z(C1576k c1576k, int i10) {
        p026bb.n.g(c1576k, "other");
        return A(c1576k.x(), i10);
    }
}
