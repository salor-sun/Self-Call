package R8;

import Na.AbstractC1199u;
import android.app.Application;
import android.content.res.Configuration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f15476a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static List f15477b;

    private a() {
    }

    private final List a(Application application) {
        List list = f15477b;
        if (list != null) {
            return list;
        }
        List listA = c.f15478b.a();
        ArrayList arrayList = new ArrayList();
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            List listE = ((p067e9.g) it.next()).e(application);
            p026bb.n.f(listE, "createApplicationLifecycleListeners(...)");
            AbstractC1199u.B(arrayList, listE);
        }
        f15477b = arrayList;
        return arrayList;
    }

    public static final void b(Application application) {
        p026bb.n.g(application, "application");
        Iterator it = f15476a.a(application).iterator();
        while (it.hasNext()) {
            ((p067e9.b) it.next()).a(application);
        }
    }

    public static final void c(Application application, Configuration configuration) {
        p026bb.n.g(application, "application");
        p026bb.n.g(configuration, "newConfig");
        Iterator it = f15476a.a(application).iterator();
        while (it.hasNext()) {
            ((p067e9.b) it.next()).onConfigurationChanged(configuration);
        }
    }
}
