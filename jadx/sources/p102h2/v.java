package p102h2;

import D1.J;
import G1.H;
import G1.Y;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f37041a;
    }

    private static boolean a(H h10, y yVar, int i10) {
        int iJ = j(h10, i10);
        return iJ != -1 && iJ <= yVar.f37046b;
    }

    private static boolean b(H h10, int i10) {
        return h10.M() == Y.A(h10.f(), i10, h10.g() - 1, 0);
    }

    private static boolean c(H h10, y yVar, boolean z10, a aVar) {
        try {
            long jV = h10.V();
            if (!z10) {
                jV *= (long) yVar.f37046b;
            }
            aVar.f37041a = jV;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean d(H h10, y yVar, int i10, a aVar) {
        int iG = h10.g();
        long jO = h10.O();
        long j10 = jO >>> 16;
        if (j10 != i10) {
            return false;
        }
        return g((int) ((jO >> 4) & 15), yVar) && f((int) ((jO >> 1) & 7), yVar) && !(((jO & 1) > 1L ? 1 : ((jO & 1) == 1L ? 0 : -1)) == 0) && c(h10, yVar, ((j10 & 1) > 1L ? 1 : ((j10 & 1) == 1L ? 0 : -1)) == 0, aVar) && a(h10, yVar, (int) ((jO >> 12) & 15)) && e(h10, yVar, (int) ((jO >> 8) & 15)) && b(h10, iG);
    }

    private static boolean e(H h10, y yVar, int i10) {
        int i11 = yVar.f37049e;
        if (i10 == 0) {
            return true;
        }
        if (i10 <= 11) {
            return i10 == yVar.f37050f;
        }
        if (i10 == 12) {
            return h10.M() * 1000 == i11;
        }
        if (i10 <= 14) {
            int iU = h10.U();
            if (i10 == 14) {
                iU *= 10;
            }
            if (iU == i11) {
                return true;
            }
        }
        return false;
    }

    private static boolean f(int i10, y yVar) {
        return i10 == 0 || i10 == yVar.f37053i;
    }

    private static boolean g(int i10, y yVar) {
        if (i10 <= 7) {
            return i10 == yVar.f37051g - 1;
        }
        return i10 <= 10 && yVar.f37051g == 2;
    }

    public static boolean h(InterfaceC2473q interfaceC2473q, y yVar, int i10, a aVar) {
        long j10 = interfaceC2473q.j();
        byte[] bArr = new byte[2];
        interfaceC2473q.o(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i10) {
            interfaceC2473q.d();
            interfaceC2473q.k((int) (j10 - interfaceC2473q.getPosition()));
            return false;
        }
        H h10 = new H(16);
        System.arraycopy(bArr, 0, h10.f(), 0, 2);
        h10.a0(AbstractC2474s.d(interfaceC2473q, h10.f(), 2, 14));
        interfaceC2473q.d();
        interfaceC2473q.k((int) (j10 - interfaceC2473q.getPosition()));
        return d(h10, yVar, i10, aVar);
    }

    public static long i(InterfaceC2473q interfaceC2473q, y yVar) throws J {
        interfaceC2473q.d();
        interfaceC2473q.k(1);
        byte[] bArr = new byte[1];
        interfaceC2473q.o(bArr, 0, 1);
        boolean z10 = (bArr[0] & 1) == 1;
        interfaceC2473q.k(2);
        int i10 = z10 ? 7 : 6;
        H h10 = new H(i10);
        h10.a0(AbstractC2474s.d(interfaceC2473q, h10.f(), 0, i10));
        interfaceC2473q.d();
        a aVar = new a();
        if (c(h10, yVar, z10, aVar)) {
            return aVar.f37041a;
        }
        throw J.a(null, null);
    }

    public static int j(H h10, int i10) {
        switch (i10) {
            case 1:
                return 192;
            case 2:
            case 3:
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
                return 576 << (i10 - 2);
            case 6:
                return h10.M() + 1;
            case 7:
                return h10.U() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER << (i10 - 8);
            default:
                return -1;
        }
    }
}
