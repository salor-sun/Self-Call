package U1;

import android.media.MediaCodec;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
class Q implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MediaCodec f17257a;

    public Q(MediaCodec mediaCodec) {
        this.f17257a = mediaCodec;
    }

    @Override // U1.r
    public void b(int i10, int i11, K1.c cVar, long j10, int i12) {
        this.f17257a.queueSecureInputBuffer(i10, i11, cVar.a(), j10, i12);
    }

    @Override // U1.r
    public void c(int i10, int i11, int i12, long j10, int i13) {
        this.f17257a.queueInputBuffer(i10, i11, i12, j10, i13);
    }

    @Override // U1.r
    public void d(Bundle bundle) {
        this.f17257a.setParameters(bundle);
    }

    @Override // U1.r
    public void a() {
    }

    @Override // U1.r
    public void flush() {
    }

    @Override // U1.r
    public void shutdown() {
    }

    @Override // U1.r
    public void start() {
    }
}
