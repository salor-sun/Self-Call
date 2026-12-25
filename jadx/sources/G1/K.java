package G1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class K implements r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f6118b = new ArrayList(50);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f6119a;

    private static final class b implements r.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Message f6120a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private K f6121b;

        private b() {
        }

        private void b() {
            this.f6120a = null;
            this.f6121b = null;
            K.o(this);
        }

        @Override // G1.r.a
        public void a() {
            ((Message) AbstractC0879a.e(this.f6120a)).sendToTarget();
            b();
        }

        public boolean c(Handler handler) {
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue((Message) AbstractC0879a.e(this.f6120a));
            b();
            return zSendMessageAtFrontOfQueue;
        }

        public b d(Message message, K k10) {
            this.f6120a = message;
            this.f6121b = k10;
            return this;
        }
    }

    public K(Handler handler) {
        this.f6119a = handler;
    }

    private static b n() {
        b bVar;
        List list = f6118b;
        synchronized (list) {
            try {
                bVar = list.isEmpty() ? new b() : (b) list.remove(list.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void o(b bVar) {
        List list = f6118b;
        synchronized (list) {
            try {
                if (list.size() < 50) {
                    list.add(bVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // G1.r
    public r.a a(int i10) {
        return n().d(this.f6119a.obtainMessage(i10), this);
    }

    @Override // G1.r
    public boolean b(int i10) {
        AbstractC0879a.a(i10 != 0);
        return this.f6119a.hasMessages(i10);
    }

    @Override // G1.r
    public boolean c(r.a aVar) {
        return ((b) aVar).c(this.f6119a);
    }

    @Override // G1.r
    public r.a d(int i10, int i11, int i12, Object obj) {
        return n().d(this.f6119a.obtainMessage(i10, i11, i12, obj), this);
    }

    @Override // G1.r
    public r.a e(int i10, Object obj) {
        return n().d(this.f6119a.obtainMessage(i10, obj), this);
    }

    @Override // G1.r
    public void f(Object obj) {
        this.f6119a.removeCallbacksAndMessages(obj);
    }

    @Override // G1.r
    public Looper g() {
        return this.f6119a.getLooper();
    }

    @Override // G1.r
    public r.a h(int i10, int i11, int i12) {
        return n().d(this.f6119a.obtainMessage(i10, i11, i12), this);
    }

    @Override // G1.r
    public boolean i(Runnable runnable) {
        return this.f6119a.post(runnable);
    }

    @Override // G1.r
    public boolean j(int i10) {
        return this.f6119a.sendEmptyMessage(i10);
    }

    @Override // G1.r
    public boolean k(int i10, long j10) {
        return this.f6119a.sendEmptyMessageAtTime(i10, j10);
    }

    @Override // G1.r
    public void l(int i10) {
        AbstractC0879a.a(i10 != 0);
        this.f6119a.removeMessages(i10);
    }
}
