package p114i0;

import androidx.compose.ui.e;
import androidx.compose.ui.platform.AbstractC1716q0;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.D;
import p026bb.n;
import p026bb.p;
import p026bb.z;
import p198o0.AbstractC2700i;
import p198o0.AbstractC2710s;
import p198o0.C0;
import p198o0.E0;
import p198o0.F0;
import p198o0.G0;
import p198o0.InterfaceC2698h;
import p198o0.t0;

/* JADX INFO: renamed from: i0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2510f extends e.c implements F0, t0, InterfaceC2698h {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private x f37462E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private boolean f37463F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f37464G;

    /* JADX INFO: renamed from: i0.f$a */
    static final class a extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ D f37465r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(D d10) {
            super(1);
            this.f37465r = d10;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean c(AbstractC2510f abstractC2510f) {
            if (this.f37465r.f27317q == null && abstractC2510f.f37464G) {
                this.f37465r.f27317q = abstractC2510f;
            } else if (this.f37465r.f27317q != null && abstractC2510f.U1() && abstractC2510f.f37464G) {
                this.f37465r.f27317q = abstractC2510f;
            }
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: i0.f$b */
    static final class b extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ z f37466r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(z zVar) {
            super(1);
            this.f37466r = zVar;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final E0 c(AbstractC2510f abstractC2510f) {
            if (!abstractC2510f.f37464G) {
                return E0.ContinueTraversal;
            }
            this.f37466r.f27359q = false;
            return E0.CancelTraversal;
        }
    }

    /* JADX INFO: renamed from: i0.f$c */
    static final class c extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ D f37467r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(D d10) {
            super(1);
            this.f37467r = d10;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final E0 c(AbstractC2510f abstractC2510f) {
            E0 e10 = E0.ContinueTraversal;
            if (abstractC2510f.f37464G) {
                this.f37467r.f27317q = abstractC2510f;
                if (abstractC2510f.U1()) {
                    return E0.SkipSubtreeAndContinueTraversal;
                }
            }
            return e10;
        }
    }

    /* JADX INFO: renamed from: i0.f$d */
    static final class d extends p implements Function1 {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ D f37468r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(D d10) {
            super(1);
            this.f37468r = d10;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean c(AbstractC2510f abstractC2510f) {
            if (abstractC2510f.U1() && abstractC2510f.f37464G) {
                this.f37468r.f27317q = abstractC2510f;
            }
            return Boolean.TRUE;
        }
    }

    public /* synthetic */ AbstractC2510f(x xVar, boolean z10, AbstractC2710s abstractC2710s, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(xVar, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? null : abstractC2710s);
    }

    private final void N1() {
        x xVar;
        AbstractC2510f abstractC2510fT1 = T1();
        if (abstractC2510fT1 == null || (xVar = abstractC2510fT1.f37462E) == null) {
            xVar = this.f37462E;
        }
        O1(xVar);
    }

    private final void P1() {
        D d10 = new D();
        G0.c(this, new a(d10));
        AbstractC2510f abstractC2510f = (AbstractC2510f) d10.f27317q;
        if (abstractC2510f != null) {
            abstractC2510f.N1();
        } else {
            O1(null);
        }
    }

    private final void Q1() {
        AbstractC2510f abstractC2510fS1;
        if (this.f37464G) {
            if (this.f37463F || (abstractC2510fS1 = S1()) == null) {
                abstractC2510fS1 = this;
            }
            abstractC2510fS1.N1();
        }
    }

    private final void R1() {
        z zVar = new z();
        zVar.f27359q = true;
        if (!this.f37463F) {
            G0.d(this, new b(zVar));
        }
        if (zVar.f27359q) {
            N1();
        }
    }

    private final AbstractC2510f S1() {
        D d10 = new D();
        G0.d(this, new c(d10));
        return (AbstractC2510f) d10.f27317q;
    }

    private final AbstractC2510f T1() {
        D d10 = new D();
        G0.c(this, new d(d10));
        return (AbstractC2510f) d10.f27317q;
    }

    private final void X1() {
        this.f37464G = true;
        R1();
    }

    private final void Y1() {
        if (this.f37464G) {
            this.f37464G = false;
            if (t1()) {
                P1();
            }
        }
    }

    @Override // p198o0.t0
    public void I0(C2521q c2521q, EnumC2522s enumC2522s, long j10) {
        if (enumC2522s == EnumC2522s.Main) {
            List listC = c2521q.c();
            int size = listC.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (W1(((C) listC.get(i10)).m())) {
                    int iF = c2521q.f();
                    u.a aVar = u.f37500a;
                    if (u.i(iF, aVar.a())) {
                        X1();
                        return;
                    } else {
                        if (u.i(c2521q.f(), aVar.b())) {
                            Y1();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    @Override // p198o0.t0
    public void J0() {
        Y1();
    }

    public abstract void O1(x xVar);

    public final boolean U1() {
        return this.f37463F;
    }

    protected final z V1() {
        return (z) AbstractC2700i.a(this, AbstractC1716q0.i());
    }

    public abstract boolean W1(int i10);

    public final void Z1(x xVar) {
        if (n.c(this.f37462E, xVar)) {
            return;
        }
        this.f37462E = xVar;
        if (this.f37464G) {
            R1();
        }
    }

    public final void a2(boolean z10) {
        if (this.f37463F != z10) {
            this.f37463F = z10;
            if (z10) {
                if (this.f37464G) {
                    N1();
                }
            } else if (this.f37464G) {
                Q1();
            }
        }
    }

    @Override // p198o0.t0
    public long v0() {
        return C0.f39950a.b();
    }

    @Override // androidx.compose.ui.e.c
    public void x1() {
        Y1();
        super.x1();
    }

    public AbstractC2510f(x xVar, boolean z10, AbstractC2710s abstractC2710s) {
        this.f37462E = xVar;
        this.f37463F = z10;
    }
}
