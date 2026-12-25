package p095g9;

import java.util.Iterator;
import java.util.List;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f35951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f35952b;

    public d(List list) {
        n.g(list, "logHandlers");
        this.f35951a = list;
        this.f35952b = 4;
    }

    public static /* synthetic */ void b(d dVar, String str, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        dVar.a(str, th);
    }

    private final void d(c cVar, String str, Throwable th) {
        if (c.f35940r.a(cVar) >= this.f35952b) {
            Iterator it = this.f35951a.iterator();
            while (it.hasNext()) {
                ((a) it.next()).a(cVar, str, th);
            }
        }
    }

    static /* synthetic */ void e(d dVar, c cVar, String str, Throwable th, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            th = null;
        }
        dVar.d(cVar, str, th);
    }

    public static /* synthetic */ void g(d dVar, String str, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        dVar.f(str, th);
    }

    public final void a(String str, Throwable th) {
        n.g(str, "message");
        d(c.Error, str, th);
    }

    public final void c(String str) {
        n.g(str, "message");
        e(this, c.Info, str, null, 4, null);
    }

    public final void f(String str, Throwable th) {
        n.g(str, "message");
        d(c.Warn, str, th);
    }
}
