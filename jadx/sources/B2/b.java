package B2;

import D1.C0729k;
import D1.C0734p;
import D1.C0739v;
import D1.I;
import D1.J;
import G1.AbstractC0879a;
import G1.AbstractC0888j;
import G1.AbstractC0899v;
import G1.G;
import G1.H;
import G1.Y;
import android.util.Pair;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p023b8.AbstractC1937u;
import p102h2.AbstractC2474s;
import p102h2.B;
import p102h2.C;
import p102h2.C2460d;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f1029a = Y.y0("OpusHead");

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f1030a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f1031b;

        public a(long j10, long j11) {
            this.f1030a = j10;
            this.f1031b = j11;
        }

        static /* synthetic */ long a(a aVar) {
            return aVar.f1031b;
        }

        static /* synthetic */ long b(a aVar) {
            return aVar.f1030a;
        }
    }

    /* JADX INFO: renamed from: B2.b$b, reason: collision with other inner class name */
    private static final class C0018b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1032a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1033b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1034c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f1035d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f1036e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final H f1037f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final H f1038g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f1039h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f1040i;

        public C0018b(H h10, H h11, boolean z10) throws J {
            this.f1038g = h10;
            this.f1037f = h11;
            this.f1036e = z10;
            h11.b0(12);
            this.f1032a = h11.Q();
            h10.b0(12);
            this.f1040i = h10.Q();
            AbstractC2474s.a(h10.v() == 1, "first_chunk must be 1");
            this.f1033b = -1;
        }

        public boolean a() {
            int i10 = this.f1033b + 1;
            this.f1033b = i10;
            if (i10 == this.f1032a) {
                return false;
            }
            this.f1035d = this.f1036e ? this.f1037f.T() : this.f1037f.O();
            if (this.f1033b == this.f1039h) {
                this.f1034c = this.f1038g.Q();
                this.f1038g.c0(4);
                int i11 = this.f1040i - 1;
                this.f1040i = i11;
                this.f1039h = i11 > 0 ? this.f1038g.Q() - 1 : -1;
            }
            return true;
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f1041a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f1042b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f1043c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final long f1044d;

        public c(String str, byte[] bArr, long j10, long j11) {
            this.f1041a = str;
            this.f1042b = bArr;
            this.f1043c = j10;
            this.f1044d = j11;
        }

        static /* synthetic */ String a(c cVar) {
            return cVar.f1041a;
        }

        static /* synthetic */ long b(c cVar) {
            return cVar.f1044d;
        }

        static /* synthetic */ long c(c cVar) {
            return cVar.f1043c;
        }

        static /* synthetic */ byte[] d(c cVar) {
            return cVar.f1042b;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f1045a;

        public d(g gVar) {
            this.f1045a = gVar;
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f1046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f1047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f1048c;

        public e(long j10, long j11, String str) {
            this.f1046a = j10;
            this.f1047b = j11;
            this.f1048c = str;
        }
    }

    private interface f {
        int a();

        int b();

        int c();
    }

    private static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f1049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f1050b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f1051c;

        public g(boolean z10, boolean z11, boolean z12) {
            this.f1049a = z10;
            this.f1050b = z11;
            this.f1051c = z12;
        }
    }

    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u[] f1052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public C0739v f1053b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f1054c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1055d = 0;

        public h(int i10) {
            this.f1052a = new u[i10];
        }
    }

    static final class i implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f1056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f1057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final H f1058c;

        public i(H1.e.c cVar, C0739v c0739v) {
            H h10 = cVar.f6540b;
            this.f1058c = h10;
            h10.b0(12);
            int iQ = h10.Q();
            if ("audio/raw".equals(c0739v.f3357o)) {
                int iP0 = Y.p0(c0739v.f3334I, c0739v.f3332G);
                if (iQ == 0 || iQ % iP0 != 0) {
                    AbstractC0899v.i("BoxParsers", "Audio sample size mismatch. stsd sample size: " + iP0 + ", stsz sample size: " + iQ);
                    iQ = iP0;
                }
            }
            this.f1056a = iQ == 0 ? -1 : iQ;
            this.f1057b = h10.Q();
        }

        @Override // B2.b.f
        public int a() {
            int i10 = this.f1056a;
            return i10 == -1 ? this.f1058c.Q() : i10;
        }

        @Override // B2.b.f
        public int b() {
            return this.f1056a;
        }

        @Override // B2.b.f
        public int c() {
            return this.f1057b;
        }
    }

    static final class j implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final H f1059a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f1060b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f1061c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f1062d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f1063e;

        public j(H1.e.c cVar) {
            H h10 = cVar.f6540b;
            this.f1059a = h10;
            h10.b0(12);
            this.f1061c = h10.Q() & 255;
            this.f1060b = h10.Q();
        }

        @Override // B2.b.f
        public int a() {
            int i10 = this.f1061c;
            if (i10 == 8) {
                return this.f1059a.M();
            }
            if (i10 == 16) {
                return this.f1059a.U();
            }
            int i11 = this.f1062d;
            this.f1062d = i11 + 1;
            if (i11 % 2 != 0) {
                return this.f1063e & 15;
            }
            int iM = this.f1059a.M();
            this.f1063e = iM;
            return (iM & 240) >> 4;
        }

        @Override // B2.b.f
        public int b() {
            return -1;
        }

        @Override // B2.b.f
        public int c() {
            return this.f1060b;
        }
    }

    private static final class k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f1064a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f1065b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f1066c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f1067d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f1068e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f1069f;

        public k(int i10, long j10, int i11, int i12, int i13, int i14) {
            this.f1064a = i10;
            this.f1065b = j10;
            this.f1066c = i11;
            this.f1067d = i12;
            this.f1068e = i13;
            this.f1069f = i14;
        }
    }

    static final class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f1070a;

        public l(d dVar) {
            this.f1070a = dVar;
        }

        public boolean b() {
            d dVar = this.f1070a;
            return dVar != null && dVar.f1045a.f1049a && this.f1070a.f1045a.f1050b;
        }
    }

    private static u A(H h10, int i10, int i11, String str) {
        int i12;
        int i13;
        int i14 = i10 + 8;
        while (true) {
            byte[] bArr = null;
            if (i14 - i10 >= i11) {
                return null;
            }
            h10.b0(i14);
            int iV = h10.v();
            if (h10.v() == 1952804451) {
                int iQ = q(h10.v());
                h10.c0(1);
                if (iQ == 0) {
                    h10.c0(1);
                    i13 = 0;
                    i12 = 0;
                } else {
                    int iM = h10.M();
                    i12 = iM & 15;
                    i13 = (iM & 240) >> 4;
                }
                boolean z10 = h10.M() == 1;
                int iM2 = h10.M();
                byte[] bArr2 = new byte[16];
                h10.q(bArr2, 0, 16);
                if (z10 && iM2 == 0) {
                    int iM3 = h10.M();
                    bArr = new byte[iM3];
                    h10.q(bArr, 0, iM3);
                }
                return new u(z10, str, iM2, bArr2, i13, i12, bArr);
            }
            i14 += iV;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v101 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r15v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r22v10, types: [int[]] */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v2, types: [int] */
    /* JADX WARN: Type inference failed for: r23v3 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r8v10, types: [int] */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    public static w B(t tVar, H1.e.b bVar, B b10) throws J {
        f jVar;
        boolean z10;
        int iQ;
        int iQ2;
        int iQ3;
        boolean z11;
        int i10;
        int i11;
        int i12;
        int[] iArr;
        int i13;
        boolean z12;
        long[] jArr;
        int[] iArr2;
        long j10;
        long j11;
        int i14;
        long[] jArr2;
        int[] iArr3;
        int[] iArr4;
        int i15;
        boolean z13;
        int i16;
        t tVarA = tVar;
        H1.e.c cVarE = bVar.e(1937011578);
        if (cVarE != null) {
            jVar = new i(cVarE, tVarA.f1205g);
        } else {
            H1.e.c cVarE2 = bVar.e(1937013298);
            if (cVarE2 == null) {
                throw J.a("Track has no sample table size information", null);
            }
            jVar = new j(cVarE2);
        }
        int iC = jVar.c();
        if (iC == 0) {
            return new w(tVarA, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        if (tVarA.f1200b == 2) {
            long j12 = tVarA.f1204f;
            if (j12 > 0) {
                tVarA = tVarA.a(tVarA.f1205g.b().f0(iC / (j12 / 1000000.0f)).P());
            }
        }
        H1.e.c cVarE3 = bVar.e(1937007471);
        if (cVarE3 == null) {
            cVarE3 = (H1.e.c) AbstractC0879a.e(bVar.e(1668232756));
            z10 = true;
        } else {
            z10 = false;
        }
        H h10 = cVarE3.f6540b;
        H h11 = ((H1.e.c) AbstractC0879a.e(bVar.e(1937011555))).f6540b;
        H h12 = ((H1.e.c) AbstractC0879a.e(bVar.e(1937011827))).f6540b;
        H1.e.c cVarE4 = bVar.e(1937011571);
        H h13 = cVarE4 != null ? cVarE4.f6540b : null;
        H1.e.c cVarE5 = bVar.e(1668576371);
        H h14 = cVarE5 != null ? cVarE5.f6540b : null;
        C0018b c0018b = new C0018b(h11, h10, z10);
        h12.b0(12);
        int iQ4 = h12.Q() - 1;
        int iQ5 = h12.Q();
        int iQ6 = h12.Q();
        if (h14 != null) {
            h14.b0(12);
            iQ = h14.Q();
        } else {
            iQ = 0;
        }
        if (h13 != null) {
            h13.b0(12);
            iQ3 = h13.Q();
            if (iQ3 > 0) {
                iQ2 = h13.Q() - 1;
                z11 = false;
            } else {
                iQ2 = -1;
                z11 = false;
                h13 = null;
            }
        } else {
            iQ2 = -1;
            iQ3 = 0;
            z11 = false;
        }
        int iB = jVar.b();
        String str = tVarA.f1205g.f3357o;
        if ((iB == -1 || !(("audio/raw".equals(str) || "audio/g711-mlaw".equals(str) || "audio/g711-alaw".equals(str)) && iQ4 == 0 && iQ == 0 && iQ3 == 0)) ? z11 ? 1 : 0 : true) {
            int i17 = c0018b.f1032a;
            long[] jArr3 = new long[i17];
            int[] iArr5 = new int[i17];
            while (c0018b.a()) {
                int i18 = c0018b.f1033b;
                jArr3[i18] = c0018b.f1035d;
                iArr5[i18] = c0018b.f1034c;
            }
            B2.d.b bVarA = B2.d.a(iB, jArr3, iArr5, iQ6);
            long[] jArr4 = bVarA.f1075a;
            int[] iArr6 = bVarA.f1076b;
            int i19 = bVarA.f1077c;
            long[] jArr5 = bVarA.f1078d;
            int[] iArr7 = bVarA.f1079e;
            long j13 = bVarA.f1080f;
            j11 = bVarA.f1081g;
            j10 = j13;
            i10 = 1;
            jArr = jArr5;
            iArr2 = iArr7;
            i14 = i19;
            iArr3 = iArr6;
            jArr2 = jArr4;
        } else {
            long[] jArr6 = new long[iC];
            int[] iArr8 = new int[iC];
            long[] jArrCopyOf = new long[iC];
            i10 = 1;
            int[] iArrCopyOf = new int[iC];
            H h15 = h14;
            f fVar = jVar;
            int iV = iQ6;
            H h16 = h13;
            long j14 = 0;
            long j15 = 0;
            int i20 = iQ;
            int iQ7 = iQ2;
            int i21 = z11 ? 1 : 0;
            int iV2 = i21;
            int i22 = iV2 == true ? 1 : 0;
            int i23 = i22;
            int iQ8 = iQ5;
            long j16 = 0;
            int i24 = iQ4;
            int i25 = iQ3;
            int i26 = i23 == true ? 1 : 0;
            while (true) {
                if (i21 >= iC) {
                    boolean z14 = iC == true ? 1 : 0;
                    i11 = i24;
                    i12 = iQ8;
                    iArr = iArr8;
                    i13 = i22;
                    break;
                }
                long j17 = j15;
                int i27 = i22;
                boolean zA = true;
                while (i27 == 0) {
                    zA = c0018b.a();
                    if (!zA) {
                        break;
                    }
                    int i28 = i24;
                    long j18 = c0018b.f1035d;
                    i27 = c0018b.f1034c;
                    j17 = j18;
                    i24 = i28;
                    iQ8 = iQ8;
                    iC = iC == true ? 1 : 0;
                }
                int i29 = iC;
                i11 = i24;
                i12 = iQ8;
                if (!zA) {
                    AbstractC0899v.i("BoxParsers", "Unexpected end of chunk data");
                    long[] jArrCopyOf2 = Arrays.copyOf(jArr6, i21);
                    int[] iArrCopyOf2 = Arrays.copyOf(iArr8, i21);
                    jArrCopyOf = Arrays.copyOf(jArrCopyOf, i21);
                    iArrCopyOf = Arrays.copyOf(iArrCopyOf, i21);
                    jArr6 = jArrCopyOf2;
                    iArr = iArrCopyOf2;
                    iC = i21;
                    i13 = i27;
                    break;
                }
                if (h15 != null) {
                    int iQ9 = i23 == true ? 1 : 0;
                    while (iQ9 == 0 && i20 > 0) {
                        iQ9 = h15.Q();
                        iV2 = h15.v();
                        i20--;
                    }
                    i23 = iQ9 - 1;
                }
                jArr6[i21] = j17;
                int iA = fVar.a();
                iArr8[i21] = iA;
                j16 += (long) iA;
                if (iA > i26) {
                    i26 = iA;
                }
                jArrCopyOf[i21] = j14 + ((long) iV2);
                iArrCopyOf[i21] = h16 == null ? 1 : z11 ? 1 : 0;
                if (i21 == iQ7) {
                    iArrCopyOf[i21] = 1;
                    i25--;
                    if (i25 > 0) {
                        iQ7 = ((H) AbstractC0879a.e(h16)).Q() - 1;
                    }
                }
                j14 += (long) iV;
                iQ8 = i12 - 1;
                if (iQ8 != 0 || i11 <= 0) {
                    i24 = i11;
                } else {
                    i24 = i11 - 1;
                    iQ8 = h12.Q();
                    iV = h12.v();
                }
                long j19 = j17 + ((long) iArr8[i21]);
                i22 = i27 - 1;
                i21++;
                j15 = j19;
                iC = i29 == true ? 1 : 0;
            }
            long j20 = j14 + ((long) iV2);
            if (h15 == null) {
                z12 = true;
                break;
            }
            while (true) {
                if (i20 <= 0) {
                    z12 = true;
                    break;
                }
                if (h15.Q() != 0) {
                    z12 = z11 ? 1 : 0;
                    break;
                }
                h15.v();
                i20--;
            }
            if (i25 != 0 || i12 != 0 || i13 != 0 || i11 != 0 || i23 != 0 || !z12) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Inconsistent stbl box for track ");
                sb2.append(tVarA.f1199a);
                sb2.append(": remainingSynchronizationSamples ");
                sb2.append(i25);
                sb2.append(", remainingSamplesAtTimestampDelta ");
                sb2.append(i12);
                sb2.append(", remainingSamplesInChunk ");
                sb2.append(i13);
                sb2.append(", remainingTimestampDeltaChanges ");
                sb2.append(i11);
                sb2.append(", remainingSamplesAtTimestampOffset ");
                sb2.append(i23 == true ? 1 : 0 ? 1 : 0);
                sb2.append(!z12 ? ", ctts invalid" : "");
                AbstractC0899v.i("BoxParsers", sb2.toString());
            }
            jArr = jArrCopyOf;
            iArr2 = iArrCopyOf;
            j10 = j20;
            j11 = j16;
            i14 = i26 == true ? 1 : 0;
            jArr2 = jArr6;
            iArr3 = iArr;
        }
        long j21 = tVarA.f1204f;
        if (j21 > 0) {
            long jO1 = Y.o1(j11 * 8, 1000000L, j21, RoundingMode.HALF_DOWN);
            if (jO1 > 0 && jO1 < 2147483647L) {
                tVarA = tVarA.a(tVarA.f1205g.b().S((int) jO1).P());
            }
        }
        t tVarA2 = tVarA;
        long jL1 = Y.l1(j10, 1000000L, tVarA2.f1201c);
        long[] jArr7 = tVarA2.f1207i;
        if (jArr7 == null) {
            Y.n1(jArr, 1000000L, tVarA2.f1201c);
            return new w(tVarA2, jArr2, iArr3, i14 == true ? 1 : 0, jArr, iArr2, jL1);
        }
        int[] iArr9 = iArr2;
        int i30 = i10;
        if (jArr7.length == i30 && tVarA2.f1200b == i30 && jArr.length >= 2) {
            long j22 = ((long[]) AbstractC0879a.e(tVarA2.f1208j))[z11 ? 1 : 0];
            long jL2 = j22 + Y.l1(tVarA2.f1207i[z11 ? 1 : 0], tVarA2.f1201c, tVarA2.f1202d);
            if (b(jArr, j10, j22, jL2)) {
                long jL3 = Y.l1(j22 - jArr[z11 ? 1 : 0], tVarA2.f1205g.f3333H, tVarA2.f1201c);
                long jL4 = Y.l1(j10 - jL2, tVarA2.f1205g.f3333H, tVarA2.f1201c);
                if ((jL3 != 0 || jL4 != 0) && jL3 <= 2147483647L && jL4 <= 2147483647L) {
                    b10.f36827a = (int) jL3;
                    b10.f36828b = (int) jL4;
                    Y.n1(jArr, 1000000L, tVarA2.f1201c);
                    return new w(tVarA2, jArr2, iArr3, i14 == true ? 1 : 0, jArr, iArr9, Y.l1(tVarA2.f1207i[z11 ? 1 : 0], 1000000L, tVarA2.f1202d));
                }
            }
        }
        long[] jArr8 = tVarA2.f1207i;
        if (jArr8.length == 1 && jArr8[z11 ? 1 : 0] == 0) {
            long j23 = ((long[]) AbstractC0879a.e(tVarA2.f1208j))[z11 ? 1 : 0];
            for (int i31 = z11 ? 1 : 0; i31 < jArr.length; i31++) {
                jArr[i31] = Y.l1(jArr[i31] - j23, 1000000L, tVarA2.f1201c);
            }
            return new w(tVarA2, jArr2, iArr3, i14 == true ? 1 : 0, jArr, iArr9, Y.l1(j10 - j23, 1000000L, tVarA2.f1201c));
        }
        boolean z15 = tVarA2.f1200b == 1 ? true : z11 ? 1 : 0;
        int[] iArr10 = new int[jArr8.length];
        int[] iArr11 = new int[jArr8.length];
        long[] jArr9 = (long[]) AbstractC0879a.e(tVarA2.f1208j);
        int i32 = z11 ? 1 : 0;
        int i33 = i32;
        int i34 = i33 == true ? 1 : 0;
        int i35 = i34;
        while (true) {
            long[] jArr10 = tVarA2.f1207i;
            iArr4 = iArr11;
            if (i32 >= jArr10.length) {
                break;
            }
            int i36 = i32;
            int i37 = i33;
            long j24 = jArr9[i36 == true ? 1 : 0];
            if (j24 != -1) {
                long jL5 = Y.l1(jArr10[i36 == true ? 1 : 0], tVarA2.f1201c, tVarA2.f1202d);
                i15 = i36 == true ? 1 : 0;
                iArr10[i15 == true ? 1 : 0] = Y.k(jArr, j24, true, true);
                long j25 = j24 + jL5;
                z13 = z11;
                iArr4[i15 == true ? 1 : 0] = Y.g(jArr, j25, z15, z13);
                int i38 = iArr10[i15 == true ? 1 : 0];
                while (true) {
                    i16 = iArr10[i15 == true ? 1 : 0];
                    if (i16 < 0 || (iArr9[i16] & 1) != 0) {
                        break;
                    }
                    iArr10[i15 == true ? 1 : 0] = i16 - 1;
                }
                if (i16 < 0) {
                    iArr10[i15 == true ? 1 : 0] = i38;
                    while (true) {
                        int i39 = iArr10[i15 == true ? 1 : 0];
                        if (i39 >= iArr4[i15 == true ? 1 : 0] || (iArr9[i39] & 1) != 0) {
                            break;
                        }
                        iArr10[i15 == true ? 1 : 0] = i39 + 1;
                    }
                }
                if (tVarA2.f1200b == 2 && iArr10[i15 == true ? 1 : 0] != iArr4[i15 == true ? 1 : 0]) {
                    while (true) {
                        int i40 = iArr4[i15 == true ? 1 : 0];
                        if (i40 >= jArr.length - 1 || jArr[i40 + 1] > j25) {
                            break;
                        }
                        iArr4[i15 == true ? 1 : 0] = i40 + 1;
                    }
                }
                int i41 = iArr4[i15 == true ? 1 : 0];
                int i42 = iArr10[i15 == true ? 1 : 0];
                i34 += i41 - i42;
                i33 = (i37 == true ? 1 : 0) | (i35 != i42 ? 1 : z13 ? 1 : 0);
                i35 = i41;
            } else {
                i15 = i36 == true ? 1 : 0;
                z13 = z11;
                i33 = i37 == true ? 1 : 0;
            }
            i32 = i15 + 1;
            z11 = z13;
            iArr3 = iArr3;
            iArr11 = iArr4;
            i14 = i14;
        }
        ?? r15 = iArr3;
        int i43 = i14;
        boolean z16 = z11;
        boolean z17 = (i33 == true ? 1 : 0) | (i34 != iC ? true : z16);
        long[] jArr11 = z17 != 0 ? new long[i34] : jArr2;
        ?? r10 = z17 != 0 ? new int[i34] : r15;
        boolean z18 = z17 != 0 ? z16 : i43 == true ? 1 : 0;
        int[] iArr12 = z17 != 0 ? new int[i34] : iArr9;
        long[] jArr12 = new long[i34];
        ?? r23 = z18;
        boolean z19 = z16;
        int i44 = z19 ? 1 : 0;
        long j26 = 0;
        boolean z20 = z17;
        boolean z21 = z19;
        for (?? r11 = z16; r11 < tVarA2.f1207i.length; r11++) {
            long j27 = tVarA2.f1208j[r11];
            int i45 = iArr10[r11];
            int i46 = iArr4[r11];
            boolean z22 = z20;
            if (z20 != 0) {
                int i47 = i46 - i45;
                System.arraycopy(jArr2, i45, jArr11, i44, i47);
                System.arraycopy(r15, i45, r10, i44, i47);
                System.arraycopy(iArr9, i45, iArr12, i44, i47);
            }
            ?? r12 = r23;
            boolean z23 = z21;
            while (i45 < i46) {
                long[] jArr13 = jArr11;
                int[] iArr13 = iArr10;
                long jL6 = Y.l1(j26, 1000000L, tVarA2.f1202d);
                long jL7 = Y.l1(jArr[i45] - j27, 1000000L, tVarA2.f1201c);
                boolean z24 = z23;
                if (jL7 < 0) {
                    z24 = true;
                }
                jArr12[i44] = jL6 + jL7;
                if (z22 != 0 && r10[i44] > r12) {
                    r12 = r15[i45];
                }
                i44++;
                i45++;
                iArr10 = iArr13;
                jArr11 = jArr13;
                r12 = r12;
                z23 = z24;
            }
            j26 += tVarA2.f1207i[r11];
            r23 = r12;
            jArr11 = jArr11;
            z20 = z22;
            z21 = z23;
        }
        long[] jArr14 = jArr11;
        long jL8 = Y.l1(j26, 1000000L, tVarA2.f1202d);
        if (z21) {
            tVarA2 = tVarA2.a(tVarA2.f1205g.b().g0(true).P());
        }
        return new w(tVarA2, jArr14, r10, r23, jArr12, iArr12, jL8);
    }

    private static d C(H h10, int i10, int i11) throws J {
        h10.b0(i10 + 8);
        int iG = h10.g();
        while (iG - i10 < i11) {
            h10.b0(iG);
            int iV = h10.v();
            AbstractC2474s.a(iV > 0, "childAtomSize must be positive");
            if (h10.v() == 1937011305) {
                h10.c0(4);
                int iM = h10.M();
                return new d(new g((iM & 1) == 1, (iM & 2) == 2, (iM & 8) == 8));
            }
            iG += iV;
        }
        return null;
    }

    private static h D(H h10, k kVar, String str, C0734p c0734p, boolean z10) throws J {
        h10.b0(12);
        int iV = h10.v();
        h hVar = new h(iV);
        for (int i10 = 0; i10 < iV; i10++) {
            int iG = h10.g();
            int iV2 = h10.v();
            AbstractC2474s.a(iV2 > 0, "childAtomSize must be positive");
            int iV3 = h10.v();
            if (iV3 == 1635148593 || iV3 == 1635148595 || iV3 == 1701733238 || iV3 == 1831958048 || iV3 == 1836070006 || iV3 == 1752589105 || iV3 == 1751479857 || iV3 == 1932670515 || iV3 == 1211250227 || iV3 == 1748121139 || iV3 == 1987063864 || iV3 == 1987063865 || iV3 == 1635135537 || iV3 == 1685479798 || iV3 == 1685479729 || iV3 == 1685481573 || iV3 == 1685481521 || iV3 == 1634760241) {
                L(h10, iV3, iG, iV2, kVar.f1064a, str, kVar.f1067d, c0734p, hVar, i10);
            } else if (iV3 == 1836069985 || iV3 == 1701733217 || iV3 == 1633889587 || iV3 == 1700998451 || iV3 == 1633889588 || iV3 == 1835823201 || iV3 == 1685353315 || iV3 == 1685353317 || iV3 == 1685353320 || iV3 == 1685353324 || iV3 == 1685353336 || iV3 == 1935764850 || iV3 == 1935767394 || iV3 == 1819304813 || iV3 == 1936684916 || iV3 == 1953984371 || iV3 == 778924082 || iV3 == 778924083 || iV3 == 1835557169 || iV3 == 1835560241 || iV3 == 1634492771 || iV3 == 1634492791 || iV3 == 1970037111 || iV3 == 1332770163 || iV3 == 1716281667 || iV3 == 1767992678 || iV3 == 1768973165 || iV3 == 1718641517) {
                i(h10, iV3, iG, iV2, kVar.f1064a, str, z10, c0734p, hVar, i10);
            } else if (iV3 == 1414810956 || iV3 == 1954034535 || iV3 == 2004251764 || iV3 == 1937010800 || iV3 == 1664495672 || iV3 == 1836070003) {
                h hVar2 = hVar;
                E(h10, iV3, iG, iV2, kVar, str, hVar2);
                hVar = hVar2;
            } else if (iV3 == 1835365492) {
                v(h10, iV3, iG, kVar.f1064a, hVar);
            } else if (iV3 == 1667329389) {
                hVar.f1053b = new C0739v.b().i0(kVar.f1064a).y0("application/x-camera-motion").P();
            }
            h10.b0(iG + iV2);
        }
        return hVar;
    }

    private static void E(H h10, int i10, int i11, int i12, k kVar, String str, h hVar) {
        h10.b0(i11 + 16);
        String str2 = "application/ttml+xml";
        AbstractC1937u abstractC1937uG = null;
        long j10 = Long.MAX_VALUE;
        if (i10 != 1414810956) {
            if (i10 == 1954034535) {
                int i13 = i12 - 16;
                byte[] bArr = new byte[i13];
                h10.q(bArr, 0, i13);
                abstractC1937uG = AbstractC1937u.G(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i10 == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i10 == 1937010800) {
                j10 = 0;
            } else if (i10 == 1664495672) {
                hVar.f1055d = 1;
                str2 = "application/x-mp4-cea-608";
            } else {
                if (i10 != 1836070003) {
                    throw new IllegalStateException();
                }
                int iG = h10.g();
                h10.c0(4);
                if (h10.v() == 1702061171) {
                    c cVarN = n(h10, iG);
                    if (cVarN.f1042b == null || cVarN.f1042b.length != 64) {
                        return;
                    }
                    abstractC1937uG = AbstractC1937u.G(Y.y0(d(cVarN.f1042b, kVar.f1068e, kVar.f1069f)));
                    str2 = "application/vobsub";
                } else {
                    str2 = null;
                }
            }
        }
        if (str2 != null) {
            hVar.f1053b = new C0739v.b().i0(kVar.f1064a).y0(str2).n0(str).C0(j10).k0(abstractC1937uG).P();
        }
    }

    private static k F(H h10) {
        long j10;
        h10.b0(8);
        int iQ = q(h10.v());
        h10.c0(iQ == 0 ? 8 : 16);
        int iV = h10.v();
        h10.c0(4);
        int iG = h10.g();
        int i10 = iQ == 0 ? 4 : 8;
        int i11 = 0;
        while (true) {
            j10 = -9223372036854775807L;
            if (i11 >= i10) {
                h10.c0(i10);
                break;
            }
            if (h10.f()[iG + i11] != -1) {
                long jO = iQ == 0 ? h10.O() : h10.T();
                if (jO == 0) {
                    break;
                }
                j10 = jO;
                break;
            }
            i11++;
        }
        h10.c0(10);
        int i12 = 0;
        long j11 = j10;
        int iU = h10.U();
        h10.c0(4);
        int iV2 = h10.v();
        int iV3 = h10.v();
        h10.c0(4);
        int iV4 = h10.v();
        int iV5 = h10.v();
        if (iV2 == 0 && iV3 == 65536 && ((iV4 == -65536 || iV4 == 65536) && iV5 == 0)) {
            i12 = 90;
        } else if (iV2 == 0 && iV3 == -65536 && ((iV4 == 65536 || iV4 == -65536) && iV5 == 0)) {
            i12 = 270;
        } else if ((iV2 == -65536 || iV2 == 65536) && iV3 == 0 && iV4 == 0 && iV5 == -65536) {
            i12 = 180;
        }
        int i13 = i12;
        h10.c0(16);
        short sI = h10.I();
        h10.c0(2);
        return new k(iV, j11, iU, i13, sI, h10.I());
    }

    public static t G(H1.e.b bVar, H1.e.c cVar, long j10, C0734p c0734p, boolean z10, boolean z11) throws J {
        long[] jArr;
        long[] jArr2;
        C0739v c0739vP;
        H1.e.b bVarD;
        Pair pairM;
        H1.e.b bVar2 = (H1.e.b) AbstractC0879a.e(bVar.d(1835297121));
        int iF = f(r(((H1.e.c) AbstractC0879a.e(bVar2.e(1751411826))).f6540b));
        if (iF == -1) {
            return null;
        }
        k kVarF = F(((H1.e.c) AbstractC0879a.e(bVar.e(1953196132))).f6540b);
        long j11 = j10 == -9223372036854775807L ? kVarF.f1065b : j10;
        long j12 = w(cVar.f6540b).f6545c;
        long jL1 = j11 != -9223372036854775807L ? Y.l1(j11, 1000000L, j12) : -9223372036854775807L;
        H1.e.b bVar3 = (H1.e.b) AbstractC0879a.e(((H1.e.b) AbstractC0879a.e(bVar2.d(1835626086))).d(1937007212));
        e eVarT = t(((H1.e.c) AbstractC0879a.e(bVar2.e(1835296868))).f6540b);
        H1.e.c cVarE = bVar3.e(1937011556);
        if (cVarE == null) {
            throw J.a("Malformed sample table (stbl) missing sample description (stsd)", null);
        }
        h hVarD = D(cVarE.f6540b, kVarF, eVarT.f1048c, c0734p, z11);
        if (z10 || (bVarD = bVar.d(1701082227)) == null || (pairM = m(bVarD)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairM.first;
            jArr2 = (long[]) pairM.second;
            jArr = jArr3;
        }
        if (hVarD.f1053b == null) {
            return null;
        }
        if (kVarF.f1066c != 0) {
            H1.d dVar = new H1.d(kVarF.f1066c);
            C0739v.b bVarB = hVarD.f1053b.b();
            D1.H h10 = hVarD.f1053b.f3354l;
            c0739vP = bVarB.r0(h10 != null ? h10.a(dVar) : new D1.H(dVar)).P();
        } else {
            c0739vP = hVarD.f1053b;
        }
        return new t(kVarF.f1064a, iF, eVarT.f1046a, j12, jL1, eVarT.f1047b, c0739vP, hVarD.f1055d, hVarD.f1052a, hVarD.f1054c, jArr, jArr2);
    }

    public static List H(H1.e.b bVar, B b10, long j10, C0734p c0734p, boolean z10, boolean z11, p009a8.e eVar) {
        t tVar;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < bVar.f6539d.size(); i10++) {
            H1.e.b bVar2 = (H1.e.b) bVar.f6539d.get(i10);
            if (bVar2.f6536a == 1953653099 && (tVar = (t) eVar.apply(G(bVar2, (H1.e.c) AbstractC0879a.e(bVar.e(1836476516)), j10, c0734p, z10, z11))) != null) {
                arrayList.add(B(tVar, (H1.e.b) AbstractC0879a.e(((H1.e.b) AbstractC0879a.e(((H1.e.b) AbstractC0879a.e(bVar2.d(1835297121))).d(1835626086))).d(1937007212)), b10));
            }
        }
        return arrayList;
    }

    public static D1.H I(H1.e.c cVar) {
        H h10 = cVar.f6540b;
        h10.b0(8);
        D1.H h11 = new D1.H(new D1.H.a[0]);
        while (h10.a() >= 8) {
            int iG = h10.g();
            int iV = h10.v();
            int iV2 = h10.v();
            if (iV2 == 1835365473) {
                h10.b0(iG);
                h11 = h11.b(J(h10, iG + iV));
            } else if (iV2 == 1936553057) {
                h10.b0(iG);
                h11 = h11.b(r.b(h10, iG + iV));
            } else if (iV2 == -1451722374) {
                h11 = h11.b(M(h10));
            }
            h10.b0(iG + iV);
        }
        return h11;
    }

    private static D1.H J(H h10, int i10) {
        h10.c0(8);
        g(h10);
        while (h10.g() < i10) {
            int iG = h10.g();
            int iV = h10.v();
            if (h10.v() == 1768715124) {
                h10.b0(iG);
                return s(h10, iG + iV);
            }
            h10.b0(iG + iV);
        }
        return null;
    }

    static l K(H h10, int i10, int i11) throws J {
        h10.b0(i10 + 8);
        int iG = h10.g();
        d dVarC = null;
        while (iG - i10 < i11) {
            h10.b0(iG);
            int iV = h10.v();
            AbstractC2474s.a(iV > 0, "childAtomSize must be positive");
            if (h10.v() == 1702454643) {
                dVarC = C(h10, iG, iV);
            }
            iG += iV;
        }
        if (dVarC == null) {
            return null;
        }
        return new l(dVarC);
    }

    private static void L(H h10, int i10, int i11, int i12, int i13, String str, int i14, C0734p c0734p, h hVar, int i15) throws J {
        String str2;
        int i16;
        String str3;
        int iK;
        int i17;
        H1.h.k kVar;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22 = i11;
        int i23 = i12;
        C0734p c0734pC = c0734p;
        h hVar2 = hVar;
        h10.b0(i22 + 16);
        h10.c0(16);
        int iU = h10.U();
        int iU2 = h10.U();
        h10.c0(50);
        int iG = h10.g();
        int iIntValue = i10;
        if (iIntValue == 1701733238) {
            Pair pairZ = z(h10, i22, i23);
            if (pairZ != null) {
                iIntValue = ((Integer) pairZ.first).intValue();
                c0734pC = c0734pC == null ? null : c0734pC.c(((u) pairZ.second).f1212b);
                hVar2.f1052a[i15] = (u) pairZ.second;
            }
            h10.b0(iG);
        }
        String str4 = "video/3gpp";
        if (iIntValue == 1831958048) {
            str2 = "video/mpeg";
        } else {
            str2 = iIntValue == 1211250227 ? "video/3gpp" : null;
        }
        float fX = 1.0f;
        int i24 = 8;
        int i25 = 8;
        ByteBuffer byteBufferA = null;
        List listK = null;
        String str5 = null;
        byte[] bArrY = null;
        int i26 = -1;
        int i27 = -1;
        int i28 = -1;
        int i29 = -1;
        int i30 = -1;
        int i31 = -1;
        int i32 = -1;
        int iL = -1;
        a aVarK = null;
        c cVarN = null;
        H1.h.k kVar2 = null;
        boolean z10 = false;
        while (iG - i22 < i23) {
            h10.b0(iG);
            int iG2 = h10.g();
            int iV = h10.v();
            if (iV == 0 && h10.g() - i11 == i23) {
                break;
            }
            AbstractC2474s.a(iV > 0, "childAtomSize must be positive");
            int iV2 = h10.v();
            if (iV2 == 1635148611) {
                AbstractC2474s.a(str2 == null, null);
                h10.b0(iG2 + 8);
                C2460d c2460dB = C2460d.b(h10);
                List list = c2460dB.f36944a;
                hVar2.f1054c = c2460dB.f36945b;
                if (!z10) {
                    fX = c2460dB.f36954k;
                }
                String str6 = c2460dB.f36955l;
                int i33 = c2460dB.f36953j;
                int i34 = c2460dB.f36950g;
                int i35 = c2460dB.f36951h;
                listK = list;
                int i36 = c2460dB.f36952i;
                int i37 = c2460dB.f36948e;
                H1.h.k kVar3 = kVar2;
                c0734pC = c0734pC;
                kVar = kVar3;
                i25 = c2460dB.f36949f;
                i16 = iG;
                iIntValue = iIntValue;
                str3 = str4;
                iK = i34;
                i17 = i35;
                iL = i36;
                i24 = i37;
                str5 = str6;
                str2 = "video/avc";
                i27 = i33;
            } else {
                i16 = iG;
                if (iV2 == 1752589123) {
                    AbstractC2474s.a(str2 == null, null);
                    h10.b0(iG2 + 8);
                    C cA = C.a(h10);
                    List list2 = cA.f36829a;
                    hVar2.f1054c = cA.f36830b;
                    if (!z10) {
                        fX = cA.f36842n;
                    }
                    int i38 = cA.f36843o;
                    int i39 = cA.f36831c;
                    String str7 = cA.f36844p;
                    int i40 = cA.f36841m;
                    listK = list2;
                    if (i40 != -1) {
                        i26 = i40;
                    }
                    int i41 = cA.f36834f;
                    int i42 = cA.f36835g;
                    int i43 = cA.f36838j;
                    int i44 = cA.f36839k;
                    int i45 = cA.f36840l;
                    i30 = i42;
                    i24 = cA.f36836h;
                    i25 = cA.f36837i;
                    c0734pC = c0734pC;
                    iIntValue = iIntValue;
                    str3 = str4;
                    iK = i43;
                    i17 = i44;
                    iL = i45;
                    kVar = cA.f36845q;
                    i27 = i38;
                    i28 = i39;
                    i29 = i41;
                    str2 = "video/hevc";
                    str5 = str7;
                } else {
                    str3 = str4;
                    if (iV2 == 1818785347) {
                        AbstractC2474s.a("video/hevc".equals(str2), "lhvC must follow hvcC atom");
                        H1.h.k kVar4 = kVar2;
                        AbstractC2474s.a(kVar4 != null && kVar4.f6601b.size() >= 2, "must have at least two layers");
                        h10.b0(iG2 + 8);
                        C c10 = C.c(h10, (H1.h.k) AbstractC0879a.e(kVar4));
                        AbstractC2474s.a(hVar2.f1054c == c10.f36830b, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                        int i46 = c10.f36838j;
                        int i47 = i31;
                        if (i46 != -1) {
                            AbstractC2474s.a(i47 == i46, "colorSpace must be the same for both views");
                        }
                        int i48 = c10.f36839k;
                        int i49 = i32;
                        if (i48 != -1) {
                            AbstractC2474s.a(i49 == i48, "colorRange must be the same for both views");
                        }
                        int i50 = c10.f36840l;
                        if (i50 != -1) {
                            int i51 = iL;
                            i21 = i51;
                            AbstractC2474s.a(i51 == i50, "colorTransfer must be the same for both views");
                        } else {
                            i21 = iL;
                        }
                        AbstractC2474s.a(i24 == c10.f36836h, "bitdepthLuma must be the same for both views");
                        AbstractC2474s.a(i25 == c10.f36837i, "bitdepthChroma must be the same for both views");
                        List listK2 = listK;
                        if (listK2 != null) {
                            listK2 = AbstractC1937u.s().j(listK2).j(c10.f36829a).k();
                        } else {
                            AbstractC2474s.a(false, "initializationData must be already set from hvcC atom");
                        }
                        str2 = "video/mv-hevc";
                        i17 = i49;
                        iK = i47;
                        iL = i21;
                        str5 = c10.f36844p;
                        kVar = kVar4;
                        listK = listK2;
                    } else {
                        List listK3 = listK;
                        iK = i31;
                        i17 = i32;
                        int i52 = iL;
                        H1.h.k kVar5 = kVar2;
                        if (iV2 == 1986361461) {
                            l lVarK = K(h10, iG2, iV);
                            if (lVarK == null || lVarK.f1070a == null) {
                                i20 = i26;
                                i26 = i20;
                            } else if (kVar5 == null || kVar5.f6601b.size() < 2) {
                                i20 = i26;
                                if (i20 == -1) {
                                    i26 = lVarK.f1070a.f1045a.f1051c ? 5 : 4;
                                } else {
                                    i26 = i20;
                                }
                            } else {
                                AbstractC2474s.a(lVarK.b(), "both eye views must be marked as available");
                                AbstractC2474s.a(!lVarK.f1070a.f1045a.f1051c, "for MV-HEVC, eye_views_reversed must be set to false");
                                i20 = i26;
                                i26 = i20;
                            }
                            listK = listK3;
                            iL = i52;
                            kVar = kVar5;
                        } else {
                            int i53 = i26;
                            kVar = kVar5;
                            if (iV2 == 1685480259 || iV2 == 1685485123 || iV2 == 1685485379) {
                                c0734pC = c0734pC;
                                iIntValue = iIntValue;
                                i18 = i53;
                                i25 = i25;
                                float f10 = fX;
                                int i54 = i24;
                                i19 = i52;
                                int i55 = iV - 8;
                                byte[] bArr = new byte[i55];
                                h10.q(bArr, 0, i55);
                                if (listK3 != null) {
                                    listK = AbstractC1937u.s().j(listK3).a(bArr).k();
                                } else {
                                    AbstractC2474s.a(false, "initializationData must already be set from hvcC or avcC atom");
                                    listK = listK3;
                                }
                                h10.b0(iG2 + 8);
                                H1.a aVarA = H1.a.a(h10);
                                if (aVarA != null) {
                                    str2 = "video/dolby-vision";
                                    str5 = aVarA.f6530c;
                                }
                                iK = iK;
                                i24 = i54;
                                fX = f10;
                            } else if (iV2 == 1987076931) {
                                AbstractC2474s.a(str2 == null, null);
                                String str8 = iIntValue == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                h10.b0(iG2 + 12);
                                byte bM = (byte) h10.M();
                                byte bM2 = (byte) h10.M();
                                int iM = h10.M();
                                i24 = iM >> 4;
                                iIntValue = iIntValue;
                                byte b10 = (byte) ((iM >> 1) & 7);
                                if (str8.equals("video/x-vnd.on2.vp9")) {
                                    listK3 = AbstractC0888j.k(bM, bM2, (byte) i24, b10);
                                }
                                boolean z11 = (iM & 1) != 0;
                                int iM2 = h10.M();
                                int iM3 = h10.M();
                                int iK2 = C0729k.k(iM2);
                                int i56 = z11 ? 1 : 2;
                                iL = C0729k.l(iM3);
                                str2 = str8;
                                c0734pC = c0734pC;
                                i17 = i56;
                                kVar = kVar;
                                iK = iK2;
                                listK = listK3;
                                i26 = i53;
                                i25 = i24;
                            } else {
                                iIntValue = iIntValue;
                                if (iV2 == 1635135811) {
                                    int i57 = iV - 8;
                                    byte[] bArr2 = new byte[i57];
                                    h10.q(bArr2, 0, i57);
                                    listK = AbstractC1937u.G(bArr2);
                                    h10.b0(iG2 + 8);
                                    C0729k c0729kJ = j(h10);
                                    int i58 = c0729kJ.f3253e;
                                    int i59 = c0729kJ.f3254f;
                                    int i60 = c0729kJ.f3249a;
                                    int i61 = c0729kJ.f3250b;
                                    iL = c0729kJ.f3251c;
                                    i24 = i58;
                                    i25 = i59;
                                    iK = i60;
                                    i17 = i61;
                                    str2 = "video/av01";
                                } else if (iV2 == 1668050025) {
                                    if (byteBufferA == null) {
                                        byteBufferA = a();
                                    }
                                    ByteBuffer byteBuffer = byteBufferA;
                                    byteBuffer.position(21);
                                    byteBuffer.putShort(h10.I());
                                    byteBuffer.putShort(h10.I());
                                    byteBufferA = byteBuffer;
                                    listK = listK3;
                                    i25 = i25;
                                    iL = i52;
                                } else if (iV2 == 1835295606) {
                                    if (byteBufferA == null) {
                                        byteBufferA = a();
                                    }
                                    ByteBuffer byteBuffer2 = byteBufferA;
                                    short sI = h10.I();
                                    short sI2 = h10.I();
                                    short sI3 = h10.I();
                                    short sI4 = h10.I();
                                    i25 = i25;
                                    short sI5 = h10.I();
                                    int i62 = i24;
                                    short sI6 = h10.I();
                                    c0734pC = c0734pC;
                                    short sI7 = h10.I();
                                    short sI8 = h10.I();
                                    long jO = h10.O();
                                    long jO2 = h10.O();
                                    byteBuffer2.position(1);
                                    byteBuffer2.putShort(sI5);
                                    byteBuffer2.putShort(sI6);
                                    byteBuffer2.putShort(sI);
                                    byteBuffer2.putShort(sI2);
                                    byteBuffer2.putShort(sI3);
                                    byteBuffer2.putShort(sI4);
                                    byteBuffer2.putShort(sI7);
                                    byteBuffer2.putShort(sI8);
                                    byteBuffer2.putShort((short) (jO / 10000));
                                    byteBuffer2.putShort((short) (jO2 / 10000));
                                    byteBufferA = byteBuffer2;
                                    listK = listK3;
                                    kVar = kVar;
                                    i24 = i62;
                                    iL = i52;
                                    i26 = i53;
                                    fX = fX;
                                } else {
                                    c0734pC = c0734pC;
                                    i18 = i53;
                                    i25 = i25;
                                    float f11 = fX;
                                    i24 = i24;
                                    if (iV2 == 1681012275) {
                                        AbstractC2474s.a(str2 == null, null);
                                        listK = listK3;
                                        str2 = str3;
                                    } else if (iV2 == 1702061171) {
                                        AbstractC2474s.a(str2 == null, null);
                                        cVarN = n(h10, iG2);
                                        String str9 = cVarN.f1041a;
                                        byte[] bArr3 = cVarN.f1042b;
                                        listK = bArr3 != null ? AbstractC1937u.G(bArr3) : listK3;
                                        str2 = str9;
                                    } else {
                                        if (iV2 == 1651798644) {
                                            aVarK = k(h10, iG2);
                                        } else if (iV2 == 1885434736) {
                                            fX = x(h10, iG2);
                                            listK = listK3;
                                            kVar = kVar;
                                            i24 = i24;
                                            iL = i52;
                                            i26 = i18;
                                            z10 = true;
                                        } else if (iV2 == 1937126244) {
                                            bArrY = y(h10, iG2, iV);
                                        } else if (iV2 == 1936995172) {
                                            int iM4 = h10.M();
                                            h10.c0(3);
                                            if (iM4 == 0) {
                                                int iM5 = h10.M();
                                                if (iM5 == 0) {
                                                    i18 = 0;
                                                } else if (iM5 == 1) {
                                                    i18 = 1;
                                                } else if (iM5 == 2) {
                                                    i18 = 2;
                                                } else if (iM5 == 3) {
                                                    i18 = 3;
                                                }
                                            }
                                        } else if (iV2 == 1634760259) {
                                            int i63 = iV - 12;
                                            byte[] bArr4 = new byte[i63];
                                            h10.b0(iG2 + 12);
                                            h10.q(bArr4, 0, i63);
                                            listK = AbstractC1937u.G(bArr4);
                                            C0729k c0729kH = h(new H(bArr4));
                                            int i64 = c0729kH.f3253e;
                                            int i65 = c0729kH.f3254f;
                                            int i66 = c0729kH.f3249a;
                                            int i67 = c0729kH.f3250b;
                                            iL = c0729kH.f3251c;
                                            i24 = i64;
                                            i25 = i65;
                                            iK = i66;
                                            i17 = i67;
                                            str2 = "video/apv";
                                            kVar = kVar;
                                            i26 = i18;
                                            fX = f11;
                                        } else {
                                            if (iV2 == 1668246642) {
                                                i19 = i52;
                                                if (iK == -1 && i19 == -1) {
                                                    int iV3 = h10.v();
                                                    if (iV3 == 1852009592 || iV3 == 1852009571) {
                                                        int iU3 = h10.U();
                                                        int iU4 = h10.U();
                                                        h10.c0(2);
                                                        boolean z12 = iV == 19 && (h10.M() & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0;
                                                        iK = C0729k.k(iU3);
                                                        listK = listK3;
                                                        i17 = z12 ? 1 : 2;
                                                        kVar = kVar;
                                                        i24 = i24;
                                                        i26 = i18;
                                                        fX = f11;
                                                        iL = C0729k.l(iU4);
                                                    } else {
                                                        AbstractC0899v.i("BoxParsers", "Unsupported color type: " + H1.e.a(iV3));
                                                    }
                                                }
                                            } else {
                                                i19 = i52;
                                            }
                                            listK = listK3;
                                            iK = iK;
                                            i24 = i24;
                                            fX = f11;
                                        }
                                        listK = listK3;
                                    }
                                    iL = i52;
                                    i26 = i18;
                                    fX = f11;
                                }
                                i26 = i53;
                            }
                            iL = i19;
                            kVar = kVar;
                            i26 = i18;
                        }
                    }
                }
            }
            iG = i16 + iV;
            C0734p c0734p2 = c0734pC;
            kVar2 = kVar;
            c0734pC = c0734p2;
            i22 = i11;
            i23 = i12;
            hVar2 = hVar;
            i25 = i25;
            iIntValue = iIntValue;
            str4 = str3;
            i31 = iK;
            i32 = i17;
        }
        C0734p c0734p3 = c0734pC;
        float f12 = fX;
        List list3 = listK;
        int i68 = i26;
        int i69 = i31;
        int i70 = i32;
        int i71 = iL;
        int i72 = i25;
        int i73 = i24;
        if (str2 == null) {
            return;
        }
        C0739v.b bVarV = new C0739v.b().i0(i13).y0(str2).U(str5).F0(iU).h0(iU2).b0(i29).a0(i30).u0(f12).x0(i14).v0(bArrY).B0(i68).k0(list3).p0(i27).q0(i28).c0(c0734p3).n0(str).V(new C0729k.b().d(i69).c(i70).e(i71).f(byteBufferA != null ? byteBufferA.array() : null).g(i73).b(i72).a());
        if (aVarK != null) {
            bVarV.S(p066e8.f.n(aVarK.f1030a)).t0(p066e8.f.n(aVarK.f1031b));
        } else if (cVarN != null) {
            bVarV.S(p066e8.f.n(cVarN.f1043c)).t0(p066e8.f.n(cVarN.f1044d));
        }
        hVar.f1053b = bVarV.P();
    }

    private static D1.H M(H h10) {
        short sI = h10.I();
        h10.c0(2);
        String strJ = h10.J(sI);
        int iMax = Math.max(strJ.lastIndexOf(43), strJ.lastIndexOf(45));
        try {
            return new D1.H(new H1.f(Float.parseFloat(strJ.substring(0, iMax)), Float.parseFloat(strJ.substring(iMax, strJ.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    private static int N(int i10) {
        int i11 = (i10 >> 16) & 255;
        int i12 = ((i10 >> 8) & 255) - 128;
        int i13 = (i10 & 255) - 128;
        return Y.r(i11 + ((i13 * 17790) / 10000), 0, 255) | (Y.r(((i12 * 14075) / 10000) + i11, 0, 255) << 16) | (Y.r((i11 - ((i13 * 3455) / 10000)) - ((i12 * 7169) / 10000), 0, 255) << 8);
    }

    private static ByteBuffer a() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static boolean b(long[] jArr, long j10, long j11, long j12) {
        int length = jArr.length - 1;
        return jArr[0] <= j11 && j11 < jArr[Y.r(4, 0, length)] && jArr[Y.r(jArr.length - 4, 0, length)] < j12 && j12 <= j10;
    }

    private static int c(H h10, int i10, int i11, int i12) throws J {
        int iG = h10.g();
        AbstractC2474s.a(iG >= i11, null);
        while (iG - i11 < i12) {
            h10.b0(iG);
            int iV = h10.v();
            AbstractC2474s.a(iV > 0, "childAtomSize must be positive");
            if (h10.v() == i10) {
                return iG;
            }
            iG += iV;
        }
        return -1;
    }

    private static String d(byte[] bArr, int i10, int i11) {
        AbstractC0879a.g(bArr.length == 64);
        ArrayList arrayList = new ArrayList(16);
        for (int i12 = 0; i12 < bArr.length - 3; i12 += 4) {
            arrayList.add(String.format("%06x", Integer.valueOf(N(p066e8.f.i(bArr[i12], bArr[i12 + 1], bArr[i12 + 2], bArr[i12 + 3])))));
        }
        return "size: " + i10 + "x" + i11 + "\npalette: " + p009a8.f.g(", ").d(arrayList) + "\n";
    }

    private static String e(int i10) {
        char[] cArr = {(char) (((i10 >> 10) & 31) + 96), (char) (((i10 >> 5) & 31) + 96), (char) ((i10 & 31) + 96)};
        for (int i11 = 0; i11 < 3; i11++) {
            char c10 = cArr[i11];
            if (c10 < 'a' || c10 > 'z') {
                return null;
            }
        }
        return new String(cArr);
    }

    private static int f(int i10) {
        if (i10 == 1936684398) {
            return 1;
        }
        if (i10 == 1986618469) {
            return 2;
        }
        if (i10 == 1952807028 || i10 == 1935832172 || i10 == 1937072756 || i10 == 1668047728 || i10 == 1937072752) {
            return 3;
        }
        return i10 == 1835365473 ? 5 : -1;
    }

    public static void g(H h10) {
        int iG = h10.g();
        h10.c0(4);
        if (h10.v() != 1751411826) {
            iG += 4;
        }
        h10.b0(iG);
    }

    private static C0729k h(H h10) {
        C0729k.b bVar = new C0729k.b();
        G g10 = new G(h10.f());
        g10.p(h10.g() * 8);
        g10.s(1);
        int iH = g10.h(8);
        for (int i10 = 0; i10 < iH; i10++) {
            g10.s(1);
            int iH2 = g10.h(8);
            for (int i11 = 0; i11 < iH2; i11++) {
                g10.r(6);
                boolean zG = g10.g();
                g10.q();
                g10.s(11);
                g10.r(4);
                int iH3 = g10.h(4) + 8;
                bVar.g(iH3);
                bVar.b(iH3);
                g10.s(1);
                if (zG) {
                    int iH4 = g10.h(8);
                    int iH5 = g10.h(8);
                    g10.s(1);
                    bVar.d(C0729k.k(iH4)).c(g10.g() ? 1 : 2).e(C0729k.l(iH5));
                }
            }
        }
        return bVar.a();
    }

    /* JADX WARN: Failed to calculate best type for var: r0v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v2 ??, new type: D1.v$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v3 ??, new type: D1.v$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v4 ??, new type: D1.v$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v5 ??, new type: D1.v$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v6 ??, new type: D1.v$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v7 ??, new type: D1.v$b
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v51 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v51 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v27 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v29 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v29 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r3v31 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v31 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v2 ??, new type: byte
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    private static void i(G1.H r26, int r27, int r28, int r29, int r30, java.lang.String r31, boolean r32, D1.C0734p r33, B2.b.h r34, int r35) throws D1.J {
        /*
            Method dump skipped, instruction units count: 1296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.b.i(G1.H, int, int, int, int, java.lang.String, boolean, D1.p, B2.b$h, int):void");
    }

    private static C0729k j(H h10) {
        C0729k.b bVar = new C0729k.b();
        G g10 = new G(h10.f());
        g10.p(h10.g() * 8);
        g10.s(1);
        int iH = g10.h(3);
        g10.r(6);
        boolean zG = g10.g();
        boolean zG2 = g10.g();
        if (iH == 2 && zG) {
            bVar.g(zG2 ? 12 : 10);
            bVar.b(zG2 ? 12 : 10);
        } else if (iH <= 2) {
            bVar.g(zG ? 10 : 8);
            bVar.b(zG ? 10 : 8);
        }
        g10.r(13);
        g10.q();
        int iH2 = g10.h(4);
        if (iH2 != 1) {
            AbstractC0899v.g("BoxParsers", "Unsupported obu_type: " + iH2);
            return bVar.a();
        }
        if (g10.g()) {
            AbstractC0899v.g("BoxParsers", "Unsupported obu_extension_flag");
            return bVar.a();
        }
        boolean zG3 = g10.g();
        g10.q();
        if (zG3 && g10.h(8) > 127) {
            AbstractC0899v.g("BoxParsers", "Excessive obu_size");
            return bVar.a();
        }
        int iH3 = g10.h(3);
        g10.q();
        if (g10.g()) {
            AbstractC0899v.g("BoxParsers", "Unsupported reduced_still_picture_header");
            return bVar.a();
        }
        if (g10.g()) {
            AbstractC0899v.g("BoxParsers", "Unsupported timing_info_present_flag");
            return bVar.a();
        }
        if (g10.g()) {
            AbstractC0899v.g("BoxParsers", "Unsupported initial_display_delay_present_flag");
            return bVar.a();
        }
        int iH4 = g10.h(5);
        boolean z10 = false;
        for (int i10 = 0; i10 <= iH4; i10++) {
            g10.r(12);
            if (g10.h(5) > 7) {
                g10.q();
            }
        }
        int iH5 = g10.h(4);
        int iH6 = g10.h(4);
        g10.r(iH5 + 1);
        g10.r(iH6 + 1);
        if (g10.g()) {
            g10.r(7);
        }
        g10.r(7);
        boolean zG4 = g10.g();
        if (zG4) {
            g10.r(2);
        }
        if ((g10.g() ? 2 : g10.h(1)) > 0 && !g10.g()) {
            g10.r(1);
        }
        if (zG4) {
            g10.r(3);
        }
        g10.r(3);
        boolean zG5 = g10.g();
        if (iH3 == 2 && zG5) {
            g10.q();
        }
        if (iH3 != 1 && g10.g()) {
            z10 = true;
        }
        if (g10.g()) {
            int iH7 = g10.h(8);
            int iH8 = g10.h(8);
            bVar.d(C0729k.k(iH7)).c(((z10 || iH7 != 1 || iH8 != 13 || g10.h(8) != 0) ? g10.h(1) : 1) != 1 ? 2 : 1).e(C0729k.l(iH8));
        }
        return bVar.a();
    }

    private static a k(H h10, int i10) {
        h10.b0(i10 + 8);
        h10.c0(4);
        return new a(h10.O(), h10.O());
    }

    static Pair l(H h10, int i10, int i11) throws J {
        int i12 = i10 + 8;
        int i13 = -1;
        int i14 = 0;
        String strJ = null;
        Integer numValueOf = null;
        while (i12 - i10 < i11) {
            h10.b0(i12);
            int iV = h10.v();
            int iV2 = h10.v();
            if (iV2 == 1718775137) {
                numValueOf = Integer.valueOf(h10.v());
            } else if (iV2 == 1935894637) {
                h10.c0(4);
                strJ = h10.J(4);
            } else if (iV2 == 1935894633) {
                i13 = i12;
                i14 = iV;
            }
            i12 += iV;
        }
        if (!"cenc".equals(strJ) && !"cbc1".equals(strJ) && !"cens".equals(strJ) && !"cbcs".equals(strJ)) {
            return null;
        }
        AbstractC2474s.a(numValueOf != null, "frma atom is mandatory");
        AbstractC2474s.a(i13 != -1, "schi atom is mandatory");
        u uVarA = A(h10, i13, i14, strJ);
        AbstractC2474s.a(uVarA != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (u) Y.l(uVarA));
    }

    private static Pair m(H1.e.b bVar) {
        H1.e.c cVarE = bVar.e(1701606260);
        if (cVarE == null) {
            return null;
        }
        H h10 = cVarE.f6540b;
        h10.b0(8);
        int iQ = q(h10.v());
        int iQ2 = h10.Q();
        long[] jArr = new long[iQ2];
        long[] jArr2 = new long[iQ2];
        for (int i10 = 0; i10 < iQ2; i10++) {
            jArr[i10] = iQ == 1 ? h10.T() : h10.O();
            jArr2[i10] = iQ == 1 ? h10.F() : h10.v();
            if (h10.I() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            h10.c0(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static c n(H h10, int i10) {
        h10.b0(i10 + 12);
        h10.c0(1);
        o(h10);
        h10.c0(2);
        int iM = h10.M();
        if ((iM & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
            h10.c0(2);
        }
        if ((iM & 64) != 0) {
            h10.c0(h10.M());
        }
        if ((iM & 32) != 0) {
            h10.c0(2);
        }
        h10.c0(1);
        o(h10);
        String strH = I.h(h10.M());
        if ("audio/mpeg".equals(strH) || "audio/vnd.dts".equals(strH) || "audio/vnd.dts.hd".equals(strH)) {
            return new c(strH, null, -1L, -1L);
        }
        h10.c0(4);
        long jO = h10.O();
        long jO2 = h10.O();
        h10.c0(1);
        int iO = o(h10);
        long j10 = jO2;
        byte[] bArr = new byte[iO];
        h10.q(bArr, 0, iO);
        if (j10 <= 0) {
            j10 = -1;
        }
        return new c(strH, bArr, j10, jO > 0 ? jO : -1L);
    }

    private static int o(H h10) {
        int iM = h10.M();
        int i10 = iM & 127;
        while ((iM & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
            iM = h10.M();
            i10 = (i10 << 7) | (iM & 127);
        }
        return i10;
    }

    public static int p(int i10) {
        return i10 & 16777215;
    }

    public static int q(int i10) {
        return (i10 >> 24) & 255;
    }

    private static int r(H h10) {
        h10.b0(16);
        return h10.v();
    }

    private static D1.H s(H h10, int i10) {
        h10.c0(8);
        ArrayList arrayList = new ArrayList();
        while (h10.g() < i10) {
            D1.H.a aVarD = B2.j.d(h10);
            if (aVarD != null) {
                arrayList.add(aVarD);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new D1.H(arrayList);
    }

    private static e t(H h10) {
        long j10;
        h10.b0(8);
        int iQ = q(h10.v());
        h10.c0(iQ == 0 ? 8 : 16);
        long jO = h10.O();
        int iG = h10.g();
        int i10 = iQ == 0 ? 4 : 8;
        int i11 = 0;
        while (true) {
            j10 = -9223372036854775807L;
            if (i11 >= i10) {
                h10.c0(i10);
                break;
            }
            if (h10.f()[iG + i11] != -1) {
                long jO2 = iQ == 0 ? h10.O() : h10.T();
                if (jO2 == 0) {
                    break;
                }
                long jL1 = Y.l1(jO2, 1000000L, jO);
                jO = jO;
                j10 = jL1;
                break;
            }
            i11++;
        }
        return new e(jO, j10, e(h10.U()));
    }

    public static D1.H u(H1.e.b bVar) {
        H1.e.c cVarE = bVar.e(1751411826);
        H1.e.c cVarE2 = bVar.e(1801812339);
        H1.e.c cVarE3 = bVar.e(1768715124);
        if (cVarE == null || cVarE2 == null || cVarE3 == null || r(cVarE.f6540b) != 1835299937) {
            return null;
        }
        H h10 = cVarE2.f6540b;
        h10.b0(12);
        int iV = h10.v();
        String[] strArr = new String[iV];
        for (int i10 = 0; i10 < iV; i10++) {
            int iV2 = h10.v();
            h10.c0(4);
            strArr[i10] = h10.J(iV2 - 8);
        }
        H h11 = cVarE3.f6540b;
        h11.b0(8);
        ArrayList arrayList = new ArrayList();
        while (h11.a() > 8) {
            int iG = h11.g();
            int iV3 = h11.v();
            int iV4 = h11.v() - 1;
            if (iV4 < 0 || iV4 >= iV) {
                AbstractC0899v.i("BoxParsers", "Skipped metadata with unknown key index: " + iV4);
            } else {
                H1.c cVarI = B2.j.i(h11, iG + iV3, strArr[iV4]);
                if (cVarI != null) {
                    arrayList.add(cVarI);
                }
            }
            h11.b0(iG + iV3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new D1.H(arrayList);
    }

    private static void v(H h10, int i10, int i11, int i12, h hVar) {
        h10.b0(i11 + 16);
        if (i10 == 1835365492) {
            h10.G();
            String strG = h10.G();
            if (strG != null) {
                hVar.f1053b = new C0739v.b().i0(i12).y0(strG).P();
            }
        }
    }

    public static H1.g w(H h10) {
        long jF;
        long jF2;
        h10.b0(8);
        if (q(h10.v()) == 0) {
            jF = h10.O();
            jF2 = h10.O();
        } else {
            jF = h10.F();
            jF2 = h10.F();
        }
        return new H1.g(jF, jF2, h10.O());
    }

    private static float x(H h10, int i10) {
        h10.b0(i10 + 8);
        return h10.Q() / h10.Q();
    }

    private static byte[] y(H h10, int i10, int i11) {
        int i12 = i10 + 8;
        while (i12 - i10 < i11) {
            h10.b0(i12);
            int iV = h10.v();
            if (h10.v() == 1886547818) {
                return Arrays.copyOfRange(h10.f(), i12, iV + i12);
            }
            i12 += iV;
        }
        return null;
    }

    private static Pair z(H h10, int i10, int i11) throws J {
        Pair pairL;
        int iG = h10.g();
        while (iG - i10 < i11) {
            h10.b0(iG);
            int iV = h10.v();
            AbstractC2474s.a(iV > 0, "childAtomSize must be positive");
            if (h10.v() == 1936289382 && (pairL = l(h10, iG, iV)) != null) {
                return pairL;
            }
            iG += iV;
        }
        return null;
    }
}
