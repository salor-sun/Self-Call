package O2;

import D1.C0729k;
import D1.C0739v;
import G1.AbstractC0879a;
import G1.AbstractC0888j;
import G1.Y;
import android.util.SparseArray;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class p implements InterfaceC1217m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final G f12077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f12078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f12079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f12080d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f12084h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f12086j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private p102h2.O f12087k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f12088l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f12089m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f12091o;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean[] f12085i = new boolean[3];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w f12081e = new w(7, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final w f12082f = new w(8, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final w f12083g = new w(6, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f12090n = -9223372036854775807L;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final G1.H f12092p = new G1.H();

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p102h2.O f12093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f12094b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f12095c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final SparseArray f12096d = new SparseArray();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final SparseArray f12097e = new SparseArray();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final H1.j f12098f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private byte[] f12099g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f12100h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f12101i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f12102j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f12103k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private long f12104l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private a f12105m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private a f12106n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private boolean f12107o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private long f12108p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private long f12109q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f12110r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f12111s;

        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f12112a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f12113b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private H1.h.m f12114c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f12115d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private int f12116e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            private int f12117f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private int f12118g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            private boolean f12119h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private boolean f12120i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            private boolean f12121j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private boolean f12122k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            private int f12123l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            private int f12124m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            private int f12125n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            private int f12126o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private int f12127p;

            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public boolean c(a aVar) {
                int i10;
                int i11;
                int i12;
                boolean z10;
                if (!this.f12112a) {
                    return false;
                }
                if (!aVar.f12112a) {
                    return true;
                }
                H1.h.m mVar = (H1.h.m) AbstractC0879a.i(this.f12114c);
                H1.h.m mVar2 = (H1.h.m) AbstractC0879a.i(aVar.f12114c);
                return (this.f12117f == aVar.f12117f && this.f12118g == aVar.f12118g && this.f12119h == aVar.f12119h && (!this.f12120i || !aVar.f12120i || this.f12121j == aVar.f12121j) && (((i10 = this.f12115d) == (i11 = aVar.f12115d) || (i10 != 0 && i11 != 0)) && (((i12 = mVar.f6621n) != 0 || mVar2.f6621n != 0 || (this.f12124m == aVar.f12124m && this.f12125n == aVar.f12125n)) && ((i12 != 1 || mVar2.f6621n != 1 || (this.f12126o == aVar.f12126o && this.f12127p == aVar.f12127p)) && (z10 = this.f12122k) == aVar.f12122k && (!z10 || this.f12123l == aVar.f12123l))))) ? false : true;
            }

            public void b() {
                this.f12113b = false;
                this.f12112a = false;
            }

            public boolean d() {
                if (!this.f12113b) {
                    return false;
                }
                int i10 = this.f12116e;
                return i10 == 7 || i10 == 2;
            }

            public void e(H1.h.m mVar, int i10, int i11, int i12, int i13, boolean z10, boolean z11, boolean z12, boolean z13, int i14, int i15, int i16, int i17, int i18) {
                this.f12114c = mVar;
                this.f12115d = i10;
                this.f12116e = i11;
                this.f12117f = i12;
                this.f12118g = i13;
                this.f12119h = z10;
                this.f12120i = z11;
                this.f12121j = z12;
                this.f12122k = z13;
                this.f12123l = i14;
                this.f12124m = i15;
                this.f12125n = i16;
                this.f12126o = i17;
                this.f12127p = i18;
                this.f12112a = true;
                this.f12113b = true;
            }

            public void f(int i10) {
                this.f12116e = i10;
                this.f12113b = true;
            }
        }

        public b(p102h2.O o10, boolean z10, boolean z11) {
            this.f12093a = o10;
            this.f12094b = z10;
            this.f12095c = z11;
            this.f12105m = new a();
            this.f12106n = new a();
            byte[] bArr = new byte[IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT];
            this.f12099g = bArr;
            this.f12098f = new H1.j(bArr, 0, 0);
            g();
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
            long j10 = this.f12109q;
            if (j10 != -9223372036854775807L) {
                long j11 = this.f12102j;
                long j12 = this.f12108p;
                if (j11 == j12) {
                    return;
                }
                int i11 = (int) (j11 - j12);
                this.f12093a.a(j10, this.f12110r ? 1 : 0, i11, i10, null);
            }
        }

        private void h() {
            boolean zD = this.f12094b ? this.f12106n.d() : this.f12111s;
            boolean z10 = this.f12110r;
            int i10 = this.f12101i;
            boolean z11 = true;
            if (i10 != 5 && (!zD || i10 != 1)) {
                z11 = false;
            }
            this.f12110r = z10 | z11;
        }

        /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:53:0x0109  */
        /* JADX WARN: Code duplicated, block: B:54:0x010c  */
        /* JADX WARN: Code duplicated, block: B:56:0x0110  */
        /* JADX WARN: Code duplicated, block: B:59:0x011a  */
        /* JADX WARN: Code duplicated, block: B:60:0x0123  */
        /* JADX WARN: Code duplicated, block: B:63:0x0129  */
        /* JADX WARN: Code duplicated, block: B:66:0x0134  */
        /* JADX WARN: Code duplicated, block: B:76:0x0161  */
        public void a(byte[] bArr, int i10, int i11) {
            boolean z10;
            boolean z11;
            boolean zE;
            boolean z12;
            int i12;
            int i13;
            int i14;
            int iH;
            int i15;
            int iH2;
            int iF;
            if (this.f12103k) {
                int i16 = i11 - i10;
                byte[] bArr2 = this.f12099g;
                int length = bArr2.length;
                int i17 = this.f12100h;
                if (length < i17 + i16) {
                    this.f12099g = Arrays.copyOf(bArr2, (i17 + i16) * 2);
                }
                System.arraycopy(bArr, i10, this.f12099g, this.f12100h, i16);
                int i18 = this.f12100h + i16;
                this.f12100h = i18;
                this.f12098f.j(this.f12099g, 0, i18);
                if (this.f12098f.c(8)) {
                    this.f12098f.l();
                    int iF2 = this.f12098f.f(2);
                    this.f12098f.m(5);
                    if (this.f12098f.d()) {
                        this.f12098f.i();
                        if (this.f12098f.d()) {
                            int i19 = this.f12098f.i();
                            if (!this.f12095c) {
                                this.f12103k = false;
                                this.f12106n.f(i19);
                                return;
                            }
                            if (this.f12098f.d()) {
                                int i20 = this.f12098f.i();
                                if (this.f12097e.indexOfKey(i20) < 0) {
                                    this.f12103k = false;
                                    return;
                                }
                                H1.h.l lVar = (H1.h.l) this.f12097e.get(i20);
                                H1.h.m mVar = (H1.h.m) this.f12096d.get(lVar.f6606b);
                                if (mVar.f6618k) {
                                    if (!this.f12098f.c(2)) {
                                        return;
                                    } else {
                                        this.f12098f.m(2);
                                    }
                                }
                                if (this.f12098f.c(mVar.f6620m)) {
                                    int iF3 = this.f12098f.f(mVar.f6620m);
                                    if (!mVar.f6619l) {
                                        if (this.f12098f.c(1)) {
                                            boolean zE2 = this.f12098f.e();
                                            if (!zE2) {
                                                z10 = zE2;
                                                z11 = false;
                                            } else {
                                                if (!this.f12098f.c(1)) {
                                                    return;
                                                }
                                                z10 = zE2;
                                                z11 = true;
                                                zE = this.f12098f.e();
                                            }
                                            if (this.f12101i == 5) {
                                                z12 = true;
                                            } else {
                                                z12 = false;
                                            }
                                            if (z12) {
                                                i12 = 0;
                                            } else if (!this.f12098f.d()) {
                                                return;
                                            } else {
                                                i12 = this.f12098f.i();
                                            }
                                            i13 = mVar.f6621n;
                                            if (i13 != 0) {
                                                if (this.f12098f.c(mVar.f6622o)) {
                                                    iF = this.f12098f.f(mVar.f6622o);
                                                    if (lVar.f6607c || z10) {
                                                        i14 = iF;
                                                        iH = 0;
                                                    } else {
                                                        if (!this.f12098f.d()) {
                                                            return;
                                                        }
                                                        iH = this.f12098f.h();
                                                        i14 = iF;
                                                        i15 = 0;
                                                    }
                                                    iH2 = i15;
                                                    this.f12106n.e(mVar, iF2, i19, iF3, i20, z10, z11, zE, z12, i12, i14, iH, i15, iH2);
                                                    this.f12103k = false;
                                                }
                                                return;
                                            }
                                            if (i13 == 1 || mVar.f6623p) {
                                                i14 = 0;
                                                iH = 0;
                                            } else {
                                                if (!this.f12098f.d()) {
                                                    return;
                                                }
                                                int iH3 = this.f12098f.h();
                                                if (!lVar.f6607c || z10) {
                                                    i15 = iH3;
                                                    i14 = 0;
                                                    iH = 0;
                                                    iH2 = 0;
                                                } else {
                                                    if (!this.f12098f.d()) {
                                                        return;
                                                    }
                                                    iH2 = this.f12098f.h();
                                                    i15 = iH3;
                                                    i14 = 0;
                                                    iH = 0;
                                                }
                                            }
                                            this.f12106n.e(mVar, iF2, i19, iF3, i20, z10, z11, zE, z12, i12, i14, iH, i15, iH2);
                                            this.f12103k = false;
                                            i15 = iH;
                                            iH2 = i15;
                                            this.f12106n.e(mVar, iF2, i19, iF3, i20, z10, z11, zE, z12, i12, i14, iH, i15, iH2);
                                            this.f12103k = false;
                                        }
                                        return;
                                    }
                                    z10 = false;
                                    z11 = false;
                                    zE = z11;
                                    if (this.f12101i == 5) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z12) {
                                        i12 = 0;
                                    } else if (!this.f12098f.d()) {
                                        return;
                                    } else {
                                        i12 = this.f12098f.i();
                                    }
                                    i13 = mVar.f6621n;
                                    if (i13 != 0) {
                                        if (i13 == 1) {
                                        }
                                        i14 = 0;
                                        iH = 0;
                                    } else {
                                        if (this.f12098f.c(mVar.f6622o)) {
                                            return;
                                        }
                                        iF = this.f12098f.f(mVar.f6622o);
                                        if (lVar.f6607c) {
                                        }
                                        i14 = iF;
                                        iH = 0;
                                    }
                                    i15 = iH;
                                    iH2 = i15;
                                    this.f12106n.e(mVar, iF2, i19, iF3, i20, z10, z11, zE, z12, i12, i14, iH, i15, iH2);
                                    this.f12103k = false;
                                }
                            }
                        }
                    }
                }
            }
        }

        public boolean b(long j10, int i10, boolean z10) {
            if (this.f12101i == 9 || (this.f12095c && this.f12106n.c(this.f12105m))) {
                if (z10 && this.f12107o) {
                    d(i10 + ((int) (j10 - this.f12102j)));
                }
                this.f12108p = this.f12102j;
                this.f12109q = this.f12104l;
                this.f12110r = false;
                this.f12107o = true;
            }
            h();
            this.f12101i = 24;
            return this.f12110r;
        }

        public boolean c() {
            return this.f12095c;
        }

        public void e(H1.h.l lVar) {
            this.f12097e.append(lVar.f6605a, lVar);
        }

        public void f(H1.h.m mVar) {
            this.f12096d.append(mVar.f6611d, mVar);
        }

        public void g() {
            this.f12103k = false;
            this.f12107o = false;
            this.f12106n.b();
        }

        public void i(long j10, int i10, long j11, boolean z10) {
            this.f12101i = i10;
            this.f12104l = j11;
            this.f12102j = j10;
            this.f12111s = z10;
            if (!this.f12094b || i10 != 1) {
                if (!this.f12095c) {
                    return;
                }
                if (i10 != 5 && i10 != 1 && i10 != 2) {
                    return;
                }
            }
            a aVar = this.f12105m;
            this.f12105m = this.f12106n;
            this.f12106n = aVar;
            aVar.b();
            this.f12100h = 0;
            this.f12103k = true;
        }
    }

    public p(G g10, boolean z10, boolean z11, String str) {
        this.f12077a = g10;
        this.f12078b = z10;
        this.f12079c = z11;
        this.f12080d = str;
    }

    private void a() {
        AbstractC0879a.i(this.f12087k);
        Y.l(this.f12088l);
    }

    private void g(long j10, int i10, int i11, long j11) {
        if (!this.f12089m || this.f12088l.c()) {
            this.f12081e.b(i11);
            this.f12082f.b(i11);
            if (this.f12089m) {
                if (this.f12081e.c()) {
                    w wVar = this.f12081e;
                    H1.h.m mVarC = H1.h.C(wVar.f12232d, 3, wVar.f12233e);
                    this.f12077a.f(mVarC.f6627t);
                    this.f12088l.f(mVarC);
                    this.f12081e.d();
                } else if (this.f12082f.c()) {
                    w wVar2 = this.f12082f;
                    this.f12088l.e(H1.h.A(wVar2.f12232d, 3, wVar2.f12233e));
                    this.f12082f.d();
                }
            } else if (this.f12081e.c() && this.f12082f.c()) {
                ArrayList arrayList = new ArrayList();
                w wVar3 = this.f12081e;
                arrayList.add(Arrays.copyOf(wVar3.f12232d, wVar3.f12233e));
                w wVar4 = this.f12082f;
                arrayList.add(Arrays.copyOf(wVar4.f12232d, wVar4.f12233e));
                w wVar5 = this.f12081e;
                H1.h.m mVarC2 = H1.h.C(wVar5.f12232d, 3, wVar5.f12233e);
                w wVar6 = this.f12082f;
                H1.h.l lVarA = H1.h.A(wVar6.f12232d, 3, wVar6.f12233e);
                this.f12087k.e(new C0739v.b().j0(this.f12086j).W(this.f12080d).y0("video/avc").U(AbstractC0888j.f(mVarC2.f6608a, mVarC2.f6609b, mVarC2.f6610c)).F0(mVarC2.f6613f).h0(mVarC2.f6614g).V(new C0729k.b().d(mVarC2.f6624q).c(mVarC2.f6625r).e(mVarC2.f6626s).g(mVarC2.f6616i + 8).b(mVarC2.f6617j + 8).a()).u0(mVarC2.f6615h).k0(arrayList).p0(mVarC2.f6627t).P());
                this.f12089m = true;
                this.f12077a.f(mVarC2.f6627t);
                this.f12088l.f(mVarC2);
                this.f12088l.e(lVarA);
                this.f12081e.d();
                this.f12082f.d();
            }
        }
        if (this.f12083g.b(i11)) {
            w wVar7 = this.f12083g;
            this.f12092p.Z(this.f12083g.f12232d, H1.h.L(wVar7.f12232d, wVar7.f12233e));
            this.f12092p.b0(4);
            this.f12077a.c(j11, this.f12092p);
        }
        if (this.f12088l.b(j10, i10, this.f12089m)) {
            this.f12091o = false;
        }
    }

    private void h(byte[] bArr, int i10, int i11) {
        if (!this.f12089m || this.f12088l.c()) {
            this.f12081e.a(bArr, i10, i11);
            this.f12082f.a(bArr, i10, i11);
        }
        this.f12083g.a(bArr, i10, i11);
        this.f12088l.a(bArr, i10, i11);
    }

    private void i(long j10, int i10, long j11) {
        if (!this.f12089m || this.f12088l.c()) {
            this.f12081e.e(i10);
            this.f12082f.e(i10);
        }
        this.f12083g.e(i10);
        this.f12088l.i(j10, i10, j11, this.f12091o);
    }

    @Override // O2.InterfaceC1217m
    public void b(G1.H h10) {
        int i10;
        a();
        int iG = h10.g();
        int iJ = h10.j();
        byte[] bArrF = h10.f();
        this.f12084h += (long) h10.a();
        this.f12087k.c(h10, h10.a());
        while (true) {
            int iE = H1.h.e(bArrF, iG, iJ, this.f12085i);
            if (iE == iJ) {
                h(bArrF, iG, iJ);
                return;
            }
            int iJ2 = H1.h.j(bArrF, iE);
            if (iE <= 0 || bArrF[iE - 1] != 0) {
                i10 = 3;
            } else {
                iE--;
                i10 = 4;
            }
            int i11 = iE;
            int i12 = i10;
            int i13 = i11 - iG;
            if (i13 > 0) {
                h(bArrF, iG, i11);
            }
            int i14 = iJ - i11;
            long j10 = this.f12084h - ((long) i14);
            g(j10, i14, i13 < 0 ? -i13 : 0, this.f12090n);
            i(j10, iJ2, this.f12090n);
            iG = i11 + i12;
        }
    }

    @Override // O2.InterfaceC1217m
    public void c() {
        this.f12084h = 0L;
        this.f12091o = false;
        this.f12090n = -9223372036854775807L;
        H1.h.c(this.f12085i);
        this.f12081e.d();
        this.f12082f.d();
        this.f12083g.d();
        this.f12077a.b();
        b bVar = this.f12088l;
        if (bVar != null) {
            bVar.g();
        }
    }

    @Override // O2.InterfaceC1217m
    public void d(boolean z10) {
        a();
        if (z10) {
            this.f12077a.e();
            g(this.f12084h, 0, 0, this.f12090n);
            i(this.f12084h, 9, this.f12090n);
            g(this.f12084h, 0, 0, this.f12090n);
        }
    }

    @Override // O2.InterfaceC1217m
    public void e(p102h2.r rVar, L.d dVar) {
        dVar.a();
        this.f12086j = dVar.b();
        p102h2.O oF = rVar.f(dVar.c(), 2);
        this.f12087k = oF;
        this.f12088l = new b(oF, this.f12078b, this.f12079c);
        this.f12077a.d(rVar, dVar);
    }

    @Override // O2.InterfaceC1217m
    public void f(long j10, int i10) {
        this.f12090n = j10;
        this.f12091o |= (i10 & 2) != 0;
    }
}
