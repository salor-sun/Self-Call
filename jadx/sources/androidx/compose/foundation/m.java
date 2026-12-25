package androidx.compose.foundation;

import Ac.InterfaceC0651c;
import Ac.InterfaceC0652d;
import Ma.D;
import kotlin.jvm.functions.Function2;
import p001a0.Z;
import p026bb.B;
import p198o0.AbstractC2712u;
import p198o0.InterfaceC2702j;
import p198o0.InterfaceC2711t;
import p336xc.AbstractC3149k;
import p336xc.N;

/* JADX INFO: loaded from: classes.dex */
final class m implements p281u.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f21625a = new m();

    private static final class a extends androidx.compose.ui.e.c implements InterfaceC2711t {

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        private final p309w.i f21626E;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        private boolean f21627F;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        private boolean f21628G;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        private boolean f21629H;

        /* JADX INFO: renamed from: androidx.compose.foundation.m$a$a, reason: collision with other inner class name */
        static final class C0301a extends Sa.m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f21630u;

            /* JADX INFO: renamed from: androidx.compose.foundation.m$a$a$a, reason: collision with other inner class name */
            static final class C0302a implements InterfaceC0652d {

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ B f21632q;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ B f21633r;

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                final /* synthetic */ B f21634s;

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                final /* synthetic */ a f21635t;

                C0302a(B b10, B b11, B b12, a aVar) {
                    this.f21632q = b10;
                    this.f21633r = b11;
                    this.f21634s = b12;
                    this.f21635t = aVar;
                }

                @Override // Ac.InterfaceC0652d
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object d(p309w.h hVar, Qa.e eVar) {
                    boolean z10 = true;
                    if (hVar instanceof p309w.n) {
                        this.f21632q.f27315q++;
                    } else if (hVar instanceof p309w.o) {
                        this.f21632q.f27315q--;
                    } else if (hVar instanceof p309w.m) {
                        this.f21632q.f27315q--;
                    } else if (hVar instanceof p309w.f) {
                        this.f21633r.f27315q++;
                    } else if (hVar instanceof p309w.g) {
                        this.f21633r.f27315q--;
                    } else if (hVar instanceof p309w.d) {
                        this.f21634s.f27315q++;
                    } else if (hVar instanceof p309w.e) {
                        this.f21634s.f27315q--;
                    }
                    boolean z11 = false;
                    boolean z12 = this.f21632q.f27315q > 0;
                    boolean z13 = this.f21633r.f27315q > 0;
                    boolean z14 = this.f21634s.f27315q > 0;
                    if (this.f21635t.f21627F != z12) {
                        this.f21635t.f21627F = z12;
                        z11 = true;
                    }
                    if (this.f21635t.f21628G != z13) {
                        this.f21635t.f21628G = z13;
                        z11 = true;
                    }
                    if (this.f21635t.f21629H != z14) {
                        this.f21635t.f21629H = z14;
                    } else {
                        z10 = z11;
                    }
                    if (z10) {
                        AbstractC2712u.a(this.f21635t);
                    }
                    return D.f10906a;
                }
            }

            C0301a(Qa.e eVar) {
                super(2, eVar);
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                return a.this.new C0301a(eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                Object objE = Ra.b.e();
                int i10 = this.f21630u;
                if (i10 == 0) {
                    Ma.r.b(obj);
                    B b10 = new B();
                    B b11 = new B();
                    B b12 = new B();
                    InterfaceC0651c interfaceC0651cB = a.this.f21626E.b();
                    C0302a c0302a = new C0302a(b10, b11, b12, a.this);
                    this.f21630u = 1;
                    if (interfaceC0651cB.a(c0302a, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Ma.r.b(obj);
                }
                return D.f10906a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public final Object w(N n10, Qa.e eVar) {
                return ((C0301a) m(n10, eVar)).t(D.f10906a);
            }
        }

        public a(p309w.i iVar) {
            this.f21626E = iVar;
        }

        @Override // p198o0.InterfaceC2711t
        public void o(p029c0.c cVar) {
            cVar.g1();
            if (this.f21627F) {
                p029c0.f.h1(cVar, Z.k(Z.f19739b.a(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null), 0L, cVar.B(), 0.0f, null, null, 0, 122, null);
            } else if (this.f21628G || this.f21629H) {
                p029c0.f.h1(cVar, Z.k(Z.f19739b.a(), 0.1f, 0.0f, 0.0f, 0.0f, 14, null), 0L, cVar.B(), 0.0f, null, null, 0, 122, null);
            }
        }

        @Override // androidx.compose.ui.e.c
        public void w1() {
            AbstractC3149k.d(m1(), null, null, new C0301a(null), 3, null);
        }
    }

    private m() {
    }

    @Override // p281u.p
    public InterfaceC2702j b(p309w.i iVar) {
        return new a(iVar);
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    @Override // p281u.p
    public int hashCode() {
        return -1;
    }
}
