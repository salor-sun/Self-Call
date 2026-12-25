package O;

import G.AbstractC0807b1;
import G.InterfaceC0838m;
import G.InterfaceC0869w1;
import G.Y0;
import Ma.D;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;
import p026bb.AbstractC1943a;
import p026bb.J;

/* JADX INFO: loaded from: classes.dex */
public final class f implements b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f11786q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f11787r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Object f11788s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Y0 f11789t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private List f11790u;

    /* synthetic */ class a extends AbstractC1943a implements Function2 {
        a(Object obj) {
            super(2, obj, f.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8);
        }

        public final void a(InterfaceC0838m interfaceC0838m, int i10) {
            ((f) this.f27331q).e(interfaceC0838m, i10);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
            a((InterfaceC0838m) obj, ((Number) obj2).intValue());
            return D.f10906a;
        }
    }

    public f(int i10, boolean z10, Object obj) {
        this.f11786q = i10;
        this.f11787r = z10;
        this.f11788s = obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D l(f fVar, Object obj, int i10, InterfaceC0838m interfaceC0838m, int i11) {
        fVar.f(obj, interfaceC0838m, AbstractC0807b1.a(i10) | 1);
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D m(f fVar, Object obj, Object obj2, int i10, InterfaceC0838m interfaceC0838m, int i11) {
        fVar.i(obj, obj2, interfaceC0838m, AbstractC0807b1.a(i10) | 1);
        return D.f10906a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final D n(f fVar, Object obj, Object obj2, Object obj3, int i10, InterfaceC0838m interfaceC0838m, int i11) {
        fVar.k(obj, obj2, obj3, interfaceC0838m, AbstractC0807b1.a(i10) | 1);
        return D.f10906a;
    }

    private final void o(InterfaceC0838m interfaceC0838m) {
        Y0 y0Z;
        if (!this.f11787r || (y0Z = interfaceC0838m.z()) == null) {
            return;
        }
        interfaceC0838m.F(y0Z);
        if (g.f(this.f11789t, y0Z)) {
            this.f11789t = y0Z;
            return;
        }
        List list = this.f11790u;
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            this.f11790u = arrayList;
            arrayList.add(y0Z);
            return;
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (g.f((Y0) list.get(i10), y0Z)) {
                list.set(i10, y0Z);
                return;
            }
        }
        list.add(y0Z);
    }

    private final void s() {
        if (this.f11787r) {
            Y0 y10 = this.f11789t;
            if (y10 != null) {
                y10.invalidate();
                this.f11789t = null;
            }
            List list = this.f11790u;
            if (list != null) {
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((Y0) list.get(i10)).invalidate();
                }
                list.clear();
            }
        }
    }

    @Override // p012ab.q
    public /* bridge */ /* synthetic */ Object B(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return k(obj, obj2, obj3, (InterfaceC0838m) obj4, ((Number) obj5).intValue());
    }

    public Object e(InterfaceC0838m interfaceC0838m, int i10) {
        InterfaceC0838m interfaceC0838mJ = interfaceC0838m.j(this.f11786q);
        o(interfaceC0838mJ);
        int iD = i10 | (interfaceC0838mJ.W(this) ? g.d(0) : g.g(0));
        Object obj = this.f11788s;
        p026bb.n.e(obj, "null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        Object objW = ((Function2) J.e(obj, 2)).w(interfaceC0838mJ, Integer.valueOf(iD));
        InterfaceC0869w1 interfaceC0869w1M = interfaceC0838mJ.m();
        if (interfaceC0869w1M != null) {
            interfaceC0869w1M.a(new a(this));
        }
        return objW;
    }

    public Object f(final Object obj, InterfaceC0838m interfaceC0838m, final int i10) {
        InterfaceC0838m interfaceC0838mJ = interfaceC0838m.j(this.f11786q);
        o(interfaceC0838mJ);
        int iD = interfaceC0838mJ.W(this) ? g.d(1) : g.g(1);
        Object obj2 = this.f11788s;
        p026bb.n.e(obj2, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        Object objR = ((p012ab.o) J.e(obj2, 3)).r(obj, interfaceC0838mJ, Integer.valueOf(iD | i10));
        InterfaceC0869w1 interfaceC0869w1M = interfaceC0838mJ.m();
        if (interfaceC0869w1M != null) {
            interfaceC0869w1M.a(new Function2() { // from class: O.d
                @Override // kotlin.jvm.functions.Function2
                public final Object w(Object obj3, Object obj4) {
                    return f.l(this.f11779q, obj, i10, (InterfaceC0838m) obj3, ((Integer) obj4).intValue());
                }
            });
        }
        return objR;
    }

    @Override // p012ab.p
    public /* bridge */ /* synthetic */ Object g(Object obj, Object obj2, Object obj3, Object obj4) {
        return i(obj, obj2, (InterfaceC0838m) obj3, ((Number) obj4).intValue());
    }

    public Object i(final Object obj, final Object obj2, InterfaceC0838m interfaceC0838m, final int i10) {
        InterfaceC0838m interfaceC0838mJ = interfaceC0838m.j(this.f11786q);
        o(interfaceC0838mJ);
        int iD = interfaceC0838mJ.W(this) ? g.d(2) : g.g(2);
        Object obj3 = this.f11788s;
        p026bb.n.e(obj3, "null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        Object objG = ((p012ab.p) J.e(obj3, 4)).g(obj, obj2, interfaceC0838mJ, Integer.valueOf(iD | i10));
        InterfaceC0869w1 interfaceC0869w1M = interfaceC0838mJ.m();
        if (interfaceC0869w1M != null) {
            interfaceC0869w1M.a(new Function2() { // from class: O.e
                @Override // kotlin.jvm.functions.Function2
                public final Object w(Object obj4, Object obj5) {
                    return f.m(this.f11782q, obj, obj2, i10, (InterfaceC0838m) obj4, ((Integer) obj5).intValue());
                }
            });
        }
        return objG;
    }

    public Object k(final Object obj, final Object obj2, final Object obj3, InterfaceC0838m interfaceC0838m, final int i10) {
        InterfaceC0838m interfaceC0838mJ = interfaceC0838m.j(this.f11786q);
        o(interfaceC0838mJ);
        int iD = interfaceC0838mJ.W(this) ? g.d(3) : g.g(3);
        Object obj4 = this.f11788s;
        p026bb.n.e(obj4, "null cannot be cast to non-null type kotlin.Function5<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"p3\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>");
        Object objB = ((p012ab.q) J.e(obj4, 5)).B(obj, obj2, obj3, interfaceC0838mJ, Integer.valueOf(iD | i10));
        InterfaceC0869w1 interfaceC0869w1M = interfaceC0838mJ.m();
        if (interfaceC0869w1M != null) {
            interfaceC0869w1M.a(new Function2() { // from class: O.c
                @Override // kotlin.jvm.functions.Function2
                public final Object w(Object obj5, Object obj6) {
                    return f.n(this.f11774q, obj, obj2, obj3, i10, (InterfaceC0838m) obj5, ((Integer) obj6).intValue());
                }
            });
        }
        return objB;
    }

    @Override // p012ab.o
    public /* bridge */ /* synthetic */ Object r(Object obj, Object obj2, Object obj3) {
        return f(obj, (InterfaceC0838m) obj2, ((Number) obj3).intValue());
    }

    public final void t(Object obj) {
        if (p026bb.n.c(this.f11788s, obj)) {
            return;
        }
        boolean z10 = this.f11788s == null;
        this.f11788s = obj;
        if (z10) {
            return;
        }
        s();
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object w(Object obj, Object obj2) {
        return e((InterfaceC0838m) obj, ((Number) obj2).intValue());
    }
}
