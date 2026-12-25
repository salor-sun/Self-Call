package p277t9;

import Ma.v;
import Na.O;
import java.util.Map;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f43254a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f43255b = O.l(v.a("success", new g(new long[]{0, 40, 100, 40}, new int[]{0, 50, 0, 60}, new long[]{0, 40, 100, 40})), v.a("warning", new g(new long[]{0, 40, 120, 60}, new int[]{0, 40, 0, 60}, new long[]{0, 40, 120, 60})), v.a("error", new g(new long[]{0, 60, 100, 40, 80, 50}, new int[]{0, 50, 0, 40, 0, 50}, new long[]{0, 60, 100, 40, 80, 50})));

    private e() {
    }

    public final g a(String str) throws c {
        n.g(str, "type");
        Object obj = f43255b.get(str);
        if (obj != null) {
            return (g) obj;
        }
        throw new c("'type' must be one of ['success', 'warning', 'error']. Obtained '" + str + "'.");
    }
}
