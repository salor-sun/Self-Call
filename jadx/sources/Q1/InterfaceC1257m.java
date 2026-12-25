package Q1;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: renamed from: Q1.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1257m {

    /* JADX INFO: renamed from: Q1.m$a */
    public static class a extends IOException {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f13600q;

        public a(Throwable th, int i10) {
            super(th);
            this.f13600q = i10;
        }
    }

    static void c(InterfaceC1257m interfaceC1257m, InterfaceC1257m interfaceC1257m2) {
        if (interfaceC1257m == interfaceC1257m2) {
            return;
        }
        if (interfaceC1257m2 != null) {
            interfaceC1257m2.d(null);
        }
        if (interfaceC1257m != null) {
            interfaceC1257m.a(null);
        }
    }

    void a(t.a aVar);

    UUID b();

    void d(t.a aVar);

    boolean e();

    a f();

    K1.b g();

    int getState();

    Map h();

    boolean i(String str);
}
