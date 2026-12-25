package p074f2;

import G1.AbstractC0879a;
import G1.AbstractC0895q;
import G1.AbstractC0899v;
import G1.RunnableC0893o;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public final class m extends Surface {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static int f35294t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static boolean f35295u;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f35296q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final b f35297r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f35298s;

    private static class b extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private RunnableC0893o f35299q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Handler f35300r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private Error f35301s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private RuntimeException f35302t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private m f35303u;

        public b() {
            super("ExoPlayer:PlaceholderSurface");
        }

        private void b(int i10) throws AbstractC0895q.a {
            AbstractC0879a.e(this.f35299q);
            this.f35299q.h(i10);
            this.f35303u = new m(this, this.f35299q.g(), i10 != 0);
        }

        private void d() {
            AbstractC0879a.e(this.f35299q);
            this.f35299q.i();
        }

        public m a(int i10) {
            boolean z10;
            start();
            this.f35300r = new Handler(getLooper(), this);
            this.f35299q = new RunnableC0893o(this.f35300r);
            synchronized (this) {
                z10 = false;
                this.f35300r.obtainMessage(1, i10, 0).sendToTarget();
                while (this.f35303u == null && this.f35302t == null && this.f35301s == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        z10 = true;
                    }
                }
            }
            if (z10) {
                Thread.currentThread().interrupt();
            }
            RuntimeException runtimeException = this.f35302t;
            if (runtimeException != null) {
                throw runtimeException;
            }
            Error error = this.f35301s;
            if (error == null) {
                return (m) AbstractC0879a.e(this.f35303u);
            }
            throw error;
        }

        public void c() {
            AbstractC0879a.e(this.f35300r);
            this.f35300r.sendEmptyMessage(2);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            try {
                if (i10 != 1) {
                    if (i10 != 2) {
                        return true;
                    }
                    try {
                        d();
                    } catch (Throwable th) {
                        try {
                            AbstractC0899v.e("PlaceholderSurface", "Failed to release placeholder surface", th);
                        } finally {
                            quit();
                        }
                    }
                    return true;
                }
                try {
                    b(message.arg1);
                    synchronized (this) {
                        notify();
                    }
                } catch (AbstractC0895q.a e10) {
                    AbstractC0899v.e("PlaceholderSurface", "Failed to initialize placeholder surface", e10);
                    this.f35302t = new IllegalStateException(e10);
                    synchronized (this) {
                        notify();
                    }
                } catch (Error e11) {
                    AbstractC0899v.e("PlaceholderSurface", "Failed to initialize placeholder surface", e11);
                    this.f35301s = e11;
                    synchronized (this) {
                        notify();
                    }
                } catch (RuntimeException e12) {
                    AbstractC0899v.e("PlaceholderSurface", "Failed to initialize placeholder surface", e12);
                    this.f35302t = e12;
                    synchronized (this) {
                        notify();
                    }
                }
                return true;
            } catch (Throwable th2) {
                synchronized (this) {
                    notify();
                    throw th2;
                }
            }
        }
    }

    private static int a(Context context) {
        try {
            if (AbstractC0895q.m(context)) {
                return AbstractC0895q.n() ? 1 : 2;
            }
            return 0;
        } catch (AbstractC0895q.a e10) {
            AbstractC0899v.d("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e10.getMessage());
            return 0;
        }
    }

    public static synchronized boolean b(Context context) {
        try {
            if (!f35295u) {
                f35294t = a(context);
                f35295u = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f35294t != 0;
    }

    public static m c(Context context, boolean z10) {
        AbstractC0879a.g(!z10 || b(context));
        return new b().a(z10 ? f35294t : 0);
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        synchronized (this.f35297r) {
            try {
                if (!this.f35298s) {
                    this.f35297r.c();
                    this.f35298s = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private m(b bVar, SurfaceTexture surfaceTexture, boolean z10) {
        super(surfaceTexture);
        this.f35297r = bVar;
        this.f35296q = z10;
    }
}
