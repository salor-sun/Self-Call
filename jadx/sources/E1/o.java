package E1;

import D1.C0739v;
import G1.Y;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public interface o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteBuffer f4456a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f4457e = new a(-1, -1, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4459b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4460c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f4461d;

        public a(C0739v c0739v) {
            this(c0739v.f3333H, c0739v.f3332G, c0739v.f3334I);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f4458a == aVar.f4458a && this.f4459b == aVar.f4459b && this.f4460c == aVar.f4460c;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f4458a), Integer.valueOf(this.f4459b), Integer.valueOf(this.f4460c));
        }

        public String toString() {
            return "AudioFormat[sampleRate=" + this.f4458a + ", channelCount=" + this.f4459b + ", encoding=" + this.f4460c + ']';
        }

        public a(int i10, int i11, int i12) {
            this.f4458a = i10;
            this.f4459b = i11;
            this.f4460c = i12;
            this.f4461d = Y.K0(i12) ? Y.p0(i12, i11) : -1;
        }
    }

    public static final class b extends Exception {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final a f4462q;

        public b(a aVar) {
            this("Unhandled input format:", aVar);
        }

        public b(String str, a aVar) {
            super(str + " " + aVar);
            this.f4462q = aVar;
        }
    }

    boolean b();

    boolean c();

    ByteBuffer d();

    a e(a aVar);

    void f(ByteBuffer byteBuffer);

    void flush();

    void g();

    void reset();
}
