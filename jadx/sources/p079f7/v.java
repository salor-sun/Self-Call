package p079f7;

import Y6.o;
import java.util.Iterator;
import java.util.concurrent.Executor;
import p093g7.InterfaceC2420d;
import p107h7.b;

/* JADX INFO: loaded from: classes2.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f35574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2420d f35575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f35576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f35577d;

    v(Executor executor, InterfaceC2420d interfaceC2420d, x xVar, b bVar) {
        this.f35574a = executor;
        this.f35575b = interfaceC2420d;
        this.f35576c = xVar;
        this.f35577d = bVar;
    }

    public static /* synthetic */ Object a(v vVar) {
        Iterator it = vVar.f35575b.D().iterator();
        while (it.hasNext()) {
            vVar.f35576c.a((o) it.next(), 1);
        }
        return null;
    }

    public void c() {
        this.f35574a.execute(new Runnable() { // from class: f7.t
            @Override // java.lang.Runnable
            public final void run() {
                v vVar = this.f35572q;
                vVar.f35577d.e(new b.a() { // from class: f7.u
                    @Override // h7.b.a
                    public final Object a() {
                        return v.a(vVar);
                    }
                });
            }
        });
    }
}
