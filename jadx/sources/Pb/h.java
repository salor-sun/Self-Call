package Pb;

import Lb.j;
import Lb.m;
import Lb.o;
import Lb.r;
import Lb.v;
import Na.AbstractC1199u;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f12919a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Sb.g f12920b;

    static {
        Sb.g gVarD = Sb.g.d();
        Ob.a.a(gVarD);
        n.f(gVarD, "apply(...)");
        f12920b = gVarD;
    }

    private h() {
    }

    public static /* synthetic */ d.a d(h hVar, o oVar, Nb.d dVar, Nb.h hVar2, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = true;
        }
        return hVar.c(oVar, dVar, hVar2, z10);
    }

    public static final boolean f(o oVar) {
        n.g(oVar, "proto");
        Nb.b.C0170b c0170bA = c.f12902a.a();
        Object objU = oVar.u(Ob.a.f12407e);
        n.f(objU, "getExtension(...)");
        Boolean boolD = c0170bA.d(((Number) objU).intValue());
        n.f(boolD, "get(...)");
        return boolD.booleanValue();
    }

    private final String g(r rVar, Nb.d dVar) {
        if (rVar.l0()) {
            return b.b(dVar.b(rVar.W()));
        }
        return null;
    }

    public static final Pair h(byte[] bArr, String[] strArr) {
        n.g(bArr, "bytes");
        n.g(strArr, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        return new Pair(f12919a.k(byteArrayInputStream, strArr), Lb.c.A1(byteArrayInputStream, f12920b));
    }

    public static final Pair i(String[] strArr, String[] strArr2) {
        n.g(strArr, "data");
        n.g(strArr2, "strings");
        byte[] bArrE = a.e(strArr);
        n.f(bArrE, "decodeBytes(...)");
        return h(bArrE, strArr2);
    }

    public static final Pair j(String[] strArr, String[] strArr2) {
        n.g(strArr, "data");
        n.g(strArr2, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(a.e(strArr));
        return new Pair(f12919a.k(byteArrayInputStream, strArr2), j.I0(byteArrayInputStream, f12920b));
    }

    private final e k(InputStream inputStream, String[] strArr) {
        Ob.a.e eVarD = Ob.a.e.D(inputStream, f12920b);
        n.f(eVarD, "parseDelimitedFrom(...)");
        return new e(eVarD, strArr);
    }

    public static final Pair l(byte[] bArr, String[] strArr) {
        n.g(bArr, "bytes");
        n.g(strArr, "strings");
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        return new Pair(f12919a.k(byteArrayInputStream, strArr), m.d0(byteArrayInputStream, f12920b));
    }

    public static final Pair m(String[] strArr, String[] strArr2) {
        n.g(strArr, "data");
        n.g(strArr2, "strings");
        byte[] bArrE = a.e(strArr);
        n.f(bArrE, "decodeBytes(...)");
        return l(bArrE, strArr2);
    }

    public final Sb.g a() {
        return f12920b;
    }

    public final d.b b(Lb.e eVar, Nb.d dVar, Nb.h hVar) {
        String strT0;
        n.g(eVar, "proto");
        n.g(dVar, "nameResolver");
        n.g(hVar, "typeTable");
        Sb.i.f fVar = Ob.a.f12403a;
        n.f(fVar, "constructorSignature");
        Ob.a.c cVar = (Ob.a.c) Nb.f.a(eVar, fVar);
        String string = (cVar == null || !cVar.z()) ? "<init>" : dVar.getString(cVar.x());
        if (cVar == null || !cVar.y()) {
            List<v> listQ = eVar.Q();
            n.f(listQ, "getValueParameterList(...)");
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(listQ, 10));
            for (v vVar : listQ) {
                h hVar2 = f12919a;
                n.d(vVar);
                String strG = hVar2.g(Nb.g.q(vVar, hVar), dVar);
                if (strG == null) {
                    return null;
                }
                arrayList.add(strG);
            }
            strT0 = AbstractC1199u.t0(arrayList, "", "(", ")V", 0, null, null, 56, null);
        } else {
            strT0 = dVar.getString(cVar.w());
        }
        return new d.b(string, strT0);
    }

    public final d.a c(o oVar, Nb.d dVar, Nb.h hVar, boolean z10) {
        String strG;
        n.g(oVar, "proto");
        n.g(dVar, "nameResolver");
        n.g(hVar, "typeTable");
        Sb.i.f fVar = Ob.a.f12406d;
        n.f(fVar, "propertySignature");
        Ob.a.d dVar2 = (Ob.a.d) Nb.f.a(oVar, fVar);
        if (dVar2 == null) {
            return null;
        }
        Ob.a.b bVarA = dVar2.F() ? dVar2.A() : null;
        if (bVarA == null && z10) {
            return null;
        }
        int iG0 = (bVarA == null || !bVarA.z()) ? oVar.g0() : bVarA.x();
        if (bVarA == null || !bVarA.y()) {
            strG = g(Nb.g.n(oVar, hVar), dVar);
            if (strG == null) {
                return null;
            }
        } else {
            strG = dVar.getString(bVarA.w());
        }
        return new d.a(dVar.getString(iG0), strG);
    }

    public final d.b e(j jVar, Nb.d dVar, Nb.h hVar) {
        String string;
        n.g(jVar, "proto");
        n.g(dVar, "nameResolver");
        n.g(hVar, "typeTable");
        Sb.i.f fVar = Ob.a.f12404b;
        n.f(fVar, "methodSignature");
        Ob.a.c cVar = (Ob.a.c) Nb.f.a(jVar, fVar);
        int iH0 = (cVar == null || !cVar.z()) ? jVar.h0() : cVar.x();
        if (cVar == null || !cVar.y()) {
            List listP = AbstractC1199u.p(Nb.g.k(jVar, hVar));
            List<v> listT0 = jVar.t0();
            n.f(listT0, "getValueParameterList(...)");
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(listT0, 10));
            for (v vVar : listT0) {
                n.d(vVar);
                arrayList.add(Nb.g.q(vVar, hVar));
            }
            List listF0 = AbstractC1199u.F0(listP, arrayList);
            ArrayList arrayList2 = new ArrayList(AbstractC1199u.w(listF0, 10));
            Iterator it = listF0.iterator();
            while (it.hasNext()) {
                String strG = f12919a.g((r) it.next(), dVar);
                if (strG == null) {
                    return null;
                }
                arrayList2.add(strG);
            }
            String strG2 = g(Nb.g.m(jVar, hVar), dVar);
            if (strG2 == null) {
                return null;
            }
            string = AbstractC1199u.t0(arrayList2, "", "(", ")", 0, null, null, 56, null) + strG2;
        } else {
            string = dVar.getString(cVar.w());
        }
        return new d.b(dVar.getString(iH0), string);
    }
}
