package Gc;

import Cc.A;
import Ma.D;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import p012ab.o;
import p336xc.AbstractC3161q;
import p336xc.C3157o;
import p336xc.InterfaceC3153m;
import p336xc.J;
import p336xc.S;
import p336xc.a1;

/* JADX INFO: loaded from: classes2.dex */
public class f extends j implements Gc.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f6428i = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "owner$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final o f6429h;
    private volatile /* synthetic */ Object owner$volatile;

    /* JADX INFO: Access modifiers changed from: private */
    final class a implements InterfaceC3153m, a1 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final C3157o f6430q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final Object f6431r;

        public a(C3157o c3157o, Object obj) {
            this.f6430q = c3157o;
            this.f6431r = obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final D g(f fVar, a aVar, Throwable th) {
            fVar.e(aVar.f6431r);
            return D.f10906a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final D k(f fVar, a aVar, Throwable th, D d10, Qa.i iVar) {
            f.z().set(fVar, aVar.f6431r);
            fVar.e(aVar.f6431r);
            return D.f10906a;
        }

        @Override // Qa.e
        public void H(Object obj) {
            this.f6430q.H(obj);
        }

        @Override // p336xc.InterfaceC3153m
        public void L(Function1 function1) {
            this.f6430q.L(function1);
        }

        @Override // p336xc.InterfaceC3153m
        public Object N(Throwable th) {
            return this.f6430q.N(th);
        }

        @Override // p336xc.InterfaceC3153m
        public boolean Q(Throwable th) {
            return this.f6430q.Q(th);
        }

        @Override // p336xc.InterfaceC3153m
        public void V(Object obj) {
            this.f6430q.V(obj);
        }

        @Override // Qa.e
        public Qa.i a() {
            return this.f6430q.a();
        }

        @Override // p336xc.InterfaceC3153m
        public boolean b() {
            return this.f6430q.b();
        }

        @Override // p336xc.a1
        public void c(A a10, int i10) {
            this.f6430q.c(a10, i10);
        }

        @Override // p336xc.InterfaceC3153m
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void I(D d10, o oVar) {
            f.z().set(f.this, this.f6431r);
            C3157o c3157o = this.f6430q;
            final f fVar = f.this;
            c3157o.T(d10, new Function1() { // from class: Gc.e
                @Override // kotlin.jvm.functions.Function1
                public final Object c(Object obj) {
                    return f.a.g(fVar, this, (Throwable) obj);
                }
            });
        }

        @Override // p336xc.InterfaceC3153m
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void K(J j10, D d10) {
            this.f6430q.K(j10, d10);
        }

        @Override // p336xc.InterfaceC3153m
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object y(D d10, Object obj) {
            return this.f6430q.y(d10, obj);
        }

        @Override // p336xc.InterfaceC3153m
        public boolean isCancelled() {
            return this.f6430q.isCancelled();
        }

        @Override // p336xc.InterfaceC3153m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Object U(D d10, Object obj, o oVar) {
            final f fVar = f.this;
            Object objU = this.f6430q.U(d10, obj, new o() { // from class: Gc.d
                @Override // p012ab.o
                public final Object r(Object obj2, Object obj3, Object obj4) {
                    return f.a.k(fVar, this, (Throwable) obj2, (D) obj3, (Qa.i) obj4);
                }
            });
            if (objU != null) {
                f.z().set(f.this, this.f6431r);
            }
            return objU;
        }

        @Override // p336xc.InterfaceC3153m
        public boolean o() {
            return this.f6430q.o();
        }
    }

    public f(boolean z10) {
        super(1, z10 ? 1 : 0);
        this.owner$volatile = z10 ? null : g.f6433a;
        this.f6429h = new o() { // from class: Gc.b
            @Override // p012ab.o
            public final Object r(Object obj, Object obj2, Object obj3) {
                f fVar = this.f6421q;
                android.support.v4.media.session.b.a(obj);
                return f.D(fVar, null, obj2, obj3);
            }
        };
    }

    private final int A(Object obj) {
        while (d()) {
            Object obj2 = f6428i.get(this);
            if (obj2 != g.f6433a) {
                return obj2 == obj ? 1 : 2;
            }
        }
        return 0;
    }

    static /* synthetic */ Object B(f fVar, Object obj, Qa.e eVar) {
        if (fVar.F(obj)) {
            return D.f10906a;
        }
        Object objC = fVar.C(obj, eVar);
        return objC == Ra.b.e() ? objC : D.f10906a;
    }

    private final Object C(Object obj, Qa.e eVar) {
        C3157o c3157oB = AbstractC3161q.b(Ra.b.c(eVar));
        try {
            h(new a(c3157oB, obj));
            Object objW = c3157oB.w();
            if (objW == Ra.b.e()) {
                Sa.h.c(eVar);
            }
            return objW == Ra.b.e() ? objW : D.f10906a;
        } catch (Throwable th) {
            c3157oB.R();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o D(final f fVar, Fc.a aVar, final Object obj, Object obj2) {
        return new o() { // from class: Gc.c
            @Override // p012ab.o
            public final Object r(Object obj3, Object obj4, Object obj5) {
                return f.E(this.f6422q, obj, (Throwable) obj3, obj4, (Qa.i) obj5);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D E(f fVar, Object obj, Throwable th, Object obj2, Qa.i iVar) {
        fVar.e(obj);
        return D.f10906a;
    }

    private final int G(Object obj) {
        while (!t()) {
            if (obj == null) {
                return 1;
            }
            int iA = A(obj);
            if (iA == 1) {
                return 2;
            }
            if (iA == 2) {
                return 1;
            }
        }
        f6428i.set(this, obj);
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater z() {
        return f6428i;
    }

    public boolean F(Object obj) {
        int iG = G(obj);
        if (iG == 0) {
            return true;
        }
        if (iG == 1) {
            return false;
        }
        if (iG != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }

    @Override // Gc.a
    public Object c(Object obj, Qa.e eVar) {
        return B(this, obj, eVar);
    }

    @Override // Gc.a
    public boolean d() {
        return m() == 0;
    }

    @Override // Gc.a
    public void e(Object obj) {
        while (d()) {
            Object obj2 = f6428i.get(this);
            if (obj2 != g.f6433a) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                if (androidx.concurrent.futures.b.a(f6428i, this, obj2, g.f6433a)) {
                    a();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public String toString() {
        return "Mutex@" + S.b(this) + "[isLocked=" + d() + ",owner=" + f6428i.get(this) + ']';
    }
}
