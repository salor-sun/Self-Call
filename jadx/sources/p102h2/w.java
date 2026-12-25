package p102h2;

import D1.J;
import G1.G;
import G1.H;
import java.util.Arrays;
import java.util.List;
import p023b8.AbstractC1937u;
import p298v2.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public y f37042a;

        public a(y yVar) {
            this.f37042a = yVar;
        }
    }

    public static boolean a(InterfaceC2473q interfaceC2473q) {
        H h10 = new H(4);
        interfaceC2473q.o(h10.f(), 0, 4);
        return h10.O() == 1716281667;
    }

    public static int b(InterfaceC2473q interfaceC2473q) throws J {
        interfaceC2473q.d();
        H h10 = new H(2);
        interfaceC2473q.o(h10.f(), 0, 2);
        int iU = h10.U();
        if ((iU >> 2) == 16382) {
            interfaceC2473q.d();
            return iU;
        }
        interfaceC2473q.d();
        throw J.a("First frame does not start with sync code.", null);
    }

    public static D1.H c(InterfaceC2473q interfaceC2473q, boolean z10) throws Throwable {
        D1.H hA = new D().a(interfaceC2473q, z10 ? null : h.f44579b);
        if (hA == null || hA.e() == 0) {
            return null;
        }
        return hA;
    }

    public static D1.H d(InterfaceC2473q interfaceC2473q, boolean z10) throws Throwable {
        interfaceC2473q.d();
        long j10 = interfaceC2473q.j();
        D1.H hC = c(interfaceC2473q, z10);
        interfaceC2473q.m((int) (interfaceC2473q.j() - j10));
        return hC;
    }

    public static boolean e(InterfaceC2473q interfaceC2473q, a aVar) {
        interfaceC2473q.d();
        G g10 = new G(new byte[4]);
        interfaceC2473q.o(g10.f6104a, 0, 4);
        boolean zG = g10.g();
        int iH = g10.h(7);
        int iH2 = g10.h(24) + 4;
        if (iH == 0) {
            aVar.f37042a = h(interfaceC2473q);
            return zG;
        }
        y yVar = aVar.f37042a;
        if (yVar == null) {
            throw new IllegalArgumentException();
        }
        if (iH == 3) {
            aVar.f37042a = yVar.b(g(interfaceC2473q, iH2));
            return zG;
        }
        if (iH == 4) {
            aVar.f37042a = yVar.c(j(interfaceC2473q, iH2));
            return zG;
        }
        if (iH != 6) {
            interfaceC2473q.m(iH2);
            return zG;
        }
        H h10 = new H(iH2);
        interfaceC2473q.readFully(h10.f(), 0, iH2);
        h10.c0(4);
        aVar.f37042a = yVar.a(AbstractC1937u.G(p270t2.a.d(h10)));
        return zG;
    }

    public static y.a f(H h10) {
        h10.c0(1);
        int iP = h10.P();
        long jG = ((long) h10.g()) + ((long) iP);
        int i10 = iP / 18;
        long[] jArrCopyOf = new long[i10];
        long[] jArrCopyOf2 = new long[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            long jF = h10.F();
            if (jF == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i11);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i11);
                break;
            }
            jArrCopyOf[i11] = jF;
            jArrCopyOf2[i11] = h10.F();
            h10.c0(2);
        }
        h10.c0((int) (jG - ((long) h10.g())));
        return new y.a(jArrCopyOf, jArrCopyOf2);
    }

    private static y.a g(InterfaceC2473q interfaceC2473q, int i10) {
        H h10 = new H(i10);
        interfaceC2473q.readFully(h10.f(), 0, i10);
        return f(h10);
    }

    private static y h(InterfaceC2473q interfaceC2473q) {
        byte[] bArr = new byte[38];
        interfaceC2473q.readFully(bArr, 0, 38);
        return new y(bArr, 4);
    }

    public static void i(InterfaceC2473q interfaceC2473q) throws J {
        H h10 = new H(4);
        interfaceC2473q.readFully(h10.f(), 0, 4);
        if (h10.O() != 1716281667) {
            throw J.a("Failed to read FLAC stream marker.", null);
        }
    }

    private static List j(InterfaceC2473q interfaceC2473q, int i10) {
        H h10 = new H(i10);
        interfaceC2473q.readFully(h10.f(), 0, i10);
        h10.c0(4);
        return Arrays.asList(S.k(h10, false, false).f36897b);
    }
}
