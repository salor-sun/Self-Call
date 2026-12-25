package N8;

import Ma.D;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p012ab.a f11484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function2 f11485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function2 f11486c;

    public f(p012ab.a aVar, Function2 function2, Function2 function3) {
        p026bb.n.g(aVar, "onIsActive");
        p026bb.n.g(function2, "onSuccess");
        p026bb.n.g(function3, "onFailure");
        this.f11484a = aVar;
        this.f11485b = function2;
        this.f11486c = function3;
    }

    public static /* synthetic */ void d(f fVar, Throwable th, p012ab.a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = new p012ab.a() { // from class: N8.d
                @Override // p012ab.a
                public final Object invoke() {
                    return f.e();
                }
            };
        }
        fVar.c(th, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D e() {
        return D.f10906a;
    }

    public static /* synthetic */ void g(f fVar, Object obj, p012ab.a aVar, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            aVar = new p012ab.a() { // from class: N8.e
                @Override // p012ab.a
                public final Object invoke() {
                    return f.h();
                }
            };
        }
        fVar.f(obj, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D h() {
        return D.f10906a;
    }

    public final void c(Throwable th, p012ab.a aVar) {
        p026bb.n.g(th, "error");
        p026bb.n.g(aVar, "beforeResume");
        this.f11486c.w(th, aVar);
    }

    public final void f(Object obj, p012ab.a aVar) {
        p026bb.n.g(aVar, "beforeResume");
        this.f11485b.w(obj, aVar);
    }
}
