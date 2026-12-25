package B1;

import androidx.lifecycle.S;
import androidx.lifecycle.T;
import androidx.lifecycle.U;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final U f1022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T.c f1023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f1024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C1.c f1025d;

    public d(U u10, T.c cVar, a aVar) {
        n.g(u10, "store");
        n.g(cVar, "factory");
        n.g(aVar, "defaultExtras");
        this.f1022a = u10;
        this.f1023b = cVar;
        this.f1024c = aVar;
        this.f1025d = new C1.c();
    }

    public static /* synthetic */ S e(d dVar, p125ib.d dVar2, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = C1.e.f2399a.c(dVar2);
        }
        return dVar.d(dVar2, str);
    }

    public final S d(p125ib.d dVar, String str) {
        S sB;
        n.g(dVar, "modelClass");
        n.g(str, "key");
        synchronized (this.f1025d) {
            try {
                sB = this.f1022a.b(str);
                if (dVar.y(sB)) {
                    if (this.f1023b instanceof T.e) {
                        T.e eVar = (T.e) this.f1023b;
                        n.d(sB);
                        eVar.d(sB);
                    }
                    n.e(sB, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
                } else {
                    b bVar = new b(this.f1024c);
                    bVar.c(T.f24215c, str);
                    sB = e.a(this.f1023b, dVar, bVar);
                    this.f1022a.d(str, sB);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sB;
    }
}
