package androidx.media3.exoplayer;

import G1.AbstractC0879a;
import java.util.Objects;

/* JADX INFO: renamed from: androidx.media3.exoplayer.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1849q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f25186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f25187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f25188c;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.q0$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f25189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f25190b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f25191c;

        public C1849q0 d() {
            return new C1849q0(this);
        }

        public b e(long j10) {
            AbstractC0879a.a(j10 >= 0 || j10 == -9223372036854775807L);
            this.f25191c = j10;
            return this;
        }

        public b f(long j10) {
            this.f25189a = j10;
            return this;
        }

        public b g(float f10) {
            AbstractC0879a.a(f10 > 0.0f || f10 == -3.4028235E38f);
            this.f25190b = f10;
            return this;
        }

        public b() {
            this.f25189a = -9223372036854775807L;
            this.f25190b = -3.4028235E38f;
            this.f25191c = -9223372036854775807L;
        }

        private b(C1849q0 c1849q0) {
            this.f25189a = c1849q0.f25186a;
            this.f25190b = c1849q0.f25187b;
            this.f25191c = c1849q0.f25188c;
        }
    }

    public b a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1849q0)) {
            return false;
        }
        C1849q0 c1849q0 = (C1849q0) obj;
        return this.f25186a == c1849q0.f25186a && this.f25187b == c1849q0.f25187b && this.f25188c == c1849q0.f25188c;
    }

    public int hashCode() {
        return Objects.hash(Long.valueOf(this.f25186a), Float.valueOf(this.f25187b), Long.valueOf(this.f25188c));
    }

    private C1849q0(b bVar) {
        this.f25186a = bVar.f25189a;
        this.f25187b = bVar.f25190b;
        this.f25188c = bVar.f25191c;
    }
}
