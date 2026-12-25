package G;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class O0 implements N0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f5694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC0873y f5695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0855s f5696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function2 f5697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f5698e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final InterfaceC0811d f5699f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f5700g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AtomicReference f5701h = new AtomicReference(P0.InitialPending);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private p225q.b0 f5702i = p225q.c0.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final O.o f5703j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C0840m1 f5704k;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5705a;

        static {
            int[] iArr = new int[P0.values().length];
            try {
                iArr[P0.InitialPending.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[P0.RecomposePending.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[P0.Recomposing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[P0.ApplyPending.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[P0.Applied.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[P0.Cancelled.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[P0.Invalid.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f5705a = iArr;
        }
    }

    public O0(B b10, AbstractC0873y abstractC0873y, C0855s c0855s, Set set, Function2 function2, boolean z10, InterfaceC0811d interfaceC0811d, Object obj) {
        this.f5694a = b10;
        this.f5695b = abstractC0873y;
        this.f5696c = c0855s;
        this.f5697d = function2;
        this.f5698e = z10;
        this.f5699f = interfaceC0811d;
        this.f5700g = obj;
        O.o oVar = new O.o();
        oVar.r(set, c0855s.M0());
        this.f5703j = oVar;
        this.f5704k = new C0840m1(interfaceC0811d.a());
    }

    private final void b() {
        synchronized (this.f5700g) {
            try {
                C0840m1 c0840m1 = this.f5704k;
                InterfaceC0811d interfaceC0811d = this.f5699f;
                p026bb.n.e(interfaceC0811d, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                c0840m1.l(interfaceC0811d, this.f5703j);
                this.f5703j.m();
                this.f5703j.n();
                this.f5703j.j();
                this.f5694a.U(null);
                Ma.D d10 = Ma.D.f10906a;
            } catch (Throwable th) {
                this.f5703j.j();
                this.f5694a.U(null);
                throw th;
            }
        }
    }

    private final void f() {
        P0 p10 = P0.RecomposePending;
        P0 p11 = P0.ApplyPending;
        if (p253s.G.a(this.f5701h, p10, p11)) {
            return;
        }
        S0.b("Unexpected state change from: " + p10 + " to: " + p11 + '.');
    }

    @Override // G.N0
    public boolean a(InterfaceC0872x1 interfaceC0872x1) throws Exception {
        try {
            switch (a.f5705a[((P0) this.f5701h.get()).ordinal()]) {
                case 1:
                    if (this.f5698e) {
                        this.f5696c.A1();
                    }
                    try {
                        this.f5702i = this.f5695b.b(this.f5694a, interfaceC0872x1, this.f5697d);
                        if (this.f5698e) {
                            this.f5696c.z0();
                        }
                        P0 p10 = P0.InitialPending;
                        P0 p11 = P0.RecomposePending;
                        if (!p253s.G.a(this.f5701h, p10, p11)) {
                            S0.b("Unexpected state change from: " + p10 + " to: " + p11 + '.');
                        }
                        if (this.f5702i.d()) {
                            f();
                        }
                        return isComplete();
                    } catch (Throwable th) {
                        if (this.f5698e) {
                            this.f5696c.z0();
                        }
                        throw th;
                    }
                case 2:
                    P0 p12 = P0.RecomposePending;
                    P0 p13 = P0.Recomposing;
                    if (!p253s.G.a(this.f5701h, p12, p13)) {
                        S0.b("Unexpected state change from: " + p12 + " to: " + p13 + '.');
                    }
                    try {
                        this.f5702i = this.f5695b.o(this.f5694a, interfaceC0872x1, this.f5702i);
                        if (!p253s.G.a(this.f5701h, p13, p12)) {
                            S0.b("Unexpected state change from: " + p13 + " to: " + p12 + '.');
                        }
                        if (this.f5702i.d()) {
                            f();
                        }
                        return isComplete();
                    } catch (Throwable th2) {
                        P0 p14 = P0.Recomposing;
                        P0 p15 = P0.RecomposePending;
                        if (!p253s.G.a(this.f5701h, p14, p15)) {
                            S0.b("Unexpected state change from: " + p14 + " to: " + p15 + '.');
                        }
                        throw th2;
                    }
                case 3:
                    AbstractC0867w.u("Recursive call to resume()");
                    throw new Ma.g();
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    throw new IllegalStateException("Pausable composition is complete and apply() should be applied");
                case 5:
                    throw new IllegalStateException("The paused composition has been applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 7:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                default:
                    throw new Ma.n();
            }
        } catch (Exception e10) {
            this.f5701h.set(P0.Invalid);
            throw e10;
        }
    }

    @Override // G.N0
    public void apply() throws Exception {
        try {
            switch (a.f5705a[((P0) this.f5701h.get()).ordinal()]) {
                case 1:
                case 2:
                case 3:
                    throw new IllegalStateException("The paused composition has not completed yet");
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    b();
                    P0 p10 = P0.ApplyPending;
                    P0 p11 = P0.Applied;
                    if (p253s.G.a(this.f5701h, p10, p11)) {
                        return;
                    }
                    S0.b("Unexpected state change from: " + p10 + " to: " + p11 + '.');
                    return;
                case 5:
                    throw new IllegalStateException("The paused composition has already been applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 7:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                default:
                    throw new Ma.n();
            }
        } catch (Exception e10) {
            this.f5701h.set(P0.Invalid);
            throw e10;
        }
    }

    public final C0840m1 c() {
        return this.f5704k;
    }

    @Override // G.N0
    public void cancel() {
        this.f5701h.set(P0.Cancelled);
        p225q.b0 b0VarO = this.f5703j.o();
        this.f5703j.j();
        this.f5694a.U(b0VarO);
    }

    public final O.o d() {
        return this.f5703j;
    }

    public final boolean e() {
        return this.f5701h.get() == P0.Recomposing;
    }

    public final void g() {
        Object obj = this.f5701h.get();
        P0 p10 = P0.RecomposePending;
        if (obj == p10) {
            return;
        }
        P0 p11 = P0.ApplyPending;
        if (p253s.G.a(this.f5701h, p11, p10)) {
            return;
        }
        S0.b("Unexpected state change from: " + p11 + " to: " + p10 + '.');
    }

    @Override // G.N0
    public boolean isComplete() {
        return ((P0) this.f5701h.get()).compareTo(P0.ApplyPending) >= 0;
    }
}
