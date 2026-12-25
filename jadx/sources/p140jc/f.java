package p140jc;

import Na.AbstractC1199u;
import Vb.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import p026bb.AbstractC1954l;
import p026bb.n;
import p126ic.AbstractC2530d0;
import p126ic.AbstractC2554q;
import p126ic.B0;
import p126ic.I;
import p126ic.L0;
import p126ic.M0;
import p126ic.N0;
import p126ic.Q;
import p126ic.S;
import p126ic.V;
import p126ic.v0;
import p182mc.i;
import p196nc.d;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f extends AbstractC2554q {

    public static final class a extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f38408a = new a();

        private a() {
        }
    }

    /* synthetic */ class b extends AbstractC1954l implements Function1 {
        b(Object obj) {
            super(1, obj, f.class, "prepareType", "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public final M0 c(i iVar) {
            n.g(iVar, "p0");
            return ((f) this.f27342r).a(iVar);
        }
    }

    private final AbstractC2530d0 c(AbstractC2530d0 abstractC2530d0) {
        S type;
        v0 v0VarU0 = abstractC2530d0.U0();
        Q qT = null;
        m0X0 = null;
        M0 m0X0 = null;
        if (!(v0VarU0 instanceof c)) {
            if (!(v0VarU0 instanceof Q) || !abstractC2530d0.V0()) {
                return abstractC2530d0;
            }
            Q q10 = (Q) v0VarU0;
            Collection collectionM = q10.m();
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(collectionM, 10));
            Iterator it = collectionM.iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                arrayList.add(d.B((S) it.next()));
                z10 = true;
            }
            if (z10) {
                S sI = q10.i();
                qT = new Q(arrayList).t(sI != null ? d.B(sI) : null);
            }
            if (qT != null) {
                q10 = qT;
            }
            return q10.g();
        }
        c cVar = (c) v0VarU0;
        B0 b0A = cVar.a();
        if (b0A.b() != N0.IN_VARIANCE) {
            b0A = null;
        }
        if (b0A != null && (type = b0A.getType()) != null) {
            m0X0 = type.X0();
        }
        M0 m10 = m0X0;
        if (cVar.d() == null) {
            B0 b0A2 = cVar.a();
            Collection collectionM2 = cVar.m();
            ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(collectionM2, 10));
            Iterator it2 = collectionM2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((S) it2.next()).X0());
            }
            cVar.f(new n(b0A2, arrayList2, null, 4, null));
        }
        p182mc.b bVar = p182mc.b.FOR_SUBTYPING;
        n nVarD = cVar.d();
        n.d(nVarD);
        return new i(bVar, nVarD, m10, abstractC2530d0.T0(), abstractC2530d0.V0(), false, 32, null);
    }

    @Override // p126ic.AbstractC2554q
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public M0 a(i iVar) {
        M0 m0E;
        n.g(iVar, "type");
        if (!(iVar instanceof S)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        M0 m0X0 = ((S) iVar).X0();
        if (m0X0 instanceof AbstractC2530d0) {
            m0E = c((AbstractC2530d0) m0X0);
        } else {
            if (!(m0X0 instanceof I)) {
                throw new Ma.n();
            }
            I i10 = (I) m0X0;
            AbstractC2530d0 abstractC2530d0C = c(i10.c1());
            AbstractC2530d0 abstractC2530d0C2 = c(i10.d1());
            m0E = (abstractC2530d0C == i10.c1() && abstractC2530d0C2 == i10.d1()) ? m0X0 : V.e(abstractC2530d0C, abstractC2530d0C2);
        }
        return L0.c(m0E, m0X0, new b(this));
    }
}
