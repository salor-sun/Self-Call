package p130j2;

import D1.C0739v;
import G1.AbstractC0899v;
import G1.H;
import G1.Y;
import p023b8.AbstractC1937u;

/* JADX INFO: loaded from: classes.dex */
final class g implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0739v f38022a;

    public g(C0739v c0739v) {
        this.f38022a = c0739v;
    }

    private static String a(int i10) {
        switch (i10) {
            case 808802372:
            case 877677894:
            case 1145656883:
            case 1145656920:
            case 1482049860:
            case 1684633208:
            case 2021026148:
                return "video/mp4v-es";
            case 826496577:
            case 828601953:
            case 875967048:
                return "video/avc";
            case 842289229:
                return "video/mp42";
            case 859066445:
                return "video/mp43";
            case 1196444237:
            case 1735420525:
                return "video/mjpeg";
            default:
                return null;
        }
    }

    private static String b(int i10) {
        if (i10 == 1) {
            return "audio/raw";
        }
        if (i10 == 85) {
            return "audio/mpeg";
        }
        if (i10 == 255) {
            return "audio/mp4a-latm";
        }
        if (i10 == 8192) {
            return "audio/ac3";
        }
        if (i10 != 8193) {
            return null;
        }
        return "audio/vnd.dts";
    }

    private static a c(H h10) {
        h10.c0(4);
        int iZ = h10.z();
        int iZ2 = h10.z();
        h10.c0(4);
        int iZ3 = h10.z();
        String strA = a(iZ3);
        if (strA != null) {
            C0739v.b bVar = new C0739v.b();
            bVar.F0(iZ).h0(iZ2).y0(strA);
            return new g(bVar.P());
        }
        AbstractC0899v.i("StreamFormatChunk", "Ignoring track with unsupported compression " + iZ3);
        return null;
    }

    public static a d(int i10, H h10) {
        if (i10 == 2) {
            return c(h10);
        }
        if (i10 == 1) {
            return e(h10);
        }
        AbstractC0899v.i("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + Y.x0(i10));
        return null;
    }

    private static a e(H h10) {
        int iE = h10.E();
        String strB = b(iE);
        if (strB == null) {
            AbstractC0899v.i("StreamFormatChunk", "Ignoring track with unsupported format tag " + iE);
            return null;
        }
        int iE2 = h10.E();
        int iZ = h10.z();
        h10.c0(6);
        int iM0 = Y.m0(h10.E());
        int iE3 = h10.a() > 0 ? h10.E() : 0;
        C0739v.b bVar = new C0739v.b();
        bVar.y0(strB).T(iE2).z0(iZ);
        if (strB.equals("audio/raw") && iM0 != 0) {
            bVar.s0(iM0);
        }
        if (strB.equals("audio/mp4a-latm") && iE3 > 0) {
            byte[] bArr = new byte[iE3];
            h10.q(bArr, 0, iE3);
            bVar.k0(AbstractC1937u.G(bArr));
        }
        return new g(bVar.P());
    }

    @Override // p130j2.a
    public int getType() {
        return 1718776947;
    }
}
