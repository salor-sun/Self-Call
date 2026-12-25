package Nc;

import Hc.C0924h;
import Hc.D;
import Hc.m;
import Hc.t;
import Hc.u;
import Na.O;
import Wc.C1573h;
import Wc.C1576k;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C1576k f11752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C1576k f11753b;

    static {
        C1576k.a aVar = C1576k.f18363t;
        f11752a = aVar.g("\"\\");
        f11753b = aVar.g("\t ,=");
    }

    public static final List a(t tVar, String str) {
        n.g(tVar, "<this>");
        n.g(str, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = tVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (q.y(str, tVar.n(i10), true)) {
                try {
                    c(new C1573h().O(tVar.r(i10)), arrayList);
                } catch (EOFException e10) {
                    Rc.j.f15613a.g().k("Unable to parse challenge", 5, e10);
                }
            }
        }
        return arrayList;
    }

    public static final boolean b(D d10) {
        n.g(d10, "<this>");
        if (n.c(d10.r0().j(), "HEAD")) {
            return false;
        }
        int iZ = d10.z();
        return (((iZ >= 100 && iZ < 200) || iZ == 204 || iZ == 304) && Ic.e.v(d10) == -1 && !q.y("chunked", D.P(d10, "Transfer-Encoding", null, 2, null), true)) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0085  */
    /* JADX WARN: Code duplicated, block: B:35:0x0098  */
    /* JADX WARN: Code duplicated, block: B:36:0x009d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bc A[EDGE_INSN: B:59:0x00bc->B:48:0x00bc BREAK  A[LOOP:2: B:22:0x0073->B:47:0x00ba], SYNTHETIC] */
    private static final void c(C1573h c1573h, List list) throws EOFException {
        String strE;
        while (true) {
            String strE2 = null;
            while (true) {
                if (strE2 == null) {
                    g(c1573h);
                    strE2 = e(c1573h);
                    if (strE2 == null) {
                        return;
                    }
                }
                boolean zG = g(c1573h);
                String strE3 = e(c1573h);
                if (strE3 == null) {
                    if (c1573h.t0()) {
                        list.add(new C0924h(strE2, O.i()));
                        return;
                    }
                    return;
                }
                int iL = Ic.e.L(c1573h, (byte) 61);
                boolean zG2 = g(c1573h);
                if (zG || !(zG2 || c1573h.t0())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int iL2 = iL + Ic.e.L(c1573h, (byte) 61);
                    while (true) {
                        if (strE3 != null) {
                            if (iL2 != 0) {
                                break;
                                break;
                            }
                            if (iL2 <= 1) {
                                return;
                            }
                            if (h(c1573h, (byte) 34)) {
                                strE = d(c1573h);
                            } else {
                                strE = e(c1573h);
                            }
                            if (strE != null) {
                                return;
                            }
                            if (g(c1573h)) {
                            }
                            strE3 = null;
                        } else {
                            strE3 = e(c1573h);
                            if (!g(c1573h)) {
                                iL2 = Ic.e.L(c1573h, (byte) 61);
                                if (iL2 != 0) {
                                    break;
                                }
                                if (iL2 <= 1 || g(c1573h)) {
                                    return;
                                }
                                if (h(c1573h, (byte) 34)) {
                                    strE = d(c1573h);
                                } else {
                                    strE = e(c1573h);
                                }
                                if (strE != null || ((String) linkedHashMap.put(strE3, strE)) != null) {
                                    return;
                                }
                                if (g(c1573h) && !c1573h.t0()) {
                                    return;
                                } else {
                                    strE3 = null;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    list.add(new C0924h(strE2, linkedHashMap));
                    strE2 = strE3;
                } else {
                    Map mapSingletonMap = Collections.singletonMap(null, strE3 + q.D("=", iL));
                    n.f(mapSingletonMap, "singletonMap<String, Str…ek + \"=\".repeat(eqCount))");
                    list.add(new C0924h(strE2, mapSingletonMap));
                }
            }
        }
    }

    private static final String d(C1573h c1573h) throws EOFException {
        if (c1573h.readByte() != 34) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        C1573h c1573h2 = new C1573h();
        while (true) {
            long jW = c1573h.W(f11752a);
            if (jW == -1) {
                return null;
            }
            if (c1573h.S(jW) == 34) {
                c1573h2.C(c1573h, jW);
                c1573h.readByte();
                return c1573h2.J0();
            }
            if (c1573h.size() == jW + 1) {
                return null;
            }
            c1573h2.C(c1573h, jW);
            c1573h.readByte();
            c1573h2.C(c1573h, 1L);
        }
    }

    private static final String e(C1573h c1573h) {
        long jW = c1573h.W(f11753b);
        if (jW == -1) {
            jW = c1573h.size();
        }
        if (jW != 0) {
            return c1573h.j0(jW);
        }
        return null;
    }

    public static final void f(Hc.n nVar, u uVar, t tVar) {
        n.g(nVar, "<this>");
        n.g(uVar, "url");
        n.g(tVar, "headers");
        if (nVar == Hc.n.f7090b) {
            return;
        }
        List listE = m.f7066j.e(uVar, tVar);
        if (listE.isEmpty()) {
            return;
        }
        nVar.c(uVar, listE);
    }

    private static final boolean g(C1573h c1573h) throws EOFException {
        boolean z10 = false;
        while (!c1573h.t0()) {
            byte bS = c1573h.S(0L);
            if (bS == 44) {
                c1573h.readByte();
                z10 = true;
            } else {
                if (bS != 32 && bS != 9) {
                    break;
                }
                c1573h.readByte();
            }
        }
        return z10;
    }

    private static final boolean h(C1573h c1573h, byte b10) {
        return !c1573h.t0() && c1573h.S(0L) == b10;
    }
}
