package p133j5;

import Ma.j;
import android.content.ContentResolver;
import android.net.Uri;
import android.os.Build;
import com.facebook.imagepipeline.producers.A;
import com.facebook.imagepipeline.producers.C2016a;
import com.facebook.imagepipeline.producers.C2022g;
import com.facebook.imagepipeline.producers.C2023h;
import com.facebook.imagepipeline.producers.C2024i;
import com.facebook.imagepipeline.producers.C2026k;
import com.facebook.imagepipeline.producers.C2027l;
import com.facebook.imagepipeline.producers.C2030o;
import com.facebook.imagepipeline.producers.C2031p;
import com.facebook.imagepipeline.producers.C2033s;
import com.facebook.imagepipeline.producers.C2036v;
import com.facebook.imagepipeline.producers.C2037w;
import com.facebook.imagepipeline.producers.C2039y;
import com.facebook.imagepipeline.producers.H;
import com.facebook.imagepipeline.producers.I;
import com.facebook.imagepipeline.producers.M;
import com.facebook.imagepipeline.producers.N;
import com.facebook.imagepipeline.producers.S;
import com.facebook.imagepipeline.producers.T;
import com.facebook.imagepipeline.producers.X;
import com.facebook.imagepipeline.producers.Y;
import com.facebook.imagepipeline.producers.b0;
import com.facebook.imagepipeline.producers.d0;
import com.facebook.imagepipeline.producers.i0;
import com.facebook.imagepipeline.producers.j0;
import com.facebook.imagepipeline.producers.k0;
import com.facebook.imagepipeline.producers.n0;
import com.facebook.imagepipeline.producers.p0;
import com.facebook.imagepipeline.producers.r0;
import com.facebook.imagepipeline.producers.t0;
import com.facebook.imagepipeline.producers.u0;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p132j4.k;
import p287u5.b;
import p315w5.d;

