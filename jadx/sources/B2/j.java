package B2;

import D1.C0739v;
import D1.H;
import G1.AbstractC0899v;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import p023b8.AbstractC1937u;
import p102h2.B;

/* JADX INFO: loaded from: classes.dex */
abstract class j {
    public static H1.c a(H h10, String str) {
        for (int i10 = 0; i10 < h10.e(); i10++) {
            H.a aVarD = h10.d(i10);
            if (aVarD instanceof H1.c) {
                H1.c cVar = (H1.c) aVarD;
                if (cVar.f6531a.equals(str)) {
                    return cVar;
                }
            }
        }
        return null;
    }

    private static p298v2.e b(int i10, G1.H h10) {
        int iV = h10.v();
        if (h10.v() == 1684108385) {
            h10.c0(8);
            String strH = h10.H(iV - 16);
            return new p298v2.e("und", strH, strH);
        }
        AbstractC0899v.i("MetadataUtil", "Failed to parse comment attribute: " + H1.e.a(i10));
        return null;
    }

    private static p298v2.a c(G1.H h10) {
        String str;
        int iV = h10.v();
        if (h10.v() != 1684108385) {
            AbstractC0899v.i("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int iP = b.p(h10.v());
        if (iP == 13) {
            str = "image/jpeg";
        } else {
            str = iP == 14 ? "image/png" : null;
        }
        if (str == null) {
            AbstractC0899v.i("MetadataUtil", "Unrecognized cover art flags: " + iP);
            return null;
        }
        h10.c0(4);
        int i10 = iV - 16;
        byte[] bArr = new byte[i10];
        h10.q(bArr, 0, i10);
        return new p298v2.a(str, null, 3, bArr);
    }

    public static H.a d(G1.H h10) {
        int iG = h10.g() + h10.v();
        int iV = h10.v();
        int i10 = (iV >> 24) & 255;
        try {
            if (i10 == 169 || i10 == 253) {
                int i11 = 16777215 & iV;
                if (i11 == 6516084) {
                    p298v2.e eVarB = b(iV, h10);
                    h10.b0(iG);
                    return eVarB;
                }
                if (i11 == 7233901 || i11 == 7631467) {
                    p298v2.n nVarK = k(iV, "TIT2", h10);
                    h10.b0(iG);
                    return nVarK;
                }
                if (i11 == 6516589 || i11 == 7828084) {
                    p298v2.n nVarK2 = k(iV, "TCOM", h10);
                    h10.b0(iG);
                    return nVarK2;
                }
                if (i11 == 6578553) {
                    p298v2.n nVarK3 = k(iV, "TDRC", h10);
                    h10.b0(iG);
                    return nVarK3;
                }
                if (i11 == 4280916) {
                    p298v2.n nVarK4 = k(iV, "TPE1", h10);
                    h10.b0(iG);
                    return nVarK4;
                }
                if (i11 == 7630703) {
                    p298v2.n nVarK5 = k(iV, "TSSE", h10);
                    h10.b0(iG);
                    return nVarK5;
                }
                if (i11 == 6384738) {
                    p298v2.n nVarK6 = k(iV, "TALB", h10);
                    h10.b0(iG);
                    return nVarK6;
                }
                if (i11 == 7108978) {
                    p298v2.n nVarK7 = k(iV, "USLT", h10);
                    h10.b0(iG);
                    return nVarK7;
                }
                if (i11 == 6776174) {
                    p298v2.n nVarK8 = k(iV, "TCON", h10);
                    h10.b0(iG);
                    return nVarK8;
                }
                if (i11 == 6779504) {
                    p298v2.n nVarK9 = k(iV, "TIT1", h10);
                    h10.b0(iG);
                    return nVarK9;
                }
            } else {
                if (iV == 1735291493) {
                    p298v2.n nVarJ = j(h10);
                    h10.b0(iG);
                    return nVarJ;
                }
                if (iV == 1684632427) {
                    p298v2.n nVarE = e(iV, "TPOS", h10);
                    h10.b0(iG);
                    return nVarE;
                }
                if (iV == 1953655662) {
                    p298v2.n nVarE2 = e(iV, "TRCK", h10);
                    h10.b0(iG);
                    return nVarE2;
                }
                if (iV == 1953329263) {
                    p298v2.i iVarG = g(iV, "TBPM", h10, true, false);
                    h10.b0(iG);
                    return iVarG;
                }
                if (iV == 1668311404) {
                    p298v2.i iVarG2 = g(iV, "TCMP", h10, true, true);
                    h10.b0(iG);
                    return iVarG2;
                }
                if (iV == 1668249202) {
                    p298v2.a aVarC = c(h10);
                    h10.b0(iG);
                    return aVarC;
                }
                if (iV == 1631670868) {
                    p298v2.n nVarK10 = k(iV, "TPE2", h10);
                    h10.b0(iG);
                    return nVarK10;
                }
                if (iV == 1936682605) {
                    p298v2.n nVarK11 = k(iV, "TSOT", h10);
                    h10.b0(iG);
                    return nVarK11;
                }
                if (iV == 1936679276) {
                    p298v2.n nVarK12 = k(iV, "TSOA", h10);
                    h10.b0(iG);
                    return nVarK12;
                }
                if (iV == 1936679282) {
                    p298v2.n nVarK13 = k(iV, "TSOP", h10);
                    h10.b0(iG);
                    return nVarK13;
                }
                if (iV == 1936679265) {
                    p298v2.n nVarK14 = k(iV, "TSO2", h10);
                    h10.b0(iG);
                    return nVarK14;
                }
                if (iV == 1936679791) {
                    p298v2.n nVarK15 = k(iV, "TSOC", h10);
                    h10.b0(iG);
                    return nVarK15;
                }
                if (iV == 1920233063) {
                    p298v2.i iVarG3 = g(iV, "ITUNESADVISORY", h10, false, false);
                    h10.b0(iG);
                    return iVarG3;
                }
                if (iV == 1885823344) {
                    p298v2.i iVarG4 = g(iV, "ITUNESGAPLESS", h10, false, true);
                    h10.b0(iG);
                    return iVarG4;
                }
                if (iV == 1936683886) {
                    p298v2.n nVarK16 = k(iV, "TVSHOWSORT", h10);
                    h10.b0(iG);
                    return nVarK16;
                }
                if (iV == 1953919848) {
                    p298v2.n nVarK17 = k(iV, "TVSHOW", h10);
                    h10.b0(iG);
                    return nVarK17;
                }
                if (iV == 757935405) {
                    p298v2.i iVarH = h(h10, iG);
                    h10.b0(iG);
                    return iVarH;
                }
            }
            AbstractC0899v.b("MetadataUtil", "Skipped unknown metadata entry: " + H1.e.a(iV));
            h10.b0(iG);
            return null;
        } catch (Throwable th) {
            h10.b0(iG);
            throw th;
        }
    }

    private static p298v2.n e(int i10, String str, G1.H h10) {
        int iV = h10.v();
        if (h10.v() == 1684108385 && iV >= 22) {
            h10.c0(10);
            int iU = h10.U();
            if (iU > 0) {
                String str2 = "" + iU;
                int iU2 = h10.U();
                if (iU2 > 0) {
                    str2 = str2 + "/" + iU2;
                }
                return new p298v2.n(str, null, AbstractC1937u.G(str2));
            }
        }
        AbstractC0899v.i("MetadataUtil", "Failed to parse index/count attribute: " + H1.e.a(i10));
        return null;
    }

    private static int f(G1.H h10) {
        int iV = h10.v();
        if (h10.v() == 1684108385) {
            h10.c0(8);
            int i10 = iV - 16;
            if (i10 == 1) {
                return h10.M();
            }
            if (i10 == 2) {
                return h10.U();
            }
            if (i10 == 3) {
                return h10.P();
            }
            if (i10 == 4 && (h10.n() & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 0) {
                return h10.Q();
            }
        }
        AbstractC0899v.i("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    private static p298v2.i g(int i10, String str, G1.H h10, boolean z10, boolean z11) {
        int iF = f(h10);
        if (z11) {
            iF = Math.min(1, iF);
        }
        if (iF >= 0) {
            return z10 ? new p298v2.n(str, null, AbstractC1937u.G(Integer.toString(iF))) : new p298v2.e("und", str, Integer.toString(iF));
        }
        AbstractC0899v.i("MetadataUtil", "Failed to parse uint8 attribute: " + H1.e.a(i10));
        return null;
    }

    private static p298v2.i h(G1.H h10, int i10) {
        String strH = null;
        String strH2 = null;
        int i11 = -1;
        int i12 = -1;
        while (h10.g() < i10) {
            int iG = h10.g();
            int iV = h10.v();
            int iV2 = h10.v();
            h10.c0(4);
            if (iV2 == 1835360622) {
                strH = h10.H(iV - 12);
            } else if (iV2 == 1851878757) {
                strH2 = h10.H(iV - 12);
            } else {
                if (iV2 == 1684108385) {
                    i11 = iG;
                    i12 = iV;
                }
                h10.c0(iV - 12);
            }
        }
        if (strH == null || strH2 == null || i11 == -1) {
            return null;
        }
        h10.b0(i11);
        h10.c0(16);
        return new p298v2.k(strH, strH2, h10.H(i12 - 16));
    }

    public static H1.c i(G1.H h10, int i10, String str) {
        while (true) {
            int iG = h10.g();
            if (iG >= i10) {
                return null;
            }
            int iV = h10.v();
            if (h10.v() == 1684108385) {
                int iV2 = h10.v();
                int iV3 = h10.v();
                int i11 = iV - 16;
                byte[] bArr = new byte[i11];
                h10.q(bArr, 0, i11);
                return new H1.c(str, bArr, iV3, iV2);
            }
            h10.b0(iG + iV);
        }
    }

    private static p298v2.n j(G1.H h10) {
        String strA = p298v2.j.a(f(h10) - 1);
        if (strA != null) {
            return new p298v2.n("TCON", null, AbstractC1937u.G(strA));
        }
        AbstractC0899v.i("MetadataUtil", "Failed to parse standard genre code");
        return null;
    }

    private static p298v2.n k(int i10, String str, G1.H h10) {
        int iV = h10.v();
        if (h10.v() == 1684108385) {
            h10.c0(8);
            return new p298v2.n(str, null, AbstractC1937u.G(h10.H(iV - 16)));
        }
        AbstractC0899v.i("MetadataUtil", "Failed to parse text attribute: " + H1.e.a(i10));
        return null;
    }

    public static void l(int i10, B b10, C0739v.b bVar) {
        if (i10 == 1 && b10.a()) {
            bVar.d0(b10.f36827a).e0(b10.f36828b);
        }
    }

    public static void m(int i10, H h10, C0739v.b bVar, H h11, H... hArr) {
        if (h11 == null) {
            h11 = new H(new H.a[0]);
        }
        if (h10 != null) {
            for (int i11 = 0; i11 < h10.e(); i11++) {
                H.a aVarD = h10.d(i11);
                if (aVarD instanceof H1.c) {
                    H1.c cVar = (H1.c) aVarD;
                    if (!cVar.f6531a.equals("com.android.capture.fps")) {
                        h11 = h11.a(cVar);
                    } else if (i10 == 2) {
                        h11 = h11.a(cVar);
                    }
                }
            }
        }
        for (H h12 : hArr) {
            h11 = h11.b(h12);
        }
        if (h11.e() > 0) {
            bVar.r0(h11);
        }
    }
}
