package p060e2;

import G1.InterfaceC0891m;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public interface a extends Executor {

    /* JADX INFO: renamed from: e2.a$a, reason: collision with other inner class name */
    class C0452a implements a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Executor f34397q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ InterfaceC0891m f34398r;

        C0452a(Executor executor, InterfaceC0891m interfaceC0891m) {
            this.f34397q = executor;
            this.f34398r = interfaceC0891m;
        }

        @Override // p060e2.a
        public void a() {
            this.f34398r.accept(this.f34397q);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f34397q.execute(runnable);
        }
    }

    static a o0(Executor executor, InterfaceC0891m interfaceC0891m) {
        return new C0452a(executor, interfaceC0891m);
    }

    void a();
}
