package p061e3;

import Ma.D;
import Ma.r;
import Qa.e;
import Sa.m;
import android.content.Context;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Lazy;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p229q3.f;
import p229q3.q;
import p313w3.A;
import p313w3.B;
import p313w3.s;
import p336xc.AbstractC3149k;
import p336xc.N;

/* JADX INFO: loaded from: classes.dex */
public final class v implements r {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f34461g = AtomicIntegerFieldUpdater.newUpdater(v.class, "f");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f34462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final N f34463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final A f34464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f34465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h f34466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile /* synthetic */ int f34467f;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f34468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f.b f34469b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Lazy f34470c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Lazy f34471d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final j.c f34472e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final h f34473f;

        public a(Context context, f.b bVar, Lazy lazy, Lazy lazy2, j.c cVar, h hVar, s sVar) {
            this.f34468a = context;
            this.f34469b = bVar;
            this.f34470c = lazy;
            this.f34471d = lazy2;
            this.f34472e = cVar;
            this.f34473f = hVar;
        }

        public final Context a() {
            return this.f34468a;
        }

        public final h b() {
            return this.f34473f;
        }

        public final f.b c() {
            return this.f34469b;
        }

        public final Lazy d() {
            return this.f34471d;
        }

        public final j.c e() {
            return this.f34472e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return n.c(this.f34468a, aVar.f34468a) && n.c(this.f34469b, aVar.f34469b) && n.c(this.f34470c, aVar.f34470c) && n.c(this.f34471d, aVar.f34471d) && n.c(this.f34472e, aVar.f34472e) && n.c(this.f34473f, aVar.f34473f) && n.c(null, null);
        }

        public final s f() {
            return null;
        }

        public final Lazy g() {
            return this.f34470c;
        }

        public int hashCode() {
            return ((((((((((this.f34468a.hashCode() * 31) + this.f34469b.hashCode()) * 31) + this.f34470c.hashCode()) * 31) + this.f34471d.hashCode()) * 31) + this.f34472e.hashCode()) * 31) + this.f34473f.hashCode()) * 31;
        }

        public String toString() {
            return "Options(application=" + this.f34468a + ", defaults=" + this.f34469b + ", memoryCacheLazy=" + this.f34470c + ", diskCacheLazy=" + this.f34471d + ", eventListenerFactory=" + this.f34472e + ", componentRegistry=" + this.f34473f + ", logger=" + ((Object) null) + ')';
        }
    }

    static final class b extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f34474u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ f f34476w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(f fVar, e eVar) {
            super(2, eVar);
            this.f34476w = fVar;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            return v.this.new b(this.f34476w, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f34474u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            v vVar = v.this;
            f fVar = this.f34476w;
            this.f34474u = 1;
            Object objG = vVar.g(fVar, 0, this);
            return objG == objE ? objE : objG;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((b) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class c extends Sa.d {

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        int f34477A;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f34478t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f34479u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f34480v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f34481w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f34482x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        /* synthetic */ Object f34483y;

        c(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f34483y = obj;
            this.f34477A |= Integer.MIN_VALUE;
            return v.this.g(null, 0, this);
        }
    }

    static final class d extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f34485u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ f f34486v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ v f34487w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ p243r3.f f34488x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ j f34489y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ n f34490z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(f fVar, v vVar, p243r3.f fVar2, j jVar, n nVar, e eVar) {
            super(2, eVar);
            this.f34486v = fVar;
            this.f34487w = vVar;
            this.f34488x = fVar2;
            this.f34489y = jVar;
            this.f34490z = nVar;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            return new d(this.f34486v, this.f34487w, this.f34488x, this.f34489y, this.f34490z, eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Object objE = Ra.b.e();
            int i10 = this.f34485u;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            p117i3.d dVar = new p117i3.d(this.f34486v, this.f34487w.c().g(), 0, this.f34486v, this.f34488x, this.f34489y, this.f34490z != null);
            this.f34485u = 1;
            Object objH = dVar.h(this);
            return objH == objE ? objE : objH;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((d) m(n10, eVar)).t(D.f10906a);
        }
    }

    public v(a aVar) {
        this.f34462a = aVar;
        aVar.f();
        this.f34463b = y.c(null);
        A a10 = B.a(this);
        this.f34464c = a10;
        aVar.f();
        q qVarA = p229q3.r.a(this, a10, null);
        this.f34465d = qVarA;
        aVar.g();
        aVar.d();
        h.a aVarE = y.e(B.a(A.a(z.a(y.f(aVar.b().l(), aVar), aVar), aVar), aVar));
        aVar.f();
        this.f34466e = aVarE.i(new p117i3.a(this, a10, qVarA, null)).p();
        this.f34467f = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 4621. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object g(p229q3.f r20, int r21, Qa.e r22) {
        /*
            Method dump skipped, instruction units count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p061e3.v.g(q3.f, int, Qa.e):java.lang.Object");
    }

    private final void i(f fVar, j jVar) {
        this.f34462a.f();
        jVar.a(fVar);
        f.d dVarP = fVar.p();
        if (dVarP != null) {
            dVarP.a(fVar);
        }
    }

    private final void j(p229q3.e eVar, p285u3.a aVar, j jVar) {
        f fVarB = eVar.b();
        this.f34462a.f();
        if (aVar != null) {
            aVar.a(eVar.a());
        }
        jVar.d(fVarB, eVar);
        f.d dVarP = fVarB.p();
        if (dVarP != null) {
            dVarP.d(fVarB, eVar);
        }
    }

    private final void k(p229q3.s sVar, p285u3.a aVar, j jVar) {
        f fVarB = sVar.b();
        sVar.a();
        this.f34462a.f();
        if (aVar != null) {
            aVar.b(sVar.c());
        }
        jVar.c(fVarB, sVar);
        f.d dVarP = fVarB.p();
        if (dVarP != null) {
            dVarP.c(fVarB, sVar);
        }
    }

    @Override // p061e3.r
    public p089g3.a a() {
        return (p089g3.a) this.f34462a.d().getValue();
    }

    @Override // p061e3.r
    public f.b b() {
        return this.f34462a.c();
    }

    @Override // p061e3.r
    public h c() {
        return this.f34466e;
    }

    @Override // p061e3.r
    public p159l3.d d() {
        return (p159l3.d) this.f34462a.g().getValue();
    }

    @Override // p061e3.r
    public p229q3.d e(f fVar) {
        return z.c(fVar, AbstractC3149k.b(this.f34463b, null, null, new b(fVar, null), 3, null));
    }

    public final a h() {
        return this.f34462a;
    }
}
