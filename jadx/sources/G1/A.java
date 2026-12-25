package G1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static A f6090f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f6091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f6092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f6093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6095e;

    private static final class b {

        private static final class a extends TelephonyCallback implements TelephonyCallback.DisplayInfoListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final A f6096a;

            public a(A a10) {
                this.f6096a = a10;
            }

            public void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
                int overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType();
                this.f6096a.m(overrideNetworkType == 3 || overrideNetworkType == 4 || overrideNetworkType == 5 ? 10 : 5);
            }
        }

        public static void a(Context context, A a10) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) AbstractC0879a.e((TelephonyManager) context.getSystemService("phone"));
                a aVar = new a(a10);
                telephonyManager.registerTelephonyCallback(a10.f6091a, aVar);
                telephonyManager.unregisterTelephonyCallback(aVar);
            } catch (RuntimeException unused) {
                a10.m(5);
            }
        }
    }

    public interface c {
        void a(int i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f6097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f6098b;

        public d(c cVar, Executor executor) {
            this.f6097a = new WeakReference(cVar);
            this.f6098b = executor;
        }

        public static /* synthetic */ void a(d dVar) {
            c cVar = (c) dVar.f6097a.get();
            if (cVar != null) {
                cVar.a(A.this.g());
            }
        }

        public void b() {
            this.f6098b.execute(new Runnable() { // from class: G1.E
                @Override // java.lang.Runnable
                public final void run() {
                    A.d.a(this.f6101q);
                }
            });
        }

        public boolean c() {
            return this.f6097a.get() == null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    final class e extends BroadcastReceiver {
        private e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(final Context context, Intent intent) {
            A.this.f6091a.execute(new Runnable() { // from class: G1.F
                @Override // java.lang.Runnable
                public final void run() {
                    A.this.i(context);
                }
            });
        }
    }

    private A(final Context context) {
        Executor executorA = AbstractC0880b.a();
        this.f6091a = executorA;
        this.f6092b = new CopyOnWriteArrayList();
        this.f6093c = new Object();
        this.f6094d = 0;
        executorA.execute(new Runnable() { // from class: G1.z
            @Override // java.lang.Runnable
            public final void run() {
                this.f6238q.j(context);
            }
        });
    }

    public static synchronized A e(Context context) {
        try {
            if (f6090f == null) {
                f6090f = new A(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f6090f;
    }

    private static int f(NetworkInfo networkInfo) {
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
                return 3;
            case 3:
            case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 17:
                return 4;
            case 13:
                return 5;
            case IntBufferBatchMountItem.INSTRUCTION_REMOVE /* 16 */:
            case 19:
            default:
                return 6;
            case 18:
                return 2;
            case 20:
                return Build.VERSION.SDK_INT >= 29 ? 9 : 0;
        }
    }

    private static int h(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i10 = 0;
        if (connectivityManager == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            i10 = 1;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type == 1) {
                        return 2;
                    }
                    if (type != 4 && type != 5) {
                        if (type != 6) {
                            return type != 9 ? 8 : 7;
                        }
                        return 5;
                    }
                }
                return f(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(Context context) {
        int iH = h(context);
        if (Build.VERSION.SDK_INT < 31 || iH != 5) {
            m(iH);
        } else {
            b.a(context, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new e(), intentFilter);
    }

    private void l() {
        for (d dVar : this.f6092b) {
            if (dVar.c()) {
                this.f6092b.remove(dVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(int i10) {
        l();
        synchronized (this.f6093c) {
            try {
                if (this.f6095e && this.f6094d == i10) {
                    return;
                }
                this.f6095e = true;
                this.f6094d = i10;
                Iterator it = this.f6092b.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int g() {
        int i10;
        synchronized (this.f6093c) {
            i10 = this.f6094d;
        }
        return i10;
    }

    public void k(c cVar, Executor executor) {
        boolean z10;
        l();
        d dVar = new d(cVar, executor);
        synchronized (this.f6093c) {
            this.f6092b.add(dVar);
            z10 = this.f6095e;
        }
        if (z10) {
            dVar.b();
        }
    }
}
