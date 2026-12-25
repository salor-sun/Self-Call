package N8;

import Ma.D;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;
import p336xc.InterfaceC3153m;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC3153m f11545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f11546b;

    public m(InterfaceC3153m interfaceC3153m, final p012ab.a aVar) {
        p026bb.n.g(interfaceC3153m, "continuation");
        this.f11545a = interfaceC3153m;
        this.f11546b = new AtomicBoolean(false);
        interfaceC3153m.L(new Function1() { // from class: N8.k
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return m.c(this.f11543q, aVar, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D c(m mVar, p012ab.a aVar, Throwable th) {
        if (mVar.f11546b.compareAndSet(false, true) && aVar != null) {
            aVar.invoke();
        }
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D g() {
        return D.f10906a;
    }

    public final void d(Object obj) {
        Object objY = this.f11545a.y(obj, null);
        if (objY == null) {
            return;
        }
        this.f11546b.set(true);
        this.f11545a.V(objY);
    }

    public final void e(Throwable th) {
        p026bb.n.g(th, "error");
        f(th, new p012ab.a() { // from class: N8.l
            @Override // p012ab.a
            public final Object invoke() {
                return m.g();
            }
        });
    }

    public final boolean f(Throwable th, p012ab.a aVar) {
        p026bb.n.g(th, "error");
        p026bb.n.g(aVar, "beforeComplete");
        Object objN = this.f11545a.N(th);
        if (objN == null) {
            return false;
        }
        this.f11546b.set(true);
        try {
            aVar.invoke();
            return true;
        } finally {
            this.f11545a.V(objN);
        }
    }
}
