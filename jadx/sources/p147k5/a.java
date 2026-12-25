package p147k5;

import Ma.D;
import com.facebook.imagepipeline.producers.AbstractC2018c;
import com.facebook.imagepipeline.producers.InterfaceC2029n;
import com.facebook.imagepipeline.producers.d0;
import com.facebook.imagepipeline.producers.e0;
import com.facebook.imagepipeline.producers.l0;
import java.util.Map;
import p026bb.n;
import p132j4.k;
import p231q5.d;
import p301v5.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends p272t4.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final l0 f38471h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final d f38472i;

    /* JADX INFO: renamed from: k5.a$a, reason: collision with other inner class name */
    public static final class C0502a extends AbstractC2018c {
        C0502a() {
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC2018c
        protected void g() {
            a.this.D();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC2018c
        protected void h(Throwable th) {
            n.g(th, "throwable");
            a.this.E(th);
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC2018c
        protected void i(Object obj, int i10) {
            a aVar = a.this;
            aVar.F(obj, i10, aVar.C());
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC2018c
        protected void j(float f10) {
            a.this.s(f10);
        }
    }

    protected a(d0 d0Var, l0 l0Var, d dVar) {
        n.g(d0Var, "producer");
        n.g(l0Var, "settableProducerContext");
        n.g(dVar, "requestListener");
        this.f38471h = l0Var;
        this.f38472i = dVar;
        if (!b.d()) {
            o(l0Var.getExtras());
            if (b.d()) {
                b.a("AbstractProducerToDataSourceAdapter()->onRequestStart");
                try {
                    dVar.a(l0Var);
                    D d10 = D.f10906a;
                    b.b();
                } catch (Throwable th) {
                    b.b();
                    throw th;
                }
            } else {
                dVar.a(l0Var);
            }
            if (!b.d()) {
                d0Var.b(A(), l0Var);
                return;
            }
            b.a("AbstractProducerToDataSourceAdapter()->produceResult");
            try {
                d0Var.b(A(), l0Var);
                D d11 = D.f10906a;
                return;
            } finally {
                b.b();
            }
        }
        b.a("AbstractProducerToDataSourceAdapter()");
        try {
            o(l0Var.getExtras());
            if (b.d()) {
                b.a("AbstractProducerToDataSourceAdapter()->onRequestStart");
                try {
                    dVar.a(l0Var);
                    D d12 = D.f10906a;
                    b.b();
                } catch (Throwable th2) {
                    b.b();
                    throw th2;
                }
            } else {
                dVar.a(l0Var);
            }
            if (b.d()) {
                b.a("AbstractProducerToDataSourceAdapter()->produceResult");
                try {
                    d0Var.b(A(), l0Var);
                    D d13 = D.f10906a;
                    b.b();
                } finally {
                    b.b();
                }
            } else {
                d0Var.b(A(), l0Var);
            }
            D d14 = D.f10906a;
        } catch (Throwable th3) {
            b.b();
            throw th3;
        }
    }

    private final InterfaceC2029n A() {
        return new C0502a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void D() {
        k.i(k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E(Throwable th) {
        if (super.q(th, B(this.f38471h))) {
            this.f38472i.i(this.f38471h, th);
        }
    }

    protected final Map B(e0 e0Var) {
        n.g(e0Var, "producerContext");
        return e0Var.getExtras();
    }

    public final l0 C() {
        return this.f38471h;
    }

    protected void F(Object obj, int i10, e0 e0Var) {
        n.g(e0Var, "producerContext");
        boolean zE = AbstractC2018c.e(i10);
        if (super.u(obj, zE, B(e0Var)) && zE) {
            this.f38472i.e(this.f38471h);
        }
    }

    @Override // p272t4.a, p272t4.c
    public boolean close() {
        if (!super.close()) {
            return false;
        }
        if (super.c()) {
            return true;
        }
        this.f38472i.g(this.f38471h);
        this.f38471h.h();
        return true;
    }
}
