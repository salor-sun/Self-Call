package Wb;

import Na.AbstractC1193n;
import Na.AbstractC1199u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p126ic.AbstractC2530d0;
import p126ic.S;
import p251rb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f18258a = new i();

    private i() {
    }

    private final C1562b c(List list, H h10, p209ob.l lVar) {
        List listU0 = AbstractC1199u.U0(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listU0.iterator();
        while (it.hasNext()) {
            g gVarF = f(this, it.next(), null, 2, null);
            if (gVarF != null) {
                arrayList.add(gVarF);
            }
        }
        if (h10 == null) {
            return new C1562b(arrayList, new h(lVar));
        }
        AbstractC2530d0 abstractC2530d0P = h10.p().P(lVar);
        p026bb.n.f(abstractC2530d0P, "getPrimitiveArrayKotlinType(...)");
        return new z(arrayList, abstractC2530d0P);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S d(p209ob.l lVar, H h10) {
        p026bb.n.g(h10, "it");
        AbstractC2530d0 abstractC2530d0P = h10.p().P(lVar);
        p026bb.n.f(abstractC2530d0P, "getPrimitiveArrayKotlinType(...)");
        return abstractC2530d0P;
    }

    public static /* synthetic */ g f(i iVar, Object obj, H h10, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            h10 = null;
        }
        return iVar.e(obj, h10);
    }

    public final C1562b b(List list, S s10) {
        p026bb.n.g(list, "value");
        p026bb.n.g(s10, "type");
        return new z(list, s10);
    }

    public final g e(Object obj, H h10) {
        if (obj instanceof Byte) {
            return new C1564d(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new w(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new n(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new t(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            return new C1565e(((Character) obj).charValue());
        }
        if (obj instanceof Float) {
            return new m(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new j(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            return new C1563c(((Boolean) obj).booleanValue());
        }
        if (obj instanceof String) {
            return new x((String) obj);
        }
        if (obj instanceof byte[]) {
            return c(AbstractC1193n.C0((byte[]) obj), h10, p209ob.l.BYTE);
        }
        if (obj instanceof short[]) {
            return c(AbstractC1193n.J0((short[]) obj), h10, p209ob.l.SHORT);
        }
        if (obj instanceof int[]) {
            return c(AbstractC1193n.G0((int[]) obj), h10, p209ob.l.INT);
        }
        if (obj instanceof long[]) {
            return c(AbstractC1193n.H0((long[]) obj), h10, p209ob.l.LONG);
        }
        if (obj instanceof char[]) {
            return c(AbstractC1193n.D0((char[]) obj), h10, p209ob.l.CHAR);
        }
        if (obj instanceof float[]) {
            return c(AbstractC1193n.F0((float[]) obj), h10, p209ob.l.FLOAT);
        }
        if (obj instanceof double[]) {
            return c(AbstractC1193n.E0((double[]) obj), h10, p209ob.l.DOUBLE);
        }
        if (obj instanceof boolean[]) {
            return c(AbstractC1193n.K0((boolean[]) obj), h10, p209ob.l.BOOLEAN);
        }
        if (obj == null) {
            return new u();
        }
        return null;
    }
}
