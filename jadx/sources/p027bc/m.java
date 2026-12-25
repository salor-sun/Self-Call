package p027bc;

import Na.AbstractC1199u;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m {
    public static final Set a(Iterable iterable) {
        n.g(iterable, "<this>");
        HashSet hashSet = new HashSet();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Set setG = ((k) it.next()).g();
            if (setG == null) {
                return null;
            }
            AbstractC1199u.B(hashSet, setG);
        }
        return hashSet;
    }
}
