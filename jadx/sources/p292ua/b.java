package p292ua;

import Qa.e;
import Sa.d;
import android.content.ContentResolver;
import android.content.Context;
import java.io.File;
import java.lang.ref.WeakReference;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements p292ua.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p334xa.a f43800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference f43801b;

    static final class a extends d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f43802t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f43803u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f43804v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f43806x;

        a(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f43804v = obj;
            this.f43806x |= Integer.MIN_VALUE;
            return b.this.a(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: ua.b$b, reason: collision with other inner class name */
    static final class C0592b extends d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f43807t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f43808u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f43809v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f43810w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        /* synthetic */ Object f43811x;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f43813z;

        C0592b(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f43811x = obj;
            this.f43813z |= Integer.MIN_VALUE;
            return b.this.b(null, null, this);
        }
    }

    static final class c extends d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f43814t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f43815u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f43816v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f43817w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        /* synthetic */ Object f43818x;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f43820z;

        c(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f43818x = obj;
            this.f43820z |= Integer.MIN_VALUE;
            return b.this.f(null, null, false, this);
        }
    }

    public b(p334xa.a aVar, Context context) {
        n.g(aVar, "assetFactory");
        n.g(context, "context");
        this.f43800a = aVar;
        this.f43801b = new WeakReference(context);
    }

    private final void d(String str) throws p250ra.a {
        File file = new File(Aa.b.e(str));
        if (!file.exists() && !file.mkdirs()) {
            file = null;
        }
        if (file == null) {
            throw new p250ra.a("Could not create album directory", null, 2, null);
        }
    }

    private final ContentResolver e() throws p250ra.a {
        ContentResolver contentResolver = p264sa.c.a(this.f43801b).getContentResolver();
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
    public final java.lang.Object f(java.util.List r7, java.lang.String r8, boolean r9, Qa.e r10) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p292ua.b.f(java.util.List, java.lang.String, boolean, Qa.e):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ab, code lost:
    
        if (r10 == r0) goto L39;
     */
    @Override // p292ua.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(java.lang.String r7, java.util.List r8, boolean r9, Qa.e r10) throws p250ra.b, p250ra.a {
        /*
            Method dump skipped, instruction units count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p292ua.b.a(java.lang.String, java.util.List, boolean, Qa.e):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0082  */
    /* JADX WARN: Code duplicated, block: B:24:0x009b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x009b -> B:25:0x009f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p292ua.a
    public java.lang.Object b(java.lang.String r9, java.util.List r10, Qa.e r11) {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p292ua.b.b(java.lang.String, java.util.List, Qa.e):java.lang.Object");
    }
}
