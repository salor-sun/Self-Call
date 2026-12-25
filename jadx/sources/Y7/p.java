package Y7;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class p extends j {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final /* synthetic */ IBinder f18997r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final /* synthetic */ s f18998s;

    p(s sVar, IBinder iBinder) {
        this.f18998s = sVar;
        this.f18997r = iBinder;
    }

    @Override // Y7.j
    public final void a() {
        this.f18998s.f19000a.f19014m = e.x(this.f18997r);
        t.n(this.f18998s.f19000a);
        this.f18998s.f19000a.f19008g = false;
        Iterator it = this.f18998s.f19000a.f19005d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f18998s.f19000a.f19005d.clear();
    }
}
