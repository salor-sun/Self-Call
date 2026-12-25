package F3;

import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class h implements F3.f.a, Runnable, Comparable, a4.a.f {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private n f5212A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private int f5213B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private int f5214C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private j f5215D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private D3.h f5216E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private b f5217F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f5218G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private EnumC0071h f5219H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private g f5220I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f5221J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private boolean f5222K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private Object f5223L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private Thread f5224M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private D3.f f5225N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private D3.f f5226O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private Object f5227P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private D3.a f5228Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private com.bumptech.glide.load.data.d f5229R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private volatile F3.f f5230S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private volatile boolean f5231T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private volatile boolean f5232U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private boolean f5233V;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final e f5237t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p073f1.e f5238u;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private com.bumptech.glide.e f5241x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private D3.f f5242y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private com.bumptech.glide.h f5243z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final F3.g f5234q = new F3.g();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List f5235r = new ArrayList();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p005a4.c f5236s = p005a4.c.a();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final d f5239v = new d();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final f f5240w = new f();

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5244a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f5245b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f5246c;

        static {
            int[] iArr = new int[D3.c.values().length];
            f5246c = iArr;
            try {
                iArr[D3.c.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5246c[D3.c.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EnumC0071h.values().length];
            f5245b = iArr2;
            try {
                iArr2[EnumC0071h.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5245b[EnumC0071h.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5245b[EnumC0071h.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5245b[EnumC0071h.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5245b[EnumC0071h.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[g.values().length];
            f5244a = iArr3;
            try {
                iArr3[g.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5244a[g.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f5244a[g.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    interface b {
        void a(v vVar, D3.a aVar, boolean z10);

        void b(q qVar);

        void c(h hVar);
    }

    private final class c implements i.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final D3.a f5247a;

        c(D3.a aVar) {
            this.f5247a = aVar;
        }

        @Override // F3.i.a
        public v a(v vVar) {
            return h.this.E(this.f5247a, vVar);
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private D3.f f5249a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private D3.k f5250b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private u f5251c;

        d() {
        }

        void a() {
            this.f5249a = null;
            this.f5250b = null;
            this.f5251c = null;
        }

        void b(e eVar, D3.h hVar) {
            p005a4.b.a("DecodeJob.encode");
            try {
                eVar.a().b(this.f5249a, new F3.e(this.f5250b, this.f5251c, hVar));
            } finally {
                this.f5251c.g();
                p005a4.b.e();
            }
        }

        boolean c() {
            return this.f5251c != null;
        }

        void d(D3.f fVar, D3.k kVar, u uVar) {
            this.f5249a = fVar;
            this.f5250b = kVar;
            this.f5251c = uVar;
        }
    }

    interface e {
        H3.a a();
    }

    private static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f5252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f5253b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f5254c;

        f() {
        }

        private boolean a(boolean z10) {
            return (this.f5254c || z10 || this.f5253b) && this.f5252a;
        }

        synchronized boolean b() {
            this.f5253b = true;
            return a(false);
        }

        synchronized boolean c() {
            this.f5254c = true;
            return a(false);
        }

        synchronized boolean d(boolean z10) {
            this.f5252a = true;
            return a(z10);
        }

        synchronized void e() {
            this.f5253b = false;
            this.f5252a = false;
            this.f5254c = false;
        }
    }

    private enum g {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: renamed from: F3.h$h, reason: collision with other inner class name */
    private enum EnumC0071h {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    h(e eVar, p073f1.e eVar2) {
        this.f5237t = eVar;
        this.f5238u = eVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A(v vVar, D3.a aVar, boolean z10) {
        u uVar;
        p005a4.b.a("DecodeJob.notifyEncodeAndRelease");
        try {
            if (vVar instanceof r) {
                ((r) vVar).initialize();
            }
            if (this.f5239v.c()) {
                vVar = u.d(vVar);
                uVar = vVar;
            } else {
                uVar = 0;
            }
            z(vVar, aVar, z10);
            this.f5219H = EnumC0071h.ENCODE;
            try {
                if (this.f5239v.c()) {
                    this.f5239v.b(this.f5237t, this.f5216E);
                }
                if (uVar != 0) {
                    uVar.g();
                }
                C();
                p005a4.b.e();
            } catch (Throwable th) {
                if (uVar != 0) {
                    uVar.g();
                }
                throw th;
            }
        } catch (Throwable th2) {
            p005a4.b.e();
            throw th2;
        }
    }

    private void B() {
        L();
        this.f5217F.b(new q("Failed to load resource", new ArrayList(this.f5235r)));
        D();
    }

    private void C() {
        if (this.f5240w.b()) {
            G();
        }
    }

    private void D() {
        if (this.f5240w.c()) {
            G();
        }
    }

    private void G() {
        this.f5240w.e();
        this.f5239v.a();
        this.f5234q.a();
        this.f5231T = false;
        this.f5241x = null;
        this.f5242y = null;
        this.f5216E = null;
        this.f5243z = null;
        this.f5212A = null;
        this.f5217F = null;
        this.f5219H = null;
        this.f5230S = null;
        this.f5224M = null;
        this.f5225N = null;
        this.f5227P = null;
        this.f5228Q = null;
        this.f5229R = null;
        this.f5221J = 0L;
        this.f5232U = false;
        this.f5223L = null;
        this.f5235r.clear();
        this.f5238u.a(this);
    }

    private void H(g gVar) {
        this.f5220I = gVar;
        this.f5217F.c(this);
    }

    private void I() {
        this.f5224M = Thread.currentThread();
        this.f5221J = Z3.g.b();
        boolean zB = false;
        while (!this.f5232U && this.f5230S != null && !(zB = this.f5230S.b())) {
            this.f5219H = q(this.f5219H);
            this.f5230S = p();
            if (this.f5219H == EnumC0071h.SOURCE) {
                H(g.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.f5219H == EnumC0071h.FINISHED || this.f5232U) && !zB) {
            B();
        }
    }

    private v J(Object obj, D3.a aVar, t tVar) {
        D3.h hVarR = r(aVar);
        com.bumptech.glide.load.data.e eVarL = this.f5241x.h().l(obj);
        try {
            return tVar.a(eVarL, hVarR, this.f5213B, this.f5214C, new c(aVar));
        } finally {
            eVarL.b();
        }
    }

    private void K() {
        int i10 = a.f5244a[this.f5220I.ordinal()];
        if (i10 == 1) {
            this.f5219H = q(EnumC0071h.INITIALIZE);
            this.f5230S = p();
            I();
        } else if (i10 == 2) {
            I();
        } else {
            if (i10 == 3) {
                o();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.f5220I);
        }
    }

    private void L() {
        Throwable th;
        this.f5236s.c();
        if (!this.f5231T) {
            this.f5231T = true;
            return;
        }
        if (this.f5235r.isEmpty()) {
            th = null;
        } else {
            List list = this.f5235r;
            th = (Throwable) list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    private v m(com.bumptech.glide.load.data.d dVar, Object obj, D3.a aVar) {
        if (obj == null) {
            dVar.b();
            return null;
        }
        try {
            long jB = Z3.g.b();
            v vVarN = n(obj, aVar);
            if (Log.isLoggable("DecodeJob", 2)) {
                x("Decoded result " + vVarN, jB);
            }
            return vVarN;
        } finally {
            dVar.b();
        }
    }

    private v n(Object obj, D3.a aVar) {
        return J(obj, aVar, this.f5234q.h(obj.getClass()));
    }

    private void o() {
        v vVarM;
        if (Log.isLoggable("DecodeJob", 2)) {
            y("Retrieved data", this.f5221J, "data: " + this.f5227P + ", cache key: " + this.f5225N + ", fetcher: " + this.f5229R);
        }
        try {
            vVarM = m(this.f5229R, this.f5227P, this.f5228Q);
        } catch (q e10) {
            e10.i(this.f5226O, this.f5228Q);
            this.f5235r.add(e10);
            vVarM = null;
        }
        if (vVarM != null) {
            A(vVarM, this.f5228Q, this.f5233V);
        } else {
            I();
        }
    }

    private F3.f p() {
        int i10 = a.f5245b[this.f5219H.ordinal()];
        if (i10 == 1) {
            return new w(this.f5234q, this);
        }
        if (i10 == 2) {
            return new F3.c(this.f5234q, this);
        }
        if (i10 == 3) {
            return new z(this.f5234q, this);
        }
        if (i10 == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.f5219H);
    }

    private EnumC0071h q(EnumC0071h enumC0071h) {
        int i10 = a.f5245b[enumC0071h.ordinal()];
        if (i10 == 1) {
            return this.f5215D.a() ? EnumC0071h.DATA_CACHE : q(EnumC0071h.DATA_CACHE);
        }
        if (i10 == 2) {
            return this.f5222K ? EnumC0071h.FINISHED : EnumC0071h.SOURCE;
        }
        if (i10 == 3 || i10 == 4) {
            return EnumC0071h.FINISHED;
        }
        if (i10 == 5) {
            return this.f5215D.b() ? EnumC0071h.RESOURCE_CACHE : q(EnumC0071h.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + enumC0071h);
    }

    private D3.h r(D3.a aVar) {
        D3.h hVar = this.f5216E;
        if (Build.VERSION.SDK_INT < 26) {
            return hVar;
        }
        boolean z10 = aVar == D3.a.RESOURCE_DISK_CACHE || this.f5234q.x();
        D3.g gVar = M3.p.f9593j;
        Boolean bool = (Boolean) hVar.c(gVar);
        if (bool != null && (!bool.booleanValue() || z10)) {
            return hVar;
        }
        D3.h hVar2 = new D3.h();
        hVar2.d(this.f5216E);
        hVar2.e(gVar, Boolean.valueOf(z10));
        return hVar2;
    }

    private int s() {
        return this.f5243z.ordinal();
    }

    private void x(String str, long j10) {
        y(str, j10, null);
    }

    private void y(String str, long j10, String str2) {
        String str3;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" in ");
        sb2.append(Z3.g.a(j10));
        sb2.append(", load key: ");
        sb2.append(this.f5212A);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = "";
        }
        sb2.append(str3);
        sb2.append(", thread: ");
        sb2.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb2.toString());
    }

    private void z(v vVar, D3.a aVar, boolean z10) {
        L();
        this.f5217F.a(vVar, aVar, z10);
    }

    v E(D3.a aVar, v vVar) {
        v vVarA;
        D3.l lVar;
        D3.c cVarA;
        D3.f dVar;
        Class<?> cls = vVar.get().getClass();
        D3.k kVarN = null;
        if (aVar != D3.a.RESOURCE_DISK_CACHE) {
            D3.l lVarS = this.f5234q.s(cls);
            lVar = lVarS;
            vVarA = lVarS.a(this.f5241x, vVar, this.f5213B, this.f5214C);
        } else {
            vVarA = vVar;
            lVar = null;
        }
        if (!vVar.equals(vVarA)) {
            vVar.recycle();
        }
        if (this.f5234q.w(vVarA)) {
            kVarN = this.f5234q.n(vVarA);
            cVarA = kVarN.a(this.f5216E);
        } else {
            cVarA = D3.c.NONE;
        }
        D3.k kVar = kVarN;
        if (!this.f5215D.d(!this.f5234q.y(this.f5225N), aVar, cVarA)) {
            return vVarA;
        }
        if (kVar == null) {
            throw new com.bumptech.glide.i.d(vVarA.get().getClass());
        }
        int i10 = a.f5246c[cVarA.ordinal()];
        if (i10 == 1) {
            dVar = new F3.d(this.f5225N, this.f5242y);
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + cVarA);
            }
            dVar = new x(this.f5234q.b(), this.f5225N, this.f5242y, this.f5213B, this.f5214C, lVar, cls, this.f5216E);
        }
        u uVarD = u.d(vVarA);
        this.f5239v.d(dVar, kVar, uVarD);
        return uVarD;
    }

    void F(boolean z10) {
        if (this.f5240w.d(z10)) {
            G();
        }
    }

    boolean M() {
        EnumC0071h enumC0071hQ = q(EnumC0071h.INITIALIZE);
        return enumC0071hQ == EnumC0071h.RESOURCE_CACHE || enumC0071hQ == EnumC0071h.DATA_CACHE;
    }

    @Override // F3.f.a
    public void a(D3.f fVar, Object obj, com.bumptech.glide.load.data.d dVar, D3.a aVar, D3.f fVar2) {
        this.f5225N = fVar;
        this.f5227P = obj;
        this.f5229R = dVar;
        this.f5228Q = aVar;
        this.f5226O = fVar2;
        this.f5233V = fVar != this.f5234q.c().get(0);
        if (Thread.currentThread() != this.f5224M) {
            H(g.DECODE_DATA);
            return;
        }
        p005a4.b.a("DecodeJob.decodeFromRetrievedData");
        try {
            o();
        } finally {
            p005a4.b.e();
        }
    }

    @Override // a4.a.f
    public p005a4.c f() {
        return this.f5236s;
    }

    @Override // F3.f.a
    public void g(D3.f fVar, Exception exc, com.bumptech.glide.load.data.d dVar, D3.a aVar) {
        dVar.b();
        q qVar = new q("Fetching data failed", exc);
        qVar.j(fVar, aVar, dVar.a());
        this.f5235r.add(qVar);
        if (Thread.currentThread() != this.f5224M) {
            H(g.SWITCH_TO_SOURCE_SERVICE);
        } else {
            I();
        }
    }

    @Override // F3.f.a
    public void h() {
        H(g.SWITCH_TO_SOURCE_SERVICE);
    }

    public void j() {
        this.f5232U = true;
        F3.f fVar = this.f5230S;
        if (fVar != null) {
            fVar.cancel();
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public int compareTo(h hVar) {
        int iS = s() - hVar.s();
        return iS == 0 ? this.f5218G - hVar.f5218G : iS;
    }

    @Override // java.lang.Runnable
    public void run() {
        p005a4.b.c("DecodeJob#run(reason=%s, model=%s)", this.f5220I, this.f5223L);
        com.bumptech.glide.load.data.d dVar = this.f5229R;
        try {
            try {
                if (this.f5232U) {
                    B();
                    if (dVar != null) {
                        dVar.b();
                    }
                    p005a4.b.e();
                    return;
                }
                K();
                if (dVar != null) {
                    dVar.b();
                }
                p005a4.b.e();
            } catch (Throwable th) {
                if (dVar != null) {
                    dVar.b();
                }
                p005a4.b.e();
                throw th;
            }
        } catch (F3.b e10) {
            throw e10;
        } catch (Throwable th2) {
            if (Log.isLoggable("DecodeJob", 3)) {
                Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.f5232U + ", stage: " + this.f5219H, th2);
            }
            if (this.f5219H != EnumC0071h.ENCODE) {
                this.f5235r.add(th2);
                B();
            }
            if (!this.f5232U) {
                throw th2;
            }
            throw th2;
        }
    }

    h w(com.bumptech.glide.e eVar, Object obj, n nVar, D3.f fVar, int i10, int i11, Class cls, Class cls2, com.bumptech.glide.h hVar, j jVar, Map map, boolean z10, boolean z11, boolean z12, D3.h hVar2, b bVar, int i12) {
        this.f5234q.v(eVar, obj, fVar, i10, i11, jVar, cls, cls2, hVar, hVar2, map, z10, z11, this.f5237t);
        this.f5241x = eVar;
        this.f5242y = fVar;
        this.f5243z = hVar;
        this.f5212A = nVar;
        this.f5213B = i10;
        this.f5214C = i11;
        this.f5215D = jVar;
        this.f5222K = z12;
        this.f5216E = hVar2;
        this.f5217F = bVar;
        this.f5218G = i12;
        this.f5220I = g.INITIALIZE;
        this.f5223L = obj;
        return this;
    }
}
