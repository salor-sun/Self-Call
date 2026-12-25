package N1;

import D1.C0720b;
import D1.C0724f;
import D1.C0739v;
import G1.InterfaceC0887i;
import M1.K1;
import android.media.AudioDeviceInfo;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: N1.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1179z {

    /* JADX INFO: renamed from: N1.z$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11375b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11376c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f11377d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f11378e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f11379f;

        public a(int i10, int i11, int i12, boolean z10, boolean z11, int i13) {
            this.f11374a = i10;
            this.f11375b = i11;
            this.f11376c = i12;
            this.f11377d = z10;
            this.f11378e = z11;
            this.f11379f = i13;
        }
    }

    /* JADX INFO: renamed from: N1.z$d */
    public interface d {
        void a(long j10);

        void b();

        void c(int i10);

        void d(a aVar);

        void e(a aVar);

        void f(boolean z10);

        void g(Exception exc);

        void h();

        void i(int i10, long j10, long j11);

        void j();

        void k();

        void l();
    }

    /* JADX INFO: renamed from: N1.z$e */
    public static final class e extends Exception {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final long f11384q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final long f11385r;

        public e(long j10, long j11) {
            super("Unexpected audio track timestamp discontinuity: expected " + j11 + ", got " + j10);
            this.f11384q = j10;
            this.f11385r = j11;
        }
    }

    /* JADX INFO: renamed from: N1.z$f */
    public static final class f extends Exception {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f11386q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final boolean f11387r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final C0739v f11388s;

        public f(int i10, C0739v c0739v, boolean z10) {
            super("AudioTrack write failed: " + i10);
            this.f11387r = z10;
            this.f11386q = i10;
            this.f11388s = c0739v;
        }
    }

    void A();

    void B(boolean z10);

    void a();

    boolean b(C0739v c0739v);

    boolean c();

    void d(C0724f c0724f);

    D1.M e();

    void f(D1.M m10);

    void flush();

    boolean g();

    void h(int i10);

    void i();

    long j();

    int k(C0739v c0739v);

    void l(int i10);

    void m(float f10);

    void n();

    void o(C0739v c0739v, int i10, int[] iArr);

    C1165k p(C0739v c0739v);

    void pause();

    boolean q(ByteBuffer byteBuffer, long j10, int i10);

    void r();

    void reset();

    void s(K1 k10);

    void setPreferredDevice(AudioDeviceInfo audioDeviceInfo);

    void t(C0720b c0720b);

    void u(d dVar);

    void v(int i10, int i11);

    long w(boolean z10);

    void x(InterfaceC0887i interfaceC0887i);

    void z();

    /* JADX INFO: renamed from: N1.z$b */
    public static final class b extends Exception {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final C0739v f11380q;

        public b(Throwable th, C0739v c0739v) {
            super(th);
            this.f11380q = c0739v;
        }

        public b(String str, C0739v c0739v) {
            super(str);
            this.f11380q = c0739v;
        }
    }

    /* JADX INFO: renamed from: N1.z$c */
    public static final class c extends Exception {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f11381q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final boolean f11382r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final C0739v f11383s;

        public c(String str, int i10, C0739v c0739v, boolean z10, Throwable th) {
            super(str, th);
            this.f11381q = i10;
            this.f11382r = z10;
            this.f11383s = c0739v;
        }

        public c(int i10, int i11, int i12, int i13, int i14, C0739v c0739v, boolean z10, Exception exc) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("AudioTrack init failed ");
            sb2.append(i10);
            sb2.append(" ");
            sb2.append("Config(");
            sb2.append(i11);
            sb2.append(", ");
            sb2.append(i12);
            sb2.append(", ");
            sb2.append(i13);
            sb2.append(", ");
            sb2.append(i14);
            sb2.append(")");
            sb2.append(" ");
            sb2.append(c0739v);
            sb2.append(z10 ? " (recoverable)" : "");
            this(sb2.toString(), i10, c0739v, z10, exc);
        }
    }

    default void y(long j10) {
    }
}
