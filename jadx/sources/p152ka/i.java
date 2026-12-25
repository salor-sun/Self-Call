package p152ka;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p012ab.a;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f38568a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f38569b = new ArrayList();

    private i() {
    }

    public final void a(a aVar) {
        n.g(aVar, "observer");
        f38569b.remove(aVar);
    }

    public final void b() {
        Iterator it = f38569b.iterator();
        while (it.hasNext()) {
            ((a) it.next()).invoke();
        }
    }

    public final void c(a aVar) {
        n.g(aVar, "observer");
        f38569b.add(aVar);
    }
}
