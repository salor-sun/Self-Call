package Na;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Z extends Y {
    public static Set d() {
        return J.f11648q;
    }

    public static LinkedHashSet e(Object... objArr) {
        p026bb.n.g(objArr, "elements");
        return (LinkedHashSet) AbstractC1197s.B0(objArr, new LinkedHashSet(Q.e(objArr.length)));
    }

    public static final Set f(Set set) {
        p026bb.n.g(set, "<this>");
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : Y.c(set.iterator().next());
        }
        return d();
    }

    public static Set g(Object... objArr) {
        p026bb.n.g(objArr, "elements");
        return AbstractC1197s.V0(objArr);
    }
}
