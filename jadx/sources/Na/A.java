package Na;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class A extends AbstractC1204z {
    public static void A(List list, Comparator comparator) {
        p026bb.n.g(list, "<this>");
        p026bb.n.g(comparator, "comparator");
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }

    public static void z(List list) {
        p026bb.n.g(list, "<this>");
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }
}
