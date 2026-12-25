package Na;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: Na.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1200v {
    public static List a(List list) {
        p026bb.n.g(list, "builder");
        return ((Oa.b) list).E();
    }

    public static final Object[] b(Object[] objArr, boolean z10) {
        p026bb.n.g(objArr, "<this>");
        if (z10 && p026bb.n.c(objArr.getClass(), Object[].class)) {
            return objArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length, Object[].class);
        p026bb.n.f(objArrCopyOf, "copyOf(...)");
        return objArrCopyOf;
    }

    public static List c() {
        return new Oa.b(0, 1, null);
    }

    public static List d(int i10) {
        return new Oa.b(i10);
    }

    public static List e(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        p026bb.n.f(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static Object[] f(int i10, Object[] objArr) {
        p026bb.n.g(objArr, "array");
        if (i10 < objArr.length) {
            objArr[i10] = null;
        }
        return objArr;
    }
}
