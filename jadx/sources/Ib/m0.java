package Ib;

import Ab.EnumC0630c;
import Eb.C0780j;
import Eb.C0784n;
import Hb.InterfaceC0913a;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p126ic.InterfaceC2528c0;
import p126ic.J0;
import p126ic.M0;
import p251rb.AbstractC2944s;
import p251rb.InterfaceC2928b;
import p251rb.InterfaceC2934h;

/* JADX INFO: loaded from: classes2.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0935g f7702a;

    public m0(C0935g c0935g) {
        p026bb.n.g(c0935g, "typeEnhancement");
        this.f7702a = c0935g;
    }

    private final boolean f(p126ic.S s10) {
        return J0.c(s10, l0.f7700q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean g(M0 m10) {
        InterfaceC2934h interfaceC2934hR = m10.U0().r();
        if (interfaceC2934hR == null) {
            return Boolean.FALSE;
        }
        Qb.f name = interfaceC2934hR.getName();
        p237qb.c cVar = p237qb.c.f42196a;
        return Boolean.valueOf(p026bb.n.c(name, cVar.h().f()) && p026bb.n.c(Yb.e.k(interfaceC2934hR), cVar.h()));
    }

    private final p126ic.S h(o0 o0Var, p126ic.S s10, List list, r0 r0Var, boolean z10) {
        return this.f7702a.a(s10, o0Var.d(s10, list, r0Var, z10), o0Var.z());
    }

    private final p126ic.S i(InterfaceC2928b interfaceC2928b, p265sb.a aVar, boolean z10, Db.k kVar, EnumC0630c enumC0630c, r0 r0Var, boolean z11, Function1 function1) {
        o0 o0Var = new o0(aVar, z10, kVar, enumC0630c, false, 16, null);
        p126ic.S s10 = (p126ic.S) function1.c(interfaceC2928b);
        Collection collectionD = interfaceC2928b.d();
        p026bb.n.f(collectionD, "getOverriddenDescriptors(...)");
        Collection<InterfaceC2928b> collection = collectionD;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(collection, 10));
        for (InterfaceC2928b interfaceC2928b2 : collection) {
            p026bb.n.d(interfaceC2928b2);
            arrayList.add((p126ic.S) function1.c(interfaceC2928b2));
        }
        return h(o0Var, s10, arrayList, r0Var, z11);
    }

    static /* synthetic */ p126ic.S j(m0 m0Var, o0 o0Var, p126ic.S s10, List list, r0 r0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            r0Var = null;
        }
        r0 r0Var2 = r0Var;
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return m0Var.h(o0Var, s10, list, r0Var2, z10);
    }

    static /* synthetic */ p126ic.S k(m0 m0Var, InterfaceC2928b interfaceC2928b, p265sb.a aVar, boolean z10, Db.k kVar, EnumC0630c enumC0630c, r0 r0Var, boolean z11, Function1 function1, int i10, Object obj) {
        return m0Var.i(interfaceC2928b, aVar, z10, kVar, enumC0630c, r0Var, (i10 & 32) != 0 ? false : z11, function1);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d0  */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x021a, code lost:
    
        if (r3 == null) goto L133;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final p251rb.InterfaceC2928b l(p251rb.InterfaceC2928b r18, Db.k r19) {
        /*
            Method dump skipped, instruction units count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ib.m0.l(rb.b, Db.k):rb.b");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p126ic.S m(InterfaceC2928b interfaceC2928b) {
        p026bb.n.g(interfaceC2928b, "it");
        p126ic.S sE = interfaceC2928b.e();
        p026bb.n.d(sE);
        return sE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p126ic.S n(InterfaceC2928b interfaceC2928b) {
        p026bb.n.g(interfaceC2928b, "it");
        p251rb.c0 c0VarT = interfaceC2928b.T();
        p026bb.n.d(c0VarT);
        p126ic.S type = c0VarT.getType();
        p026bb.n.f(type, "getType(...)");
        return type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p126ic.S o(p251rb.t0 t0Var, InterfaceC2928b interfaceC2928b) {
        p026bb.n.g(interfaceC2928b, "it");
        p126ic.S type = ((p251rb.t0) interfaceC2928b.k().get(t0Var.getIndex())).getType();
        p026bb.n.f(type, "getType(...)");
        return type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s(M0 m10) {
        p026bb.n.g(m10, "it");
        return m10 instanceof InterfaceC2528c0;
    }

    private final p126ic.S t(InterfaceC2928b interfaceC2928b, p251rb.t0 t0Var, Db.k kVar, r0 r0Var, boolean z10, Function1 function1) {
        Db.k kVarK;
        return i(interfaceC2928b, t0Var, false, (t0Var == null || (kVarK = Db.c.k(kVar, t0Var.getAnnotations())) == null) ? kVar : kVarK, EnumC0630c.VALUE_PARAMETER, r0Var, z10, function1);
    }

    private final p265sb.h u(InterfaceC2928b interfaceC2928b, Db.k kVar) {
        InterfaceC2934h interfaceC2934hA = AbstractC2944s.a(interfaceC2928b);
        if (interfaceC2934hA == null) {
            return interfaceC2928b.getAnnotations();
        }
        C0784n c0784n = interfaceC2934hA instanceof C0784n ? (C0784n) interfaceC2934hA : null;
        List listA1 = c0784n != null ? c0784n.a1() : null;
        if (listA1 == null || listA1.isEmpty()) {
            return interfaceC2928b.getAnnotations();
        }
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listA1, 10));
        Iterator it = listA1.iterator();
        while (it.hasNext()) {
            arrayList.add(new C0780j(kVar, (InterfaceC0913a) it.next(), true));
        }
        return p265sb.h.f43060m.a(AbstractC1199u.D0(interfaceC2928b.getAnnotations(), arrayList));
    }

    public final Collection p(Db.k kVar, Collection collection) {
        p026bb.n.g(kVar, "c");
        p026bb.n.g(collection, "platformSignatures");
        Collection collection2 = collection;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(collection2, 10));
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(l((InterfaceC2928b) it.next(), kVar));
        }
        return arrayList;
    }

    public final p126ic.S q(p126ic.S s10, Db.k kVar) {
        p026bb.n.g(s10, "type");
        p026bb.n.g(kVar, "context");
        p126ic.S sJ = j(this, new o0(null, false, kVar, EnumC0630c.TYPE_USE, true), s10, AbstractC1199u.l(), null, false, 12, null);
        return sJ == null ? s10 : sJ;
    }

    public final List r(p251rb.m0 m0Var, List list, Db.k kVar) {
        p126ic.S s10;
        p126ic.S sJ;
        p026bb.n.g(m0Var, "typeParameter");
        p026bb.n.g(list, "bounds");
        p026bb.n.g(kVar, "context");
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            p126ic.S s11 = (p126ic.S) it.next();
            if (p196nc.d.e(s11, k0.f7697q)) {
                s10 = s11;
            } else {
                s10 = s11;
                sJ = j(this, new o0(m0Var, false, kVar, EnumC0630c.TYPE_PARAMETER_BOUNDS, false, 16, null), s10, AbstractC1199u.l(), null, false, 12, null);
                if (sJ == null) {
                }
                arrayList.add(sJ);
            }
            sJ = s10;
            arrayList.add(sJ);
        }
        return arrayList;
    }
}
