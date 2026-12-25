package N1;

import android.media.AudioTimestamp;
import android.media.AudioTrack;

/* JADX INFO: loaded from: classes.dex */
final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f11070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final B.a f11072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f11074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f11075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f11076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f11077h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f11078i;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AudioTrack f11079a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AudioTimestamp f11080b = new AudioTimestamp();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f11081c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f11082d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f11083e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f11084f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f11085g;

        public a(AudioTrack audioTrack) {
            this.f11079a = audioTrack;
        }

        public void a() {
            this.f11084f = true;
        }

        public long b() {
            return this.f11083e;
        }

        public long c() {
            return this.f11080b.nanoTime / 1000;
        }

        public boolean d() {
            boolean timestamp = this.f11079a.getTimestamp(this.f11080b);
            if (timestamp) {
                long j10 = this.f11080b.framePosition;
                long j11 = this.f11082d;
                if (j11 > j10) {
                    if (this.f11084f) {
                        this.f11085g += j11;
                        this.f11084f = false;
                    } else {
                        this.f11081c++;
                    }
                }
                this.f11082d = j10;
                this.f11083e = j10 + this.f11085g + (this.f11081c << 32);
            }
            return timestamp;
        }
    }

    public A(AudioTrack audioTrack, B.a aVar) {
        this.f11070a = new a(audioTrack);
        this.f11071b = audioTrack.getSampleRate();
        this.f11072c = aVar;
        j();
    }

    private void a(long j10, float f10, long j11) {
        long jC = this.f11070a.c();
        long jB = b(j10, f10);
        if (Math.abs(jC - j10) > 5000000) {
            this.f11072c.e(this.f11070a.b(), jC, j10, j11);
            k(4);
        } else if (Math.abs(jB - j11) > 5000000) {
            this.f11072c.d(this.f11070a.b(), jC, j10, j11);
            k(4);
        } else if (this.f11073d == 4) {
            j();
        }
    }

    private long b(long j10, float f10) {
        return c(this.f11070a.b(), this.f11070a.c(), j10, f10);
    }

    private long c(long j10, long j11, long j12, float f10) {
        return G1.Y.k1(j10, this.f11071b) + G1.Y.k0(j12 - j11, f10);
    }

    private boolean g(long j10, float f10) {
        long jB = this.f11070a.b();
        long j11 = this.f11077h;
        if (jB <= j11) {
            return false;
        }
        return Math.abs(b(j10, f10) - c(j11, this.f11078i, j10, f10)) < 1000;
    }

    private void k(int i10) {
        this.f11073d = i10;
        if (i10 == 0) {
            this.f11076g = 0L;
            this.f11077h = -1L;
            this.f11078i = -9223372036854775807L;
            this.f11074e = System.nanoTime() / 1000;
            this.f11075f = 10000L;
            return;
        }
        if (i10 == 1) {
            this.f11075f = 10000L;
            return;
        }
        if (i10 == 2 || i10 == 3) {
            this.f11075f = 10000000L;
        } else {
            if (i10 != 4) {
                throw new IllegalStateException();
            }
            this.f11075f = 500000L;
        }
    }

    public void d() {
        this.f11070a.a();
    }

    public long e(long j10, float f10) {
        return b(j10, f10);
    }

    public boolean f() {
        return this.f11073d == 2;
    }

    public boolean h() {
        int i10 = this.f11073d;
        return i10 == 0 || i10 == 1;
    }

    public void i(long j10, float f10, long j11) {
        if (j10 - this.f11076g < this.f11075f) {
            return;
        }
        this.f11076g = j10;
        boolean zD = this.f11070a.d();
        if (zD) {
            a(j10, f10, j11);
        }
        int i10 = this.f11073d;
        if (i10 == 0) {
            if (!zD) {
                if (j10 - this.f11074e > 500000) {
                    k(3);
                    return;
                }
                return;
            } else {
                if (this.f11070a.c() >= this.f11074e) {
                    this.f11077h = this.f11070a.b();
                    this.f11078i = this.f11070a.c();
                    k(1);
                    return;
                }
                return;
            }
        }
        if (i10 == 1) {
            if (!zD) {
                j();
                return;
            }
            if (g(j10, f10)) {
                k(2);
                return;
            } else if (j10 - this.f11074e > 2000000) {
                k(3);
                return;
            } else {
                this.f11077h = this.f11070a.b();
                this.f11078i = this.f11070a.c();
                return;
            }
        }
        if (i10 == 2) {
            if (zD) {
                return;
            }
            j();
        } else if (i10 != 3) {
            if (i10 != 4) {
                throw new IllegalStateException();
            }
        } else if (zD) {
            j();
        }
    }

    public void j() {
        k(0);
    }
}
