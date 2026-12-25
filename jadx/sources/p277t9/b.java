package p277t9;

import Ma.v;
import Na.O;
import java.util.Map;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f43252a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f43253b = O.l(v.a("light", new g(new long[]{0, 50}, new int[]{0, 30}, new long[]{0, 20})), v.a("soft", new g(new long[]{0, 50}, new int[]{0, 30}, new long[]{0, 20})), v.a("medium", new g(new long[]{0, 43}, new int[]{0, 50}, new long[]{0, 43})), v.a("rigid", new g(new long[]{0, 43}, new int[]{0, 50}, new long[]{0, 43})), v.a("heavy", new g(new long[]{0, 60}, new int[]{0, 70}, new long[]{0, 61})));

    private b() {
    }

    public final g a(String str) throws c {
        n.g(str, "style");
        Object obj = f43253b.get(str);
        if (obj != null) {
            return (g) obj;
        }
        throw new c("'style' must be one of ['light', 'medium', 'heavy', 'rigid', 'soft']. Obtained " + str + "'.");
    }
}
