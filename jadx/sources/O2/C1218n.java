package O2;

import D1.C0739v;
import G1.AbstractC0879a;
import G1.Y;
import android.util.Pair;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: O2.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1218n implements InterfaceC1217m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final double[] f12027r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f12028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p102h2.O f12029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final O f12030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f12031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final G1.H f12032e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final w f12033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean[] f12034g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f12035h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f12036i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f12037j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f12038k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f12039l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f12040m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f12041n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f12042o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f12043p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f12044q;

    /* JADX INFO: renamed from: O2.n$a */
    private static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final byte[] f12045e = {0, 0, 1};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f12046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f12047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12048c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f12049d;

        public a(int i10) {
            this.f12049d = new byte[i10];
        }

        public void a(byte[] bArr, int i10, int i11) {
            if (this.f12046a) {
                int i12 = i11 - i10;
                byte[] bArr2 = this.f12049d;
                int length = bArr2.length;
                int i13 = this.f12047b;
                if (length < i13 + i12) {
                    this.f12049d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
                }
                System.arraycopy(bArr, i10, this.f12049d, this.f12047b, i12);
                this.f12047b += i12;
            }
        }

        public boolean b(int i10, int i11) {
            if (this.f12046a) {
                int i12 = this.f12047b - i11;
                this.f12047b = i12;
                if (this.f12048c != 0 || i10 != 181) {
                    this.f12046a = false;
                    return true;
                }
                this.f12048c = i12;
            } else if (i10 == 179) {
                this.f12046a = true;
            }
            byte[] bArr = f12045e;
            a(bArr, 0, bArr.length);
            return false;
        }

        public void c() {
            this.f12046a = false;
            this.f12047b = 0;
            this.f12048c = 0;
        }
    }

    public C1218n(String str) {
        this(null, str);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0077  */
    /* JADX WARN: Code duplicated, block: B:16:0x007c  */
    /* JADX WARN: Code duplicated, block: B:18:0x008b  */
    /* JADX WARN: Code duplicated, block: B:20:0x009c  */
    private static Pair a(a aVar, String str, String str2) {
        float f10;
        int i10;
        float f11;
        int i11;
        long j10;
        double[] dArr;
        double d10;
        int i12;
        int i13;
        byte[] bArrCopyOf = Arrays.copyOf(aVar.f12049d, aVar.f12047b);
        int i14 = bArrCopyOf[4] & 255;
        byte b10 = bArrCopyOf[5];
        int i15 = (i14 << 4) | ((b10 & 255) >> 4);
        int i16 = ((b10 & 15) << 8) | (bArrCopyOf[6] & 255);
        int i17 = (bArrCopyOf[7] & 240) >> 4;
        if (i17 == 2) {
            f10 = i16 * 4;
            i10 = i15 * 3;
        } else {
            if (i17 != 3) {
                if (i17 != 4) {
                    f11 = 1.0f;
                } else {
                    f10 = i16 * 121;
                    i10 = i15 * 100;
                }
                C0739v c0739vP = new C0739v.b().j0(str).W(str2).y0("video/mpeg2").F0(i15).h0(i16).u0(f11).k0(Collections.singletonList(bArrCopyOf)).P();
                i11 = (bArrCopyOf[7] & 15) - 1;
                if (i11 >= 0) {
                    dArr = f12027r;
                    if (i11 < dArr.length) {
                        d10 = dArr[i11];
                        byte b11 = bArrCopyOf[aVar.f12048c + 9];
                        i12 = (b11 & 96) >> 5;
                        i13 = b11 & 31;
                        if (i12 != i13) {
                            d10 *= (((double) i12) + 1.0d) / ((double) (i13 + 1));
                        }
                        j10 = (long) (1000000.0d / d10);
                    } else {
                        j10 = 0;
                    }
                } else {
                    j10 = 0;
                }
                return Pair.create(c0739vP, Long.valueOf(j10));
            }
            f10 = i16 * 16;
            i10 = i15 * 9;
        }
        f11 = f10 / i10;
        C0739v c0739vP2 = new C0739v.b().j0(str).W(str2).y0("video/mpeg2").F0(i15).h0(i16).u0(f11).k0(Collections.singletonList(bArrCopyOf)).P();
        i11 = (bArrCopyOf[7] & 15) - 1;
        if (i11 >= 0) {
            dArr = f12027r;
            if (i11 < dArr.length) {
                d10 = dArr[i11];
                byte b12 = bArrCopyOf[aVar.f12048c + 9];
                i12 = (b12 & 96) >> 5;
                i13 = b12 & 31;
                if (i12 != i13) {
                    d10 *= (((double) i12) + 1.0d) / ((double) (i13 + 1));
                }
                j10 = (long) (1000000.0d / d10);
            } else {
                j10 = 0;
            }
        } else {
            j10 = 0;
        }
        return Pair.create(c0739vP2, Long.valueOf(j10));
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0114  */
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
    @Override // O2.InterfaceC1217m
    public void b(G1.H h10) {
        boolean z10;
        int i10;
        AbstractC0879a.i(this.f12029b);
        int iG = h10.g();
        int iJ = h10.j();
        byte[] bArrF = h10.f();
        this.f12036i += (long) h10.a();
        this.f12029b.c(h10, h10.a());
        while (true) {
            int iE = H1.h.e(bArrF, iG, iJ, this.f12034g);
            if (iE == iJ) {
                break;
            }
            int i11 = iE + 3;
            int i12 = h10.f()[i11] & 255;
            int i13 = iE - iG;
            if (!this.f12038k) {
                if (i13 > 0) {
                    this.f12035h.a(bArrF, iG, iE);
                }
                if (this.f12035h.b(i12, i13 < 0 ? -i13 : 0)) {
                    Pair pairA = a(this.f12035h, (String) AbstractC0879a.e(this.f12028a), this.f12031d);
                    this.f12029b.e((C0739v) pairA.first);
                    this.f12039l = ((Long) pairA.second).longValue();
                    this.f12038k = true;
                }
            }
            w wVar = this.f12033f;
            if (wVar != null) {
                if (i13 > 0) {
                    wVar.a(bArrF, iG, iE);
                    i10 = 0;
                } else {
                    i10 = -i13;
                }
                if (this.f12033f.b(i10)) {
                    w wVar2 = this.f12033f;
                    ((G1.H) Y.l(this.f12032e)).Z(this.f12033f.f12232d, H1.h.L(wVar2.f12232d, wVar2.f12233e));
                    ((O) Y.l(this.f12030c)).b(this.f12042o, this.f12032e);
                }
                if (i12 == 178 && h10.f()[iE + 2] == 1) {
                    this.f12033f.e(i12);
                }
            }
            if (i12 == 0 || i12 == 179) {
                int i14 = iJ - iE;
                if (this.f12044q && this.f12038k) {
                    long j10 = this.f12042o;
                    if (j10 != -9223372036854775807L) {
                        this.f12029b.a(j10, this.f12043p ? 1 : 0, ((int) (this.f12036i - this.f12041n)) - i14, i14, null);
                    }
                }
                if (!this.f12037j || this.f12044q) {
                    this.f12041n = this.f12036i - ((long) i14);
                    long j11 = this.f12040m;
                    if (j11 == -9223372036854775807L) {
                        long j12 = this.f12042o;
                        j11 = j12 != -9223372036854775807L ? j12 + this.f12039l : -9223372036854775807L;
                    }
                    this.f12042o = j11;
                    this.f12043p = false;
                    this.f12040m = -9223372036854775807L;
                    z10 = true;
                    this.f12037j = true;
                } else {
                    z10 = true;
                }
                this.f12044q = i12 == 0 ? z10 : false;
            } else {
                if (i12 == 184) {
                    this.f12043p = true;
                }
                iJ = iJ;
            }
            iJ = iJ;
            iG = i11;
        }
        if (!this.f12038k) {
            this.f12035h.a(bArrF, iG, iJ);
        }
        w wVar3 = this.f12033f;
        if (wVar3 != null) {
            wVar3.a(bArrF, iG, iJ);
        }
    }

    @Override // O2.InterfaceC1217m
    public void c() {
        H1.h.c(this.f12034g);
        this.f12035h.c();
        w wVar = this.f12033f;
        if (wVar != null) {
            wVar.d();
        }
        this.f12036i = 0L;
        this.f12037j = false;
        this.f12040m = -9223372036854775807L;
        this.f12042o = -9223372036854775807L;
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
    @Override // O2.InterfaceC1217m
    public void d(boolean z10) {
        AbstractC0879a.i(this.f12029b);
        if (z10) {
            boolean z11 = this.f12043p;
            this.f12029b.a(this.f12042o, z11 ? 1 : 0, (int) (this.f12036i - this.f12041n), 0, null);
        }
    }

    @Override // O2.InterfaceC1217m
    public void e(p102h2.r rVar, L.d dVar) {
        dVar.a();
        this.f12028a = dVar.b();
        this.f12029b = rVar.f(dVar.c(), 2);
        O o10 = this.f12030c;
        if (o10 != null) {
            o10.c(rVar, dVar);
        }
    }

    @Override // O2.InterfaceC1217m
    public void f(long j10, int i10) {
        this.f12040m = j10;
    }

    C1218n(O o10, String str) {
        this.f12030c = o10;
        this.f12031d = str;
        this.f12034g = new boolean[4];
        this.f12035h = new a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        if (o10 != null) {
            this.f12033f = new w(178, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            this.f12032e = new G1.H();
        } else {
            this.f12033f = null;
            this.f12032e = null;
        }
        this.f12040m = -9223372036854775807L;
        this.f12042o = -9223372036854775807L;
    }
}
