package p098gc;

import Lb.m;
import Lb.u;
import Lb.x;
import Na.AbstractC1199u;
import Na.X;
import Nb.a;
import Nb.d;
import Nb.h;
import Nb.i;
import Qb.c;
import Qb.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p070ec.C2372n;
import p070ec.C2374p;
import p251rb.InterfaceC2934h;
import p251rb.N;
import p279tb.b;

/* JADX INFO: loaded from: classes2.dex */
public class M extends w {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final N f35971g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f35972h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c f35973i;

    public M(N n10, m mVar, d dVar, a aVar, InterfaceC2455s interfaceC2455s, C2372n c2372n, String str, p012ab.a aVar2) {
        n.g(n10, "packageDescriptor");
        n.g(mVar, "proto");
        n.g(dVar, "nameResolver");
        n.g(aVar, "metadataVersion");
        n.g(c2372n, "components");
        n.g(str, "debugName");
        n.g(aVar2, "classNames");
        u uVarV = mVar.V();
        n.f(uVarV, "getTypeTable(...)");
        h hVar = new h(uVarV);
        i.a aVar3 = i.f11744b;
        x xVarW = mVar.W();
        n.f(xVarW, "getVersionRequirementTable(...)");
        C2374p c2374pA = c2372n.a(n10, dVar, hVar, aVar3.a(xVarW), aVar, interfaceC2455s);
        List listO = mVar.O();
        n.f(listO, "getFunctionList(...)");
        List listR = mVar.R();
        n.f(listR, "getPropertyList(...)");
        List listU = mVar.U();
        n.f(listU, "getTypeAliasList(...)");
        super(c2374pA, listO, listR, listU, aVar2);
        this.f35971g = n10;
        this.f35972h = str;
        this.f35973i = n10.f();
    }

    @Override // p027bc.l, p027bc.n
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public List e(p027bc.d dVar, Function1 function1) {
        n.g(dVar, "kindFilter");
        n.g(function1, "nameFilter");
        Collection collectionM = m(dVar, function1, p363zb.d.WHEN_GET_ALL_DESCRIPTORS);
        Iterable iterableL = s().c().l();
        ArrayList arrayList = new ArrayList();
        Iterator it = iterableL.iterator();
        while (it.hasNext()) {
            AbstractC1199u.B(arrayList, ((b) it.next()).c(this.f35973i));
        }
        return AbstractC1199u.F0(collectionM, arrayList);
    }

    public void C(f fVar, p363zb.b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        p349yb.a.b(s().c().p(), bVar, this.f35971g, fVar);
    }

    @Override // p098gc.w, p027bc.l, p027bc.n
    public InterfaceC2934h f(f fVar, p363zb.b bVar) {
        n.g(fVar, "name");
        n.g(bVar, "location");
        C(fVar, bVar);
        return super.f(fVar, bVar);
    }

    @Override // p098gc.w
    protected void j(Collection collection, Function1 function1) {
        n.g(collection, "result");
        n.g(function1, "nameFilter");
    }

    @Override // p098gc.w
    protected Qb.b p(f fVar) {
        n.g(fVar, "name");
        return new Qb.b(this.f35973i, fVar);
    }

    public String toString() {
        return this.f35972h;
    }

    @Override // p098gc.w
    protected Set v() {
        return X.d();
    }

    @Override // p098gc.w
    protected Set w() {
        return X.d();
    }

    @Override // p098gc.w
    protected Set x() {
        return X.d();
    }

    @Override // p098gc.w
    protected boolean z(f fVar) {
        n.g(fVar, "name");
        if (super.z(fVar)) {
            return true;
        }
        Iterable iterableL = s().c().l();
        if ((iterableL instanceof Collection) && ((Collection) iterableL).isEmpty()) {
            return false;
        }
        Iterator it = iterableL.iterator();
        while (it.hasNext()) {
            if (((b) it.next()).a(this.f35973i, fVar)) {
                return true;
            }
        }
        return false;
    }
}
