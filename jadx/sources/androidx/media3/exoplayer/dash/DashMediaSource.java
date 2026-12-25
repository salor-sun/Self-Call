package androidx.media3.exoplayer.dash;

import D1.A;
import D1.F;
import D1.J;
import D1.V;
import E2.r;
import G1.AbstractC0879a;
import G1.AbstractC0899v;
import G1.Y;
import I1.B;
import P1.l;
import Q1.C1256l;
import Q1.u;
import Q1.w;
import Z1.AbstractC1591a;
import Z1.C;
import Z1.C1601k;
import Z1.C1614y;
import Z1.D;
import Z1.InterfaceC1600j;
import Z1.L;
import Z1.M;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p046d2.j;
import p046d2.k;
import p046d2.m;
import p046d2.n;
import p046d2.o;

/* JADX INFO: loaded from: classes.dex */
public final class DashMediaSource extends AbstractC1591a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final InterfaceC1600j f24599A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final u f24600B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final k f24601C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final O1.b f24602D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final long f24603E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final long f24604F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final L.a f24605G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final o.a f24606H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final e f24607I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final Object f24608J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final SparseArray f24609K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final Runnable f24610L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private final Runnable f24611M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private final androidx.media3.exoplayer.dash.f.b f24612N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private final n f24613O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private I1.f f24614P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private m f24615Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private B f24616R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private IOException f24617S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private Handler f24618T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private A.g f24619U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private Uri f24620V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private Uri f24621W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private P1.c f24622X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f24623Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private long f24624Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private long f24625a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private long f24626b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f24627c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private long f24628d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f24629e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private A f24630f0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final boolean f24631x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final I1.f.a f24632y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final androidx.media3.exoplayer.dash.a.InterfaceC0337a f24633z;

    public static final class Factory implements M {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final /* synthetic */ int f24634k = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final androidx.media3.exoplayer.dash.a.InterfaceC0337a f24635c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final I1.f.a f24636d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private w f24637e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private InterfaceC1600j f24638f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private k f24639g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f24640h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f24641i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private o.a f24642j;

        public Factory(I1.f.a aVar) {
            this(new androidx.media3.exoplayer.dash.d.a(aVar), aVar);
        }

        @Override // Z1.D.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public DashMediaSource f(A a10) {
            AbstractC0879a.e(a10.f2669b);
            o.a dVar = this.f24642j;
            if (dVar == null) {
                dVar = new P1.d();
            }
            List list = a10.f2669b.f2774e;
            return new DashMediaSource(a10, null, this.f24636d, !list.isEmpty() ? new W1.b(dVar, list) : dVar, this.f24635c, this.f24638f, null, this.f24637e.a(a10), this.f24639g, this.f24640h, this.f24641i, null);
        }

        @Override // Z1.D.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Factory b(boolean z10) {
            this.f24635c.b(z10);
            return this;
        }

        @Override // Z1.D.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Factory c(int i10) {
            this.f24635c.c(i10);
            return this;
        }

        @Override // Z1.D.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Factory d(w wVar) {
            this.f24637e = (w) AbstractC0879a.f(wVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // Z1.D.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Factory e(k kVar) {
            this.f24639g = (k) AbstractC0879a.f(kVar, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
            return this;
        }

        @Override // Z1.D.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public Factory a(r.a aVar) {
            this.f24635c.a((r.a) AbstractC0879a.e(aVar));
            return this;
        }

        public Factory(androidx.media3.exoplayer.dash.a.InterfaceC0337a interfaceC0337a, I1.f.a aVar) {
            this.f24635c = (androidx.media3.exoplayer.dash.a.InterfaceC0337a) AbstractC0879a.e(interfaceC0337a);
            this.f24636d = aVar;
            this.f24637e = new C1256l();
            this.f24639g = new j();
            this.f24640h = 30000L;
            this.f24641i = 5000000L;
            this.f24638f = new C1601k();
            b(true);
        }
    }

    class a implements p060e2.b.InterfaceC0453b {
        a() {
        }

        @Override // p060e2.b.InterfaceC0453b
        public void a(IOException iOException) {
            DashMediaSource.this.c0(iOException);
        }

        @Override // p060e2.b.InterfaceC0453b
        public void b() {
            DashMediaSource.this.d0(p060e2.b.i());
        }
    }

    private static final class b extends V {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long f24644e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f24645f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f24646g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f24647h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final long f24648i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final long f24649j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final long f24650k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final P1.c f24651l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final A f24652m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final A.g f24653n;

        public b(long j10, long j11, long j12, int i10, long j13, long j14, long j15, P1.c cVar, A a10, A.g gVar) {
            AbstractC0879a.g(cVar.f12650d == (gVar != null));
            this.f24644e = j10;
            this.f24645f = j11;
            this.f24646g = j12;
            this.f24647h = i10;
            this.f24648i = j13;
            this.f24649j = j14;
            this.f24650k = j15;
            this.f24651l = cVar;
            this.f24652m = a10;
            this.f24653n = gVar;
        }

        private long x(long j10) {
            O1.f fVarL;
            long j11 = this.f24650k;
            if (!y(this.f24651l)) {
                return j11;
            }
            if (j10 > 0) {
                j11 += j10;
                if (j11 > this.f24649j) {
                    return -9223372036854775807L;
                }
            }
            long j12 = this.f24648i + j11;
            long jG = this.f24651l.g(0);
            int i10 = 0;
            while (i10 < this.f24651l.e() - 1 && j12 >= jG) {
                j12 -= jG;
                i10++;
                jG = this.f24651l.g(i10);
            }
            P1.g gVarD = this.f24651l.d(i10);
            int iA = gVarD.a(2);
            return (iA == -1 || (fVarL = ((P1.j) ((P1.a) gVarD.f12685c.get(iA)).f12639c.get(0)).l()) == null || fVarL.g(jG) == 0) ? j11 : (j11 + fVarL.c(fVarL.f(j12, jG))) - j12;
        }

        private static boolean y(P1.c cVar) {
            return cVar.f12650d && cVar.f12651e != -9223372036854775807L && cVar.f12648b == -9223372036854775807L;
        }

        @Override // D1.V
        public int f(Object obj) {
            int iIntValue;
            if ((obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue() - this.f24647h) >= 0 && iIntValue < m()) {
                return iIntValue;
            }
            return -1;
        }

        @Override // D1.V
        public V.b k(int i10, V.b bVar, boolean z10) {
            AbstractC0879a.c(i10, 0, m());
            return bVar.t(z10 ? this.f24651l.d(i10).f12683a : null, z10 ? Integer.valueOf(this.f24647h + i10) : null, 0, this.f24651l.g(i10), Y.U0(this.f24651l.d(i10).f12684b - this.f24651l.d(0).f12684b) - this.f24648i);
        }

        @Override // D1.V
        public int m() {
            return this.f24651l.e();
        }

        @Override // D1.V
        public Object q(int i10) {
            AbstractC0879a.c(i10, 0, m());
            return Integer.valueOf(this.f24647h + i10);
        }

        @Override // D1.V
        public V.d s(int i10, V.d dVar, long j10) {
            AbstractC0879a.c(i10, 0, 1);
            long jX = x(j10);
            Object obj = V.d.f3009q;
            A a10 = this.f24652m;
            P1.c cVar = this.f24651l;
            return dVar.h(obj, a10, cVar, this.f24644e, this.f24645f, this.f24646g, true, y(cVar), this.f24653n, jX, this.f24649j, 0, m() - 1, this.f24648i);
        }

        @Override // D1.V
        public int t() {
            return 1;
        }
    }

    private final class c implements androidx.media3.exoplayer.dash.f.b {
        private c() {
        }

        @Override // androidx.media3.exoplayer.dash.f.b
        public void a(long j10) {
            DashMediaSource.this.U(j10);
        }

        @Override // androidx.media3.exoplayer.dash.f.b
        public void b() {
            DashMediaSource.this.V();
        }

        /* synthetic */ c(DashMediaSource dashMediaSource, a aVar) {
            this();
        }
    }

    static final class d implements o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Pattern f24655a = Pattern.compile("(.+?)(Z|((\\+|-|−)(\\d\\d)(:?(\\d\\d))?))");

        d() {
        }

        @Override // d2.o.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Long a(Uri uri, InputStream inputStream) throws IOException {
            String line = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8)).readLine();
            try {
                Matcher matcher = f24655a.matcher(line);
                if (!matcher.matches()) {
                    throw J.c("Couldn't parse timestamp: " + line, null);
                }
                String strGroup = matcher.group(1);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                long time = simpleDateFormat.parse(strGroup).getTime();
                if (!"Z".equals(matcher.group(2))) {
                    long j10 = "+".equals(matcher.group(4)) ? 1L : -1L;
                    long j11 = Long.parseLong(matcher.group(5));
                    String strGroup2 = matcher.group(7);
                    time -= j10 * (((j11 * 60) + (TextUtils.isEmpty(strGroup2) ? 0L : Long.parseLong(strGroup2))) * 60000);
                }
                return Long.valueOf(time);
            } catch (ParseException e10) {
                throw J.c(null, e10);
            }
        }
    }

    private final class e implements m.b {
        private e() {
        }

        @Override // d2.m.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void p(o oVar, long j10, long j11, boolean z10) {
            DashMediaSource.this.W(oVar, j10, j11);
        }

        @Override // d2.m.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void w(o oVar, long j10, long j11) {
            DashMediaSource.this.X(oVar, j10, j11);
        }

        @Override // d2.m.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public m.c t(o oVar, long j10, long j11, IOException iOException, int i10) {
            return DashMediaSource.this.Y(oVar, j10, j11, iOException, i10);
        }

        @Override // d2.m.b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void n(o oVar, long j10, long j11, int i10) {
            DashMediaSource.this.Z(oVar, j10, j11, i10);
        }

        /* synthetic */ e(DashMediaSource dashMediaSource, a aVar) {
            this();
        }
    }

    final class f implements n {
        f() {
        }

        private void a() throws IOException {
            if (DashMediaSource.this.f24617S != null) {
                throw DashMediaSource.this.f24617S;
            }
        }

        @Override // p046d2.n
        public void b() throws IOException {
            DashMediaSource.this.f24615Q.b();
            a();
        }
    }

    private final class g implements m.b {
        private g() {
        }

        @Override // d2.m.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void p(o oVar, long j10, long j11, boolean z10) {
            DashMediaSource.this.W(oVar, j10, j11);
        }

        @Override // d2.m.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void w(o oVar, long j10, long j11) {
            DashMediaSource.this.a0(oVar, j10, j11);
        }

        @Override // d2.m.b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public m.c t(o oVar, long j10, long j11, IOException iOException, int i10) {
            return DashMediaSource.this.b0(oVar, j10, j11, iOException);
        }

        /* synthetic */ g(DashMediaSource dashMediaSource, a aVar) {
            this();
        }
    }

    private static final class h implements o.a {
        private h() {
        }

        @Override // d2.o.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Long a(Uri uri, InputStream inputStream) {
            return Long.valueOf(Y.c1(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
        }

        /* synthetic */ h(a aVar) {
            this();
        }
    }

    static {
        F.a("media3.exoplayer.dash");
    }

    /* synthetic */ DashMediaSource(A a10, P1.c cVar, I1.f.a aVar, o.a aVar2, androidx.media3.exoplayer.dash.a.InterfaceC0337a interfaceC0337a, InterfaceC1600j interfaceC1600j, p046d2.e eVar, u uVar, k kVar, long j10, long j11, a aVar3) {
        this(a10, cVar, aVar, aVar2, interfaceC0337a, interfaceC1600j, eVar, uVar, kVar, j10, j11);
    }

    private static long N(P1.g gVar, long j10, long j11) {
        long jU0 = Y.U0(gVar.f12684b);
        boolean zR = R(gVar);
        long jMin = Long.MAX_VALUE;
        for (int i10 = 0; i10 < gVar.f12685c.size(); i10++) {
            P1.a aVar = (P1.a) gVar.f12685c.get(i10);
            List list = aVar.f12639c;
            int i11 = aVar.f12638b;
            boolean z10 = (i11 == 1 || i11 == 2) ? false : true;
            if ((!zR || !z10) && !list.isEmpty()) {
                O1.f fVarL = ((P1.j) list.get(0)).l();
                if (fVarL == null) {
                    return jU0 + j10;
                }
                long j12 = fVarL.j(j10, j11);
                if (j12 == 0) {
                    return jU0;
                }
                long jB = (fVarL.b(j10, j11) + j12) - 1;
                jMin = Math.min(jMin, fVarL.a(jB, j10) + fVarL.c(jB) + jU0);
            }
        }
        return jMin;
    }

    private static long O(P1.g gVar, long j10, long j11) {
        long jU0 = Y.U0(gVar.f12684b);
        boolean zR = R(gVar);
        long jMax = jU0;
        for (int i10 = 0; i10 < gVar.f12685c.size(); i10++) {
            P1.a aVar = (P1.a) gVar.f12685c.get(i10);
            List list = aVar.f12639c;
            int i11 = aVar.f12638b;
            boolean z10 = (i11 == 1 || i11 == 2) ? false : true;
            if ((!zR || !z10) && !list.isEmpty()) {
                O1.f fVarL = ((P1.j) list.get(0)).l();
                if (fVarL == null || fVarL.j(j10, j11) == 0) {
                    return jU0;
                }
                jMax = Math.max(jMax, fVarL.c(fVarL.b(j10, j11)) + jU0);
            }
        }
        return jMax;
    }

    private static long P(P1.c cVar, long j10) {
        O1.f fVarL;
        int iE = cVar.e() - 1;
        P1.g gVarD = cVar.d(iE);
        long jU0 = Y.U0(gVarD.f12684b);
        long jG = cVar.g(iE);
        long jU1 = Y.U0(j10);
        long jU2 = Y.U0(cVar.f12647a);
        long jU3 = Y.U0(cVar.f12651e);
        if (jU3 == -9223372036854775807L || jU3 >= 5000000) {
            jU3 = 5000000;
        }
        for (int i10 = 0; i10 < gVarD.f12685c.size(); i10++) {
            List list = ((P1.a) gVarD.f12685c.get(i10)).f12639c;
            if (!list.isEmpty() && (fVarL = ((P1.j) list.get(0)).l()) != null) {
                long jD = ((jU2 + jU0) + fVarL.d(jG, jU1)) - jU1;
                if (jD > 0 && (jD < jU3 - 100000 || (jD > jU3 && jD < jU3 + 100000))) {
                    jU3 = jD;
                }
            }
        }
        return p052d8.e.b(jU3, 1000L, RoundingMode.CEILING);
    }

    private long Q() {
        return Math.min((this.f24627c0 - 1) * 1000, 5000);
    }

    private static boolean R(P1.g gVar) {
        for (int i10 = 0; i10 < gVar.f12685c.size(); i10++) {
            int i11 = ((P1.a) gVar.f12685c.get(i10)).f12638b;
            if (i11 == 1 || i11 == 2) {
                return true;
            }
        }
        return false;
    }

    private static boolean S(P1.g gVar) {
        for (int i10 = 0; i10 < gVar.f12685c.size(); i10++) {
            O1.f fVarL = ((P1.j) ((P1.a) gVar.f12685c.get(i10)).f12639c.get(0)).l();
            if (fVarL == null || fVarL.h()) {
                return true;
            }
        }
        return false;
    }

    private void T() {
        p060e2.b.l(this.f24615Q, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0(IOException iOException) {
        AbstractC0899v.e("DashMediaSource", "Failed to resolve time offset.", iOException);
        this.f24626b0 = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        e0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(long j10) {
        this.f24626b0 = j10;
        e0(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0(boolean z10) {
        long j10;
        long j11;
        long j12;
        for (int i10 = 0; i10 < this.f24609K.size(); i10++) {
            int iKeyAt = this.f24609K.keyAt(i10);
            if (iKeyAt >= this.f24629e0) {
                ((androidx.media3.exoplayer.dash.c) this.f24609K.valueAt(i10)).P(this.f24622X, iKeyAt - this.f24629e0);
            }
        }
        P1.g gVarD = this.f24622X.d(0);
        int iE = this.f24622X.e() - 1;
        P1.g gVarD2 = this.f24622X.d(iE);
        long jG = this.f24622X.g(iE);
        long jU0 = Y.U0(Y.l0(this.f24626b0));
        long jO = O(gVarD, this.f24622X.g(0), jU0);
        long jN = N(gVarD2, jG, jU0);
        boolean z11 = this.f24622X.f12650d && !S(gVarD2);
        if (z11) {
            long j13 = this.f24622X.f12652f;
            if (j13 != -9223372036854775807L) {
                jO = Math.max(jO, jN - Y.U0(j13));
            }
        }
        long j14 = jN - jO;
        P1.c cVar = this.f24622X;
        if (cVar.f12650d) {
            AbstractC0879a.g(cVar.f12647a != -9223372036854775807L);
            long jU1 = (jU0 - Y.U0(this.f24622X.f12647a)) - jO;
            l0(jU1, j14);
            long jB1 = this.f24622X.f12647a + Y.B1(jO);
            long jU2 = jU1 - Y.U0(this.f24619U.f2752a);
            j10 = 0;
            long jMin = Math.min(this.f24604F, j14 / 2);
            j11 = jB1;
            j12 = jU2 < jMin ? jMin : jU2;
        } else {
            j10 = 0;
            j11 = -9223372036854775807L;
            j12 = 0;
        }
        long jU3 = jO - Y.U0(gVarD.f12684b);
        P1.c cVar2 = this.f24622X;
        F(new b(cVar2.f12647a, j11, this.f24626b0, this.f24629e0, jU3, j14, j12, cVar2, f(), this.f24622X.f12650d ? this.f24619U : null));
        if (this.f24631x) {
            return;
        }
        this.f24618T.removeCallbacks(this.f24611M);
        if (z11) {
            this.f24618T.postDelayed(this.f24611M, P(this.f24622X, Y.l0(this.f24626b0)));
        }
        if (this.f24623Y) {
            k0();
            return;
        }
        if (z10) {
            P1.c cVar3 = this.f24622X;
            if (cVar3.f12650d) {
                long j15 = cVar3.f12651e;
                if (j15 != -9223372036854775807L) {
                    if (j15 == j10) {
                        j15 = 5000;
                    }
                    i0(Math.max(j10, (this.f24624Z + j15) - SystemClock.elapsedRealtime()));
                }
            }
        }
    }

    private void f0(P1.o oVar) {
        String str = oVar.f12737a;
        if (Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") || Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
            g0(oVar);
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
            h0(oVar, new d());
            return;
        }
        if (Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") || Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
            h0(oVar, new h(null));
        } else if (Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") || Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
            T();
        } else {
            c0(new IOException("Unsupported UTC timing scheme"));
        }
    }

    private void g0(P1.o oVar) {
        try {
            d0(Y.c1(oVar.f12738b) - this.f24625a0);
        } catch (J e10) {
            c0(e10);
        }
    }

    private void h0(P1.o oVar, o.a aVar) {
        j0(new o(this.f24614P, Uri.parse(oVar.f12738b), 5, aVar), new g(this, null), 1);
    }

    private void i0(long j10) {
        this.f24618T.postDelayed(this.f24610L, j10);
    }

    private void j0(o oVar, m.b bVar, int i10) {
        this.f24615Q.n(oVar, bVar, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0() {
        Uri uri;
        this.f24618T.removeCallbacks(this.f24610L);
        if (this.f24615Q.i()) {
            return;
        }
        if (this.f24615Q.j()) {
            this.f24623Y = true;
            return;
        }
        synchronized (this.f24608J) {
            uri = this.f24620V;
        }
        this.f24623Y = false;
        j0(new o(this.f24614P, new I1.n.b().i(uri).b(1).a(), 4, this.f24606H), this.f24607I, this.f24601C.b(4));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    /* JADX WARN: Code duplicated, block: B:36:0x007d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0083  */
    /* JADX WARN: Code duplicated, block: B:40:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0092  */
    /* JADX WARN: Code duplicated, block: B:47:0x0098  */
    /* JADX WARN: Code duplicated, block: B:50:0x009d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00dc  */
    private void l0(long j10, long j11) {
        long j12;
        long jMin;
        long jB1;
        long j13;
        long jS;
        long j14;
        l lVar;
        long j15;
        long j16;
        long j17;
        long jS2;
        float f10;
        float f11;
        l lVar2;
        l lVar3;
        l lVar4;
        P1.c cVar;
        l lVar5;
        long j18;
        A.g gVar = f().f2671d;
        long jB2 = Y.B1(j10);
        long j19 = gVar.f2754c;
        if (j19 == -9223372036854775807L) {
            l lVar6 = this.f24622X.f12656j;
            if (lVar6 != null) {
                long j20 = lVar6.f12730c;
                if (j20 != -9223372036854775807L) {
                    jMin = Math.min(jB2, j20);
                }
                jB1 = Y.B1(j10 - j11);
                if (jB1 < 0 && j12 > 0) {
                    jB1 = 0;
                }
                j13 = this.f24622X.f12649c;
                if (j13 != -9223372036854775807L) {
                    jB1 = Math.min(jB1 + j13, jB2);
                }
                jS = jB1;
                j14 = gVar.f2753b;
                if (j14 != -9223372036854775807L) {
                    jS = Y.s(j14, jS, jB2);
                } else {
                    lVar = this.f24622X.f12656j;
                    if (lVar != null) {
                        j15 = lVar.f12729b;
                        if (j15 != -9223372036854775807L) {
                            jS = Y.s(j15, jS, jB2);
                        }
                    }
                }
                j16 = jS;
                if (j16 > j12) {
                    j17 = j16;
                } else {
                    j17 = j12;
                }
                jS2 = this.f24619U.f2752a;
                if (jS2 == -9223372036854775807L) {
                    cVar = this.f24622X;
                    lVar5 = cVar.f12656j;
                    if (lVar5 != null) {
                        j18 = lVar5.f12728a;
                        if (j18 != -9223372036854775807L) {
                            jS2 = j18;
                        } else {
                            jS2 = cVar.f12653g;
                            if (jS2 == -9223372036854775807L) {
                                jS2 = this.f24603E;
                            }
                        }
                    } else {
                        jS2 = cVar.f12653g;
                        if (jS2 == -9223372036854775807L) {
                            jS2 = this.f24603E;
                        }
                    }
                }
                if (jS2 < j16) {
                    jS2 = j16;
                }
                if (jS2 > j17) {
                    jS2 = Y.s(Y.B1(j10 - Math.min(this.f24604F, j11 / 2)), j16, j17);
                }
                long j21 = j17;
                f10 = gVar.f2755d;
                if (f10 == -3.4028235E38f) {
                    lVar4 = this.f24622X.f12656j;
                    if (lVar4 != null) {
                        f10 = lVar4.f12731d;
                    } else {
                        f10 = -3.4028235E38f;
                    }
                }
                f11 = gVar.f2756e;
                if (f11 == -3.4028235E38f) {
                    lVar3 = this.f24622X.f12656j;
                    if (lVar3 != null) {
                        f11 = lVar3.f12732e;
                    } else {
                        f11 = -3.4028235E38f;
                    }
                }
                if (f10 == -3.4028235E38f && f11 == -3.4028235E38f && ((lVar2 = this.f24622X.f12656j) == null || lVar2.f12728a == -9223372036854775807L)) {
                    f10 = 1.0f;
                    f11 = 1.0f;
                }
                this.f24619U = new A.g.a().k(jS2).i(j16).g(j21).j(f10).h(f11).f();
            }
            j12 = jB2;
            jB1 = Y.B1(j10 - j11);
            if (jB1 < 0) {
                jB1 = 0;
            }
            j13 = this.f24622X.f12649c;
            if (j13 != -9223372036854775807L) {
                jB1 = Math.min(jB1 + j13, jB2);
            }
            jS = jB1;
            j14 = gVar.f2753b;
            if (j14 != -9223372036854775807L) {
                jS = Y.s(j14, jS, jB2);
            } else {
                lVar = this.f24622X.f12656j;
                if (lVar != null) {
                    j15 = lVar.f12729b;
                    if (j15 != -9223372036854775807L) {
                        jS = Y.s(j15, jS, jB2);
                    }
                }
            }
            j16 = jS;
            if (j16 > j12) {
                j17 = j16;
            } else {
                j17 = j12;
            }
            jS2 = this.f24619U.f2752a;
            if (jS2 == -9223372036854775807L) {
                cVar = this.f24622X;
                lVar5 = cVar.f12656j;
                if (lVar5 != null) {
                    j18 = lVar5.f12728a;
                    if (j18 != -9223372036854775807L) {
                        jS2 = j18;
                    } else {
                        jS2 = cVar.f12653g;
                        if (jS2 == -9223372036854775807L) {
                            jS2 = this.f24603E;
                        }
                    }
                } else {
                    jS2 = cVar.f12653g;
                    if (jS2 == -9223372036854775807L) {
                        jS2 = this.f24603E;
                    }
                }
            }
            if (jS2 < j16) {
                jS2 = j16;
            }
            if (jS2 > j17) {
                jS2 = Y.s(Y.B1(j10 - Math.min(this.f24604F, j11 / 2)), j16, j17);
            }
            long j22 = j17;
            f10 = gVar.f2755d;
            if (f10 == -3.4028235E38f) {
                lVar4 = this.f24622X.f12656j;
                if (lVar4 != null) {
                    f10 = lVar4.f12731d;
                } else {
                    f10 = -3.4028235E38f;
                }
            }
            f11 = gVar.f2756e;
            if (f11 == -3.4028235E38f) {
                lVar3 = this.f24622X.f12656j;
                if (lVar3 != null) {
                    f11 = lVar3.f12732e;
                } else {
                    f11 = -3.4028235E38f;
                }
            }
            if (f10 == -3.4028235E38f) {
                f10 = 1.0f;
                f11 = 1.0f;
            }
            this.f24619U = new A.g.a().k(jS2).i(j16).g(j22).j(f10).h(f11).f();
        }
        jMin = Math.min(jB2, j19);
        j12 = jMin;
        jB1 = Y.B1(j10 - j11);
        if (jB1 < 0) {
            jB1 = 0;
        }
        j13 = this.f24622X.f12649c;
        if (j13 != -9223372036854775807L) {
            jB1 = Math.min(jB1 + j13, jB2);
        }
        jS = jB1;
        j14 = gVar.f2753b;
        if (j14 != -9223372036854775807L) {
            jS = Y.s(j14, jS, jB2);
        } else {
            lVar = this.f24622X.f12656j;
            if (lVar != null) {
                j15 = lVar.f12729b;
                if (j15 != -9223372036854775807L) {
                    jS = Y.s(j15, jS, jB2);
                }
            }
        }
        j16 = jS;
        if (j16 > j12) {
            j17 = j16;
        } else {
            j17 = j12;
        }
        jS2 = this.f24619U.f2752a;
        if (jS2 == -9223372036854775807L) {
            cVar = this.f24622X;
            lVar5 = cVar.f12656j;
            if (lVar5 != null) {
                j18 = lVar5.f12728a;
                if (j18 != -9223372036854775807L) {
                    jS2 = j18;
                } else {
                    jS2 = cVar.f12653g;
                    if (jS2 == -9223372036854775807L) {
                        jS2 = this.f24603E;
                    }
                }
            } else {
                jS2 = cVar.f12653g;
                if (jS2 == -9223372036854775807L) {
                    jS2 = this.f24603E;
                }
            }
        }
        if (jS2 < j16) {
            jS2 = j16;
        }
        if (jS2 > j17) {
            jS2 = Y.s(Y.B1(j10 - Math.min(this.f24604F, j11 / 2)), j16, j17);
        }
        long j23 = j17;
        f10 = gVar.f2755d;
        if (f10 == -3.4028235E38f) {
            lVar4 = this.f24622X.f12656j;
            if (lVar4 != null) {
                f10 = lVar4.f12731d;
            } else {
                f10 = -3.4028235E38f;
            }
        }
        f11 = gVar.f2756e;
        if (f11 == -3.4028235E38f) {
            lVar3 = this.f24622X.f12656j;
            if (lVar3 != null) {
                f11 = lVar3.f12732e;
            } else {
                f11 = -3.4028235E38f;
            }
        }
        if (f10 == -3.4028235E38f) {
            f10 = 1.0f;
            f11 = 1.0f;
        }
        this.f24619U = new A.g.a().k(jS2).i(j16).g(j23).j(f10).h(f11).f();
    }

    @Override // Z1.AbstractC1591a
    protected void E(B b10) {
        this.f24616R = b10;
        this.f24600B.d(Looper.myLooper(), C());
        this.f24600B.g();
        if (this.f24631x) {
            e0(false);
            return;
        }
        this.f24614P = this.f24632y.a();
        this.f24615Q = new m("DashMediaSource");
        this.f24618T = Y.C();
        k0();
    }

    @Override // Z1.AbstractC1591a
    protected void G() {
        this.f24623Y = false;
        this.f24614P = null;
        m mVar = this.f24615Q;
        if (mVar != null) {
            mVar.l();
            this.f24615Q = null;
        }
        this.f24624Z = 0L;
        this.f24625a0 = 0L;
        this.f24620V = this.f24621W;
        this.f24617S = null;
        Handler handler = this.f24618T;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f24618T = null;
        }
        this.f24626b0 = -9223372036854775807L;
        this.f24627c0 = 0;
        this.f24628d0 = -9223372036854775807L;
        this.f24609K.clear();
        this.f24602D.i();
        this.f24600B.a();
    }

    void U(long j10) {
        long j11 = this.f24628d0;
        if (j11 == -9223372036854775807L || j11 < j10) {
            this.f24628d0 = j10;
        }
    }

    void V() {
        this.f24618T.removeCallbacks(this.f24611M);
        k0();
    }

    void W(o oVar, long j10, long j11) {
        C1614y c1614y = new C1614y(oVar.f34178a, oVar.f34179b, oVar.f(), oVar.d(), j10, j11, oVar.a());
        this.f24601C.c(oVar.f34178a);
        this.f24605G.l(c1614y, oVar.f34180c);
    }

    void X(o oVar, long j10, long j11) {
        C1614y c1614y = new C1614y(oVar.f34178a, oVar.f34179b, oVar.f(), oVar.d(), j10, j11, oVar.a());
        this.f24601C.c(oVar.f34178a);
        this.f24605G.o(c1614y, oVar.f34180c);
        P1.c cVar = (P1.c) oVar.e();
        P1.c cVar2 = this.f24622X;
        int iE = cVar2 == null ? 0 : cVar2.e();
        long j12 = cVar.d(0).f12684b;
        int i10 = 0;
        while (i10 < iE && this.f24622X.d(i10).f12684b < j12) {
            i10++;
        }
        if (cVar.f12650d) {
            if (iE - i10 > cVar.e()) {
                AbstractC0899v.i("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j13 = this.f24628d0;
                if (j13 == -9223372036854775807L || cVar.f12654h * 1000 > j13) {
                    this.f24627c0 = 0;
                } else {
                    AbstractC0899v.i("DashMediaSource", "Loaded stale dynamic manifest: " + cVar.f12654h + ", " + this.f24628d0);
                }
            }
            int i11 = this.f24627c0;
            this.f24627c0 = i11 + 1;
            if (i11 < this.f24601C.b(oVar.f34180c)) {
                i0(Q());
                return;
            } else {
                this.f24617S = new O1.c();
                return;
            }
        }
        this.f24622X = cVar;
        this.f24623Y = cVar.f12650d & this.f24623Y;
        this.f24624Z = j10 - j11;
        this.f24625a0 = j10;
        this.f24629e0 += i10;
        synchronized (this.f24608J) {
            if (oVar.f34179b.f7408a.equals(this.f24620V)) {
                Uri uriB = this.f24622X.f12657k;
                if (uriB == null) {
                    uriB = p046d2.f.b(oVar.f());
                }
                this.f24620V = uriB;
            }
        }
        P1.c cVar3 = this.f24622X;
        if (!cVar3.f12650d || this.f24626b0 != -9223372036854775807L) {
            e0(true);
            return;
        }
        P1.o oVar2 = cVar3.f12655i;
        if (oVar2 != null) {
            f0(oVar2);
        } else {
            T();
        }
    }

    m.c Y(o oVar, long j10, long j11, IOException iOException, int i10) {
        C1614y c1614y = new C1614y(oVar.f34178a, oVar.f34179b, oVar.f(), oVar.d(), j10, j11, oVar.a());
        long jA = this.f24601C.a(new k.c(c1614y, new Z1.B(oVar.f34180c), iOException, i10));
        m.c cVarH = jA == -9223372036854775807L ? m.f34161g : m.h(false, jA);
        boolean zC = cVarH.c();
        this.f24605G.s(c1614y, oVar.f34180c, iOException, !zC);
        if (!zC) {
            this.f24601C.c(oVar.f34178a);
        }
        return cVarH;
    }

    void Z(o oVar, long j10, long j11, int i10) {
        this.f24605G.u(i10 == 0 ? new C1614y(oVar.f34178a, oVar.f34179b, j10) : new C1614y(oVar.f34178a, oVar.f34179b, oVar.f(), oVar.d(), j10, j11, oVar.a()), oVar.f34180c, i10);
    }

    void a0(o oVar, long j10, long j11) {
        C1614y c1614y = new C1614y(oVar.f34178a, oVar.f34179b, oVar.f(), oVar.d(), j10, j11, oVar.a());
        this.f24601C.c(oVar.f34178a);
        this.f24605G.o(c1614y, oVar.f34180c);
        d0(((Long) oVar.e()).longValue() - j10);
    }

    @Override // Z1.D
    public synchronized void b(A a10) {
        this.f24630f0 = a10;
    }

    m.c b0(o oVar, long j10, long j11, IOException iOException) {
        this.f24605G.s(new C1614y(oVar.f34178a, oVar.f34179b, oVar.f(), oVar.d(), j10, j11, oVar.a()), oVar.f34180c, iOException, true);
        this.f24601C.c(oVar.f34178a);
        c0(iOException);
        return m.f34160f;
    }

    @Override // Z1.D
    public boolean c(A a10) {
        A aF = f();
        A.h hVar = (A.h) AbstractC0879a.e(aF.f2669b);
        A.h hVar2 = a10.f2669b;
        return hVar2 != null && hVar2.f2770a.equals(hVar.f2770a) && hVar2.f2774e.equals(hVar.f2774e) && Objects.equals(hVar2.f2772c, hVar.f2772c) && aF.f2671d.equals(a10.f2671d);
    }

    @Override // Z1.D
    public synchronized A f() {
        return this.f24630f0;
    }

    @Override // Z1.D
    public void g(C c10) {
        androidx.media3.exoplayer.dash.c cVar = (androidx.media3.exoplayer.dash.c) c10;
        cVar.L();
        this.f24609K.remove(cVar.f24677q);
    }

    @Override // Z1.D
    public void k() {
        this.f24613O.b();
    }

    @Override // Z1.D
    public C u(D.b bVar, p046d2.b bVar2, long j10) {
        int iIntValue = ((Integer) bVar.f19094a).intValue() - this.f24629e0;
        L.a aVarZ = z(bVar);
        androidx.media3.exoplayer.dash.c cVar = new androidx.media3.exoplayer.dash.c(this.f24629e0 + iIntValue, this.f24622X, this.f24602D, iIntValue, this.f24633z, this.f24616R, null, this.f24600B, x(bVar), this.f24601C, aVarZ, this.f24626b0, this.f24613O, bVar2, this.f24599A, this.f24612N, C());
        this.f24609K.put(cVar.f24677q, cVar);
        return cVar;
    }

    private DashMediaSource(A a10, P1.c cVar, I1.f.a aVar, o.a aVar2, androidx.media3.exoplayer.dash.a.InterfaceC0337a interfaceC0337a, InterfaceC1600j interfaceC1600j, p046d2.e eVar, u uVar, k kVar, long j10, long j11) {
        this.f24630f0 = a10;
        this.f24619U = a10.f2671d;
        this.f24620V = ((A.h) AbstractC0879a.e(a10.f2669b)).f2770a;
        this.f24621W = a10.f2669b.f2770a;
        this.f24622X = cVar;
        this.f24632y = aVar;
        this.f24606H = aVar2;
        this.f24633z = interfaceC0337a;
        this.f24600B = uVar;
        this.f24601C = kVar;
        this.f24603E = j10;
        this.f24604F = j11;
        this.f24599A = interfaceC1600j;
        this.f24602D = new O1.b();
        boolean z10 = cVar != null;
        this.f24631x = z10;
        a aVar3 = null;
        this.f24605G = z(null);
        this.f24608J = new Object();
        this.f24609K = new SparseArray();
        this.f24612N = new c(this, aVar3);
        this.f24628d0 = -9223372036854775807L;
        this.f24626b0 = -9223372036854775807L;
        if (!z10) {
            this.f24607I = new e(this, aVar3);
            this.f24613O = new f();
            this.f24610L = new Runnable() { // from class: O1.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f11824q.k0();
                }
            };
            this.f24611M = new Runnable() { // from class: O1.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f11825q.e0(false);
                }
            };
            return;
        }
        AbstractC0879a.g(true ^ cVar.f12650d);
        this.f24607I = null;
        this.f24610L = null;
        this.f24611M = null;
        this.f24613O = new n.a();
    }
}
