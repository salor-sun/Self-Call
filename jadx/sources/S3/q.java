package S3;

import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f16159a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f16160b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16161c;

    public boolean a(V3.c cVar) {
        boolean z10 = true;
        if (cVar == null) {
            return true;
        }
        boolean zRemove = this.f16159a.remove(cVar);
        if (!this.f16160b.remove(cVar) && !zRemove) {
            z10 = false;
        }
        if (z10) {
            cVar.clear();
        }
        return z10;
    }

    public void b() {
        Iterator it = Z3.l.k(this.f16159a).iterator();
        while (it.hasNext()) {
            a((V3.c) it.next());
        }
        this.f16160b.clear();
    }

    public void c() {
        this.f16161c = true;
        for (V3.c cVar : Z3.l.k(this.f16159a)) {
            if (cVar.isRunning() || cVar.isComplete()) {
                cVar.clear();
                this.f16160b.add(cVar);
            }
        }
    }

    public void d() {
        this.f16161c = true;
        for (V3.c cVar : Z3.l.k(this.f16159a)) {
            if (cVar.isRunning()) {
                cVar.pause();
                this.f16160b.add(cVar);
            }
        }
    }

    public void e() {
        for (V3.c cVar : Z3.l.k(this.f16159a)) {
            if (!cVar.isComplete() && !cVar.isCleared()) {
                cVar.clear();
                if (this.f16161c) {
                    this.f16160b.add(cVar);
                } else {
                    cVar.begin();
                }
            }
        }
    }

    public void f() {
        this.f16161c = false;
        for (V3.c cVar : Z3.l.k(this.f16159a)) {
            if (!cVar.isComplete() && !cVar.isRunning()) {
                cVar.begin();
            }
        }
        this.f16160b.clear();
    }

    public void g(V3.c cVar) {
        this.f16159a.add(cVar);
        if (!this.f16161c) {
            cVar.begin();
            return;
        }
        cVar.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f16160b.add(cVar);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f16159a.size() + ", isPaused=" + this.f16161c + "}";
    }
}
