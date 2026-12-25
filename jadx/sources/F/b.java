package F;

import G.InterfaceC0852q1;
import G.Q1;
import G.c2;
import Ma.D;
import Ma.r;
import Q.H;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p001a0.Z;
import p336xc.AbstractC3149k;
import p336xc.N;

/* JADX INFO: loaded from: classes.dex */
public final class b extends l implements InterfaceC0852q1 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f4851r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final float f4852s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final c2 f4853t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final c2 f4854u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final H f4855v;

    static final class a extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f4856u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ g f4857v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ b f4858w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ p309w.n f4859x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(g gVar, b bVar, p309w.n nVar, Qa.e eVar) {
            super(2, eVar);
            this.f4857v = gVar;
            this.f4858w = bVar;
            this.f4859x = nVar;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return new a(this.f4857v, this.f4858w, this.f4859x, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f4856u;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    g gVar = this.f4857v;
                    this.f4856u = 1;
                    if (gVar.d(this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                this.f4858w.f4855v.remove(this.f4859x);
                return D.f10906a;
            } catch (Throwable th) {
                this.f4858w.f4855v.remove(this.f4859x);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((a) m(n10, eVar)).t(D.f10906a);
        }
    }

    public /* synthetic */ b(boolean z10, float f10, c2 c2Var, c2 c2Var2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, f10, c2Var, c2Var2);
    }

    private final void j(p029c0.f fVar, long j10) {
        long j11;
        Iterator it = this.f4855v.entrySet().iterator();
        while (it.hasNext()) {
            g gVar = (g) ((Map.Entry) it.next()).getValue();
            float fB = ((f) this.f4854u.getValue()).b();
            if (fB == 0.0f) {
                j11 = j10;
            } else {
                j11 = j10;
                gVar.e(fVar, Z.k(j11, fB, 0.0f, 0.0f, 0.0f, 14, null));
            }
            j10 = j11;
        }
    }

    @Override // p281u.n
    public void b(p029c0.c cVar) {
        p026bb.n.g(cVar, "<this>");
        long jU = ((Z) this.f4853t.getValue()).u();
        cVar.g1();
        f(cVar, this.f4852s, jU);
        j(cVar, jU);
    }

    @Override // G.InterfaceC0852q1
    public void c() {
        this.f4855v.clear();
    }

    @Override // G.InterfaceC0852q1
    public void d() {
        this.f4855v.clear();
    }

    @Override // F.l
    public void e(p309w.n nVar, N n10) {
        p026bb.n.g(nVar, "interaction");
        p026bb.n.g(n10, "scope");
        Iterator it = this.f4855v.entrySet().iterator();
        while (it.hasNext()) {
            ((g) ((Map.Entry) it.next()).getValue()).h();
        }
        g gVar = new g(this.f4851r ? Z.e.d(nVar.a()) : null, this.f4852s, this.f4851r, null);
        this.f4855v.put(nVar, gVar);
        AbstractC3149k.d(n10, null, null, new a(gVar, this, nVar, null), 3, null);
    }

    @Override // F.l
    public void g(p309w.n nVar) {
        p026bb.n.g(nVar, "interaction");
        g gVar = (g) this.f4855v.get(nVar);
        if (gVar == null) {
            return;
        }
        gVar.h();
    }

    private b(boolean z10, float f10, c2 c2Var, c2 c2Var2) {
        super(z10, c2Var2);
        this.f4851r = z10;
        this.f4852s = f10;
        this.f4853t = c2Var;
        this.f4854u = c2Var2;
        this.f4855v = Q1.d();
    }

    @Override // G.InterfaceC0852q1
    public void a() {
    }
}
