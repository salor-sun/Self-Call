package expo.modules.medialibrary.next.objects.album;

import Ma.D;
import Ma.r;
import Na.AbstractC1199u;
import Sa.m;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.kotlin.sharedobjects.SharedObject;
import expo.modules.medialibrary.next.objects.asset.Asset;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p250ra.f;
import p308vc.q;
import p336xc.AbstractC3139f;
import p336xc.AbstractC3149k;
import p336xc.N;
import p336xc.O;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u000e\u0010\rJ\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0086@¢\u0006\u0004\b\u0011\u0010\rJ\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000fH\u0086@¢\u0006\u0004\b\u0013\u0010\rJ\u0018\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\"\u0010\u001f\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u00040\u00040\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lexpo/modules/medialibrary/next/objects/album/Album;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "", "id", "Landroid/content/Context;", "context", "<init>", "(Ljava/lang/String;Landroid/content/Context;)V", "filePath", "LAa/b;", "U", "(Ljava/lang/String;)Ljava/lang/String;", "p0", "(LQa/e;)Ljava/lang/Object;", "o0", "", "Lexpo/modules/medialibrary/next/objects/asset/Asset;", "Y", "LMa/D;", "W", "asset", "T", "(Lexpo/modules/medialibrary/next/objects/asset/Asset;LQa/e;)Ljava/lang/Object;", "s", "Ljava/lang/String;", "b0", "()Ljava/lang/String;", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "t", "Ljava/lang/ref/WeakReference;", "contextRef", "Landroid/content/ContentResolver;", "a0", "()Landroid/content/ContentResolver;", "contentResolver", "expo-media-library_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class Album extends SharedObject {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final String id;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final WeakReference contextRef;

    static final class a extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f35070t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f35071u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f35073w;

        a(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f35071u = obj;
            this.f35073w |= Integer.MIN_VALUE;
            return Album.this.T(null, this);
        }
    }

    static final class b extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f35074u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f35075v;

        static final class a extends m implements Function2 {

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f35077u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ Asset f35078v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Asset asset, Qa.e eVar) {
                super(2, eVar);
                this.f35078v = asset;
            }

            @Override // Sa.a
            public final Qa.e m(Object obj, Qa.e eVar) {
                return new a(this.f35078v, eVar);
            }

            @Override // Sa.a
            public final Object t(Object obj) {
                Object objE = Ra.b.e();
                int i10 = this.f35077u;
                if (i10 == 0) {
                    r.b(obj);
                    Asset asset = this.f35078v;
                    this.f35077u = 1;
                    if (asset.Y(this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                return D.f10906a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
            public final Object w(N n10, Qa.e eVar) {
                return ((a) m(n10, eVar)).t(D.f10906a);
            }
        }

        b(Qa.e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final Qa.e m(Object obj, Qa.e eVar) {
            b bVar = Album.this.new b(eVar);
            bVar.f35075v = obj;
            return bVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws f {
            N n10;
            Object objE = Ra.b.e();
            int i10 = this.f35074u;
            if (i10 == 0) {
                r.b(obj);
                n10 = (N) this.f35075v;
                Album album = Album.this;
                this.f35075v = n10;
                this.f35074u = 1;
                obj = album.Y(this);
                if (obj != objE) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            n10 = (N) this.f35075v;
            r.b(obj);
            N n11 = n10;
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(AbstractC1199u.w(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC3149k.b(n11, null, null, new a((Asset) it.next(), null), 3, null));
            }
            this.f35075v = null;
            this.f35074u = 2;
            Object objA = AbstractC3139f.a(arrayList, this);
            return objA == objE ? objE : objA;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, Qa.e eVar) {
            return ((b) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class c extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f35079t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f35081v;

        c(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f35079t = obj;
            this.f35081v |= Integer.MIN_VALUE;
            return Album.this.Y(this);
        }
    }

    static final class d extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f35082t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f35084v;

        d(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) throws p250ra.c, f {
            this.f35082t = obj;
            this.f35084v |= Integer.MIN_VALUE;
            Object objO0 = Album.this.o0(this);
            return objO0 == Ra.b.e() ? objO0 : Aa.b.a((String) objO0);
        }
    }

    static final class e extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f35085t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f35087v;

        e(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f35085t = obj;
            this.f35087v |= Integer.MIN_VALUE;
            return Album.this.p0(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Album(String str, Context context) {
        super(null, 1, null);
        n.g(str, "id");
        n.g(context, "context");
        this.id = str;
        this.contextRef = new WeakReference(context);
    }

    private final String U(String filePath) throws p250ra.c {
        String parent = new File(filePath).getParent();
        if (parent == null) {
            throw new p250ra.c("Could get a relative path for the album", null, 2, null);
        }
        String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
        n.d(absolutePath);
        return Aa.b.b(q.h1(q.z0(parent, absolutePath), '/') + "/");
    }

    private final ContentResolver a0() throws f {
        ContentResolver contentResolver = p264sa.c.a(this.contextRef).getContentResolver();
        if (contentResolver != null) {
            return contentResolver;
        }
        throw new f(null, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
    
        if (r6.Q0((java.lang.String) r7, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object T(expo.modules.medialibrary.next.objects.asset.Asset r6, Qa.e r7) throws p250ra.c, p250ra.f {
        /*
            r5 = this;
            boolean r0 = r7 instanceof expo.modules.medialibrary.next.objects.album.Album.a
            if (r0 == 0) goto L13
            r0 = r7
            expo.modules.medialibrary.next.objects.album.Album$a r0 = (expo.modules.medialibrary.next.objects.album.Album.a) r0
            int r1 = r0.f35073w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35073w = r1
            goto L18
        L13:
            expo.modules.medialibrary.next.objects.album.Album$a r0 = new expo.modules.medialibrary.next.objects.album.Album$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f35071u
            java.lang.Object r1 = Ra.b.e()
            int r2 = r0.f35073w
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L42
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            Ma.r.b(r7)
            goto L5e
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.f35070t
            expo.modules.medialibrary.next.objects.asset.Asset r6 = (expo.modules.medialibrary.next.objects.asset.Asset) r6
            Ma.r.b(r7)
            Aa.b r7 = (Aa.b) r7
            java.lang.String r7 = r7.g()
            goto L50
        L42:
            Ma.r.b(r7)
            r0.f35070t = r6
            r0.f35073w = r4
            java.lang.Object r7 = r5.o0(r0)
            if (r7 != r1) goto L50
            goto L5d
        L50:
            java.lang.String r7 = (java.lang.String) r7
            r2 = 0
            r0.f35070t = r2
            r0.f35073w = r3
            java.lang.Object r6 = r6.Q0(r7, r0)
            if (r6 != r1) goto L5e
        L5d:
            return r1
        L5e:
            Ma.D r6 = Ma.D.f10906a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.medialibrary.next.objects.album.Album.T(expo.modules.medialibrary.next.objects.asset.Asset, Qa.e):java.lang.Object");
    }

    public final Object W(Qa.e eVar) {
        return O.e(new b(null), eVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object Y(Qa.e eVar) throws f {
        c cVar;
        if (eVar instanceof c) {
            cVar = (c) eVar;
            int i10 = cVar.f35081v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f35081v = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(eVar);
            }
        } else {
            cVar = new c(eVar);
        }
        Object objB = cVar.f35079t;
        Object objE = Ra.b.e();
        int i11 = cVar.f35081v;
        if (i11 == 0) {
            r.b(objB);
            ContentResolver contentResolverA0 = a0();
            String str = this.id;
            cVar.f35081v = 1;
            objB = p278ta.a.b(contentResolverA0, str, cVar);
            if (objB == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objB);
        }
        Iterable iterable = (Iterable) objB;
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(new Asset((Uri) it.next(), p264sa.c.a(this.contextRef)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b0, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
    
        if (r9 == r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008a, code lost:
    
        if (r9 == r1) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o0(Qa.e r9) throws p250ra.c, p250ra.f {
        /*
            r8 = this;
            boolean r0 = r9 instanceof expo.modules.medialibrary.next.objects.album.Album.d
            if (r0 == 0) goto L13
            r0 = r9
            expo.modules.medialibrary.next.objects.album.Album$d r0 = (expo.modules.medialibrary.next.objects.album.Album.d) r0
            int r1 = r0.f35084v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f35084v = r1
            goto L18
        L13:
            expo.modules.medialibrary.next.objects.album.Album$d r0 = new expo.modules.medialibrary.next.objects.album.Album$d
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f35082t
            java.lang.Object r1 = Ra.b.e()
            int r2 = r0.f35084v
            java.lang.String r3 = " does not exist in MediaStore"
            java.lang.String r4 = "Album with ID="
            r5 = 1
            r6 = 2
            r7 = 0
            if (r2 == 0) goto L47
            if (r2 == r5) goto L39
            if (r2 != r6) goto L31
            Ma.r.b(r9)
            goto L8d
        L31:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L39:
            Ma.r.b(r9)
            Aa.b r9 = (Aa.b) r9
            if (r9 == 0) goto L45
            java.lang.String r9 = r9.g()
            goto L5f
        L45:
            r9 = r7
            goto L5f
        L47:
            Ma.r.b(r9)
            int r9 = android.os.Build.VERSION.SDK_INT
            r2 = 29
            if (r9 < r2) goto L7e
            android.content.ContentResolver r9 = r8.a0()
            java.lang.String r2 = r8.id
            r0.f35084v = r5
            java.lang.Object r9 = p278ta.a.e(r9, r2, r0)
            if (r9 != r1) goto L5f
            goto L8c
        L5f:
            java.lang.String r9 = (java.lang.String) r9
            if (r9 == 0) goto L64
            return r9
        L64:
            ra.c r9 = new ra.c
            java.lang.String r0 = r8.id
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r4)
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = r1.toString()
            r9.<init>(r0, r7, r6, r7)
            throw r9
        L7e:
            android.content.ContentResolver r9 = r8.a0()
            java.lang.String r2 = r8.id
            r0.f35084v = r6
            java.lang.Object r9 = p278ta.a.c(r9, r2, r0)
            if (r9 != r1) goto L8d
        L8c:
            return r1
        L8d:
            java.lang.String r9 = (java.lang.String) r9
            if (r9 == 0) goto L96
            java.lang.String r9 = r8.U(r9)
            return r9
        L96:
            ra.c r9 = new ra.c
            java.lang.String r0 = r8.id
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r4)
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = r1.toString()
            r9.<init>(r0, r7, r6, r7)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: expo.modules.medialibrary.next.objects.album.Album.o0(Qa.e):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p0(Qa.e eVar) throws p250ra.c, f {
        e eVar2;
        if (eVar instanceof e) {
            eVar2 = (e) eVar;
            int i10 = eVar2.f35087v;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar2.f35087v = i10 - Integer.MIN_VALUE;
            } else {
                eVar2 = new e(eVar);
            }
        } else {
            eVar2 = new e(eVar);
        }
        Object objF = eVar2.f35085t;
        Object objE = Ra.b.e();
        int i11 = eVar2.f35087v;
        if (i11 == 0) {
            r.b(objF);
            ContentResolver contentResolverA0 = a0();
            String str = this.id;
            eVar2.f35087v = 1;
            objF = p278ta.a.f(contentResolverA0, str, eVar2);
            if (objF == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objF);
        }
        String str2 = (String) objF;
        if (str2 != null) {
            return str2;
        }
        throw new p250ra.c("Album with ID=" + this.id + " does not exist in MediaStore", null, 2, null);
    }
}
