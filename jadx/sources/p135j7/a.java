package p135j7;

import W6.d;
import android.util.SparseArray;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SparseArray f38364a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static HashMap f38365b;

    static {
        HashMap map = new HashMap();
        f38365b = map;
        map.put(d.DEFAULT, 0);
        f38365b.put(d.VERY_LOW, 1);
        f38365b.put(d.HIGHEST, 2);
        for (d dVar : f38365b.keySet()) {
            f38364a.append(((Integer) f38365b.get(dVar)).intValue(), dVar);
        }
    }

    public static int a(d dVar) {
        Integer num = (Integer) f38365b.get(dVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + dVar);
    }

    public static d b(int i10) {
        d dVar = (d) f38364a.get(i10);
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i10);
    }
}
