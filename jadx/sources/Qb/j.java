package Qb;

import Ma.v;
import Na.AbstractC1199u;
import Na.O;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {
    /* JADX INFO: Access modifiers changed from: private */
    public static final b k(String str) {
        c cVarB = i.f13905a.b();
        f fVarL = f.l(str);
        n.f(fVarL, "identifier(...)");
        return new b(cVarB, fVarL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b l(String str) {
        c cVarF = i.f13905a.f();
        f fVarL = f.l(str);
        n.f(fVarL, "identifier(...)");
        return new b(cVarF, fVarL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b m(String str) {
        c cVarC = i.f13905a.c();
        f fVarL = f.l(str);
        n.f(fVarL, "identifier(...)");
        return new b(cVarC, fVarL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b n(String str) {
        c cVarD = i.f13905a.d();
        f fVarL = f.l(str);
        n.f(fVarL, "identifier(...)");
        return new b(cVarD, fVarL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b o(String str) {
        c cVarE = i.f13905a.e();
        f fVarL = f.l(str);
        n.f(fVarL, "identifier(...)");
        return new b(cVarE, fVarL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map p(Map map) {
        Set<Map.Entry> setEntrySet = map.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(p111hb.g.e(O.e(AbstractC1199u.w(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            Pair pairA = v.a(entry.getValue(), entry.getKey());
            linkedHashMap.put(pairA.c(), pairA.d());
        }
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b q(f fVar) {
        i iVar = i.f13905a;
        c cVarF = iVar.a().f();
        f fVarL = f.l(fVar.h() + iVar.a().h().h());
        n.f(fVarL, "identifier(...)");
        return new b(cVarF, fVarL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b r(String str) {
        c cVarG = i.f13905a.g();
        f fVarL = f.l(str);
        n.f(fVarL, "identifier(...)");
        return new b(cVarG, fVarL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b s(String str) {
        c cVarH = i.f13905a.h();
        f fVarL = f.l(str);
        n.f(fVarL, "identifier(...)");
        return new b(cVarH, fVarL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b t(b bVar) {
        c cVarF = i.f13905a.f();
        f fVarL = f.l('U' + bVar.h().h());
        n.f(fVarL, "identifier(...)");
        return new b(cVarF, fVarL);
    }
}
