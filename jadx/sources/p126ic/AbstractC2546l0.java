package p126ic;

import Na.AbstractC1199u;
import Yb.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026bb.n;
import p209ob.i;
import p251rb.InterfaceC2934h;
import p251rb.InterfaceC2935i;
import p251rb.InterfaceC2939m;
import p251rb.InterfaceC2951z;
import p251rb.m0;

/* JADX INFO: renamed from: ic.l0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2546l0 {

    /* JADX INFO: renamed from: ic.l0$a */
    public static final class a extends w0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List f37885d;

        a(List list) {
            this.f37885d = list;
        }

        @Override // p126ic.w0
        public B0 k(v0 v0Var) {
            n.g(v0Var, "key");
            if (!this.f37885d.contains(v0Var)) {
                return null;
            }
            InterfaceC2934h interfaceC2934hR = v0Var.r();
            n.e(interfaceC2934hR, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
            return J0.s((m0) interfaceC2934hR);
        }
    }

    private static final S a(List list, List list2, i iVar) {
        S sP = G0.g(new a(list)).p((S) AbstractC1199u.j0(list2), N0.OUT_VARIANCE);
        if (sP != null) {
            return sP;
        }
        AbstractC2530d0 abstractC2530d0Z = iVar.z();
        n.f(abstractC2530d0Z, "getDefaultBound(...)");
        return abstractC2530d0Z;
    }

    public static final S b(m0 m0Var) {
        n.g(m0Var, "<this>");
        InterfaceC2939m interfaceC2939mB = m0Var.b();
        n.f(interfaceC2939mB, "getContainingDeclaration(...)");
        if (interfaceC2939mB instanceof InterfaceC2935i) {
            List listB = ((InterfaceC2935i) interfaceC2939mB).n().b();
            n.f(listB, "getParameters(...)");
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(listB, 10));
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                v0 v0VarN = ((m0) it.next()).n();
                n.f(v0VarN, "getTypeConstructor(...)");
                arrayList.add(v0VarN);
            }
            List upperBounds = m0Var.getUpperBounds();
            n.f(upperBounds, "getUpperBounds(...)");
            return a(arrayList, upperBounds, e.m(m0Var));
        }
        if (!(interfaceC2939mB instanceof InterfaceC2951z)) {
            throw new IllegalArgumentException("Unsupported descriptor type to build star projection type based on type parameters of it");
        }
        List typeParameters = ((InterfaceC2951z) interfaceC2939mB).getTypeParameters();
        n.f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(typeParameters, 10));
        Iterator it2 = typeParameters.iterator();
        while (it2.hasNext()) {
            v0 v0VarN2 = ((m0) it2.next()).n();
            n.f(v0VarN2, "getTypeConstructor(...)");
            arrayList2.add(v0VarN2);
        }
        List upperBounds2 = m0Var.getUpperBounds();
        n.f(upperBounds2, "getUpperBounds(...)");
        return a(arrayList2, upperBounds2, e.m(m0Var));
    }
}
