package Ac;

/* JADX INFO: renamed from: Ac.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class AbstractC0655g {

    /* JADX INFO: renamed from: Ac.g$a */
    static final class a extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f712t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f713u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f714v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        boolean f715w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        /* synthetic */ Object f716x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f717y;

        a(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f716x = obj;
            this.f717y |= Integer.MIN_VALUE;
            return AbstractC0655g.c(null, null, false, this);
        }
    }

    public static final Object b(InterfaceC0652d interfaceC0652d, p364zc.v vVar, Qa.e eVar) {
        Object objC = c(interfaceC0652d, vVar, true, eVar);
        return objC == Ra.b.e() ? objC : Ma.D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:30:0x007f A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #0 {all -> 0x003c, blocks: (B:13:0x0036, B:24:0x0062, B:28:0x0077, B:30:0x007f, B:20:0x0054, B:23:0x005e), top: B:42:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        if (r2.d(r9, r0) == r1) goto L32;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0091 -> B:14:0x0039). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(Ac.InterfaceC0652d r6, p364zc.v r7, boolean r8, Qa.e r9) {
        /*
            boolean r0 = r9 instanceof Ac.AbstractC0655g.a
            if (r0 == 0) goto L13
            r0 = r9
            Ac.g$a r0 = (Ac.AbstractC0655g.a) r0
            int r1 = r0.f717y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f717y = r1
            goto L18
        L13:
            Ac.g$a r0 = new Ac.g$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f716x
            java.lang.Object r1 = Ra.b.e()
            int r2 = r0.f717y
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L58
            if (r2 == r4) goto L46
            if (r2 != r3) goto L3e
            boolean r8 = r0.f715w
            java.lang.Object r6 = r0.f714v
            zc.i r6 = (p364zc.i) r6
            java.lang.Object r7 = r0.f713u
            zc.v r7 = (p364zc.v) r7
            java.lang.Object r2 = r0.f712t
            Ac.d r2 = (Ac.InterfaceC0652d) r2
            Ma.r.b(r9)     // Catch: java.lang.Throwable -> L3c
        L39:
            r9 = r6
            r6 = r2
            goto L62
        L3c:
            r6 = move-exception
            goto L9d
        L3e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L46:
            boolean r8 = r0.f715w
            java.lang.Object r6 = r0.f714v
            zc.i r6 = (p364zc.i) r6
            java.lang.Object r7 = r0.f713u
            zc.v r7 = (p364zc.v) r7
            java.lang.Object r2 = r0.f712t
            Ac.d r2 = (Ac.InterfaceC0652d) r2
            Ma.r.b(r9)     // Catch: java.lang.Throwable -> L3c
            goto L77
        L58:
            Ma.r.b(r9)
            Ac.AbstractC0653e.i(r6)
            zc.i r9 = r7.iterator()     // Catch: java.lang.Throwable -> L3c
        L62:
            r0.f712t = r6     // Catch: java.lang.Throwable -> L3c
            r0.f713u = r7     // Catch: java.lang.Throwable -> L3c
            r0.f714v = r9     // Catch: java.lang.Throwable -> L3c
            r0.f715w = r8     // Catch: java.lang.Throwable -> L3c
            r0.f717y = r4     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r2 = r9.a(r0)     // Catch: java.lang.Throwable -> L3c
            if (r2 != r1) goto L73
            goto L93
        L73:
            r5 = r2
            r2 = r6
            r6 = r9
            r9 = r5
        L77:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L3c
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L3c
            if (r9 == 0) goto L94
            java.lang.Object r9 = r6.next()     // Catch: java.lang.Throwable -> L3c
            r0.f712t = r2     // Catch: java.lang.Throwable -> L3c
            r0.f713u = r7     // Catch: java.lang.Throwable -> L3c
            r0.f714v = r6     // Catch: java.lang.Throwable -> L3c
            r0.f715w = r8     // Catch: java.lang.Throwable -> L3c
            r0.f717y = r3     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r9 = r2.d(r9, r0)     // Catch: java.lang.Throwable -> L3c
            if (r9 != r1) goto L39
        L93:
            return r1
        L94:
            if (r8 == 0) goto L9a
            r6 = 0
            p364zc.n.a(r7, r6)
        L9a:
            Ma.D r6 = Ma.D.f10906a
            return r6
        L9d:
            throw r6     // Catch: java.lang.Throwable -> L9e
        L9e:
            r9 = move-exception
            if (r8 == 0) goto La4
            p364zc.n.a(r7, r6)
        La4:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: Ac.AbstractC0655g.c(Ac.d, zc.v, boolean, Qa.e):java.lang.Object");
    }
}
