package p114i0;

import Ma.D;
import Ma.n;
import Ma.q;
import Ma.r;
import Qa.g;
import Qa.i;
import Qa.j;
import Sa.h;
import Sa.m;
import Z.k;
import androidx.compose.ui.e;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.d1;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.p;
import p198o0.AbstractC2703k;
import p336xc.AbstractC3149k;
import p336xc.C3157o;
import p336xc.InterfaceC3153m;
import p336xc.InterfaceC3173w0;
import p336xc.N;
import p336xc.P;

/* JADX INFO: loaded from: classes.dex */
public final class S extends e.c implements Q, J, K0.d {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Object f37414E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private Object f37415F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private Object[] f37416G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private Function2 f37417H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private PointerInputEventHandler f37418I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private InterfaceC3173w0 f37419J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private C2521q f37420K = O.f37411a;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final I.c f37421L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final Object f37422M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final I.c f37423N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private C2521q f37424O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private long f37425P;

    private final class a implements InterfaceC2506b, K0.d, Qa.e {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final /* synthetic */ S f37426q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Qa.e f37427r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private InterfaceC3153m f37428s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private EnumC2522s f37429t = EnumC2522s.Main;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final i f37430u = j.f13810q;

        /* JADX INFO: renamed from: i0.S$a$a, reason: collision with other inner class name */
        static final class C0486a extends Sa.d {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            Object f37432t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            /* synthetic */ Object f37433u;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            int f37435w;

            C0486a(Qa.e eVar) {
                super(eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                this.f37433u = obj;
                this.f37435w |= Integer.MIN_VALUE;
                return a.this.n0(0L, null, this);
            }
        }

        static final class b extends m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f37436u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ long f37437v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ a f37438w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(long j10, a aVar, Qa.e eVar) {
                super(2, eVar);
                this.f37437v = j10;
                this.f37438w = aVar;
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                return new b(this.f37437v, this.f37438w, eVar);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
            
                if (p336xc.Y.a(8, r8) == r0) goto L15;
             */
            @Override // Sa.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object t(java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = Ra.b.e()
                    int r1 = r8.f37436u
                    r2 = 8
                    r4 = 2
                    r5 = 1
                    if (r1 == 0) goto L20
                    if (r1 == r5) goto L1c
                    if (r1 != r4) goto L14
                    Ma.r.b(r9)
                    goto L38
                L14:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r0)
                    throw r9
                L1c:
                    Ma.r.b(r9)
                    goto L2f
                L20:
                    Ma.r.b(r9)
                    long r6 = r8.f37437v
                    long r6 = r6 - r2
                    r8.f37436u = r5
                    java.lang.Object r9 = p336xc.Y.a(r6, r8)
                    if (r9 != r0) goto L2f
                    goto L37
                L2f:
                    r8.f37436u = r4
                    java.lang.Object r9 = p336xc.Y.a(r2, r8)
                    if (r9 != r0) goto L38
                L37:
                    return r0
                L38:
                    i0.S$a r9 = r8.f37438w
                    xc.m r9 = i0.S.a.z(r9)
                    if (r9 == 0) goto L54
                    Ma.q$a r0 = Ma.q.f10928r
                    i0.t r0 = new i0.t
                    long r1 = r8.f37437v
                    r0.<init>(r1)
                    java.lang.Object r0 = Ma.r.a(r0)
                    java.lang.Object r0 = Ma.q.b(r0)
                    r9.H(r0)
                L54:
                    Ma.D r9 = Ma.D.f10906a
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: i0.S.a.b.t(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public final Object w(N n10, Qa.e eVar) {
                return ((b) m(n10, eVar)).t(D.f10906a);
            }
        }

        static final class c extends Sa.d {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            /* synthetic */ Object f37439t;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            int f37441v;

            c(Qa.e eVar) {
                super(eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                this.f37439t = obj;
                this.f37441v |= Integer.MIN_VALUE;
                return a.this.D0(0L, null, this);
            }
        }

        public a(Qa.e eVar) {
            this.f37426q = S.this;
            this.f37427r = eVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p114i0.InterfaceC2506b
        public Object D0(long j10, Function2 function2, Qa.e eVar) {
            c cVar;
            if (eVar instanceof c) {
                cVar = (c) eVar;
                int i10 = cVar.f37441v;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    cVar.f37441v = i10 - Integer.MIN_VALUE;
                } else {
                    cVar = new c(eVar);
                }
            } else {
                cVar = new c(eVar);
            }
            Object obj = cVar.f37439t;
            Object objE = Ra.b.e();
            int i11 = cVar.f37441v;
            try {
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                    return obj;
                }
                r.b(obj);
                cVar.f37441v = 1;
                Object objN0 = n0(j10, function2, cVar);
                return objN0 == objE ? objE : objN0;
            } catch (t unused) {
                return null;
            }
        }

