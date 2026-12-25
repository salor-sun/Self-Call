package R2;

import G1.AbstractC0879a;
import G1.AbstractC0899v;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import p225q.C2856a;

/* JADX INFO: loaded from: classes.dex */
final class N6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f14625b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Runnable f14627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f14628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f14629f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f14624a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2856a f14626c = new C2856a();

    public static final class a extends com.google.common.util.concurrent.a {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final int f14630x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final Object f14631y;

        private a(int i10, Object obj) {
            this.f14630x = i10;
            this.f14631y = obj;
        }

        public static a I(int i10, Object obj) {
            return new a(i10, obj);
        }

        @Override // com.google.common.util.concurrent.a
        public boolean E(Object obj) {
            return super.E(obj);
        }

        public Object J() {
            return this.f14631y;
        }

        public int K() {
            return this.f14630x;
        }

        public void L() {
            E(this.f14631y);
        }
    }

    public a a(Object obj) {
        a aVarI;
        synchronized (this.f14624a) {
            try {
                int iC = c();
                aVarI = a.I(iC, obj);
                if (this.f14629f) {
                    aVarI.L();
                } else {
                    this.f14626c.put(Integer.valueOf(iC), aVarI);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVarI;
    }

    public void b(long j10, Runnable runnable) {
        synchronized (this.f14624a) {
            try {
                Handler handlerC = G1.Y.C();
                this.f14628e = handlerC;
                this.f14627d = runnable;
                if (this.f14626c.isEmpty()) {
                    d();
                } else {
                    handlerC.postDelayed(new Runnable() { // from class: R2.M6
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f14570q.d();
                        }
                    }, j10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int c() {
        int i10;
        synchronized (this.f14624a) {
            i10 = this.f14625b;
            this.f14625b = i10 + 1;
        }
        return i10;
    }

    public void d() {
        ArrayList arrayList;
        synchronized (this.f14624a) {
            try {
                this.f14629f = true;
                arrayList = new ArrayList(this.f14626c.values());
                this.f14626c.clear();
                if (this.f14627d != null) {
                    ((Handler) AbstractC0879a.e(this.f14628e)).post(this.f14627d);
                    this.f14627d = null;
                    this.f14628e = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((a) it.next()).L();
        }
    }

    public void e(int i10, Object obj) {
        synchronized (this.f14624a) {
            try {
                a aVar = (a) this.f14626c.remove(Integer.valueOf(i10));
                if (aVar != null) {
                    if (aVar.J().getClass() == obj.getClass()) {
                        aVar.E(obj);
                    } else {
                        AbstractC0899v.i("SequencedFutureManager", "Type mismatch, expected " + aVar.J().getClass() + ", but was " + obj.getClass());
                    }
                }
                if (this.f14627d != null && this.f14626c.isEmpty()) {
                    d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
