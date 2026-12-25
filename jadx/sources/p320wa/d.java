package p320wa;

import Ma.D;
import Ma.r;
import Sa.m;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
import expo.modules.medialibrary.next.objects.wrappers.MediaType;
import java.io.File;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p336xc.AbstractC3145i;
import p336xc.C3134c0;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements p320wa.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f44990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Uri f44991b;

    static final class a extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f44992u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ String f44994w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Qa.e eVar) {
            super(2, eVar);
            this.f44994w = str;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return d.this.new a(this.f44994w, eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0069, code lost:
        
            if (r6 == r0) goto L17;
         */
        @Override // Sa.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object t(java.lang.Object r6) throws java.lang.Throwable {
            /*
                r5 = this;
                java.lang.Object r0 = Ra.b.e()
                int r1 = r5.f44992u
                r2 = 1
                r3 = 2
                r4 = 0
                if (r1 == 0) goto L1f
                if (r1 == r2) goto L1b
                if (r1 != r3) goto L13
                Ma.r.b(r6)
                goto L6c
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1b:
                Ma.r.b(r6)
                goto L37
            L1f:
                Ma.r.b(r6)
                wa.d r6 = p320wa.d.this
                android.content.ContentResolver r6 = p320wa.d.q(r6)
                wa.d r1 = p320wa.d.this
                android.net.Uri r1 = r1.a()
                r5.f44992u = r2
                java.lang.Object r6 = p278ta.b.i(r6, r1, r5)
                if (r6 != r0) goto L37
                goto L6b
            L37:
                java.lang.String r6 = (java.lang.String) r6
                if (r6 == 0) goto L8e
                java.io.File r1 = new java.io.File
                r1.<init>(r6)
                java.io.File r6 = new java.io.File
                java.lang.String r2 = r5.f44994w
                java.lang.String r2 = Aa.b.e(r2)
                r6.<init>(r2)
                java.io.File r6 = p264sa.b.b(r1, r6)
                la.p r1 = p166la.p.f38880a
                wa.d r2 = p320wa.d.this
                java.lang.ref.WeakReference r2 = p320wa.d.r(r2)
                android.content.Context r2 = p264sa.c.a(r2)
                java.lang.String r6 = r6.getPath()
                java.lang.String[] r6 = new java.lang.String[]{r6}
                r5.f44992u = r3
                java.lang.Object r6 = r1.o(r2, r6, r4, r5)
                if (r6 != r0) goto L6c
            L6b:
                return r0
            L6c:
                kotlin.Pair r6 = (kotlin.Pair) r6
                java.lang.Object r6 = r6.getSecond()
                android.net.Uri r6 = (android.net.Uri) r6
                if (r6 == 0) goto L86
                expo.modules.medialibrary.next.objects.asset.Asset r0 = new expo.modules.medialibrary.next.objects.asset.Asset
                wa.d r1 = p320wa.d.this
                java.lang.ref.WeakReference r1 = p320wa.d.r(r1)
                android.content.Context r1 = p264sa.c.a(r1)
                r0.<init>(r6, r1)
                return r0
            L86:
                ra.d r6 = new ra.d
                java.lang.String r0 = "Could not create a new asset while copying the old one"
                r6.<init>(r0, r4, r3, r4)
                throw r6
            L8e:
                ra.e r6 = new ra.e
                java.lang.String r0 = "Asset path"
                r6.<init>(r0, r4, r3, r4)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: wa.d.a.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((a) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class b extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f44995u;

        b(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return d.this.new b(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) throws p250ra.f, p250ra.e, p166la.f {
            Object objE = Ra.b.e();
            int i10 = this.f44995u;
            if (i10 == 0) {
                r.b(obj);
                ContentResolver contentResolverU = d.this.u();
                Uri uriA = d.this.a();
                this.f44995u = 1;
                obj = p278ta.b.i(contentResolverU, uriA, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            String str = (String) obj;
            if (str == null) {
                throw new p250ra.e("Uri", null, 2, null);
            }
            if (!new File(str).delete()) {
                throw new p166la.f("Could not delete file.");
            }
            d.this.u().delete(d.this.a(), null, null);
            return D.f10906a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((b) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class c extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f44997t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f44998u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f44999v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f45001x;

        c(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f44999v = obj;
            this.f45001x |= Integer.MIN_VALUE;
            return d.this.t(null, this);
        }
    }

    /* JADX INFO: renamed from: wa.d$d, reason: collision with other inner class name */
    static final class C0610d extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f45002t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f45004v;

        C0610d(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f45002t = obj;
            this.f45004v |= Integer.MIN_VALUE;
            return d.this.d(this);
        }
    }

    static final class e extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f45005t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f45007v;

        e(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f45005t = obj;
            this.f45007v |= Integer.MIN_VALUE;
            return d.this.i(this);
        }
    }

    static final class f extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f45008t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f45010v;

        f(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f45008t = obj;
            this.f45010v |= Integer.MIN_VALUE;
            return d.this.h(this);
        }
    }

    static final class g extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f45011t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f45012u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f45014w;

        g(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f45012u = obj;
            this.f45014w |= Integer.MIN_VALUE;
            return d.this.b(this);
        }
    }

    static final class h extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f45015t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f45016u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f45018w;

        h(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) throws p250ra.f, p250ra.e {
            this.f45016u = obj;
            this.f45018w |= Integer.MIN_VALUE;
            Object objG = d.this.g(this);
            return objG == Ra.b.e() ? objG : Aa.a.a((String) objG);
        }
    }

    static final class i extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f45019t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f45021v;

        i(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f45019t = obj;
            this.f45021v |= Integer.MIN_VALUE;
            return d.this.k(this);
        }
    }

    static final class j extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f45022t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f45024v;

        j(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f45022t = obj;
            this.f45024v |= Integer.MIN_VALUE;
            return d.this.e(this);
        }
    }

    static final class k extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f45025t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f45026u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f45028w;

        k(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f45026u = obj;
            this.f45028w |= Integer.MIN_VALUE;
            return d.this.l(this);
        }
    }

    static final class l extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f45029u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ String f45031w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(String str, Qa.e eVar) {
            super(2, eVar);
            this.f45031w = str;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return d.this.new l(this.f45031w, eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0072, code lost:
        
            if (r7 == r0) goto L17;
         */
        @Override // Sa.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object t(java.lang.Object r7) throws java.lang.Throwable {
            /*
                r6 = this;
                java.lang.Object r0 = Ra.b.e()
                int r1 = r6.f45029u
                r2 = 1
                r3 = 2
                r4 = 0
                if (r1 == 0) goto L1f
                if (r1 == r2) goto L1b
                if (r1 != r3) goto L13
                Ma.r.b(r7)
                goto L75
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1b:
                Ma.r.b(r7)
                goto L37
            L1f:
                Ma.r.b(r7)
                wa.d r7 = p320wa.d.this
                android.content.ContentResolver r7 = p320wa.d.q(r7)
                wa.d r1 = p320wa.d.this
                android.net.Uri r1 = r1.a()
                r6.f45029u = r2
                java.lang.Object r7 = p278ta.b.i(r7, r1, r6)
                if (r7 != r0) goto L37
                goto L74
            L37:
                java.lang.String r7 = (java.lang.String) r7
                if (r7 == 0) goto L8f
                java.io.File r1 = new java.io.File
                r1.<init>(r7)
                java.io.File r2 = new java.io.File
                java.lang.String r5 = r6.f45031w
                java.lang.String r5 = Aa.b.e(r5)
                r2.<init>(r5)
                java.io.File r1 = p264sa.b.c(r1, r2)
                wa.d r2 = p320wa.d.this
                android.content.ContentResolver r2 = p320wa.d.q(r2)
                p278ta.b.a(r2, r7)
                la.p r7 = p166la.p.f38880a
                wa.d r2 = p320wa.d.this
                java.lang.ref.WeakReference r2 = p320wa.d.r(r2)
                android.content.Context r2 = p264sa.c.a(r2)
                java.lang.String r1 = r1.getPath()
                java.lang.String[] r1 = new java.lang.String[]{r1}
                r6.f45029u = r3
                java.lang.Object r7 = r7.o(r2, r1, r4, r6)
                if (r7 != r0) goto L75
            L74:
                return r0
            L75:
                kotlin.Pair r7 = (kotlin.Pair) r7
                java.lang.Object r7 = r7.getSecond()
                android.net.Uri r7 = (android.net.Uri) r7
                wa.d r0 = p320wa.d.this
                if (r7 == 0) goto L87
                p320wa.d.s(r0, r7)
                Ma.D r7 = Ma.D.f10906a
                return r7
            L87:
                ra.d r7 = new ra.d
                java.lang.String r0 = "Could not create a new asset while moving the old one"
                r7.<init>(r0, r4, r3, r4)
                throw r7
            L8f:
                ra.e r7 = new ra.e
                java.lang.String r0 = "Asset path"
                r7.<init>(r0, r4, r3, r4)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: wa.d.l.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((l) m(n10, eVar)).t(D.f10906a);
        }
    }

    public d(Uri uri, Context context) {
        n.g(uri, "contentUri");
        n.g(context, "context");
        this.f44990a = new WeakReference(context);
        this.f44991b = uri;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(Function1 function1, Qa.e eVar) throws p250ra.f {
        c cVar;
        Function1 function2;
        BitmapFactory.Options options;
        if (eVar instanceof c) {
            cVar = (c) eVar;
            int i10 = cVar.f45001x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f45001x = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(eVar);
            }
        } else {
            cVar = new c(eVar);
        }
        Object obj = cVar.f44999v;
        Object objE = Ra.b.e();
        int i11 = cVar.f45001x;
        if (i11 == 0) {
            r.b(obj);
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inJustDecodeBounds = true;
            ContentResolver contentResolverU = u();
            Uri uriA = a();
            cVar.f44997t = function1;
            cVar.f44998u = options2;
            cVar.f45001x = 1;
            Object objI = p278ta.b.i(contentResolverU, uriA, cVar);
            if (objI == objE) {
                return objE;
            }
            function2 = function1;
            options = options2;
            obj = objI;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            options = (BitmapFactory.Options) cVar.f44998u;
            function2 = (Function1) cVar.f44997t;
            r.b(obj);
        }
        BitmapFactory.decodeFile((String) obj, options);
        return function2.c(options);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ContentResolver u() throws p250ra.f {
        ContentResolver contentResolver = p264sa.c.a(this.f44990a).getContentResolver();
        if (contentResolver != null) {
            return contentResolver;
        }
        throw new p250ra.f(null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int v(BitmapFactory.Options options) {
        n.g(options, "it");
        return options.outHeight;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int w(BitmapFactory.Options options) {
        n.g(options, "it");
        return options.outWidth;
    }

    @Override // p320wa.a
    public Uri a() {
        return this.f44991b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p320wa.a
    public Object b(Qa.e eVar) throws p250ra.f, p250ra.e {
        g gVar;
        int iIntValue;
        if (eVar instanceof g) {
            gVar = (g) eVar;
            int i10 = gVar.f45014w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f45014w = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(eVar);
            }
        } else {
            gVar = new g(eVar);
        }
        Object objG = gVar.f45012u;
        Object objE = Ra.b.e();
        int i11 = gVar.f45014w;
        if (i11 == 0) {
            r.b(objG);
            ContentResolver contentResolverU = u();
            Uri uriA = a();
            gVar.f45014w = 1;
            objG = p278ta.b.g(contentResolverU, uriA, gVar);
            if (objG != objE) {
            }
        }
        if (i11 == 1) {
            r.b(objG);
        } else {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(objG);
                return objG;
            }
            iIntValue = gVar.f45011t;
            r.b(objG);
        }
        if (objG == MediaType.IMAGE || iIntValue > 0) {
            return Sa.b.c(iIntValue);
        }
        Function1 function1 = new Function1() { // from class: wa.c
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return Integer.valueOf(d.v((BitmapFactory.Options) obj));
            }
        };
        gVar.f45014w = 3;
        Object objT = t(function1, gVar);
        return objT == objE ? objE : objT;
        Integer num = (Integer) objG;
        if (num == null) {
            throw new p250ra.e("Height", null, 2, null);
        }
        iIntValue = num.intValue();
        gVar.f45011t = iIntValue;
        gVar.f45014w = 2;
        objG = m(gVar);
        if (objG != objE) {
            if (objG == MediaType.IMAGE) {
            }
            return Sa.b.c(iIntValue);
        }
    }

    @Override // p320wa.a
    public Object c(String str, Qa.e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new a(str, null), eVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p320wa.a
    public Object d(Qa.e eVar) throws p250ra.f {
        C0610d c0610d;
        if (eVar instanceof C0610d) {
            c0610d = (C0610d) eVar;
            int i10 = c0610d.f45004v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0610d.f45004v = i10 - Integer.MIN_VALUE;
            } else {
                c0610d = new C0610d(eVar);
            }
        } else {
            c0610d = new C0610d(eVar);
        }
        Object objK = c0610d.f45002t;
        Object objE = Ra.b.e();
        int i11 = c0610d.f45004v;
        if (i11 == 0) {
            r.b(objK);
            ContentResolver contentResolverU = u();
            Uri uriA = a();
            c0610d.f45004v = 1;
            objK = p278ta.b.k(contentResolverU, uriA, c0610d);
            if (objK == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objK);
        }
        Long l10 = (Long) objK;
        if (l10 != null && l10.longValue() == 0) {
            return null;
        }
        return objK;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p320wa.a
    public Object e(Qa.e eVar) throws p250ra.f, p250ra.e {
        j jVar;
        if (eVar instanceof j) {
            jVar = (j) eVar;
            int i10 = jVar.f45024v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f45024v = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(eVar);
            }
        } else {
            jVar = new j(eVar);
        }
        Object objI = jVar.f45022t;
        Object objE = Ra.b.e();
        int i11 = jVar.f45024v;
        if (i11 == 0) {
            r.b(objI);
            ContentResolver contentResolverU = u();
            Uri uriA = a();
            jVar.f45024v = 1;
            objI = p278ta.b.i(contentResolverU, uriA, jVar);
            if (objI == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objI);
        }
        String str = (String) objI;
        if (str != null) {
            return Uri.fromFile(new File(str));
        }
        throw new p250ra.e("Uri", null, 2, null);
    }

    @Override // p320wa.a
    public Object f(Qa.e eVar) {
        Object objF = AbstractC3145i.f(C3134c0.b(), new b(null), eVar);
        return objF == Ra.b.e() ? objF : D.f10906a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p320wa.a
    public Object g(Qa.e eVar) throws p250ra.f, p250ra.e {
        h hVar;
        Aa.a.C0004a c0004a;
        if (eVar instanceof h) {
            hVar = (h) eVar;
            int i10 = hVar.f45018w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f45018w = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(eVar);
            }
        } else {
            hVar = new h(eVar);
        }
        Object obj = hVar.f45016u;
        Object objE = Ra.b.e();
        int i11 = hVar.f45018w;
        if (i11 == 0) {
            r.b(obj);
            String type = u().getType(a());
            if (type != null) {
                return Aa.a.b(type);
            }
            Aa.a.C0004a c0004a2 = Aa.a.f473b;
            hVar.f45015t = c0004a2;
            hVar.f45018w = 1;
            Object objE2 = e(hVar);
            if (objE2 == objE) {
                return objE;
            }
            c0004a = c0004a2;
            obj = objE2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0004a = (Aa.a.C0004a) hVar.f45015t;
            r.b(obj);
        }
        return c0004a.a((Uri) obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p320wa.a
    public Object h(Qa.e eVar) throws p250ra.f, p250ra.e {
        f fVar;
        if (eVar instanceof f) {
            fVar = (f) eVar;
            int i10 = fVar.f45010v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f45010v = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(eVar);
            }
        } else {
            fVar = new f(eVar);
        }
        Object objE = fVar.f45008t;
        Object objE2 = Ra.b.e();
        int i11 = fVar.f45010v;
        if (i11 == 0) {
            r.b(objE);
            ContentResolver contentResolverU = u();
            Uri uriA = a();
            fVar.f45010v = 1;
            objE = p278ta.b.e(contentResolverU, uriA, fVar);
            if (objE == objE2) {
                return objE2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objE);
        }
        String str = (String) objE;
        if (str != null) {
            return str;
        }
        throw new p250ra.e("Filename", null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
    
        if (r7 == r1) goto L23;
     */
    @Override // p320wa.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object i(Qa.e r7) throws p250ra.f, p250ra.e {
        /*
            r6 = this;
            boolean r0 = r7 instanceof wa.d.e
            if (r0 == 0) goto L13
            r0 = r7
            wa.d$e r0 = (wa.d.e) r0
            int r1 = r0.f45007v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f45007v = r1
            goto L18
        L13:
            wa.d$e r0 = new wa.d$e
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f45005t
            java.lang.Object r1 = Ra.b.e()
            int r2 = r0.f45007v
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2d
            Ma.r.b(r7)
            goto L64
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L35:
            Ma.r.b(r7)
            Aa.a r7 = (Aa.a) r7
            java.lang.String r7 = r7.m()
            goto L4b
        L3f:
            Ma.r.b(r7)
            r0.f45007v = r5
            java.lang.Object r7 = r6.g(r0)
            if (r7 != r1) goto L4b
            goto L63
        L4b:
            java.lang.String r7 = (java.lang.String) r7
            boolean r7 = Aa.a.i(r7)
            if (r7 == 0) goto L77
            android.content.ContentResolver r7 = r6.u()
            android.net.Uri r2 = r6.a()
            r0.f45007v = r4
            java.lang.Object r7 = p278ta.b.f(r7, r2, r0)
            if (r7 != r1) goto L64
        L63:
            return r1
        L64:
            r0 = r7
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 != 0) goto L6a
            goto L74
        L6a:
            long r0 = r0.longValue()
            r4 = 0
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 == 0) goto L75
        L74:
            r3 = r7
        L75:
            java.lang.Long r3 = (java.lang.Long) r3
        L77:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p320wa.d.i(Qa.e):java.lang.Object");
    }

    @Override // p320wa.a
    public Object j(String str, Qa.e eVar) {
        Object objF = AbstractC3145i.f(C3134c0.b(), new l(str, null), eVar);
        return objF == Ra.b.e() ? objF : D.f10906a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p320wa.a
    public Object k(Qa.e eVar) throws p250ra.f {
        i iVar;
        if (eVar instanceof i) {
            iVar = (i) eVar;
            int i10 = iVar.f45021v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f45021v = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(eVar);
            }
        } else {
            iVar = new i(eVar);
        }
        Object objH = iVar.f45019t;
        Object objE = Ra.b.e();
        int i11 = iVar.f45021v;
        if (i11 == 0) {
            r.b(objH);
            ContentResolver contentResolverU = u();
            Uri uriA = a();
            iVar.f45021v = 1;
            objH = p278ta.b.h(contentResolverU, uriA, iVar);
            if (objH == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objH);
        }
        Long l10 = (Long) objH;
        if (l10 != null && l10.longValue() == 0) {
            return null;
        }
        return objH;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p320wa.a
    public Object l(Qa.e eVar) throws p250ra.f, p250ra.e {
        k kVar;
        int iIntValue;
        if (eVar instanceof k) {
            kVar = (k) eVar;
            int i10 = kVar.f45028w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f45028w = i10 - Integer.MIN_VALUE;
            } else {
                kVar = new k(eVar);
            }
        } else {
            kVar = new k(eVar);
        }
        Object objJ = kVar.f45026u;
        Object objE = Ra.b.e();
        int i11 = kVar.f45028w;
        if (i11 == 0) {
            r.b(objJ);
            ContentResolver contentResolverU = u();
            Uri uriA = a();
            kVar.f45028w = 1;
            objJ = p278ta.b.j(contentResolverU, uriA, kVar);
            if (objJ != objE) {
            }
        }
        if (i11 == 1) {
            r.b(objJ);
        } else {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(objJ);
                return objJ;
            }
            iIntValue = kVar.f45025t;
            r.b(objJ);
        }
        if (objJ == MediaType.IMAGE || iIntValue > 0) {
            return Sa.b.c(iIntValue);
        }
        Function1 function1 = new Function1() { // from class: wa.b
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return Integer.valueOf(d.w((BitmapFactory.Options) obj));
            }
        };
        kVar.f45028w = 3;
        Object objT = t(function1, kVar);
        return objT == objE ? objE : objT;
        Integer num = (Integer) objJ;
        if (num == null) {
            throw new p250ra.e("Width", null, 2, null);
        }
        iIntValue = num.intValue();
        kVar.f45025t = iIntValue;
        kVar.f45028w = 2;
        objJ = m(kVar);
        if (objJ != objE) {
            if (objJ == MediaType.IMAGE) {
            }
            return Sa.b.c(iIntValue);
        }
    }

    @Override // p320wa.a
    public Object m(Qa.e eVar) {
        return MediaType.INSTANCE.a(a());
    }
}
