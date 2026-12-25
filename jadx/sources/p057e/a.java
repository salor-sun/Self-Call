package p057e;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f34341a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Context f34342b;

    public final void a(b bVar) {
        n.g(bVar, "listener");
        Context context = this.f34342b;
        if (context != null) {
            bVar.a(context);
        }
        this.f34341a.add(bVar);
    }

    public final void b() {
        this.f34342b = null;
    }

    public final void c(Context context) {
        n.g(context, "context");
        this.f34342b = context;
        Iterator it = this.f34341a.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(context);
        }
    }
}
