package U1;

import D1.C0739v;
import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: U1.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1507q {

    /* JADX INFO: renamed from: U1.q$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t f17315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MediaFormat f17316b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C0739v f17317c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Surface f17318d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final MediaCrypto f17319e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final C1505o f17320f;

        private a(t tVar, MediaFormat mediaFormat, C0739v c0739v, Surface surface, MediaCrypto mediaCrypto, C1505o c1505o) {
            this.f17315a = tVar;
            this.f17316b = mediaFormat;
            this.f17317c = c0739v;
            this.f17318d = surface;
            this.f17319e = mediaCrypto;
            this.f17320f = c1505o;
        }

        public static a a(t tVar, MediaFormat mediaFormat, C0739v c0739v, MediaCrypto mediaCrypto, C1505o c1505o) {
            return new a(tVar, mediaFormat, c0739v, null, mediaCrypto, c1505o);
        }

        public static a b(t tVar, MediaFormat mediaFormat, C0739v c0739v, Surface surface, MediaCrypto mediaCrypto) {
            return new a(tVar, mediaFormat, c0739v, surface, mediaCrypto, null);
        }
    }

    /* JADX INFO: renamed from: U1.q$b */
    public interface b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f17321a = new C1500j();

        static b a(Context context) {
            return new C1500j(context);
        }

        InterfaceC1507q b(a aVar);
    }

    /* JADX INFO: renamed from: U1.q$c */
    public interface c {
        void a();

        void b();
    }

    /* JADX INFO: renamed from: U1.q$d */
    public interface d {
        void a(InterfaceC1507q interfaceC1507q, long j10, long j11);
    }

    void a();

    void b(int i10, int i11, K1.c cVar, long j10, int i12);

    void c(int i10, int i11, int i12, long j10, int i13);

    void d(Bundle bundle);

    MediaFormat e();

    void f();

    void flush();

    void g(int i10);

    default boolean h(c cVar) {
        return false;
    }

    ByteBuffer i(int i10);

    void j(Surface surface);

    boolean k();

    void l(int i10, long j10);

    int m();

    int n(MediaCodec.BufferInfo bufferInfo);

    void o(int i10, boolean z10);

    void p(d dVar, Handler handler);

    ByteBuffer q(int i10);
}