        @Override // Qa.e
        public void H(Object obj) {
            Object obj2 = S.this.f37422M;
            S s10 = S.this;
            synchronized (obj2) {
                s10.f37421L.r(this);
                D d10 = D.f10906a;
            }
            this.f37427r.H(obj);
        }

        @Override // K0.d
        public float L0(int i10) {
            return this.f37426q.L0(i10);
        }

        @Override // K0.l
        public long M(float f10) {
            return this.f37426q.M(f10);
        }

        @Override // K0.d
        public float M0(float f10) {
            return this.f37426q.M0(f10);
        }

        @Override // K0.l
        public float O(long j10) {
            return this.f37426q.O(j10);
        }

        @Override // K0.l
        public float P0() {
            return this.f37426q.P0();
        }

        @Override // K0.d
        public float S0(float f10) {
            return this.f37426q.S0(f10);
        }

        @Override // K0.d
        public long T(float f10) {
            return this.f37426q.T(f10);
        }

        public final void X(Throwable th) {
            InterfaceC3153m interfaceC3153m = this.f37428s;
            if (interfaceC3153m != null) {
                interfaceC3153m.Q(th);
            }
            this.f37428s = null;
        }

        public final void Y(C2521q c2521q, EnumC2522s enumC2522s) {
            InterfaceC3153m interfaceC3153m;
            if (enumC2522s != this.f37429t || (interfaceC3153m = this.f37428s) == null) {
                return;
            }
            this.f37428s = null;
            interfaceC3153m.H(q.b(c2521q));
        }

        @Override // K0.d
        public long Z0(long j10) {
            return this.f37426q.Z0(j10);
        }

        @Override // Qa.e
        public i a() {
            return this.f37430u;
        }

        @Override // p114i0.InterfaceC2506b
        public long f0() {
            return S.this.f0();
        }

        @Override // p114i0.InterfaceC2506b
        public long g() {
            return S.this.f37425P;
        }

        @Override // K0.d
        public float getDensity() {
            return this.f37426q.getDensity();
        }

        @Override // p114i0.InterfaceC2506b
        public d1 getViewConfiguration() {
            return S.this.getViewConfiguration();
        }

        @Override // K0.d
        public int i0(float f10) {
            return this.f37426q.i0(f10);
        }

