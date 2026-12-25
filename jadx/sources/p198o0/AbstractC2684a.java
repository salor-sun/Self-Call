package p198o0;

import Ma.D;
import Na.O;
import Z.e;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p026bb.p;
import p170m0.AbstractC2658a;
import p170m0.AbstractC2659b;
import p170m0.f;

/* JADX INFO: renamed from: o0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2684a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2686b f40185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f40186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f40187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f40188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f40189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f40190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f40191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private InterfaceC2686b f40192h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f40193i;

    /* JADX INFO: renamed from: o0.a$a, reason: collision with other inner class name */
    static final class C0536a extends p implements Function1 {
        C0536a() {
            super(1);
        }

        public final void a(InterfaceC2686b interfaceC2686b) {
            if (interfaceC2686b.o()) {
                if (interfaceC2686b.y().g()) {
                    interfaceC2686b.N();
                }
                Map map = interfaceC2686b.y().f40193i;
                AbstractC2684a abstractC2684a = AbstractC2684a.this;
                for (Map.Entry entry : map.entrySet()) {
                    abstractC2684a.c((AbstractC2658a) entry.getKey(), ((Number) entry.getValue()).intValue(), interfaceC2686b.S());
                }
                AbstractC2691d0 abstractC2691d0T2 = interfaceC2686b.S().t2();
                n.d(abstractC2691d0T2);
                while (!n.c(abstractC2691d0T2, AbstractC2684a.this.f().S())) {
                    Set<AbstractC2658a> setKeySet = AbstractC2684a.this.e(abstractC2691d0T2).keySet();
                    AbstractC2684a abstractC2684a2 = AbstractC2684a.this;
                    for (AbstractC2658a abstractC2658a : setKeySet) {
                        abstractC2684a2.c(abstractC2658a, abstractC2684a2.i(abstractC2691d0T2, abstractC2658a), abstractC2691d0T2);
                    }
                    abstractC2691d0T2 = abstractC2691d0T2.t2();
                    n.d(abstractC2691d0T2);
                }
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object c(Object obj) {
            a((InterfaceC2686b) obj);
            return D.f10906a;
        }
    }

    public /* synthetic */ AbstractC2684a(InterfaceC2686b interfaceC2686b, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC2686b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(AbstractC2658a abstractC2658a, int i10, AbstractC2691d0 abstractC2691d0) {
        float f10 = i10;
        long jE = e.e((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L));
        while (true) {
            jE = d(abstractC2691d0, jE);
            abstractC2691d0 = abstractC2691d0.t2();
            n.d(abstractC2691d0);
            if (n.c(abstractC2691d0, this.f40185a.S())) {
                break;
            } else if (e(abstractC2691d0).containsKey(abstractC2658a)) {
                float fI = i(abstractC2691d0, abstractC2658a);
                jE = e.e((((long) Float.floatToRawIntBits(fI)) << 32) | (((long) Float.floatToRawIntBits(fI)) & 4294967295L));
            }
        }
        int iRound = Math.round(abstractC2658a instanceof f ? Float.intBitsToFloat((int) (jE & 4294967295L)) : Float.intBitsToFloat((int) (jE >> 32)));
        Map map = this.f40193i;
        if (map.containsKey(abstractC2658a)) {
            iRound = AbstractC2659b.c(abstractC2658a, ((Number) O.j(this.f40193i, abstractC2658a)).intValue(), iRound);
        }
        map.put(abstractC2658a, Integer.valueOf(iRound));
    }

    protected abstract long d(AbstractC2691d0 abstractC2691d0, long j10);

    protected abstract Map e(AbstractC2691d0 abstractC2691d0);

    public final InterfaceC2686b f() {
        return this.f40185a;
    }

    public final boolean g() {
        return this.f40186b;
    }

    public final Map h() {
        return this.f40193i;
    }

    protected abstract int i(AbstractC2691d0 abstractC2691d0, AbstractC2658a abstractC2658a);

    public final boolean j() {
        return this.f40187c || this.f40189e || this.f40190f || this.f40191g;
    }

    public final boolean k() {
        o();
        return this.f40192h != null;
    }

    public final boolean l() {
        return this.f40188d;
    }

    public final void m() {
        this.f40186b = true;
        InterfaceC2686b interfaceC2686bI = this.f40185a.I();
        if (interfaceC2686bI == null) {
            return;
        }
        if (this.f40187c) {
            interfaceC2686bI.e0();
        } else if (this.f40189e || this.f40188d) {
            interfaceC2686bI.requestLayout();
        }
        if (this.f40190f) {
            this.f40185a.e0();
        }
        if (this.f40191g) {
            this.f40185a.requestLayout();
        }
        interfaceC2686bI.y().m();
    }

    public final void n() {
        this.f40193i.clear();
        this.f40185a.a0(new C0536a());
        this.f40193i.putAll(e(this.f40185a.S()));
        this.f40186b = false;
    }

    public final void o() {
        InterfaceC2686b interfaceC2686b;
        AbstractC2684a abstractC2684aY;
        AbstractC2684a abstractC2684aY2;
        if (j()) {
            interfaceC2686b = this.f40185a;
        } else {
            InterfaceC2686b interfaceC2686bI = this.f40185a.I();
            if (interfaceC2686bI == null) {
                return;
            }
            interfaceC2686b = interfaceC2686bI.y().f40192h;
            if (interfaceC2686b == null || !interfaceC2686b.y().j()) {
                InterfaceC2686b interfaceC2686b2 = this.f40192h;
                if (interfaceC2686b2 == null || interfaceC2686b2.y().j()) {
                    return;
                }
                InterfaceC2686b interfaceC2686bI2 = interfaceC2686b2.I();
                if (interfaceC2686bI2 != null && (abstractC2684aY2 = interfaceC2686bI2.y()) != null) {
                    abstractC2684aY2.o();
                }
                InterfaceC2686b interfaceC2686bI3 = interfaceC2686b2.I();
                interfaceC2686b = (interfaceC2686bI3 == null || (abstractC2684aY = interfaceC2686bI3.y()) == null) ? null : abstractC2684aY.f40192h;
            }
        }
        this.f40192h = interfaceC2686b;
    }

    public final void p() {
        this.f40186b = true;
        this.f40187c = false;
        this.f40189e = false;
        this.f40188d = false;
        this.f40190f = false;
        this.f40191g = false;
        this.f40192h = null;
    }

    public final void q(boolean z10) {
        this.f40189e = z10;
    }

    public final void r(boolean z10) {
        this.f40191g = z10;
    }

    public final void s(boolean z10) {
        this.f40190f = z10;
    }

    public final void t(boolean z10) {
        this.f40188d = z10;
    }

    public final void u(boolean z10) {
        this.f40187c = z10;
    }

    private AbstractC2684a(InterfaceC2686b interfaceC2686b) {
        this.f40185a = interfaceC2686b;
        this.f40186b = true;
        this.f40193i = new HashMap();
    }
}
