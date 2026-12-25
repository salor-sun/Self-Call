package p224pc;

import Na.AbstractC1199u;
import Qb.b;
import Qb.f;
import Ub.k;
import Yb.e;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p041cc.g;
import p126ic.AbstractC2530d0;
import p126ic.S;
import p196nc.d;
import p209ob.i;
import p251rb.AbstractC2944s;
import p251rb.AbstractC2950y;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2951z;
import p251rb.c0;
import p251rb.l0;
import p251rb.t0;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f41563a = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f41564b;

    static {
        f fVar = t.f41608k;
        k.b bVar = k.b.f41552b;
        h hVar = new h(fVar, new f[]{bVar, new A.a(1)}, (Function1) null, 4, (DefaultConstructorMarker) null);
        h hVar2 = new h(t.f41609l, new f[]{bVar, new A.a(2)}, p.f41560q);
        f fVar2 = t.f41593b;
        m mVar = m.f41554a;
        A.a aVar = new A.a(2);
        j jVar = j.f41548a;
        h hVar3 = new h(fVar2, new f[]{bVar, mVar, aVar, jVar}, (Function1) null, 4, (DefaultConstructorMarker) null);
        h hVar4 = new h(t.f41595c, new f[]{bVar, mVar, new A.a(3), jVar}, (Function1) null, 4, (DefaultConstructorMarker) null);
        h hVar5 = new h(t.f41597d, new f[]{bVar, mVar, new A.b(2), jVar}, (Function1) null, 4, (DefaultConstructorMarker) null);
        h hVar6 = new h(t.f41606i, new f[]{bVar}, (Function1) null, 4, (DefaultConstructorMarker) null);
        f fVar3 = t.f41605h;
        A.d dVar = A.d.f41527b;
        v.a aVar2 = v.a.f41628d;
        h hVar7 = new h(fVar3, new f[]{bVar, dVar, mVar, aVar2}, (Function1) null, 4, (DefaultConstructorMarker) null);
        f fVar4 = t.f41607j;
        A.c cVar = A.c.f41526b;
        f41564b = AbstractC1199u.o(hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, new h(fVar4, new f[]{bVar, cVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(t.f41610m, new f[]{bVar, cVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(t.f41611n, new f[]{bVar, cVar, aVar2}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(t.f41572H, new f[]{bVar, dVar, mVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(t.f41573I, new f[]{bVar, dVar, mVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(t.f41599e, new f[]{k.a.f41551b}, q.f41561q), new h(t.f41603g, new f[]{bVar, v.b.f41629d, dVar, mVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(t.f41588X, new f[]{bVar, dVar, mVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(t.f41587W, new f[]{bVar, cVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(AbstractC1199u.o(t.f41621x, t.f41622y), new f[]{bVar}, r.f41562q), new h(t.f41596c0, new f[]{bVar, v.c.f41630d, dVar, mVar}, (Function1) null, 4, (DefaultConstructorMarker) null), new h(t.f41613p, new f[]{bVar, cVar}, (Function1) null, 4, (DefaultConstructorMarker) null));
    }

    private s() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(InterfaceC2951z interfaceC2951z) {
        n.g(interfaceC2951z, "$this$Checks");
        List listK = interfaceC2951z.k();
        n.f(listK, "getValueParameters(...)");
        t0 t0Var = (t0) AbstractC1199u.x0(listK);
        boolean z10 = false;
        if (t0Var != null && !e.f(t0Var) && t0Var.y0() == null) {
            z10 = true;
        }
        if (z10) {
            return null;
        }
        return "last parameter should not have a default value or be a vararg";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x004e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    public static final String g(InterfaceC2951z interfaceC2951z) {
        boolean z10;
        n.g(interfaceC2951z, "$this$Checks");
        InterfaceC2939m interfaceC2939mB = interfaceC2951z.b();
        n.f(interfaceC2939mB, "getContainingDeclaration(...)");
        if (h(interfaceC2939mB)) {
            z10 = true;
        } else {
            Collection collectionD = interfaceC2951z.d();
            n.f(collectionD, "getOverriddenDescriptors(...)");
            Collection collection = collectionD;
            if (!collection.isEmpty()) {
                Iterator it = collection.iterator();
                while (true) {
                    if (it.hasNext()) {
                        InterfaceC2939m interfaceC2939mB2 = ((InterfaceC2951z) it.next()).b();
                        n.f(interfaceC2939mB2, "getContainingDeclaration(...)");
                        if (h(interfaceC2939mB2)) {
                        }
                    } else if (AbstractC2944s.c(interfaceC2951z)) {
                        z10 = false;
                    }
                    z10 = true;
                }
            } else if (AbstractC2944s.c(interfaceC2951z)) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        if (z10) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("must override ''equals()'' in Any");
        InterfaceC2939m interfaceC2939mB3 = interfaceC2951z.b();
        n.f(interfaceC2939mB3, "getContainingDeclaration(...)");
        if (k.g(interfaceC2939mB3)) {
            Tb.n nVar = Tb.n.f16888j;
            InterfaceC2939m interfaceC2939mB4 = interfaceC2951z.b();
            n.e(interfaceC2939mB4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            AbstractC2530d0 abstractC2530d0R = ((InterfaceC2931e) interfaceC2939mB4).r();
            n.f(abstractC2530d0R, "getDefaultType(...)");
            sb2.append(" or define ''equals(other: " + nVar.S(d.D(abstractC2530d0R)) + "): Boolean''");
        }
        return sb2.toString();
    }

    private static final boolean h(InterfaceC2939m interfaceC2939m) {
        return (interfaceC2939m instanceof InterfaceC2931e) && i.b0((InterfaceC2931e) interfaceC2939m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String i(InterfaceC2951z interfaceC2951z) {
        boolean zW;
        n.g(interfaceC2951z, "$this$Checks");
        c0 c0VarQ = interfaceC2951z.Q();
        if (c0VarQ == null) {
            c0VarQ = interfaceC2951z.T();
        }
        s sVar = f41563a;
        boolean z10 = false;
        if (c0VarQ != null) {
            S sE = interfaceC2951z.e();
            if (sE != null) {
                S type = c0VarQ.getType();
                n.f(type, "getType(...)");
                zW = d.w(sE, type);
            } else {
                zW = false;
            }
            if (zW || sVar.j(interfaceC2951z, c0VarQ)) {
                z10 = true;
            }
        }
        if (z10) {
            return null;
        }
        return "receiver must be a supertype of the return type";
    }

    private final boolean j(InterfaceC2951z interfaceC2951z, c0 c0Var) {
        b bVarN;
        S sE;
        g value = c0Var.getValue();
        n.f(value, "getValue(...)");
        if (!(value instanceof p041cc.e)) {
            return false;
        }
        InterfaceC2931e interfaceC2931eY = ((p041cc.e) value).y();
        if (!interfaceC2931eY.o0() || (bVarN = e.n(interfaceC2931eY)) == null) {
            return false;
        }
        InterfaceC2934h interfaceC2934hC = AbstractC2950y.c(e.s(interfaceC2931eY), bVarN);
        l0 l0Var = interfaceC2934hC instanceof l0 ? (l0) interfaceC2934hC : null;
        if (l0Var == null || (sE = interfaceC2951z.e()) == null) {
            return false;
        }
        return d.w(sE, l0Var.M());
    }

    @Override // p224pc.b
    public List b() {
        return f41564b;
    }
}
