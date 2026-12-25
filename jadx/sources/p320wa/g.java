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
public final class g implements p320wa.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f45032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference f45033b;

    static final class a extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f45034u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f45035v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f45036w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ String f45038y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, Qa.e eVar) {
            super(2, eVar);
            this.f45038y = str;
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            return g.this.new a(this.f45038y, eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0074, code lost:
        
            if (r8 == r0) goto L22;
         */
        @Override // Sa.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object t(java.lang.Object r8) throws p250ra.f, p250ra.e, java.io.IOException {
            /*
                r7 = this;
                java.lang.Object r0 = Ra.b.e()
                int r1 = r7.f45036w
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L37
                if (r1 == r4) goto L2f
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                Ma.r.b(r8)
                goto L77
            L15:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1d:
                java.lang.Object r1 = r7.f45035v
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object r3 = r7.f45034u
                android.content.ContentResolver r3 = (android.content.ContentResolver) r3
                Ma.r.b(r8)
                Aa.a r8 = (Aa.a) r8
                java.lang.String r8 = r8.m()
                goto L65
            L2f:
                java.lang.Object r1 = r7.f45034u
                android.content.ContentResolver r1 = (android.content.ContentResolver) r1
                Ma.r.b(r8)
                goto L50
            L37:
                Ma.r.b(r8)
                wa.g r8 = p320wa.g.this
                android.content.ContentResolver r8 = p320wa.g.q(r8)
                wa.g r1 = p320wa.g.this
                r7.f45034u = r8
                r7.f45036w = r4
                java.lang.Object r1 = r1.h(r7)
                if (r1 != r0) goto L4d
                goto L76
            L4d:
                r6 = r1
                r1 = r8
                r8 = r6
            L50:
                java.lang.String r8 = (java.lang.String) r8
                wa.g r4 = p320wa.g.this
                r7.f45034u = r1
                r7.f45035v = r8
                r7.f45036w = r3
                java.lang.Object r3 = r4.g(r7)
                if (r3 != r0) goto L61
                goto L76
            L61:
                r6 = r1
                r1 = r8
                r8 = r3
                r3 = r6
            L65:
                java.lang.String r8 = (java.lang.String) r8
                java.lang.String r4 = r7.f45038y
                r5 = 0
                r7.f45034u = r5
                r7.f45035v = r5
                r7.f45036w = r2
                java.lang.Object r8 = p278ta.b.b(r3, r1, r8, r4, r7)
                if (r8 != r0) goto L77
            L76:
                return r0
            L77:
                android.net.Uri r8 = (android.net.Uri) r8
                wa.g r0 = p320wa.g.this
                android.content.ContentResolver r0 = p320wa.g.q(r0)
                wa.g r1 = p320wa.g.this
                android.net.Uri r1 = r1.a()
                p278ta.e.a(r0, r1, r8)
                wa.g r0 = p320wa.g.this
                android.content.ContentResolver r0 = p320wa.g.q(r0)
                p278ta.b.c(r0, r8)
                expo.modules.medialibrary.next.objects.asset.Asset r0 = new expo.modules.medialibrary.next.objects.asset.Asset
                wa.g r1 = p320wa.g.this
                java.lang.ref.WeakReference r1 = p320wa.g.r(r1)
                android.content.Context r1 = p264sa.c.a(r1)
                r0.<init>(r8, r1)
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: wa.g.a.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((a) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class b extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f45039t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f45040u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f45041v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f45043x;

        b(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f45041v = obj;
            this.f45043x |= Integer.MIN_VALUE;
            return g.this.s(null, this);
        }
    }

    static final class c extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f45044t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f45046v;

        c(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f45044t = obj;
            this.f45046v |= Integer.MIN_VALUE;
            return g.this.d(this);
        }
    }

    static final class d extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f45047t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f45049v;

        d(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f45047t = obj;
            this.f45049v |= Integer.MIN_VALUE;
            return g.this.i(this);
        }
    }

    static final class e extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f45050t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f45052v;

        e(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f45050t = obj;
            this.f45052v |= Integer.MIN_VALUE;
            return g.this.h(this);
        }
    }

    static final class f extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f45053t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f45054u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f45056w;

        f(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f45054u = obj;
            this.f45056w |= Integer.MIN_VALUE;
            return g.this.b(this);
        }
    }

    /* JADX INFO: renamed from: wa.g$g, reason: collision with other inner class name */
    static final class C0611g extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f45057t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f45058u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f45060w;

        C0611g(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) throws p250ra.f, p250ra.e {
            this.f45058u = obj;
            this.f45060w |= Integer.MIN_VALUE;
            Object objG = g.this.g(this);
            return objG == Ra.b.e() ? objG : Aa.a.a((String) objG);
        }
    }

    static final class h extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f45061t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f45063v;

        h(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f45061t = obj;
            this.f45063v |= Integer.MIN_VALUE;
            return g.this.k(this);
        }
    }

    static final class i extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f45064t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f45066v;

        i(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f45064t = obj;
            this.f45066v |= Integer.MIN_VALUE;
            return g.this.e(this);
        }
    }

    static final class j extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f45067t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f45068u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f45070w;

        j(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f45068u = obj;
            this.f45070w |= Integer.MIN_VALUE;
            return g.this.l(this);
        }
    }

    public g(Uri uri, Context context) {
        n.g(uri, "contentUri");
        n.g(context, "context");
        this.f45032a = uri;
        this.f45033b = new WeakReference(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(Function1 function1, Qa.e eVar) throws p250ra.f {
        b bVar;
        Function1 function2;
        BitmapFactory.Options options;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i10 = bVar.f45043x;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f45043x = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(eVar);
            }
        } else {
            bVar = new b(eVar);
        }
        Object obj = bVar.f45041v;
        Object objE = Ra.b.e();
        int i11 = bVar.f45043x;
        if (i11 == 0) {
            r.b(obj);
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inJustDecodeBounds = true;
            ContentResolver contentResolverT = t();
            Uri uriA = a();
            bVar.f45039t = function1;
            bVar.f45040u = options2;
            bVar.f45043x = 1;
            Object objI = p278ta.b.i(contentResolverT, uriA, bVar);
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
            options = (BitmapFactory.Options) bVar.f45040u;
            function2 = (Function1) bVar.f45039t;
            r.b(obj);
        }
        BitmapFactory.decodeFile((String) obj, options);
        return function2.c(options);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ContentResolver t() throws p250ra.f {
        ContentResolver contentResolver = p264sa.c.a(this.f45033b).getContentResolver();
        if (contentResolver != null) {
            return contentResolver;
        }
        throw new p250ra.f(null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int u(BitmapFactory.Options options) {
        n.g(options, "it");
        return options.outHeight;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int v(BitmapFactory.Options options) {
        n.g(options, "it");
        return options.outWidth;
    }

    @Override // p320wa.a
    public Uri a() {
        return this.f45032a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p320wa.a
    public Object b(Qa.e eVar) throws p250ra.f, p250ra.e {
        f fVar;
        int iIntValue;
        if (eVar instanceof f) {
            fVar = (f) eVar;
            int i10 = fVar.f45056w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f45056w = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(eVar);
            }
        } else {
            fVar = new f(eVar);
        }
        Object objG = fVar.f45054u;
        Object objE = Ra.b.e();
        int i11 = fVar.f45056w;
        if (i11 == 0) {
            r.b(objG);
            ContentResolver contentResolverT = t();
            Uri uriA = a();
            fVar.f45056w = 1;
            objG = p278ta.b.g(contentResolverT, uriA, fVar);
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
            iIntValue = fVar.f45053t;
            r.b(objG);
        }
        if (objG == MediaType.IMAGE || iIntValue > 0) {
            return Sa.b.c(iIntValue);
        }
        Function1 function1 = new Function1() { // from class: wa.e
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return Integer.valueOf(g.u((BitmapFactory.Options) obj));
            }
        };
        fVar.f45056w = 3;
        Object objS = s(function1, fVar);
        return objS == objE ? objE : objS;
        Integer num = (Integer) objG;
        if (num == null) {
            throw new p250ra.e("Height", null, 2, null);
        }
        iIntValue = num.intValue();
        fVar.f45053t = iIntValue;
        fVar.f45056w = 2;
        objG = m(fVar);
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
        c cVar;
        if (eVar instanceof c) {
            cVar = (c) eVar;
            int i10 = cVar.f45046v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f45046v = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(eVar);
            }
        } else {
            cVar = new c(eVar);
        }
        Object objK = cVar.f45044t;
        Object objE = Ra.b.e();
        int i11 = cVar.f45046v;
        if (i11 == 0) {
            r.b(objK);
            ContentResolver contentResolverT = t();
            Uri uriA = a();
            cVar.f45046v = 1;
            objK = p278ta.b.k(contentResolverT, uriA, cVar);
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
        i iVar;
        if (eVar instanceof i) {
            iVar = (i) eVar;
            int i10 = iVar.f45066v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f45066v = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(eVar);
            }
        } else {
            iVar = new i(eVar);
        }
        Object objI = iVar.f45064t;
        Object objE = Ra.b.e();
        int i11 = iVar.f45066v;
        if (i11 == 0) {
            r.b(objI);
            ContentResolver contentResolverT = t();
            Uri uriA = a();
            iVar.f45066v = 1;
            objI = p278ta.b.i(contentResolverT, uriA, iVar);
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
        t().delete(a(), null, null);
        return D.f10906a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p320wa.a
    public Object g(Qa.e eVar) throws p250ra.f, p250ra.e {
        C0611g c0611g;
        Aa.a.C0004a c0004a;
        if (eVar instanceof C0611g) {
            c0611g = (C0611g) eVar;
            int i10 = c0611g.f45060w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0611g.f45060w = i10 - Integer.MIN_VALUE;
            } else {
                c0611g = new C0611g(eVar);
            }
        } else {
            c0611g = new C0611g(eVar);
        }
        Object obj = c0611g.f45058u;
        Object objE = Ra.b.e();
        int i11 = c0611g.f45060w;
        if (i11 == 0) {
            r.b(obj);
            String type = t().getType(a());
            if (type != null) {
                return Aa.a.b(type);
            }
            Aa.a.C0004a c0004a2 = Aa.a.f473b;
            c0611g.f45057t = c0004a2;
            c0611g.f45060w = 1;
            Object objE2 = e(c0611g);
            if (objE2 == objE) {
                return objE;
            }
            c0004a = c0004a2;
            obj = objE2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0004a = (Aa.a.C0004a) c0611g.f45057t;
            r.b(obj);
        }
        return c0004a.a((Uri) obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p320wa.a
    public Object h(Qa.e eVar) throws p250ra.f, p250ra.e {
        e eVar2;
        if (eVar instanceof e) {
            eVar2 = (e) eVar;
            int i10 = eVar2.f45052v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar2.f45052v = i10 - Integer.MIN_VALUE;
            } else {
                eVar2 = new e(eVar);
            }
        } else {
            eVar2 = new e(eVar);
        }
        Object objE = eVar2.f45050t;
        Object objE2 = Ra.b.e();
        int i11 = eVar2.f45052v;
        if (i11 == 0) {
            r.b(objE);
            ContentResolver contentResolverT = t();
            Uri uriA = a();
            eVar2.f45052v = 1;
            objE = p278ta.b.e(contentResolverT, uriA, eVar2);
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
            boolean r0 = r7 instanceof wa.g.d
            if (r0 == 0) goto L13
            r0 = r7
            wa.g$d r0 = (wa.g.d) r0
            int r1 = r0.f45049v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f45049v = r1
            goto L18
        L13:
            wa.g$d r0 = new wa.g$d
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f45047t
            java.lang.Object r1 = Ra.b.e()
            int r2 = r0.f45049v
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
            r0.f45049v = r5
            java.lang.Object r7 = r6.g(r0)
            if (r7 != r1) goto L4b
            goto L63
        L4b:
            java.lang.String r7 = (java.lang.String) r7
            boolean r7 = Aa.a.i(r7)
            if (r7 == 0) goto L77
            android.content.ContentResolver r7 = r6.t()
            android.net.Uri r2 = r6.a()
            r0.f45049v = r4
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
        throw new UnsupportedOperationException("Method not decompiled: p320wa.g.i(Qa.e):java.lang.Object");
    }

    @Override // p320wa.a
    public Object j(String str, Qa.e eVar) {
        p278ta.b.m(t(), a(), str);
        return D.f10906a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p320wa.a
    public Object k(Qa.e eVar) throws p250ra.f {
        h hVar;
        if (eVar instanceof h) {
            hVar = (h) eVar;
            int i10 = hVar.f45063v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f45063v = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(eVar);
            }
        } else {
            hVar = new h(eVar);
        }
        Object objH = hVar.f45061t;
        Object objE = Ra.b.e();
        int i11 = hVar.f45063v;
        if (i11 == 0) {
            r.b(objH);
            ContentResolver contentResolverT = t();
            Uri uriA = a();
            hVar.f45063v = 1;
            objH = p278ta.b.h(contentResolverT, uriA, hVar);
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
        j jVar;
        int iIntValue;
        if (eVar instanceof j) {
            jVar = (j) eVar;
            int i10 = jVar.f45070w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f45070w = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(eVar);
            }
        } else {
            jVar = new j(eVar);
        }
        Object objJ = jVar.f45068u;
        Object objE = Ra.b.e();
        int i11 = jVar.f45070w;
        if (i11 == 0) {
            r.b(objJ);
            ContentResolver contentResolverT = t();
            Uri uriA = a();
            jVar.f45070w = 1;
            objJ = p278ta.b.j(contentResolverT, uriA, jVar);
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
            iIntValue = jVar.f45067t;
            r.b(objJ);
        }
        if (objJ == MediaType.IMAGE || iIntValue > 0) {
            return Sa.b.c(iIntValue);
        }
        Function1 function1 = new Function1() { // from class: wa.f
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return Integer.valueOf(g.v((BitmapFactory.Options) obj));
            }
        };
        jVar.f45070w = 3;
        Object objS = s(function1, jVar);
        return objS == objE ? objE : objS;
        Integer num = (Integer) objJ;
        if (num == null) {
            throw new p250ra.e("Width", null, 2, null);
        }
        iIntValue = num.intValue();
        jVar.f45067t = iIntValue;
        jVar.f45070w = 2;
        objJ = m(jVar);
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
