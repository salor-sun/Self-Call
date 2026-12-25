package Y7;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class t {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Map f19001o = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f19002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f19003b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f19008g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Intent f19009h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ServiceConnection f19013l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private IInterface f19014m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final X7.i f19015n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f19005d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f19006e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f19007f = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final IBinder.DeathRecipient f19011j = new IBinder.DeathRecipient() { // from class: Y7.l
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            t.h(this.f18993a);
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f19012k = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f19004c = "com.google.android.finsky.inappreviewservice.InAppReviewService";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final WeakReference f19010i = new WeakReference(null);

    public t(Context context, i iVar, String str, Intent intent, X7.i iVar2, o oVar, byte[] bArr) {
        this.f19002a = context;
        this.f19003b = iVar;
        this.f19009h = intent;
        this.f19015n = iVar2;
    }

    public static /* synthetic */ void h(t tVar) {
        tVar.f19003b.d("reportBinderDeath", new Object[0]);
        android.support.v4.media.session.b.a(tVar.f19010i.get());
        tVar.f19003b.d("%s : Binder has died.", tVar.f19004c);
        Iterator it = tVar.f19005d.iterator();
        while (it.hasNext()) {
            ((j) it.next()).c(tVar.s());
        }
        tVar.f19005d.clear();
        tVar.t();
    }

    static /* bridge */ /* synthetic */ void m(t tVar, j jVar) {
        if (tVar.f19014m != null || tVar.f19008g) {
            if (!tVar.f19008g) {
                jVar.run();
                return;
            } else {
                tVar.f19003b.d("Waiting to bind to the service.", new Object[0]);
                tVar.f19005d.add(jVar);
                return;
            }
        }
        tVar.f19003b.d("Initiate binding to the service.", new Object[0]);
        tVar.f19005d.add(jVar);
        s sVar = new s(tVar, null);
        tVar.f19013l = sVar;
        tVar.f19008g = true;
        if (tVar.f19002a.bindService(tVar.f19009h, sVar, 1)) {
            return;
        }
        tVar.f19003b.d("Failed to bind to the service.", new Object[0]);
        tVar.f19008g = false;
        Iterator it = tVar.f19005d.iterator();
        while (it.hasNext()) {
            ((j) it.next()).c(new u());
        }
        tVar.f19005d.clear();
    }

    static /* bridge */ /* synthetic */ void n(t tVar) {
        tVar.f19003b.d("linkToDeath", new Object[0]);
        try {
            tVar.f19014m.asBinder().linkToDeath(tVar.f19011j, 0);
        } catch (RemoteException e10) {
            tVar.f19003b.c(e10, "linkToDeath failed", new Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void o(t tVar) {
        tVar.f19003b.d("unlinkToDeath", new Object[0]);
        tVar.f19014m.asBinder().unlinkToDeath(tVar.f19011j, 0);
    }

    private final RemoteException s() {
        return new RemoteException(String.valueOf(this.f19004c).concat(" : Binder has died."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        synchronized (this.f19007f) {
            try {
                Iterator it = this.f19006e.iterator();
                while (it.hasNext()) {
                    ((A7.g) it.next()).c(s());
                }
                this.f19006e.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Handler c() {
        Handler handler;
        Map map = f19001o;
        synchronized (map) {
            try {
                if (!map.containsKey(this.f19004c)) {
                    HandlerThread handlerThread = new HandlerThread(this.f19004c, 10);
                    handlerThread.start();
                    map.put(this.f19004c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.f19004c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final IInterface e() {
        return this.f19014m;
    }

    public final void p(j jVar, final A7.g gVar) {
        synchronized (this.f19007f) {
            this.f19006e.add(gVar);
            gVar.a().a(new A7.b() { // from class: Y7.k
                @Override // A7.b
                public final void a(A7.f fVar) {
                    this.f18991a.q(gVar, fVar);
                }
            });
        }
        synchronized (this.f19007f) {
            try {
                if (this.f19012k.getAndIncrement() > 0) {
                    this.f19003b.a("Already connected to the service.", new Object[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        c().post(new m(this, jVar.b(), jVar));
    }

    final /* synthetic */ void q(A7.g gVar, A7.f fVar) {
        synchronized (this.f19007f) {
            this.f19006e.remove(gVar);
        }
    }

    public final void r(A7.g gVar) {
        synchronized (this.f19007f) {
            this.f19006e.remove(gVar);
        }
        synchronized (this.f19007f) {
            try {
                if (this.f19012k.get() > 0 && this.f19012k.decrementAndGet() > 0) {
                    this.f19003b.d("Leaving the connection open for other ongoing calls.", new Object[0]);
                } else {
                    c().post(new n(this));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
