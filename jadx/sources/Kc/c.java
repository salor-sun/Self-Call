package Kc;

import Hc.B;
import Hc.C0920d;
import Hc.D;
import Hc.t;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f8335c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f8336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final D f8337b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:24:0x003b  */
        public final boolean a(D d10, B b10) {
            n.g(d10, "response");
            n.g(b10, "request");
            int iZ = d10.z();
            if (iZ != 200 && iZ != 410 && iZ != 414 && iZ != 501 && iZ != 203 && iZ != 204) {
                if (iZ == 307) {
                    if (D.P(d10, "Expires", null, 2, null) == null && d10.o().c() == -1 && !d10.o().b() && !d10.o().a()) {
                        return false;
                    }
                } else if (iZ != 308 && iZ != 404 && iZ != 405) {
                    switch (iZ) {
                        case 300:
                        case 301:
                            break;
                        case 302:
                            if (D.P(d10, "Expires", null, 2, null) == null) {
                                return false;
                            }
                            break;
                        default:
                            return false;
                    }
                }
            }
            return (d10.o().h() || b10.d().h()) ? false : true;
        }

        private a() {
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f8338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final B f8339b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final D f8340c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Date f8341d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f8342e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Date f8343f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f8344g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Date f8345h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f8346i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f8347j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f8348k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f8349l;

        public b(long j10, B b10, D d10) {
            n.g(b10, "request");
            this.f8338a = j10;
            this.f8339b = b10;
            this.f8340c = d10;
            this.f8349l = -1;
            if (d10 != null) {
                this.f8346i = d10.v0();
                this.f8347j = d10.p0();
                t tVarS = d10.S();
                int size = tVarS.size();
                for (int i10 = 0; i10 < size; i10++) {
                    String strN = tVarS.n(i10);
                    String strR = tVarS.r(i10);
                    if (q.y(strN, "Date", true)) {
                        this.f8341d = Nc.c.a(strR);
                        this.f8342e = strR;
                    } else if (q.y(strN, "Expires", true)) {
                        this.f8345h = Nc.c.a(strR);
                    } else if (q.y(strN, "Last-Modified", true)) {
                        this.f8343f = Nc.c.a(strR);
                        this.f8344g = strR;
                    } else if (q.y(strN, "ETag", true)) {
                        this.f8348k = strR;
                    } else if (q.y(strN, "Age", true)) {
                        this.f8349l = Ic.e.Y(strR, -1);
                    }
                }
            }
        }

        private final long a() {
            Date date = this.f8341d;
            long jMax = date != null ? Math.max(0L, this.f8347j - date.getTime()) : 0L;
            int i10 = this.f8349l;
            if (i10 != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i10));
            }
            long j10 = this.f8347j;
            return jMax + (j10 - this.f8346i) + (this.f8338a - j10);
        }

        private final c c() {
            String str;
            if (this.f8340c == null) {
                return new c(this.f8339b, null);
            }
            if (this.f8339b.i() && this.f8340c.E() == null) {
                return new c(this.f8339b, null);
            }
            if (!c.f8335c.a(this.f8340c, this.f8339b)) {
                return new c(this.f8339b, null);
            }
            C0920d c0920dD = this.f8339b.d();
            if (c0920dD.g() || e(this.f8339b)) {
                return new c(this.f8339b, null);
            }
            C0920d c0920dO = this.f8340c.o();
            long jA = a();
            long jD = d();
            if (c0920dD.c() != -1) {
                jD = Math.min(jD, TimeUnit.SECONDS.toMillis(c0920dD.c()));
            }
            long millis = 0;
            long millis2 = c0920dD.e() != -1 ? TimeUnit.SECONDS.toMillis(c0920dD.e()) : 0L;
            if (!c0920dO.f() && c0920dD.d() != -1) {
                millis = TimeUnit.SECONDS.toMillis(c0920dD.d());
            }
            if (!c0920dO.g()) {
                long j10 = millis2 + jA;
                if (j10 < millis + jD) {
                    D.a aVarA0 = this.f8340c.a0();
                    if (j10 >= jD) {
                        aVarA0.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (jA > 86400000 && f()) {
                        aVarA0.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new c(null, aVarA0.c());
                }
            }
            String str2 = this.f8348k;
            if (str2 != null) {
                str = "If-None-Match";
            } else {
                if (this.f8343f != null) {
                    str2 = this.f8344g;
                } else {
                    if (this.f8341d == null) {
                        return new c(this.f8339b, null);
                    }
                    str2 = this.f8342e;
                }
                str = "If-Modified-Since";
            }
            t.a aVarP = this.f8339b.g().p();
            n.d(str2);
            aVarP.c(str, str2);
            return new c(this.f8339b.k().f(aVarP.e()).b(), this.f8340c);
        }

        private final long d() {
            D d10 = this.f8340c;
            n.d(d10);
            C0920d c0920dO = d10.o();
            if (c0920dO.c() != -1) {
                return TimeUnit.SECONDS.toMillis(c0920dO.c());
            }
            Date date = this.f8345h;
            if (date != null) {
                Date date2 = this.f8341d;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.f8347j);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f8343f != null && this.f8340c.r0().n().n() == null) {
                Date date3 = this.f8341d;
                long time2 = date3 != null ? date3.getTime() : this.f8346i;
                Date date4 = this.f8343f;
                n.d(date4);
                long time3 = time2 - date4.getTime();
                if (time3 > 0) {
                    return time3 / ((long) 10);
                }
            }
            return 0L;
        }

        private final boolean e(B b10) {
            return (b10.f("If-Modified-Since") == null && b10.f("If-None-Match") == null) ? false : true;
        }

        private final boolean f() {
            D d10 = this.f8340c;
            n.d(d10);
            return d10.o().c() == -1 && this.f8345h == null;
        }

        public final c b() {
            c cVarC = c();
            return (cVarC.b() == null || !this.f8339b.d().i()) ? cVarC : new c(null, null);
        }
    }

    public c(B b10, D d10) {
        this.f8336a = b10;
        this.f8337b = d10;
    }

    public final D a() {
        return this.f8337b;
    }

    public final B b() {
        return this.f8336a;
    }
}
