package U1;

import G1.AbstractC0879a;
import G1.Y;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import p225q.C2860e;

/* JADX INFO: renamed from: U1.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1498h extends MediaCodec.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HandlerThread f17288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f17289c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private MediaFormat f17294h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private MediaFormat f17295i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private MediaCodec.CodecException f17296j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private MediaCodec.CryptoException f17297k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f17298l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f17299m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private IllegalStateException f17300n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private InterfaceC1507q.c f17301o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f17287a = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C2860e f17290d = new C2860e();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C2860e f17291e = new C2860e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque f17292f = new ArrayDeque();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayDeque f17293g = new ArrayDeque();

    C1498h(HandlerThread handlerThread) {
        this.f17288b = handlerThread;
    }

    private void b(MediaFormat mediaFormat) {
        this.f17291e.a(-2);
        this.f17293g.add(mediaFormat);
    }

    private void f() {
        if (!this.f17293g.isEmpty()) {
            this.f17295i = (MediaFormat) this.f17293g.getLast();
        }
        this.f17290d.b();
        this.f17291e.b();
        this.f17292f.clear();
        this.f17293g.clear();
    }

    private boolean i() {
        return this.f17298l > 0 || this.f17299m;
    }

    private void j() {
        k();
        m();
        l();
    }

    private void k() {
        IllegalStateException illegalStateException = this.f17300n;
        if (illegalStateException == null) {
            return;
        }
        this.f17300n = null;
        throw illegalStateException;
    }

    private void l() {
        MediaCodec.CryptoException cryptoException = this.f17297k;
        if (cryptoException == null) {
            return;
        }
        this.f17297k = null;
        throw cryptoException;
    }

    private void m() {
        MediaCodec.CodecException codecException = this.f17296j;
        if (codecException == null) {
            return;
        }
        this.f17296j = null;
        throw codecException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        synchronized (this.f17287a) {
            try {
                if (this.f17299m) {
                    return;
                }
                long j10 = this.f17298l - 1;
                this.f17298l = j10;
                if (j10 > 0) {
                    return;
                }
                if (j10 < 0) {
                    o(new IllegalStateException());
                } else {
                    f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void o(IllegalStateException illegalStateException) {
        synchronized (this.f17287a) {
            this.f17300n = illegalStateException;
        }
    }

    public int c() {
        synchronized (this.f17287a) {
            try {
                j();
                int iE = -1;
                if (i()) {
                    return -1;
                }
                if (!this.f17290d.d()) {
                    iE = this.f17290d.e();
                }
                return iE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int d(MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f17287a) {
            try {
                j();
                if (i()) {
                    return -1;
                }
                if (this.f17291e.d()) {
                    return -1;
                }
                int iE = this.f17291e.e();
                if (iE >= 0) {
                    AbstractC0879a.i(this.f17294h);
                    MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) this.f17292f.remove();
                    bufferInfo.set(bufferInfo2.offset, bufferInfo2.size, bufferInfo2.presentationTimeUs, bufferInfo2.flags);
                } else if (iE == -2) {
                    this.f17294h = (MediaFormat) this.f17293g.remove();
                }
                return iE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        synchronized (this.f17287a) {
            this.f17298l++;
            ((Handler) Y.l(this.f17289c)).post(new Runnable() { // from class: U1.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f17286q.n();
                }
            });
        }
    }

    public MediaFormat g() {
        MediaFormat mediaFormat;
        synchronized (this.f17287a) {
            try {
                mediaFormat = this.f17294h;
                if (mediaFormat == null) {
                    throw new IllegalStateException();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mediaFormat;
    }

    public void h(MediaCodec mediaCodec) {
        AbstractC0879a.g(this.f17289c == null);
        this.f17288b.start();
        Handler handler = new Handler(this.f17288b.getLooper());
        mediaCodec.setCallback(this, handler);
        this.f17289c = handler;
    }

    @Override // android.media.MediaCodec.Callback
    public void onCryptoError(MediaCodec mediaCodec, MediaCodec.CryptoException cryptoException) {
        synchronized (this.f17287a) {
            this.f17297k = cryptoException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        synchronized (this.f17287a) {
            this.f17296j = codecException;
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
        synchronized (this.f17287a) {
            try {
                this.f17290d.a(i10);
                InterfaceC1507q.c cVar = this.f17301o;
                if (cVar != null) {
                    cVar.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        synchronized (this.f17287a) {
            try {
                MediaFormat mediaFormat = this.f17295i;
                if (mediaFormat != null) {
                    b(mediaFormat);
                    this.f17295i = null;
                }
                this.f17291e.a(i10);
                this.f17292f.add(bufferInfo);
                InterfaceC1507q.c cVar = this.f17301o;
                if (cVar != null) {
                    cVar.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        synchronized (this.f17287a) {
            b(mediaFormat);
            this.f17295i = null;
        }
    }

    public void p(InterfaceC1507q.c cVar) {
        synchronized (this.f17287a) {
            this.f17301o = cVar;
        }
    }

    public void q() {
        synchronized (this.f17287a) {
            this.f17299m = true;
            this.f17288b.quit();
            f();
        }
    }
}
