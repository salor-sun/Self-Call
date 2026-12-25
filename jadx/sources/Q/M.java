package Q;

import G.AbstractC0867w;
import G.P1;
import G.Q1;
import G.S0;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p225q.b0;

/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f13140l = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function1 f13141a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13143c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterfaceC1226g f13148h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f13149i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f13150j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference f13142b = new AtomicReference(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function2 f13144d = new Function2() { // from class: Q.J
        @Override // kotlin.jvm.functions.Function2
        public final Object w(Object obj, Object obj2) {
            return M.e(this.f13137q, (Set) obj, (AbstractC1231l) obj2);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Function1 f13145e = new Function1() { // from class: Q.K
        @Override // kotlin.jvm.functions.Function1
        public final Object c(Object obj) {
            return M.k(this.f13138q, obj);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final I.c f13146f = new I.c(new a[16], 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f13147g = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f13151k = -1;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Function1 f13152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f13153b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p225q.K f13154c;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f13161j;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f13155d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p225q.O f13156e = I.g.d(null, 1, null);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final p225q.O f13157f = new p225q.O(0, 1, null);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final p225q.P f13158g = new p225q.P(0, 1, null);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final I.c f13159h = new I.c(new G.U[16], 0);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final G.V f13160i = new C0192a();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final p225q.O f13162k = I.g.d(null, 1, null);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final HashMap f13163l = new HashMap();

        /* JADX INFO: renamed from: Q.M$a$a, reason: collision with other inner class name */
        public static final class C0192a implements G.V {
            C0192a() {
            }

            @Override // G.V
            public void a(G.U u10) {
                a.this.f13161j--;
            }

            @Override // G.V
            public void b(G.U u10) {
                a.this.f13161j++;
            }
        }

        public a(Function1 function1) {
            this.f13152a = function1;
        }

        private final void d(Object obj) {
            int i10 = this.f13155d;
            p225q.K k10 = this.f13154c;
            if (k10 == null) {
                return;
            }
            long[] jArr = k10.f41679a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                long j10 = jArr[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j10) < 128) {
                            int i14 = (i11 << 3) + i13;
                            Object obj2 = k10.f41680b[i14];
                            boolean z10 = k10.f41681c[i14] != i10;
                            if (z10) {
                                l(obj, obj2);
                            }
                            if (z10) {
                                k10.s(i14);
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i12 != 8) {
                        return;
                    }
                }
                if (i11 == length) {
                    return;
                } else {
                    i11++;
                }
            }
        }

        private final void k(Object obj, int i10, Object obj2, p225q.K k10) {
            int i11;
            int i12;
            int i13;
            if (this.f13161j > 0) {
                return;
            }
            int iQ = k10.q(obj, i10, -1);
            int i14 = 2;
            if (!(obj instanceof G.U) || iQ == i10) {
                i11 = 2;
                i12 = -1;
            } else {
                G.U.a aVarL = ((G.U) obj).l();
                this.f13163l.put(obj, aVarL.a());
                p225q.S sB = aVarL.b();
                p225q.O o10 = this.f13162k;
                I.g.h(o10, obj);
                Object[] objArr = sB.f41680b;
                long[] jArr = sB.f41679a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j10 = jArr[i15];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i16 = 8 - ((~(i15 - length)) >>> 31);
                            int i17 = 0;
                            while (i17 < i16) {
                                if ((j10 & 255) < 128) {
                                    i13 = i14;
                                    V v10 = (V) objArr[(i15 << 3) + i17];
                                    if (v10 instanceof W) {
                                        ((W) v10).t(AbstractC1227h.a(i13));
                                    }
                                    I.g.a(o10, v10, obj);
                                } else {
                                    i13 = i14;
                                }
                                j10 >>= 8;
                                i17++;
                                i14 = i13;
                            }
                            i11 = i14;
                            if (i16 != 8) {
                                break;
                            }
                        } else {
                            i11 = i14;
                        }
                        if (i15 == length) {
                            break;
                        }
                        i15++;
                        i14 = i11;
                    }
                } else {
                    i11 = 2;
                }
                i12 = -1;
            }
            if (iQ == i12) {
                if (obj instanceof W) {
                    ((W) obj).t(AbstractC1227h.a(i11));
                }
                I.g.a(this.f13156e, obj, obj2);
            }
        }

        private final void l(Object obj, Object obj2) {
            I.g.g(this.f13156e, obj2, obj);
            if (!(obj2 instanceof G.U) || I.g.e(this.f13156e, obj2)) {
                return;
            }
            I.g.h(this.f13162k, obj2);
            this.f13163l.remove(obj2);
        }

        public final void c() {
            I.g.b(this.f13156e);
            this.f13157f.k();
            I.g.b(this.f13162k);
            this.f13163l.clear();
        }

        public final Function1 e() {
            return this.f13152a;
        }

        public final boolean f() {
            return this.f13157f.i();
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0044 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:15:0x0046 A[LOOP:0: B:5:0x0011->B:15:0x0046, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:19:0x0049 A[EDGE_INSN: B:19:0x0049->B:16:0x0049 BREAK  A[LOOP:0: B:5:0x0011->B:15:0x0046], SYNTHETIC] */
        public final void g() {
            p225q.P p10 = this.f13158g;
            Function1 function1 = this.f13152a;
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
                                function1.c(objArr[(i10 << 3) + i12]);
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
            p10.m();
        }

        public final void h(Object obj, Function1 function1, p012ab.a aVar) {
            Object obj2 = this.f13153b;
            p225q.K k10 = this.f13154c;
            int i10 = this.f13155d;
            this.f13153b = obj;
            this.f13154c = (p225q.K) this.f13157f.e(obj);
            if (this.f13155d == -1) {
                this.f13155d = Long.hashCode(AbstractC1241w.M().i());
            }
            G.V v10 = this.f13160i;
            I.c cVarA = Q1.a();
            try {
                cVarA.b(v10);
                AbstractC1231l.f13229e.g(function1, null, aVar);
                cVarA.t(cVarA.o() - 1);
                Object obj3 = this.f13153b;
                p026bb.n.d(obj3);
                d(obj3);
                this.f13153b = obj2;
                this.f13154c = k10;
                this.f13155d = i10;
            } catch (Throwable th) {
                cVarA.t(cVarA.o() - 1);
                throw th;
            }
        }

        /* JADX WARN: Code duplicated, block: B:102:0x0245  */
        /* JADX WARN: Code duplicated, block: B:122:0x02a8 A[DONT_INVERT, PHI: r11
          0x02a8: PHI (r11v44 boolean) = (r11v43 boolean), (r11v45 boolean) binds: [B:113:0x0280, B:121:0x02a6] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:123:0x02aa A[LOOP:6: B:112:0x0276->B:123:0x02aa, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:181:0x0402 A[DONT_INVERT, PHI: r13
          0x0402: PHI (r13v8 boolean) = (r13v7 boolean), (r13v10 boolean) binds: [B:172:0x03d6, B:180:0x0400] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:182:0x0404 A[LOOP:14: B:171:0x03c8->B:182:0x0404, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:185:0x0414  */
        /* JADX WARN: Code duplicated, block: B:219:0x04ca A[DONT_INVERT, PHI: r11
          0x04ca: PHI (r11v15 boolean) = (r11v14 boolean), (r11v16 boolean) binds: [B:210:0x04a2, B:218:0x04c8] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:220:0x04cc A[LOOP:18: B:209:0x0498->B:220:0x04cc, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:224:0x04dc  */
        /* JADX WARN: Code duplicated, block: B:264:0x0162 A[EDGE_INSN: B:264:0x0162->B:61:0x0162 BREAK  A[LOOP:4: B:46:0x010c->B:58:0x0148], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:269:0x02b1 A[EDGE_INSN: B:269:0x02b1->B:125:0x02b1 BREAK  A[LOOP:6: B:112:0x0276->B:123:0x02aa], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:274:0x023c A[EDGE_INSN: B:274:0x023c->B:100:0x023c BREAK  A[LOOP:8: B:87:0x0201->B:98:0x0235], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:288:0x040b A[EDGE_INSN: B:288:0x040b->B:183:0x040b BREAK  A[LOOP:14: B:171:0x03c8->B:182:0x0404], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:296:0x04d3 A[EDGE_INSN: B:296:0x04d3->B:222:0x04d3 BREAK  A[LOOP:18: B:209:0x0498->B:220:0x04cc], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:57:0x0146 A[DONT_INVERT, PHI: r37
          0x0146: PHI (r37v5 boolean) = (r37v4 boolean), (r37v6 boolean) binds: [B:47:0x011a, B:56:0x0144] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:58:0x0148 A[LOOP:4: B:46:0x010c->B:58:0x0148, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:60:0x015c  */
        /* JADX WARN: Code duplicated, block: B:97:0x0233 A[DONT_INVERT, PHI: r11
          0x0233: PHI (r11v55 boolean) = (r11v54 boolean), (r11v56 boolean) binds: [B:88:0x020b, B:96:0x0231] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:98:0x0235 A[LOOP:8: B:87:0x0201->B:98:0x0235, LOOP_END] */
        public final boolean i(Set set) {
            boolean z10;
            Iterator it;
            p225q.O o10;
            Object objE;
            long[] jArr;
            Object[] objArr;
            Iterator it2;
            p225q.O o11;
            long[] jArr2;
            Object[] objArr2;
            long[] jArr3;
            Object[] objArr3;
            String str;
            int i10;
            Object[] objArr4;
            String str2;
            int i11;
            int i12;
            long j10;
            int i13;
            int i14;
            Object obj;
            Object obj2;
            String str3;
            Object obj3;
            int i15;
            long j11;
            int i16;
            p225q.O o12 = this.f13162k;
            HashMap map = this.f13163l;
            p225q.O o13 = this.f13156e;
            p225q.P p10 = this.f13158g;
            String str4 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>";
            int i17 = 8;
            if (set instanceof I.e) {
                b0 b0VarA = ((I.e) set).a();
                Object[] objArr5 = b0VarA.f41724b;
                long[] jArr4 = b0VarA.f41723a;
                int length = jArr4.length - 2;
                if (length >= 0) {
                    int i18 = 0;
                    z10 = false;
                    while (true) {
                        long j12 = jArr4[i18];
                        if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i19 = 8 - ((~(i18 - length)) >>> 31);
                            int i20 = 0;
                            while (i20 < i19) {
                                if ((j12 & 255) < 128) {
                                    int i21 = i17;
                                    Object obj4 = objArr5[(i18 << 3) + i20];
                                    if (obj4 instanceof W) {
                                        objArr4 = objArr5;
                                        if (!((W) obj4).m(AbstractC1227h.a(2))) {
                                            str2 = str4;
                                            i11 = length;
                                            i12 = i18;
                                            j10 = j12;
                                            i13 = i19;
                                        }
                                        i14 = 8;
                                    } else {
                                        objArr4 = objArr5;
                                    }
                                    if (I.g.e(o12, obj4)) {
                                        Object objE2 = o12.e(obj4);
                                        if (objE2 == null) {
                                            str2 = str4;
                                            obj2 = obj4;
                                            i11 = length;
                                            i12 = i18;
                                            j10 = j12;
                                            i13 = i19;
                                        } else if (objE2 instanceof p225q.P) {
                                            p225q.P p11 = (p225q.P) objE2;
                                            Object[] objArr6 = p11.f41724b;
                                            long[] jArr5 = p11.f41723a;
                                            int length2 = jArr5.length - 2;
                                            if (length2 >= 0) {
                                                j10 = j12;
                                                int i22 = 0;
                                                boolean z11 = z10;
                                                while (true) {
                                                    long j13 = jArr5[i22];
                                                    i11 = length;
                                                    i12 = i18;
                                                    if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i23 = 8 - ((~(i22 - length2)) >>> 31);
                                                        int i24 = 0;
                                                        while (i24 < i23) {
                                                            if ((j13 & 255) < 128) {
                                                                i15 = i24;
                                                                G.U u10 = (G.U) objArr6[(i22 << 3) + i24];
                                                                p026bb.n.e(u10, str4);
                                                                j11 = j13;
                                                                Object obj5 = map.get(u10);
                                                                P1 p1C = u10.c();
                                                                if (p1C == null) {
                                                                    p1C = Q1.k();
                                                                }
                                                                boolean z12 = z11;
                                                                if (p1C.b(u10.l().a(), obj5)) {
                                                                    str3 = str4;
                                                                    obj3 = obj4;
                                                                    i16 = i19;
                                                                    this.f13159h.b(u10);
                                                                    z11 = z12;
                                                                } else {
                                                                    Object objE3 = o13.e(u10);
                                                                    if (objE3 == null) {
                                                                        str3 = str4;
                                                                        obj3 = obj4;
                                                                        i16 = i19;
                                                                        z11 = z12;
                                                                    } else if (objE3 instanceof p225q.P) {
                                                                        p225q.P p12 = (p225q.P) objE3;
                                                                        Object[] objArr7 = p12.f41724b;
                                                                        long[] jArr6 = p12.f41723a;
                                                                        int length3 = jArr6.length - 2;
                                                                        if (length3 >= 0) {
                                                                            i16 = i19;
                                                                            int i25 = 0;
                                                                            while (true) {
                                                                                long j14 = jArr6[i25];
                                                                                str3 = str4;
                                                                                obj3 = obj4;
                                                                                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                                    if (i25 != length3) {
                                                                                        break;
                                                                                        break;
                                                                                    }
                                                                                    i25++;
                                                                                    str4 = str3;
                                                                                    obj4 = obj3;
                                                                                    i21 = 8;
                                                                                } else {
                                                                                    int i26 = 8 - ((~(i25 - length3)) >>> 31);
                                                                                    for (int i27 = 0; i27 < i26; i27++) {
                                                                                        if ((j14 & 255) < 128) {
                                                                                            p10.h(objArr7[(i25 << 3) + i27]);
                                                                                            z12 = true;
                                                                                        }
                                                                                        j14 >>= i21;
                                                                                    }
                                                                                    if (i26 != i21) {
                                                                                        break;
                                                                                    }
                                                                                    if (i25 != length3) {
                                                                                        break;
                                                                                    }
                                                                                    i25++;
                                                                                    str4 = str3;
                                                                                    obj4 = obj3;
                                                                                    i21 = 8;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            str3 = str4;
                                                                            obj3 = obj4;
                                                                            i16 = i19;
                                                                        }
                                                                        z11 = z12;
                                                                    } else {
                                                                        str3 = str4;
                                                                        obj3 = obj4;
                                                                        i16 = i19;
                                                                        p10.h(objE3);
                                                                        z11 = true;
                                                                    }
                                                                    Ma.D d10 = Ma.D.f10906a;
                                                                }
                                                            } else {
                                                                str3 = str4;
                                                                obj3 = obj4;
                                                                i15 = i24;
                                                                j11 = j13;
                                                                i16 = i19;
                                                            }
                                                            j13 = j11 >> 8;
                                                            i24 = i15 + 1;
                                                            i21 = 8;
                                                            i19 = i16;
                                                            str4 = str3;
                                                            obj4 = obj3;
                                                        }
                                                        str2 = str4;
                                                        obj2 = obj4;
                                                        boolean z13 = z11;
                                                        i13 = i19;
                                                        if (i23 != i21) {
                                                            z10 = z13;
                                                            break;
                                                        }
                                                        z11 = z13;
                                                    } else {
                                                        str2 = str4;
                                                        obj2 = obj4;
                                                        i13 = i19;
                                                    }
                                                    if (i22 == length2) {
                                                        z10 = z11;
                                                        break;
                                                    }
                                                    i22++;
                                                    length = i11;
                                                    i18 = i12;
                                                    i19 = i13;
                                                    str4 = str2;
                                                    obj4 = obj2;
                                                    i21 = 8;
                                                }
                                            } else {
                                                str2 = str4;
                                                obj2 = obj4;
                                                i11 = length;
                                                i12 = i18;
                                                j10 = j12;
                                                i13 = i19;
                                            }
                                        } else {
                                            str2 = str4;
                                            obj2 = obj4;
                                            i11 = length;
                                            i12 = i18;
                                            j10 = j12;
                                            i13 = i19;
                                            G.U u11 = (G.U) objE2;
                                            Object obj6 = map.get(u11);
                                            P1 p1C2 = u11.c();
                                            if (p1C2 == null) {
                                                p1C2 = Q1.k();
                                            }
                                            if (p1C2.b(u11.l().a(), obj6)) {
                                                this.f13159h.b(u11);
                                            } else {
                                                Object objE4 = o13.e(u11);
                                                if (objE4 != null) {
                                                    if (objE4 instanceof p225q.P) {
                                                        p225q.P p13 = (p225q.P) objE4;
                                                        Object[] objArr8 = p13.f41724b;
                                                        long[] jArr7 = p13.f41723a;
                                                        int length4 = jArr7.length - 2;
                                                        if (length4 >= 0) {
                                                            int i28 = 0;
                                                            while (true) {
                                                                long j15 = jArr7[i28];
                                                                if ((((~j15) << 7) & j15 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                    if (i28 != length4) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i28++;
                                                                } else {
                                                                    int i29 = 8 - ((~(i28 - length4)) >>> 31);
                                                                    for (int i30 = 0; i30 < i29; i30++) {
                                                                        if ((j15 & 255) < 128) {
                                                                            p10.h(objArr8[(i28 << 3) + i30]);
                                                                            z10 = true;
                                                                        }
                                                                        j15 >>= 8;
                                                                    }
                                                                    if (i29 != 8) {
                                                                        break;
                                                                    }
                                                                    if (i28 != length4) {
                                                                        break;
                                                                    }
                                                                    i28++;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        p10.h(objE4);
                                                        z10 = true;
                                                    }
                                                }
                                                Ma.D d11 = Ma.D.f10906a;
                                            }
                                        }
                                        obj = obj2;
                                    } else {
                                        str2 = str4;
                                        i11 = length;
                                        i12 = i18;
                                        j10 = j12;
                                        i13 = i19;
                                        obj = obj4;
                                    }
                                    Object objE5 = o13.e(obj);
                                    if (objE5 != null) {
                                        if (objE5 instanceof p225q.P) {
                                            p225q.P p14 = (p225q.P) objE5;
                                            Object[] objArr9 = p14.f41724b;
                                            long[] jArr8 = p14.f41723a;
                                            int length5 = jArr8.length - 2;
                                            if (length5 >= 0) {
                                                int i31 = 0;
                                                while (true) {
                                                    long j16 = jArr8[i31];
                                                    if ((((~j16) << 7) & j16 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                        if (i31 != length5) {
                                                            break;
                                                            break;
                                                        }
                                                        i31++;
                                                    } else {
                                                        int i32 = 8 - ((~(i31 - length5)) >>> 31);
                                                        for (int i33 = 0; i33 < i32; i33++) {
                                                            if ((j16 & 255) < 128) {
                                                                p10.h(objArr9[(i31 << 3) + i33]);
                                                                z10 = true;
                                                            }
                                                            j16 >>= 8;
                                                        }
                                                        if (i32 != 8) {
                                                            break;
                                                        }
                                                        if (i31 != length5) {
                                                            break;
                                                        }
                                                        i31++;
                                                    }
                                                }
                                            }
                                        } else {
                                            p10.h(objE5);
                                            z10 = true;
                                        }
                                    }
                                    i14 = 8;
                                } else {
                                    objArr4 = objArr5;
                                    str2 = str4;
                                    i11 = length;
                                    i12 = i18;
                                    j10 = j12;
                                    i13 = i19;
                                    i14 = i17;
                                }
                                j12 = j10 >> i14;
                                i20++;
                                objArr5 = objArr4;
                                i17 = i14;
                                jArr4 = jArr4;
                                length = i11;
                                i18 = i12;
                                i19 = i13;
                                str4 = str2;
                            }
                            jArr3 = jArr4;
                            objArr3 = objArr5;
                            str = str4;
                            int i34 = length;
                            int i35 = i18;
                            if (i19 != i17) {
                                break;
                            }
                            length = i34;
                            i10 = i35;
                        } else {
                            jArr3 = jArr4;
                            objArr3 = objArr5;
                            str = str4;
                            i10 = i18;
                        }
                        if (i10 == length) {
                            break;
                        }
                        i18 = i10 + 1;
                        objArr5 = objArr3;
                        jArr4 = jArr3;
                        str4 = str;
                        i17 = 8;
                    }
                } else {
                    z10 = false;
                }
            } else {
                Iterator it3 = set.iterator();
                z10 = false;
                while (it3.hasNext()) {
                    Object next = it3.next();
                    if (!(next instanceof W) || ((W) next).m(AbstractC1227h.a(2))) {
                        if (!I.g.e(o12, next) || (objE = o12.e(next)) == null) {
                            it = it3;
                            o10 = o12;
                        } else if (objE instanceof p225q.P) {
                            p225q.P p15 = (p225q.P) objE;
                            Object[] objArr10 = p15.f41724b;
                            long[] jArr9 = p15.f41723a;
                            int length6 = jArr9.length - 2;
                            if (length6 >= 0) {
                                int i36 = 0;
                                while (true) {
                                    long j17 = jArr9[i36];
                                    if ((((~j17) << 7) & j17 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i37 = 8 - ((~(i36 - length6)) >>> 31);
                                        int i38 = 0;
                                        while (i38 < i37) {
                                            if ((j17 & 255) < 128) {
                                                it2 = it3;
                                                G.U u12 = (G.U) objArr10[(i36 << 3) + i38];
                                                o11 = o12;
                                                p026bb.n.e(u12, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
                                                Object obj7 = map.get(u12);
                                                P1 p1C3 = u12.c();
                                                if (p1C3 == null) {
                                                    p1C3 = Q1.k();
                                                }
                                                jArr2 = jArr9;
                                                objArr2 = objArr10;
                                                if (p1C3.b(u12.l().a(), obj7)) {
                                                    j17 = j17;
                                                    this.f13159h.b(u12);
                                                } else {
                                                    Object objE6 = o13.e(u12);
                                                    if (objE6 != null) {
                                                        if (objE6 instanceof p225q.P) {
                                                            p225q.P p16 = (p225q.P) objE6;
                                                            Object[] objArr11 = p16.f41724b;
                                                            long[] jArr10 = p16.f41723a;
                                                            int length7 = jArr10.length - 2;
                                                            if (length7 >= 0) {
                                                                int i39 = 0;
                                                                boolean z14 = z10;
                                                                while (true) {
                                                                    long j18 = jArr10[i39];
                                                                    long[] jArr11 = jArr10;
                                                                    Object[] objArr12 = objArr11;
                                                                    if ((((~j18) << 7) & j18 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                        if (i39 != length7) {
                                                                            break;
                                                                            break;
                                                                        }
                                                                        i39++;
                                                                        objArr11 = objArr12;
                                                                        jArr10 = jArr11;
                                                                    } else {
                                                                        int i40 = 8 - ((~(i39 - length7)) >>> 31);
                                                                        for (int i41 = 0; i41 < i40; i41++) {
                                                                            if ((j18 & 255) < 128) {
                                                                                p10.h(objArr12[(i39 << 3) + i41]);
                                                                                z14 = true;
                                                                            }
                                                                            j18 >>= 8;
                                                                        }
                                                                        if (i40 != 8) {
                                                                            break;
                                                                        }
                                                                        if (i39 != length7) {
                                                                            break;
                                                                        }
                                                                        i39++;
                                                                        objArr11 = objArr12;
                                                                        jArr10 = jArr11;
                                                                    }
                                                                }
                                                                z10 = z14;
                                                            }
                                                        } else {
                                                            p10.h(objE6);
                                                            z10 = true;
                                                        }
                                                    }
                                                    Ma.D d12 = Ma.D.f10906a;
                                                }
                                            } else {
                                                it2 = it3;
                                                o11 = o12;
                                                jArr2 = jArr9;
                                                objArr2 = objArr10;
                                                j17 = j17;
                                            }
                                            j17 >>= 8;
                                            i38++;
                                            it3 = it2;
                                            o12 = o11;
                                            jArr9 = jArr2;
                                            objArr10 = objArr2;
                                        }
                                        it = it3;
                                        o10 = o12;
                                        jArr = jArr9;
                                        objArr = objArr10;
                                        if (i37 != 8) {
                                            break;
                                        }
                                    } else {
                                        it = it3;
                                        o10 = o12;
                                        jArr = jArr9;
                                        objArr = objArr10;
                                    }
                                    if (i36 == length6) {
                                        break;
                                    }
                                    i36++;
                                    it3 = it;
                                    o12 = o10;
                                    jArr9 = jArr;
                                    objArr10 = objArr;
                                }
                            } else {
                                it = it3;
                                o10 = o12;
                            }
                        } else {
                            it = it3;
                            o10 = o12;
                            G.U u13 = (G.U) objE;
                            Object obj8 = map.get(u13);
                            P1 p1C4 = u13.c();
                            if (p1C4 == null) {
                                p1C4 = Q1.k();
                            }
                            if (p1C4.b(u13.l().a(), obj8)) {
                                this.f13159h.b(u13);
                            } else {
                                Object objE7 = o13.e(u13);
                                if (objE7 != null) {
                                    if (objE7 instanceof p225q.P) {
                                        p225q.P p17 = (p225q.P) objE7;
                                        Object[] objArr13 = p17.f41724b;
                                        long[] jArr12 = p17.f41723a;
                                        int length8 = jArr12.length - 2;
                                        if (length8 >= 0) {
                                            int i42 = 0;
                                            while (true) {
                                                long j19 = jArr12[i42];
                                                if ((((~j19) << 7) & j19 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                    if (i42 != length8) {
                                                        break;
                                                        break;
                                                    }
                                                    i42++;
                                                } else {
                                                    int i43 = 8 - ((~(i42 - length8)) >>> 31);
                                                    for (int i44 = 0; i44 < i43; i44++) {
                                                        if ((j19 & 255) < 128) {
                                                            p10.h(objArr13[(i42 << 3) + i44]);
                                                            z10 = true;
                                                        }
                                                        j19 >>= 8;
                                                    }
                                                    if (i43 != 8) {
                                                        break;
                                                    }
                                                    if (i42 != length8) {
                                                        break;
                                                    }
                                                    i42++;
                                                }
                                            }
                                        }
                                    } else {
                                        p10.h(objE7);
                                        z10 = true;
                                    }
                                }
                                Ma.D d13 = Ma.D.f10906a;
                            }
                        }
                        Object objE8 = o13.e(next);
                        if (objE8 != null) {
                            if (objE8 instanceof p225q.P) {
                                p225q.P p18 = (p225q.P) objE8;
                                Object[] objArr14 = p18.f41724b;
                                long[] jArr13 = p18.f41723a;
                                int length9 = jArr13.length - 2;
                                if (length9 >= 0) {
                                    int i45 = 0;
                                    while (true) {
                                        long j20 = jArr13[i45];
                                        if ((((~j20) << 7) & j20 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i46 = 8 - ((~(i45 - length9)) >>> 31);
                                            for (int i47 = 0; i47 < i46; i47++) {
                                                if ((j20 & 255) < 128) {
                                                    p10.h(objArr14[(i45 << 3) + i47]);
                                                    z10 = true;
                                                }
                                                j20 >>= 8;
                                            }
                                            if (i46 != 8) {
                                                break;
                                            }
                                        }
                                        if (i45 == length9) {
                                            break;
                                        }
                                        i45++;
                                    }
                                }
                            } else {
                                p10.h(objE8);
                                z10 = true;
                            }
                        }
                        it3 = it;
                        o12 = o10;
                    } else {
                        it = it3;
                        o10 = o12;
                    }
                    it3 = it;
                    o12 = o10;
                }
            }
            if (this.f13159h.o() != 0) {
                I.c cVar = this.f13159h;
                Object[] objArr15 = cVar.f7230q;
                int iO = cVar.o();
                for (int i48 = 0; i48 < iO; i48++) {
                    n((G.U) objArr15[i48]);
                }
                this.f13159h.l();
            }
            return z10;
        }

        public final void j(Object obj) {
            Object obj2 = this.f13153b;
            p026bb.n.d(obj2);
            int i10 = this.f13155d;
            p225q.K k10 = this.f13154c;
            if (k10 == null) {
                k10 = new p225q.K(0, 1, null);
                this.f13154c = k10;
                this.f13157f.x(obj2, k10);
                Ma.D d10 = Ma.D.f10906a;
            }
            k(obj, i10, obj2, k10);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x009d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:28:0x009f A[LOOP:2: B:16:0x0066->B:28:0x009f, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:29:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:49:0x00ac A[EDGE_INSN: B:49:0x00ac->B:30:0x00ac BREAK  A[LOOP:2: B:16:0x0066->B:28:0x009f], SYNTHETIC] */
        public final void m(Function1 function1) {
            long[] jArr;
            long[] jArr2;
            long j10;
            char c10;
            long j11;
            int i10;
            p225q.O o10 = this.f13157f;
            long[] jArr3 = o10.f41700a;
            int length = jArr3.length - 2;
            if (length < 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                long j12 = jArr3[i11];
                char c11 = 7;
                long j13 = -9187201950435737472L;
                if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8;
                    int i13 = 8 - ((~(i11 - length)) >>> 31);
                    int i14 = 0;
                    while (i14 < i13) {
                        if ((j12 & 255) < 128) {
                            int i15 = (i11 << 3) + i14;
                            c10 = c11;
                            Object obj = o10.f41701b[i15];
                            j11 = j13;
                            p225q.K k10 = (p225q.K) o10.f41702c[i15];
                            Boolean bool = (Boolean) function1.c(obj);
                            if (bool.booleanValue()) {
                                Object[] objArr = k10.f41680b;
                                int[] iArr = k10.f41681c;
                                long[] jArr4 = k10.f41679a;
                                int i16 = i12;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    jArr2 = jArr3;
                                    j10 = j12;
                                    int i17 = 0;
                                    while (true) {
                                        long j14 = jArr4[i17];
                                        long[] jArr5 = jArr4;
                                        if ((((~j14) << c10) & j14 & j11) != j11) {
                                            int i18 = 8 - ((~(i17 - length2)) >>> 31);
                                            for (int i19 = 0; i19 < i18; i19++) {
                                                if ((j14 & 255) < 128) {
                                                    int i20 = (i17 << 3) + i19;
                                                    Object obj2 = objArr[i20];
                                                    int i21 = iArr[i20];
                                                    l(obj, obj2);
                                                }
                                                j14 >>= i16;
                                            }
                                            if (i18 != i16) {
                                                break;
                                            }
                                            if (i17 != length2) {
                                                break;
                                            }
                                            i17++;
                                            jArr4 = jArr5;
                                            i16 = 8;
                                        } else if (i17 != length2) {
                                            break;
                                            break;
                                        } else {
                                            i17++;
                                            jArr4 = jArr5;
                                            i16 = 8;
                                        }
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    j10 = j12;
                                }
                            } else {
                                jArr2 = jArr3;
                                j10 = j12;
                            }
                            if (bool.booleanValue()) {
                                o10.v(i15);
                            }
                            i10 = 8;
                        } else {
                            jArr2 = jArr3;
                            j10 = j12;
                            c10 = c11;
                            j11 = j13;
                            i10 = i12;
                        }
                        i14++;
                        i12 = i10;
                        j12 = j10 >> i10;
                        c11 = c10;
                        j13 = j11;
                        jArr3 = jArr2;
                    }
                    jArr = jArr3;
                    if (i13 != i12) {
                        return;
                    }
                } else {
                    jArr = jArr3;
                }
                if (i11 == length) {
                    return;
                }
                i11++;
                jArr3 = jArr;
            }
        }

        public final void n(G.U u10) {
            long[] jArr;
            p225q.K k10;
            p225q.O o10 = this.f13157f;
            int iHashCode = Long.hashCode(AbstractC1241w.M().i());
            Object objE = this.f13156e.e(u10);
            if (objE == null) {
                return;
            }
            if (!(objE instanceof p225q.P)) {
                p225q.K k11 = (p225q.K) o10.e(objE);
                if (k11 == null) {
                    k11 = new p225q.K(0, 1, null);
                    o10.x(objE, k11);
                    Ma.D d10 = Ma.D.f10906a;
                }
                k(u10, iHashCode, objE, k11);
                return;
            }
            p225q.P p10 = (p225q.P) objE;
            Object[] objArr = p10.f41724b;
            long[] jArr2 = p10.f41723a;
            int length = jArr2.length - 2;
            if (length < 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                long j10 = jArr2[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8;
                    int i12 = 8 - ((~(i10 - length)) >>> 31);
                    int i13 = 0;
                    while (i13 < i12) {
                        if ((j10 & 255) < 128) {
                            Object obj = objArr[(i10 << 3) + i13];
                            p225q.K k12 = (p225q.K) o10.e(obj);
                            if (k12 == null) {
                                k10 = new p225q.K(0, 1, null);
                                o10.x(obj, k10);
                                Ma.D d11 = Ma.D.f10906a;
                            } else {
                                k10 = k12;
                            }
                            k(u10, iHashCode, obj, k10);
                        }
                        j10 >>= i11;
                        i13++;
                        i11 = i11;
                        jArr2 = jArr2;
                    }
                    jArr = jArr2;
                    if (i12 != i11) {
                        return;
                    }
                } else {
                    jArr = jArr2;
                }
                if (i10 == length) {
                    return;
                }
                i10++;
                jArr2 = jArr;
            }
        }
    }

    public M(Function1 function1) {
        this.f13141a = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void d(Set set) {
        Object obj;
        Set setF0;
        do {
            obj = this.f13142b.get();
            if (obj == null) {
                setF0 = set;
            } else if (obj instanceof Set) {
                setF0 = AbstractC1199u.o(obj, set);
            } else {
                if (!(obj instanceof List)) {
                    m();
                    throw new Ma.g();
                }
                setF0 = AbstractC1199u.F0((Collection) obj, AbstractC1199u.e(set));
            }
        } while (!p253s.G.a(this.f13142b, obj, setF0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D e(M m10, Set set, AbstractC1231l abstractC1231l) {
        m10.d(set);
        if (m10.h()) {
            m10.n();
        }
        return Ma.D.f10906a;
    }

    private final boolean h() {
        boolean z10;
        synchronized (this.f13147g) {
            z10 = this.f13143c;
        }
        if (z10) {
            return false;
        }
        boolean z11 = false;
        while (true) {
            Set setL = l();
            if (setL == null) {
                return z11;
            }
            synchronized (this.f13147g) {
                try {
                    I.c cVar = this.f13146f;
                    Object[] objArr = cVar.f7230q;
                    int iO = cVar.o();
                    for (int i10 = 0; i10 < iO; i10++) {
                        z11 = ((a) objArr[i10]).i(setL) || z11;
                    }
                    Ma.D d10 = Ma.D.f10906a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private final a i(Function1 function1) {
        Object obj;
        I.c cVar = this.f13146f;
        Object[] objArr = cVar.f7230q;
        int iO = cVar.o();
        int i10 = 0;
        while (true) {
            if (i10 >= iO) {
                obj = null;
                break;
            }
            obj = objArr[i10];
            if (((a) obj).e() == function1) {
                break;
            }
            i10++;
        }
        a aVar = (a) obj;
        if (aVar != null) {
            return aVar;
        }
        p026bb.n.e(function1, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
        a aVar2 = new a((Function1) p026bb.J.e(function1, 1));
        this.f13146f.b(aVar2);
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D k(M m10, Object obj) {
        if (!m10.f13149i) {
            synchronized (m10.f13147g) {
                a aVar = m10.f13150j;
                p026bb.n.d(aVar);
                aVar.j(obj);
                Ma.D d10 = Ma.D.f10906a;
            }
        }
        return Ma.D.f10906a;
    }

    private final Set l() {
        Object obj;
        Object objSubList;
        Set set;
        do {
            obj = this.f13142b.get();
            objSubList = null;
            if (obj == null) {
                return null;
            }
            if (obj instanceof Set) {
                set = (Set) obj;
            } else {
                if (!(obj instanceof List)) {
                    m();
                    throw new Ma.g();
                }
                List list = (List) obj;
                Set set2 = (Set) list.get(0);
                if (list.size() == 2) {
                    objSubList = list.get(1);
                } else if (list.size() > 2) {
                    objSubList = list.subList(1, list.size());
                }
                set = set2;
            }
        } while (!p253s.G.a(this.f13142b, obj, objSubList));
        return set;
    }

    private final Void m() {
        AbstractC0867w.u("Unexpected notification");
        throw new Ma.g();
    }

    private final void n() {
        this.f13141a.c(new p012ab.a() { // from class: Q.L
            @Override // p012ab.a
            public final Object invoke() {
                return M.o(this.f13139q);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ma.D o(M m10) {
        do {
            synchronized (m10.f13147g) {
                try {
                    if (!m10.f13143c) {
                        m10.f13143c = true;
                        try {
                            I.c cVar = m10.f13146f;
                            Object[] objArr = cVar.f7230q;
                            int iO = cVar.o();
                            for (int i10 = 0; i10 < iO; i10++) {
                                ((a) objArr[i10]).g();
                            }
                            m10.f13143c = false;
                        } catch (Throwable th) {
                            m10.f13143c = false;
                            throw th;
                        }
                    }
                    Ma.D d10 = Ma.D.f10906a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } while (m10.h());
        return Ma.D.f10906a;
    }

    public final void f() {
        synchronized (this.f13147g) {
            try {
                I.c cVar = this.f13146f;
                Object[] objArr = cVar.f7230q;
                int iO = cVar.o();
                for (int i10 = 0; i10 < iO; i10++) {
                    ((a) objArr[i10]).c();
                }
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(Function1 function1) {
        synchronized (this.f13147g) {
            try {
                I.c cVar = this.f13146f;
                int iO = cVar.o();
                int i10 = 0;
                for (int i11 = 0; i11 < iO; i11++) {
                    a aVar = (a) cVar.f7230q[i11];
                    aVar.m(function1);
                    if (!aVar.f()) {
                        i10++;
                    } else if (i10 > 0) {
                        Object[] objArr = cVar.f7230q;
                        objArr[i11 - i10] = objArr[i11];
                    }
                }
                int i12 = iO - i10;
                AbstractC1193n.v(cVar.f7230q, null, i12, iO);
                cVar.z(i12);
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(Object obj, Function1 function1, p012ab.a aVar) {
        a aVarI;
        synchronized (this.f13147g) {
            aVarI = i(function1);
        }
        boolean z10 = this.f13149i;
        a aVar2 = this.f13150j;
        long j10 = this.f13151k;
        if (j10 != -1) {
            if (!(j10 == O.u.a())) {
                S0.a("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + j10 + "), currentThread={id=" + O.u.a() + ", name=" + O.u.b() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
            }
        }
        try {
            this.f13149i = false;
            this.f13150j = aVarI;
            this.f13151k = O.u.a();
            aVarI.h(obj, this.f13145e, aVar);
        } finally {
            this.f13150j = aVar2;
            this.f13149i = z10;
            this.f13151k = j10;
        }
    }

    public final void p() {
        this.f13148h = AbstractC1231l.f13229e.h(this.f13144d);
    }

    public final void q() {
        InterfaceC1226g interfaceC1226g = this.f13148h;
        if (interfaceC1226g != null) {
            interfaceC1226g.a();
        }
    }
}
