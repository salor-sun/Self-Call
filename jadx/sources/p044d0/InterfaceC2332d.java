package p044d0;

import K0.d;
import K0.t;
import Ma.D;
import android.graphics.Matrix;
import android.graphics.Outline;
import kotlin.jvm.functions.Function1;
import p001a0.AbstractC1627a0;
import p001a0.S;
import p001a0.Z;
import p001a0.u0;
import p026bb.p;
import p029c0.f;

/* JADX INFO: renamed from: d0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2332d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f34022a = a.f34023a;

    /* JADX INFO: renamed from: d0.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f34023a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Function1 f34024b = C0443a.f34025r;

        /* JADX INFO: renamed from: d0.d$a$a, reason: collision with other inner class name */
        static final class C0443a extends p implements Function1 {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            public static final C0443a f34025r = new C0443a();

            C0443a() {
                super(1);
            }

            public final void a(f fVar) {
                f.h1(fVar, Z.f19739b.d(), 0L, 0L, 0.0f, null, null, 0, 126, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object c(Object obj) {
                a((f) obj);
                return D.f10906a;
            }
        }

        private a() {
        }

        public final Function1 a() {
            return f34024b;
        }
    }

    float A();

    default boolean B() {
        return true;
    }

    float C();

    float D();

    void E(float f10);

    float F();

    void G(S s10);

    long H();

    long I();

    Matrix J();

    default boolean K() {
        return false;
    }

    void L(boolean z10);

    void M(Outline outline, long j10);

    void N(long j10);

    void O(d dVar, t tVar, C2331c c2331c, Function1 function1);

    void P(int i10);

    float Q();

    float a();

    u0 b();

    void c(AbstractC1627a0 abstractC1627a0);

    void d(int i10);

    void e(float f10);

    void f(float f10);

    AbstractC1627a0 g();

    float h();

    float i();

    void j(long j10);

    void k(float f10);

    float l();

    void m(boolean z10);

    void n(long j10);

    int o();

    void p(float f10);

    void q(float f10);

    void r(float f10);

    float s();

    void t(float f10);

    void u(float f10);

    void v();

    void w(float f10);

    void x(u0 u0Var);

    int y();

    void z(int i10, int i11, long j10);
}
