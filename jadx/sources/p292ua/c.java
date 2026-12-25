package p292ua;

import Qa.e;
import Sa.d;
import android.content.ContentResolver;
import android.content.Context;
import java.lang.ref.WeakReference;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements p292ua.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p334xa.a f43821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference f43822b;

    static final class a extends d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f43823t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f43824u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f43825v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f43826w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f43828y;

        a(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f43826w = obj;
            this.f43828y |= Integer.MIN_VALUE;
            return c.this.a(null, null, false, this);
        }
    }

    static final class b extends d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f43829t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f43830u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f43831v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f43833x;

        b(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f43831v = obj;
            this.f43833x |= Integer.MIN_VALUE;
            return c.this.b(null, null, this);
        }
    }

    /* JADX INFO: renamed from: ua.c$c, reason: collision with other inner class name */
    static final class C0593c extends d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f43834t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f43835u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f43836v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f43837w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        /* synthetic */ Object f43838x;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f43840z;

        C0593c(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f43838x = obj;
            this.f43840z |= Integer.MIN_VALUE;
            return c.this.e(null, null, false, this);
        }
    }

    public c(p334xa.a aVar, Context context) {
        n.g(aVar, "assetFactory");
        n.g(context, "context");
        this.f43821a = aVar;
        this.f43822b = new WeakReference(context);
    }

    private final ContentResolver d() throws p250ra.a {
        ContentResolver contentResolver = p264sa.c.a(this.f43822b).getContentResolver();
        if (contentResolver != null) {
            return contentResolver;
        }
        throw new p250ra.a("Failed to create album: ContentResolver is unavailable.", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x008e -> B:25:0x0090). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00c9 -> B:34:0x00cb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(java.util.List r7, java.lang.String r8, boolean r9, Qa.e r10) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p292ua.c.e(java.util.List, java.lang.String, boolean, Qa.e):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0099, code lost:
    
        if (r11 == r1) goto L37;
     */
    @Override // p292ua.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(java.lang.String r8, java.util.List r9, boolean r10, Qa.e r11) throws p250ra.b, p250ra.a {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p292ua.c.a(java.lang.String, java.util.List, boolean, Qa.e):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0087, code lost:
    
        if (r10 == r1) goto L24;
     */
    @Override // p292ua.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(java.lang.String r8, java.util.List r9, Qa.e r10) throws p250ra.a {
        /*
            r7 = this;
            boolean r0 = r10 instanceof ua.c.b
            if (r0 == 0) goto L13
            r0 = r10
            ua.c$b r0 = (ua.c.b) r0
            int r1 = r0.f43833x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f43833x = r1
            goto L18
        L13:
            ua.c$b r0 = new ua.c$b
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f43831v
            java.lang.Object r1 = Ra.b.e()
            int r2 = r0.f43833x
            r3 = 1
            r4 = 2
            r5 = 0
            if (r2 == 0) goto L41
            if (r2 == r3) goto L35
            if (r2 != r4) goto L2d
            Ma.r.b(r10)
            goto L8a
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            java.lang.Object r8 = r0.f43830u
            java.util.Iterator r8 = (java.util.Iterator) r8
            java.lang.Object r9 = r0.f43829t
            java.lang.String r9 = (java.lang.String) r9
            Ma.r.b(r10)
            goto L5e
        L41:
            Ma.r.b(r10)
            Aa.a$a r10 = Aa.a.f473b
            r2 = 0
            java.lang.Object r2 = r9.get(r2)
            android.net.Uri r2 = (android.net.Uri) r2
            java.lang.String r10 = r10.a(r2)
            Aa.b$a r2 = Aa.b.f475b
            java.lang.String r8 = r2.a(r10, r8)
            java.util.Iterator r9 = r9.iterator()
            r6 = r9
            r9 = r8
            r8 = r6
        L5e:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L79
            java.lang.Object r10 = r8.next()
            android.net.Uri r10 = (android.net.Uri) r10
            xa.a r2 = r7.f43821a
            r0.f43829t = r9
            r0.f43830u = r8
            r0.f43833x = r3
            java.lang.Object r10 = r2.a(r10, r9, r0)
            if (r10 != r1) goto L5e
            goto L89
        L79:
            android.content.ContentResolver r8 = r7.d()
            r0.f43829t = r5
            r0.f43830u = r5
            r0.f43833x = r4
            java.lang.Object r10 = p278ta.a.d(r8, r9, r0)
            if (r10 != r1) goto L8a
        L89:
            return r1
        L8a:
            java.lang.String r10 = (java.lang.String) r10
            if (r10 == 0) goto L9a
            expo.modules.medialibrary.next.objects.album.Album r8 = new expo.modules.medialibrary.next.objects.album.Album
            java.lang.ref.WeakReference r9 = r7.f43822b
            android.content.Context r9 = p264sa.c.a(r9)
            r8.<init>(r10, r9)
            return r8
        L9a:
            ra.a r8 = new ra.a
            java.lang.String r9 = "Failed to create album: newly created album was not found in the MediaStore."
            r8.<init>(r9, r5, r4, r5)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p292ua.c.b(java.lang.String, java.util.List, Qa.e):java.lang.Object");
    }
}
