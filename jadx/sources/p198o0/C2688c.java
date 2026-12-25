package p198o0;

import Ma.D;
import Y.d;
import Y.k;
import Y.m;
import android.support.v4.media.session.b;
import androidx.compose.ui.e;
import androidx.compose.ui.focus.f;
import androidx.compose.ui.layout.j;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.HashSet;
import p026bb.n;
import p026bb.p;
import p029c0.c;
import p114i0.C2521q;
import p114i0.EnumC2522s;
import p170m0.i;
import p170m0.r;
import p170m0.t;
import p170m0.v;
import p184n0.g;
import p184n0.h;
import p296v0.C;
import p296v0.l;
import p296v0.q;

/* JADX INFO: renamed from: o0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2688c extends e.c implements D, InterfaceC2711t, x0, t0, g, q0, C, InterfaceC2713v, d, k, m, o0 {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private e.b f40211E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f40212F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private p184n0.a f40213G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private HashSet f40214H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private i f40215I;

    /* JADX INFO: renamed from: o0.c$a */
    static final class a extends p implements p012ab.a {
        a() {
            super(0);
        }

        public final void a() {
            e.b bVarM1 = C2688c.this.M1();
            n.e(bVarM1, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
            b.a(bVarM1);
            throw null;
        }

        @Override // p012ab.a
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return D.f10906a;
        }
    }

    public C2688c(e.b bVar) {
        H1(AbstractC2697g0.f(bVar));
        this.f40211E = bVar;
        this.f40212F = true;
        this.f40214H = new HashSet();
    }

    private final void N1(boolean z10) {
        if (!t1()) {
            p156l0.a.b("initializeModifier called on unattached node");
        }
        AbstractC2695f0.a(32);
        o1();
        if ((AbstractC2695f0.a(4) & o1()) != 0 && !z10) {
            G.a(this);
        }
        if ((AbstractC2695f0.a(2) & o1()) != 0) {
            if (AbstractC2690d.c(this)) {
                AbstractC2691d0 abstractC2691d0L1 = l1();
                n.d(abstractC2691d0L1);
                ((E) abstractC2691d0L1).q3(this);
                abstractC2691d0L1.I2();
            }
            if (!z10) {
                G.a(this);
                AbstractC2703k.l(this).N0();
            }
        }
        AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        o1();
        AbstractC2695f0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER);
        o1();
        AbstractC2695f0.a(16);
        o1();
        if ((AbstractC2695f0.a(8) & o1()) != 0) {
            AbstractC2703k.m(this).D();
        }
    }

    private final void Q1() {
        if (!t1()) {
            p156l0.a.b("unInitializeModifier called on unattached node");
        }
        AbstractC2695f0.a(32);
        o1();
        if ((AbstractC2695f0.a(8) & o1()) != 0) {
            AbstractC2703k.m(this).D();
        }
    }

    @Override // Y.k
    public void B0(f fVar) {
        e.b bVar = this.f40211E;
        p156l0.a.b("applyFocusProperties called on wrong node");
        b.a(bVar);
        new Y.i(fVar);
        throw null;
    }

    @Override // p198o0.t0
    public void I0(C2521q c2521q, EnumC2522s enumC2522s, long j10) {
        e.b bVar = this.f40211E;
        n.e(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        b.a(bVar);
        throw null;
    }

    @Override // p198o0.t0
    public void J0() {
        e.b bVar = this.f40211E;
        n.e(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        b.a(bVar);
        throw null;
    }

    @Override // p198o0.InterfaceC2713v
    public void K(i iVar) {
        e.b bVar = this.f40211E;
        n.e(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        b.a(bVar);
        throw null;
    }

    @Override // p198o0.InterfaceC2711t
    public void K0() {
        this.f40212F = true;
        AbstractC2712u.a(this);
    }

    public final e.b M1() {
        return this.f40211E;
    }

    @Override // p198o0.C
    public void N0(i iVar) {
        this.f40215I = iVar;
    }

    public final void O1() {
        this.f40212F = true;
        AbstractC2712u.a(this);
    }

    @Override // p198o0.x0
    public void P(C c10) {
        e.b bVar = this.f40211E;
        n.e(bVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        l lVarD = ((q) bVar).d();
        n.e(c10, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        ((l) c10).b(lVarD);
    }

    public final void P1(e.b bVar) {
        if (t1()) {
            Q1();
        }
        this.f40211E = bVar;
        H1(AbstractC2697g0.f(bVar));
        if (t1()) {
            N1(false);
        }
    }

    public final void R1() {
        if (t1()) {
            this.f40214H.clear();
            AbstractC2703k.m(this).getSnapshotObserver().h(this, AbstractC2690d.f40220c, new a());
        }
    }

    @Override // p198o0.t0
    public boolean V() {
        e.b bVar = this.f40211E;
        n.e(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        b.a(bVar);
        throw null;
    }

    @Override // p184n0.g
    public p184n0.f Y() {
        return h.a();
    }

    @Override // p198o0.t0
    public boolean Y0() {
        e.b bVar = this.f40211E;
        n.e(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        b.a(bVar);
        throw null;
    }

    @Override // p198o0.D
    public t d0(j jVar, r rVar, long j10) {
        e.b bVar = this.f40211E;
        n.e(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        b.a(bVar);
        throw null;
    }

    @Override // p198o0.InterfaceC2711t
    public void o(c cVar) {
        e.b bVar = this.f40211E;
        n.e(bVar, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        ((X.c) bVar).o(cVar);
    }

    @Override // Y.d
    public void t0(Y.n nVar) {
        e.b bVar = this.f40211E;
        p156l0.a.b("onFocusEvent called on wrong node");
        b.a(bVar);
        throw null;
    }

    public String toString() {
        return this.f40211E.toString();
    }

    @Override // androidx.compose.ui.e.c
    public void w1() {
        N1(true);
    }

    @Override // androidx.compose.ui.e.c
    public void x1() {
        Q1();
    }

    @Override // p198o0.q0
    public Object y(K0.d dVar, Object obj) {
        e.b bVar = this.f40211E;
        n.e(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        return ((v) bVar).y(dVar, obj);
    }

    @Override // p198o0.o0
    public boolean y0() {
        return t1();
    }

    @Override // p198o0.InterfaceC2702j, p198o0.t0
    public void a() {
    }

    @Override // p198o0.C
    public void L(long j10) {
    }
}
