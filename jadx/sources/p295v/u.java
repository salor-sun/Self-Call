package p295v;

import Gc.g;
import K0.d;
import Ma.D;
import Ma.r;
import Qa.e;

/* JADX INFO: loaded from: classes.dex */
public final class u implements t, d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final /* synthetic */ d f44259q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f44260r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f44261s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Gc.a f44262t = g.a(false);

    static final class a extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f44263t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f44265v;

        a(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f44263t = obj;
            this.f44265v |= Integer.MIN_VALUE;
            return u.this.o(this);
        }
    }

    static final class b extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f44266t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f44268v;

        b(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f44266t = obj;
            this.f44268v |= Integer.MIN_VALUE;
            return u.this.p0(this);
        }
    }

    public u(d dVar) {
        this.f44259q = dVar;
    }

    @Override // K0.d
    public float L0(int i10) {
        return this.f44259q.L0(i10);
    }

    @Override // K0.l
    public long M(float f10) {
        return this.f44259q.M(f10);
    }

    @Override // K0.d
    public float M0(float f10) {
        return this.f44259q.M0(f10);
    }

    @Override // K0.l
    public float O(long j10) {
        return this.f44259q.O(j10);
    }

    @Override // K0.l
    public float P0() {
        return this.f44259q.P0();
    }

    @Override // K0.d
    public float S0(float f10) {
        return this.f44259q.S0(f10);
    }

    @Override // K0.d
    public long T(float f10) {
        return this.f44259q.T(f10);
    }

    @Override // K0.d
    public long Z0(long j10) {
        return this.f44259q.Z0(j10);
    }

    public final void a() {
        this.f44261s = true;
        if (this.f44262t.d()) {
            Gc.a.C0082a.b(this.f44262t, null, 1, null);
        }
    }

    public final void b() {
        this.f44260r = true;
        if (this.f44262t.d()) {
            Gc.a.C0082a.b(this.f44262t, null, 1, null);
        }
    }

    @Override // K0.d
    public float getDensity() {
        return this.f44259q.getDensity();
    }

    @Override // K0.d
    public int i0(float f10) {
        return this.f44259q.i0(f10);
    }

    @Override // K0.d
    public float m0(long j10) {
        return this.f44259q.m0(j10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(e eVar) {
        a aVar;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f44265v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f44265v = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object obj = aVar.f44263t;
        Object objE = Ra.b.e();
        int i11 = aVar.f44265v;
        if (i11 == 0) {
            r.b(obj);
            Gc.a aVar2 = this.f44262t;
            aVar.f44265v = 1;
            if (Gc.a.C0082a.a(aVar2, null, aVar, 1, null) == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        this.f44260r = false;
        this.f44261s = false;
        return D.f10906a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p295v.t
    public Object p0(e eVar) {
        b bVar;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i10 = bVar.f44268v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f44268v = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(eVar);
            }
        } else {
            bVar = new b(eVar);
        }
        Object obj = bVar.f44266t;
        Object objE = Ra.b.e();
        int i11 = bVar.f44268v;
        if (i11 == 0) {
            r.b(obj);
            if (!this.f44260r && !this.f44261s) {
                Gc.a aVar = this.f44262t;
                bVar.f44268v = 1;
                if (Gc.a.C0082a.a(aVar, null, bVar, 1, null) == objE) {
                    return objE;
                }
            }
            return Sa.b.a(this.f44260r);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r.b(obj);
        Gc.a.C0082a.b(this.f44262t, null, 1, null);
        return Sa.b.a(this.f44260r);
    }
}
