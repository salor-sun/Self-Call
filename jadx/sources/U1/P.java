package U1;

import G1.AbstractC0879a;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class P implements InterfaceC1507q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f17255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1505o f17256b;

    public static class b implements InterfaceC1507q.b {
        /* JADX WARN: Code duplicated, block: B:22:0x0045  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [U1.P$a] */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        @Override // U1.InterfaceC1507q.b
        public InterfaceC1507q b(InterfaceC1507q.a aVar) throws Throwable {
            MediaCodec mediaCodec = 0;
            mediaCodec = 0;
            try {
                MediaCodec mediaCodecC = c(aVar);
                try {
                    G1.N.a("configureCodec");
                    Surface surface = aVar.f17318d;
                    mediaCodecC.configure(aVar.f17316b, surface, aVar.f17319e, (surface == null && aVar.f17315a.f17335k && Build.VERSION.SDK_INT >= 35) ? 8 : 0);
                    G1.N.b();
                    G1.N.a("startCodec");
                    mediaCodecC.start();
                    G1.N.b();
                    return new P(mediaCodecC, aVar.f17320f);
                } catch (IOException e10) {
                    e = e10;
                    mediaCodec = mediaCodecC;
                    if (mediaCodec != 0) {
                        mediaCodec.release();
                    }
                    throw e;
                } catch (RuntimeException e11) {
                    e = e11;
                    mediaCodec = mediaCodecC;
                    if (mediaCodec != 0) {
                        mediaCodec.release();
                    }
                    throw e;
                }
            } catch (IOException e12) {
                e = e12;
            } catch (RuntimeException e13) {
                e = e13;
            }
        }

        protected MediaCodec c(InterfaceC1507q.a aVar) throws IOException {
            AbstractC0879a.e(aVar.f17315a);
            String str = aVar.f17315a.f17325a;
            G1.N.a("createCodec:" + str);
            MediaCodec mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            G1.N.b();
            return mediaCodecCreateByCodecName;
        }
    }

    public static /* synthetic */ void r(P p10, InterfaceC1507q.d dVar, MediaCodec mediaCodec, long j10, long j11) {
        p10.getClass();
        dVar.a(p10, j10, j11);
    }

    @Override // U1.InterfaceC1507q
    public void a() {
        C1505o c1505o;
        try {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30 && i10 < 33) {
                this.f17255a.stop();
            }
        } finally {
            if (Build.VERSION.SDK_INT >= 35 && (c1505o = this.f17256b) != null) {
                c1505o.d(this.f17255a);
            }
            this.f17255a.release();
        }
    }

    @Override // U1.InterfaceC1507q
    public void b(int i10, int i11, K1.c cVar, long j10, int i12) {
        this.f17255a.queueSecureInputBuffer(i10, i11, cVar.a(), j10, i12);
    }

    @Override // U1.InterfaceC1507q
    public void c(int i10, int i11, int i12, long j10, int i13) {
        this.f17255a.queueInputBuffer(i10, i11, i12, j10, i13);
    }

    @Override // U1.InterfaceC1507q
    public void d(Bundle bundle) {
        this.f17255a.setParameters(bundle);
    }

    @Override // U1.InterfaceC1507q
    public MediaFormat e() {
        return this.f17255a.getOutputFormat();
    }

    @Override // U1.InterfaceC1507q
    public void f() {
        this.f17255a.detachOutputSurface();
    }

    @Override // U1.InterfaceC1507q
    public void flush() {
        this.f17255a.flush();
    }

    @Override // U1.InterfaceC1507q
    public void g(int i10) {
        this.f17255a.setVideoScalingMode(i10);
    }

    @Override // U1.InterfaceC1507q
    public ByteBuffer i(int i10) {
        return this.f17255a.getInputBuffer(i10);
    }

    @Override // U1.InterfaceC1507q
    public void j(Surface surface) {
        this.f17255a.setOutputSurface(surface);
    }

    @Override // U1.InterfaceC1507q
    public boolean k() {
        return false;
    }

    @Override // U1.InterfaceC1507q
    public void l(int i10, long j10) {
        this.f17255a.releaseOutputBuffer(i10, j10);
    }

    @Override // U1.InterfaceC1507q
    public int m() {
        return this.f17255a.dequeueInputBuffer(0L);
    }

    @Override // U1.InterfaceC1507q
    public int n(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f17255a.dequeueOutputBuffer(bufferInfo, 0L);
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // U1.InterfaceC1507q
    public void o(int i10, boolean z10) {
        this.f17255a.releaseOutputBuffer(i10, z10);
    }

    @Override // U1.InterfaceC1507q
    public void p(final InterfaceC1507q.d dVar, Handler handler) {
        this.f17255a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: U1.O
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j10, long j11) {
                P.r(this.f17253a, dVar, mediaCodec, j10, j11);
            }
        }, handler);
    }

    @Override // U1.InterfaceC1507q
    public ByteBuffer q(int i10) {
        return this.f17255a.getOutputBuffer(i10);
    }

    private P(MediaCodec mediaCodec, C1505o c1505o) {
        this.f17255a = mediaCodec;
        this.f17256b = c1505o;
        if (Build.VERSION.SDK_INT < 35 || c1505o == null) {
            return;
        }
        c1505o.b(mediaCodec);
    }
}
