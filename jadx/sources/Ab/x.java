package Ab;

import Ib.C0940l;
import Ib.EnumC0939k;
import Na.AbstractC1199u;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List f646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f650e;

    static {
        EnumC0630c enumC0630c = EnumC0630c.FIELD;
        EnumC0630c enumC0630c2 = EnumC0630c.METHOD_RETURN_TYPE;
        EnumC0630c enumC0630c3 = EnumC0630c.VALUE_PARAMETER;
        List listO = AbstractC1199u.o(enumC0630c, enumC0630c2, enumC0630c3, EnumC0630c.TYPE_PARAMETER_BOUNDS, EnumC0630c.TYPE_USE);
        f646a = listO;
        List listE = AbstractC1199u.e(enumC0630c3);
        f647b = listE;
        Qb.c cVarK = J.k();
        EnumC0939k enumC0939k = EnumC0939k.NOT_NULL;
        Map mapL = Na.O.l(Ma.v.a(cVarK, new w(new C0940l(enumC0939k, false, 2, null), listO, false)), Ma.v.a(J.i(), new w(new C0940l(enumC0939k, false, 2, null), listO, false)), Ma.v.a(J.j(), new w(new C0940l(EnumC0939k.FORCE_FLEXIBILITY, false, 2, null), listO, false, 4, null)));
        f648c = mapL;
        Map mapL2 = Na.O.l(Ma.v.a(J.d(), new w(new C0940l(enumC0939k, false, 2, null), listE, false, 4, null)), Ma.v.a(J.e(), new w(new C0940l(EnumC0939k.NULLABLE, false, 2, null), listE, false, 4, null)));
        f649d = mapL2;
        f650e = Na.O.o(mapL, mapL2);
    }

    public static final Map a() {
        return f650e;
    }

    public static final Map b() {
        return f648c;
    }
}