        @Override // K0.d
        public float m0(long j10) {
            return this.f37426q.m0(j10);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v0, types: [long] */
        /* JADX WARN: Type inference failed for: r11v1, types: [xc.w0] */
        /* JADX WARN: Type inference failed for: r11v3, types: [xc.w0] */
        /* JADX WARN: Type inference failed for: r11v7 */
        /* JADX WARN: Type inference failed for: r11v8 */
        /* JADX WARN: Type inference failed for: r13v0, types: [kotlin.jvm.functions.Function2] */
        @Override // p114i0.InterfaceC2506b
        public Object n0(long j10, Function2 function2, Qa.e eVar) {
            C0486a c0486a;
            InterfaceC3153m interfaceC3153m;
            if (eVar instanceof C0486a) {
                c0486a = (C0486a) eVar;
                int i10 = c0486a.f37435w;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0486a.f37435w = i10 - Integer.MIN_VALUE;
                } else {
                    c0486a = new C0486a(eVar);
                }
            } else {
                c0486a = new C0486a(eVar);
            }
            Object objW = c0486a.f37433u;
            Object objE = Ra.b.e();
            int i11 = c0486a.f37435w;
            try {
                if (i11 == 0) {
                    r.b(objW);
                    if (j10 <= 0 && (interfaceC3153m = this.f37428s) != null) {
                        q.a aVar = q.f10928r;
                        interfaceC3153m.H(q.b(r.a(new t(j10))));
                    }
                    InterfaceC3173w0 interfaceC3173w0D = AbstractC3149k.d(S.this.m1(), null, null, new b(j10, this, null), 3, null);
                    c0486a.f37432t = interfaceC3173w0D;
                    c0486a.f37435w = 1;
                    objW = function2.w(this, c0486a);
                    j10 = interfaceC3173w0D;
                    if (objW == objE) {
                        return objE;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    InterfaceC3173w0 interfaceC3173w0 = (InterfaceC3173w0) c0486a.f37432t;
                    r.b(objW);
                    j10 = interfaceC3173w0;
                }
                j10.j(C2507c.f37447q);
                return objW;
            } catch (Throwable th) {
                j10.j(C2507c.f37447q);
                throw th;
            }
        }

        @Override // p114i0.InterfaceC2506b
        public Object q0(EnumC2522s enumC2522s, Qa.e eVar) {
            C3157o c3157o = new C3157o(Ra.b.c(eVar), 1);
            c3157o.D();
            this.f37429t = enumC2522s;
            this.f37428s = c3157o;
            Object objW = c3157o.w();
            if (objW == Ra.b.e()) {
                h.c(eVar);
            }
            return objW;
        }

        @Override // p114i0.InterfaceC2506b
        public C2521q u0() {
            return S.this.f37420K;
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37442a;

        static {
            int[] iArr = new int[EnumC2522s.values().length];
            try {
                iArr[EnumC2522s.Initial.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2522s.Final.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2522s.Main.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f37442a = iArr;
        }
    }

    static final class c extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ a f37443r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(a aVar) {
            super(1);
            this.f37443r = aVar;
        }

        public final void a(Throwable th) {
            this.f37443r.X(th);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((Throwable) obj);
            return D.f10906a;
        }
    }

    static final class d extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f37444u;

        d(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return S.this.new d(eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0037, code lost:
        
            if (r5.w(r1, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
        
            if (r5.invoke(r1, r4) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
        
            return r0;
         */
        @Override // Sa.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object t(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = Ra.b.e()
                int r1 = r4.f37444u
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1b
                if (r1 == r3) goto L17
                if (r1 != r2) goto Lf
                goto L17
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L17:
                Ma.r.b(r5)
                goto L4b
            L1b:
                Ma.r.b(r5)
                i0.S r5 = p114i0.S.this
                kotlin.jvm.functions.Function2 r5 = p114i0.S.Q1(r5)
                if (r5 == 0) goto L3a
                i0.S r5 = p114i0.S.this
                kotlin.jvm.functions.Function2 r5 = p114i0.S.Q1(r5)
                p026bb.n.d(r5)
                i0.S r1 = p114i0.S.this
                r4.f37444u = r3
                java.lang.Object r5 = r5.w(r1, r4)
                if (r5 != r0) goto L4b
                goto L4a
            L3a:
                i0.S r5 = p114i0.S.this
                androidx.compose.ui.input.pointer.PointerInputEventHandler r5 = r5.S1()
                i0.S r1 = p114i0.S.this
                r4.f37444u = r2
                java.lang.Object r5 = r5.invoke(r1, r4)
                if (r5 != r0) goto L4b
            L4a:
                return r0
            L4b:
                Ma.D r5 = Ma.D.f10906a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: i0.S.d.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((d) m(n10, eVar)).t(D.f10906a);
        }
    }

    public S(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler) {
        this.f37414E = obj;
        this.f37415F = obj2;
        this.f37416G = objArr;
        this.f37418I = pointerInputEventHandler;
        I.c cVar = new I.c(new a[16], 0);
        this.f37421L = cVar;
        this.f37422M = cVar;
        this.f37423N = new I.c(new a[16], 0);
        this.f37425P = K0.r.f8097b.a();
    }

    private final void R1(C2521q c2521q, EnumC2522s enumC2522s) {
        synchronized (this.f37422M) {
            I.c cVar = this.f37423N;
            cVar.e(cVar.o(), this.f37421L);
        }
        try {
            int i10 = b.f37442a[enumC2522s.ordinal()];
            if (i10 == 1 || i10 == 2) {
                I.c cVar2 = this.f37423N;
                Object[] objArr = cVar2.f7230q;
                int iO = cVar2.o();
                for (int i11 = 0; i11 < iO; i11++) {
                    ((a) objArr[i11]).Y(c2521q, enumC2522s);
                }
            } else {
                if (i10 != 3) {
                    throw new n();
                }
                I.c cVar3 = this.f37423N;
                int iO2 = cVar3.o() - 1;
                Object[] objArr2 = cVar3.f7230q;
                if (iO2 < objArr2.length) {
                    while (iO2 >= 0) {
                        ((a) objArr2[iO2]).Y(c2521q, enumC2522s);
                        iO2--;
                    }
                }
            }
            this.f37423N.l();
        } catch (Throwable th) {
            this.f37423N.l();
            throw th;
        }
    }

    @Override // p114i0.J
    public Object F0(Function2 function2, Qa.e eVar) {
        C3157o c3157o = new C3157o(Ra.b.c(eVar), 1);
        c3157o.D();
        a aVar = new a(c3157o);
        synchronized (this.f37422M) {
            this.f37421L.b(aVar);
            Qa.e eVarA = g.a(function2, aVar, aVar);
            q.a aVar2 = q.f10928r;
            eVarA.H(q.b(D.f10906a));
        }
        c3157o.L(new c(aVar));
        Object objW = c3157o.w();
        if (objW == Ra.b.e()) {
            h.c(eVar);
        }
        return objW;
    }

    @Override // p198o0.t0
    public void I0(C2521q c2521q, EnumC2522s enumC2522s, long j10) {
        this.f37425P = j10;
        if (enumC2522s == EnumC2522s.Initial) {
            this.f37420K = c2521q;
        }
        if (this.f37419J == null) {
            this.f37419J = AbstractC3149k.d(m1(), null, P.UNDISPATCHED, new d(null), 1, null);
        }
        R1(c2521q, enumC2522s);
        List listC = c2521q.c();
        int size = listC.size();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                z10 = true;
                break;
            } else if (!r.d((C) listC.get(i10))) {
                break;
            } else {
                i10++;
            }
        }
        if (z10) {
            c2521q = null;
        }
        this.f37424O = c2521q;
    }

    @Override // p198o0.t0
    public void J0() {
        C2521q c2521q = this.f37424O;
        if (c2521q == null) {
            return;
        }
        List listC = c2521q.c();
        int size = listC.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((C) listC.get(i10)).i()) {
                List listC2 = c2521q.c();
                ArrayList arrayList = new ArrayList(listC2.size());
                int size2 = listC2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    C c10 = (C) listC2.get(i11);
                    arrayList.add(new C(c10.f(), c10.n(), c10.h(), false, c10.j(), c10.n(), c10.h(), c10.i(), c10.i(), c10.m(), 0L, IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET, (DefaultConstructorMarker) null));
                }
                C2521q c2521q2 = new C2521q(arrayList);
                this.f37420K = c2521q2;
                R1(c2521q2, EnumC2522s.Initial);
                R1(c2521q2, EnumC2522s.Main);
                R1(c2521q2, EnumC2522s.Final);
                this.f37424O = null;
                return;
            }
        }
    }

