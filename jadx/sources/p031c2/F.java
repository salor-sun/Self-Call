package p031c2;

import D1.X;
import D1.e0;
import G1.Y;
import Z1.n0;
import android.graphics.Point;
import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;
import p023b8.AbstractC1937u;
import p046d2.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class F {
    public static e0 a(D.a aVar, E[] eArr) {
        List[] listArr = new List[eArr.length];
        for (int i10 = 0; i10 < eArr.length; i10++) {
            E e10 = eArr[i10];
            listArr[i10] = e10 != null ? AbstractC1937u.G(e10) : AbstractC1937u.F();
        }
        return b(aVar, listArr);
    }

    public static e0 b(D.a aVar, List[] listArr) {
        boolean z10;
        AbstractC1937u.a aVar2 = new AbstractC1937u.a();
        for (int i10 = 0; i10 < aVar.d(); i10++) {
            n0 n0VarF = aVar.f(i10);
            List list = listArr[i10];
            for (int i11 = 0; i11 < n0VarF.f19435a; i11++) {
                X xB = n0VarF.b(i11);
                boolean z11 = aVar.a(i10, i11, false) != 0;
                int i12 = xB.f3037a;
                int[] iArr = new int[i12];
                boolean[] zArr = new boolean[i12];
                for (int i13 = 0; i13 < xB.f3037a; i13++) {
                    iArr[i13] = aVar.g(i10, i11, i13);
                    int i14 = 0;
                    while (true) {
                        if (i14 >= list.size()) {
                            z10 = false;
                            break;
                        }
                        E e10 = (E) list.get(i14);
                        if (e10.l().equals(xB) && e10.k(i13) != -1) {
                            z10 = true;
                            break;
                        }
                        i14++;
                    }
                    zArr[i13] = z10;
                }
                aVar2.a(new e0.a(xB, z11, iArr, zArr));
            }
        }
        n0 n0VarH = aVar.h();
        for (int i15 = 0; i15 < n0VarH.f19435a; i15++) {
            X xB2 = n0VarH.b(i15);
            int[] iArr2 = new int[xB2.f3037a];
            Arrays.fill(iArr2, 0);
            aVar2.a(new e0.a(xB2, false, iArr2, new boolean[xB2.f3037a]));
        }
        return new e0(aVar2.k());
    }

    public static k.a c(A a10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int length = a10.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (a10.a(i11, jElapsedRealtime)) {
                i10++;
            }
        }
        return new k.a(1, 0, length, i10);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x000f  */
    public static Point d(boolean z10, int i10, int i11, int i12, int i13) {
        if (z10) {
            if ((i12 > i13) == (i10 > i11)) {
                i11 = i10;
                i10 = i11;
            }
        } else {
            i11 = i10;
            i10 = i11;
        }
        int i14 = i12 * i10;
        int i15 = i13 * i11;
        return i14 >= i15 ? new Point(i11, Y.n(i15, i12)) : new Point(Y.n(i14, i13), i10);
    }
}
