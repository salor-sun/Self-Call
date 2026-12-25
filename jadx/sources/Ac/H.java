package Ac;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
final class H extends Bc.b implements t, InterfaceC0651c, Bc.m {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f685v = AtomicReferenceFieldUpdater.newUpdater(H.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f686u;

    static final class a extends Sa.d {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        int f687A;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f688t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f689u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f690v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f691w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f692x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        /* synthetic */ Object f693y;

        a(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f693y = obj;
            this.f687A |= Integer.MIN_VALUE;
            return H.this.a(null, this);
        }
    }

    public H(Object obj) {
        this._state$volatile = obj;
    }

    private final boolean s(Object obj, Object obj2) {
        int i10;
        Bc.d[] dVarArrO;
        synchronized (this) {
            Object obj3 = f685v.get(this);
            if (obj != null && !p026bb.n.c(obj3, obj)) {
                return false;
            }
            if (p026bb.n.c(obj3, obj2)) {
                return true;
            }
            f685v.set(this, obj2);
            int i11 = this.f686u;
            if ((i11 & 1) != 0) {
                this.f686u = i11 + 2;
                return true;
            }
            int i12 = i11 + 1;
            this.f686u = i12;
            Bc.d[] dVarArrO2 = o();
            Ma.D d10 = Ma.D.f10906a;
            while (true) {
                J[] jArr = (J[]) dVarArrO2;
                if (jArr != null) {
                    for (J j10 : jArr) {
                        if (j10 != null) {
                            j10.g();
                        }
                    }
                }
                synchronized (this) {
                    i10 = this.f686u;
                    if (i10 == i12) {
                        this.f686u = i12 + 1;
                        return true;
                    }
                    dVarArrO = o();
                    Ma.D d11 = Ma.D.f10906a;
                }
                dVarArrO2 = dVarArrO;
                i12 = i10;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008f A[Catch: all -> 0x0042, PHI: r2 r6 r7 r8 r11
      0x008f: PHI (r2v4 xc.w0) = (r2v2 xc.w0), (r2v3 xc.w0), (r2v3 xc.w0), (r2v9 xc.w0) binds: [B:28:0x0080, B:44:0x00c3, B:46:0x00d5, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r6v4 Ac.J) = (r6v2 Ac.J), (r6v3 Ac.J), (r6v3 Ac.J), (r6v10 Ac.J) binds: [B:28:0x0080, B:44:0x00c3, B:46:0x00d5, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r7v2 Ac.d) = (r7v0 Ac.d), (r7v1 Ac.d), (r7v1 Ac.d), (r7v6 Ac.d) binds: [B:28:0x0080, B:44:0x00c3, B:46:0x00d5, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r8v4 Ac.H) = (r8v2 Ac.H), (r8v3 Ac.H), (r8v3 Ac.H), (r8v10 Ac.H) binds: [B:28:0x0080, B:44:0x00c3, B:46:0x00d5, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r11v5 java.lang.Object) = (r11v3 java.lang.Object), (r11v4 java.lang.Object), (r11v4 java.lang.Object), (r11v18 java.lang.Object) binds: [B:28:0x0080, B:44:0x00c3, B:46:0x00d5, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0099 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x009e A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00be  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c5 A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00c3 -> B:29:0x008f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00d5 -> B:29:0x008f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    @Override // Ac.w, Ac.InterfaceC0651c
    public java.lang.Object a(Ac.InterfaceC0652d r11, Qa.e r12) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ac.H.a(Ac.d, Qa.e):java.lang.Object");
    }

    @Override // Bc.m
    public InterfaceC0651c b(Qa.i iVar, int i10, p364zc.a aVar) {
        return I.d(this, iVar, i10, aVar);
    }

    @Override // Ac.s, Ac.InterfaceC0652d
    public Object d(Object obj, Qa.e eVar) {
        setValue(obj);
        return Ma.D.f10906a;
    }

    @Override // Ac.s
    public boolean e(Object obj) {
        setValue(obj);
        return true;
    }

    @Override // Ac.t, Ac.G
    public Object getValue() {
        Cc.D d10 = Bc.p.f2220a;
        Object obj = f685v.get(this);
        if (obj == d10) {
            return null;
        }
        return obj;
    }

    @Override // Ac.t
    public boolean k(Object obj, Object obj2) {
        if (obj == null) {
            obj = Bc.p.f2220a;
        }
        if (obj2 == null) {
            obj2 = Bc.p.f2220a;
        }
        return s(obj, obj2);
    }

    @Override // Ac.s
    public void l() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Bc.b
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public J h() {
        return new J();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // Bc.b
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public J[] j(int i10) {
        return new J[i10];
    }

    @Override // Ac.t
    public void setValue(Object obj) {
        if (obj == null) {
            obj = Bc.p.f2220a;
        }
        s(null, obj);
    }
}
