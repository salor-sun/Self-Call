package S3;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile r f16162d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f16163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Set f16164b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16165c;

    class a implements Z3.f.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f16166a;

        a(Context context) {
            this.f16166a = context;
        }

        @Override // Z3.f.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.f16166a.getSystemService("connectivity");
        }
    }

    class b implements S3.b.a {
        b() {
        }

        @Override // S3.b.a
        public void a(boolean z10) {
            ArrayList arrayList;
            Z3.l.b();
            synchronized (r.this) {
                arrayList = new ArrayList(r.this.f16164b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((S3.b.a) it.next()).a(z10);
            }
        }
    }

    private interface c {
        void a();

        boolean b();
    }

    private static final class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f16169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final S3.b.a f16170b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Z3.f.b f16171c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ConnectivityManager.NetworkCallback f16172d = new a();

        class a extends ConnectivityManager.NetworkCallback {

            /* JADX INFO: renamed from: S3.r$d$a$a, reason: collision with other inner class name */
            class RunnableC0235a implements Runnable {

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ boolean f16174q;

                RunnableC0235a(boolean z10) {
                    this.f16174q = z10;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.a(this.f16174q);
                }
            }

            a() {
            }

            private void b(boolean z10) {
                Z3.l.v(new RunnableC0235a(z10));
            }

            void a(boolean z10) {
                Z3.l.b();
                d dVar = d.this;
                boolean z11 = dVar.f16169a;
                dVar.f16169a = z10;
                if (z11 != z10) {
                    dVar.f16170b.a(z10);
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                b(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                b(false);
            }
        }

        d(Z3.f.b bVar, S3.b.a aVar) {
            this.f16171c = bVar;
            this.f16170b = aVar;
        }

        @Override // S3.r.c
        public void a() {
            ((ConnectivityManager) this.f16171c.get()).unregisterNetworkCallback(this.f16172d);
        }

        @Override // S3.r.c
        public boolean b() {
            this.f16169a = ((ConnectivityManager) this.f16171c.get()).getActiveNetwork() != null;
            try {
                ((ConnectivityManager) this.f16171c.get()).registerDefaultNetworkCallback(this.f16172d);
                return true;
            } catch (RuntimeException e10) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register callback", e10);
                }
                return false;
            }
        }
    }

    private r(Context context) {
        this.f16163a = new d(Z3.f.a(new a(context)), new b());
    }

    static r a(Context context) {
        if (f16162d == null) {
            synchronized (r.class) {
                try {
                    if (f16162d == null) {
                        f16162d = new r(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f16162d;
    }

    private void b() {
        if (this.f16165c || this.f16164b.isEmpty()) {
            return;
        }
        this.f16165c = this.f16163a.b();
    }

    private void c() {
        if (this.f16165c && this.f16164b.isEmpty()) {
            this.f16163a.a();
            this.f16165c = false;
        }
    }

    synchronized void d(S3.b.a aVar) {
        this.f16164b.add(aVar);
        b();
    }

    synchronized void e(S3.b.a aVar) {
        this.f16164b.remove(aVar);
        c();
    }
}
