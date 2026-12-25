package Ac;

import java.util.Arrays;
import p336xc.AbstractC3161q;
import p336xc.C3157o;
import p336xc.InterfaceC3136d0;

/* JADX INFO: loaded from: classes2.dex */
public class x extends Bc.b implements s, InterfaceC0651c, Bc.m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private int f798A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f799B;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f800u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f801v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final p364zc.a f802w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Object[] f803x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f804y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f805z;

    private static final class a implements InterfaceC3136d0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final x f806q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public long f807r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final Object f808s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public final Qa.e f809t;

        public a(x xVar, long j10, Object obj, Qa.e eVar) {
            this.f806q = xVar;
            this.f807r = j10;
            this.f808s = obj;
            this.f809t = eVar;
        }

        @Override // p336xc.InterfaceC3136d0
        public void a() {
            this.f806q.A(this);
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f810a;

        static {
            int[] iArr = new int[p364zc.a.values().length];
            try {
                iArr[p364zc.a.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p364zc.a.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p364zc.a.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f810a = iArr;
        }
    }

    static final class c extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f811t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f812u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f813v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f814w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        /* synthetic */ Object f815x;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f817z;

        c(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f815x = obj;
            this.f817z |= Integer.MIN_VALUE;
            return x.C(x.this, null, this);
        }
    }

    public x(int i10, int i11, p364zc.a aVar) {
        this.f800u = i10;
        this.f801v = i11;
        this.f802w = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(a aVar) {
        synchronized (this) {
            if (aVar.f807r < M()) {
                return;
            }
            Object[] objArr = this.f803x;
            p026bb.n.d(objArr);
            if (y.f(objArr, aVar.f807r) != aVar) {
                return;
            }
            y.g(objArr, aVar.f807r, y.f818a);
            B();
            Ma.D d10 = Ma.D.f10906a;
        }
    }

    private final void B() {
        if (this.f801v != 0 || this.f799B > 1) {
            Object[] objArr = this.f803x;
            p026bb.n.d(objArr);
            while (this.f799B > 0 && y.f(objArr, (M() + ((long) R())) - 1) == y.f818a) {
                this.f799B--;
                y.g(objArr, M() + ((long) R()), null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009a A[Catch: all -> 0x0042, TryCatch #1 {all -> 0x0042, blocks: (B:15:0x003b, B:32:0x0092, B:34:0x009a, B:38:0x00ad, B:39:0x00b0, B:22:0x005d), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad A[Catch: all -> 0x0042, TryCatch #1 {all -> 0x0042, blocks: (B:15:0x003b, B:32:0x0092, B:34:0x009a, B:38:0x00ad, B:39:0x00b0, B:22:0x005d), top: B:48:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00be, code lost:
    
        if (r10 == r1) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v4, types: [Ac.d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v1, types: [Bc.b] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [Ac.x, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [Ac.d] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2, types: [Bc.d] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [Ac.z, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9, types: [Ac.z] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00be -> B:16:0x003e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ java.lang.Object C(Ac.x r8, Ac.InterfaceC0652d r9, Qa.e r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof Ac.x.c
            if (r0 == 0) goto L13
            r0 = r10
            Ac.x$c r0 = (Ac.x.c) r0
            int r1 = r0.f817z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f817z = r1
            goto L18
        L13:
            Ac.x$c r0 = new Ac.x$c
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f815x
            java.lang.Object r1 = Ra.b.e()
            int r2 = r0.f817z
            r3 = 3
            r4 = 2
            if (r2 == 0) goto L77
            r8 = 1
            if (r2 == r8) goto L61
            if (r2 == r4) goto L4d
            if (r2 != r3) goto L45
            java.lang.Object r8 = r0.f814w
            xc.w0 r8 = (p336xc.InterfaceC3173w0) r8
            java.lang.Object r9 = r0.f813v
            Ac.z r9 = (Ac.z) r9
            java.lang.Object r2 = r0.f812u
            Ac.d r2 = (Ac.InterfaceC0652d) r2
            java.lang.Object r5 = r0.f811t
            Ac.x r5 = (Ac.x) r5
            Ma.r.b(r10)     // Catch: java.lang.Throwable -> L42
        L3e:
            r10 = r2
            r2 = r8
            r8 = r5
            goto L8f
        L42:
            r8 = move-exception
            goto Lc4
        L45:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L4d:
            java.lang.Object r8 = r0.f814w
            xc.w0 r8 = (p336xc.InterfaceC3173w0) r8
            java.lang.Object r9 = r0.f813v
            Ac.z r9 = (Ac.z) r9
            java.lang.Object r2 = r0.f812u
            Ac.d r2 = (Ac.InterfaceC0652d) r2
            java.lang.Object r5 = r0.f811t
            Ac.x r5 = (Ac.x) r5
            Ma.r.b(r10)     // Catch: java.lang.Throwable -> L42
            goto L92
        L61:
            java.lang.Object r8 = r0.f813v
            r9 = r8
            Ac.z r9 = (Ac.z) r9
            java.lang.Object r8 = r0.f812u
            Ac.d r8 = (Ac.InterfaceC0652d) r8
            java.lang.Object r2 = r0.f811t
            Ac.x r2 = (Ac.x) r2
            Ma.r.b(r10)     // Catch: java.lang.Throwable -> L74
            r10 = r8
            r8 = r2
            goto L83
        L74:
            r8 = move-exception
            r5 = r2
            goto Lc4
        L77:
            Ma.r.b(r10)
            Bc.d r10 = r8.g()
            Ac.z r10 = (Ac.z) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L83:
            Qa.i r2 = r0.a()     // Catch: java.lang.Throwable -> Lc1
            xc.w0$b r5 = p336xc.InterfaceC3173w0.f45394o     // Catch: java.lang.Throwable -> Lc1
            Qa.i$b r2 = r2.m(r5)     // Catch: java.lang.Throwable -> Lc1
            xc.w0 r2 = (p336xc.InterfaceC3173w0) r2     // Catch: java.lang.Throwable -> Lc1
        L8f:
            r5 = r8
            r8 = r2
            r2 = r10
        L92:
            java.lang.Object r10 = r5.W(r9)     // Catch: java.lang.Throwable -> L42
            Cc.D r6 = Ac.y.f818a     // Catch: java.lang.Throwable -> L42
            if (r10 != r6) goto Lab
            r0.f811t = r5     // Catch: java.lang.Throwable -> L42
            r0.f812u = r2     // Catch: java.lang.Throwable -> L42
            r0.f813v = r9     // Catch: java.lang.Throwable -> L42
            r0.f814w = r8     // Catch: java.lang.Throwable -> L42
            r0.f817z = r4     // Catch: java.lang.Throwable -> L42
            java.lang.Object r10 = r5.z(r9, r0)     // Catch: java.lang.Throwable -> L42
            if (r10 != r1) goto L92
            goto Lc0
        Lab:
            if (r8 == 0) goto Lb0
            p336xc.AbstractC3179z0.j(r8)     // Catch: java.lang.Throwable -> L42
        Lb0:
            r0.f811t = r5     // Catch: java.lang.Throwable -> L42
            r0.f812u = r2     // Catch: java.lang.Throwable -> L42
            r0.f813v = r9     // Catch: java.lang.Throwable -> L42
            r0.f814w = r8     // Catch: java.lang.Throwable -> L42
            r0.f817z = r3     // Catch: java.lang.Throwable -> L42
            java.lang.Object r10 = r2.d(r10, r0)     // Catch: java.lang.Throwable -> L42
            if (r10 != r1) goto L3e
        Lc0:
            return r1
        Lc1:
            r10 = move-exception
            r5 = r8
            r8 = r10
        Lc4:
            r5.m(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Ac.x.C(Ac.x, Ac.d, Qa.e):java.lang.Object");
    }

    private final void D(long j10) {
        Bc.d[] dVarArr;
        if (((Bc.b) this).f2178r != 0 && (dVarArr = ((Bc.b) this).f2177q) != null) {
            for (Bc.d dVar : dVarArr) {
                if (dVar != null) {
                    z zVar = (z) dVar;
                    long j11 = zVar.f819a;
                    if (j11 >= 0 && j11 < j10) {
                        zVar.f819a = j10;
                    }
                }
            }
        }
        this.f805z = j10;
    }

    private final void G() {
        Object[] objArr = this.f803x;
        p026bb.n.d(objArr);
        y.g(objArr, M(), null);
        this.f798A--;
        long jM = M() + 1;
        if (this.f804y < jM) {
            this.f804y = jM;
        }
        if (this.f805z < jM) {
            D(jM);
        }
    }

    static /* synthetic */ Object H(x xVar, Object obj, Qa.e eVar) throws Throwable {
        if (xVar.e(obj)) {
            return Ma.D.f10906a;
        }
        Object objI = xVar.I(obj, eVar);
        return objI == Ra.b.e() ? objI : Ma.D.f10906a;
    }

    private final Object I(Object obj, Qa.e eVar) throws Throwable {
        Throwable th;
        Qa.e[] eVarArrK;
        a aVar;
        C3157o c3157o = new C3157o(Ra.b.c(eVar), 1);
        c3157o.D();
        Qa.e[] eVarArrK2 = Bc.c.f2181a;
        synchronized (this) {
            try {
                if (T(obj)) {
                    try {
                        Ma.q.a aVar2 = Ma.q.f10928r;
                        c3157o.H(Ma.q.b(Ma.D.f10906a));
                        eVarArrK = K(eVarArrK2);
                        aVar = null;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    try {
                        aVar = new a(this, M() + ((long) R()), obj, c3157o);
                        J(aVar);
                        this.f799B++;
                        if (this.f801v == 0) {
                            eVarArrK2 = K(eVarArrK2);
                        }
                        eVarArrK = eVarArrK2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
                if (aVar != null) {
                    AbstractC3161q.a(c3157o, aVar);
                }
                for (Qa.e eVar2 : eVarArrK) {
                    if (eVar2 != null) {
                        Ma.q.a aVar3 = Ma.q.f10928r;
                        eVar2.H(Ma.q.b(Ma.D.f10906a));
                    }
                }
                Object objW = c3157o.w();
                if (objW == Ra.b.e()) {
                    Sa.h.c(eVar);
                }
                return objW == Ra.b.e() ? objW : Ma.D.f10906a;
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(Object obj) {
        int iR = R();
        Object[] objArrS = this.f803x;
        if (objArrS == null) {
            objArrS = S(null, 0, 2);
        } else if (iR >= objArrS.length) {
            objArrS = S(objArrS, iR, objArrS.length * 2);
        }
        y.g(objArrS, M() + ((long) iR), obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [Qa.e[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final Qa.e[] K(Qa.e[] eVarArr) {
        Bc.d[] dVarArr;
        z zVar;
        Qa.e eVar;
        int length = eVarArr.length;
        if (((Bc.b) this).f2178r != 0 && (dVarArr = ((Bc.b) this).f2177q) != null) {
            int length2 = dVarArr.length;
            int i10 = 0;
            eVarArr = eVarArr;
            while (i10 < length2) {
                Bc.d dVar = dVarArr[i10];
                if (dVar != null && (eVar = (zVar = (z) dVar).f820b) != null && V(zVar) >= 0) {
                    int length3 = eVarArr.length;
                    eVarArr = eVarArr;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) eVarArr, Math.max(2, eVarArr.length * 2));
                        p026bb.n.f(objArrCopyOf, "copyOf(...)");
                        eVarArr = objArrCopyOf;
                    }
                    ((Qa.e[]) eVarArr)[length] = eVar;
                    zVar.f820b = null;
                    length++;
                }
                i10++;
                eVarArr = eVarArr;
            }
        }
        return (Qa.e[]) eVarArr;
    }

    private final long L() {
        return M() + ((long) this.f798A);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long M() {
        return Math.min(this.f805z, this.f804y);
    }

    private final Object O(long j10) {
        Object[] objArr = this.f803x;
        p026bb.n.d(objArr);
        Object objF = y.f(objArr, j10);
        return objF instanceof a ? ((a) objF).f808s : objF;
    }

    private final long P() {
        return M() + ((long) this.f798A) + ((long) this.f799B);
    }

    private final int Q() {
        return (int) ((M() + ((long) this.f798A)) - this.f804y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int R() {
        return this.f798A + this.f799B;
    }

    private final Object[] S(Object[] objArr, int i10, int i11) {
        if (i11 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i11];
        this.f803x = objArr2;
        if (objArr != null) {
            long jM = M();
            for (int i12 = 0; i12 < i10; i12++) {
                long j10 = ((long) i12) + jM;
                y.g(objArr2, j10, y.f(objArr, j10));
            }
        }
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean T(Object obj) {
        if (n() == 0) {
            return U(obj);
        }
        if (this.f798A >= this.f801v && this.f805z <= this.f804y) {
            int i10 = b.f810a[this.f802w.ordinal()];
            if (i10 == 1) {
                return false;
            }
            if (i10 == 2) {
                return true;
            }
            if (i10 != 3) {
                throw new Ma.n();
            }
        }
        J(obj);
        int i11 = this.f798A + 1;
        this.f798A = i11;
        if (i11 > this.f801v) {
            G();
        }
        if (Q() > this.f800u) {
            X(this.f804y + 1, this.f805z, L(), P());
        }
        return true;
    }

    private final boolean U(Object obj) {
        if (this.f800u == 0) {
            return true;
        }
        J(obj);
        int i10 = this.f798A + 1;
        this.f798A = i10;
        if (i10 > this.f800u) {
            G();
        }
        this.f805z = M() + ((long) this.f798A);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long V(z zVar) {
        long j10 = zVar.f819a;
        if (j10 >= L() && (this.f801v > 0 || j10 > M() || this.f799B == 0)) {
            return -1L;
        }
        return j10;
    }

    private final Object W(z zVar) {
        Object obj;
        Qa.e[] eVarArrY = Bc.c.f2181a;
        synchronized (this) {
            try {
                long jV = V(zVar);
                if (jV < 0) {
                    obj = y.f818a;
                } else {
                    long j10 = zVar.f819a;
                    Object objO = O(jV);
                    zVar.f819a = jV + 1;
                    eVarArrY = Y(j10);
                    obj = objO;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Qa.e eVar : eVarArrY) {
            if (eVar != null) {
                Ma.q.a aVar = Ma.q.f10928r;
                eVar.H(Ma.q.b(Ma.D.f10906a));
            }
        }
        return obj;
    }

    private final void X(long j10, long j11, long j12, long j13) {
        long jMin = Math.min(j11, j10);
        for (long jM = M(); jM < jMin; jM++) {
            Object[] objArr = this.f803x;
            p026bb.n.d(objArr);
            y.g(objArr, jM, null);
        }
        this.f804y = j10;
        this.f805z = j11;
        this.f798A = (int) (j12 - jMin);
        this.f799B = (int) (j13 - j12);
    }

    private final Object z(z zVar, Qa.e eVar) {
        C3157o c3157o = new C3157o(Ra.b.c(eVar), 1);
        c3157o.D();
        synchronized (this) {
            try {
                if (V(zVar) < 0) {
                    zVar.f820b = c3157o;
                } else {
                    Ma.q.a aVar = Ma.q.f10928r;
                    c3157o.H(Ma.q.b(Ma.D.f10906a));
                }
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objW = c3157o.w();
        if (objW == Ra.b.e()) {
            Sa.h.c(eVar);
        }
        return objW == Ra.b.e() ? objW : Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Bc.b
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public z h() {
        return new z();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Bc.b
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public z[] j(int i10) {
        return new z[i10];
    }

    protected final Object N() {
        Object[] objArr = this.f803x;
        p026bb.n.d(objArr);
        return y.f(objArr, (this.f804y + ((long) Q())) - 1);
    }

    public final Qa.e[] Y(long j10) {
        long j11;
        long j12;
        long j13;
        Bc.d[] dVarArr;
        if (j10 > this.f805z) {
            return Bc.c.f2181a;
        }
        long jM = M();
        long j14 = ((long) this.f798A) + jM;
        if (this.f801v == 0 && this.f799B > 0) {
            j14++;
        }
        if (((Bc.b) this).f2178r != 0 && (dVarArr = ((Bc.b) this).f2177q) != null) {
            for (Bc.d dVar : dVarArr) {
                if (dVar != null) {
                    long j15 = ((z) dVar).f819a;
                    if (j15 >= 0 && j15 < j14) {
                        j14 = j15;
                    }
                }
            }
        }
        if (j14 <= this.f805z) {
            return Bc.c.f2181a;
        }
        long jL = L();
        int iMin = n() > 0 ? Math.min(this.f799B, this.f801v - ((int) (jL - j14))) : this.f799B;
        Qa.e[] eVarArr = Bc.c.f2181a;
        long j16 = ((long) this.f799B) + jL;
        if (iMin > 0) {
            eVarArr = new Qa.e[iMin];
            Object[] objArr = this.f803x;
            p026bb.n.d(objArr);
            j13 = 1;
            long j17 = jL;
            int i10 = 0;
            while (true) {
                if (jL >= j16) {
                    j11 = jM;
                    j12 = j14;
                    jL = j17;
                    break;
                }
                Object objF = y.f(objArr, jL);
                j11 = jM;
                Cc.D d10 = y.f818a;
                if (objF != d10) {
                    p026bb.n.e(objF, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    a aVar = (a) objF;
                    int i11 = i10 + 1;
                    j12 = j14;
                    eVarArr[i10] = aVar.f809t;
                    y.g(objArr, jL, d10);
                    y.g(objArr, j17, aVar.f808s);
                    long j18 = j17 + 1;
                    if (i11 >= iMin) {
                        jL = j18;
                        break;
                    }
                    i10 = i11;
                    j17 = j18;
                } else {
                    j12 = j14;
                }
                jL++;
                jM = j11;
                j14 = j12;
            }
        } else {
            j11 = jM;
            j12 = j14;
            j13 = 1;
        }
        Qa.e[] eVarArr2 = eVarArr;
        int i12 = (int) (jL - j11);
        long j19 = n() == 0 ? jL : j12;
        long jMax = Math.max(this.f804y, jL - ((long) Math.min(this.f800u, i12)));
        if (this.f801v == 0 && jMax < j16) {
            Object[] objArr2 = this.f803x;
            p026bb.n.d(objArr2);
            if (p026bb.n.c(y.f(objArr2, jMax), y.f818a)) {
                jL += j13;
                jMax += j13;
            }
        }
        X(jMax, j19, jL, j16);
        B();
        return !(eVarArr2.length == 0) ? K(eVarArr2) : eVarArr2;
    }

    public final long Z() {
        long j10 = this.f804y;
        if (j10 < this.f805z) {
            this.f805z = j10;
        }
        return j10;
    }

    @Override // Ac.w, Ac.InterfaceC0651c
    public Object a(InterfaceC0652d interfaceC0652d, Qa.e eVar) {
        return C(this, interfaceC0652d, eVar);
    }

    @Override // Bc.m
    public InterfaceC0651c b(Qa.i iVar, int i10, p364zc.a aVar) {
        return y.e(this, iVar, i10, aVar);
    }

    @Override // Ac.s, Ac.InterfaceC0652d
    public Object d(Object obj, Qa.e eVar) {
        return H(this, obj, eVar);
    }

    @Override // Ac.s
    public boolean e(Object obj) {
        int i10;
        boolean z10;
        Qa.e[] eVarArrK = Bc.c.f2181a;
        synchronized (this) {
            if (T(obj)) {
                eVarArrK = K(eVarArrK);
                z10 = true;
            } else {
                z10 = false;
            }
        }
        for (Qa.e eVar : eVarArrK) {
            if (eVar != null) {
                Ma.q.a aVar = Ma.q.f10928r;
                eVar.H(Ma.q.b(Ma.D.f10906a));
            }
        }
        return z10;
    }

    @Override // Ac.s
    public void l() throws Throwable {
        synchronized (this) {
            try {
                try {
                    X(L(), this.f805z, L(), P());
                    Ma.D d10 = Ma.D.f10906a;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }
}
