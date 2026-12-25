package P2;

import D1.J;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.H;
import G1.Y;
import android.util.Pair;
import java.util.Arrays;
import p102h2.InterfaceC2473q;

/* JADX INFO: loaded from: classes.dex */
abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f12776a = {0, 0, 0, 0, 16, 0, -128, 0, 0, -86, 0, 56, -101, 113};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f12777b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f12779b;

        private a(int i10, long j10) {
            this.f12778a = i10;
            this.f12779b = j10;
        }

        public static a a(InterfaceC2473q interfaceC2473q, H h10) {
            interfaceC2473q.o(h10.f(), 0, 8);
            h10.b0(0);
            return new a(h10.v(), h10.C());
        }
    }

    public static boolean a(InterfaceC2473q interfaceC2473q) {
        H h10 = new H(8);
        int i10 = a.a(interfaceC2473q, h10).f12778a;
        if (i10 != 1380533830 && i10 != 1380333108) {
            return false;
        }
        interfaceC2473q.o(h10.f(), 0, 4);
        h10.b0(0);
        int iV = h10.v();
        if (iV == 1463899717) {
            return true;
        }
        AbstractC0899v.d("WavHeaderReader", "Unsupported form type: " + iV);
        return false;
    }

    public static c b(InterfaceC2473q interfaceC2473q) throws J {
        byte[] bArr;
        H h10 = new H(16);
        a aVarD = d(1718449184, interfaceC2473q, h10);
        AbstractC0879a.g(aVarD.f12779b >= 16);
        interfaceC2473q.o(h10.f(), 0, 16);
        h10.b0(0);
        int iE = h10.E();
        int iE2 = h10.E();
        int iD = h10.D();
        int iD2 = h10.D();
        int iE3 = h10.E();
        int iE4 = h10.E();
        int i10 = ((int) aVarD.f12779b) - 16;
        if (i10 > 0) {
            bArr = new byte[i10];
            interfaceC2473q.o(bArr, 0, i10);
            if (iE == 65534 && i10 == 24) {
                H h11 = new H(bArr);
                h11.E();
                int iE5 = h11.E();
                if (iE5 != 0 && iE5 != iE4) {
                    throw J.d("validBits ( " + iE5 + ")  != bitsPerSample( " + iE4 + ") are not supported");
                }
                int iD3 = h11.D();
                if ((iD3 >> 18) != 0) {
                    throw J.d("invalid channel mask " + iD3);
                }
                if (iD3 != 0 && Integer.bitCount(iD3) != iE2) {
                    throw J.d("invalid number of channels (" + Integer.bitCount(iD3) + ") in channel mask " + iD3);
                }
                iE = h11.E();
                byte[] bArr2 = new byte[14];
                h11.q(bArr2, 0, 14);
                if (!Arrays.equals(bArr2, f12776a) && !Arrays.equals(bArr2, f12777b)) {
                    throw J.d("invalid wav format extension guid");
                }
            }
        } else {
            bArr = Y.f6145f;
        }
        byte[] bArr3 = bArr;
        int i11 = iE;
        interfaceC2473q.m((int) (interfaceC2473q.j() - interfaceC2473q.getPosition()));
        return new c(i11, iE2, iD, iD2, iE3, iE4, bArr3);
    }

    public static long c(InterfaceC2473q interfaceC2473q) {
        H h10 = new H(8);
        a aVarA = a.a(interfaceC2473q, h10);
        if (aVarA.f12778a != 1685272116) {
            interfaceC2473q.d();
            return -1L;
        }
        interfaceC2473q.k(8);
        h10.b0(0);
        interfaceC2473q.o(h10.f(), 0, 8);
        long jA = h10.A();
        interfaceC2473q.m(((int) aVarA.f12779b) + 8);
        return jA;
    }

    private static a d(int i10, InterfaceC2473q interfaceC2473q, H h10) throws J {
        a aVarA = a.a(interfaceC2473q, h10);
        while (aVarA.f12778a != i10) {
            AbstractC0899v.i("WavHeaderReader", "Ignoring unknown WAV chunk: " + aVarA.f12778a);
            long j10 = aVarA.f12779b;
            long j11 = 8 + j10;
            if (j10 % 2 != 0) {
                j11 = 9 + j10;
            }
            if (j11 > 2147483647L) {
                throw J.d("Chunk is too large (~2GB+) to skip; id: " + aVarA.f12778a);
            }
            interfaceC2473q.m((int) j11);
            aVarA = a.a(interfaceC2473q, h10);
        }
        return aVarA;
    }

    public static Pair e(InterfaceC2473q interfaceC2473q) throws J {
        interfaceC2473q.d();
        a aVarD = d(1684108385, interfaceC2473q, new H(8));
        interfaceC2473q.m(8);
        return Pair.create(Long.valueOf(interfaceC2473q.getPosition()), Long.valueOf(aVarD.f12779b));
    }
}
