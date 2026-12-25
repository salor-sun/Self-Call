package com.facebook.react.devsupport;

import Na.AbstractC1199u;
import Wc.C1573h;
import Wc.C1576k;
import Wc.InterfaceC1575j;
import java.io.EOFException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f29449d = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1575j f29450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f29452c;

    public interface a {
        void a(Map map, long j10, long j11);

        void b(Map map, C1573h c1573h, boolean z10);
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public e0(InterfaceC1575j interfaceC1575j, String str) {
        p026bb.n.g(interfaceC1575j, "source");
        p026bb.n.g(str, "boundary");
        this.f29450a = interfaceC1575j;
        this.f29451b = str;
    }

    private final void a(C1573h c1573h, boolean z10, a aVar) throws EOFException {
        C1576k c1576kB = C1576k.f18363t.b("\r\n\r\n");
        long jT = c1573h.T(c1576kB);
        if (jT == -1) {
            aVar.b(Na.O.i(), c1573h, z10);
            return;
        }
        C1573h c1573h2 = new C1573h();
        C1573h c1573h3 = new C1573h();
        c1573h.x(c1573h2, jT);
        c1573h.skip(c1576kB.a());
        c1573h.m0(c1573h3);
        aVar.b(c(c1573h2), c1573h3, z10);
    }

    private final void b(Map map, long j10, boolean z10, a aVar) {
        if (aVar == null || map == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f29452c > 16 || z10) {
            this.f29452c = jCurrentTimeMillis;
            aVar.a(map, j10, Long.parseLong((String) map.getOrDefault("Content-Length", "0")));
        }
    }

    private final Map c(C1573h c1573h) {
        List listL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listF = new p308vc.o("\r\n").f(c1573h.J0(), 0);
        if (listF.isEmpty()) {
            listL = AbstractC1199u.l();
            break;
        }
        ListIterator listIterator = listF.listIterator(listF.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                listL = AbstractC1199u.l();
                break;
            }
            if (((String) listIterator.previous()).length() != 0) {
                listL = AbstractC1199u.O0(listF, listIterator.nextIndex() + 1);
                break;
            }
        }
        for (String str : (String[]) listL.toArray(new String[0])) {
            int iG0 = p308vc.q.g0(str, ":", 0, false, 6, null);
            if (iG0 != -1) {
                String strSubstring = str.substring(0, iG0);
                p026bb.n.f(strSubstring, "substring(...)");
                int length = strSubstring.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = p026bb.n.h(strSubstring.charAt(!z10 ? i10 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        }
                        length--;
                    } else if (z11) {
                        i10++;
                    } else {
                        z10 = true;
                    }
                }
                String string = strSubstring.subSequence(i10, length + 1).toString();
                String strSubstring2 = str.substring(iG0 + 1);
                p026bb.n.f(strSubstring2, "substring(...)");
                int length2 = strSubstring2.length() - 1;
                int i11 = 0;
                boolean z12 = false;
                while (i11 <= length2) {
                    boolean z13 = p026bb.n.h(strSubstring2.charAt(!z12 ? i11 : length2), 32) <= 0;
                    if (z12) {
                        if (!z13) {
                            break;
                        }
                        length2--;
                    } else if (z13) {
                        i11++;
                    } else {
                        z12 = true;
                    }
                }
                linkedHashMap.put(string, strSubstring2.subSequence(i11, length2 + 1).toString());
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cb A[SYNTHETIC] */
    public final boolean d(a aVar) throws EOFException {
        boolean z10;
        Map map;
        a aVar2 = aVar;
        p026bb.n.g(aVar2, "listener");
        C1576k.a aVar3 = C1576k.f18363t;
        C1576k c1576kB = aVar3.b("\r\n--" + this.f29451b + "\r\n");
        C1576k c1576kB2 = aVar3.b("\r\n--" + this.f29451b + "--\r\n");
        C1576k c1576kB3 = aVar3.b("\r\n\r\n");
        C1573h c1573h = new C1573h();
        Map mapC = null;
        long j10 = 0;
        long jA = 0;
        long jA2 = 0;
        while (true) {
            long jMax = (long) Math.max(j10 - ((long) c1576kB2.a()), jA);
            long jU = c1573h.U(c1576kB, jMax);
            if (jU == -1) {
                jU = c1573h.U(c1576kB2, jMax);
                z10 = true;
            } else {
                z10 = false;
            }
            if (jU == -1) {
                long jE = c1573h.e();
                if (mapC == null) {
                    long jU2 = c1573h.U(c1576kB3, jMax);
                    if (jU2 >= 0) {
                        this.f29450a.x(c1573h, jU2);
                        C1573h c1573h2 = new C1573h();
                        c1573h.B(c1573h2, jMax, jU2 - jMax);
                        jA2 = ((long) c1576kB3.a()) + c1573h2.e();
                        mapC = c(c1573h2);
                        jA = jA;
                    } else {
                        map = mapC;
                    }
                    if (this.f29450a.x(c1573h, 4096) <= 0) {
                        return false;
                    }
                    aVar2 = aVar;
                    jA = jA;
                    j10 = jE;
                } else {
                    map = mapC;
                    b(map, c1573h.e() - jA2, false, aVar2);
                }
                mapC = map;
                if (this.f29450a.x(c1573h, 4096) <= 0) {
                    return false;
                }
                aVar2 = aVar;
                jA = jA;
                j10 = jE;
            } else {
                long j11 = jA;
                Map map2 = mapC;
                long j12 = jU - j11;
                if (j11 > 0) {
                    C1573h c1573h3 = new C1573h();
                    c1573h.skip(j11);
                    c1573h.x(c1573h3, j12);
                    aVar2 = aVar;
                    b(map2, c1573h3.e() - jA2, true, aVar2);
                    a(c1573h3, z10, aVar2);
                    mapC = null;
                    jA2 = 0;
                } else {
                    aVar2 = aVar;
                    c1573h.skip(jU);
                    mapC = map2;
                }
                if (z10) {
                    return true;
                }
                jA = c1576kB.a();
                j10 = jA;
            }
        }
    }
}
