package p130j2;

import D1.C0739v;
import D1.I;
import E2.r;
import E2.s;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.H;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.util.ArrayList;
import p023b8.Y;
import p102h2.G;
import p102h2.InterfaceC2472p;
import p102h2.InterfaceC2473q;
import p102h2.J;
import p102h2.O;

/* JADX INFO: loaded from: classes.dex */
public final class b implements InterfaceC2472p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H f37974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f37975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f37976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r.a f37977d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f37978e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p102h2.r f37979f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p130j2.c f37980g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f37981h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private e[] f37982i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f37983j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private e f37984k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f37985l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f37986m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f37987n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f37988o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f37989p;

    /* JADX INFO: renamed from: j2.b$b, reason: collision with other inner class name */
    private class C0493b implements J {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f37990a;

        public C0493b(long j10) {
            this.f37990a = j10;
        }

        @Override // p102h2.J
        public J.a f(long j10) {
            J.a aVarI = b.this.f37982i[0].i(j10);
            for (int i10 = 1; i10 < b.this.f37982i.length; i10++) {
                J.a aVarI2 = b.this.f37982i[i10].i(j10);
                if (aVarI2.f36865a.f36871b < aVarI.f36865a.f36871b) {
                    aVarI = aVarI2;
                }
            }
            return aVarI;
        }

        @Override // p102h2.J
        public boolean j() {
            return true;
        }

        @Override // p102h2.J
        public long m() {
            return this.f37990a;
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f37993b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f37994c;

        private c() {
        }

        public void a(H h10) {
            this.f37992a = h10.z();
            this.f37993b = h10.z();
            this.f37994c = 0;
        }

        public void b(H h10) throws D1.J {
            a(h10);
            if (this.f37992a == 1414744396) {
                this.f37994c = h10.z();
                return;
            }
            throw D1.J.a("LIST expected, found: " + this.f37992a, null);
        }
    }

    public b(int i10, r.a aVar) {
        this.f37977d = aVar;
        this.f37976c = (i10 & 1) == 0;
        this.f37974a = new H(12);
        this.f37975b = new c();
        this.f37979f = new G();
        this.f37982i = new e[0];
        this.f37986m = -1L;
        this.f37987n = -1L;
        this.f37985l = -1;
        this.f37981h = -9223372036854775807L;
    }

    private static void e(InterfaceC2473q interfaceC2473q) {
        if ((interfaceC2473q.getPosition() & 1) == 1) {
            interfaceC2473q.m(1);
        }
    }

    private e f(int i10) {
        for (e eVar : this.f37982i) {
            if (eVar.j(i10)) {
                return eVar;
            }
        }
        return null;
    }

    private void i(H h10) throws D1.J {
        f fVarC = f.c(1819436136, h10);
        if (fVarC.getType() != 1819436136) {
            throw D1.J.a("Unexpected header list type " + fVarC.getType(), null);
        }
        p130j2.c cVar = (p130j2.c) fVarC.b(p130j2.c.class);
        if (cVar == null) {
            throw D1.J.a("AviHeader not found", null);
        }
        this.f37980g = cVar;
        this.f37981h = ((long) cVar.f37997c) * ((long) cVar.f37995a);
        ArrayList arrayList = new ArrayList();
        Y it = fVarC.f38020a.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            p130j2.a aVar = (p130j2.a) it.next();
            if (aVar.getType() == 1819440243) {
                int i11 = i10 + 1;
                e eVarM = m((f) aVar, i10);
                if (eVarM != null) {
                    arrayList.add(eVarM);
                }
                i10 = i11;
            }
        }
        this.f37982i = (e[]) arrayList.toArray(new e[0]);
        this.f37979f.r();
    }

    private void j(H h10) {
        int i10;
        long jL = l(h10);
        while (true) {
            if (h10.a() < 16) {
                break;
            }
            int iZ = h10.z();
            int iZ2 = h10.z();
            long jZ = ((long) h10.z()) + jL;
            h10.c0(4);
            e eVarF = f(iZ);
            if (eVarF != null) {
                eVarF.b(jZ, (iZ2 & 16) == 16);
            }
        }
        for (e eVar : this.f37982i) {
            eVar.c();
        }
        this.f37989p = true;
        if (this.f37982i.length == 0) {
            this.f37979f.g(new J.b(this.f37981h));
        } else {
            this.f37979f.g(new C0493b(this.f37981h));
        }
    }

    private long l(H h10) {
        if (h10.a() < 16) {
            return 0L;
        }
        int iG = h10.g();
        h10.c0(8);
        long jZ = h10.z();
        long j10 = this.f37986m;
        long j11 = jZ <= j10 ? j10 + 8 : 0L;
        h10.b0(iG);
        return j11;
    }

    private e m(f fVar, int i10) {
        d dVar = (d) fVar.b(d.class);
        g gVar = (g) fVar.b(g.class);
        if (dVar == null) {
            AbstractC0899v.i("AviExtractor", "Missing Stream Header");
            return null;
        }
        if (gVar == null) {
            AbstractC0899v.i("AviExtractor", "Missing Stream Format");
            return null;
        }
        long jA = dVar.a();
        C0739v c0739v = gVar.f38022a;
        C0739v.b bVarB = c0739v.b();
        bVarB.i0(i10);
        int i11 = dVar.f38004f;
        if (i11 != 0) {
            bVarB.o0(i11);
        }
        h hVar = (h) fVar.b(h.class);
        if (hVar != null) {
            bVarB.l0(hVar.f38023a);
        }
        int iK = I.k(c0739v.f3357o);
        if (iK != 1 && iK != 2) {
            return null;
        }
        O oF = this.f37979f.f(i10, iK);
        oF.e(bVarB.P());
        oF.f(jA);
        this.f37981h = Math.max(this.f37981h, jA);
        return new e(i10, dVar, oF);
    }

    private int o(InterfaceC2473q interfaceC2473q) {
        if (interfaceC2473q.getPosition() >= this.f37987n) {
            return -1;
        }
        e eVar = this.f37984k;
        if (eVar == null) {
            e(interfaceC2473q);
            interfaceC2473q.o(this.f37974a.f(), 0, 12);
            this.f37974a.b0(0);
            int iZ = this.f37974a.z();
            if (iZ == 1414744396) {
                this.f37974a.b0(8);
                interfaceC2473q.m(this.f37974a.z() != 1769369453 ? 8 : 12);
                interfaceC2473q.d();
                return 0;
            }
            int iZ2 = this.f37974a.z();
            if (iZ == 1263424842) {
                this.f37983j = interfaceC2473q.getPosition() + ((long) iZ2) + 8;
                return 0;
            }
            interfaceC2473q.m(8);
            interfaceC2473q.d();
            e eVarF = f(iZ);
            if (eVarF == null) {
                this.f37983j = interfaceC2473q.getPosition() + ((long) iZ2);
                return 0;
            }
            eVarF.n(iZ2);
            this.f37984k = eVarF;
        } else if (eVar.m(interfaceC2473q)) {
            this.f37984k = null;
        }
        return 0;
    }

    private boolean p(InterfaceC2473q interfaceC2473q, p102h2.I i10) {
        boolean z10;
        if (this.f37983j != -1) {
            long position = interfaceC2473q.getPosition();
            long j10 = this.f37983j;
            if (j10 < position || j10 > 262144 + position) {
                i10.f36864a = j10;
                z10 = true;
            } else {
                interfaceC2473q.m((int) (j10 - position));
                z10 = false;
            }
        } else {
            z10 = false;
        }
        this.f37983j = -1L;
        return z10;
    }

    @Override // p102h2.InterfaceC2472p
    public void b(long j10, long j11) {
        this.f37983j = -1L;
        this.f37984k = null;
        for (e eVar : this.f37982i) {
            eVar.o(j10);
        }
        if (j10 != 0) {
            this.f37978e = 6;
        } else if (this.f37982i.length == 0) {
            this.f37978e = 0;
        } else {
            this.f37978e = 3;
        }
    }

    @Override // p102h2.InterfaceC2472p
    public void d(p102h2.r rVar) {
        this.f37978e = 0;
        if (this.f37976c) {
            rVar = new s(rVar, this.f37977d);
        }
        this.f37979f = rVar;
        this.f37983j = -1L;
    }

    @Override // p102h2.InterfaceC2472p
    public boolean g(InterfaceC2473q interfaceC2473q) {
        interfaceC2473q.o(this.f37974a.f(), 0, 12);
        this.f37974a.b0(0);
        if (this.f37974a.z() != 1179011410) {
            return false;
        }
        this.f37974a.c0(4);
        return this.f37974a.z() == 541677121;
    }

    @Override // p102h2.InterfaceC2472p
    public int n(InterfaceC2473q interfaceC2473q, p102h2.I i10) throws D1.J {
        if (p(interfaceC2473q, i10)) {
            return 1;
        }
        switch (this.f37978e) {
            case BuildConfig.EXOPACKAGE_FLAGS /* 0 */:
                if (!g(interfaceC2473q)) {
                    throw D1.J.a("AVI Header List not found", null);
                }
                interfaceC2473q.m(12);
                this.f37978e = 1;
                return 0;
            case 1:
                interfaceC2473q.readFully(this.f37974a.f(), 0, 12);
                this.f37974a.b0(0);
                this.f37975b.b(this.f37974a);
                c cVar = this.f37975b;
                if (cVar.f37994c == 1819436136) {
                    this.f37985l = cVar.f37993b;
                    this.f37978e = 2;
                    return 0;
                }
                throw D1.J.a("hdrl expected, found: " + this.f37975b.f37994c, null);
            case 2:
                int i11 = this.f37985l - 4;
                H h10 = new H(i11);
                interfaceC2473q.readFully(h10.f(), 0, i11);
                i(h10);
                this.f37978e = 3;
                return 0;
            case 3:
                if (this.f37986m != -1) {
                    long position = interfaceC2473q.getPosition();
                    long j10 = this.f37986m;
                    if (position != j10) {
                        this.f37983j = j10;
                        return 0;
                    }
                }
                interfaceC2473q.o(this.f37974a.f(), 0, 12);
                interfaceC2473q.d();
                this.f37974a.b0(0);
                this.f37975b.a(this.f37974a);
                int iZ = this.f37974a.z();
                int i12 = this.f37975b.f37992a;
                if (i12 == 1179011410) {
                    interfaceC2473q.m(12);
                    return 0;
                }
                if (i12 != 1414744396 || iZ != 1769369453) {
                    this.f37983j = interfaceC2473q.getPosition() + ((long) this.f37975b.f37993b) + 8;
                    return 0;
                }
                long position2 = interfaceC2473q.getPosition();
                this.f37986m = position2;
                this.f37987n = position2 + ((long) this.f37975b.f37993b) + 8;
                if (!this.f37989p) {
                    if (((p130j2.c) AbstractC0879a.e(this.f37980g)).a()) {
                        this.f37978e = 4;
                        this.f37983j = this.f37987n;
                        return 0;
                    }
                    this.f37979f.g(new J.b(this.f37981h));
                    this.f37989p = true;
                }
                this.f37983j = interfaceC2473q.getPosition() + 12;
                this.f37978e = 6;
                return 0;
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                interfaceC2473q.readFully(this.f37974a.f(), 0, 8);
                this.f37974a.b0(0);
                int iZ2 = this.f37974a.z();
                int iZ3 = this.f37974a.z();
                if (iZ2 == 829973609) {
                    this.f37978e = 5;
                    this.f37988o = iZ3;
                } else {
                    this.f37983j = interfaceC2473q.getPosition() + ((long) iZ3);
                }
                return 0;
            case 5:
                H h11 = new H(this.f37988o);
                interfaceC2473q.readFully(h11.f(), 0, this.f37988o);
                j(h11);
                this.f37978e = 6;
                this.f37983j = this.f37986m;
                return 0;
            case 6:
                return o(interfaceC2473q);
            default:
                throw new AssertionError();
        }
    }

    @Override // p102h2.InterfaceC2472p
    public void a() {
    }
}
