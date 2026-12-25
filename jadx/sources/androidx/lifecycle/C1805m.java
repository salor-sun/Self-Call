package androidx.lifecycle;

import kotlin.jvm.functions.Function2;
import p336xc.A0;
import p336xc.AbstractC3149k;
import p336xc.C3134c0;

/* JADX INFO: renamed from: androidx.lifecycle.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1805m extends AbstractC1804l implements InterfaceC1807o {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final AbstractC1803k f24252q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Qa.i f24253r;

    /* JADX INFO: renamed from: androidx.lifecycle.m$a */
    static final class a extends Sa.m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f24254u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f24255v;

        a(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            a aVar = C1805m.this.new a(eVar);
            aVar.f24255v = obj;
            return aVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            Ra.b.e();
            if (this.f24254u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Ma.r.b(obj);
            p336xc.N n10 = (p336xc.N) this.f24255v;
            if (C1805m.this.a().b().compareTo(AbstractC1803k.b.INITIALIZED) >= 0) {
                C1805m.this.a().a(C1805m.this);
            } else {
                A0.e(n10.getCoroutineContext(), null, 1, null);
            }
            return Ma.D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(p336xc.N n10, Qa.e eVar) {
            return ((a) m(n10, eVar)).t(Ma.D.f10906a);
        }
    }

    public C1805m(AbstractC1803k abstractC1803k, Qa.i iVar) {
        p026bb.n.g(abstractC1803k, "lifecycle");
        p026bb.n.g(iVar, "coroutineContext");
        this.f24252q = abstractC1803k;
        this.f24253r = iVar;
        if (a().b() == AbstractC1803k.b.DESTROYED) {
            A0.e(getCoroutineContext(), null, 1, null);
        }
    }

    public AbstractC1803k a() {
        return this.f24252q;
    }

    public final void b() {
        AbstractC3149k.d(this, C3134c0.c().b1(), null, new a(null), 2, null);
    }

    @Override // p336xc.N
    public Qa.i getCoroutineContext() {
        return this.f24253r;
    }

    @Override // androidx.lifecycle.InterfaceC1807o
    public void j(r rVar, AbstractC1803k.a aVar) {
        p026bb.n.g(rVar, "source");
        p026bb.n.g(aVar, "event");
        if (a().b().compareTo(AbstractC1803k.b.DESTROYED) <= 0) {
            a().d(this);
            A0.e(getCoroutineContext(), null, 1, null);
        }
    }
}
