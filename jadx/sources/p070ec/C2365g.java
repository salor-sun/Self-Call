package p070ec;

import Lb.b;
import Na.AbstractC1199u;
import Na.N;
import Na.O;
import Nb.d;
import Qb.f;
import Wb.A;
import Wb.B;
import Wb.C;
import Wb.C1561a;
import Wb.C1562b;
import Wb.C1563c;
import Wb.C1564d;
import Wb.C1565e;
import Wb.D;
import Wb.g;
import Wb.j;
import Wb.k;
import Wb.l;
import Wb.m;
import Wb.s;
import Wb.t;
import Wb.w;
import Wb.x;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import p026bb.n;
import p126ic.AbstractC2530d0;
import p126ic.S;
import p209ob.i;
import p251rb.AbstractC2950y;
import p251rb.H;
import p251rb.InterfaceC2930d;
import p251rb.InterfaceC2931e;
import p251rb.InterfaceC2934h;
import p251rb.M;
import p251rb.h0;
import p251rb.t0;
import p265sb.c;

/* JADX INFO: renamed from: ec.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2365g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H f34726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final M f34727b;

    /* JADX INFO: renamed from: ec.g$a */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f34728a;

        static {
            int[] iArr = new int[b.C0139b.c.EnumC0142c.values().length];
            try {
                iArr[b.C0139b.c.EnumC0142c.BYTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.C0139b.c.EnumC0142c.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.C0139b.c.EnumC0142c.SHORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.C0139b.c.EnumC0142c.INT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[b.C0139b.c.EnumC0142c.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[b.C0139b.c.EnumC0142c.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[b.C0139b.c.EnumC0142c.DOUBLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[b.C0139b.c.EnumC0142c.BOOLEAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[b.C0139b.c.EnumC0142c.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[b.C0139b.c.EnumC0142c.CLASS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[b.C0139b.c.EnumC0142c.ENUM.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[b.C0139b.c.EnumC0142c.ANNOTATION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[b.C0139b.c.EnumC0142c.ARRAY.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            f34728a = iArr;
        }
    }

    public C2365g(H h10, M m10) {
        n.g(h10, "module");
        n.g(m10, "notFoundClasses");
        this.f34726a = h10;
        this.f34727b = m10;
    }

    private final boolean b(g gVar, S s10, b.C0139b.c cVar) {
        b.C0139b.c.EnumC0142c enumC0142cS = cVar.S();
        int i10 = enumC0142cS == null ? -1 : a.f34728a[enumC0142cS.ordinal()];
        if (i10 == 10) {
            InterfaceC2934h interfaceC2934hR = s10.U0().r();
            InterfaceC2931e interfaceC2931e = interfaceC2934hR instanceof InterfaceC2931e ? (InterfaceC2931e) interfaceC2934hR : null;
            return interfaceC2931e == null || i.m0(interfaceC2931e);
        }
        if (i10 != 13) {
            return n.c(gVar.a(this.f34726a), s10);
        }
        if (!(gVar instanceof C1562b) || ((List) ((C1562b) gVar).b()).size() != cVar.J().size()) {
            throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + gVar).toString());
        }
        S sL = c().l(s10);
        if (sL == null) {
            return false;
        }
        C1562b c1562b = (C1562b) gVar;
        Iterable iterableM = AbstractC1199u.m((Collection) c1562b.b());
        if ((iterableM instanceof Collection) && ((Collection) iterableM).isEmpty()) {
            return true;
        }
        Iterator it = iterableM.iterator();
        while (it.hasNext()) {
            int iNextInt = ((N) it).nextInt();
            g gVar2 = (g) ((List) c1562b.b()).get(iNextInt);
            b.C0139b.c cVarH = cVar.H(iNextInt);
            n.f(cVarH, "getArrayElement(...)");
            if (!b(gVar2, sL, cVarH)) {
                return false;
            }
        }
        return true;
    }

    private final i c() {
        return this.f34726a.p();
    }

    private final Pair d(b.C0139b c0139b, Map map, d dVar) {
        t0 t0Var = (t0) map.get(L.b(dVar, c0139b.w()));
        if (t0Var == null) {
            return null;
        }
        f fVarB = L.b(dVar, c0139b.w());
        S type = t0Var.getType();
        n.f(type, "getType(...)");
        b.C0139b.c cVarX = c0139b.x();
        n.f(cVarX, "getValue(...)");
        return new Pair(fVarB, g(type, cVarX, dVar));
    }

    private final InterfaceC2931e e(Qb.b bVar) {
        return AbstractC2950y.d(this.f34726a, bVar, this.f34727b);
    }

    private final g g(S s10, b.C0139b.c cVar, d dVar) {
        g gVarF = f(s10, cVar, dVar);
        if (!b(gVarF, s10, cVar)) {
            gVarF = null;
        }
        if (gVarF != null) {
            return gVarF;
        }
        return l.f18261b.a("Unexpected argument value: actual type " + cVar.S() + " != expected type " + s10);
    }

    public final c a(b bVar, d dVar) {
        n.g(bVar, "proto");
        n.g(dVar, "nameResolver");
        InterfaceC2931e interfaceC2931eE = e(L.a(dVar, bVar.A()));
        Map mapI = O.i();
        if (bVar.x() != 0 && !p154kc.l.m(interfaceC2931eE) && Ub.i.t(interfaceC2931eE)) {
            Collection collectionI = interfaceC2931eE.i();
            n.f(collectionI, "getConstructors(...)");
            InterfaceC2930d interfaceC2930d = (InterfaceC2930d) AbstractC1199u.J0(collectionI);
            if (interfaceC2930d != null) {
                List listK = interfaceC2930d.k();
                n.f(listK, "getValueParameters(...)");
                LinkedHashMap linkedHashMap = new LinkedHashMap(p111hb.g.e(O.e(AbstractC1199u.w(listK, 10)), 16));
                for (Object obj : listK) {
                    linkedHashMap.put(((t0) obj).getName(), obj);
                }
                List<b.C0139b> listY = bVar.y();
                n.f(listY, "getArgumentList(...)");
                ArrayList arrayList = new ArrayList();
                for (b.C0139b c0139b : listY) {
                    n.d(c0139b);
                    Pair pairD = d(c0139b, linkedHashMap, dVar);
                    if (pairD != null) {
                        arrayList.add(pairD);
                    }
                }
                mapI = O.r(arrayList);
            }
        }
        return new p265sb.d(interfaceC2931eE.r(), mapI, h0.f42540a);
    }

    public final g f(S s10, b.C0139b.c cVar, d dVar) {
        n.g(s10, "expectedType");
        n.g(cVar, "value");
        n.g(dVar, "nameResolver");
        Boolean boolD = Nb.b.f11705P.d(cVar.O());
        n.f(boolD, "get(...)");
        boolean zBooleanValue = boolD.booleanValue();
        b.C0139b.c.EnumC0142c enumC0142cS = cVar.S();
        switch (enumC0142cS == null ? -1 : a.f34728a[enumC0142cS.ordinal()]) {
            case 1:
                byte bQ = (byte) cVar.Q();
                return zBooleanValue ? new A(bQ) : new C1564d(bQ);
            case 2:
                return new C1565e((char) cVar.Q());
            case 3:
                short sQ = (short) cVar.Q();
                return zBooleanValue ? new D(sQ) : new w(sQ);
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                int iQ = (int) cVar.Q();
                return zBooleanValue ? new B(iQ) : new Wb.n(iQ);
            case 5:
                long jQ = cVar.Q();
                return zBooleanValue ? new C(jQ) : new t(jQ);
            case 6:
                return new m(cVar.P());
            case 7:
                return new j(cVar.M());
            case 8:
                return new C1563c(cVar.Q() != 0);
            case 9:
                return new x(dVar.getString(cVar.R()));
            case 10:
                return new s(L.a(dVar, cVar.K()), cVar.G());
            case 11:
                return new k(L.a(dVar, cVar.K()), L.b(dVar, cVar.N()));
            case 12:
                b bVarF = cVar.F();
                n.f(bVarF, "getAnnotation(...)");
                return new C1561a(a(bVarF, dVar));
            case 13:
                Wb.i iVar = Wb.i.f18258a;
                List<b.C0139b.c> listJ = cVar.J();
                n.f(listJ, "getArrayElementList(...)");
                ArrayList arrayList = new ArrayList(AbstractC1199u.w(listJ, 10));
                for (b.C0139b.c cVar2 : listJ) {
                    AbstractC2530d0 abstractC2530d0I = c().i();
                    n.f(abstractC2530d0I, "getAnyType(...)");
                    n.d(cVar2);
                    arrayList.add(f(abstractC2530d0I, cVar2, dVar));
                }
                return iVar.b(arrayList, s10);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + cVar.S() + " (expected " + s10 + ')').toString());
        }
    }
}
