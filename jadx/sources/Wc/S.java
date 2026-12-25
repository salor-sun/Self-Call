package Wc;

/* JADX INFO: loaded from: classes2.dex */
public final class S implements a0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final InterfaceC1575j f18290q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final C1573h f18291r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private V f18292s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f18293t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f18294u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f18295v;

    public S(InterfaceC1575j interfaceC1575j) {
        p026bb.n.g(interfaceC1575j, "upstream");
        this.f18290q = interfaceC1575j;
        C1573h c1573hF = interfaceC1575j.f();
        this.f18291r = c1573hF;
        V v10 = c1573hF.f18352q;
        this.f18292s = v10;
        this.f18293t = v10 != null ? v10.f18306b : -1;
    }

    @Override // Wc.a0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f18294u = true;
    }

    @Override // Wc.a0
    public b0 g() {
        return this.f18290q.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r3 == r4.f18306b) goto L15;
     */
    @Override // Wc.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long x(Wc.C1573h r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            p026bb.n.g(r9, r0)
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L74
            boolean r3 = r8.f18294u
            if (r3 != 0) goto L6c
            Wc.V r3 = r8.f18292s
            if (r3 == 0) goto L2b
            Wc.h r4 = r8.f18291r
            Wc.V r4 = r4.f18352q
            if (r3 != r4) goto L23
            int r3 = r8.f18293t
            p026bb.n.d(r4)
            int r4 = r4.f18306b
            if (r3 != r4) goto L23
            goto L2b
        L23:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            r9.<init>(r10)
            throw r9
        L2b:
            if (r2 != 0) goto L2e
            return r0
        L2e:
            Wc.j r0 = r8.f18290q
            long r1 = r8.f18295v
            r3 = 1
            long r1 = r1 + r3
            boolean r0 = r0.R(r1)
            if (r0 != 0) goto L3e
            r9 = -1
            return r9
        L3e:
            Wc.V r0 = r8.f18292s
            if (r0 != 0) goto L51
            Wc.h r0 = r8.f18291r
            Wc.V r0 = r0.f18352q
            if (r0 == 0) goto L51
            r8.f18292s = r0
            p026bb.n.d(r0)
            int r0 = r0.f18306b
            r8.f18293t = r0
        L51:
            Wc.h r0 = r8.f18291r
            long r0 = r0.size()
            long r2 = r8.f18295v
            long r0 = r0 - r2
            long r6 = java.lang.Math.min(r10, r0)
            Wc.h r2 = r8.f18291r
            long r4 = r8.f18295v
            r3 = r9
            r2.B(r3, r4, r6)
            long r9 = r8.f18295v
            long r9 = r9 + r6
            r8.f18295v = r9
            return r6
        L6c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            r9.<init>(r10)
            throw r9
        L74:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r0 = "byteCount < 0: "
            r9.append(r0)
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: Wc.S.x(Wc.h, long):long");
    }
}
