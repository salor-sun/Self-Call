package W2;

import android.os.Bundle;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static Bundle a(Bundle bundle) {
        n.g(bundle, "source");
        return bundle;
    }

    public static final void b(Bundle bundle, Bundle bundle2) {
        n.g(bundle2, "from");
        bundle.putAll(bundle2);
    }

    public static final void c(Bundle bundle, String str, Bundle bundle2) {
        n.g(str, "key");
        n.g(bundle2, "value");
        bundle.putBundle(str, bundle2);
    }

    public static final void d(Bundle bundle, String str, List list) {
        n.g(str, "key");
        n.g(list, "value");
        bundle.putStringArrayList(str, k.a(list));
    }

    public static final void e(Bundle bundle, String str) {
        n.g(str, "key");
        bundle.remove(str);
    }
}
