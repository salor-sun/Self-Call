package p133j5;

import android.content.Context;
import com.facebook.imagepipeline.producers.B;
import com.facebook.imagepipeline.producers.p0;
import com.facebook.imagepipeline.producers.q0;
import java.util.Set;
import p006a5.e;
import p034c5.a;
import p105h5.r;
import p105h5.s;
import p105h5.u;
import p105h5.v;
import p132j4.k;
import p132j4.n;
import p175m5.c;
import p301v5.b;
import p315w5.d;
import p315w5.f;
import p315w5.h;

/* JADX INFO: loaded from: classes.dex */
public class y {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Class f38342p = y.class;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static y f38343q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static C2581t f38344r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static boolean f38345s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p0 f38346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2583v f38347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2563a f38348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f38349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p105h5.n f38350e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private u f38351f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p105h5.n f38352g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private u f38353h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private c f38354i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private d f38355j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private C f38356k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private W f38357l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private p091g5.d f38358m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private p259s5.d f38359n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f38360o;

    public y(InterfaceC2583v interfaceC2583v) {
        if (b.d()) {
            b.a("ImagePipelineConfig()");
        }
        InterfaceC2583v interfaceC2583v2 = (InterfaceC2583v) k.g(interfaceC2583v);
        this.f38347b = interfaceC2583v2;
        this.f38346a = interfaceC2583v2.H().G() ? new B(interfaceC2583v.I().a()) : new q0(interfaceC2583v.I().a());
        this.f38348c = new C2563a(interfaceC2583v.x());
        if (b.d()) {
            b.b();
        }
        this.f38349d = interfaceC2583v2.w();
        if (interfaceC2583v2.H().A()) {
            e.e().g(true);
        }
    }

    private C2581t a() {
        W wP = p();
        Set setF = this.f38347b.f();
        Set setB = this.f38347b.b();
        n nVarD = this.f38347b.D();
        u uVarE = e();
        u uVarH = h();
        n nVar = this.f38349d;
        p105h5.k kVarZ = this.f38347b.z();
        p0 p0Var = this.f38346a;
        n nVarT = this.f38347b.H().t();
        n nVarI = this.f38347b.H().I();
        this.f38347b.G();
        return new C2581t(wP, setF, setB, nVarD, uVarE, uVarH, nVar, kVarZ, p0Var, nVarT, nVarI, null, this.f38347b);
    }

    private a c() {
        if (this.f38360o == null) {
            this.f38360o = p034c5.b.a(m(), this.f38347b.I(), d(), this.f38347b.H().j(), this.f38347b.H().v(), this.f38347b.H().c(), this.f38347b.H().d(), this.f38347b.m());
        }
        return this.f38360o;
    }

    private c i() {
        c cVarC;
        c cVarB;
        if (this.f38354i == null) {
            if (this.f38347b.s() != null) {
                this.f38354i = this.f38347b.s();
            } else {
                a aVarC = c();
                if (aVarC != null) {
                    cVarC = aVarC.c();
                    cVarB = aVarC.b();
                } else {
                    cVarC = null;
                    cVarB = null;
                }
                c cVarR = r();
                this.f38347b.p();
                this.f38354i = new p175m5.b(cVarC, cVarB, cVarR, n());
            }
        }
        return this.f38354i;
    }

    private d k() {
        if (this.f38355j == null) {
            if (this.f38347b.o() == null && this.f38347b.n() == null && this.f38347b.H().J()) {
                this.f38355j = new h(this.f38347b.H().m());
            } else {
                this.f38355j = new f(this.f38347b.H().m(), this.f38347b.H().x(), this.f38347b.o(), this.f38347b.n(), this.f38347b.H().F());
            }
        }
        return this.f38355j;
    }

    public static y l() {
        return (y) k.h(f38343q, "ImagePipelineFactory was not initialized!");
    }

    private C o() {
        if (this.f38356k == null) {
            this.f38356k = this.f38347b.H().p().a(this.f38347b.a(), this.f38347b.u().k(), i(), this.f38347b.i(), this.f38347b.F(), this.f38347b.A(), this.f38347b.H().B(), this.f38347b.I(), this.f38347b.u().i(this.f38347b.v()), this.f38347b.u().j(), e(), h(), this.f38349d, this.f38347b.z(), m(), this.f38347b.H().g(), this.f38347b.H().f(), this.f38347b.H().e(), this.f38347b.H().m(), f(), this.f38347b.H().l(), this.f38347b.H().u());
        }
        return this.f38356k;
    }

    private W p() {
        boolean zW = this.f38347b.H().w();
        if (this.f38357l == null) {
            this.f38357l = new W(this.f38347b.a().getApplicationContext().getContentResolver(), o(), this.f38347b.c(), this.f38347b.A(), this.f38347b.H().L(), this.f38346a, this.f38347b.F(), zW, this.f38347b.H().K(), this.f38347b.q(), k(), this.f38347b.H().E(), this.f38347b.H().C(), this.f38347b.H().a(), this.f38347b.B());
        }
        return this.f38357l;
    }

    public static synchronized void s(Context context) {
        try {
            if (b.d()) {
                b.a("ImagePipelineFactory#initialize");
            }
            t(C2582u.L(context).a());
            if (b.d()) {
                b.b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void t(InterfaceC2583v interfaceC2583v) {
        if (f38343q != null) {
            p146k4.a.E(f38342p, "ImagePipelineFactory has already been initialized! `ImagePipelineFactory.initialize(...)` should only be called once to avoid unexpected behavior.");
            if (f38345s) {
                return;
            }
        }
        f38343q = new y(interfaceC2583v);
    }

    public p189n5.a b(Context context) {
        a aVarC = c();
        if (aVarC == null) {
            return null;
        }
        return aVarC.a(context);
    }

    public p105h5.n d() {
        if (this.f38350e == null) {
            this.f38350e = this.f38347b.y().a(this.f38347b.r(), this.f38347b.E(), this.f38347b.h(), this.f38347b.H().r(), this.f38347b.H().q(), this.f38347b.l());
        }
        return this.f38350e;
    }

    public u e() {
        if (this.f38351f == null) {
            this.f38351f = v.a(d(), this.f38347b.C());
        }
        return this.f38351f;
    }

    public C2563a f() {
        return this.f38348c;
    }

    public p105h5.n g() {
        if (this.f38352g == null) {
            this.f38352g = r.a(this.f38347b.t(), this.f38347b.E(), this.f38347b.g());
        }
        return this.f38352g;
    }

    public u h() {
        if (this.f38353h == null) {
            this.f38353h = s.a(this.f38347b.d() != null ? this.f38347b.d() : g(), this.f38347b.C());
        }
        return this.f38353h;
    }

    public C2581t j() {
        if (f38344r == null) {
            f38344r = a();
        }
        return f38344r;
    }

    public p091g5.d m() {
        if (this.f38358m == null) {
            this.f38358m = p091g5.e.a(this.f38347b.u(), n(), f());
        }
        return this.f38358m;
    }

    public p259s5.d n() {
        if (this.f38359n == null) {
            this.f38359n = p259s5.e.a(this.f38347b.u(), this.f38347b.H().H(), this.f38347b.H().s(), this.f38347b.H().o());
        }
        return this.f38359n;
    }

    public p189n5.a q() {
        if (this.f38347b.H().A()) {
            return new p343y5.a();
        }
        return null;
    }

    public c r() {
        if (this.f38347b.H().A()) {
            return new p343y5.b(this.f38347b.a().getApplicationContext().getResources());
        }
        return null;
    }
}
