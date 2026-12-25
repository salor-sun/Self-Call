package p075f3;

import Gc.h;
import Qa.e;
import Wc.C1573h;
import Wc.InterfaceC1575j;
import Wc.K;
import Wc.a0;
import Wc.r;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p061e3.u;
import p229q3.g;
import p229q3.i;
import p229q3.o;
import p313w3.AbstractC3091b;
import p313w3.p;
import p336xc.AbstractC3167t0;

/* JADX INFO: renamed from: f3.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2400g implements InterfaceC2406m {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f35437e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f35438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f35439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f35440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC2411s f35441d;

    /* JADX INFO: renamed from: f3.g$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: f3.g$b */
    private static final class b extends r {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Exception f35442r;

        public b(a0 a0Var) {
            super(a0Var);
        }

        public final Exception b() {
            return this.f35442r;
        }

        @Override // Wc.r, Wc.a0
        public long x(C1573h c1573h, long j10) throws Exception {
            try {
                return super.x(c1573h, j10);
            } catch (Exception e10) {
                this.f35442r = e10;
                throw e10;
            }
        }
    }

    /* JADX INFO: renamed from: f3.g$c */
    public static final class c implements InterfaceC2406m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f35443a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final InterfaceC2411s f35444b;

        public c(h hVar, InterfaceC2411s interfaceC2411s) {
            this.f35443a = hVar;
            this.f35444b = interfaceC2411s;
        }

        @Override // p075f3.InterfaceC2406m.a
        public InterfaceC2406m a(p103h3.o oVar, o oVar2, p061e3.r rVar) {
            return new C2400g(oVar.c(), oVar2, this.f35443a, this.f35444b);
        }
    }

    /* JADX INFO: renamed from: f3.g$d */
    static final class d extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f35445t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f35446u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f35447v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f35449x;

        d(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f35447v = obj;
            this.f35449x |= Integer.MIN_VALUE;
            return C2400g.this.a(this);
        }
    }

    public C2400g(w wVar, o oVar, h hVar, InterfaceC2411s interfaceC2411s) {
        this.f35438a = wVar;
        this.f35439b = oVar;
        this.f35440c = hVar;
        this.f35441d = interfaceC2411s;
    }

    private final void c(BitmapFactory.Options options, C2407n c2407n) {
        Bitmap.Config configG = i.g(this.f35439b);
        if (c2407n.b() || u.a(c2407n)) {
            configG = AbstractC3091b.e(configG);
        }
        if (i.e(this.f35439b) && configG == Bitmap.Config.ARGB_8888 && n.c(options.outMimeType, "image/jpeg")) {
            configG = Bitmap.Config.RGB_565;
        }
        if (Build.VERSION.SDK_INT >= 26 && options.outConfig == Bitmap.Config.RGBA_F16 && configG != Bitmap.Config.HARDWARE) {
            configG = Bitmap.Config.RGBA_F16;
        }
        options.inPreferredConfig = configG;
    }

    private final void d(BitmapFactory.Options options, C2407n c2407n) {
        if (options.outWidth <= 0 || options.outHeight <= 0) {
            options.inSampleSize = 1;
            options.inScaled = false;
            return;
        }
        int i10 = u.b(c2407n) ? options.outHeight : options.outWidth;
        int i11 = u.b(c2407n) ? options.outWidth : options.outHeight;
        long jB = C2405l.b(i10, i11, this.f35439b.k(), this.f35439b.j(), g.c(this.f35439b));
        int iC = p.c(jB);
        int iD = p.d(jB);
        int iA = C2405l.a(i10, i11, iC, iD, this.f35439b.j());
        options.inSampleSize = iA;
        double dC = C2405l.c(((double) i10) / ((double) iA), ((double) i11) / ((double) iA), iC, iD, this.f35439b.j());
        if (this.f35439b.i() == p243r3.c.INEXACT) {
            dC = p111hb.g.g(dC, 1.0d);
        }
        boolean z10 = dC == 1.0d;
        options.inScaled = !z10;
        if (z10) {
            return;
        }
        if (dC > 1.0d) {
            options.inDensity = p055db.a.b(((double) Integer.MAX_VALUE) / dC);
            options.inTargetDensity = Integer.MAX_VALUE;
        } else {
            options.inDensity = Integer.MAX_VALUE;
            options.inTargetDensity = p055db.a.b(((double) Integer.MAX_VALUE) * dC);
        }
    }

    private final C2404k e(BitmapFactory.Options options) throws Exception {
        b bVar = new b(this.f35438a.P0());
        InterfaceC1575j interfaceC1575jD = K.d(bVar);
        boolean z10 = true;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(interfaceC1575jD.peek().q(), null, options);
        Exception excB = bVar.b();
        if (excB != null) {
            throw excB;
        }
        options.inJustDecodeBounds = false;
        t tVar = t.f35474a;
        C2407n c2407nA = tVar.a(options.outMimeType, interfaceC1575jD, this.f35441d);
        Exception excB2 = bVar.b();
        if (excB2 != null) {
            throw excB2;
        }
        options.inMutable = false;
        if (Build.VERSION.SDK_INT >= 26 && i.i(this.f35439b) != null) {
            options.inPreferredColorSpace = i.i(this.f35439b);
        }
        options.inPremultiplied = i.k(this.f35439b);
        c(options, c2407nA);
        d(options, c2407nA);
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(interfaceC1575jD.q(), null, options);
            Xa.c.a(interfaceC1575jD, null);
            Exception excB3 = bVar.b();
            if (excB3 != null) {
                throw excB3;
            }
            if (bitmapDecodeStream == null) {
                throw new IllegalStateException("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the image source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
            }
            bitmapDecodeStream.setDensity(this.f35439b.c().getResources().getDisplayMetrics().densityDpi);
            p061e3.n nVarC = u.c(new BitmapDrawable(this.f35439b.c().getResources(), tVar.b(bitmapDecodeStream, c2407nA)));
            if (options.inSampleSize <= 1 && !options.inScaled) {
                z10 = false;
            }
            return new C2404k(nVarC, z10);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Xa.c.a(interfaceC1575jD, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C2404k f(C2400g c2400g) {
        return c2400g.e(new BitmapFactory.Options());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p075f3.InterfaceC2406m
    public Object a(e eVar) throws Throwable {
        d dVar;
        h hVar;
        final C2400g c2400g;
        h hVar2;
        Throwable th;
        if (eVar instanceof d) {
            dVar = (d) eVar;
            int i10 = dVar.f35449x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f35449x = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(eVar);
            }
        } else {
            dVar = new d(eVar);
        }
        Object obj = dVar.f35447v;
        Object objE = Ra.b.e();
        int i11 = dVar.f35449x;
        try {
            if (i11 == 0) {
                Ma.r.b(obj);
                hVar = this.f35440c;
                dVar.f35445t = this;
                dVar.f35446u = hVar;
                dVar.f35449x = 1;
                if (hVar.b(dVar) != objE) {
                    c2400g = this;
                }
                return objE;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                hVar2 = (h) dVar.f35445t;
                try {
                    Ma.r.b(obj);
                    C2404k c2404k = (C2404k) obj;
                    hVar2.a();
                    return c2404k;
                } catch (Throwable th2) {
                    th = th2;
                    hVar2.a();
                    throw th;
                }
            }
            h hVar3 = (h) dVar.f35446u;
            c2400g = (C2400g) dVar.f35445t;
            Ma.r.b(obj);
            hVar = hVar3;
            p012ab.a aVar = new p012ab.a() { // from class: f3.f
                @Override // p012ab.a
                public final Object invoke() {
                    return C2400g.f(this.f35436q);
                }
            };
            dVar.f35445t = hVar;
            dVar.f35446u = null;
            dVar.f35449x = 2;
            Object objC = AbstractC3167t0.c(null, aVar, dVar, 1, null);
            if (objC != objE) {
                hVar2 = hVar;
                obj = objC;
                C2404k c2404k2 = (C2404k) obj;
                hVar2.a();
                return c2404k2;
            }
            return objE;
        } catch (Throwable th3) {
            hVar2 = hVar;
            th = th3;
            hVar2.a();
            throw th;
        }
    }
}
