package Na;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: Na.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1196q extends AbstractC1195p {

    /* JADX INFO: renamed from: Na.q$a */
    public static final class a extends AbstractC1183d implements RandomAccess {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int[] f11680r;

        a(int[] iArr) {
            this.f11680r = iArr;
        }

        @Override // Na.AbstractC1181b
        public int b() {
            return this.f11680r.length;
        }

        @Override // Na.AbstractC1181b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Integer) {
                return e(((Number) obj).intValue());
            }
            return false;
        }

        public boolean e(int i10) {
            return AbstractC1197s.L(this.f11680r, i10);
        }

        @Override // Na.AbstractC1183d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Integer) {
                return p(((Number) obj).intValue());
            }
            return -1;
        }

        @Override // Na.AbstractC1181b, java.util.Collection
        public boolean isEmpty() {
            return this.f11680r.length == 0;
        }

        @Override // Na.AbstractC1183d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Integer) {
                return q(((Number) obj).intValue());
            }
            return -1;
        }

        @Override // Na.AbstractC1183d, java.util.List
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public Integer get(int i10) {
            return Integer.valueOf(this.f11680r[i10]);
        }

        public int p(int i10) {
            return AbstractC1197s.c0(this.f11680r, i10);
        }

        public int q(int i10) {
            return AbstractC1197s.p0(this.f11680r, i10);
        }
    }

    public static int[] A(int[] iArr, int[] iArr2) {
        p026bb.n.g(iArr, "<this>");
        p026bb.n.g(iArr2, "elements");
        int length = iArr.length;
        int length2 = iArr2.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + length2);
        System.arraycopy(iArr2, 0, iArrCopyOf, length, length2);
        p026bb.n.d(iArrCopyOf);
        return iArrCopyOf;
    }

    public static Object[] B(Object[] objArr, Object obj) {
        p026bb.n.g(objArr, "<this>");
        int length = objArr.length;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, length + 1);
        objArrCopyOf[length] = obj;
        p026bb.n.d(objArrCopyOf);
        return objArrCopyOf;
    }

    public static Object[] C(Object[] objArr, Object[] objArr2) {
        p026bb.n.g(objArr, "<this>");
        p026bb.n.g(objArr2, "elements");
        int length = objArr.length;
        int length2 = objArr2.length;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, length + length2);
        System.arraycopy(objArr2, 0, objArrCopyOf, length, length2);
        p026bb.n.d(objArrCopyOf);
        return objArrCopyOf;
    }

    public static void D(int[] iArr) {
        p026bb.n.g(iArr, "<this>");
        if (iArr.length > 1) {
            Arrays.sort(iArr);
        }
    }

    public static final void E(Object[] objArr) {
        p026bb.n.g(objArr, "<this>");
        if (objArr.length > 1) {
            Arrays.sort(objArr);
        }
    }

    public static void F(Object[] objArr, Comparator comparator) {
        p026bb.n.g(objArr, "<this>");
        p026bb.n.g(comparator, "comparator");
        if (objArr.length > 1) {
            Arrays.sort(objArr, comparator);
        }
    }

    public static void G(Object[] objArr, Comparator comparator, int i10, int i11) {
        p026bb.n.g(objArr, "<this>");
        p026bb.n.g(comparator, "comparator");
        Arrays.sort(objArr, i10, i11, comparator);
    }

    public static List d(int[] iArr) {
        p026bb.n.g(iArr, "<this>");
        return new a(iArr);
    }

    public static List e(Object[] objArr) {
        p026bb.n.g(objArr, "<this>");
        List listA = AbstractC1198t.a(objArr);
        p026bb.n.f(listA, "asList(...)");
        return listA;
    }

    public static final int f(float[] fArr, float f10, int i10, int i11) {
        p026bb.n.g(fArr, "<this>");
        return Arrays.binarySearch(fArr, i10, i11, f10);
    }

    public static /* synthetic */ int g(float[] fArr, float f10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = fArr.length;
        }
        return f(fArr, f10, i10, i11);
    }

    public static byte[] h(byte[] bArr, byte[] bArr2, int i10, int i11, int i12) {
        p026bb.n.g(bArr, "<this>");
        p026bb.n.g(bArr2, "destination");
        System.arraycopy(bArr, i11, bArr2, i10, i12 - i11);
        return bArr2;
    }

    public static float[] i(float[] fArr, float[] fArr2, int i10, int i11, int i12) {
        p026bb.n.g(fArr, "<this>");
        p026bb.n.g(fArr2, "destination");
        System.arraycopy(fArr, i11, fArr2, i10, i12 - i11);
        return fArr2;
    }

    public static int[] j(int[] iArr, int[] iArr2, int i10, int i11, int i12) {
        p026bb.n.g(iArr, "<this>");
        p026bb.n.g(iArr2, "destination");
        System.arraycopy(iArr, i11, iArr2, i10, i12 - i11);
        return iArr2;
    }

    public static long[] k(long[] jArr, long[] jArr2, int i10, int i11, int i12) {
        p026bb.n.g(jArr, "<this>");
        p026bb.n.g(jArr2, "destination");
        System.arraycopy(jArr, i11, jArr2, i10, i12 - i11);
        return jArr2;
    }

    public static Object[] l(Object[] objArr, Object[] objArr2, int i10, int i11, int i12) {
        p026bb.n.g(objArr, "<this>");
        p026bb.n.g(objArr2, "destination");
        System.arraycopy(objArr, i11, objArr2, i10, i12 - i11);
        return objArr2;
    }

    public static /* synthetic */ byte[] m(byte[] bArr, byte[] bArr2, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = bArr.length;
        }
        return h(bArr, bArr2, i10, i11, i12);
    }

    public static /* synthetic */ float[] n(float[] fArr, float[] fArr2, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = fArr.length;
        }
        return i(fArr, fArr2, i10, i11, i12);
    }

    public static /* synthetic */ int[] o(int[] iArr, int[] iArr2, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = iArr.length;
        }
        return j(iArr, iArr2, i10, i11, i12);
    }

    public static /* synthetic */ long[] p(long[] jArr, long[] jArr2, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = jArr.length;
        }
        return k(jArr, jArr2, i10, i11, i12);
    }

    public static /* synthetic */ Object[] q(Object[] objArr, Object[] objArr2, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = objArr.length;
        }
        return l(objArr, objArr2, i10, i11, i12);
    }

    public static byte[] r(byte[] bArr, int i10, int i11) {
        p026bb.n.g(bArr, "<this>");
        AbstractC1194o.b(i11, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i10, i11);
        p026bb.n.f(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    public static Object[] s(Object[] objArr, int i10, int i11) {
        p026bb.n.g(objArr, "<this>");
        AbstractC1194o.b(i11, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i10, i11);
        p026bb.n.f(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    public static final void t(int[] iArr, int i10, int i11, int i12) {
        p026bb.n.g(iArr, "<this>");
        Arrays.fill(iArr, i11, i12, i10);
    }

    public static void u(long[] jArr, long j10, int i10, int i11) {
        p026bb.n.g(jArr, "<this>");
        Arrays.fill(jArr, i10, i11, j10);
    }

    public static void v(Object[] objArr, Object obj, int i10, int i11) {
        p026bb.n.g(objArr, "<this>");
        Arrays.fill(objArr, i10, i11, obj);
    }

    public static /* synthetic */ void w(int[] iArr, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = iArr.length;
        }
        t(iArr, i10, i11, i12);
    }

    public static /* synthetic */ void x(long[] jArr, long j10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = jArr.length;
        }
        u(jArr, j10, i10, i11);
    }

    public static /* synthetic */ void y(Object[] objArr, Object obj, int i10, int i11, int i12, Object obj2) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = objArr.length;
        }
        v(objArr, obj, i10, i11);
    }

    public static int[] z(int[] iArr, int i10) {
        p026bb.n.g(iArr, "<this>");
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
        iArrCopyOf[length] = i10;
        p026bb.n.d(iArrCopyOf);
        return iArrCopyOf;
    }
}
