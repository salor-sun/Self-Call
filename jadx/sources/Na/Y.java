package Na;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Y {
    public static Set a(Set set) {
        p026bb.n.g(set, "builder");
        return ((Oa.h) set).b();
    }

    public static Set b() {
        return new Oa.h();
    }

    public static Set c(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        p026bb.n.f(setSingleton, "singleton(...)");
        return setSingleton;
    }
}
