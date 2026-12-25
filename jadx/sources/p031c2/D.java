package p031c2;

import D1.V;
import D1.X;
import G1.Y;
import L1.J;
import Z1.n0;
import android.util.Pair;
import androidx.media3.exoplayer.O0;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class D extends G {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f27626c;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f27627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String[] f27628b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f27629c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final n0[] f27630d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f27631e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[][][] f27632f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final n0 f27633g;

        a(String[] strArr, int[] iArr, n0[] n0VarArr, int[] iArr2, int[][][] iArr3, n0 n0Var) {
            this.f27628b = strArr;
            this.f27629c = iArr;
            this.f27630d = n0VarArr;
            this.f27632f = iArr3;
            this.f27631e = iArr2;
            this.f27633g = n0Var;
            this.f27627a = iArr.length;
        }

        public int a(int i10, int i11, boolean z10) {
            int i12 = this.f27630d[i10].b(i11).f3037a;
            int[] iArr = new int[i12];
            int i13 = 0;
            for (int i14 = 0; i14 < i12; i14++) {
                int iG = g(i10, i11, i14);
                if (iG == 4 || (z10 && iG == 3)) {
                    iArr[i13] = i14;
                    i13++;
                }
            }
            return b(i10, i11, Arrays.copyOf(iArr, i13));
        }

        public int b(int i10, int i11, int[] iArr) {
            int i12 = 0;
            int iMin = 16;
            String str = null;
            boolean z10 = false;
            int i13 = 0;
            while (i12 < iArr.length) {
                String str2 = this.f27630d[i10].b(i11).c(iArr[i12]).f3357o;
                int i14 = i13 + 1;
                if (i13 == 0) {
                    str = str2;
                } else {
                    z10 |= !Objects.equals(str, str2);
                }
                iMin = Math.min(iMin, O0.s(this.f27632f[i10][i11][i12]));
                i12++;
                i13 = i14;
            }
            return z10 ? Math.min(iMin, this.f27631e[i10]) : iMin;
        }

        public int c(int i10, int i11, int i12) {
            return this.f27632f[i10][i11][i12];
        }

        public int d() {
            return this.f27627a;
        }

        public int e(int i10) {
            return this.f27629c[i10];
        }

        public n0 f(int i10) {
            return this.f27630d[i10];
        }

        public int g(int i10, int i11, int i12) {
            return O0.R(c(i10, i11, i12));
        }

        public n0 h() {
            return this.f27633g;
        }
    }

    private static int n(O0[] o0Arr, X x10, int[] iArr, boolean z10) {
        int length = o0Arr.length;
        int i10 = 0;
        boolean z11 = true;
        for (int i11 = 0; i11 < o0Arr.length; i11++) {
            O0 o10 = o0Arr[i11];
            int iMax = 0;
            for (int i12 = 0; i12 < x10.f3037a; i12++) {
                iMax = Math.max(iMax, O0.R(o10.b(x10.c(i12))));
            }
            boolean z12 = iArr[i11] == 0;
            if (iMax > i10 || (iMax == i10 && z10 && !z11 && z12)) {
                length = i11;
                z11 = z12;
                i10 = iMax;
            }
        }
        return length;
    }

    private static int[] o(O0 o10, X x10) {
        int[] iArr = new int[x10.f3037a];
        for (int i10 = 0; i10 < x10.f3037a; i10++) {
            iArr[i10] = o10.b(x10.c(i10));
        }
        return iArr;
    }

    private static int[] p(O0[] o0Arr) {
        int length = o0Arr.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = o0Arr[i10].L();
        }
        return iArr;
    }

    @Override // p031c2.G
    public final void i(Object obj) {
        this.f27626c = (a) obj;
    }

    @Override // p031c2.G
    public final H k(O0[] o0Arr, n0 n0Var, Z1.D.b bVar, V v10) {
        int[] iArr = new int[o0Arr.length + 1];
        int length = o0Arr.length + 1;
        X[][] xArr = new X[length][];
        int[][][] iArr2 = new int[o0Arr.length + 1][][];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = n0Var.f19435a;
            xArr[i10] = new X[i11];
            iArr2[i10] = new int[i11][];
        }
        int[] iArrP = p(o0Arr);
        for (int i12 = 0; i12 < n0Var.f19435a; i12++) {
            X xB = n0Var.b(i12);
            int iN = n(o0Arr, xB, iArr, xB.f3039c == 5);
            int[] iArrO = iN == o0Arr.length ? new int[xB.f3037a] : o(o0Arr[iN], xB);
            int i13 = iArr[iN];
            xArr[iN][i13] = xB;
            iArr2[iN][i13] = iArrO;
            iArr[iN] = i13 + 1;
        }
        n0[] n0VarArr = new n0[o0Arr.length];
        String[] strArr = new String[o0Arr.length];
        int[] iArr3 = new int[o0Arr.length];
        for (int i14 = 0; i14 < o0Arr.length; i14++) {
            int i15 = iArr[i14];
            n0VarArr[i14] = new n0((X[]) Y.a1(xArr[i14], i15));
            iArr2[i14] = (int[][]) Y.a1(iArr2[i14], i15);
            strArr[i14] = o0Arr[i14].getName();
            iArr3[i14] = o0Arr[i14].d();
        }
        a aVar = new a(strArr, iArr3, n0VarArr, iArrP, iArr2, new n0((X[]) Y.a1(xArr[o0Arr.length], iArr[o0Arr.length])));
        Pair pairQ = q(aVar, iArr2, iArrP, bVar, v10);
        return new H((J[]) pairQ.first, (A[]) pairQ.second, F.a(aVar, (E[]) pairQ.second), aVar);
    }

    protected abstract Pair q(a aVar, int[][][] iArr, int[] iArr2, Z1.D.b bVar, V v10);
}
