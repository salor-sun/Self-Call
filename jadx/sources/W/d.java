package W;

import K0.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.D;
import p026bb.n;
import p026bb.p;
import p026bb.z;
import p198o0.AbstractC2703k;
import p198o0.C;
import p198o0.E0;
import p198o0.F0;
import p198o0.G0;
import p198o0.InterfaceC2702j;

/* JADX INFO: loaded from: classes.dex */
public final class d extends androidx.compose.ui.e.c implements F0, InterfaceC2702j, f, C {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final a f18121K = new a(null);

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final int f18122L = 8;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private Function2 f18123E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final Function1 f18124F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Object f18125G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private d f18126H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private f f18127I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f18128J;

    private static final class a {

        /* JADX INFO: renamed from: W.d$a$a, reason: collision with other inner class name */
        private static final class C0261a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0261a f18129a = new C0261a();

            private C0261a() {
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static final class b extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ W.b f18130r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ d f18131s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ z f18132t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(W.b bVar, d dVar, z zVar) {
            super(1);
            this.f18130r = bVar;
            this.f18131s = dVar;
            this.f18132t = zVar;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final E0 c(d dVar) {
            if (!dVar.t1()) {
                return E0.SkipSubtreeAndContinueTraversal;
            }
            if (!(dVar.f18127I == null)) {
                p156l0.a.b("DragAndDropTarget self reference must be null at the start of a drag and drop session");
            }
            Function1 function1 = dVar.f18124F;
            dVar.f18127I = function1 != null ? (f) function1.c(this.f18130r) : null;
            boolean z10 = dVar.f18127I != null;
            if (z10) {
                this.f18131s.S1().a(dVar);
            }
            z zVar = this.f18132t;
            zVar.f27359q = zVar.f27359q || z10;
            return E0.ContinueTraversal;
        }
    }

    static final class c extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ W.b f18133r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(W.b bVar) {
            super(1);
            this.f18133r = bVar;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final E0 c(d dVar) {
            if (!dVar.e0().t1()) {
                return E0.SkipSubtreeAndContinueTraversal;
            }
            f fVar = dVar.f18127I;
            if (fVar != null) {
                fVar.Q0(this.f18133r);
            }
            dVar.f18127I = null;
            dVar.f18126H = null;
            return E0.ContinueTraversal;
        }
    }

    /* JADX INFO: renamed from: W.d$d, reason: collision with other inner class name */
    public static final class C0262d extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ D f18134r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ d f18135s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ W.b f18136t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0262d(D d10, d dVar, W.b bVar) {
            super(1);
            this.f18134r = d10;
            this.f18135s = dVar;
            this.f18136t = bVar;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final E0 c(F0 f10) {
            d dVar = (d) f10;
            if (!this.f18135s.S1().b(dVar) || !e.d(dVar, h.a(this.f18136t))) {
                return E0.ContinueTraversal;
            }
            this.f18134r.f27317q = f10;
            return E0.CancelTraversal;
        }
    }

    public /* synthetic */ d(Function2 function2, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : function2, (i10 & 2) != 0 ? null : function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final W.c S1() {
        return AbstractC2703k.m(this).getDragAndDropManager();
    }

    @Override // W.f
    public boolean C0(W.b bVar) {
        d dVar = this.f18126H;
        if (dVar != null) {
            return dVar.C0(bVar);
        }
        f fVar = this.f18127I;
        if (fVar != null) {
            return fVar.C0(bVar);
        }
        return false;
    }

    @Override // p198o0.F0
    public Object I() {
        return this.f18125G;
    }

    @Override // p198o0.C
    public void L(long j10) {
        this.f18128J = j10;
    }

    public boolean M1(W.b bVar) {
        z zVar = new z();
        e.f(this, new b(bVar, this, zVar));
        return zVar.f27359q;
    }

    @Override // W.f
    public void Q0(W.b bVar) {
        e.f(this, new c(bVar));
    }

    public final long T1() {
        return this.f18128J;
    }

    @Override // W.f
    public void U(W.b bVar) {
        F0 f10;
        d dVar;
        d dVar2 = this.f18126H;
        if (dVar2 == null || !e.d(dVar2, h.a(bVar))) {
            if (e0().t1()) {
                D d10 = new D();
                G0.d(this, new C0262d(d10, this, bVar));
                f10 = (F0) d10.f27317q;
            } else {
                f10 = null;
            }
            dVar = (d) f10;
        } else {
            dVar = dVar2;
        }
        if (dVar != null && dVar2 == null) {
            e.e(dVar, bVar);
            f fVar = this.f18127I;
            if (fVar != null) {
                fVar.a0(bVar);
            }
        } else if (dVar == null && dVar2 != null) {
            f fVar2 = this.f18127I;
            if (fVar2 != null) {
                e.e(fVar2, bVar);
            }
            dVar2.a0(bVar);
        } else if (!n.c(dVar, dVar2)) {
            if (dVar != null) {
                e.e(dVar, bVar);
            }
            if (dVar2 != null) {
                dVar2.a0(bVar);
            }
        } else if (dVar != null) {
            dVar.U(bVar);
        } else {
            f fVar3 = this.f18127I;
            if (fVar3 != null) {
                fVar3.U(bVar);
            }
        }
        this.f18126H = dVar;
    }

    @Override // W.f
    public void a0(W.b bVar) {
        f fVar = this.f18127I;
        if (fVar != null) {
            fVar.a0(bVar);
        }
        d dVar = this.f18126H;
        if (dVar != null) {
            dVar.a0(bVar);
        }
        this.f18126H = null;
    }

    @Override // W.f
    public void c1(W.b bVar) {
        f fVar = this.f18127I;
        if (fVar != null) {
            fVar.c1(bVar);
            return;
        }
        d dVar = this.f18126H;
        if (dVar != null) {
            dVar.c1(bVar);
        }
    }

    @Override // W.f
    public void l0(W.b bVar) {
        f fVar = this.f18127I;
        if (fVar != null) {
            fVar.l0(bVar);
            return;
        }
        d dVar = this.f18126H;
        if (dVar != null) {
            dVar.l0(bVar);
        }
    }

    @Override // androidx.compose.ui.e.c
    public void x1() {
        this.f18127I = null;
        this.f18126H = null;
    }

    public d(Function2 function2, Function1 function1) {
        this.f18123E = function2;
        this.f18124F = function1;
        this.f18125G = a.C0261a.f18129a;
        this.f18128J = r.f8097b.a();
    }
}
