package B4;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class b extends B4.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f1249b = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Runnable f1253f = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList f1251d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f1252e = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Handler f1250c = new Handler(Looper.getMainLooper());

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (b.this.f1249b) {
                ArrayList arrayList = b.this.f1252e;
                b bVar = b.this;
                bVar.f1252e = bVar.f1251d;
                b.this.f1251d = arrayList;
            }
            int size = b.this.f1252e.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((B4.a.InterfaceC0019a) b.this.f1252e.get(i10)).a();
            }
            b.this.f1252e.clear();
        }
    }

    @Override // B4.a
    public void a(B4.a.InterfaceC0019a interfaceC0019a) {
        synchronized (this.f1249b) {
            this.f1251d.remove(interfaceC0019a);
        }
    }

    @Override // B4.a
    public void d(B4.a.InterfaceC0019a interfaceC0019a) {
        if (!B4.a.c()) {
            interfaceC0019a.a();
            return;
        }
        synchronized (this.f1249b) {
            try {
                if (this.f1251d.contains(interfaceC0019a)) {
                    return;
                }
                this.f1251d.add(interfaceC0019a);
                boolean z10 = true;
                if (this.f1251d.size() != 1) {
                    z10 = false;
                }
                if (z10) {
                    this.f1250c.post(this.f1253f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
