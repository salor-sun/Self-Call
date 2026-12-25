package p046d2;

import G1.AbstractC0879a;
import Z1.B;
import Z1.C1614y;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface k {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f34148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f34149b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f34150c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34151d;

        public a(int i10, int i11, int i12, int i13) {
            this.f34148a = i10;
            this.f34149b = i11;
            this.f34150c = i12;
            this.f34151d = i13;
        }

        public boolean a(int i10) {
            if (i10 == 1) {
                return this.f34148a - this.f34149b > 1;
            }
            return this.f34150c - this.f34151d > 1;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f34152a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f34153b;

        public b(int i10, long j10) {
            AbstractC0879a.a(j10 >= 0);
            this.f34152a = i10;
            this.f34153b = j10;
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1614y f34154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final B f34155b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final IOException f34156c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f34157d;

        public c(C1614y c1614y, B b10, IOException iOException, int i10) {
            this.f34154a = c1614y;
            this.f34155b = b10;
            this.f34156c = iOException;
            this.f34157d = i10;
        }
    }

    long a(c cVar);

    int b(int i10);

    b d(a aVar, c cVar);

    default void c(long j10) {
    }
}
