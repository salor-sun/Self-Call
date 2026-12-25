package U1;

import D1.C0739v;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: U1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1493c implements InterfaceC1507q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f17260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1498h f17261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r f17262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final C1505o f17263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f17264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f17265f;

    /* JADX INFO: renamed from: U1.c$b */
    public static final class b implements InterfaceC1507q.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p009a8.q f17266b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final p009a8.q f17267c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f17268d;

        public b(final int i10) {
            this(new p009a8.q() { // from class: U1.d
                @Override // p009a8.q
                public final Object get() {
                    return C1493c.b.d(i10);
                }
            }, new p009a8.q() { // from class: U1.e
                @Override // p009a8.q
                public final Object get() {
                    return C1493c.b.c(i10);
                }
            });
        }

        public static /* synthetic */ HandlerThread c(int i10) {
            return new HandlerThread(C1493c.w(i10));
        }

        public static /* synthetic */ HandlerThread d(int i10) {
            return new HandlerThread(C1493c.v(i10));
        }

        private static boolean g(C0739v c0739v) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 < 34) {
                return false;
            }
            return i10 >= 35 || D1.I.t(c0739v.f3357o);
        }

        @Override // U1.InterfaceC1507q.b
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C1493c b(InterfaceC1507q.a aVar) throws Exception {
            Exception exc;
            MediaCodec mediaCodecCreateByCodecName;
            r c1496f;
            int i10;
            String str = aVar.f17315a.f17325a;
            C1493c c1493c = null;
            try {
                G1.N.a("createCodec:" + str);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    if (this.f17268d && g(aVar.f17317c)) {
                        c1496f = new Q(mediaCodecCreateByCodecName);
                        i10 = 4;
                    } else {
                        c1496f = new C1496f(mediaCodecCreateByCodecName, (HandlerThread) this.f17267c.get());
                        i10 = 0;
                    }
                    C1493c c1493c2 = new C1493c(mediaCodecCreateByCodecName, (HandlerThread) this.f17266b.get(), c1496f, aVar.f17320f);
                    try {
                        G1.N.b();
                        Surface surface = aVar.f17318d;
                        if (surface == null && aVar.f17315a.f17335k && Build.VERSION.SDK_INT >= 35) {
                            i10 |= 8;
                        }
                        c1493c2.y(aVar.f17316b, surface, aVar.f17319e, i10);
                        return c1493c2;
                    } catch (Exception e10) {
                        exc = e10;
                        c1493c = c1493c2;
                        if (c1493c != null) {
                            c1493c.a();
                            throw exc;
                        }
                        if (mediaCodecCreateByCodecName == null) {
                            throw exc;
                        }
                        mediaCodecCreateByCodecName.release();
                        throw exc;
                    }
                } catch (Exception e11) {
                    exc = e11;
                }
            } catch (Exception e12) {
                exc = e12;
                mediaCodecCreateByCodecName = null;
            }
        }

        public void f(boolean z10) {
            this.f17268d = z10;
        }

        public b(p009a8.q qVar, p009a8.q qVar2) {
            this.f17266b = qVar;
            this.f17267c = qVar2;
            this.f17268d = false;
        }
    }

    public static /* synthetic */ void r(C1493c c1493c, InterfaceC1507q.d dVar, MediaCodec mediaCodec, long j10, long j11) {
        c1493c.getClass();
        dVar.a(c1493c, j10, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String v(int i10) {
        return x(i10, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String w(int i10) {
        return x(i10, "ExoPlayer:MediaCodecQueueingThread:");
    }

    private static String x(int i10, String str) {
        StringBuilder sb2 = new StringBuilder(str);
        if (i10 == 1) {
            sb2.append("Audio");
        } else if (i10 == 2) {
            sb2.append("Video");
        } else {
            sb2.append("Unknown(");
            sb2.append(i10);
            sb2.append(")");
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i10) {
        C1505o c1505o;
        this.f17261b.h(this.f17260a);
        G1.N.a("configureCodec");
        this.f17260a.configure(mediaFormat, surface, mediaCrypto, i10);
        G1.N.b();
        this.f17262c.start();
        G1.N.a("startCodec");
        this.f17260a.start();
        G1.N.b();
        if (Build.VERSION.SDK_INT >= 35 && (c1505o = this.f17263d) != null) {
            c1505o.b(this.f17260a);
        }
        this.f17265f = 1;
    }

    @Override // U1.InterfaceC1507q
    public void a() {
        C1505o c1505o;
        C1505o c1505o2;
        try {
            if (this.f17265f == 1) {
                this.f17262c.shutdown();
                this.f17261b.q();
            }
            this.f17265f = 2;
            if (this.f17264e) {
                return;
            }
            try {
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 30 && i10 < 33) {
                    this.f17260a.stop();
                }
            } finally {
                if (Build.VERSION.SDK_INT >= 35 && (c1505o2 = this.f17263d) != null) {
                    c1505o2.d(this.f17260a);
                }
                this.f17260a.release();
                this.f17264e = true;
            }
        } catch (Throwable th) {
            if (!this.f17264e) {
                try {
                    int i11 = Build.VERSION.SDK_INT;
                    if (i11 >= 30 && i11 < 33) {
                        this.f17260a.stop();
                    }
                } finally {
                    if (Build.VERSION.SDK_INT >= 35 && (c1505o = this.f17263d) != null) {
                        c1505o.d(this.f17260a);
                    }
                    this.f17260a.release();
                    this.f17264e = true;
                }
            }
            throw th;
        }
    }

    @Override // U1.InterfaceC1507q
    public void b(int i10, int i11, K1.c cVar, long j10, int i12) {
        this.f17262c.b(i10, i11, cVar, j10, i12);
    }

    @Override // U1.InterfaceC1507q
    public void c(int i10, int i11, int i12, long j10, int i13) {
        this.f17262c.c(i10, i11, i12, j10, i13);
    }

    @Override // U1.InterfaceC1507q
    public void d(Bundle bundle) {
        this.f17262c.d(bundle);
    }

    @Override // U1.InterfaceC1507q
    public MediaFormat e() {
        return this.f17261b.g();
    }

    @Override // U1.InterfaceC1507q
    public void f() {
        this.f17260a.detachOutputSurface();
    }

    @Override // U1.InterfaceC1507q
    public void flush() {
        this.f17262c.flush();
        this.f17260a.flush();
        this.f17261b.e();
        this.f17260a.start();
    }

    @Override // U1.InterfaceC1507q
    public void g(int i10) {
        this.f17260a.setVideoScalingMode(i10);
    }

    @Override // U1.InterfaceC1507q
    public boolean h(InterfaceC1507q.c cVar) {
        this.f17261b.p(cVar);
        return true;
    }

    @Override // U1.InterfaceC1507q
    public ByteBuffer i(int i10) {
        return this.f17260a.getInputBuffer(i10);
    }

    @Override // U1.InterfaceC1507q
    public void j(Surface surface) {
        this.f17260a.setOutputSurface(surface);
    }

    @Override // U1.InterfaceC1507q
    public boolean k() {
        return false;
    }

    @Override // U1.InterfaceC1507q
    public void l(int i10, long j10) {
        this.f17260a.releaseOutputBuffer(i10, j10);
    }

    @Override // U1.InterfaceC1507q
    public int m() {
        this.f17262c.a();
        return this.f17261b.c();
    }

    @Override // U1.InterfaceC1507q
    public int n(MediaCodec.BufferInfo bufferInfo) {
        this.f17262c.a();
        return this.f17261b.d(bufferInfo);
    }

    @Override // U1.InterfaceC1507q
    public void o(int i10, boolean z10) {
        this.f17260a.releaseOutputBuffer(i10, z10);
    }

    @Override // U1.InterfaceC1507q
    public void p(final InterfaceC1507q.d dVar, Handler handler) {
        this.f17260a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: U1.b
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                C1493c.r(this.f17258a, dVar, mediaCodec, j10, j11);
            }
        }, handler);
    }

    @Override // U1.InterfaceC1507q
    public ByteBuffer q(int i10) {
        return this.f17260a.getOutputBuffer(i10);
    }

    private C1493c(MediaCodec mediaCodec, HandlerThread handlerThread, r rVar, C1505o c1505o) {
        this.f17260a = mediaCodec;
        this.f17261b = new C1498h(handlerThread);
        this.f17262c = rVar;
        this.f17263d = c1505o;
        this.f17265f = 0;
    }
}