/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final a f38085K = new a(null);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private final Lazy f38086A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private final Lazy f38087B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private final Lazy f38088C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private final Lazy f38089D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private final Lazy f38090E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final Lazy f38091F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private final Lazy f38092G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private final Lazy f38093H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private final Lazy f38094I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final Lazy f38095J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ContentResolver f38096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C f38097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final X f38098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f38099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f38100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p0 f38101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final EnumC2576n f38102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f38103h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f38104i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f38105j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final d f38106k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f38107l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f38108m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f38109n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Set f38110o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Map f38111p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Map f38112q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Map f38113r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Lazy f38114s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Lazy f38115t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Lazy f38116u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Lazy f38117v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Lazy f38118w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Lazy f38119x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final Lazy f38120y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Lazy f38121z;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String c(Uri uri) {
            String string = uri.toString();
            n.f(string, "toString(...)");
            if (string.length() <= 30) {
                return string;
            }
            String strSubstring = string.substring(0, 30);
            n.f(strSubstring, "substring(...)");
            return strSubstring + "...";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void d(b bVar) {
            k.b(Boolean.valueOf(bVar.k().f() <= b.c.ENCODED_MEMORY_CACHE.f()));
        }

        private a() {
        }
    }

    public W(ContentResolver contentResolver, C c10, X x10, boolean z10, boolean z11, p0 p0Var, EnumC2576n enumC2576n, boolean z12, boolean z13, boolean z14, d dVar, boolean z15, boolean z16, boolean z17, Set set) {
        n.g(contentResolver, "contentResolver");
        n.g(c10, "producerFactory");
        n.g(x10, "networkFetcher");
        n.g(p0Var, "threadHandoffProducerQueue");
        n.g(enumC2576n, "downsampleMode");
        n.g(dVar, "imageTranscoderFactory");
        this.f38096a = contentResolver;
        this.f38097b = c10;
        this.f38098c = x10;
        this.f38099d = z10;
        this.f38100e = z11;
        this.f38101f = p0Var;
        this.f38102g = enumC2576n;
        this.f38103h = z12;
        this.f38104i = z13;
        this.f38105j = z14;
        this.f38106k = dVar;
        this.f38107l = z15;
        this.f38108m = z16;
        this.f38109n = z17;
        this.f38110o = set;
        this.f38111p = new LinkedHashMap();
        this.f38112q = new LinkedHashMap();
        this.f38113r = new LinkedHashMap();
        this.f38114s = j.b(new p012ab.a() { // from class: j5.D
            @Override // p012ab.a
            public final Object invoke() {
                return W.b0(this.f38067q);
            }
        });
        this.f38115t = j.b(new p012ab.a() { // from class: j5.V
            @Override // p012ab.a
            public final Object invoke() {
                return W.V(this.f38084q);
            }
        });
        this.f38116u = j.b(new p012ab.a() { // from class: j5.E
            @Override // p012ab.a
            public final Object invoke() {
                return W.T(this.f38068q);
            }
        });
        this.f38117v = j.b(new p012ab.a() { // from class: j5.F
            @Override // p012ab.a
            public final Object invoke() {
                return W.c0(this.f38069q);
            }
        });
        this.f38118w = j.b(new p012ab.a() { // from class: j5.G
            @Override // p012ab.a
            public final Object invoke() {
                return W.u(this.f38070q);
            }
        });
        this.f38119x = j.b(new p012ab.a() { // from class: j5.H
            @Override // p012ab.a
            public final Object invoke() {
                return W.d0(this.f38071q);
            }
        });
        this.f38120y = j.b(new p012ab.a() { // from class: j5.I
            @Override // p012ab.a
            public final Object invoke() {
                return W.v(this.f38072q);
            }
        });
        this.f38121z = j.b(new p012ab.a() { // from class: j5.J
            @Override // p012ab.a
            public final Object invoke() {
                return W.W(this.f38073q);
            }
        });
        this.f38086A = j.b(new p012ab.a() { // from class: j5.K
            @Override // p012ab.a
            public final Object invoke() {
                return W.t(this.f38074q);
            }
        });
        this.f38087B = j.b(new p012ab.a() { // from class: j5.L
            @Override // p012ab.a
            public final Object invoke() {
                return W.s(this.f38075q);
            }
        });
        this.f38088C = j.b(new p012ab.a() { // from class: j5.M
            @Override // p012ab.a
            public final Object invoke() {
                return W.X(this.f38076q);
            }
        });
        this.f38089D = j.b(new p012ab.a() { // from class: j5.N
            @Override // p012ab.a
            public final Object invoke() {
                return W.a0(this.f38077q);
            }
        });
        this.f38090E = j.b(new p012ab.a() { // from class: j5.O
            @Override // p012ab.a
            public final Object invoke() {
                return W.U(this.f38078q);
            }
        });
        this.f38091F = j.b(new p012ab.a() { // from class: j5.P
            @Override // p012ab.a
            public final Object invoke() {
                return W.Z(this.f38079q);
            }
        });
        this.f38092G = j.b(new p012ab.a() { // from class: j5.Q
            @Override // p012ab.a
            public final Object invoke() {
                return W.n0(this.f38080q);
            }
        });
        this.f38093H = j.b(new p012ab.a() { // from class: j5.S
            @Override // p012ab.a
            public final Object invoke() {
                return W.Y(this.f38081q);
            }
        });
        this.f38094I = j.b(new p012ab.a() { // from class: j5.T
            @Override // p012ab.a
            public final Object invoke() {
                return W.S(this.f38082q);
            }
        });
        this.f38095J = j.b(new p012ab.a() { // from class: j5.U
            @Override // p012ab.a
            public final Object invoke() {
                return W.w(this.f38083q);
            }
        });
    }

    private final d0 A(b bVar) {
        d0 d0VarO;
        if (!p301v5.b.d()) {
            Uri uriV = bVar.v();
            n.f(uriV, "getSourceUri(...)");
            if (uriV == null) {
                throw new IllegalStateException("Uri is null.");
            }
            int iW = bVar.w();
            if (iW == 0) {
                return O();
            }
            switch (iW) {
                case 2:
                    return bVar.i() ? M() : N();
                case 3:
                    return bVar.i() ? M() : K();
                case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                    if (bVar.i()) {
                        return M();
                    }
                    return p160l4.a.c(this.f38096a.getType(uriV)) ? N() : I();
                case 5:
                    return H();
                case 6:
                    return L();
                case 7:
                    return D();
                case 8:
                    return R();
                default:
                    Set set = this.f38110o;
                    if (set != null) {
                        Iterator it = set.iterator();
                        if (it.hasNext()) {
                            android.support.v4.media.session.b.a(it.next());
                            throw null;
                        }
                    }
                    throw new IllegalArgumentException("Unsupported uri scheme! Uri is: " + f38085K.c(uriV));
            }
        }
        p301v5.b.a("ProducerSequenceFactory#getBasicDecodedImageSequence");
        try {
            Uri uriV2 = bVar.v();
            n.f(uriV2, "getSourceUri(...)");
            if (uriV2 == null) {
                throw new IllegalStateException("Uri is null.");
            }
            int iW2 = bVar.w();
            if (iW2 != 0) {
                switch (iW2) {
                    case 2:
                        if (bVar.i()) {
                            d0 d0VarM = M();
                            p301v5.b.b();
                            return d0VarM;
                        }
                        d0VarO = N();
                        break;
                    case 3:
                        if (bVar.i()) {
                            d0 d0VarM2 = M();
                            p301v5.b.b();
                            return d0VarM2;
                        }
                        d0VarO = K();
                        break;
                    case IntBufferBatchMountItem.INSTRUCTION_DELETE /* 4 */:
                        if (bVar.i()) {
                            d0 d0VarM3 = M();
                            p301v5.b.b();
                            return d0VarM3;
                        }
                        if (p160l4.a.c(this.f38096a.getType(uriV2))) {
                            d0 d0VarN = N();
                            p301v5.b.b();
                            return d0VarN;
                        }
                        d0VarO = I();
                        break;
                    case 5:
                        d0VarO = H();
                        break;
                    case 6:
                        d0VarO = L();
                        break;
                    case 7:
                        d0VarO = D();
                        break;
                    case 8:
                        d0VarO = R();
                        break;
                    default:
                        Set set2 = this.f38110o;
                        if (set2 != null) {
                            Iterator it2 = set2.iterator();
                            if (it2.hasNext()) {
                                android.support.v4.media.session.b.a(it2.next());
                                throw null;
                            }
                        }
                        throw new IllegalArgumentException("Unsupported uri scheme! Uri is: " + f38085K.c(uriV2));
                }
            } else {
                d0VarO = O();
            }
            p301v5.b.b();
            return d0VarO;
        } catch (Throwable th) {
            p301v5.b.b();
            throw th;
        }
    }

    private final synchronized d0 B(d0 d0Var) {
        d0 d0VarF;
        d0VarF = (d0) this.f38113r.get(d0Var);
        if (d0VarF == null) {
            d0VarF = this.f38097b.f(d0Var);
            this.f38113r.put(d0Var, d0VarF);
        }
        return d0VarF;
    }

    private final synchronized d0 F(d0 d0Var) {
        C2033s c2033sK;
        c2033sK = this.f38097b.k(d0Var);
        n.f(c2033sK, "newDelayProducer(...)");
        return c2033sK;
    }

    private final synchronized d0 Q(d0 d0Var) {
        d0 d0VarA;
        d0VarA = (d0) this.f38111p.get(d0Var);
        if (d0VarA == null) {
            b0 b0VarB = this.f38097b.B(d0Var);
            n.f(b0VarB, "newPostprocessorProducer(...)");
            d0VarA = this.f38097b.A(b0VarB);
            this.f38111p.put(d0Var, d0VarA);
        }
        return d0VarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 S(W w10) {
        n.g(w10, "this$0");
        H hQ = w10.f38097b.q();
        n.f(hQ, "newLocalAssetFetchProducer(...)");
        return w10.g0(hQ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 T(W w10) {
        n.g(w10, "this$0");
        if (!p301v5.b.d()) {
            return new j0(w10.x());
        }
        p301v5.b.a("ProducerSequenceFactory#getLocalContentUriFetchEncodedImageProducerSequence:init");
        try {
            return new j0(w10.x());
        } finally {
            p301v5.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 U(W w10) {
        n.g(w10, "this$0");
        I iR = w10.f38097b.r();
        n.f(iR, "newLocalContentUriFetchProducer(...)");
        return w10.h0(iR, new u0[]{w10.f38097b.s(), w10.f38097b.t()});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 V(W w10) {
        n.g(w10, "this$0");
        if (!p301v5.b.d()) {
            return new j0(w10.y());
        }
        p301v5.b.a("ProducerSequenceFactory#getLocalFileFetchEncodedImageProducerSequence:init");
        try {
            return new j0(w10.y());
        } finally {
            p301v5.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 W(W w10) {
        n.g(w10, "this$0");
        if (!p301v5.b.d()) {
            return w10.f38097b.E(w10.y());
        }
        p301v5.b.a("ProducerSequenceFactory#getLocalFileFetchToEncodedMemoryPrefetchSequence:init");
        try {
            return w10.f38097b.E(w10.y());
        } finally {
            p301v5.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 X(W w10) {
        n.g(w10, "this$0");
        M mU = w10.f38097b.u();
        n.f(mU, "newLocalFileFetchProducer(...)");
        return w10.g0(mU);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 Y(W w10) {
        n.g(w10, "this$0");
        N nV = w10.f38097b.v();
        n.f(nV, "newLocalResourceFetchProducer(...)");
        return w10.g0(nV);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 Z(W w10) throws Throwable {
        n.g(w10, "this$0");
        if (Build.VERSION.SDK_INT < 29) {
            throw new Throwable("Unreachable exception. Just to make linter happy for the lazy block.");
        }
        S sW = w10.f38097b.w();
        n.f(sW, "newLocalThumbnailBitmapSdk29Producer(...)");
        return w10.e0(sW);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 a0(W w10) {
        n.g(w10, "this$0");
        T tX = w10.f38097b.x();
        n.f(tX, "newLocalVideoThumbnailProducer(...)");
        return w10.e0(tX);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 b0(W w10) {
        n.g(w10, "this$0");
        if (!p301v5.b.d()) {
            return new j0(w10.z());
        }
        p301v5.b.a("ProducerSequenceFactory#getNetworkFetchEncodedImageProducerSequence:init");
        try {
            return new j0(w10.z());
        } finally {
            p301v5.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 c0(W w10) {
        n.g(w10, "this$0");
        if (!p301v5.b.d()) {
            return w10.f0(w10.C());
        }
        p301v5.b.a("ProducerSequenceFactory#getNetworkFetchSequence:init");
        try {
            return w10.f0(w10.C());
        } finally {
            p301v5.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 d0(W w10) {
        n.g(w10, "this$0");
        if (!p301v5.b.d()) {
            return w10.f38097b.E(w10.z());
        }
        p301v5.b.a("ProducerSequenceFactory#getNetworkFetchToEncodedMemoryPrefetchSequence");
        try {
            return w10.f38097b.E(w10.z());
        } finally {
            p301v5.b.b();
        }
    }

    private final d0 e0(d0 d0Var) {
        C2024i c2024iE = this.f38097b.e(d0Var);
        n.f(c2024iE, "newBitmapMemoryCacheProducer(...)");
        C2023h c2023hD = this.f38097b.d(c2024iE);
        n.f(c2023hD, "newBitmapMemoryCacheKeyMultiplexProducer(...)");
        d0 d0VarB = this.f38097b.b(c2023hD, this.f38101f);
        n.f(d0VarB, "newBackgroundThreadHandoffProducer(...)");
        if (!this.f38107l && !this.f38108m) {
            C2022g c2022gC = this.f38097b.c(d0VarB);
            n.f(c2022gC, "newBitmapMemoryCacheGetProducer(...)");
            return c2022gC;
        }
        C2022g c2022gC2 = this.f38097b.c(d0VarB);
        n.f(c2022gC2, "newBitmapMemoryCacheGetProducer(...)");
        C2026k c2026kG = this.f38097b.g(c2022gC2);
        n.f(c2026kG, "newBitmapProbeProducer(...)");
        return c2026kG;
    }

    private final d0 g0(d0 d0Var) {
        return h0(d0Var, new u0[]{this.f38097b.t()});
    }

    private final d0 h0(d0 d0Var, u0[] u0VarArr) {
        return f0(m0(k0(d0Var), u0VarArr));
    }

    private final d0 j0(d0 d0Var) {
        C2037w c2037wM;
        C2037w c2037wM2;
        if (!p301v5.b.d()) {
            if (this.f38104i) {
                Y yZ = this.f38097b.z(d0Var);
                n.f(yZ, "newPartialDiskCacheProducer(...)");
                c2037wM2 = this.f38097b.m(yZ);
            } else {
                c2037wM2 = this.f38097b.m(d0Var);
            }
            n.d(c2037wM2);
            C2036v c2036vL = this.f38097b.l(c2037wM2);
            n.f(c2036vL, "newDiskCacheReadProducer(...)");
            return c2036vL;
        }
        p301v5.b.a("ProducerSequenceFactory#newDiskCacheSequence");
        try {
            if (this.f38104i) {
                Y yZ2 = this.f38097b.z(d0Var);
                n.f(yZ2, "newPartialDiskCacheProducer(...)");
                c2037wM = this.f38097b.m(yZ2);
            } else {
                c2037wM = this.f38097b.m(d0Var);
            }
            n.d(c2037wM);
            C2036v c2036vL2 = this.f38097b.l(c2037wM);
            n.f(c2036vL2, "newDiskCacheReadProducer(...)");
            return c2036vL2;
        } finally {
            p301v5.b.b();
        }
    }

    private final d0 k0(d0 d0Var) {
        if (this.f38105j) {
            d0Var = j0(d0Var);
        }
        d0 d0VarO = this.f38097b.o(d0Var);
        n.f(d0VarO, "newEncodedMemoryCacheProducer(...)");
        if (!this.f38108m) {
            C2039y c2039yN = this.f38097b.n(d0VarO);
            n.f(c2039yN, "newEncodedCacheKeyMultiplexProducer(...)");
            return c2039yN;
        }
        A aP = this.f38097b.p(d0VarO);
        n.f(aP, "newEncodedProbeProducer(...)");
        C2039y c2039yN2 = this.f38097b.n(aP);
        n.f(c2039yN2, "newEncodedCacheKeyMultiplexProducer(...)");
        return c2039yN2;
    }

    private final d0 l0(u0[] u0VarArr) {
        t0 t0VarG = this.f38097b.G(u0VarArr);
        n.f(t0VarG, "newThumbnailBranchProducer(...)");
        k0 k0VarD = this.f38097b.D(t0VarG, true, this.f38106k);
        n.f(k0VarD, "newResizeAndRotateProducer(...)");
        return k0VarD;
    }

    private final d0 m0(d0 d0Var, u0[] u0VarArr) {
        C2016a c2016aA = C.a(d0Var);
        n.f(c2016aA, "newAddImageTransformMetaDataProducer(...)");
        r0 r0VarF = this.f38097b.F(this.f38097b.D(c2016aA, true, this.f38106k));
        n.f(r0VarF, "newThrottlingProducer(...)");
        C2027l c2027lH = C.h(l0(u0VarArr), r0VarF);
        n.f(c2027lH, "newBranchOnSeparateImagesProducer(...)");
        return c2027lH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 n0(W w10) {
        n.g(w10, "this$0");
        i0 i0VarC = w10.f38097b.C();
        n.f(i0VarC, "newQualifiedResourceFetchProducer(...)");
        return w10.g0(i0VarC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 s(W w10) {
        n.g(w10, "this$0");
        if (!p301v5.b.d()) {
            I iR = w10.f38097b.r();
            n.f(iR, "newLocalContentUriFetchProducer(...)");
            return w10.f38097b.b(w10.k0(iR), w10.f38101f);
        }
        p301v5.b.a("ProducerSequenceFactory#getBackgroundLocalContentUriFetchToEncodeMemorySequence:init");
        try {
            I iR2 = w10.f38097b.r();
            n.f(iR2, "newLocalContentUriFetchProducer(...)");
            return w10.f38097b.b(w10.k0(iR2), w10.f38101f);
        } finally {
            p301v5.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 t(W w10) {
        n.g(w10, "this$0");
        if (!p301v5.b.d()) {
            M mU = w10.f38097b.u();
            n.f(mU, "newLocalFileFetchProducer(...)");
            return w10.f38097b.b(w10.k0(mU), w10.f38101f);
        }
        p301v5.b.a("ProducerSequenceFactory#getBackgroundLocalFileFetchToEncodeMemorySequence");
        try {
            M mU2 = w10.f38097b.u();
            n.f(mU2, "newLocalFileFetchProducer(...)");
            return w10.f38097b.b(w10.k0(mU2), w10.f38101f);
        } finally {
            p301v5.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 u(W w10) {
        n.g(w10, "this$0");
        if (!p301v5.b.d()) {
            return w10.f38097b.b(w10.C(), w10.f38101f);
        }
        p301v5.b.a("ProducerSequenceFactory#getBackgroundNetworkFetchToEncodedMemorySequence:init");
        try {
            return w10.f38097b.b(w10.C(), w10.f38101f);
        } finally {
            p301v5.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 v(W w10) {
        n.g(w10, "this$0");
        if (!p301v5.b.d()) {
            return w10.i0(w10.f38098c);
        }
        p301v5.b.a("ProducerSequenceFactory#getCommonNetworkFetchToEncodedMemorySequence");
        try {
            return w10.i0(w10.f38098c);
        } finally {
            p301v5.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 w(W w10) {
        n.g(w10, "this$0");
        C2030o c2030oI = w10.f38097b.i();
        n.f(c2030oI, "newDataFetchProducer(...)");
        return w10.f0(w10.f38097b.D(C.a(c2030oI), true, w10.f38106k));
    }

    public final d0 C() {
        return (d0) this.f38120y.getValue();
    }

    public final d0 D() {
        return (d0) this.f38095J.getValue();
    }

    public final d0 E(b bVar) {
        n.g(bVar, "imageRequest");
        if (!p301v5.b.d()) {
            d0 d0VarA = A(bVar);
            if (bVar.l() != null) {
                d0VarA = Q(d0VarA);
            }
            if (this.f38103h) {
                d0VarA = B(d0VarA);
            }
            return (!this.f38109n || bVar.e() <= 0) ? d0VarA : F(d0VarA);
        }
        p301v5.b.a("ProducerSequenceFactory#getDecodedImageProducerSequence");
        try {
            d0 d0VarA2 = A(bVar);
            if (bVar.l() != null) {
                d0VarA2 = Q(d0VarA2);
            }
            if (this.f38103h) {
                d0VarA2 = B(d0VarA2);
            }
            if (this.f38109n && bVar.e() > 0) {
                d0VarA2 = F(d0VarA2);
            }
            return d0VarA2;
        } finally {
            p301v5.b.b();
        }
    }

    public final d0 G(b bVar) {
        n.g(bVar, "imageRequest");
        a aVar = f38085K;
        aVar.d(bVar);
        int iW = bVar.w();
        if (iW == 0) {
            return P();
        }
        if (iW == 2 || iW == 3) {
            return J();
        }
        Uri uriV = bVar.v();
        n.f(uriV, "getSourceUri(...)");
        throw new IllegalArgumentException("Unsupported uri scheme for encoded image fetch! Uri is: " + aVar.c(uriV));
    }

    public final d0 H() {
        return (d0) this.f38094I.getValue();
    }

    public final d0 I() {
        return (d0) this.f38090E.getValue();
    }

    public final d0 J() {
        Object value = this.f38121z.getValue();
        n.f(value, "getValue(...)");
        return (d0) value;
    }

    public final d0 K() {
        return (d0) this.f38088C.getValue();
    }

    public final d0 L() {
        return (d0) this.f38093H.getValue();
    }

    public final d0 M() {
        return (d0) this.f38091F.getValue();
    }

    public final d0 N() {
        return (d0) this.f38089D.getValue();
    }

    public final d0 O() {
        return (d0) this.f38117v.getValue();
    }

    public final d0 P() {
        Object value = this.f38119x.getValue();
        n.f(value, "getValue(...)");
        return (d0) value;
    }

    public final d0 R() {
        return (d0) this.f38092G.getValue();
    }

    public final d0 f0(d0 d0Var) {
        n.g(d0Var, "inputProducer");
        if (!p301v5.b.d()) {
            C2031p c2031pJ = this.f38097b.j(d0Var);
            n.f(c2031pJ, "newDecodeProducer(...)");
            return e0(c2031pJ);
        }
        p301v5.b.a("ProducerSequenceFactory#newBitmapCacheGetToDecodeSequence");
        try {
            C2031p c2031pJ2 = this.f38097b.j(d0Var);
            n.f(c2031pJ2, "newDecodeProducer(...)");
            return e0(c2031pJ2);
        } finally {
            p301v5.b.b();
        }
    }

    public final synchronized d0 i0(X x10) {
        try {
            n.g(x10, "networkFetcher");
            boolean z10 = false;
            if (!p301v5.b.d()) {
                d0 d0VarY = this.f38097b.y(x10);
                n.f(d0VarY, "newNetworkFetchProducer(...)");
                C2016a c2016aA = C.a(k0(d0VarY));
                n.f(c2016aA, "newAddImageTransformMetaDataProducer(...)");
                C c10 = this.f38097b;
                if (this.f38099d && this.f38102g != EnumC2576n.NEVER) {
                    z10 = true;
                }
                return c10.D(c2016aA, z10, this.f38106k);
            }
            p301v5.b.a("ProducerSequenceFactory#createCommonNetworkFetchToEncodedMemorySequence");
            try {
                d0 d0VarY2 = this.f38097b.y(x10);
                n.f(d0VarY2, "newNetworkFetchProducer(...)");
                C2016a c2016aA2 = C.a(k0(d0VarY2));
                n.f(c2016aA2, "newAddImageTransformMetaDataProducer(...)");
                C c11 = this.f38097b;
                if (this.f38099d && this.f38102g != EnumC2576n.NEVER) {
                    z10 = true;
                }
                k0 k0VarD = c11.D(c2016aA2, z10, this.f38106k);
                p301v5.b.b();
                return k0VarD;
            } catch (Throwable th) {
                p301v5.b.b();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final d0 x() {
        Object value = this.f38087B.getValue();
        n.f(value, "getValue(...)");
        return (d0) value;
    }

    public final d0 y() {
        Object value = this.f38086A.getValue();
        n.f(value, "getValue(...)");
        return (d0) value;
    }

    public final d0 z() {
        Object value = this.f38118w.getValue();
        n.f(value, "getValue(...)");
        return (d0) value;
    }
}
