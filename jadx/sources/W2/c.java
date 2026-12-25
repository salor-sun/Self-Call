package W2;

import Na.O;
import android.os.Bundle;
import java.util.List;
import java.util.Map;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static Bundle a(Bundle bundle) {
        n.g(bundle, "source");
        return bundle;
    }

    public static final boolean b(Bundle bundle, String str) {
        n.g(str, "key");
        return bundle.containsKey(str);
    }

    public static final Bundle c(Bundle bundle, String str) {
        n.g(str, "key");
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        d.a(str);
        throw new Ma.g();
    }

    public static final Bundle d(Bundle bundle, String str) {
        n.g(str, "key");
        return bundle.getBundle(str);
    }

    public static final List e(Bundle bundle, String str) {
        n.g(str, "key");
        return bundle.getStringArrayList(str);
    }

    public static final boolean f(Bundle bundle) {
        return bundle.isEmpty();
    }

    public static final Map g(Bundle bundle) {
        Map mapD = O.d(bundle.size());
        for (String str : bundle.keySet()) {
            n.d(str);
            mapD.put(str, bundle.get(str));
        }
        return O.b(mapD);
    }
}
