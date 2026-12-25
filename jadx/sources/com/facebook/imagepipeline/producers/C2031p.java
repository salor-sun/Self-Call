package com.facebook.imagepipeline.producers;

import android.graphics.Bitmap;
import android.net.Uri;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p133j5.C2563a;
import p133j5.EnumC2576n;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2031p implements d0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f28980m = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p174m4.a f28981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f28982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p175m5.c f28983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p175m5.e f28984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final EnumC2576n f28985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f28986f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f28987g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final d0 f28988h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f28989i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final C2563a f28990j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Runnable f28991k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p132j4.n f28992l;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.p$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean b(p203o5.k kVar, p119i5.d dVar) {
            return (((long) kVar.getWidth()) * ((long) kVar.getHeight())) * ((long) p357z5.c.h(dVar.f37643h)) > 104857600;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.p$b */
    private final class b extends d {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ C2031p f28993k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2031p c2031p, InterfaceC2029n interfaceC2029n, e0 e0Var, boolean z10, int i10) {
            super(c2031p, interfaceC2029n, e0Var, z10, i10);
            p026bb.n.g(interfaceC2029n, "consumer");
            p026bb.n.g(e0Var, "producerContext");
            this.f28993k = c2031p;
        }

        @Override // com.facebook.imagepipeline.producers.C2031p.d
        protected synchronized boolean J(p203o5.k kVar, int i10) {
            return AbstractC2018c.f(i10) ? false : super.J(kVar, i10);
        }

        @Override // com.facebook.imagepipeline.producers.C2031p.d
        protected int x(p203o5.k kVar) {
            p026bb.n.g(kVar, "encodedImage");
            return kVar.M();
        }

        @Override // com.facebook.imagepipeline.producers.C2031p.d
        protected p203o5.p z() {
            p203o5.p pVarD = p203o5.o.d(0, false, false);
            p026bb.n.f(pVarD, "of(...)");
            return pVarD;
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.p$c */
    private final class c extends d {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final p175m5.f f28994k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final p175m5.e f28995l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ C2031p f28996m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2031p c2031p, InterfaceC2029n interfaceC2029n, e0 e0Var, p175m5.f fVar, p175m5.e eVar, boolean z10, int i10) {
            super(c2031p, interfaceC2029n, e0Var, z10, i10);
            p026bb.n.g(interfaceC2029n, "consumer");
            p026bb.n.g(e0Var, "producerContext");
            p026bb.n.g(fVar, "progressiveJpegParser");
            p026bb.n.g(eVar, "progressiveJpegConfig");
            this.f28996m = c2031p;
            this.f28994k = fVar;
            this.f28995l = eVar;
            I(0);
        }

        @Override // com.facebook.imagepipeline.producers.C2031p.d
        protected synchronized boolean J(p203o5.k kVar, int i10) {
            if (kVar == null) {
                return false;
            }
            try {
                boolean zJ = super.J(kVar, i10);
                if (AbstractC2018c.f(i10) || AbstractC2018c.n(i10, 8)) {
                    if (!AbstractC2018c.n(i10, 4) && p203o5.k.a0(kVar) && kVar.z() == p006a5.b.f19923b) {
                        if (!this.f28994k.g(kVar)) {
                            return false;
                        }
                        int iD = this.f28994k.d();
                        if (iD <= y()) {
                            return false;
                        }
                        if (iD < this.f28995l.a(y()) && !this.f28994k.e()) {
                            return false;
                        }
                        I(iD);
                    }
                }
                return zJ;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.facebook.imagepipeline.producers.C2031p.d
        protected int x(p203o5.k kVar) {
            p026bb.n.g(kVar, "encodedImage");
            return this.f28994k.c();
        }

        @Override // com.facebook.imagepipeline.producers.C2031p.d
        protected p203o5.p z() {
            p203o5.p pVarB = this.f28995l.b(this.f28994k.d());
            p026bb.n.f(pVarB, "getQualityInfo(...)");
            return pVarB;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.p$d */
    abstract class d extends AbstractC2034t {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e0 f28997c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f28998d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final g0 f28999e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final p119i5.d f29000f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f29001g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final G f29002h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f29003i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ C2031p f29004j;

        /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.p$d$a */
        public static final class a extends AbstractC2021f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f29006b;

            a(boolean z10) {
                this.f29006b = z10;
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC2021f, com.facebook.imagepipeline.producers.f0
            public void a() {
                if (d.this.f28997c.z()) {
                    d.this.f29002h.h();
                }
            }

            @Override // com.facebook.imagepipeline.producers.f0
            public void b() {
                if (this.f29006b) {
                    d.this.A();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(final C2031p c2031p, InterfaceC2029n interfaceC2029n, e0 e0Var, boolean z10, final int i10) {
            super(interfaceC2029n);
            p026bb.n.g(interfaceC2029n, "consumer");
            p026bb.n.g(e0Var, "producerContext");
            this.f29004j = c2031p;
            this.f28997c = e0Var;
            this.f28998d = "ProgressiveDecoder";
            this.f28999e = e0Var.u();
            p119i5.d dVarH = e0Var.E().h();
            p026bb.n.f(dVarH, "getImageDecodeOptions(...)");
            this.f29000f = dVarH;
            this.f29002h = new G(c2031p.f(), new G.d() { // from class: com.facebook.imagepipeline.producers.q
                @Override // com.facebook.imagepipeline.producers.G.d
                public final void a(p203o5.k kVar, int i11) throws Throwable {
                    C2031p.d.r(this.f29007a, c2031p, i10, kVar, i11);
                }
            }, dVarH.f37636a);
            e0Var.b(new a(z10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void A() {
            E(true);
            p().b();
        }

        private final void B(Throwable th) {
            E(true);
            p().a(th);
        }

        private final void C(p203o5.e eVar, int i10) {
            p188n4.a aVarB = this.f29004j.c().b(eVar);
            try {
                E(AbstractC2018c.e(i10));
                p().c(aVarB, i10);
            } finally {
                p188n4.a.E(aVarB);
            }
        }

        private final p203o5.e D(p203o5.k kVar, int i10, p203o5.p pVar) {
            boolean z10 = this.f29004j.h() != null && ((Boolean) this.f29004j.i().get()).booleanValue();
            try {
                return this.f29004j.g().a(kVar, i10, pVar, this.f29000f);
            } catch (OutOfMemoryError e10) {
                if (!z10) {
                    throw e10;
                }
                Runnable runnableH = this.f29004j.h();
                if (runnableH != null) {
                    runnableH.run();
                }
                System.gc();
                return this.f29004j.g().a(kVar, i10, pVar, this.f29000f);
            }
        }

        private final void E(boolean z10) {
            synchronized (this) {
                if (z10) {
                    if (!this.f29001g) {
                        p().d(1.0f);
                        this.f29001g = true;
                        Ma.D d10 = Ma.D.f10906a;
                        this.f29002h.c();
                    }
                }
            }
        }

        private final void F(p203o5.k kVar) {
            if (kVar.z() != p006a5.b.f19923b) {
                return;
            }
            kVar.N0(p315w5.a.c(kVar, p357z5.c.h(this.f29000f.f37643h), 104857600));
        }

        private final void H(p203o5.k kVar, p203o5.e eVar, int i10) {
            this.f28997c.o("encoded_width", Integer.valueOf(kVar.getWidth()));
            this.f28997c.o("encoded_height", Integer.valueOf(kVar.getHeight()));
            this.f28997c.o("encoded_size", Integer.valueOf(kVar.M()));
            this.f28997c.o("image_color_space", kVar.s());
            if (eVar instanceof p203o5.d) {
                this.f28997c.o("bitmap_config", String.valueOf(((p203o5.d) eVar).H0().getConfig()));
            }
            if (eVar != null) {
                eVar.J(this.f28997c.getExtras());
            }
            this.f28997c.o("last_scan_num", Integer.valueOf(i10));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void r(d dVar, C2031p c2031p, int i10, p203o5.k kVar, int i11) throws Throwable {
            p026bb.n.g(dVar, "this$0");
            p026bb.n.g(c2031p, "this$1");
            if (kVar != null) {
                p287u5.b bVarE = dVar.f28997c.E();
                dVar.f28997c.o("image_format", kVar.z().a());
                Uri uriV = bVarE.v();
                kVar.Q0(uriV != null ? uriV.toString() : null);
                EnumC2576n enumC2576nG = bVarE.g();
                if (enumC2576nG == null) {
                    enumC2576nG = c2031p.e();
                }
                boolean zN = AbstractC2018c.n(i11, 16);
                if ((enumC2576nG == EnumC2576n.ALWAYS || (enumC2576nG == EnumC2576n.AUTO && !zN)) && (c2031p.d() || !p244r4.f.n(bVarE.v()))) {
                    p119i5.h hVarT = bVarE.t();
                    p026bb.n.f(hVarT, "getRotationOptions(...)");
                    kVar.N0(p315w5.a.b(hVarT, bVarE.r(), kVar, i10));
                }
                if (dVar.f28997c.e().H().i()) {
                    dVar.F(kVar);
                }
                dVar.v(kVar, i11, dVar.f29003i);
            }
        }

        private final void v(p203o5.k kVar, int i10, int i11) throws Throwable {
            p203o5.e eVarD;
            int i12 = i10;
            if ((kVar.z() != p006a5.b.f19923b && AbstractC2018c.f(i12)) || this.f29001g || !p203o5.k.a0(kVar)) {
                return;
            }
            if (p026bb.n.c(kVar.z(), p006a5.b.f19925d) && C2031p.f28980m.b(kVar, this.f29000f)) {
                IllegalStateException illegalStateException = new IllegalStateException("Image is too big to attempt decoding: w = " + kVar.getWidth() + ", h = " + kVar.getHeight() + ", pixel config = " + this.f29000f.f37643h + ", max bitmap size = 104857600");
                this.f28999e.k(this.f28997c, "DecodeProducer", illegalStateException, null);
                B(illegalStateException);
                return;
            }
            p006a5.c cVarZ = kVar.z();
            p026bb.n.f(cVarZ, "getImageFormat(...)");
            String strA = cVarZ.a();
            String str = "unknown";
            String str2 = strA == null ? "unknown" : strA;
            String str3 = kVar.getWidth() + "x" + kVar.getHeight();
            String strValueOf = String.valueOf(kVar.J());
            boolean zE = AbstractC2018c.e(i12);
            boolean z10 = zE && !AbstractC2018c.n(i12, 8);
            boolean zN = AbstractC2018c.n(i12, 4);
            p119i5.g gVarR = this.f28997c.E().r();
            if (gVarR != null) {
                str = gVarR.f37667a + "x" + gVarR.f37668b;
            }
            try {
                long jF = this.f29002h.f();
                String string = this.f28997c.E().v().toString();
                p026bb.n.f(string, "toString(...)");
                int iM = (z10 || zN) ? kVar.M() : x(kVar);
                p203o5.p pVarZ = (z10 || zN) ? p203o5.o.f40417d : z();
                this.f28999e.d(this.f28997c, "DecodeProducer");
                try {
                    p026bb.n.d(pVarZ);
                    eVarD = D(kVar, iM, pVarZ);
                    try {
                        if (kVar.J() != 1) {
                            i12 |= 16;
                        }
                        this.f28999e.j(this.f28997c, "DecodeProducer", w(eVarD, jF, pVarZ, zE, str2, str3, str, strValueOf));
                        H(kVar, eVarD, i11);
                        C(eVarD, i12);
                        p203o5.k.e(kVar);
                    } catch (Exception e10) {
                        e = e10;
                        pVarZ = pVarZ;
                        str = str;
                        jF = jF;
                        p026bb.n.d(pVarZ);
                        this.f28999e.k(this.f28997c, "DecodeProducer", e, w(eVarD, jF, pVarZ, zE, str2, str3, str, strValueOf));
                        B(e);
                        p203o5.k.e(kVar);
                    }
                } catch (p175m5.a e11) {
                    try {
                        try {
                            p203o5.k kVarA = e11.a();
                            p146k4.a.K(this.f28998d, "%s, {uri: %s, firstEncodedBytes: %s, length: %d}", e11.getMessage(), string, kVarA.u(10), Integer.valueOf(kVarA.M()));
                            throw e11;
                        } catch (Exception e12) {
                            e = e12;
                            eVarD = null;
                            p026bb.n.d(pVarZ);
                            this.f28999e.k(this.f28997c, "DecodeProducer", e, w(eVarD, jF, pVarZ, zE, str2, str3, str, strValueOf));
                            B(e);
                            p203o5.k.e(kVar);
                        }
                    } catch (Throwable th) {
                        th = th;
                        p203o5.k.e(kVar);
                        throw th;
                    }
                } catch (Exception e13) {
                    e = e13;
                    eVarD = null;
                    p026bb.n.d(pVarZ);
                    this.f28999e.k(this.f28997c, "DecodeProducer", e, w(eVarD, jF, pVarZ, zE, str2, str3, str, strValueOf));
                    B(e);
                    p203o5.k.e(kVar);
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        private final Map w(p203o5.e eVar, long j10, p203o5.p pVar, boolean z10, String str, String str2, String str3, String str4) {
            Map extras;
            Object obj;
            String string = null;
            if (!this.f28999e.f(this.f28997c, "DecodeProducer")) {
                return null;
            }
            String strValueOf = String.valueOf(j10);
            String strValueOf2 = String.valueOf(pVar.b());
            String strValueOf3 = String.valueOf(z10);
            if (eVar != null && (extras = eVar.getExtras()) != null && (obj = extras.get("non_fatal_decode_error")) != null) {
                string = obj.toString();
            }
            if (!(eVar instanceof p203o5.f)) {
                String str5 = string;
                HashMap map = new HashMap(7);
                map.put("queueTime", strValueOf);
                map.put("hasGoodQuality", strValueOf2);
                map.put("isFinal", strValueOf3);
                map.put("encodedImageSize", str2);
                map.put("imageFormat", str);
                map.put("requestedImageSize", str3);
                map.put("sampleSize", str4);
                if (str5 != null) {
                    map.put("non_fatal_decode_error", str5);
                }
                return p132j4.g.c(map);
            }
            String str6 = string;
            Bitmap bitmapH0 = ((p203o5.f) eVar).H0();
            p026bb.n.f(bitmapH0, "getUnderlyingBitmap(...)");
            String str7 = bitmapH0.getWidth() + "x" + bitmapH0.getHeight();
            HashMap map2 = new HashMap(8);
            map2.put("bitmapSize", str7);
            map2.put("queueTime", strValueOf);
            map2.put("hasGoodQuality", strValueOf2);
            map2.put("isFinal", strValueOf3);
            map2.put("encodedImageSize", str2);
            map2.put("imageFormat", str);
            map2.put("requestedImageSize", str3);
            map2.put("sampleSize", str4);
            int byteCount = bitmapH0.getByteCount();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(byteCount);
            map2.put("byteCount", sb2.toString());
            if (str6 != null) {
                map2.put("non_fatal_decode_error", str6);
            }
            return p132j4.g.c(map2);
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC2018c
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public void i(p203o5.k kVar, int i10) {
            if (!p301v5.b.d()) {
                boolean zE = AbstractC2018c.e(i10);
                if (zE) {
                    if (kVar == null) {
                        boolean zC = p026bb.n.c(this.f28997c.P("cached_value_found"), Boolean.TRUE);
                        if (!this.f28997c.e().H().h() || this.f28997c.S() == u5.b.c.FULL_FETCH || zC) {
                            B(new p244r4.a("Encoded image is null."));
                            return;
                        }
                    } else if (!kVar.Y()) {
                        B(new p244r4.a("Encoded image is not valid."));
                        return;
                    }
                }
                if (J(kVar, i10)) {
                    boolean zN = AbstractC2018c.n(i10, 4);
                    if (zE || zN || this.f28997c.z()) {
                        this.f29002h.h();
                        return;
                    }
                    return;
                }
                return;
            }
            p301v5.b.a("DecodeProducer#onNewResultImpl");
            try {
                boolean zE2 = AbstractC2018c.e(i10);
                if (zE2) {
                    if (kVar == null) {
                        boolean zC2 = p026bb.n.c(this.f28997c.P("cached_value_found"), Boolean.TRUE);
                        if (this.f28997c.e().H().h()) {
                            if (this.f28997c.S() != u5.b.c.FULL_FETCH) {
                                if (zC2) {
                                }
                            }
                        }
                        B(new p244r4.a("Encoded image is null."));
                        return;
                    }
                    if (!kVar.Y()) {
                        B(new p244r4.a("Encoded image is not valid."));
                        return;
                    }
                }
                if (J(kVar, i10)) {
                    boolean zN2 = AbstractC2018c.n(i10, 4);
                    if (zE2 || zN2 || this.f28997c.z()) {
                        this.f29002h.h();
                    }
                    Ma.D d10 = Ma.D.f10906a;
                }
            } finally {
                p301v5.b.b();
            }
        }

        protected final void I(int i10) {
            this.f29003i = i10;
        }

        protected boolean J(p203o5.k kVar, int i10) {
            return this.f29002h.k(kVar, i10);
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC2034t, com.facebook.imagepipeline.producers.AbstractC2018c
        public void g() {
            A();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC2034t, com.facebook.imagepipeline.producers.AbstractC2018c
        public void h(Throwable th) {
            p026bb.n.g(th, "t");
            B(th);
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC2034t, com.facebook.imagepipeline.producers.AbstractC2018c
        protected void j(float f10) {
            super.j(f10 * 0.99f);
        }

        protected abstract int x(p203o5.k kVar);

        protected final int y() {
            return this.f29003i;
        }

        protected abstract p203o5.p z();
    }

    public C2031p(p174m4.a aVar, Executor executor, p175m5.c cVar, p175m5.e eVar, EnumC2576n enumC2576n, boolean z10, boolean z11, d0 d0Var, int i10, C2563a c2563a, Runnable runnable, p132j4.n nVar) {
        p026bb.n.g(aVar, "byteArrayPool");
        p026bb.n.g(executor, "executor");
        p026bb.n.g(cVar, "imageDecoder");
        p026bb.n.g(eVar, "progressiveJpegConfig");
        p026bb.n.g(enumC2576n, "downsampleMode");
        p026bb.n.g(d0Var, "inputProducer");
        p026bb.n.g(c2563a, "closeableReferenceFactory");
        p026bb.n.g(nVar, "recoverFromDecoderOOM");
        this.f28981a = aVar;
        this.f28982b = executor;
        this.f28983c = cVar;
        this.f28984d = eVar;
        this.f28985e = enumC2576n;
        this.f28986f = z10;
        this.f28987g = z11;
        this.f28988h = d0Var;
        this.f28989i = i10;
        this.f28990j = c2563a;
        this.f28991k = runnable;
        this.f28992l = nVar;
    }

    @Override // com.facebook.imagepipeline.producers.d0
    public void b(InterfaceC2029n interfaceC2029n, e0 e0Var) {
        C2031p c2031p;
        e0 e0Var2;
        InterfaceC2029n cVar;
        p026bb.n.g(interfaceC2029n, "consumer");
        p026bb.n.g(e0Var, "context");
        if (p301v5.b.d()) {
            p301v5.b.a("DecodeProducer#produceResults");
            try {
                p287u5.b bVarE = e0Var.E();
                this.f28988h.b((p244r4.f.n(bVarE.v()) || p287u5.c.s(bVarE.v())) ? new c(this, interfaceC2029n, e0Var, new p175m5.f(this.f28981a), this.f28984d, this.f28987g, this.f28989i) : new b(this, interfaceC2029n, e0Var, this.f28987g, this.f28989i), e0Var);
                Ma.D d10 = Ma.D.f10906a;
                return;
            } finally {
                p301v5.b.b();
            }
        }
        p287u5.b bVarE2 = e0Var.E();
        if (p244r4.f.n(bVarE2.v()) || p287u5.c.s(bVarE2.v())) {
            c2031p = this;
            e0Var2 = e0Var;
            cVar = new c(c2031p, interfaceC2029n, e0Var2, new p175m5.f(c2031p.f28981a), c2031p.f28984d, c2031p.f28987g, c2031p.f28989i);
        } else {
            cVar = new b(this, interfaceC2029n, e0Var, this.f28987g, this.f28989i);
            c2031p = this;
            e0Var2 = e0Var;
        }
        c2031p.f28988h.b(cVar, e0Var2);
    }

    public final C2563a c() {
        return this.f28990j;
    }

    public final boolean d() {
        return this.f28986f;
    }

    public final EnumC2576n e() {
        return this.f28985e;
    }

    public final Executor f() {
        return this.f28982b;
    }

    public final p175m5.c g() {
        return this.f28983c;
    }

    public final Runnable h() {
        return this.f28991k;
    }

    public final p132j4.n i() {
        return this.f28992l;
    }
}
