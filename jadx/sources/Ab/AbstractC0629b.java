package Ab;

import Ib.C0940l;
import Ib.EnumC0937i;
import Na.AbstractC1193n;
import Na.AbstractC1199u;
import Na.X;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: Ab.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0629b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f607c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f608d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final D f609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap f610b;

    /* JADX INFO: renamed from: Ab.b$a */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (EnumC0630c enumC0630c : EnumC0630c.values()) {
            String strF = enumC0630c.f();
            if (linkedHashMap.get(strF) == null) {
                linkedHashMap.put(strF, enumC0630c);
            }
        }
        f608d = linkedHashMap;
    }

    public AbstractC0629b(D d10) {
        p026bb.n.g(d10, "javaTypeEnhancementState");
        this.f609a = d10;
        this.f610b = new ConcurrentHashMap();
    }

    private final Set b(Set set) {
        return set.contains(EnumC0630c.TYPE_USE) ? X.j(X.i(AbstractC1193n.V0(EnumC0630c.values()), EnumC0630c.TYPE_PARAMETER_BOUNDS), set) : set;
    }

    private final w e(Object obj) {
        C0940l c0940lI;
        w wVarU = u(obj);
        if (wVarU != null) {
            return wVarU;
        }
        Pair pairW = w(obj);
        if (pairW == null) {
            return null;
        }
        Object first = pairW.getFirst();
        Set set = (Set) pairW.getSecond();
        O oT = t(obj);
        if (oT == null) {
            oT = s(first);
        }
        if (oT.g() || (c0940lI = i(first, C0628a.f606q)) == null) {
            return null;
        }
        return new w(C0940l.b(c0940lI, null, oT.h(), 1, null), set, false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(Object obj) {
        p026bb.n.g(obj, "$this$extractNullability");
        return false;
    }

    private final C0940l i(Object obj, Function1 function1) {
        C0940l c0940lQ;
        C0940l c0940lQ2 = q(obj, ((Boolean) function1.c(obj)).booleanValue());
        if (c0940lQ2 != null) {
            return c0940lQ2;
        }
        Object objV = v(obj);
        if (objV == null) {
            return null;
        }
        O oS = s(obj);
        if (oS.g() || (c0940lQ = q(objV, ((Boolean) function1.c(objV)).booleanValue())) == null) {
            return null;
        }
        return C0940l.b(c0940lQ, null, oS.h(), 1, null);
    }

    private final Object j(Object obj, Qb.c cVar) {
        for (Object obj2 : m(obj)) {
            if (p026bb.n.c(k(obj2), cVar)) {
                return obj2;
            }
        }
        return null;
    }

    private final boolean n(Object obj, Qb.c cVar) {
        Iterable iterableM = m(obj);
        if ((iterableM instanceof Collection) && ((Collection) iterableM).isEmpty()) {
            return false;
        }
        Iterator it = iterableM.iterator();
        while (it.hasNext()) {
            if (p026bb.n.c(k(it.next()), cVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
    
        if (r6.equals("ALWAYS") != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (r6.equals("NEVER") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0085, code lost:
    
        if (r6.equals("MAYBE") == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0088, code lost:
    
        r6 = Ib.EnumC0939k.NULLABLE;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final Ib.C0940l q(java.lang.Object r6, boolean r7) {
        /*
            r5 = this;
            Qb.c r0 = r5.k(r6)
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            Ab.D r2 = r5.f609a
            kotlin.jvm.functions.Function1 r2 = r2.c()
            java.lang.Object r2 = r2.c(r0)
            Ab.O r2 = (Ab.O) r2
            boolean r3 = r2.g()
            if (r3 == 0) goto L1b
            return r1
        L1b:
            java.util.Set r3 = Ab.J.m()
            boolean r3 = r3.contains(r0)
            r4 = 0
            if (r3 == 0) goto L29
            Ib.k r6 = Ib.EnumC0939k.NOT_NULL
            goto L8d
        L29:
            java.util.Set r3 = Ab.J.n()
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto L36
            Ib.k r6 = Ib.EnumC0939k.NULLABLE
            goto L8d
        L36:
            java.util.Set r3 = Ab.J.b()
            boolean r3 = r3.contains(r0)
            if (r3 == 0) goto L43
            Ib.k r6 = Ib.EnumC0939k.FORCE_FLEXIBILITY
            goto L8d
        L43:
            Qb.c r3 = Ab.J.c()
            boolean r0 = p026bb.n.c(r0, r3)
            if (r0 == 0) goto L9c
            java.lang.Iterable r6 = r5.c(r6, r4)
            java.lang.Object r6 = Na.AbstractC1199u.k0(r6)
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L8b
            int r0 = r6.hashCode()
            switch(r0) {
                case 73135176: goto L7f;
                case 74175084: goto L76;
                case 433141802: goto L6a;
                case 1933739535: goto L61;
                default: goto L60;
            }
        L60:
            goto L87
        L61:
            java.lang.String r0 = "ALWAYS"
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L87
            goto L8b
        L6a:
            java.lang.String r0 = "UNKNOWN"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L73
            goto L87
        L73:
            Ib.k r6 = Ib.EnumC0939k.FORCE_FLEXIBILITY
            goto L8d
        L76:
            java.lang.String r0 = "NEVER"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L88
            goto L87
        L7f:
            java.lang.String r0 = "MAYBE"
            boolean r6 = r6.equals(r0)
            if (r6 != 0) goto L88
        L87:
            return r1
        L88:
            Ib.k r6 = Ib.EnumC0939k.NULLABLE
            goto L8d
        L8b:
            Ib.k r6 = Ib.EnumC0939k.NOT_NULL
        L8d:
            Ib.l r0 = new Ib.l
            boolean r1 = r2.h()
            if (r1 != 0) goto L97
            if (r7 == 0) goto L98
        L97:
            r4 = 1
        L98:
            r0.<init>(r6, r4)
            return r0
        L9c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Ab.AbstractC0629b.q(java.lang.Object, boolean):Ib.l");
    }

    private final O r(Object obj) {
        Qb.c cVarK = k(obj);
        return (cVarK == null || !x.b().containsKey(cVarK)) ? s(obj) : (O) this.f609a.c().c(cVarK);
    }

    private final O s(Object obj) {
        O oT = t(obj);
        return oT != null ? oT : this.f609a.d().c();
    }

    private final O t(Object obj) {
        Iterable iterableC;
        String str;
        O o10 = (O) this.f609a.d().e().get(k(obj));
        if (o10 != null) {
            return o10;
        }
        Object objJ = j(obj, J.p());
        if (objJ == null || (iterableC = c(objJ, false)) == null || (str = (String) AbstractC1199u.k0(iterableC)) == null) {
            return null;
        }
        O oD = this.f609a.d().d();
        if (oD != null) {
            return oD;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -2137067054) {
            if (iHashCode != -1838656823) {
                if (iHashCode == 2656902 && str.equals("WARN")) {
                    return O.WARN;
                }
            } else if (str.equals("STRICT")) {
                return O.STRICT;
            }
        } else if (str.equals("IGNORE")) {
            return O.IGNORE;
        }
        return null;
    }

    private final w u(Object obj) {
        w wVar;
        if (this.f609a.b() || (wVar = (w) x.a().get(k(obj))) == null) {
            return null;
        }
        O oR = r(obj);
        if (oR == O.IGNORE) {
            oR = null;
        }
        if (oR == null) {
            return null;
        }
        return w.b(wVar, C0940l.b(wVar.d(), null, oR.h(), 1, null), null, false, 6, null);
    }

    private final Pair w(Object obj) {
        Object objJ;
        Object next;
        if (this.f609a.d().f() || (objJ = j(obj, J.g())) == null) {
            return null;
        }
        Iterator it = m(obj).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (v(next) == null);
        if (next == null) {
            return null;
        }
        Iterable iterableC = c(objJ, true);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = iterableC.iterator();
        while (it2.hasNext()) {
            EnumC0630c enumC0630c = (EnumC0630c) f608d.get((String) it2.next());
            if (enumC0630c != null) {
                linkedHashSet.add(enumC0630c);
            }
        }
        return new Pair(next, b(linkedHashSet));
    }

    protected abstract Iterable c(Object obj, boolean z10);

    public final E d(E e10, Iterable iterable) {
        EnumMap enumMapB;
        p026bb.n.g(iterable, "annotations");
        if (!this.f609a.b()) {
            ArrayList<w> arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                w wVarE = e(it.next());
                if (wVarE != null) {
                    arrayList.add(wVarE);
                }
            }
            if (!arrayList.isEmpty()) {
                EnumMap enumMap = new EnumMap(EnumC0630c.class);
                for (w wVar : arrayList) {
                    for (EnumC0630c enumC0630c : wVar.e()) {
                        if (enumMap.containsKey(enumC0630c) && o()) {
                            w wVar2 = (w) enumMap.get(enumC0630c);
                            if (wVar2 != null) {
                                C0940l c0940lD = wVar2.d();
                                C0940l c0940lD2 = wVar.d();
                                if (!p026bb.n.c(c0940lD2, c0940lD) && (!c0940lD2.d() || c0940lD.d())) {
                                    wVar2 = (c0940lD2.d() || !c0940lD.d()) ? null : wVar;
                                }
                                enumMap.put(enumC0630c, wVar2);
                            }
                        } else {
                            enumMap.put(enumC0630c, wVar);
                        }
                    }
                }
                EnumMap enumMap2 = (e10 == null || (enumMapB = e10.b()) == null) ? new EnumMap(EnumC0630c.class) : new EnumMap(enumMapB);
                boolean z10 = false;
                for (Map.Entry entry : enumMap.entrySet()) {
                    EnumC0630c enumC0630c2 = (EnumC0630c) entry.getKey();
                    w wVar3 = (w) entry.getValue();
                    if (wVar3 != null) {
                        enumMap2.put(enumC0630c2, wVar3);
                        z10 = true;
                    }
                }
                if (z10) {
                    return new E(enumMap2);
                }
            }
        }
        return e10;
    }

    public final EnumC0937i g(Iterable iterable) {
        EnumC0937i enumC0937i;
        p026bb.n.g(iterable, "annotations");
        Iterator it = iterable.iterator();
        EnumC0937i enumC0937i2 = null;
        while (it.hasNext()) {
            Qb.c cVarK = k(it.next());
            if (AbstractC1199u.b0(J.o(), cVarK)) {
                enumC0937i = EnumC0937i.READ_ONLY;
            } else if (AbstractC1199u.b0(J.l(), cVarK)) {
                enumC0937i = EnumC0937i.MUTABLE;
            } else {
                continue;
            }
            if (enumC0937i2 != null && enumC0937i2 != enumC0937i) {
                return null;
            }
            enumC0937i2 = enumC0937i;
        }
        return enumC0937i2;
    }

    public final C0940l h(Iterable iterable, Function1 function1) {
        p026bb.n.g(iterable, "annotations");
        p026bb.n.g(function1, "forceWarning");
        Iterator it = iterable.iterator();
        C0940l c0940l = null;
        while (it.hasNext()) {
            C0940l c0940lI = i(it.next(), function1);
            if (c0940l != null) {
                if (c0940lI != null && !p026bb.n.c(c0940lI, c0940l) && (!c0940lI.d() || c0940l.d())) {
                    if (c0940lI.d() || !c0940l.d()) {
                        return null;
                    }
                }
            }
            c0940l = c0940lI;
        }
        return c0940l;
    }

    protected abstract Qb.c k(Object obj);

    protected abstract Object l(Object obj);

    protected abstract Iterable m(Object obj);

    public abstract boolean o();

    public final boolean p(Object obj) {
        p026bb.n.g(obj, "annotation");
        Object objJ = j(obj, ob.o.a.f40889H);
        if (objJ == null) {
            return false;
        }
        Iterable iterableC = c(objJ, false);
        if ((iterableC instanceof Collection) && ((Collection) iterableC).isEmpty()) {
            return false;
        }
        Iterator it = iterableC.iterator();
        while (it.hasNext()) {
            if (p026bb.n.c((String) it.next(), "TYPE")) {
                return true;
            }
        }
        return false;
    }

    public final Object v(Object obj) {
        Object objV;
        p026bb.n.g(obj, "annotation");
        if (this.f609a.d().f()) {
            return null;
        }
        if (AbstractC1199u.b0(J.a(), k(obj)) || n(obj, J.f())) {
            return obj;
        }
        if (!n(obj, J.h())) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.f610b;
        Object objL = l(obj);
        Object obj2 = concurrentHashMap.get(objL);
        if (obj2 != null) {
            return obj2;
        }
        Iterator it = m(obj).iterator();
        do {
            if (!it.hasNext()) {
                objV = null;
                break;
            }
            objV = v(it.next());
        } while (objV == null);
        if (objV == null) {
            return null;
        }
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(objL, objV);
        return objPutIfAbsent == null ? objV : objPutIfAbsent;
    }
}
