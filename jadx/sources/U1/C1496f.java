package U1;

import G1.AbstractC0879a;
import G1.C0890l;
import G1.Y;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: U1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1496f implements r {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ArrayDeque f17271g = new ArrayDeque();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f17272h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f17273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HandlerThread f17274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f17275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicReference f17276d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C0890l f17277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f17278f;

    /* JADX INFO: renamed from: U1.f$a */
    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            C1496f.this.j(message);
        }
    }

    /* JADX INFO: renamed from: U1.f$b */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f17280a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f17281b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f17282c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final MediaCodec.CryptoInfo f17283d = new MediaCodec.CryptoInfo();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f17284e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f17285f;

        b() {
        }

        public void a(int i10, int i11, int i12, long j10, int i13) {
            this.f17280a = i10;
            this.f17281b = i11;
            this.f17282c = i12;
            this.f17284e = j10;
            this.f17285f = i13;
        }
    }

    public C1496f(MediaCodec mediaCodec, HandlerThread handlerThread) {
        this(mediaCodec, handlerThread, new C0890l());
    }

    private void f() {
        this.f17277e.d();
        ((Handler) AbstractC0879a.e(this.f17275c)).obtainMessage(3).sendToTarget();
        this.f17277e.a();
    }

    private static void g(K1.c cVar, MediaCodec.CryptoInfo cryptoInfo) {
        cryptoInfo.numSubSamples = cVar.f8122f;
        cryptoInfo.numBytesOfClearData = i(cVar.f8120d, cryptoInfo.numBytesOfClearData);
        cryptoInfo.numBytesOfEncryptedData = i(cVar.f8121e, cryptoInfo.numBytesOfEncryptedData);
        cryptoInfo.key = (byte[]) AbstractC0879a.e(h(cVar.f8118b, cryptoInfo.key));
        cryptoInfo.iv = (byte[]) AbstractC0879a.e(h(cVar.f8117a, cryptoInfo.iv));
        cryptoInfo.mode = cVar.f8119c;
        cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(cVar.f8123g, cVar.f8124h));
    }

    private static byte[] h(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length < bArr.length) {
            return Arrays.copyOf(bArr, bArr.length);
        }
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private static int[] i(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            return iArr2;
        }
        if (iArr2 == null || iArr2.length < iArr.length) {
            return Arrays.copyOf(iArr, iArr.length);
        }
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public void j(Message message) {
        b bVar;
        b bVar2;
        int i10 = message.what;
        if (i10 != 1) {
            if (i10 != 2) {
                bVar2 = null;
                if (i10 == 3) {
                    this.f17277e.f();
                } else if (i10 != 4) {
                    p253s.G.a(this.f17276d, null, new IllegalStateException(String.valueOf(message.what)));
                } else {
                    m((Bundle) message.obj);
                }
            } else {
                bVar = (b) message.obj;
                l(bVar.f17280a, bVar.f17281b, bVar.f17283d, bVar.f17284e, bVar.f17285f);
            }
            if (bVar2 != null) {
                p(bVar2);
            }
        }
        bVar = (b) message.obj;
        k(bVar.f17280a, bVar.f17281b, bVar.f17282c, bVar.f17284e, bVar.f17285f);
        bVar2 = bVar;
        if (bVar2 != null) {
            p(bVar2);
        }
    }

    private void k(int i10, int i11, int i12, long j10, int i13) {
        try {
            this.f17273a.queueInputBuffer(i10, i11, i12, j10, i13);
        } catch (RuntimeException e10) {
            p253s.G.a(this.f17276d, null, e10);
        }
    }

    private void l(int i10, int i11, MediaCodec.CryptoInfo cryptoInfo, long j10, int i12) {
        try {
            synchronized (f17272h) {
                this.f17273a.queueSecureInputBuffer(i10, i11, cryptoInfo, j10, i12);
            }
        } catch (RuntimeException e10) {
            p253s.G.a(this.f17276d, null, e10);
        }
    }

    private void m(Bundle bundle) {
        try {
            this.f17273a.setParameters(bundle);
        } catch (RuntimeException e10) {
            p253s.G.a(this.f17276d, null, e10);
        }
    }

    private void n() {
        ((Handler) AbstractC0879a.e(this.f17275c)).removeCallbacksAndMessages(null);
        f();
    }

    private static b o() {
        ArrayDeque arrayDeque = f17271g;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new b();
                }
                return (b) arrayDeque.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void p(b bVar) {
        ArrayDeque arrayDeque = f17271g;
        synchronized (arrayDeque) {
            arrayDeque.add(bVar);
        }
    }

    @Override // U1.r
    public void a() {
        RuntimeException runtimeException = (RuntimeException) this.f17276d.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // U1.r
    public void b(int i10, int i11, K1.c cVar, long j10, int i12) {
        a();
        b bVarO = o();
        bVarO.a(i10, i11, 0, j10, i12);
        g(cVar, bVarO.f17283d);
        ((Handler) Y.l(this.f17275c)).obtainMessage(2, bVarO).sendToTarget();
    }

    @Override // U1.r
    public void c(int i10, int i11, int i12, long j10, int i13) {
        a();
        b bVarO = o();
        bVarO.a(i10, i11, i12, j10, i13);
        ((Handler) Y.l(this.f17275c)).obtainMessage(1, bVarO).sendToTarget();
    }

    @Override // U1.r
    public void d(Bundle bundle) {
        a();
        ((Handler) Y.l(this.f17275c)).obtainMessage(4, bundle).sendToTarget();
    }

    @Override // U1.r
    public void flush() {
        if (this.f17278f) {
            try {
                n();
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e10);
            }
        }
    }

    @Override // U1.r
    public void shutdown() {
        if (this.f17278f) {
            flush();
            this.f17274b.quit();
        }
        this.f17278f = false;
    }

    @Override // U1.r
    public void start() {
        if (this.f17278f) {
            return;
        }
        this.f17274b.start();
        this.f17275c = new a(this.f17274b.getLooper());
        this.f17278f = true;
    }

    C1496f(MediaCodec mediaCodec, HandlerThread handlerThread, C0890l c0890l) {
        this.f17273a = mediaCodec;
        this.f17274b = handlerThread;
        this.f17277e = c0890l;
        this.f17276d = new AtomicReference();
    }
}
