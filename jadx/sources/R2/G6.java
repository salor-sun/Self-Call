package R2;

import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class G6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S2.g.e f14244a = new S2.g.e("androidx.media3.session.MediaLibraryService", null);

    public static boolean a(S2.v vVar, S2.v vVar2) {
        boolean z10 = vVar != null && vVar.s() == 7;
        boolean z11 = vVar2 != null && vVar2.s() == 7;
        if (z10 && z11) {
            return ((S2.v) G1.Y.l(vVar)).g() == ((S2.v) G1.Y.l(vVar2)).g() && TextUtils.equals(((S2.v) G1.Y.l(vVar)).h(), ((S2.v) G1.Y.l(vVar2)).h());
        }
        return z10 == z11;
    }

    public static boolean b(R6 r10, R6 r11) {
        D1.N.e eVar = r10.f14715a;
        int i10 = eVar.f2960c;
        D1.N.e eVar2 = r11.f14715a;
        return i10 == eVar2.f2960c && eVar.f2963f == eVar2.f2963f && eVar.f2966i == eVar2.f2966i && eVar.f2967j == eVar2.f2967j;
    }

    public static int c(long j10, long j11) {
        if (j10 == -9223372036854775807L || j11 == -9223372036854775807L) {
            return 0;
        }
        if (j11 == 0) {
            return 100;
        }
        return G1.Y.r(G1.Y.e1(j10, j11), 0, 100);
    }

    public static int[] d(int i10) {
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = i11;
        }
        return iArr;
    }

    public static long e(H6 h10, long j10, long j11, long j12) {
        boolean z10 = h10.f14341c.equals(R6.f14704l) || j11 < h10.f14341c.f14717c;
        if (h10.f14360v) {
            if (z10 || j10 == -9223372036854775807L) {
                if (j12 == -9223372036854775807L) {
                    j12 = SystemClock.elapsedRealtime() - h10.f14341c.f14717c;
                }
                R6 r10 = h10.f14341c;
                long j13 = r10.f14715a.f2964g + ((long) (j12 * h10.f14345g.f2942a));
                long j14 = r10.f14718d;
                return j14 != -9223372036854775807L ? Math.min(j13, j14) : j13;
            }
        } else if (z10 || j10 == -9223372036854775807L) {
            return h10.f14341c.f14715a.f2964g;
        }
        return j10;
    }

    public static D1.N.b f(D1.N.b bVar, D1.N.b bVar2) {
        if (bVar == null || bVar2 == null) {
            return D1.N.b.f2945b;
        }
        D1.N.b.a aVar = new D1.N.b.a();
        for (int i10 = 0; i10 < bVar.g(); i10++) {
            if (bVar2.c(bVar.f(i10))) {
                aVar.a(bVar.f(i10));
            }
        }
        return aVar.f();
    }

    public static H6 g(H6 h10, H6 h11, H6.c cVar, D1.N.b bVar) {
        if (cVar.f14399a && bVar.c(17)) {
            h11 = h11.u(h10.f14348j);
        }
        return (cVar.f14400b && bVar.c(30)) ? h11.b(h10.f14337D) : h11;
    }

    public static List h(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static void i(D1.N n10, C1281c3.i iVar) {
        if (iVar.f14977b == -1) {
            if (n10.M0(20)) {
                n10.w(iVar.f14976a, true);
                return;
            } else {
                if (iVar.f14976a.isEmpty()) {
                    return;
                }
                n10.s0((D1.A) iVar.f14976a.get(0), true);
                return;
            }
        }
        if (n10.M0(20)) {
            n10.m0(iVar.f14976a, iVar.f14977b, iVar.f14978c);
        } else {
            if (iVar.f14976a.isEmpty()) {
                return;
            }
            n10.J0((D1.A) iVar.f14976a.get(0), iVar.f14978c);
        }
    }
}