    @Override // K0.l
    public float P0() {
        return AbstractC2703k.l(this).Q().P0();
    }

    public PointerInputEventHandler S1() {
        return this.f37418I;
    }

    public final void T1(Object obj, Object obj2, Object[] objArr, PointerInputEventHandler pointerInputEventHandler) {
        boolean z10 = !p026bb.n.c(this.f37414E, obj);
        this.f37414E = obj;
        if (!p026bb.n.c(this.f37415F, obj2)) {
            z10 = true;
        }
        this.f37415F = obj2;
        Object[] objArr2 = this.f37416G;
        if (objArr2 != null && objArr == null) {
            z10 = true;
        }
        if (objArr2 == null && objArr != null) {
            z10 = true;
        }
        if (objArr2 != null && objArr != null && !Arrays.equals(objArr, objArr2)) {
            z10 = true;
        }
        this.f37416G = objArr;
        if (S1().getClass() == pointerInputEventHandler.getClass() ? z10 : true) {
            r0();
        }
        this.f37418I = pointerInputEventHandler;
    }

    @Override // p198o0.InterfaceC2702j, p198o0.t0
    public void a() {
        r0();
    }

    @Override // p198o0.t0
    public void a1() {
        r0();
    }

    public long f0() {
        long jZ0 = Z0(getViewConfiguration().d());
        long jG = g();
        return k.d((((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jZ0 >> 32)) - ((int) (jG >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jZ0 & 4294967295L)) - ((int) (jG & 4294967295L))) / 2.0f)) & 4294967295L));
    }

    public long g() {
        return this.f37425P;
    }

    @Override // K0.d
    public float getDensity() {
        return AbstractC2703k.l(this).Q().getDensity();
    }

    @Override // p114i0.J
    public d1 getViewConfiguration() {
        return AbstractC2703k.l(this).B0();
    }

    @Override // p114i0.Q
    public void r0() {
        InterfaceC3173w0 interfaceC3173w0 = this.f37419J;
        if (interfaceC3173w0 != null) {
            interfaceC3173w0.j(new I());
            this.f37419J = null;
        }
    }

    @Override // androidx.compose.ui.e.c
    public void x1() {
        r0();
        super.x1();
    }
}
