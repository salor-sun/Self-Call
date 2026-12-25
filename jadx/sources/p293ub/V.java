package p293ub;

import Ma.j;
import Na.AbstractC1199u;
import Qb.f;
import Wb.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p126ic.G0;
import p126ic.S;
import p251rb.AbstractC2945t;
import p251rb.AbstractC2946u;
import p251rb.InterfaceC2927a;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2941o;
import p251rb.h0;
import p251rb.t0;
import p265sb.h;

/* JADX INFO: loaded from: classes2.dex */
public class V extends X implements t0 {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final a f43931B = new a(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final t0 f43932A;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f43933v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f43934w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f43935x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final boolean f43936y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final S f43937z;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final V a(InterfaceC2927a interfaceC2927a, t0 t0Var, int i10, h hVar, f fVar, S s10, boolean z10, boolean z11, boolean z12, S s11, h0 h0Var, p012ab.a aVar) {
            n.g(interfaceC2927a, "containingDeclaration");
            n.g(hVar, "annotations");
            n.g(fVar, "name");
            n.g(s10, "outType");
            n.g(h0Var, "source");
            return aVar == null ? new V(interfaceC2927a, t0Var, i10, hVar, fVar, s10, z10, z11, z12, s11, h0Var) : new b(interfaceC2927a, t0Var, i10, hVar, fVar, s10, z10, z11, z12, s11, h0Var, aVar);
        }

        private a() {
        }
    }

    public static final class b extends V {

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        private final Lazy f43938C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC2927a interfaceC2927a, t0 t0Var, int i10, h hVar, f fVar, S s10, boolean z10, boolean z11, boolean z12, S s11, h0 h0Var, p012ab.a aVar) {
            super(interfaceC2927a, t0Var, i10, hVar, fVar, s10, z10, z11, z12, s11, h0Var);
            n.g(interfaceC2927a, "containingDeclaration");
            n.g(hVar, "annotations");
            n.g(fVar, "name");
            n.g(s10, "outType");
            n.g(h0Var, "source");
            n.g(aVar, "destructuringVariables");
            this.f43938C = j.b(aVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List V0(b bVar) {
            return bVar.W0();
        }

        public final List W0() {
            return (List) this.f43938C.getValue();
        }

        @Override // p293ub.V, p251rb.t0
        public t0 z0(InterfaceC2927a interfaceC2927a, f fVar, int i10) {
            n.g(interfaceC2927a, "newOwner");
            n.g(fVar, "newName");
            h annotations = getAnnotations();
            n.f(annotations, "<get-annotations>(...)");
            S type = getType();
            n.f(type, "getType(...)");
            boolean zF0 = F0();
            boolean zU0 = u0();
            boolean zT0 = t0();
            S sY0 = y0();
            h0 h0Var = h0.f42540a;
            n.f(h0Var, "NO_SOURCE");
            return new b(interfaceC2927a, null, i10, annotations, fVar, type, zF0, zU0, zT0, sY0, h0Var, new W(this));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(InterfaceC2927a interfaceC2927a, t0 t0Var, int i10, h hVar, f fVar, S s10, boolean z10, boolean z11, boolean z12, S s11, h0 h0Var) {
        super(interfaceC2927a, hVar, fVar, s10, h0Var);
        n.g(interfaceC2927a, "containingDeclaration");
        n.g(hVar, "annotations");
        n.g(fVar, "name");
        n.g(s10, "outType");
        n.g(h0Var, "source");
        this.f43933v = i10;
        this.f43934w = z10;
        this.f43935x = z11;
        this.f43936y = z12;
        this.f43937z = s11;
        this.f43932A = t0Var == null ? this : t0Var;
    }

    public static final V R0(InterfaceC2927a interfaceC2927a, t0 t0Var, int i10, h hVar, f fVar, S s10, boolean z10, boolean z11, boolean z12, S s11, h0 h0Var, p012ab.a aVar) {
        return f43931B.a(interfaceC2927a, t0Var, i10, hVar, fVar, s10, z10, z11, z12, s11, h0Var, aVar);
    }

    @Override // p251rb.t0
    public boolean F0() {
        if (!this.f43934w) {
            return false;
        }
        InterfaceC2927a interfaceC2927aB = b();
        n.e(interfaceC2927aB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableMemberDescriptor");
        return ((InterfaceC2928b) interfaceC2927aB).l().a();
    }

    @Override // p251rb.u0
    public boolean S() {
        return false;
    }

    public Void S0() {
        return null;
    }

    @Override // p251rb.j0
    /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
    public t0 c(G0 g10) {
        n.g(g10, "substitutor");
        if (g10.k()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    @Override // p251rb.InterfaceC2939m
    public Object U(InterfaceC2941o interfaceC2941o, Object obj) {
        n.g(interfaceC2941o, "visitor");
        return interfaceC2941o.m(this, obj);
    }

    @Override // p251rb.InterfaceC2927a
    public Collection d() {
        Collection collectionD = b().d();
        n.f(collectionD, "getOverriddenDescriptors(...)");
        Collection collection = collectionD;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(collection, 10));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((t0) ((InterfaceC2927a) it.next()).k().get(getIndex()));
        }
        return arrayList;
    }

    @Override // p251rb.InterfaceC2943q
    public AbstractC2946u g() {
        AbstractC2946u abstractC2946u = AbstractC2945t.f42553f;
        n.f(abstractC2946u, "LOCAL");
        return abstractC2946u;
    }

    @Override // p251rb.t0
    public int getIndex() {
        return this.f43933v;
    }

    @Override // p251rb.u0
    public /* bridge */ /* synthetic */ g s0() {
        return (g) S0();
    }

    @Override // p251rb.t0
    public boolean t0() {
        return this.f43936y;
    }

    @Override // p251rb.t0
    public boolean u0() {
        return this.f43935x;
    }

    @Override // p251rb.t0
    public S y0() {
        return this.f43937z;
    }

    @Override // p251rb.t0
    public t0 z0(InterfaceC2927a interfaceC2927a, f fVar, int i10) {
        n.g(interfaceC2927a, "newOwner");
        n.g(fVar, "newName");
        h annotations = getAnnotations();
        n.f(annotations, "<get-annotations>(...)");
        S type = getType();
        n.f(type, "getType(...)");
        boolean zF0 = F0();
        boolean zU0 = u0();
        boolean zT0 = t0();
        S sY0 = y0();
        h0 h0Var = h0.f42540a;
        n.f(h0Var, "NO_SOURCE");
        return new V(interfaceC2927a, null, i10, annotations, fVar, type, zF0, zU0, zT0, sY0, h0Var);
    }

    @Override // p293ub.AbstractC3023n, p251rb.InterfaceC2939m
    public InterfaceC2927a b() {
        InterfaceC2939m interfaceC2939mB = super.b();
        n.e(interfaceC2939mB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        return (InterfaceC2927a) interfaceC2939mB;
    }

    @Override // p293ub.AbstractC3023n, p293ub.AbstractC3022m, p251rb.InterfaceC2939m
    public t0 a() {
        t0 t0Var = this.f43932A;
        return t0Var == this ? this : t0Var.a();
    }
}
