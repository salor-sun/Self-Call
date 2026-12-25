package Pc;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import Wc.C1573h;
import Wc.C1576k;
import Wc.InterfaceC1575j;
import Wc.K;
import Wc.a0;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f12948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c[] f12949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f12950c;

    static {
        d dVar = new d();
        f12948a = dVar;
        c cVar = new c(c.f12944j, "");
        C1576k c1576k = c.f12941g;
        c cVar2 = new c(c1576k, "GET");
        c cVar3 = new c(c1576k, "POST");
        C1576k c1576k2 = c.f12942h;
        c cVar4 = new c(c1576k2, "/");
        c cVar5 = new c(c1576k2, "/index.html");
        C1576k c1576k3 = c.f12943i;
        c cVar6 = new c(c1576k3, "http");
        c cVar7 = new c(c1576k3, "https");
        C1576k c1576k4 = c.f12940f;
        f12949b = new c[]{cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, new c(c1576k4, "200"), new c(c1576k4, "204"), new c(c1576k4, "206"), new c(c1576k4, "304"), new c(c1576k4, "400"), new c(c1576k4, "404"), new c(c1576k4, "500"), new c("accept-charset", ""), new c("accept-encoding", "gzip, deflate"), new c("accept-language", ""), new c("accept-ranges", ""), new c("accept", ""), new c("access-control-allow-origin", ""), new c("age", ""), new c("allow", ""), new c("authorization", ""), new c("cache-control", ""), new c("content-disposition", ""), new c("content-encoding", ""), new c("content-language", ""), new c("content-length", ""), new c("content-location", ""), new c("content-range", ""), new c("content-type", ""), new c("cookie", ""), new c("date", ""), new c("etag", ""), new c("expect", ""), new c("expires", ""), new c("from", ""), new c("host", ""), new c("if-match", ""), new c("if-modified-since", ""), new c("if-none-match", ""), new c("if-range", ""), new c("if-unmodified-since", ""), new c("last-modified", ""), new c("link", ""), new c("location", ""), new c("max-forwards", ""), new c("proxy-authenticate", ""), new c("proxy-authorization", ""), new c("range", ""), new c("referer", ""), new c("refresh", ""), new c("retry-after", ""), new c("server", ""), new c("set-cookie", ""), new c("strict-transport-security", ""), new c("transfer-encoding", ""), new c("user-agent", ""), new c("vary", ""), new c("via", ""), new c("www-authenticate", "")};
        f12950c = dVar.d();
    }

    private d() {
    }

    private final Map d() {
        c[] cVarArr = f12949b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(cVarArr.length);
        int length = cVarArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            c[] cVarArr2 = f12949b;
            if (!linkedHashMap.containsKey(cVarArr2[i10].f12945a)) {
                linkedHashMap.put(cVarArr2[i10].f12945a, Integer.valueOf(i10));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        p026bb.n.f(mapUnmodifiableMap, "unmodifiableMap(result)");
        return mapUnmodifiableMap;
    }

    public final C1576k a(C1576k c1576k) throws IOException {
        p026bb.n.g(c1576k, "name");
        int iJ = c1576k.J();
        for (int i10 = 0; i10 < iJ; i10++) {
            byte bL = c1576k.l(i10);
            if (65 <= bL && bL < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + c1576k.P());
            }
        }
        return c1576k;
    }

    public final Map b() {
        return f12950c;
    }

    public final c[] c() {
        return f12949b;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f12951a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f12952b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f12953c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final InterfaceC1575j f12954d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c[] f12955e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f12956f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f12957g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f12958h;

        public a(a0 a0Var, int i10, int i11) {
            p026bb.n.g(a0Var, "source");
            this.f12951a = i10;
            this.f12952b = i11;
            this.f12953c = new ArrayList();
            this.f12954d = K.d(a0Var);
            c[] cVarArr = new c[8];
            this.f12955e = cVarArr;
            this.f12956f = cVarArr.length - 1;
        }

        private final void a() {
            int i10 = this.f12952b;
            int i11 = this.f12958h;
            if (i10 < i11) {
                if (i10 == 0) {
                    b();
                } else {
                    d(i11 - i10);
                }
            }
        }

        private final void b() {
            AbstractC1193n.y(this.f12955e, null, 0, 0, 6, null);
            this.f12956f = this.f12955e.length - 1;
            this.f12957g = 0;
            this.f12958h = 0;
        }

        private final int c(int i10) {
            return this.f12956f + 1 + i10;
        }

        private final int d(int i10) {
            int i11;
            int i12 = 0;
            if (i10 > 0) {
                int length = this.f12955e.length;
                while (true) {
                    length--;
                    i11 = this.f12956f;
                    if (length < i11 || i10 <= 0) {
                        break;
                    }
                    c cVar = this.f12955e[length];
                    p026bb.n.d(cVar);
                    int i13 = cVar.f12947c;
                    i10 -= i13;
                    this.f12958h -= i13;
                    this.f12957g--;
                    i12++;
                }
                c[] cVarArr = this.f12955e;
                System.arraycopy(cVarArr, i11 + 1, cVarArr, i11 + 1 + i12, this.f12957g);
                this.f12956f += i12;
            }
            return i12;
        }

        private final C1576k f(int i10) throws IOException {
            if (h(i10)) {
                return d.f12948a.c()[i10].f12945a;
            }
            int iC = c(i10 - d.f12948a.c().length);
            if (iC >= 0) {
                c[] cVarArr = this.f12955e;
                if (iC < cVarArr.length) {
                    c cVar = cVarArr[iC];
                    p026bb.n.d(cVar);
                    return cVar.f12945a;
                }
            }
            throw new IOException("Header index too large " + (i10 + 1));
        }

        private final void g(int i10, c cVar) {
            this.f12953c.add(cVar);
            int i11 = cVar.f12947c;
            if (i10 != -1) {
                c cVar2 = this.f12955e[c(i10)];
                p026bb.n.d(cVar2);
                i11 -= cVar2.f12947c;
            }
            int i12 = this.f12952b;
            if (i11 > i12) {
                b();
                return;
            }
            int iD = d((this.f12958h + i11) - i12);
            if (i10 == -1) {
                int i13 = this.f12957g + 1;
                c[] cVarArr = this.f12955e;
                if (i13 > cVarArr.length) {
                    c[] cVarArr2 = new c[cVarArr.length * 2];
                    System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                    this.f12956f = this.f12955e.length - 1;
                    this.f12955e = cVarArr2;
                }
                int i14 = this.f12956f;
                this.f12956f = i14 - 1;
                this.f12955e[i14] = cVar;
                this.f12957g++;
            } else {
                this.f12955e[i10 + c(i10) + iD] = cVar;
            }
            this.f12958h += i11;
        }

        private final boolean h(int i10) {
            return i10 >= 0 && i10 <= d.f12948a.c().length - 1;
        }

        private final int i() {
            return Ic.e.d(this.f12954d.readByte(), 255);
        }

        private final void l(int i10) throws IOException {
            if (h(i10)) {
                this.f12953c.add(d.f12948a.c()[i10]);
                return;
            }
            int iC = c(i10 - d.f12948a.c().length);
            if (iC >= 0) {
                c[] cVarArr = this.f12955e;
                if (iC < cVarArr.length) {
                    List list = this.f12953c;
                    c cVar = cVarArr[iC];
                    p026bb.n.d(cVar);
                    list.add(cVar);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i10 + 1));
        }

        private final void n(int i10) {
            g(-1, new c(f(i10), j()));
        }

        private final void o() {
            g(-1, new c(d.f12948a.a(j()), j()));
        }

        private final void p(int i10) throws IOException {
            this.f12953c.add(new c(f(i10), j()));
        }

        private final void q() throws IOException {
            this.f12953c.add(new c(d.f12948a.a(j()), j()));
        }

        public final List e() {
            List listU0 = AbstractC1199u.U0(this.f12953c);
            this.f12953c.clear();
            return listU0;
        }

        public final C1576k j() {
            int i10 = i();
            boolean z10 = (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128;
            long jM = m(i10, 127);
            if (!z10) {
                return this.f12954d.k0(jM);
            }
            C1573h c1573h = new C1573h();
            k.f13108a.b(this.f12954d, jM, c1573h);
            return c1573h.p0();
        }

        public final void k() throws IOException {
            while (!this.f12954d.t0()) {
                int iD = Ic.e.d(this.f12954d.readByte(), 255);
                if (iD == 128) {
                    throw new IOException("index == 0");
                }
                if ((iD & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
                    l(m(iD, 127) - 1);
                } else if (iD == 64) {
                    o();
                } else if ((iD & 64) == 64) {
                    n(m(iD, 63) - 1);
                } else if ((iD & 32) == 32) {
                    int iM = m(iD, 31);
                    this.f12952b = iM;
                    if (iM < 0 || iM > this.f12951a) {
                        throw new IOException("Invalid dynamic table size update " + this.f12952b);
                    }
                    a();
                } else if (iD == 16 || iD == 0) {
                    q();
                } else {
                    p(m(iD, 15) - 1);
                }
            }
        }

        public final int m(int i10, int i11) {
            int i12 = i10 & i11;
            if (i12 < i11) {
                return i12;
            }
            int i13 = 0;
            while (true) {
                int i14 = i();
                if ((i14 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 0) {
                    return i11 + (i14 << i13);
                }
                i11 += (i14 & 127) << i13;
                i13 += 7;
            }
        }

        public /* synthetic */ a(a0 a0Var, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(a0Var, i10, (i12 & 4) != 0 ? i10 : i11);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f12960b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final C1573h f12961c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f12962d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f12963e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f12964f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public c[] f12965g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f12966h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f12967i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f12968j;

        public b(int i10, boolean z10, C1573h c1573h) {
            p026bb.n.g(c1573h, "out");
            this.f12959a = i10;
            this.f12960b = z10;
            this.f12961c = c1573h;
            this.f12962d = Integer.MAX_VALUE;
            this.f12964f = i10;
            c[] cVarArr = new c[8];
            this.f12965g = cVarArr;
            this.f12966h = cVarArr.length - 1;
        }

        private final void a() {
            int i10 = this.f12964f;
            int i11 = this.f12968j;
            if (i10 < i11) {
                if (i10 == 0) {
                    b();
                } else {
                    c(i11 - i10);
                }
            }
        }

        private final void b() {
            AbstractC1193n.y(this.f12965g, null, 0, 0, 6, null);
            this.f12966h = this.f12965g.length - 1;
            this.f12967i = 0;
            this.f12968j = 0;
        }

        private final int c(int i10) {
            int i11;
            int i12 = 0;
            if (i10 > 0) {
                int length = this.f12965g.length;
                while (true) {
                    length--;
                    i11 = this.f12966h;
                    if (length < i11 || i10 <= 0) {
                        break;
                    }
                    c cVar = this.f12965g[length];
                    p026bb.n.d(cVar);
                    i10 -= cVar.f12947c;
                    int i13 = this.f12968j;
                    c cVar2 = this.f12965g[length];
                    p026bb.n.d(cVar2);
                    this.f12968j = i13 - cVar2.f12947c;
                    this.f12967i--;
                    i12++;
                }
                c[] cVarArr = this.f12965g;
                System.arraycopy(cVarArr, i11 + 1, cVarArr, i11 + 1 + i12, this.f12967i);
                c[] cVarArr2 = this.f12965g;
                int i14 = this.f12966h;
                Arrays.fill(cVarArr2, i14 + 1, i14 + 1 + i12, (Object) null);
                this.f12966h += i12;
            }
            return i12;
        }

        private final void d(c cVar) {
            int i10 = cVar.f12947c;
            int i11 = this.f12964f;
            if (i10 > i11) {
                b();
                return;
            }
            c((this.f12968j + i10) - i11);
            int i12 = this.f12967i + 1;
            c[] cVarArr = this.f12965g;
            if (i12 > cVarArr.length) {
                c[] cVarArr2 = new c[cVarArr.length * 2];
                System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                this.f12966h = this.f12965g.length - 1;
                this.f12965g = cVarArr2;
            }
            int i13 = this.f12966h;
            this.f12966h = i13 - 1;
            this.f12965g[i13] = cVar;
            this.f12967i++;
            this.f12968j += i10;
        }

        public final void e(int i10) {
            this.f12959a = i10;
            int iMin = Math.min(i10, 16384);
            int i11 = this.f12964f;
            if (i11 == iMin) {
                return;
            }
            if (iMin < i11) {
                this.f12962d = Math.min(this.f12962d, iMin);
            }
            this.f12963e = true;
            this.f12964f = iMin;
            a();
        }

        public final void f(C1576k c1576k) {
            p026bb.n.g(c1576k, "data");
            if (this.f12960b) {
                k kVar = k.f13108a;
                if (kVar.d(c1576k) < c1576k.J()) {
                    C1573h c1573h = new C1573h();
                    kVar.c(c1576k, c1573h);
                    C1576k c1576kP0 = c1573h.p0();
                    h(c1576kP0.J(), 127, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                    this.f12961c.S0(c1576kP0);
                    return;
                }
            }
            h(c1576k.J(), 127, 0);
            this.f12961c.S0(c1576k);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0077  */
        public final void g(List list) {
            int length;
            int length2;
            p026bb.n.g(list, "headerBlock");
            if (this.f12963e) {
                int i10 = this.f12962d;
                if (i10 < this.f12964f) {
                    h(i10, 31, 32);
                }
                this.f12963e = false;
                this.f12962d = Integer.MAX_VALUE;
                h(this.f12964f, 31, 32);
            }
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                c cVar = (c) list.get(i11);
                C1576k c1576kN = cVar.f12945a.N();
                C1576k c1576k = cVar.f12946b;
                d dVar = d.f12948a;
                Integer num = (Integer) dVar.b().get(c1576kN);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (2 > length2 || length2 >= 8) {
                        length = length2;
                        length2 = -1;
                    } else if (p026bb.n.c(dVar.c()[iIntValue].f12946b, c1576k)) {
                        length = length2;
                    } else if (p026bb.n.c(dVar.c()[length2].f12946b, c1576k)) {
                        length = length2;
                        length2 = iIntValue + 2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length2 == -1) {
                    int length3 = this.f12965g.length;
                    for (int i12 = this.f12966h + 1; i12 < length3; i12++) {
                        c cVar2 = this.f12965g[i12];
                        p026bb.n.d(cVar2);
                        if (p026bb.n.c(cVar2.f12945a, c1576kN)) {
                            c cVar3 = this.f12965g[i12];
                            p026bb.n.d(cVar3);
                            if (p026bb.n.c(cVar3.f12946b, c1576k)) {
                                length2 = d.f12948a.c().length + (i12 - this.f12966h);
                                break;
                            } else if (length == -1) {
                                length = (i12 - this.f12966h) + d.f12948a.c().length;
                            }
                        }
                    }
                }
                if (length2 != -1) {
                    h(length2, 127, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                } else if (length == -1) {
                    this.f12961c.writeByte(64);
                    f(c1576kN);
                    f(c1576k);
                    d(cVar);
                } else if (!c1576kN.K(c.f12939e) || p026bb.n.c(c.f12944j, c1576kN)) {
                    h(length, 63, 64);
                    f(c1576k);
                    d(cVar);
                } else {
                    h(length, 15, 0);
                    f(c1576k);
                }
            }
        }

        public final void h(int i10, int i11, int i12) {
            if (i10 < i11) {
                this.f12961c.writeByte(i10 | i12);
                return;
            }
            this.f12961c.writeByte(i12 | i11);
            int i13 = i10 - i11;
            while (i13 >= 128) {
                this.f12961c.writeByte(128 | (i13 & 127));
                i13 >>>= 7;
            }
            this.f12961c.writeByte(i13);
        }

        public /* synthetic */ b(int i10, boolean z10, C1573h c1573h, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? 4096 : i10, (i11 & 2) != 0 ? true : z10, c1573h);
        }
    }
}
