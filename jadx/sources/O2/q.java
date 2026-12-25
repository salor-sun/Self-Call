package O2;

import D1.C0729k;
import D1.C0739v;
import G1.AbstractC0879a;
import G1.AbstractC0888j;
import G1.Y;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class q implements InterfaceC1217m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G f12128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f12130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p102h2.O f12131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f12132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f12133f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f12140m;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean[] f12134g = new boolean[3];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w f12135h = new w(32, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final w f12136i = new w(33, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final w f12137j = new w(34, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final w f12138k = new w(39, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final w f12139l = new w(40, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f12141n = -9223372036854775807L;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final G1.H f12142o = new G1.H();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p102h2.O f12143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f12144b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f12145c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f12146d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f12147e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f12148f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f12149g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f12150h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f12151i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f12152j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f12153k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f12154l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f12155m;

        public a(p102h2.O o10) {
            this.f12143a = o10;
        }

        private static boolean b(int i10) {
            return (32 <= i10 && i10 <= 35) || i10 == 39;
        }

        private static boolean c(int i10) {
            return i10 < 32 || i10 == 40;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        private void d(int i10) {
            long j10 = this.f12154l;
            if (j10 != -9223372036854775807L) {
                long j11 = this.f12144b;
                long j12 = this.f12153k;
                if (j11 == j12) {
                    return;
                }
                int i11 = (int) (j11 - j12);
                this.f12143a.a(j10, this.f12155m ? 1 : 0, i11, i10, null);
            }
        }

        public void a(long j10, int i10, boolean z10) {
            if (this.f12152j && this.f12149g) {
                this.f12155m = this.f12145c;
                this.f12152j = false;
            } else if (this.f12150h || this.f12149g) {
                if (z10 && this.f12151i) {
                    d(i10 + ((int) (j10 - this.f12144b)));
                }
                this.f12153k = this.f12144b;
                this.f12154l = this.f12147e;
                this.f12155m = this.f12145c;
                this.f12151i = true;
            }
        }

        public void e(byte[] bArr, int i10, int i11) {
            if (this.f12148f) {
                int i12 = this.f12146d;
                int i13 = (i10 + 2) - i12;
                if (i13 >= i11) {
                    this.f12146d = i12 + (i11 - i10);
                } else {
                    this.f12149g = (bArr[i13] & 128) != 0;
                    this.f12148f = false;
                }
            }
        }

        public void f() {
            this.f12148f = false;
            this.f12149g = false;
            this.f12150h = false;
            this.f12151i = false;
            this.f12152j = false;
        }

        public void g(long j10, int i10, int i11, long j11, boolean z10) {
            this.f12149g = false;
            this.f12150h = false;
            this.f12147e = j11;
            this.f12146d = 0;
            this.f12144b = j10;
            if (!c(i11)) {
                if (this.f12151i && !this.f12152j) {
                    if (z10) {
                        d(i10);
                    }
                    this.f12151i = false;
                }
                if (b(i11)) {
                    this.f12150h = !this.f12152j;
                    this.f12152j = true;
                }
            }
            boolean z11 = i11 >= 16 && i11 <= 21;
            this.f12145c = z11;
            this.f12148f = z11 || i11 <= 9;
        }
    }

    public q(G g10, String str) {
        this.f12128a = g10;
        this.f12129b = str;
    }

    private void a() {
        AbstractC0879a.i(this.f12131d);
        Y.l(this.f12132e);
    }

    private void g(long j10, int i10, int i11, long j11) {
        this.f12132e.a(j10, i10, this.f12133f);
        if (!this.f12133f) {
            this.f12135h.b(i11);
            this.f12136i.b(i11);
            this.f12137j.b(i11);
            if (this.f12135h.c() && this.f12136i.c() && this.f12137j.c()) {
                C0739v c0739vI = i(this.f12130c, this.f12135h, this.f12136i, this.f12137j, this.f12129b);
                this.f12131d.e(c0739vI);
                p009a8.l.o(c0739vI.f3359q != -1);
                this.f12128a.f(c0739vI.f3359q);
                this.f12133f = true;
            }
        }
        if (this.f12138k.b(i11)) {
            w wVar = this.f12138k;
            this.f12142o.Z(this.f12138k.f12232d, H1.h.L(wVar.f12232d, wVar.f12233e));
            this.f12142o.c0(5);
            this.f12128a.c(j11, this.f12142o);
        }
        if (this.f12139l.b(i11)) {
            w wVar2 = this.f12139l;
            this.f12142o.Z(this.f12139l.f12232d, H1.h.L(wVar2.f12232d, wVar2.f12233e));
            this.f12142o.c0(5);
            this.f12128a.c(j11, this.f12142o);
        }
    }

    private void h(byte[] bArr, int i10, int i11) {
        this.f12132e.e(bArr, i10, i11);
        if (!this.f12133f) {
            this.f12135h.a(bArr, i10, i11);
            this.f12136i.a(bArr, i10, i11);
            this.f12137j.a(bArr, i10, i11);
        }
        this.f12138k.a(bArr, i10, i11);
        this.f12139l.a(bArr, i10, i11);
    }

    private static C0739v i(String str, w wVar, w wVar2, w wVar3, String str2) {
        int i10 = wVar.f12233e;
        byte[] bArr = new byte[wVar2.f12233e + i10 + wVar3.f12233e];
        System.arraycopy(wVar.f12232d, 0, bArr, 0, i10);
        System.arraycopy(wVar2.f12232d, 0, bArr, wVar.f12233e, wVar2.f12233e);
        System.arraycopy(wVar3.f12232d, 0, bArr, wVar.f12233e + wVar2.f12233e, wVar3.f12233e);
        H1.h.C0084h c0084hU = H1.h.u(wVar2.f12232d, 3, wVar2.f12233e, null);
        H1.h.c cVar = c0084hU.f6581c;
        return new C0739v.b().j0(str).W(str2).y0("video/hevc").U(cVar != null ? AbstractC0888j.h(cVar.f6555a, cVar.f6556b, cVar.f6557c, cVar.f6558d, cVar.f6559e, cVar.f6560f) : null).F0(c0084hU.f6586h).h0(c0084hU.f6587i).b0(c0084hU.f6588j).a0(c0084hU.f6589k).V(new C0729k.b().d(c0084hU.f6592n).c(c0084hU.f6593o).e(c0084hU.f6594p).g(c0084hU.f6583e + 8).b(c0084hU.f6584f + 8).a()).u0(c0084hU.f6590l).p0(c0084hU.f6591m).q0(c0084hU.f6580b + 1).k0(Collections.singletonList(bArr)).P();
    }

    private void j(long j10, int i10, int i11, long j11) {
        this.f12132e.g(j10, i10, i11, j11, this.f12133f);
        if (!this.f12133f) {
            this.f12135h.e(i11);
            this.f12136i.e(i11);
            this.f12137j.e(i11);
        }
        this.f12138k.e(i11);
        this.f12139l.e(i11);
    }

    @Override // O2.InterfaceC1217m
    public void b(G1.H h10) {
        int i10;
        a();
        while (h10.a() > 0) {
            int iG = h10.g();
            int iJ = h10.j();
            byte[] bArrF = h10.f();
            this.f12140m += (long) h10.a();
            this.f12131d.c(h10, h10.a());
            while (iG < iJ) {
                int iE = H1.h.e(bArrF, iG, iJ, this.f12134g);
                if (iE == iJ) {
                    h(bArrF, iG, iJ);
                    return;
                }
                int i11 = H1.h.i(bArrF, iE);
                if (iE <= 0 || bArrF[iE - 1] != 0) {
                    i10 = 3;
                } else {
                    iE--;
                    i10 = 4;
                }
                int i12 = iE;
                int i13 = i10;
                int i14 = i12 - iG;
                if (i14 > 0) {
                    h(bArrF, iG, i12);
                }
                int i15 = iJ - i12;
                long j10 = this.f12140m - ((long) i15);
                g(j10, i15, i14 < 0 ? -i14 : 0, this.f12141n);
                j(j10, i15, i11, this.f12141n);
                iG = i12 + i13;
            }
        }
    }

    @Override // O2.InterfaceC1217m
    public void c() {
        this.f12140m = 0L;
        this.f12141n = -9223372036854775807L;
        H1.h.c(this.f12134g);
        this.f12135h.d();
        this.f12136i.d();
        this.f12137j.d();
        this.f12138k.d();
        this.f12139l.d();
        this.f12128a.b();
        a aVar = this.f12132e;
        if (aVar != null) {
            aVar.f();
        }
    }

    @Override // O2.InterfaceC1217m
    public void d(boolean z10) {
        a();
        if (z10) {
            this.f12128a.e();
            g(this.f12140m, 0, 0, this.f12141n);
            j(this.f12140m, 0, 48, this.f12141n);
        }
    }

    @Override // O2.InterfaceC1217m
    public void e(p102h2.r rVar, L.d dVar) {
        dVar.a();
        this.f12130c = dVar.b();
        p102h2.O oF = rVar.f(dVar.c(), 2);
        this.f12131d = oF;
        this.f12132e = new a(oF);
        this.f12128a.d(rVar, dVar);
    }

    @Override // O2.InterfaceC1217m
    public void f(long j10, int i10) {
        this.f12141n = j10;
    }
}
