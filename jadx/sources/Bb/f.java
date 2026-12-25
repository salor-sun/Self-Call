package Bb;

import Hb.InterfaceC0914b;
import Ma.v;
import Na.AbstractC1199u;
import Na.O;
import Na.X;
import Wb.C1562b;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p126ic.S;
import p251rb.H;
import p251rb.t0;
import p265sb.q;
import p265sb.r;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f2155a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f2156b = O.l(v.a("PACKAGE", EnumSet.noneOf(r.class)), v.a("TYPE", EnumSet.of(r.CLASS, r.FILE)), v.a("ANNOTATION_TYPE", EnumSet.of(r.ANNOTATION_CLASS)), v.a("TYPE_PARAMETER", EnumSet.of(r.TYPE_PARAMETER)), v.a("FIELD", EnumSet.of(r.FIELD)), v.a("LOCAL_VARIABLE", EnumSet.of(r.LOCAL_VARIABLE)), v.a("PARAMETER", EnumSet.of(r.VALUE_PARAMETER)), v.a("CONSTRUCTOR", EnumSet.of(r.CONSTRUCTOR)), v.a("METHOD", EnumSet.of(r.FUNCTION, r.PROPERTY_GETTER, r.PROPERTY_SETTER)), v.a("TYPE_USE", EnumSet.of(r.TYPE)));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f2157c = O.l(v.a("RUNTIME", q.RUNTIME), v.a("CLASS", q.BINARY), v.a("SOURCE", q.SOURCE));

    private f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S e(H h10) {
        S type;
        p026bb.n.g(h10, "module");
        t0 t0VarB = a.b(d.f2149a.d(), h10.p().p(ob.o.a.f40889H));
        return (t0VarB == null || (type = t0VarB.getType()) == null) ? p154kc.l.d(p154kc.k.f38654S0, new String[0]) : type;
    }

    public final Wb.g b(InterfaceC0914b interfaceC0914b) {
        Hb.m mVar = interfaceC0914b instanceof Hb.m ? (Hb.m) interfaceC0914b : null;
        if (mVar != null) {
            Map map = f2157c;
            Qb.f fVarE = mVar.e();
            q qVar = (q) map.get(fVarE != null ? fVarE.f() : null);
            if (qVar != null) {
                Qb.b bVarC = Qb.b.f13822d.c(ob.o.a.f40895K);
                Qb.f fVarL = Qb.f.l(qVar.name());
                p026bb.n.f(fVarL, "identifier(...)");
                return new Wb.k(bVarC, fVarL);
            }
        }
        return null;
    }

    public final Set c(String str) {
        EnumSet enumSet = (EnumSet) f2156b.get(str);
        return enumSet != null ? enumSet : X.d();
    }

    public final Wb.g d(List list) {
        p026bb.n.g(list, "arguments");
        ArrayList<Hb.m> arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof Hb.m) {
                arrayList.add(obj);
            }
        }
        ArrayList<r> arrayList2 = new ArrayList();
        for (Hb.m mVar : arrayList) {
            f fVar = f2155a;
            Qb.f fVarE = mVar.e();
            AbstractC1199u.B(arrayList2, fVar.c(fVarE != null ? fVarE.f() : null));
        }
        ArrayList arrayList3 = new ArrayList(AbstractC1199u.w(arrayList2, 10));
        for (r rVar : arrayList2) {
            Qb.b bVarC = Qb.b.f13822d.c(ob.o.a.f40893J);
            Qb.f fVarL = Qb.f.l(rVar.name());
            p026bb.n.f(fVarL, "identifier(...)");
            arrayList3.add(new Wb.k(bVarC, fVarL));
        }
        return new C1562b(arrayList3, e.f2154q);
    }
}
