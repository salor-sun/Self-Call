package p235q9;

import L9.c;
import Ma.D;
import Na.AbstractC1199u;
import Qa.e;
import Sa.k;
import android.content.Context;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p294uc.l;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements k {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Context f42054q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Uri f42055r;

    static final class a extends k implements Function2 {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f42056s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f42057t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f42058u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f42059v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f42060w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private /* synthetic */ Object f42061x;

        a(e eVar) {
            super(2, eVar);
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            a aVar = i.this.new a(eVar);
            aVar.f42061x = obj;
            return aVar;
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0069  */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0045, code lost:
        
            if (r1.d(r12, r11) == r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0091, code lost:
        
            if (r7.m(r12, r11) == r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0093, code lost:
        
            return r0;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0091 -> B:24:0x0094). Please report as a decompilation issue!!! */
        @Override // Sa.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object t(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = Ra.b.e()
                int r1 = r11.f42060w
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L33
                if (r1 == r3) goto L2b
                if (r1 != r2) goto L23
                int r1 = r11.f42059v
                int r4 = r11.f42058u
                java.lang.Object r5 = r11.f42057t
                q9.i r5 = (p235q9.i) r5
                java.lang.Object r6 = r11.f42056s
                o1.a[] r6 = (p199o1.a[]) r6
                java.lang.Object r7 = r11.f42061x
                uc.k r7 = (p294uc.k) r7
                Ma.r.b(r12)
                goto L94
            L23:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L2b:
                java.lang.Object r1 = r11.f42061x
                uc.k r1 = (p294uc.k) r1
                Ma.r.b(r12)
                goto L48
            L33:
                Ma.r.b(r12)
                java.lang.Object r12 = r11.f42061x
                r1 = r12
                uc.k r1 = (p294uc.k) r1
                q9.i r12 = p235q9.i.this
                r11.f42061x = r1
                r11.f42060w = r3
                java.lang.Object r12 = r1.d(r12, r11)
                if (r12 != r0) goto L48
                goto L93
            L48:
                q9.i r12 = p235q9.i.this
                boolean r12 = r12.isDirectory()
                if (r12 == 0) goto L96
                q9.i r12 = p235q9.i.this
                o1.a r12 = p235q9.i.c(r12)
                if (r12 == 0) goto L96
                o1.a[] r12 = r12.p()
                if (r12 == 0) goto L96
                q9.i r4 = p235q9.i.this
                int r5 = r12.length
                r6 = 0
                r7 = r1
                r1 = r5
                r5 = r4
                r4 = r6
                r6 = r12
            L67:
                if (r4 >= r1) goto L96
                r12 = r6[r4]
                q9.i r8 = new q9.i
                android.content.Context r9 = p235q9.i.b(r5)
                android.net.Uri r12 = r12.k()
                java.lang.String r10 = "getUri(...)"
                p026bb.n.f(r12, r10)
                r8.<init>(r9, r12)
                uc.i r12 = r8.g()
                r11.f42061x = r7
                r11.f42056s = r6
                r11.f42057t = r5
                r11.f42058u = r4
                r11.f42059v = r1
                r11.f42060w = r2
                java.lang.Object r12 = r7.m(r12, r11)
                if (r12 != r0) goto L94
            L93:
                return r0
            L94:
                int r4 = r4 + r3
                goto L67
            L96:
                Ma.D r12 = Ma.D.f10906a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: q9.i.a.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public final Object w(p294uc.k kVar, e eVar) {
            return ((a) m(kVar, eVar)).t(D.f10906a);
        }
    }

    public i(Context context, Uri uri) {
        n.g(context, "context");
        n.g(uri, "uri");
        this.f42054q = context;
        this.f42055r = uri;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p199o1.a d() {
        List<String> pathSegments = f().getPathSegments();
        n.f(pathSegments, "getPathSegments(...)");
        String str = (String) AbstractC1199u.m0(pathSegments, 0);
        if (str == null) {
            str = "tree";
        }
        return n.c(str, "document") ? p199o1.a.g(this.f42054q, f()) : p199o1.a.h(this.f42054q, f());
    }

    @Override // p235q9.k
    public k a(String str, String str2) {
        Uri uriK;
        n.g(str, "mimeType");
        n.g(str2, "displayName");
        p199o1.a aVarD = d();
        p199o1.a aVarD2 = aVarD != null ? aVarD.d(str, str2) : null;
        if (aVarD2 == null || (uriK = aVarD2.k()) == null) {
            return null;
        }
        return new i(this.f42054q, uriK);
    }

    @Override // p235q9.k
    public boolean delete() {
        p199o1.a aVarD = d();
        return aVarD != null && aVarD.e();
    }

    @Override // p235q9.k
    public boolean exists() {
        p199o1.a aVarD = d();
        return aVarD != null && aVarD.f();
    }

    @Override // p235q9.k
    public Uri f() {
        return this.f42055r;
    }

    @Override // p235q9.k
    public p294uc.i g() {
        return l.b(new a(null));
    }

    @Override // p235q9.k
    public Long getCreationTime() {
        return null;
    }

    @Override // p235q9.k
    public String getFileName() {
        p199o1.a aVarD = d();
        if (aVarD != null) {
            return aVarD.i();
        }
        return null;
    }

    @Override // p235q9.k
    public String getType() {
        p199o1.a aVarD = d();
        if (aVarD != null) {
            return aVarD.j();
        }
        return null;
    }

    @Override // p235q9.k
    public Uri h(c cVar) {
        n.g(cVar, "appContext");
        return f();
    }

    @Override // p235q9.k
    public boolean isDirectory() {
        p199o1.a aVarD = d();
        return aVarD != null && aVarD.l();
    }

    @Override // p235q9.k
    public boolean isFile() {
        p199o1.a aVarD = d();
        return aVarD != null && aVarD.m();
    }

    @Override // p235q9.k
    public k j(String str) {
        Uri uriK;
        n.g(str, "displayName");
        p199o1.a aVarD = d();
        p199o1.a aVarC = aVarD != null ? aVarD.c(str) : null;
        if (aVarC == null || (uriK = aVarC.k()) == null) {
            return null;
        }
        return new i(this.f42054q, uriK);
    }

    @Override // p235q9.k
    public List l() {
        p199o1.a[] aVarArrP;
        p199o1.a aVarD = d();
        if (aVarD == null || (aVarArrP = aVarD.p()) == null) {
            return AbstractC1199u.l();
        }
        ArrayList arrayList = new ArrayList(aVarArrP.length);
        for (p199o1.a aVar : aVarArrP) {
            Context context = this.f42054q;
            Uri uriK = aVar.k();
            n.f(uriK, "getUri(...)");
            arrayList.add(new i(context, uriK));
        }
        return arrayList;
    }

    @Override // p235q9.k
    public long length() {
        p199o1.a aVarD = d();
        if (aVarD != null) {
            return aVarD.o();
        }
        return 0L;
    }

    @Override // p235q9.k
    public boolean m() {
        p199o1.a aVarD = d();
        return aVarD != null && j.a(aVarD);
    }

    @Override // p235q9.k
    public Long n() {
        p199o1.a aVarD = d();
        if (aVarD != null) {
            return Long.valueOf(aVarD.n());
        }
        return null;
    }

    @Override // p235q9.k
    public OutputStream p() throws FileNotFoundException {
        OutputStream outputStreamOpenOutputStream = this.f42054q.getContentResolver().openOutputStream(f());
        if (outputStreamOpenOutputStream != null) {
            return outputStreamOpenOutputStream;
        }
        throw new IllegalStateException("Unable to open output stream for URI: " + f());
    }

    @Override // p235q9.k
    public InputStream q() throws FileNotFoundException {
        InputStream inputStreamOpenInputStream = this.f42054q.getContentResolver().openInputStream(f());
        if (inputStreamOpenInputStream != null) {
            return inputStreamOpenInputStream;
        }
        throw new IllegalStateException("Unable to open output stream for URI: " + f());
    }
}
