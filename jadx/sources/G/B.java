package G;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import Q.AbstractC1227h;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class B implements Q, InterfaceC0860t1, InterfaceC0810c1, K0, S.r {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final H.a f5599A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final H.a f5600B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final p225q.O f5601C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private p225q.O f5602D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private boolean f5603E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private InterfaceC0872x1 f5604F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private O0 f5605G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private B f5606H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f5607I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final K f5608J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final O.o f5609K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final C0855s f5610L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final Qa.i f5611M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final boolean f5612N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f5613O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private Function2 f5614P;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC0873y f5615q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final InterfaceC0811d f5616r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AtomicReference f5617s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Object f5618t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Set f5619u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final A1 f5620v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final p225q.O f5621w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final p225q.P f5622x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final p225q.P f5623y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final p225q.O f5624z;

    public B(AbstractC0873y abstractC0873y, InterfaceC0811d interfaceC0811d, Qa.i iVar) {
        this.f5615q = abstractC0873y;
        this.f5616r = interfaceC0811d;
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.f5617s = new AtomicReference(null);
        this.f5618t = new Object();
        int i10 = 0;
        int i11 = 1;
        Set setL = new p225q.P(i10, i11, defaultConstructorMarker).l();
        this.f5619u = setL;
        A1 a10 = new A1();
        if (abstractC0873y.d()) {
            a10.p();
        }
        if (abstractC0873y.f()) {
            a10.q();
        }
        this.f5620v = a10;
        this.f5621w = I.g.d(null, 1, null);
        this.f5622x = new p225q.P(i10, i11, defaultConstructorMarker);
        this.f5623y = new p225q.P(i10, i11, defaultConstructorMarker);
        this.f5624z = I.g.d(null, 1, null);
        H.a aVar = new H.a();
        this.f5599A = aVar;
        H.a aVar2 = new H.a();
        this.f5600B = aVar2;
        this.f5601C = I.g.d(null, 1, null);
        this.f5602D = I.g.d(null, 1, null);
        K k10 = new K(null, false, abstractC0873y, 3, null);
        this.f5608J = k10;
        this.f5609K = new O.o();
        C0855s c0855s = new C0855s(interfaceC0811d, abstractC0873y, a10, setL, aVar, aVar2, k10, this);
        abstractC0873y.q(c0855s);
        this.f5610L = c0855s;
        this.f5611M = iVar;
        this.f5612N = abstractC0873y instanceof C0831j1;
        this.f5614P = C0820g.f5824a.b();
    }

    private final void B(Object obj, boolean z10) {
        Object objE = this.f5621w.e(obj);
        if (objE == null) {
            return;
        }
        if (!(objE instanceof p225q.P)) {
            C0804a1 c0804a1 = (C0804a1) objE;
            if (I.g.g(this.f5601C, obj, c0804a1) || c0804a1.v(obj) == EnumC0833k0.IGNORED) {
                return;
            }
            if (!c0804a1.w() || z10) {
                this.f5622x.h(c0804a1);
                return;
            } else {
                this.f5623y.h(c0804a1);
                return;
            }
        }
        p225q.P p10 = (p225q.P) objE;
        Object[] objArr = p10.f41724b;
        long[] jArr = p10.f41723a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        C0804a1 c0804a2 = (C0804a1) objArr[(i10 << 3) + i12];
                        if (!I.g.g(this.f5601C, obj, c0804a2) && c0804a2.v(obj) != EnumC0833k0.IGNORED) {
                            if (!c0804a2.w() || z10) {
                                this.f5622x.h(c0804a2);
                            } else {
                                this.f5623y.h(c0804a2);
                            }
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x023b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x023d A[LOOP:6: B:93:0x01e9->B:110:0x023d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:169:0x034c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x034e A[LOOP:10: B:152:0x0301->B:170:0x034e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:193:0x00c8 A[EDGE_INSN: B:193:0x00c8->B:37:0x00c8 BREAK  A[LOOP:2: B:23:0x0077->B:34:0x00b3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x024a A[EDGE_INSN: B:201:0x024a->B:112:0x024a BREAK  A[LOOP:6: B:93:0x01e9->B:110:0x023d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x0355 A[EDGE_INSN: B:207:0x0355->B:172:0x0355 BREAK  A[LOOP:10: B:152:0x0301->B:170:0x034e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0187 A[EDGE_INSN: B:216:0x0187->B:74:0x0187 BREAK  A[LOOP:13: B:61:0x014b->B:72:0x017f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b3 A[LOOP:2: B:23:0x0077->B:34:0x00b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:71:0x017d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x017f A[LOOP:13: B:61:0x014b->B:72:0x017f, LOOP_END] */
    private final void C(Set set, boolean z10) {
        char c10;
        long j10;
        long j11;
        long j12;
        long[] jArr;
        String str;
        long j13;
        boolean zA;
        long j14;
        long[] jArr2;
        int i10;
        long[] jArr3;
        int i11;
        int i12;
        long j15;
        boolean zD;
        int i13;
        long j16;
        long j17;
        char c11;
        long j18;
        int i14;
        int i15;
        Object obj = null;
        char c12 = 7;
        long j19 = -9187201950435737472L;
        int i16 = 8;
        if (set instanceof I.e) {
            p225q.b0 b0VarA = ((I.e) set).a();
            Object[] objArr = b0VarA.f41724b;
            long[] jArr4 = b0VarA.f41723a;
            int length = jArr4.length - 2;
            if (length >= 0) {
                int i17 = 0;
                j11 = 128;
                while (true) {
                    long j20 = jArr4[i17];
                    j12 = 255;
                    if ((((~j20) << c12) & j20 & j19) != j19) {
                        int i18 = 8 - ((~(i17 - length)) >>> 31);
                        int i19 = 0;
                        while (i19 < i18) {
                            if ((j20 & 255) < 128) {
                                c11 = c12;
                                Object obj2 = objArr[(i17 << 3) + i19];
                                j18 = j19;
                                if (obj2 instanceof C0804a1) {
                                    ((C0804a1) obj2).v(obj);
                                    j17 = j20;
                                    i14 = length;
                                } else {
                                    B(obj2, z10);
                                    Object objE = this.f5624z.e(obj2);
                                    if (objE == null) {
                                        j17 = j20;
                                        i14 = length;
                                    } else if (objE instanceof p225q.P) {
                                        p225q.P p10 = (p225q.P) objE;
                                        Object[] objArr2 = p10.f41724b;
                                        long[] jArr5 = p10.f41723a;
                                        int length2 = jArr5.length - 2;
                                        if (length2 >= 0) {
                                            j17 = j20;
                                            int i20 = 0;
                                            while (true) {
                                                long j21 = jArr5[i20];
                                                int i21 = i16;
                                                i14 = length;
                                                if ((((~j21) << c11) & j21 & j18) != j18) {
                                                    int i22 = 8 - ((~(i20 - length2)) >>> 31);
                                                    int i23 = 0;
                                                    while (i23 < i22) {
                                                        if ((j21 & 255) < 128) {
                                                            B((U) objArr2[(i20 << 3) + i23], z10);
                                                        }
                                                        j21 >>= i21;
                                                        i23++;
                                                        i21 = i21;
                                                    }
                                                    if (i22 != i21) {
                                                        break;
                                                    }
                                                    if (i20 != length2) {
                                                        break;
                                                    }
                                                    i20++;
                                                    length = i14;
                                                    i16 = 8;
                                                } else if (i20 != length2) {
                                                    break;
                                                    break;
                                                } else {
                                                    i20++;
                                                    length = i14;
                                                    i16 = 8;
                                                }
                                            }
                                        } else {
                                            j17 = j20;
                                            i14 = length;
                                        }
                                    } else {
                                        j17 = j20;
                                        i14 = length;
                                        B((U) objE, z10);
                                    }
                                    Ma.D d10 = Ma.D.f10906a;
                                }
                                i15 = 8;
                            } else {
                                j17 = j20;
                                c11 = c12;
                                j18 = j19;
                                i14 = length;
                                i15 = i16;
                            }
                            i19++;
                            length = i14;
                            i16 = i15;
                            c12 = c11;
                            j19 = j18;
                            j20 = j17 >> i15;
                            obj = null;
                        }
                        c10 = c12;
                        j10 = j19;
                        int i24 = length;
                        if (i18 != i16) {
                            break;
                        } else {
                            length = i24;
                        }
                    } else {
                        c10 = c12;
                        j10 = j19;
                    }
                    if (i17 == length) {
                        break;
                    }
                    i17++;
                    c12 = c10;
                    j19 = j10;
                    obj = null;
                    i16 = 8;
                }
            } else {
                c10 = 7;
                j10 = -9187201950435737472L;
                j11 = 128;
                j12 = 255;
            }
        } else {
            c10 = 7;
            j10 = -9187201950435737472L;
            j11 = 128;
            j12 = 255;
            for (Object obj3 : set) {
                if (obj3 instanceof C0804a1) {
                    ((C0804a1) obj3).v(null);
                } else {
                    B(obj3, z10);
                    Object objE2 = this.f5624z.e(obj3);
                    if (objE2 != null) {
                        if (objE2 instanceof p225q.P) {
                            p225q.P p11 = (p225q.P) objE2;
                            Object[] objArr3 = p11.f41724b;
                            long[] jArr6 = p11.f41723a;
                            int length3 = jArr6.length - 2;
                            if (length3 >= 0) {
                                int i25 = 0;
                                while (true) {
                                    long j22 = jArr6[i25];
                                    if ((((~j22) << 7) & j22 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i25 != length3) {
                                            break;
                                            break;
                                        }
                                        i25++;
                                    } else {
                                        int i26 = 8 - ((~(i25 - length3)) >>> 31);
                                        for (int i27 = 0; i27 < i26; i27++) {
                                            if ((j22 & 255) < 128) {
                                                B((U) objArr3[(i25 << 3) + i27], z10);
                                            }
                                            j22 >>= 8;
                                        }
                                        if (i26 != 8) {
                                            break;
                                        } else if (i25 != length3) {
                                            break;
                                        } else {
                                            i25++;
                                        }
                                    }
                                }
                            }
                        } else {
                            B((U) objE2, z10);
                        }
                    }
                    Ma.D d11 = Ma.D.f10906a;
                }
            }
        }
        p225q.P p12 = this.f5623y;
        p225q.P p13 = this.f5622x;
        String str2 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>";
        if (!z10 || !p12.e()) {
            if (p13.e()) {
                p225q.O o10 = this.f5621w;
                long[] jArr7 = o10.f41700a;
                int length4 = jArr7.length - 2;
                if (length4 >= 0) {
                    int i28 = 0;
                    while (true) {
                        long j23 = jArr7[i28];
                        if ((((~j23) << c10) & j23 & j10) != j10) {
                            int i29 = 8 - ((~(i28 - length4)) >>> 31);
                            int i30 = 0;
                            while (i30 < i29) {
                                if ((j23 & j12) < j11) {
                                    int i31 = (i28 << 3) + i30;
                                    Object obj4 = o10.f41701b[i31];
                                    Object obj5 = o10.f41702c[i31];
                                    if (obj5 instanceof p225q.P) {
                                        p026bb.n.e(obj5, str2);
                                        p225q.P p14 = (p225q.P) obj5;
                                        Object[] objArr4 = p14.f41724b;
                                        long[] jArr8 = p14.f41723a;
                                        int length5 = jArr8.length - 2;
                                        if (length5 >= 0) {
                                            int i32 = 0;
                                            while (true) {
                                                long j24 = jArr8[i32];
                                                j13 = j23;
                                                if ((((~j24) << c10) & j24 & j10) != j10) {
                                                    int i33 = 8 - ((~(i32 - length5)) >>> 31);
                                                    int i34 = 0;
                                                    while (i34 < i33) {
                                                        if ((j24 & j12) < j11) {
                                                            j14 = j24;
                                                            int i35 = (i32 << 3) + i34;
                                                            if (p13.a((C0804a1) objArr4[i35])) {
                                                                p14.A(i35);
                                                            }
                                                        } else {
                                                            j14 = j24;
                                                        }
                                                        i34++;
                                                        j24 = j14 >> 8;
                                                    }
                                                    if (i33 != 8) {
                                                        break;
                                                    }
                                                    if (i32 != length5) {
                                                        break;
                                                    }
                                                    i32++;
                                                    j23 = j13;
                                                } else if (i32 != length5) {
                                                    break;
                                                    break;
                                                } else {
                                                    i32++;
                                                    j23 = j13;
                                                }
                                            }
                                        } else {
                                            j13 = j23;
                                        }
                                        zA = p14.d();
                                    } else {
                                        j13 = j23;
                                        p026bb.n.e(obj5, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                        zA = p13.a((C0804a1) obj5);
                                    }
                                    if (zA) {
                                        o10.v(i31);
                                    }
                                } else {
                                    jArr7 = jArr7;
                                    str2 = str2;
                                    j13 = j23;
                                }
                                j23 = j13 >> 8;
                                i30++;
                                jArr7 = jArr7;
                                str2 = str2;
                            }
                            jArr = jArr7;
                            str = str2;
                            if (i29 != 8) {
                                break;
                            }
                        } else {
                            jArr = jArr7;
                            str = str2;
                        }
                        if (i28 == length4) {
                            break;
                        }
                        i28++;
                        jArr7 = jArr;
                        str2 = str;
                    }
                }
                E();
                p13.m();
                return;
            }
            return;
        }
        p225q.O o11 = this.f5621w;
        long[] jArr9 = o11.f41700a;
        int length6 = jArr9.length - 2;
        if (length6 >= 0) {
            int i36 = 0;
            while (true) {
                long j25 = jArr9[i36];
                if ((((~j25) << c10) & j25 & j10) != j10) {
                    int i37 = 8 - ((~(i36 - length6)) >>> 31);
                    int i38 = 0;
                    while (i38 < i37) {
                        if ((j25 & j12) < j11) {
                            int i39 = (i36 << 3) + i38;
                            Object obj6 = o11.f41701b[i39];
                            Object obj7 = o11.f41702c[i39];
                            if (obj7 instanceof p225q.P) {
                                p026bb.n.e(obj7, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                p225q.P p15 = (p225q.P) obj7;
                                Object[] objArr5 = p15.f41724b;
                                long[] jArr10 = p15.f41723a;
                                jArr3 = jArr9;
                                int length7 = jArr10.length - 2;
                                if (length7 >= 0) {
                                    j15 = j25;
                                    int i40 = 0;
                                    while (true) {
                                        long j26 = jArr10[i40];
                                        i11 = length6;
                                        i12 = i36;
                                        if ((((~j26) << c10) & j26 & j10) != j10) {
                                            int i41 = 8 - ((~(i40 - length7)) >>> 31);
                                            for (int i42 = 0; i42 < i41; i42 = i13 + 1) {
                                                if ((j26 & j12) < j11) {
                                                    i13 = i42;
                                                    int i43 = (i40 << 3) + i13;
                                                    j16 = j26;
                                                    C0804a1 c0804a1 = (C0804a1) objArr5[i43];
                                                    if (p12.a(c0804a1) || p13.a(c0804a1)) {
                                                        p15.A(i43);
                                                    }
                                                } else {
                                                    i13 = i42;
                                                    j16 = j26;
                                                }
                                                j26 = j16 >> 8;
                                            }
                                            if (i41 != 8) {
                                                break;
                                            }
                                            if (i40 != length7) {
                                                break;
                                            }
                                            i40++;
                                            length6 = i11;
                                            i36 = i12;
                                        } else if (i40 != length7) {
                                            break;
                                            break;
                                        } else {
                                            i40++;
                                            length6 = i11;
                                            i36 = i12;
                                        }
                                    }
                                } else {
                                    i11 = length6;
                                    i12 = i36;
                                    j15 = j25;
                                }
                                zD = p15.d();
                            } else {
                                jArr3 = jArr9;
                                i11 = length6;
                                i12 = i36;
                                j15 = j25;
                                p026bb.n.e(obj7, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                C0804a1 c0804a2 = (C0804a1) obj7;
                                zD = p12.a(c0804a2) || p13.a(c0804a2);
                            }
                            if (zD) {
                                o11.v(i39);
                            }
                        } else {
                            jArr3 = jArr9;
                            i11 = length6;
                            i12 = i36;
                            j15 = j25;
                        }
                        j25 = j15 >> 8;
                        i38++;
                        length6 = i11;
                        jArr9 = jArr3;
                        i36 = i12;
                    }
                    jArr2 = jArr9;
                    int i44 = length6;
                    int i45 = i36;
                    if (i37 != 8) {
                        break;
                    }
                    length6 = i44;
                    i10 = i45;
                } else {
                    jArr2 = jArr9;
                    i10 = i36;
                }
                if (i10 == length6) {
                    break;
                }
                i36 = i10 + 1;
                jArr9 = jArr2;
            }
        }
        p12.m();
        E();
    }

    private final void D(H.a aVar) {
        InterfaceC0811d interfaceC0811dC;
        O.o oVarD;
        long[] jArr;
        long[] jArr2;
        long j10;
        char c10;
        long j11;
        int i10;
        boolean zD;
        long[] jArr3;
        this.f5609K.r(this.f5619u, this.f5610L.M0());
        try {
            if (aVar.c()) {
                try {
                    if (this.f5600B.c() && this.f5605G == null) {
                        this.f5609K.j();
                    }
                } finally {
                    this.f5609K.i();
                }
            } else {
                O.v vVar = O.v.f11819a;
                Object objA = vVar.a("Compose:applyChanges");
                try {
                    O0 o10 = this.f5605G;
                    if (o10 == null || (interfaceC0811dC = o10.c()) == null) {
                        interfaceC0811dC = this.f5616r;
                    }
                    O0 o11 = this.f5605G;
                    if (o11 == null || (oVarD = o11.d()) == null) {
                        oVarD = this.f5609K;
                    }
                    interfaceC0811dC.j();
                    D1 d1L = this.f5620v.L();
                    int i11 = 0;
                    try {
                        aVar.b(interfaceC0811dC, d1L, oVarD, this.f5610L.M0());
                        Ma.D d10 = Ma.D.f10906a;
                        d1L.J(true);
                        interfaceC0811dC.f();
                        vVar.b(objA);
                        this.f5609K.m();
                        this.f5609K.n();
                        if (this.f5603E) {
                            Object objA2 = vVar.a("Compose:unobserve");
                            try {
                                this.f5603E = false;
                                p225q.O o12 = this.f5621w;
                                long[] jArr4 = o12.f41700a;
                                int length = jArr4.length - 2;
                                if (length >= 0) {
                                    int i12 = 0;
                                    while (true) {
                                        long j12 = jArr4[i12];
                                        char c11 = 7;
                                        long j13 = -9187201950435737472L;
                                        if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i13 = 8;
                                            int i14 = 8 - ((~(i12 - length)) >>> 31);
                                            int i15 = i11;
                                            while (i15 < i14) {
                                                if ((j12 & 255) < 128) {
                                                    int i16 = (i12 << 3) + i15;
                                                    c10 = c11;
                                                    Object obj = o12.f41701b[i16];
                                                    Object obj2 = o12.f41702c[i16];
                                                    j11 = j13;
                                                    if (obj2 instanceof p225q.P) {
                                                        p026bb.n.e(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                                        p225q.P p10 = (p225q.P) obj2;
                                                        Object[] objArr = p10.f41724b;
                                                        long[] jArr5 = p10.f41723a;
                                                        int length2 = jArr5.length - 2;
                                                        if (length2 >= 0) {
                                                            j10 = j12;
                                                            int i17 = i13;
                                                            int i18 = 0;
                                                            while (true) {
                                                                long j14 = jArr5[i18];
                                                                Object[] objArr2 = objArr;
                                                                long[] jArr6 = jArr5;
                                                                if ((((~j14) << c10) & j14 & j11) != j11) {
                                                                    int i19 = 8 - ((~(i18 - length2)) >>> 31);
                                                                    int i20 = 0;
                                                                    while (i20 < i19) {
                                                                        if ((j14 & 255) < 128) {
                                                                            jArr3 = jArr4;
                                                                            int i21 = (i18 << 3) + i20;
                                                                            if (!((C0804a1) objArr2[i21]).u()) {
                                                                                p10.A(i21);
                                                                            }
                                                                        } else {
                                                                            jArr3 = jArr4;
                                                                        }
                                                                        j14 >>= i17;
                                                                        i20++;
                                                                        jArr4 = jArr3;
                                                                    }
                                                                    jArr2 = jArr4;
                                                                    if (i19 != i17) {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    jArr2 = jArr4;
                                                                }
                                                                if (i18 == length2) {
                                                                    break;
                                                                }
                                                                i18++;
                                                                objArr = objArr2;
                                                                jArr5 = jArr6;
                                                                jArr4 = jArr2;
                                                                i17 = 8;
                                                            }
                                                        } else {
                                                            jArr2 = jArr4;
                                                            j10 = j12;
                                                        }
                                                        zD = p10.d();
                                                    } else {
                                                        jArr2 = jArr4;
                                                        j10 = j12;
                                                        p026bb.n.e(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                                        zD = !((C0804a1) obj2).u();
                                                    }
                                                    if (zD) {
                                                        o12.v(i16);
                                                    }
                                                    i10 = 8;
                                                } else {
                                                    jArr2 = jArr4;
                                                    j10 = j12;
                                                    c10 = c11;
                                                    j11 = j13;
                                                    i10 = i13;
                                                }
                                                j12 = j10 >> i10;
                                                i15++;
                                                i13 = i10;
                                                c11 = c10;
                                                j13 = j11;
                                                jArr4 = jArr2;
                                            }
                                            jArr = jArr4;
                                            if (i14 != i13) {
                                                break;
                                            }
                                        } else {
                                            jArr = jArr4;
                                        }
                                        if (i12 == length) {
                                            break;
                                        }
                                        i12++;
                                        jArr4 = jArr;
                                        i11 = 0;
                                    }
                                }
                                E();
                                Ma.D d11 = Ma.D.f10906a;
                                O.v.f11819a.b(objA2);
                            } catch (Throwable th) {
                                O.v.f11819a.b(objA2);
                                throw th;
                            }
                        }
                        try {
                            if (this.f5600B.c() && this.f5605G == null) {
                                this.f5609K.j();
                            }
                        } finally {
                            this.f5609K.i();
                        }
                    } catch (Throwable th2) {
                        d1L.J(false);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    O.v.f11819a.b(objA);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                if (this.f5600B.c() && this.f5605G == null) {
                    this.f5609K.j();
                }
                throw th4;
            } finally {
                this.f5609K.i();
            }
        }
    }

    private final void E() {
        char c10;
        long j10;
        long j11;
        long j12;
        long[] jArr;
        long[] jArr2;
        long j13;
        int i10;
        char c11;
        long j14;
        long j15;
        int i11;
        boolean zD;
        long[] jArr3;
        int i12;
        int i13;
        p225q.O o10 = this.f5624z;
        long[] jArr4 = o10.f41700a;
        int length = jArr4.length - 2;
        char c12 = 7;
        long j16 = -9187201950435737472L;
        int i14 = 8;
        if (length >= 0) {
            int i15 = 0;
            long j17 = 128;
            while (true) {
                long j18 = jArr4[i15];
                j11 = 255;
                if ((((~j18) << c12) & j18 & j16) != j16) {
                    int i16 = 8 - ((~(i15 - length)) >>> 31);
                    int i17 = 0;
                    while (i17 < i16) {
                        if ((j18 & 255) < j17) {
                            c11 = c12;
                            int i18 = (i15 << 3) + i17;
                            j14 = j16;
                            Object obj = o10.f41701b[i18];
                            Object obj2 = o10.f41702c[i18];
                            if (obj2 instanceof p225q.P) {
                                p026bb.n.e(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                p225q.P p10 = (p225q.P) obj2;
                                Object[] objArr = p10.f41724b;
                                long[] jArr5 = p10.f41723a;
                                int length2 = jArr5.length - 2;
                                if (length2 >= 0) {
                                    j15 = j17;
                                    int i19 = 0;
                                    int i20 = i14;
                                    while (true) {
                                        int i21 = length2;
                                        long j19 = jArr5[i19];
                                        j13 = j18;
                                        if ((((~j19) << c11) & j19 & j14) != j14) {
                                            int i22 = 8 - ((~(i19 - i21)) >>> 31);
                                            int i23 = 0;
                                            while (i23 < i22) {
                                                if ((j19 & 255) < j15) {
                                                    jArr3 = jArr4;
                                                    int i24 = (i19 << 3) + i23;
                                                    i12 = i23;
                                                    i13 = i17;
                                                    if (!I.g.e(this.f5621w, (U) objArr[i24])) {
                                                        p10.A(i24);
                                                    }
                                                } else {
                                                    jArr3 = jArr4;
                                                    i12 = i23;
                                                    i13 = i17;
                                                }
                                                j19 >>= i20;
                                                i23 = i12 + 1;
                                                i17 = i13;
                                                jArr4 = jArr3;
                                            }
                                            jArr2 = jArr4;
                                            i10 = i17;
                                            if (i22 != i20) {
                                                break;
                                            }
                                        } else {
                                            jArr2 = jArr4;
                                            i10 = i17;
                                        }
                                        length2 = i21;
                                        if (i19 == length2) {
                                            break;
                                        }
                                        i19++;
                                        j18 = j13;
                                        i17 = i10;
                                        jArr4 = jArr2;
                                        i20 = 8;
                                    }
                                } else {
                                    jArr2 = jArr4;
                                    j13 = j18;
                                    i10 = i17;
                                    j15 = j17;
                                }
                                zD = p10.d();
                            } else {
                                jArr2 = jArr4;
                                j13 = j18;
                                i10 = i17;
                                j15 = j17;
                                p026bb.n.e(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                zD = !I.g.e(this.f5621w, (U) obj2);
                            }
                            if (zD) {
                                o10.v(i18);
                            }
                            i11 = 8;
                        } else {
                            jArr2 = jArr4;
                            j13 = j18;
                            i10 = i17;
                            c11 = c12;
                            j14 = j16;
                            j15 = j17;
                            i11 = i14;
                        }
                        j18 = j13 >> i11;
                        i17 = i10 + 1;
                        i14 = i11;
                        c12 = c11;
                        j16 = j14;
                        j17 = j15;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    c10 = c12;
                    j10 = j16;
                    j12 = j17;
                    if (i16 != i14) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                    c10 = c12;
                    j10 = j16;
                    j12 = j17;
                }
                if (i15 == length) {
                    break;
                }
                i15++;
                c12 = c10;
                j16 = j10;
                j17 = j12;
                jArr4 = jArr;
                i14 = 8;
            }
        } else {
            c10 = 7;
            j10 = -9187201950435737472L;
            j11 = 255;
            j12 = 128;
        }
        if (!this.f5623y.e()) {
            return;
        }
        p225q.P p11 = this.f5623y;
        Object[] objArr2 = p11.f41724b;
        long[] jArr6 = p11.f41723a;
        int length3 = jArr6.length - 2;
        if (length3 < 0) {
            return;
        }
        int i25 = 0;
        while (true) {
            long j20 = jArr6[i25];
            if ((((~j20) << c10) & j20 & j10) != j10) {
                int i26 = 8 - ((~(i25 - length3)) >>> 31);
                for (int i27 = 0; i27 < i26; i27++) {
                    if ((j20 & j11) < j12) {
                        int i28 = (i25 << 3) + i27;
                        if (!((C0804a1) objArr2[i28]).w()) {
                            p11.A(i28);
                        }
                    }
                    j20 >>= 8;
                }
                if (i26 != 8) {
                    return;
                }
            }
            if (i25 == length3) {
                return;
            } else {
                i25++;
            }
        }
    }

    private final boolean F() {
        boolean z10;
        synchronized (this.f5618t) {
            z10 = true;
            if (this.f5613O != 1) {
                z10 = false;
            }
            if (z10) {
                this.f5613O = 0;
            }
        }
        return z10;
    }

    private final void G(Function2 function2) {
        this.f5614P = function2;
        this.f5615q.a(this, function2);
    }

    private final N0 H(boolean z10, Function2 function2) {
        if (!(this.f5605G == null)) {
            S0.b("A pausable composition is in progress");
        }
        O0 o10 = new O0(this, this.f5615q, this.f5610L, this.f5619u, function2, z10, this.f5616r, this.f5618t);
        this.f5605G = o10;
        return o10;
    }

    private final void I(Function2 function2) {
        this.f5610L.A1();
        G(function2);
        this.f5610L.z0();
    }

    private final void J() {
        Object andSet = this.f5617s.getAndSet(C.f5630a);
        if (andSet != null) {
            if (p026bb.n.c(andSet, C.f5630a)) {
                AbstractC0867w.u("pending composition has not been applied");
                throw new Ma.g();
            }
            if (andSet instanceof Set) {
                C((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                AbstractC0867w.u("corrupt pendingModifications drain: " + this.f5617s);
                throw new Ma.g();
            }
            for (Set set : (Set[]) andSet) {
                C(set, true);
            }
        }
    }

    private final void K() {
        Object andSet = this.f5617s.getAndSet(null);
        if (p026bb.n.c(andSet, C.f5630a)) {
            return;
        }
        if (andSet instanceof Set) {
            C((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                C(set, false);
            }
            return;
        }
        if (andSet == null) {
            AbstractC0867w.u("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw new Ma.g();
        }
        AbstractC0867w.u("corrupt pendingModifications drain: " + this.f5617s);
        throw new Ma.g();
    }

    private final void L() {
        Object andSet = this.f5617s.getAndSet(Na.X.d());
        if (p026bb.n.c(andSet, C.f5630a) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            C((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            AbstractC0867w.u("corrupt pendingModifications drain: " + this.f5617s);
            throw new Ma.g();
        }
        for (Set set : (Set[]) andSet) {
            C(set, false);
        }
    }

    private final void M() {
        String str;
        int i10 = this.f5613O;
        if (!(i10 == 0)) {
            if (i10 == 1) {
                str = "The composition should be activated before setting content.";
            } else if (i10 != 2) {
                str = i10 != 3 ? "" : "The composition is disposed";
            } else {
                str = "A previous pausable composition for this composition was cancelled. This composition must be disposed.";
            }
            S0.b(str);
        }
        if (this.f5605G == null) {
            return;
        }
        S0.b("A pausable composition is in progress");
    }

    private final boolean O() {
        return this.f5610L.I0();
    }

    /* JADX WARN: Code duplicated, block: B:44:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x009e A[Catch: all -> 0x001e, LOOP:0: B:31:0x005d->B:45:0x009e, LOOP_END, TryCatch #0 {all -> 0x001e, blocks: (B:4:0x000b, B:6:0x0010, B:14:0x0023, B:16:0x0029, B:20:0x002f, B:21:0x0038, B:23:0x003c, B:24:0x0045, B:26:0x004d, B:28:0x0051, B:31:0x005d, B:33:0x006d, B:35:0x0079, B:37:0x0083, B:41:0x0092, B:45:0x009e, B:46:0x00a1, B:49:0x00a6), top: B:62:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a6 A[Catch: all -> 0x001e, EDGE_INSN: B:49:0x00a6->B:50:0x00ab BREAK  A[LOOP:0: B:31:0x005d->B:45:0x009e], TRY_LEAVE, TryCatch #0 {all -> 0x001e, blocks: (B:4:0x000b, B:6:0x0010, B:14:0x0023, B:16:0x0029, B:20:0x002f, B:21:0x0038, B:23:0x003c, B:24:0x0045, B:26:0x004d, B:28:0x0051, B:31:0x005d, B:33:0x006d, B:35:0x0079, B:37:0x0083, B:41:0x0092, B:45:0x009e, B:46:0x00a1, B:49:0x00a6), top: B:62:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00a6 A[SYNTHETIC] */
    private final EnumC0833k0 R(C0804a1 c0804a1, C0805b c0805b, Object obj) {
        synchronized (this.f5618t) {
            try {
                B b10 = this.f5606H;
                B b11 = null;
                if (b10 != null) {
                    if (!this.f5620v.H(this.f5607I, c0805b)) {
                        b10 = null;
                    }
                    b11 = b10;
                }
                if (b11 == null) {
                    if (Y(c0804a1, obj)) {
                        return EnumC0833k0.IMMINENT;
                    }
                    if (obj != null && (obj instanceof U)) {
                        Object objE = this.f5602D.e(c0804a1);
                        if (objE != null) {
                            if (!(objE instanceof p225q.P)) {
                                if (objE != C0866v1.f6061a) {
                                    I.g.a(this.f5602D, c0804a1, obj);
                                    break;
                                }
                            } else {
                                p225q.P p10 = (p225q.P) objE;
                                Object[] objArr = p10.f41724b;
                                long[] jArr = p10.f41723a;
                                int length = jArr.length - 2;
                                if (length < 0) {
                                    I.g.a(this.f5602D, c0804a1, obj);
                                    break;
                                }
                                int i10 = 0;
                                loop0: while (true) {
                                    long j10 = jArr[i10];
                                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i10 == length) {
                                            I.g.a(this.f5602D, c0804a1, obj);
                                            break;
                                        }
                                        i10++;
                                    } else {
                                        int i11 = 8;
                                        int i12 = 8 - ((~(i10 - length)) >>> 31);
                                        int i13 = 0;
                                        while (i13 < i12) {
                                            if ((j10 & 255) < 128 && objArr[(i10 << 3) + i13] == C0866v1.f6061a) {
                                                break loop0;
                                            }
                                            j10 >>= i11;
                                            i13++;
                                            i11 = i11;
                                        }
                                        if (i12 == i11) {
                                            if (i10 == length) {
                                                i10++;
                                            }
                                        }
                                        I.g.a(this.f5602D, c0804a1, obj);
                                        break;
                                    }
                                }
                            }
                        } else {
                            I.g.a(this.f5602D, c0804a1, obj);
                            break;
                        }
                    } else {
                        I.g.i(this.f5602D, c0804a1, C0866v1.f6061a);
                    }
                }
                if (b11 != null) {
                    return b11.R(c0804a1, c0805b, obj);
                }
                this.f5615q.m(this);
                return s() ? EnumC0833k0.DEFERRED : EnumC0833k0.SCHEDULED;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void S(Object obj) {
        Object objE = this.f5621w.e(obj);
        if (objE == null) {
            return;
        }
        if (!(objE instanceof p225q.P)) {
            C0804a1 c0804a1 = (C0804a1) objE;
            if (c0804a1.v(obj) == EnumC0833k0.IMMINENT) {
                I.g.a(this.f5601C, obj, c0804a1);
                return;
            }
            return;
        }
        p225q.P p10 = (p225q.P) objE;
        Object[] objArr = p10.f41724b;
        long[] jArr = p10.f41723a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        C0804a1 c0804a2 = (C0804a1) objArr[(i10 << 3) + i12];
                        if (c0804a2.v(obj) == EnumC0833k0.IMMINENT) {
                            I.g.a(this.f5601C, obj, c0804a2);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    private final S.l T() {
        this.f5608J.a();
        return null;
    }

    private final p225q.O X() {
        p225q.O o10 = this.f5602D;
        this.f5602D = I.g.d(null, 1, null);
        return o10;
    }

    private final boolean Y(C0804a1 c0804a1, Object obj) {
        return s() && this.f5610L.C1(c0804a1, obj);
    }

    public final List N(C0805b c0805b) {
        long[] jArr;
        long[] jArr2;
        int i10;
        int i11;
        long j10;
        char c10;
        long j11;
        int i12;
        boolean zD;
        Object[] objArr;
        int i13;
        long j12;
        Object[] objArr2;
        if (I.g.f(this.f5602D) <= 0) {
            return AbstractC1199u.l();
        }
        ArrayList arrayList = new ArrayList();
        A1 a10 = this.f5620v;
        p225q.O o10 = this.f5602D;
        long[] jArr3 = o10.f41700a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i14 = 0;
            while (true) {
                long j13 = jArr3[i14];
                char c11 = 7;
                long j14 = -9187201950435737472L;
                if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i15 = 8;
                    int i16 = 8 - ((~(i14 - length)) >>> 31);
                    int i17 = 0;
                    while (i17 < i16) {
                        if ((j13 & 255) < 128) {
                            c10 = c11;
                            int i18 = (i14 << 3) + i17;
                            j11 = j14;
                            Object obj = o10.f41701b[i18];
                            Object obj2 = o10.f41702c[i18];
                            int i19 = i15;
                            p026bb.n.e(obj, "null cannot be cast to non-null type Key of androidx.compose.runtime.collection.ScopeMap");
                            if (obj2 instanceof p225q.P) {
                                p026bb.n.e(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                p225q.P p10 = (p225q.P) obj2;
                                Object[] objArr3 = p10.f41724b;
                                long[] jArr4 = p10.f41723a;
                                jArr2 = jArr3;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    j10 = j13;
                                    int i20 = 0;
                                    while (true) {
                                        long j15 = jArr4[i20];
                                        i10 = length;
                                        i11 = i17;
                                        if ((((~j15) << c10) & j15 & j11) != j11) {
                                            int i21 = 8 - ((~(i20 - length2)) >>> 31);
                                            int i22 = 0;
                                            while (i22 < i21) {
                                                if ((j15 & 255) < 128) {
                                                    i13 = i22;
                                                    int i23 = (i20 << 3) + i13;
                                                    j12 = j15;
                                                    Object obj3 = objArr3[i23];
                                                    C0804a1 c0804a1 = (C0804a1) obj;
                                                    objArr2 = objArr3;
                                                    C0805b c0805bH = c0804a1.h();
                                                    if (c0805bH != null && a10.I(c0805b, c0805bH)) {
                                                        arrayList.add(Ma.v.a(c0804a1, obj3));
                                                        p10.A(i23);
                                                    }
                                                } else {
                                                    i13 = i22;
                                                    j12 = j15;
                                                    objArr2 = objArr3;
                                                }
                                                j15 = j12 >> i19;
                                                i22 = i13 + 1;
                                                objArr3 = objArr2;
                                            }
                                            objArr = objArr3;
                                            if (i21 != i19) {
                                                break;
                                            }
                                        } else {
                                            objArr = objArr3;
                                        }
                                        if (i20 == length2) {
                                            break;
                                        }
                                        i20++;
                                        length = i10;
                                        i17 = i11;
                                        objArr3 = objArr;
                                        i19 = 8;
                                    }
                                } else {
                                    i10 = length;
                                    i11 = i17;
                                    j10 = j13;
                                }
                                zD = p10.d();
                            } else {
                                jArr2 = jArr3;
                                i10 = length;
                                i11 = i17;
                                j10 = j13;
                                p026bb.n.e(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                C0804a1 c0804a2 = (C0804a1) obj;
                                C0805b c0805bH2 = c0804a2.h();
                                if (c0805bH2 == null || !a10.I(c0805b, c0805bH2)) {
                                    zD = false;
                                } else {
                                    arrayList.add(Ma.v.a(c0804a2, obj2));
                                    zD = true;
                                }
                            }
                            if (zD) {
                                o10.v(i18);
                            }
                            i12 = 8;
                        } else {
                            jArr2 = jArr3;
                            i10 = length;
                            i11 = i17;
                            j10 = j13;
                            c10 = c11;
                            j11 = j14;
                            i12 = i15;
                        }
                        j13 = j10 >> i12;
                        i15 = i12;
                        c11 = c10;
                        j14 = j11;
                        jArr3 = jArr2;
                        length = i10;
                        i17 = i11 + 1;
                    }
                    jArr = jArr3;
                    int i24 = length;
                    if (i16 != i15) {
                        break;
                    }
                    length = i24;
                } else {
                    jArr = jArr3;
                }
                if (i14 == length) {
                    break;
                }
                i14++;
                jArr3 = jArr;
            }
        }
        return arrayList;
    }

    public final K P() {
        return this.f5608J;
    }

    public final A1 Q() {
        return this.f5620v;
    }

    public final void U(p225q.b0 b0Var) {
        this.f5605G = null;
        if (b0Var != null) {
            this.f5609K.q(b0Var);
            this.f5613O = 2;
        }
    }

    public final void V(U u10) {
        if (I.g.e(this.f5621w, u10)) {
            return;
        }
        I.g.h(this.f5624z, u10);
    }

    public final void W(Object obj, C0804a1 c0804a1) {
        I.g.g(this.f5621w, obj, c0804a1);
    }

    public final void Z() {
        synchronized (this.f5618t) {
            L();
            p225q.O oX = X();
            try {
                this.f5610L.E1(oX);
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                this.f5602D = oX;
                throw th;
            }
        }
    }

    @Override // G.InterfaceC0870x
    public void a() {
        synchronized (this.f5618t) {
            try {
                if (this.f5610L.X0()) {
                    S0.b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (this.f5613O != 3) {
                    this.f5613O = 3;
                    this.f5614P = C0820g.f5824a.a();
                    H.a aVarL0 = this.f5610L.L0();
                    if (aVarL0 != null) {
                        D(aVarL0);
                    }
                    boolean z10 = this.f5620v.z() > 0;
                    if (z10 || !this.f5619u.isEmpty()) {
                        O.o oVar = this.f5609K;
                        try {
                            oVar.r(this.f5619u, this.f5610L.M0());
                            if (z10) {
                                this.f5616r.j();
                                D1 d1L = this.f5620v.L();
                                try {
                                    AbstractC0867w.O(d1L, this.f5609K);
                                    Ma.D d10 = Ma.D.f10906a;
                                    d1L.J(true);
                                    this.f5616r.clear();
                                    this.f5616r.f();
                                    oVar.m();
                                } catch (Throwable th) {
                                    d1L.J(false);
                                    throw th;
                                }
                            }
                            oVar.j();
                            oVar.i();
                        } catch (Throwable th2) {
                            oVar.i();
                            throw th2;
                        }
                    }
                    this.f5610L.t0();
                }
                Ma.D d11 = Ma.D.f10906a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        this.f5615q.v(this);
    }

    @Override // G.Q, G.InterfaceC0810c1
    public void b(Object obj) {
        C0804a1 c0804a1K0;
        int i10;
        int i11;
        if (O() || (c0804a1K0 = this.f5610L.K0()) == null) {
            return;
        }
        int i12 = 1;
        c0804a1K0.O(true);
        boolean z10 = c0804a1K0.z(obj);
        T();
        if (z10) {
            return;
        }
        if (obj instanceof Q.W) {
            ((Q.W) obj).t(AbstractC1227h.a(1));
        }
        I.g.a(this.f5621w, obj, c0804a1K0);
        if (obj instanceof U) {
            U u10 = (U) obj;
            U.a aVarL = u10.l();
            I.g.h(this.f5624z, obj);
            p225q.S sB = aVarL.b();
            Object[] objArr = sB.f41680b;
            long[] jArr = sB.f41679a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i13 = 0;
                while (true) {
                    long j10 = jArr[i13];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i14 = 8;
                        int i15 = 8 - ((~(i13 - length)) >>> 31);
                        int i16 = 0;
                        while (i16 < i15) {
                            if ((j10 & 255) < 128) {
                                i11 = i12;
                                Q.V v10 = (Q.V) objArr[(i13 << 3) + i16];
                                if (v10 instanceof Q.W) {
                                    ((Q.W) v10).t(AbstractC1227h.a(i11));
                                }
                                I.g.a(this.f5624z, v10, obj);
                            } else {
                                i11 = i12;
                                i14 = i14;
                            }
                            j10 >>= i14;
                            i16++;
                            i12 = i11;
                            i14 = i14;
                        }
                        i10 = i12;
                        if (i15 != i14) {
                            break;
                        }
                    } else {
                        i10 = i12;
                    }
                    if (i13 == length) {
                        break;
                    }
                    i13++;
                    i12 = i10;
                }
            }
            c0804a1K0.y(u10, aVarL.a());
        }
    }

    @Override // G.Q
    public InterfaceC0872x1 c(InterfaceC0872x1 interfaceC0872x1) {
        InterfaceC0872x1 interfaceC0872x2 = this.f5604F;
        this.f5604F = interfaceC0872x1;
        return interfaceC0872x2;
    }

    @Override // G.Q
    public void d(Function2 function2) {
        try {
            synchronized (this.f5618t) {
                J();
                p225q.O oX = X();
                try {
                    this.f5610L.m0(oX, function2, this.f5604F);
                    Ma.D d10 = Ma.D.f10906a;
                } catch (Throwable th) {
                    this.f5602D = oX;
                    throw th;
                }
            }
        } catch (Throwable th2) {
            try {
                if (!this.f5619u.isEmpty()) {
                    O.o oVar = this.f5609K;
                    try {
                        oVar.r(this.f5619u, this.f5610L.M0());
                        oVar.j();
                    } finally {
                        oVar.i();
                    }
                }
                throw th2;
            } catch (Throwable th3) {
                x();
                throw th3;
            }
        }
    }

    @Override // G.InterfaceC0860t1
    public void deactivate() {
        synchronized (this.f5618t) {
            try {
                if (!(this.f5605G == null)) {
                    S0.b("Deactivate is not supported while pausable composition is in progress");
                }
                boolean z10 = this.f5620v.z() > 0;
                if (z10 || !this.f5619u.isEmpty()) {
                    O.v vVar = O.v.f11819a;
                    Object objA = vVar.a("Compose:deactivate");
                    try {
                        O.o oVar = this.f5609K;
                        try {
                            oVar.r(this.f5619u, this.f5610L.M0());
                            if (z10) {
                                this.f5616r.j();
                                D1 d1L = this.f5620v.L();
                                try {
                                    AbstractC0867w.v(d1L, this.f5609K);
                                    Ma.D d10 = Ma.D.f10906a;
                                    d1L.J(true);
                                    this.f5616r.f();
                                    oVar.m();
                                } catch (Throwable th) {
                                    d1L.J(false);
                                    throw th;
                                }
                            }
                            oVar.j();
                            oVar.i();
                            Ma.D d11 = Ma.D.f10906a;
                            vVar.b(objA);
                        } catch (Throwable th2) {
                            oVar.i();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        O.v.f11819a.b(objA);
                        throw th3;
                    }
                }
                I.g.b(this.f5621w);
                I.g.b(this.f5624z);
                I.g.b(this.f5602D);
                this.f5599A.a();
                this.f5600B.a();
                this.f5610L.s0();
                this.f5613O = 1;
                Ma.D d12 = Ma.D.f10906a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // G.InterfaceC0810c1
    public void e(C0804a1 c0804a1) {
        this.f5603E = true;
        T();
    }

    @Override // G.Q
    public void f() {
        synchronized (this.f5618t) {
            try {
                if (this.f5600B.d()) {
                    D(this.f5600B);
                }
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                try {
                    if (!this.f5619u.isEmpty()) {
                        O.o oVar = this.f5609K;
                        try {
                            oVar.r(this.f5619u, this.f5610L.M0());
                            oVar.j();
                        } finally {
                            oVar.i();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    x();
                    throw th2;
                }
            }
        }
    }

    @Override // G.K0
    public N0 g(Function2 function2) {
        return H(F(), function2);
    }

    @Override // G.InterfaceC0870x
    public boolean h() {
        return this.f5613O == 3;
    }

    @Override // G.Q
    public void i(AbstractC0862u0 abstractC0862u0) {
        O.o oVar = this.f5609K;
        try {
            oVar.r(this.f5619u, this.f5610L.M0());
            D1 d1L = abstractC0862u0.a().L();
            try {
                AbstractC0867w.O(d1L, this.f5609K);
                Ma.D d10 = Ma.D.f10906a;
                d1L.J(true);
                oVar.m();
                oVar.i();
            } catch (Throwable th) {
                d1L.J(false);
                throw th;
            }
        } catch (Throwable th2) {
            oVar.i();
            throw th2;
        }
    }

    @Override // G.InterfaceC0810c1
    public EnumC0833k0 j(C0804a1 c0804a1, Object obj) {
        B b10;
        if (c0804a1.j()) {
            c0804a1.F(true);
        }
        C0805b c0805bH = c0804a1.h();
        if (c0805bH == null || !c0805bH.b()) {
            return EnumC0833k0.IGNORED;
        }
        if (!this.f5620v.M(c0805bH)) {
            synchronized (this.f5618t) {
                b10 = this.f5606H;
            }
            return (b10 == null || !b10.Y(c0804a1, obj)) ? EnumC0833k0.IGNORED : EnumC0833k0.IMMINENT;
        }
        if (!c0804a1.i()) {
            return EnumC0833k0.IGNORED;
        }
        EnumC0833k0 enumC0833k0R = R(c0804a1, c0805bH, obj);
        if (enumC0833k0R != EnumC0833k0.IGNORED) {
            T();
        }
        return enumC0833k0R;
    }

    @Override // G.InterfaceC0870x
    public void k(Function2 function2) {
        boolean zF = F();
        M();
        if (zF) {
            I(function2);
        } else {
            G(function2);
        }
    }

    @Override // G.Q
    public void l(List list) {
        int size = list.size();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                z10 = true;
                break;
            } else if (!p026bb.n.c(((C0865v0) ((Pair) list.get(i10)).c()).b(), this)) {
                break;
            } else {
                i10++;
            }
        }
        if (!z10) {
            AbstractC0867w.t("Check failed");
        }
        try {
            this.f5610L.T0(list);
            Ma.D d10 = Ma.D.f10906a;
        } catch (Throwable th) {
            try {
                if (!this.f5619u.isEmpty()) {
                    O.o oVar = this.f5609K;
                    try {
                        oVar.r(this.f5619u, this.f5610L.M0());
                        oVar.j();
                    } finally {
                        oVar.i();
                    }
                }
                throw th;
            } catch (Throwable th2) {
                x();
                throw th2;
            }
        }
    }

    @Override // G.Q
    public Object m(Q q10, int i10, p012ab.a aVar) {
        if (q10 == null || p026bb.n.c(q10, this) || i10 < 0) {
            return aVar.invoke();
        }
        this.f5606H = (B) q10;
        this.f5607I = i10;
        try {
            return aVar.invoke();
        } finally {
            this.f5606H = null;
            this.f5607I = 0;
        }
    }

    @Override // G.Q
    public boolean n() {
        synchronized (this.f5618t) {
            O0 o10 = this.f5605G;
            if (o10 != null && !o10.e()) {
                o10.g();
                return false;
            }
            J();
            try {
                p225q.O oX = X();
                try {
                    boolean zF1 = this.f5610L.f1(oX, this.f5604F);
                    if (!zF1) {
                        K();
                    }
                    return zF1;
                } catch (Throwable th) {
                    this.f5602D = oX;
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    if (!this.f5619u.isEmpty()) {
                        O.o oVar = this.f5609K;
                        try {
                            oVar.r(this.f5619u, this.f5610L.M0());
                            oVar.j();
                        } finally {
                            oVar.i();
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    x();
                    throw th3;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0059 A[LOOP:0: B:7:0x0016->B:21:0x0059, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x007d A[SYNTHETIC] */
    @Override // G.Q
    public boolean o(Set set) {
        if (set instanceof I.e) {
            p225q.b0 b0VarA = ((I.e) set).a();
            Object[] objArr = b0VarA.f41724b;
            long[] jArr = b0VarA.f41723a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                loop0: while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                Object obj = objArr[(i10 << 3) + i12];
                                if (I.g.e(this.f5621w, obj) || I.g.e(this.f5624z, obj)) {
                                    break loop0;
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i11 == 8) {
                            if (i10 != length) {
                                i10++;
                            }
                        }
                    } else if (i10 != length) {
                        i10++;
                    }
                }
                return true;
            }
        } else {
            for (Object obj2 : set) {
                if (I.g.e(this.f5621w, obj2) || I.g.e(this.f5624z, obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // G.Q
    public void p(Set set) {
        Object obj;
        Object objB;
        do {
            obj = this.f5617s.get();
            if (obj == null || p026bb.n.c(obj, C.f5630a)) {
                objB = set;
            } else if (obj instanceof Set) {
                objB = new Set[]{obj, set};
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.f5617s).toString());
                }
                p026bb.n.e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.collections.Set<kotlin.Any>>");
                objB = AbstractC1193n.B((Set[]) obj, set);
            }
        } while (!p253s.G.a(this.f5617s, obj, objB));
        if (obj == null) {
            synchronized (this.f5618t) {
                K();
                Ma.D d10 = Ma.D.f10906a;
            }
        }
    }

    @Override // G.Q
    public void q(p012ab.a aVar) {
        this.f5610L.d1(aVar);
    }

    @Override // G.Q
    public void r() {
        synchronized (this.f5618t) {
            try {
                D(this.f5599A);
                K();
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                try {
                    if (!this.f5619u.isEmpty()) {
                        O.o oVar = this.f5609K;
                        try {
                            oVar.r(this.f5619u, this.f5610L.M0());
                            oVar.j();
                        } finally {
                            oVar.i();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    x();
                    throw th2;
                }
            }
        }
    }

    @Override // G.Q
    public boolean s() {
        return this.f5610L.X0();
    }

    @Override // G.InterfaceC0860t1
    public void t(Function2 function2) {
        F();
        M();
        I(function2);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[Catch: all -> 0x004f, LOOP:0: B:11:0x001f->B:23:0x0059, LOOP_END, TryCatch #0 {all -> 0x004f, blocks: (B:4:0x0003, B:6:0x000e, B:8:0x0012, B:11:0x001f, B:13:0x002f, B:15:0x003b, B:17:0x0044, B:20:0x0051, B:23:0x0059, B:24:0x005c, B:25:0x0061), top: B:30:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0061 A[EDGE_INSN: B:33:0x0061->B:25:0x0061 BREAK  A[LOOP:0: B:11:0x001f->B:23:0x0059], SYNTHETIC] */
    @Override // G.Q
    public void u(Object obj) {
        synchronized (this.f5618t) {
            try {
                S(obj);
                Object objE = this.f5624z.e(obj);
                if (objE != null) {
                    if (objE instanceof p225q.P) {
                        p225q.P p10 = (p225q.P) objE;
                        Object[] objArr = p10.f41724b;
                        long[] jArr = p10.f41723a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i10 = 0;
                            while (true) {
                                long j10 = jArr[i10];
                                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i10 != length) {
                                        break;
                                        break;
                                    }
                                    i10++;
                                } else {
                                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                                    for (int i12 = 0; i12 < i11; i12++) {
                                        if ((255 & j10) < 128) {
                                            S((U) objArr[(i10 << 3) + i12]);
                                        }
                                        j10 >>= 8;
                                    }
                                    if (i11 != 8) {
                                        break;
                                    } else if (i10 != length) {
                                        break;
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                        }
                    } else {
                        S((U) objE);
                    }
                }
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // G.InterfaceC0870x
    public boolean v() {
        boolean z10;
        synchronized (this.f5618t) {
            z10 = I.g.f(this.f5602D) > 0;
        }
        return z10;
    }

    @Override // G.K0
    public N0 w(Function2 function2) {
        F();
        M();
        return H(true, function2);
    }

    @Override // G.Q
    public void x() {
        this.f5617s.set(null);
        this.f5599A.a();
        this.f5600B.a();
        if (this.f5619u.isEmpty()) {
            return;
        }
        O.o oVar = this.f5609K;
        try {
            oVar.r(this.f5619u, this.f5610L.M0());
            oVar.j();
        } finally {
            oVar.i();
        }
    }

    @Override // G.Q
    public void y() {
        synchronized (this.f5618t) {
            try {
                this.f5610L.j0();
                if (!this.f5619u.isEmpty()) {
                    O.o oVar = this.f5609K;
                    try {
                        oVar.r(this.f5619u, this.f5610L.M0());
                        oVar.j();
                        oVar.i();
                    } catch (Throwable th) {
                        oVar.i();
                        throw th;
                    }
                }
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th2) {
                try {
                    if (!this.f5619u.isEmpty()) {
                        O.o oVar2 = this.f5609K;
                        try {
                            oVar2.r(this.f5619u, this.f5610L.M0());
                            oVar2.j();
                        } finally {
                            oVar2.i();
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    x();
                    throw th3;
                }
            }
        }
    }

    @Override // G.Q
    public void z() {
        synchronized (this.f5618t) {
            try {
                for (Object obj : this.f5620v.B()) {
                    C0804a1 c0804a1 = obj instanceof C0804a1 ? (C0804a1) obj : null;
                    if (c0804a1 != null) {
                        c0804a1.invalidate();
                    }
                }
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public /* synthetic */ B(AbstractC0873y abstractC0873y, InterfaceC0811d interfaceC0811d, Qa.i iVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC0873y, interfaceC0811d, (i10 & 4) != 0 ? null : iVar);
    }
}
