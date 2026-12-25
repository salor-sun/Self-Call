package p298v2;

import D1.I;
import G1.AbstractC0899v;
import G1.G;
import G1.H;
import G1.Y;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import p023b8.AbstractC1937u;
import p228q2.c;

/* JADX INFO: loaded from: classes.dex */
public final class h extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f44579b = new a() { // from class: v2.g
        @Override // v2.h.a
        public final boolean a(int i10, int i11, int i12, int i13, int i14) {
            return h.c(i10, i11, i12, i13, i14);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f44580a;

    public interface a {
        boolean a(int i10, int i11, int i12, int i13, int i14);
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f44581a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f44582b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f44583c;

        public b(int i10, boolean z10, int i11) {
            this.f44581a = i10;
            this.f44582b = z10;
            this.f44583c = i11;
        }
    }

    public h() {
        this(null);
    }

    private static int A(H h10, int i10) {
        byte[] bArrF = h10.f();
        int iG = h10.g();
        int i11 = iG;
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= iG + i10) {
                return i10;
            }
            if ((bArrF[i11] & 255) == 255 && bArrF[i12] == 0) {
                System.arraycopy(bArrF, i11 + 2, bArrF, i12, (i10 - (i11 - iG)) - 2);
                i10--;
            }
            i11 = i12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007c A[PHI: r3
      0x007c: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:42:0x0089, B:33:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    private static boolean B(H h10, int i10, int i11, boolean z10) {
        int iP;
        long jP;
        int iU;
        int i12;
        int iG = h10.g();
        while (true) {
            try {
                boolean z11 = true;
                if (h10.a() < i11) {
                    h10.b0(iG);
                    return true;
                }
                if (i10 >= 3) {
                    iP = h10.v();
                    jP = h10.O();
                    iU = h10.U();
                } else {
                    iP = h10.P();
                    jP = h10.P();
                    iU = 0;
                }
                if (iP == 0 && jP == 0 && iU == 0) {
                    h10.b0(iG);
                    return true;
                }
                if (i10 == 4 && !z10) {
                    if ((8421504 & jP) != 0) {
                        h10.b0(iG);
                        return false;
                    }
                    jP = (((jP >> 24) & 255) << 21) | (jP & 255) | (((jP >> 8) & 255) << 7) | (((jP >> 16) & 255) << 14);
                }
                if (i10 == 4) {
                    i12 = (iU & 64) != 0 ? 1 : 0;
                    if ((iU & 1) == 0) {
                        z11 = false;
                    }
                } else if (i10 == 3) {
                    i12 = (iU & 32) != 0 ? 1 : 0;
                    if ((iU & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 0) {
                        z11 = false;
                    }
                } else {
                    i12 = 0;
                    z11 = false;
                }
                if (z11) {
                    i12 += 4;
                }
                if (jP < i12) {
                    h10.b0(iG);
                    return false;
                }
                if (h10.a() < jP) {
                    h10.b0(iG);
                    return false;
                }
                h10.c0((int) jP);
            } catch (Throwable th) {
                h10.b0(iG);
                throw th;
            }
        }
    }

    public static /* synthetic */ boolean c(int i10, int i11, int i12, int i13, int i14) {
        return false;
    }

    private static byte[] d(byte[] bArr, int i10, int i11) {
        return i11 <= i10 ? Y.f6145f : Arrays.copyOfRange(bArr, i10, i11);
    }

    private static p298v2.a f(H h10, int i10, int i11) {
        int iZ;
        String str;
        int iM = h10.M();
        Charset charsetW = w(iM);
        int i12 = i10 - 1;
        byte[] bArr = new byte[i12];
        h10.q(bArr, 0, i12);
        if (i11 == 2) {
            str = "image/" + p009a8.b.e(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1));
            if ("image/jpg".equals(str)) {
                str = "image/jpeg";
            }
            iZ = 2;
        } else {
            iZ = z(bArr, 0);
            String strE = p009a8.b.e(new String(bArr, 0, iZ, StandardCharsets.ISO_8859_1));
            if (strE.indexOf(47) == -1) {
                str = "image/" + strE;
            } else {
                str = strE;
            }
        }
        int i13 = bArr[iZ + 1] & 255;
        int i14 = iZ + 2;
        int iY = y(bArr, i14, iM);
        return new p298v2.a(str, new String(bArr, i14, iY - i14, charsetW), i13, d(bArr, iY + v(iM), i12));
    }

    private static p298v2.b g(H h10, int i10, String str) {
        byte[] bArr = new byte[i10];
        h10.q(bArr, 0, i10);
        return new p298v2.b(str, bArr);
    }

    private static c h(H h10, int i10, int i11, boolean z10, int i12, a aVar) throws Throwable {
        int iG = h10.g();
        int iZ = z(h10.f(), iG);
        String str = new String(h10.f(), iG, iZ - iG, StandardCharsets.ISO_8859_1);
        h10.b0(iZ + 1);
        int iV = h10.v();
        int iV2 = h10.v();
        long jO = h10.O();
        if (jO == 4294967295L) {
            jO = -1;
        }
        long jO2 = h10.O();
        long j10 = jO2 == 4294967295L ? -1L : jO2;
        ArrayList arrayList = new ArrayList();
        int i13 = iG + i10;
        while (h10.g() < i13) {
            i iVarK = k(i11, h10, z10, i12, aVar);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new c(str, iV, iV2, jO, j10, (i[]) arrayList.toArray(new i[0]));
    }

    private static d i(H h10, int i10, int i11, boolean z10, int i12, a aVar) throws Throwable {
        int iG = h10.g();
        int iZ = z(h10.f(), iG);
        String str = new String(h10.f(), iG, iZ - iG, StandardCharsets.ISO_8859_1);
        h10.b0(iZ + 1);
        int iM = h10.M();
        boolean z11 = (iM & 2) != 0;
        boolean z12 = (iM & 1) != 0;
        int iM2 = h10.M();
        String[] strArr = new String[iM2];
        for (int i13 = 0; i13 < iM2; i13++) {
            int iG2 = h10.g();
            int iZ2 = z(h10.f(), iG2);
            strArr[i13] = new String(h10.f(), iG2, iZ2 - iG2, StandardCharsets.ISO_8859_1);
            h10.b0(iZ2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i14 = iG + i10;
        while (h10.g() < i14) {
            i iVarK = k(i11, h10, z10, i12, aVar);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new d(str, z11, z12, strArr, (i[]) arrayList.toArray(new i[0]));
    }

    private static e j(H h10, int i10) {
        if (i10 < 4) {
            return null;
        }
        int iM = h10.M();
        Charset charsetW = w(iM);
        byte[] bArr = new byte[3];
        h10.q(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i11 = i10 - 4;
        byte[] bArr2 = new byte[i11];
        h10.q(bArr2, 0, i11);
        int iY = y(bArr2, 0, iM);
        String str2 = new String(bArr2, 0, iY, charsetW);
        int iV = iY + v(iM);
        return new e(str, str2, p(bArr2, iV, y(bArr2, iV, iM), charsetW));
    }

    /* JADX WARN: Code duplicated, block: B:192:0x0240  */
    /* JADX WARN: Instruction removed from duplicated block: B:192:0x0240, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [v2.i] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [G1.H] */
    /* JADX WARN: Type inference failed for: r1v11, types: [G1.H] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29, types: [G1.H] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [int] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [int] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v9 */
    private static i k(int i10, H h10, boolean z10, int i11, a aVar) throws Throwable {
        int iQ;
        ?? r10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        ?? r11;
        Throwable th;
        ?? r12;
        int i12;
        ?? r13;
        ?? r14;
        ?? r15;
        ?? r16;
        i iVarG;
        int i13 = i10;
        H h11 = h10;
        int iM = h11.M();
        int iM2 = h11.M();
        int iM3 = h11.M();
        boolean z15 = false;
        int iM4 = i13 >= 3 ? h11.M() : 0;
        if (i13 == 4) {
            iQ = h11.Q();
            if (!z10) {
                iQ = (((iQ >> 24) & 255) << 21) | (iQ & 255) | (((iQ >> 8) & 255) << 7) | (((iQ >> 16) & 255) << 14);
            }
        } else {
            iQ = i13 == 3 ? h11.Q() : h11.P();
        }
        int iA = iQ;
        int iU = i13 >= 3 ? h11.U() : 0;
        if (iM == 0 && iM2 == 0 && iM3 == 0 && iM4 == 0 && iA == 0 && iU == 0) {
            h11.b0(h11.j());
            return null;
        }
        int iG = h11.g() + iA;
        if (iG > h11.j()) {
            AbstractC0899v.i("Id3Decoder", "Frame size exceeds remaining tag data");
            h11.b0(h11.j());
            return null;
        }
        if (aVar != null) {
            boolean zA = aVar.a(i13, iM, iM2, iM3, iM4);
            i13 = i13;
            r10 = iM;
            iA = iM2;
            if (!zA) {
                h11.b0(iG);
                return null;
            }
        } else {
            iA = iM2;
            r10 = iM;
        }
        if (i13 == 3) {
            z11 = (iU & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0;
            z13 = (iU & 64) != 0;
            z12 = (iU & 32) != 0;
            z14 = false;
            z15 = z11;
        } else if (i13 == 4) {
            boolean z16 = (iU & 64) != 0;
            boolean z17 = (iU & 8) != 0;
            boolean z18 = (iU & 4) != 0;
            z14 = (iU & 2) != 0;
            z15 = (iU & 1) != 0;
            z12 = z16;
            z11 = z15;
            z15 = z17;
            z13 = z18;
        } else {
            z11 = false;
            z12 = false;
            z13 = false;
            z14 = false;
        }
        if (z15 || z13) {
            AbstractC0899v.i("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            h11.b0(iG);
            return null;
        }
        if (z12) {
            iA--;
            h11.c0(1);
        }
        if (z11) {
            iA -= 4;
            h11.c0(4);
        }
        if (z14) {
            iA = A(h11, iA);
        }
        try {
            try {
                if (r10 == 84 && iA == 88 && iM3 == 88 && (i13 == 2 || iM4 == 88)) {
                    iVarG = s(h11, iA);
                } else if (r10 == 84) {
                    iVarG = q(h11, iA, x(i13, r10, iA, iM3, iM4));
                } else if (r10 == 87 && iA == 88 && iM3 == 88 && (i13 == 2 || iM4 == 88)) {
                    iVarG = u(h11, iA);
                } else if (r10 == 87) {
                    iVarG = t(h11, iA, x(i13, r10, iA, iM3, iM4));
                } else {
                    if (r10 != 80 || iA != 82 || iM3 != 73 || iM4 != 86) {
                        if (r10 == 71 && iA == 69 && iM3 == 79 && (iM4 == 66 || i13 == 2)) {
                            iVarG = l(h11, iA);
                        } else {
                            th = null;
                            try {
                                if (i13 != 2 ? r10 == 65 && iA == 80 && iM3 == 73 && iM4 == 67 : r10 == 80 && iA == 73 && iM3 == 67) {
                                    iVarG = f(h11, iA, i13);
                                } else {
                                    if (r10 != 67 || iA != 79 || iM3 != 77 || (iM4 != 77 && i13 != 2)) {
                                        if (r10 == 67 && iA == 72 && iM3 == 65 && iM4 == 80) {
                                            r10 = r10;
                                            iA = iA;
                                            iM4 = iM4;
                                            iA = iA;
                                            i12 = iM3;
                                            try {
                                                iVarG = h(h11, iA, i13, z10, i11, aVar);
                                                i13 = i10;
                                                r10 = h10;
                                            } catch (Exception e10) {
                                                e = e10;
                                                i13 = i10;
                                                r14 = h10;
                                                r13 = r10;
                                                r14.b0(iG);
                                                r15 = th;
                                                r16 = r13;
                                            } catch (OutOfMemoryError e11) {
                                                e = e11;
                                                i13 = i10;
                                                r14 = h10;
                                                r13 = r10;
                                                r14.b0(iG);
                                                r15 = th;
                                                r16 = r13;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                r12 = h10;
                                                r12.b0(iG);
                                                throw th;
                                            }
                                        } else {
                                            r10 = r10;
                                            iA = iA;
                                            iM4 = iM4;
                                            iA = iA;
                                            i12 = iM3;
                                            try {
                                                if (r10 == 67 && iA == 84 && i12 == 79 && iM4 == 67) {
                                                    i13 = i10;
                                                    H h12 = h10;
                                                    iVarG = i(h12, iA, i13, z10, i11, aVar);
                                                    r10 = h12;
                                                } else {
                                                    i13 = i10;
                                                    H h13 = h10;
                                                    if (r10 == 77 && iA == 76 && i12 == 76 && iM4 == 84) {
                                                        iVarG = n(h13, iA);
                                                        r10 = h13;
                                                    } else {
                                                        iVarG = g(h13, iA, x(i13, r10, iA, i12, iM4));
                                                        r10 = h13;
                                                    }
                                                }
                                            } catch (Exception e12) {
                                                e = e12;
                                                r14 = r10;
                                                r13 = r10;
                                                r14.b0(iG);
                                                r15 = th;
                                                r16 = r13;
                                            } catch (OutOfMemoryError e13) {
                                                e = e13;
                                                r14 = r10;
                                                r13 = r10;
                                                r14.b0(iG);
                                                r15 = th;
                                                r16 = r13;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                r12 = r10;
                                                r12.b0(iG);
                                                throw th;
                                            }
                                        }
                                        if (r15 == 0) {
                                            AbstractC0899v.j("Id3Decoder", "Failed to decode frame: id=" + x(i13, r16, iA, i12, iM4) + ", frameSize=" + iA, e);
                                        }
                                        return r15;
                                    }
                                    iVarG = j(h11, iA);
                                }
                                r10 = h11;
                                iA = iA;
                                r10 = r10;
                                i12 = iM3;
                            } catch (Exception e14) {
                                e = e14;
                                r11 = r10;
                                iA = iA;
                                i12 = iM3;
                                r14 = h11;
                                r13 = r11;
                                r14.b0(iG);
                                r15 = th;
                                r16 = r13;
                                if (r15 == 0) {
                                    AbstractC0899v.j("Id3Decoder", "Failed to decode frame: id=" + x(i13, r16, iA, i12, iM4) + ", frameSize=" + iA, e);
                                }
                                return r15;
                            } catch (OutOfMemoryError e15) {
                                e = e15;
                                r11 = r10;
                                iA = iA;
                                i12 = iM3;
                                r14 = h11;
                                r13 = r11;
                                r14.b0(iG);
                                r15 = th;
                                r16 = r13;
                                if (r15 == 0) {
                                    AbstractC0899v.j("Id3Decoder", "Failed to decode frame: id=" + x(i13, r16, iA, i12, iM4) + ", frameSize=" + iA, e);
                                }
                                return r15;
                            }
                        }
                        r10.b0(iG);
                        r15 = iVarG;
                        e = th;
                        r16 = r10;
                        if (r15 == 0) {
                            AbstractC0899v.j("Id3Decoder", "Failed to decode frame: id=" + x(i13, r16, iA, i12, iM4) + ", frameSize=" + iA, e);
                        }
                        return r15;
                    }
                    iVarG = o(h11, iA);
                }
                r10 = h11;
                iA = iA;
                th = null;
                r10 = r10;
                i12 = iM3;
                r10.b0(iG);
                r15 = iVarG;
                e = th;
                r16 = r10;
            } catch (Throwable th4) {
                th = th4;
                r12 = h11;
            }
        } catch (Exception e16) {
            e = e16;
            r11 = r10;
            iA = iA;
            th = null;
            i12 = iM3;
            r14 = h11;
            r13 = r11;
            r14.b0(iG);
            r15 = th;
            r16 = r13;
            if (r15 == 0) {
                AbstractC0899v.j("Id3Decoder", "Failed to decode frame: id=" + x(i13, r16, iA, i12, iM4) + ", frameSize=" + iA, e);
            }
            return r15;
        } catch (OutOfMemoryError e17) {
            e = e17;
            r11 = r10;
            iA = iA;
            th = null;
            i12 = iM3;
            r14 = h11;
            r13 = r11;
            r14.b0(iG);
            r15 = th;
            r16 = r13;
            if (r15 == 0) {
                AbstractC0899v.j("Id3Decoder", "Failed to decode frame: id=" + x(i13, r16, iA, i12, iM4) + ", frameSize=" + iA, e);
            }
            return r15;
        }
        if (r15 == 0) {
            AbstractC0899v.j("Id3Decoder", "Failed to decode frame: id=" + x(i13, r16, iA, i12, iM4) + ", frameSize=" + iA, e);
        }
        return r15;
    }

    private static f l(H h10, int i10) {
        int iM = h10.M();
        Charset charsetW = w(iM);
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        h10.q(bArr, 0, i11);
        int iZ = z(bArr, 0);
        String strU = I.u(new String(bArr, 0, iZ, StandardCharsets.ISO_8859_1));
        int i12 = iZ + 1;
        int iY = y(bArr, i12, iM);
        String strP = p(bArr, i12, iY, charsetW);
        int iV = iY + v(iM);
        int iY2 = y(bArr, iV, iM);
        return new f(strU, strP, p(bArr, iV, iY2, charsetW), d(bArr, iY2 + v(iM), i11));
    }

    private static b m(H h10) {
        if (h10.a() < 10) {
            AbstractC0899v.i("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int iP = h10.P();
        if (iP != 4801587) {
            AbstractC0899v.i("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x" + String.format("%06X", Integer.valueOf(iP)));
            return null;
        }
        int iM = h10.M();
        h10.c0(1);
        int iM2 = h10.M();
        int iL = h10.L();
        if (iM == 2) {
            if ((iM2 & 64) != 0) {
                AbstractC0899v.i("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (iM == 3) {
            if ((iM2 & 64) != 0) {
                int iV = h10.v();
                h10.c0(iV);
                iL -= iV + 4;
            }
        } else {
            if (iM != 4) {
                AbstractC0899v.i("Id3Decoder", "Skipped ID3 tag with unsupported majorVersion=" + iM);
                return null;
            }
            if ((iM2 & 64) != 0) {
                int iL2 = h10.L();
                h10.c0(iL2 - 4);
                iL -= iL2;
            }
            if ((iM2 & 16) != 0) {
                iL -= 10;
            }
        }
        return new b(iM, iM < 4 && (iM2 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0, iL);
    }

    private static l n(H h10, int i10) {
        int iU = h10.U();
        int iP = h10.P();
        int iP2 = h10.P();
        int iM = h10.M();
        int iM2 = h10.M();
        G g10 = new G();
        g10.m(h10);
        int i11 = ((i10 - 10) * 8) / (iM + iM2);
        int[] iArr = new int[i11];
        int[] iArr2 = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            int iH = g10.h(iM);
            int iH2 = g10.h(iM2);
            iArr[i12] = iH;
            iArr2[i12] = iH2;
        }
        return new l(iU, iP, iP2, iArr, iArr2);
    }

    private static m o(H h10, int i10) {
        byte[] bArr = new byte[i10];
        h10.q(bArr, 0, i10);
        int iZ = z(bArr, 0);
        return new m(new String(bArr, 0, iZ, StandardCharsets.ISO_8859_1), d(bArr, iZ + 1, i10));
    }

    private static String p(byte[] bArr, int i10, int i11, Charset charset) {
        return (i11 <= i10 || i11 > bArr.length) ? "" : new String(bArr, i10, i11 - i10, charset);
    }

    private static n q(H h10, int i10, String str) {
        if (i10 < 1) {
            return null;
        }
        int iM = h10.M();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        h10.q(bArr, 0, i11);
        return new n(str, null, r(bArr, iM, 0));
    }

    private static AbstractC1937u r(byte[] bArr, int i10, int i11) {
        if (i11 >= bArr.length) {
            return AbstractC1937u.G("");
        }
        AbstractC1937u.a aVarS = AbstractC1937u.s();
        int iY = y(bArr, i11, i10);
        while (i11 < iY) {
            aVarS.a(new String(bArr, i11, iY - i11, w(i10)));
            i11 = v(i10) + iY;
            iY = y(bArr, i11, i10);
        }
        AbstractC1937u abstractC1937uK = aVarS.k();
        return abstractC1937uK.isEmpty() ? AbstractC1937u.G("") : abstractC1937uK;
    }

    private static n s(H h10, int i10) {
        if (i10 < 1) {
            return null;
        }
        int iM = h10.M();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        h10.q(bArr, 0, i11);
        int iY = y(bArr, 0, iM);
        return new n("TXXX", new String(bArr, 0, iY, w(iM)), r(bArr, iM, iY + v(iM)));
    }

    private static o t(H h10, int i10, String str) {
        byte[] bArr = new byte[i10];
        h10.q(bArr, 0, i10);
        return new o(str, null, new String(bArr, 0, z(bArr, 0), StandardCharsets.ISO_8859_1));
    }

    private static o u(H h10, int i10) {
        if (i10 < 1) {
            return null;
        }
        int iM = h10.M();
        int i11 = i10 - 1;
        byte[] bArr = new byte[i11];
        h10.q(bArr, 0, i11);
        int iY = y(bArr, 0, iM);
        String str = new String(bArr, 0, iY, w(iM));
        int iV = iY + v(iM);
        return new o("WXXX", str, p(bArr, iV, z(bArr, iV), StandardCharsets.ISO_8859_1));
    }

    private static int v(int i10) {
        return (i10 == 0 || i10 == 3) ? 1 : 2;
    }

    private static Charset w(int i10) {
        if (i10 == 1) {
            return StandardCharsets.UTF_16;
        }
        if (i10 != 2) {
            return i10 != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8;
        }
        return StandardCharsets.UTF_16BE;
    }

    private static String x(int i10, int i11, int i12, int i13, int i14) {
        return i10 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14));
    }

    private static int y(byte[] bArr, int i10, int i11) {
        int iZ = z(bArr, i10);
        if (i11 == 0 || i11 == 3) {
            return iZ;
        }
        while (iZ < bArr.length - 1) {
            if ((iZ - i10) % 2 == 0 && bArr[iZ + 1] == 0) {
                return iZ;
            }
            iZ = z(bArr, iZ + 1);
        }
        return bArr.length;
    }

    private static int z(byte[] bArr, int i10) {
        while (i10 < bArr.length) {
            if (bArr[i10] == 0) {
                return i10;
            }
            i10++;
        }
        return bArr.length;
    }

    @Override // p228q2.c
    protected D1.H b(p228q2.b bVar, ByteBuffer byteBuffer) {
        return e(byteBuffer.array(), byteBuffer.limit());
    }

    public D1.H e(byte[] bArr, int i10) throws Throwable {
        ArrayList arrayList = new ArrayList();
        H h10 = new H(bArr, i10);
        b bVarM = m(h10);
        if (bVarM == null) {
            return null;
        }
        int iG = h10.g();
        int i11 = bVarM.f44581a == 2 ? 6 : 10;
        int iA = bVarM.f44583c;
        if (bVarM.f44582b) {
            iA = A(h10, bVarM.f44583c);
        }
        h10.a0(iG + iA);
        boolean z10 = false;
        if (!B(h10, bVarM.f44581a, i11, false)) {
            if (bVarM.f44581a != 4 || !B(h10, 4, i11, true)) {
                AbstractC0899v.i("Id3Decoder", "Failed to validate ID3 tag with majorVersion=" + bVarM.f44581a);
                return null;
            }
            z10 = true;
        }
        while (h10.a() >= i11) {
            i iVarK = k(bVarM.f44581a, h10, z10, i11, this.f44580a);
            if (iVarK != null) {
                arrayList.add(iVarK);
            }
        }
        return new D1.H(arrayList);
    }

    public h(a aVar) {
        this.f44580a = aVar;
    }
}
