package Xc;

import Wc.AbstractC1570e;
import Wc.C1573h;
import Wc.O;
import Wc.V;
import Wc.e0;
import java.io.EOFException;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f18717a = e0.a("0123456789abcdef");

    public static final C1573h.a a(C1573h c1573h, C1573h.a aVar) {
        n.g(c1573h, "<this>");
        n.g(aVar, "unsafeCursor");
        C1573h.a aVarG = AbstractC1570e.g(aVar);
        if (aVarG.f18354q != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        aVarG.f18354q = c1573h;
        aVarG.f18355r = true;
        return aVarG;
    }

    public static final byte[] b() {
        return f18717a;
    }

    public static final boolean c(V v10, int i10, byte[] bArr, int i11, int i12) {
        n.g(v10, "segment");
        n.g(bArr, "bytes");
        int i13 = v10.f18307c;
        byte[] bArr2 = v10.f18305a;
        while (i11 < i12) {
            if (i10 == i13) {
                v10 = v10.f18310f;
                n.d(v10);
                byte[] bArr3 = v10.f18305a;
                bArr2 = bArr3;
                i10 = v10.f18306b;
                i13 = v10.f18307c;
            }
            if (bArr2[i10] != bArr[i11]) {
                return false;
            }
            i10++;
            i11++;
        }
        return true;
    }

    public static final String d(C1573h c1573h, long j10) throws EOFException {
        n.g(c1573h, "<this>");
        if (j10 > 0) {
            long j11 = j10 - 1;
            if (c1573h.S(j11) == 13) {
                String strJ0 = c1573h.j0(j11);
                c1573h.skip(2L);
                return strJ0;
            }
        }
        String strJ1 = c1573h.j0(j10);
        c1573h.skip(1L);
        return strJ1;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a5 A[LOOP:0: B:8:0x0026->B:46:0x00a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4 A[SYNTHETIC] */
    public static final int e(C1573h c1573h, O o10, boolean z10) {
        int i10;
        int i11;
        V v10;
        int i12;
        int i13;
        n.g(c1573h, "<this>");
        n.g(o10, "options");
        V v11 = c1573h.f18352q;
        if (v11 == null) {
            return z10 ? -2 : -1;
        }
        byte[] bArr = v11.f18305a;
        int i14 = v11.f18306b;
        int i15 = v11.f18307c;
        int[] iArrR = o10.r();
        V v12 = v11;
        int i16 = -1;
        int i17 = 0;
        loop0: while (true) {
            int i18 = i17 + 1;
            int i19 = iArrR[i17];
            int i20 = i17 + 2;
            int i21 = iArrR[i18];
            if (i21 != -1) {
                i16 = i21;
            }
            if (v12 == null) {
                break;
            }
            if (i19 >= 0) {
                i10 = i14 + 1;
                int i22 = bArr[i14] & 255;
                int i23 = i20 + i19;
                while (i20 != i23) {
                    if (i22 == iArrR[i20]) {
                        i11 = iArrR[i20 + i19];
                        if (i10 == i15) {
                            v12 = v12.f18310f;
                            n.d(v12);
                            i10 = v12.f18306b;
                            bArr = v12.f18305a;
                            i15 = v12.f18307c;
                            if (v12 == v11) {
                                v12 = null;
                            }
                        }
                        if (i11 >= 0) {
                            return i11;
                        }
                        i17 = -i11;
                        i14 = i10;
                    } else {
                        i20++;
                    }
                }
                return i16;
            }
            int i24 = i20 + (i19 * (-1));
            while (true) {
                int i25 = i14 + 1;
                int i26 = i20 + 1;
                if ((bArr[i14] & 255) == iArrR[i20]) {
                    boolean z11 = i26 == i24;
                    if (i25 == i15) {
                        n.d(v12);
                        V v13 = v12.f18310f;
                        n.d(v13);
                        i13 = v13.f18306b;
                        byte[] bArr2 = v13.f18305a;
                        i12 = v13.f18307c;
                        if (v13 != v11) {
                            v10 = v13;
                            bArr = bArr2;
                        } else {
                            if (!z11) {
                                break loop0;
                            }
                            bArr = bArr2;
                            v10 = null;
                        }
                    } else {
                        v10 = v12;
                        i12 = i15;
                        i13 = i25;
                    }
                    if (z11) {
                        i11 = iArrR[i26];
                        i10 = i13;
                        i15 = i12;
                        v12 = v10;
                        break;
                    }
                    i14 = i13;
                    i15 = i12;
                    v12 = v10;
                    i20 = i26;
                }
                return i16;
            }
            if (i11 >= 0) {
                return i11;
            }
            i17 = -i11;
            i14 = i10;
        }
        if (z10) {
            return -2;
        }
        return i16;
    }

    public static /* synthetic */ int f(C1573h c1573h, O o10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return e(c1573h, o10, z10);
    }
}
