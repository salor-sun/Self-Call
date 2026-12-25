package com.facebook.react.views.image;

import F4.RunnableC0797b;
import F4.q;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.A;
import com.facebook.react.uimanager.B;
import com.facebook.react.uimanager.C2088a;
import com.facebook.react.uimanager.C2121q0;
import com.facebook.react.uimanager.J;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.swmansion.reanimated.layoutReanimation.Snapshot;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p133j5.EnumC2576n;
import p203o5.m;
import p260s6.o;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends J4.d {

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final a f30390R = new a(null);

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final Matrix f30391S = new Matrix();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private p344y6.a f30392A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private p344y6.a f30393B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private Drawable f30394C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private Drawable f30395D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f30396E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private q f30397F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private Shader.TileMode f30398G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f30399H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private b f30400I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private p273t5.a f30401J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private g f30402K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private C4.d f30403L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f30404M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f30405N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private ReadableMap f30406O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private float f30407P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private com.facebook.react.views.image.c f30408Q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final C4.b f30409x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Object f30410y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final List f30411z;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final G4.a b(Context context) {
            G4.b bVar = new G4.b(context.getResources());
            G4.d dVarA = G4.d.a(0.0f);
            dVarA.o(true);
            G4.a aVarA = bVar.u(dVarA).a();
            n.f(aVarA, "build(...)");
            return aVarA;
        }

        private a() {
        }
    }

    private final class b extends p287u5.a {
        public b() {
        }

        @Override // p287u5.a, p287u5.d
        public p188n4.a b(Bitmap bitmap, p091g5.d dVar) {
            n.g(bitmap, "source");
            n.g(dVar, "bitmapFactory");
            Rect rect = new Rect(0, 0, h.this.getWidth(), h.this.getHeight());
            h.this.f30397F.a(h.f30391S, rect, bitmap.getWidth(), bitmap.getHeight(), 0.0f, 0.0f);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            BitmapShader bitmapShader = new BitmapShader(bitmap, h.this.f30398G, h.this.f30398G);
            bitmapShader.setLocalMatrix(h.f30391S);
            paint.setShader(bitmapShader);
            p188n4.a aVarA = dVar.a(h.this.getWidth(), h.this.getHeight());
            n.f(aVarA, "createBitmap(...)");
            try {
                new Canvas((Bitmap) aVarA.M()).drawRect(rect, paint);
                p188n4.a aVarClone = aVarA.clone();
                n.f(aVarClone, "clone(...)");
                return aVarClone;
            } finally {
                p188n4.a.E(aVarA);
            }
        }
    }

    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f30414b;

        static {
            int[] iArr = new int[p050d6.a.values().length];
            try {
                iArr[p050d6.a.ONLY_IF_CACHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f30413a = iArr;
            int[] iArr2 = new int[com.facebook.react.views.image.c.values().length];
            try {
                iArr2[com.facebook.react.views.image.c.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[com.facebook.react.views.image.c.RESIZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            f30414b = iArr2;
        }
    }

    public static final class d extends g {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ EventDispatcher f30415v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ h f30416w;

        d(EventDispatcher eventDispatcher, h hVar) {
            this.f30415v = eventDispatcher;
            this.f30416w = hVar;
        }

        @Override // C4.d
        public void e(String str, Throwable th) {
            n.g(str, "id");
            n.g(th, "throwable");
            EventDispatcher eventDispatcher = this.f30415v;
            if (eventDispatcher == null) {
                return;
            }
            eventDispatcher.d(com.facebook.react.views.image.b.f30372p.a(C2121q0.f(this.f30416w), this.f30416w.getId(), th));
        }

        @Override // C4.d
        public void q(String str, Object obj) {
            n.g(str, "id");
            EventDispatcher eventDispatcher = this.f30415v;
            if (eventDispatcher == null) {
                return;
            }
            eventDispatcher.d(com.facebook.react.views.image.b.f30372p.d(C2121q0.f(this.f30416w), this.f30416w.getId()));
        }

        @Override // com.facebook.react.views.image.g
        public void x(int i10, int i11) {
            if (this.f30415v == null || this.f30416w.getImageSource$ReactAndroid_release() == null) {
                return;
            }
            EventDispatcher eventDispatcher = this.f30415v;
            com.facebook.react.views.image.b.a aVar = com.facebook.react.views.image.b.f30372p;
            int iF = C2121q0.f(this.f30416w);
            int id = this.f30416w.getId();
            p344y6.a imageSource$ReactAndroid_release = this.f30416w.getImageSource$ReactAndroid_release();
            eventDispatcher.d(aVar.e(iF, id, imageSource$ReactAndroid_release != null ? imageSource$ReactAndroid_release.e() : null, i10, i11));
        }

        @Override // C4.d
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public void l(String str, m mVar, Animatable animatable) {
            EventDispatcher eventDispatcher;
            n.g(str, "id");
            if (mVar == null || this.f30416w.getImageSource$ReactAndroid_release() == null || (eventDispatcher = this.f30415v) == null) {
                return;
            }
            com.facebook.react.views.image.b.a aVar = com.facebook.react.views.image.b.f30372p;
            int iF = C2121q0.f(this.f30416w);
            int id = this.f30416w.getId();
            p344y6.a imageSource$ReactAndroid_release = this.f30416w.getImageSource$ReactAndroid_release();
            eventDispatcher.d(aVar.c(iF, id, imageSource$ReactAndroid_release != null ? imageSource$ReactAndroid_release.e() : null, mVar.getWidth(), mVar.getHeight()));
            this.f30415v.d(aVar.b(C2121q0.f(this.f30416w), this.f30416w.getId()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, C4.b bVar, com.facebook.react.views.image.a aVar, Object obj) {
        super(context, f30390R.b(context));
        n.g(context, "context");
        n.g(bVar, "draweeControllerBuilder");
        this.f30409x = bVar;
        this.f30410y = obj;
        this.f30411z = new ArrayList();
        this.f30397F = com.facebook.react.views.image.d.b();
        this.f30398G = com.facebook.react.views.image.d.a();
        this.f30404M = -1;
        this.f30407P = 1.0f;
        this.f30408Q = com.facebook.react.views.image.c.AUTO;
        setLegacyVisibilityHandlingEnabled(true);
    }

    private final p119i5.g getResizeOptions() {
        int iRound = Math.round(getWidth() * this.f30407P);
        int iRound2 = Math.round(getHeight() * this.f30407P);
        if (iRound <= 0 || iRound2 <= 0) {
            return null;
        }
        return new p119i5.g(iRound, iRound2, 0.0f, 0.0f, 12, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0010, code lost:
    
        if (r2.equals("default") == false) goto L21;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final p050d6.a j(java.lang.String r2) {
        /*
            r1 = this;
            if (r2 == 0) goto L39
            int r0 = r2.hashCode()
            switch(r0) {
                case -1564134880: goto L2b;
                case -934641255: goto L1f;
                case 706834161: goto L13;
                case 1544803905: goto La;
                default: goto L9;
            }
        L9:
            goto L33
        La:
            java.lang.String r0 = "default"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L39
            goto L33
        L13:
            java.lang.String r0 = "only-if-cached"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L1c
            goto L33
        L1c:
            d6.a r2 = p050d6.a.ONLY_IF_CACHED
            return r2
        L1f:
            java.lang.String r0 = "reload"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L28
            goto L33
        L28:
            d6.a r2 = p050d6.a.RELOAD
            return r2
        L2b:
            java.lang.String r0 = "force-cache"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L36
        L33:
            d6.a r2 = p050d6.a.DEFAULT
            return r2
        L36:
            d6.a r2 = p050d6.a.FORCE_CACHE
            return r2
        L39:
            d6.a r2 = p050d6.a.DEFAULT
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.image.h.j(java.lang.String):d6.a");
    }

    private final u5.b.c k(p050d6.a aVar) {
        return c.f30413a[aVar.ordinal()] == 1 ? u5.b.c.DISK_CACHE : u5.b.c.FULL_FETCH;
    }

    private final boolean l() {
        return this.f30411z.size() > 1;
    }

    private final boolean m() {
        return this.f30398G != Shader.TileMode.CLAMP;
    }

    private final void o(boolean z10) {
        p344y6.a aVar = this.f30392A;
        if (aVar == null) {
            return;
        }
        Uri uriF = aVar.f();
        p050d6.a aVarC = aVar.c();
        u5.b.c cVarK = k(aVarC);
        ArrayList arrayList = new ArrayList();
        p273t5.a aVar2 = this.f30401J;
        if (aVar2 != null) {
            arrayList.add(aVar2);
        }
        b bVar = this.f30400I;
        if (bVar != null) {
            arrayList.add(bVar);
        }
        p287u5.d dVarA = e.f30387b.a(arrayList);
        p119i5.g resizeOptions = z10 ? getResizeOptions() : null;
        if (aVarC == p050d6.a.RELOAD) {
            p342y4.d.a().g(uriF);
        }
        p287u5.c cVarI = p287u5.c.x(uriF).J(dVarA).N(resizeOptions).y(true).K(this.f30405N).I(cVarK);
        com.facebook.react.views.image.c cVar = this.f30408Q;
        com.facebook.react.views.image.c cVar2 = com.facebook.react.views.image.c.NONE;
        if (cVar == cVar2) {
            cVarI.E(EnumC2576n.NEVER);
        }
        d6.b.a aVar3 = p050d6.b.f34297D;
        n.d(cVarI);
        p050d6.b bVarA = aVar3.a(cVarI, this.f30406O, aVarC);
        C4.b bVar2 = this.f30409x;
        n.e(bVar2, "null cannot be cast to non-null type com.facebook.drawee.controller.AbstractDraweeControllerBuilder<*, com.facebook.imagepipeline.request.ImageRequest, com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage>, com.facebook.imagepipeline.image.ImageInfo>");
        bVar2.x();
        bVar2.B(bVarA).y(true).D(getController());
        Object obj = this.f30410y;
        if (obj != null) {
            n.f(bVar2.z(obj), "setCallerContext(...)");
        }
        p344y6.a aVar4 = this.f30393B;
        if (aVar4 != null) {
            p287u5.c cVarK2 = p287u5.c.x(aVar4.f()).J(dVarA).N(resizeOptions).y(true).K(this.f30405N);
            if (this.f30408Q == cVar2) {
                cVarK2.E(EnumC2576n.NEVER);
            }
            n.f(bVar2.C(cVarK2.a()), "setLowResImageRequest(...)");
        }
        g gVar = this.f30402K;
        if (gVar == null || this.f30403L == null) {
            C4.d dVar = this.f30403L;
            if (dVar != null) {
                bVar2.A(dVar);
            } else if (gVar != null) {
                bVar2.A(gVar);
            }
        } else {
            C4.f fVar = new C4.f();
            fVar.b(this.f30402K);
            fVar.b(this.f30403L);
            bVar2.A(fVar);
        }
        if (this.f30402K != null) {
            ((G4.a) getHierarchy()).y(this.f30402K);
        }
        setController(bVar2.a());
        bVar2.x();
    }

    private final void p() {
        this.f30392A = null;
        if (this.f30411z.isEmpty()) {
            List list = this.f30411z;
            p344y6.a.C0619a c0619a = p344y6.a.f45730f;
            Context context = getContext();
            n.f(context, "getContext(...)");
            list.add(c0619a.a(context));
        } else if (l()) {
            y6.b.a aVarA = p344y6.b.a(getWidth(), getHeight(), this.f30411z);
            this.f30392A = aVarA.f45737a;
            this.f30393B = aVarA.f45738b;
            return;
        }
        this.f30392A = (p344y6.a) this.f30411z.get(0);
    }

    private final boolean q(p344y6.a aVar) {
        int i10 = c.f30414b[this.f30408Q.ordinal()];
        if (i10 != 1) {
            return i10 == 2;
        }
        return p244r4.f.k(aVar.f()) || p244r4.f.l(aVar.f());
    }

    private final void r(String str) {
        if (!I5.a.f7553b || Q5.i.a()) {
            return;
        }
        Context context = getContext();
        n.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        p288u6.d.d((ReactContext) context, "ReactImageView: Image source \"" + str + "\" doesn't exist");
    }

    public final p344y6.a getImageSource$ReactAndroid_release() {
        return this.f30392A;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    public final void n() {
        if (this.f30399H) {
            if (!l() || (getWidth() > 0 && getHeight() > 0)) {
                p();
                p344y6.a aVar = this.f30392A;
                if (aVar == null) {
                    return;
                }
                boolean zQ = q(aVar);
                if (!zQ || (getWidth() > 0 && getHeight() > 0)) {
                    if (!m() || (getWidth() > 0 && getHeight() > 0)) {
                        G4.a aVar2 = (G4.a) getHierarchy();
                        aVar2.t(this.f30397F);
                        Drawable drawable = this.f30394C;
                        if (drawable != null) {
                            aVar2.w(drawable, this.f30397F);
                        }
                        Drawable drawable2 = this.f30395D;
                        if (drawable2 != null) {
                            aVar2.w(drawable2, q.f5534g);
                        }
                        G4.d dVarO = aVar2.o();
                        if (dVarO != null) {
                            int i10 = this.f30396E;
                            if (i10 != 0) {
                                dVarO.n(i10);
                            } else {
                                dVarO.p(G4.d.a.BITMAP_ONLY);
                            }
                            aVar2.z(dVarO);
                        }
                        int i11 = this.f30404M;
                        if (i11 < 0) {
                            i11 = aVar.g() ? 0 : 300;
                        }
                        aVar2.v(i11);
                        o(zQ);
                        this.f30399H = false;
                    }
                }
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        n.g(canvas, "canvas");
        C2088a.a(this, canvas);
        try {
            super.onDraw(canvas);
        } catch (RuntimeException e10) {
            if (this.f30402K != null) {
                Context context = getContext();
                n.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                EventDispatcher eventDispatcherC = C2121q0.c((ReactContext) context, getId());
                if (eventDispatcherC != null) {
                    eventDispatcherC.d(com.facebook.react.views.image.b.f30372p.a(C2121q0.f(this), getId(), e10));
                }
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 <= 0 || i11 <= 0) {
            return;
        }
        this.f30399H = this.f30399H || l() || m();
        n();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        C2088a.o(this, Integer.valueOf(i10));
    }

    public final void setBlurRadius(float f10) {
        int iB = ((int) J.f29976a.b(f10)) / 2;
        this.f30401J = iB == 0 ? null : new p273t5.a(2, iB);
        this.f30399H = true;
    }

    public final void setBorderColor(int i10) {
        C2088a.q(this, o.ALL, Integer.valueOf(i10));
    }

    public final void setBorderRadius(float f10) {
        C2088a.r(this, p260s6.d.BORDER_RADIUS, Float.isNaN(f10) ? null : new A(J.f29976a.e(f10), B.POINT));
    }

    public final void setBorderWidth(float f10) {
        C2088a.t(this, o.ALL, Float.valueOf(f10));
    }

    public final void setControllerListener(C4.d dVar) {
        this.f30403L = dVar;
        this.f30399H = true;
        n();
    }

    public final void setDefaultSource(String str) {
        Context context = getContext();
        n.f(context, "getContext(...)");
        Drawable drawableC = p344y6.c.c(context, str);
        if (n.c(this.f30394C, drawableC)) {
            return;
        }
        this.f30394C = drawableC;
        this.f30399H = true;
    }

    public final void setFadeDuration(int i10) {
        this.f30404M = i10;
    }

    public final void setHeaders(ReadableMap readableMap) {
        this.f30406O = readableMap;
    }

    public final void setImageSource$ReactAndroid_release(p344y6.a aVar) {
        this.f30392A = aVar;
    }

    public final void setLoadingIndicatorSource(String str) {
        Context context = getContext();
        n.f(context, "getContext(...)");
        Drawable drawableC = p344y6.c.c(context, str);
        RunnableC0797b runnableC0797b = drawableC != null ? new RunnableC0797b(drawableC, 1000) : null;
        if (n.c(this.f30395D, runnableC0797b)) {
            return;
        }
        this.f30395D = runnableC0797b;
        this.f30399H = true;
    }

    public final void setOverlayColor(int i10) {
        if (this.f30396E != i10) {
            this.f30396E = i10;
            this.f30399H = true;
        }
    }

    public final void setProgressiveRenderingEnabled(boolean z10) {
        this.f30405N = z10;
    }

    public final void setResizeMethod(com.facebook.react.views.image.c cVar) {
        n.g(cVar, "resizeMethod");
        if (this.f30408Q != cVar) {
            this.f30408Q = cVar;
            this.f30399H = true;
        }
    }

    public final void setResizeMultiplier(float f10) {
        if (Math.abs(this.f30407P - f10) > 9.999999747378752E-5d) {
            this.f30407P = f10;
            this.f30399H = true;
        }
    }

    public final void setScaleType(q qVar) {
        n.g(qVar, "scaleType");
        if (this.f30397F != qVar) {
            this.f30397F = qVar;
            this.f30399H = true;
        }
    }

    public final void setShouldNotifyLoadEvents(boolean z10) {
        if (z10 == (this.f30402K != null)) {
            return;
        }
        if (z10) {
            Context context = getContext();
            n.e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            this.f30402K = new d(C2121q0.c((ReactContext) context, getId()), this);
        } else {
            this.f30402K = null;
        }
        this.f30399H = true;
    }

    public final void setSource(ReadableArray readableArray) {
        ArrayList arrayList = new ArrayList();
        if (readableArray == null || readableArray.size() == 0) {
            p344y6.a.C0619a c0619a = p344y6.a.f45730f;
            Context context = getContext();
            n.f(context, "getContext(...)");
            arrayList.add(c0619a.a(context));
        } else {
            if (readableArray.size() == 1) {
                ReadableMap map = readableArray.getMap(0);
                if (map == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                p050d6.a aVarJ = j(map.getString("cache"));
                Context context2 = getContext();
                n.f(context2, "getContext(...)");
                p344y6.a aVar = new p344y6.a(context2, map.getString("uri"), 0.0d, 0.0d, aVarJ, 12, null);
                if (n.c(Uri.EMPTY, aVar.f())) {
                    r(map.getString("uri"));
                    p344y6.a.C0619a c0619a2 = p344y6.a.f45730f;
                    Context context3 = getContext();
                    n.f(context3, "getContext(...)");
                    aVar = c0619a2.a(context3);
                }
                arrayList.add(aVar);
            } else {
                int size = readableArray.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ReadableMap map2 = readableArray.getMap(i10);
                    if (map2 != null) {
                        p050d6.a aVarJ2 = j(map2.getString("cache"));
                        Context context4 = getContext();
                        n.f(context4, "getContext(...)");
                        p344y6.a aVar2 = new p344y6.a(context4, map2.getString("uri"), map2.getDouble(Snapshot.WIDTH), map2.getDouble(Snapshot.HEIGHT), aVarJ2);
                        if (n.c(Uri.EMPTY, aVar2.f())) {
                            r(map2.getString("uri"));
                            p344y6.a.C0619a c0619a3 = p344y6.a.f45730f;
                            Context context5 = getContext();
                            n.f(context5, "getContext(...)");
                            aVar2 = c0619a3.a(context5);
                        }
                        arrayList.add(aVar2);
                    }
                }
            }
        }
        if (n.c(this.f30411z, arrayList)) {
            return;
        }
        this.f30411z.clear();
        this.f30411z.addAll(arrayList);
        this.f30399H = true;
    }

    public final void setTileMode(Shader.TileMode tileMode) {
        n.g(tileMode, "tileMode");
        if (this.f30398G != tileMode) {
            this.f30398G = tileMode;
            this.f30400I = m() ? new b() : null;
            this.f30399H = true;
        }
    }
}
