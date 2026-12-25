package O2;

import D1.C0739v;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.Y;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: O2.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1219o implements InterfaceC1217m {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float[] f12050m = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O f12051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final G1.H f12053c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final w f12056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f12057g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f12058h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f12059i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private p102h2.O f12060j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f12061k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean[] f12054d = new boolean[4];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f12055e = new a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f12062l = -9223372036854775807L;

    /* JADX INFO: renamed from: O2.o$a */
    private static final class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final byte[] f12063f = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f12064a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f12065b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12066c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f12067d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public byte[] f12068e;

        public a(int i10) {
            this.f12068e = new byte[i10];
        }

        public void a(byte[] bArr, int i10, int i11) {
            if (this.f12064a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f12068e;
                int length = bArr2.length;
                int i13 = this.f12066c;
                if (length < i13 + i12) {
                    this.f12068e = Arrays.copyOf(bArr2, (i13 + i12) * 2);
                }
                System.arraycopy(bArr, i10, this.f12068e, this.f12066c, i12);
                this.f12066c += i12;
            }
        }

        public boolean b(int i10, int i11) {
            int i12 = this.f12065b;
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 != 3) {
                            if (i12 != 4) {
                                throw new IllegalStateException();
                            }
                            if (i10 == 179 || i10 == 181) {
                                this.f12066c -= i11;
                                this.f12064a = false;
                                return true;
                            }
                        } else if ((i10 & 240) != 32) {
                            AbstractC0899v.i("H263Reader", "Unexpected start code value");
                            c();
                        } else {
                            this.f12067d = this.f12066c;
                            this.f12065b = 4;
                        }
                    } else if (i10 > 31) {
                        AbstractC0899v.i("H263Reader", "Unexpected start code value");
                        c();
                    } else {
                        this.f12065b = 3;
                    }
                } else if (i10 != 181) {
                    AbstractC0899v.i("H263Reader", "Unexpected start code value");
                    c();
                } else {
                    this.f12065b = 2;
                }
            } else if (i10 == 176) {
                this.f12065b = 1;
                this.f12064a = true;
            }
            byte[] bArr = f12063f;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void c() {
            this.f12064a = false;
            this.f12066c = 0;
            this.f12065b = 0;
        }
    }

    /* JADX INFO: renamed from: O2.o$b */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p102h2.O f12069a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f12070b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f12071c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f12072d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f12073e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f12074f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f12075g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f12076h;

        public b(p102h2.O o10) {
            this.f12069a = o10;
        }

        public void a(byte[] bArr, int i10, int i11) {
            if (this.f12071c) {
                int i12 = this.f12074f;
                int i13 = (i10 + 1) - i12;
                if (i13 >= i11) {
                    this.f12074f = i12 + (i11 - i10);
                } else {
                    this.f12072d = ((bArr[i13] & 192) >> 6) == 0;
                    this.f12071c = false;
                }
            }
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
        public void b(long j10, int i10, boolean z10) {
            AbstractC0879a.g(this.f12076h != -9223372036854775807L);
            if (this.f12073e == 182 && z10 && this.f12070b) {
                this.f12069a.a(this.f12076h, this.f12072d ? 1 : 0, (int) (j10 - this.f12075g), i10, null);
            }
            if (this.f12073e != 179) {
                this.f12075g = j10;
            }
        }

        public void c(int i10, long j10) {
            this.f12073e = i10;
            this.f12072d = false;
            this.f12070b = i10 == 182 || i10 == 179;
            this.f12071c = i10 == 182;
            this.f12074f = 0;
            this.f12076h = j10;
        }

        public void d() {
            this.f12070b = false;
            this.f12071c = false;
            this.f12072d = false;
            this.f12073e = -1;
        }
    }

    C1219o(O o10, String str) {
        this.f12051a = o10;
        this.f12052b = str;
        if (o10 != null) {
            this.f12056f = new w(178, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            this.f12053c = new G1.H();
        } else {
            this.f12056f = null;
            this.f12053c = null;
        }
    }

    private static C0739v a(a aVar, int i10, String str, String str2) {
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f12068e, aVar.f12066c);
        G1.G g10 = new G1.G(bArrCopyOf);
        g10.s(i10);
        g10.s(4);
        g10.q();
        g10.r(8);
        if (g10.g()) {
            g10.r(4);
            g10.r(3);
        }
        int iH = g10.h(4);
        float f10 = 1.0f;
        if (iH == 15) {
            int iH2 = g10.h(8);
            int iH3 = g10.h(8);
            if (iH3 == 0) {
                AbstractC0899v.i("H263Reader", "Invalid aspect ratio");
            } else {
                f10 = iH2 / iH3;
            }
        } else {
            float[] fArr = f12050m;
            if (iH < fArr.length) {
                f10 = fArr[iH];
            } else {
                AbstractC0899v.i("H263Reader", "Invalid aspect ratio");
            }
        }
        if (g10.g()) {
            g10.r(2);
            g10.r(1);
            if (g10.g()) {
                g10.r(15);
                g10.q();
                g10.r(15);
                g10.q();
                g10.r(15);
                g10.q();
                g10.r(3);
                g10.r(11);
                g10.q();
                g10.r(15);
                g10.q();
            }
        }
        if (g10.h(2) != 0) {
            AbstractC0899v.i("H263Reader", "Unhandled video object layer shape");
        }
        g10.q();
        int iH4 = g10.h(16);
        g10.q();
        if (g10.g()) {
            if (iH4 == 0) {
                AbstractC0899v.i("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i11 = 0;
                for (int i12 = iH4 - 1; i12 > 0; i12 >>= 1) {
                    i11++;
                }
                g10.r(i11);
            }
        }
        g10.q();
        int iH5 = g10.h(13);
        g10.q();
        int iH6 = g10.h(13);
        g10.q();
        g10.q();
        return new C0739v.b().j0(str).W(str2).y0("video/mp4v-es").F0(iH5).h0(iH6).u0(f10).k0(Collections.singletonList(bArrCopyOf)).P();
    }

    @Override // O2.InterfaceC1217m
    public void b(G1.H h10) {
        AbstractC0879a.i(this.f12057g);
        AbstractC0879a.i(this.f12060j);
        int iG = h10.g();
        int iJ = h10.j();
        byte[] bArrF = h10.f();
        this.f12058h += (long) h10.a();
        this.f12060j.c(h10, h10.a());
        while (true) {
            int iE = H1.h.e(bArrF, iG, iJ, this.f12054d);
            if (iE == iJ) {
                break;
            }
            int i10 = iE + 3;
            int i11 = h10.f()[i10] & 255;
            int i12 = iE - iG;
            int i13 = 0;
            if (!this.f12061k) {
                if (i12 > 0) {
                    this.f12055e.a(bArrF, iG, iE);
                }
                if (this.f12055e.b(i11, i12 < 0 ? -i12 : 0)) {
                    p102h2.O o10 = this.f12060j;
                    a aVar = this.f12055e;
                    o10.e(a(aVar, aVar.f12067d, (String) AbstractC0879a.e(this.f12059i), this.f12052b));
                    this.f12061k = true;
                }
            }
            this.f12057g.a(bArrF, iG, iE);
            w wVar = this.f12056f;
            if (wVar != null) {
                if (i12 > 0) {
                    wVar.a(bArrF, iG, iE);
                } else {
                    i13 = -i12;
                }
                if (this.f12056f.b(i13)) {
                    w wVar2 = this.f12056f;
                    ((G1.H) Y.l(this.f12053c)).Z(this.f12056f.f12232d, H1.h.L(wVar2.f12232d, wVar2.f12233e));
                    ((O) Y.l(this.f12051a)).b(this.f12062l, this.f12053c);
                }
                if (i11 == 178 && h10.f()[iE + 2] == 1) {
                    this.f12056f.e(i11);
                }
            }
            int i14 = iJ - iE;
            this.f12057g.b(this.f12058h - ((long) i14), i14, this.f12061k);
            this.f12057g.c(i11, this.f12062l);
            iG = i10;
        }
        if (!this.f12061k) {
            this.f12055e.a(bArrF, iG, iJ);
        }
        this.f12057g.a(bArrF, iG, iJ);
        w wVar3 = this.f12056f;
        if (wVar3 != null) {
            wVar3.a(bArrF, iG, iJ);
        }
    }

    @Override // O2.InterfaceC1217m
    public void c() {
        H1.h.c(this.f12054d);
        this.f12055e.c();
        b bVar = this.f12057g;
        if (bVar != null) {
            bVar.d();
        }
        w wVar = this.f12056f;
        if (wVar != null) {
            wVar.d();
        }
        this.f12058h = 0L;
        this.f12062l = -9223372036854775807L;
    }

    @Override // O2.InterfaceC1217m
    public void d(boolean z10) {
        AbstractC0879a.i(this.f12057g);
        if (z10) {
            this.f12057g.b(this.f12058h, 0, this.f12061k);
            this.f12057g.d();
        }
    }

    @Override // O2.InterfaceC1217m
    public void e(p102h2.r rVar, L.d dVar) {
        dVar.a();
        this.f12059i = dVar.b();
        p102h2.O oF = rVar.f(dVar.c(), 2);
        this.f12060j = oF;
        this.f12057g = new b(oF);
        O o10 = this.f12051a;
        if (o10 != null) {
            o10.c(rVar, dVar);
        }
    }

    @Override // O2.InterfaceC1217m
    public void f(long j10, int i10) {
        this.f12062l = j10;
    }
}
