package Ba;

import Ma.D;
import Ma.r;
import N9.f;
import T9.k;
import android.content.Context;
import android.net.Uri;
import android.os.Binder;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L9.c f2120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f2121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f2122c;

    static final class a extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f2123t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f2124u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f2125v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f2126w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f2128y;

        a(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f2126w = obj;
            this.f2128y |= Integer.MIN_VALUE;
            return b.this.c(null, null, this);
        }
    }

    /* JADX INFO: renamed from: Ba.b$b, reason: collision with other inner class name */
    static final class C0021b extends Sa.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f2129t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f2131v;

        C0021b(Qa.e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f2129t = obj;
            this.f2131v |= Integer.MIN_VALUE;
            return b.this.d(null, false, this);
        }
    }

    public b(L9.c cVar) {
        n.g(cVar, "appContext");
        this.f2120a = cVar;
    }

    private final Context a() throws k {
        Context contextY = this.f2120a.y();
        if (contextY != null) {
            return contextY;
        }
        throw new k();
    }

    private final boolean b(Uri uri) {
        return a().checkUriPermission(uri, Binder.getCallingPid(), Binder.getCallingUid(), 2) == 0;
    }

    public static /* synthetic */ Object e(b bVar, Iterable iterable, boolean z10, Qa.e eVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return bVar.d(iterable, z10, eVar);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object c(N9.c cVar, Y9.a aVar, Qa.e eVar) {
        a aVar2;
        N9.c cVar2;
        b bVar;
        b bVar2;
        if (eVar instanceof a) {
            aVar2 = (a) eVar;
            int i10 = aVar2.f2128y;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar2.f2128y = i10 - Integer.MIN_VALUE;
            } else {
                aVar2 = new a(eVar);
            }
        } else {
            aVar2 = new a(eVar);
        }
        a aVar3 = aVar2;
        Object objB = aVar3.f2126w;
        Object objE = Ra.b.e();
        int i11 = aVar3.f2128y;
        if (i11 != 0) {
            if (i11 == 1) {
                bVar = (b) aVar3.f2125v;
                aVar = (Y9.a) aVar3.f2124u;
                cVar2 = (N9.c) aVar3.f2123t;
                r.b(objB);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar2 = (b) aVar3.f2123t;
                r.b(objB);
            }
            bVar2.f2122c = (f) objB;
            return D.f10906a;
        }
        r.b(objB);
        Ca.a aVar4 = new Ca.a(aVar);
        aVar3.f2123t = cVar;
        aVar3.f2124u = aVar;
        aVar3.f2125v = this;
        aVar3.f2128y = 1;
        cVar2 = cVar;
        objB = N9.c.a.b(cVar2, aVar4, null, aVar3, 2, null);
        if (objB != objE) {
            bVar = this;
        }
        return objE;
        bVar.f2121b = (f) objB;
        Ca.c cVar3 = new Ca.c(aVar);
        aVar3.f2123t = this;
        aVar3.f2124u = null;
        aVar3.f2125v = null;
        aVar3.f2128y = 2;
        objB = N9.c.a.b(cVar2, cVar3, null, aVar3, 2, null);
        if (objB != objE) {
            bVar2 = this;
            bVar2.f2122c = (f) objB;
            return D.f10906a;
        }
        return objE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0087, code lost:
    
        if (r9 == r1) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a7, code lost:
    
        if (r9 == r1) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(java.lang.Iterable r7, boolean r8, Qa.e r9) throws p166la.s {
        /*
            r6 = this;
            boolean r0 = r9 instanceof Ba.b.C0021b
            if (r0 == 0) goto L13
            r0 = r9
            Ba.b$b r0 = (Ba.b.C0021b) r0
            int r1 = r0.f2131v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2131v = r1
            goto L18
        L13:
            Ba.b$b r0 = new Ba.b$b
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f2129t
            java.lang.Object r1 = Ra.b.e()
            int r2 = r0.f2131v
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            Ma.r.b(r9)
            goto Laa
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            Ma.r.b(r9)
            goto L8a
        L39:
            Ma.r.b(r9)
            int r9 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r9 >= r2) goto L45
            Ma.D r7 = Ma.D.f10906a
            return r7
        L45:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r7 = r7.iterator()
        L4e:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L65
            java.lang.Object r2 = r7.next()
            r5 = r2
            android.net.Uri r5 = (android.net.Uri) r5
            boolean r5 = r6.b(r5)
            if (r5 != 0) goto L4e
            r9.add(r2)
            goto L4e
        L65:
            boolean r7 = r9.isEmpty()
            if (r7 == 0) goto L6e
            Ma.D r7 = Ma.D.f10906a
            return r7
        L6e:
            r7 = 0
            if (r8 == 0) goto L91
            N9.f r8 = r6.f2121b
            if (r8 != 0) goto L7b
            java.lang.String r8 = "deleteLauncher"
            p026bb.n.t(r8)
            goto L7c
        L7b:
            r7 = r8
        L7c:
            Ca.b r8 = new Ca.b
            r8.<init>(r9)
            r0.f2131v = r4
            java.lang.Object r9 = r7.a(r8, r0)
            if (r9 != r1) goto L8a
            goto La9
        L8a:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r7 = r9.booleanValue()
            goto Lb0
        L91:
            N9.f r8 = r6.f2122c
            if (r8 != 0) goto L9b
            java.lang.String r8 = "writeLauncher"
            p026bb.n.t(r8)
            goto L9c
        L9b:
            r7 = r8
        L9c:
            Ca.d r8 = new Ca.d
            r8.<init>(r9)
            r0.f2131v = r3
            java.lang.Object r9 = r7.a(r8, r0)
            if (r9 != r1) goto Laa
        La9:
            return r1
        Laa:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r7 = r9.booleanValue()
        Lb0:
            if (r7 == 0) goto Lb5
            Ma.D r7 = Ma.D.f10906a
            return r7
        Lb5:
            la.s r7 = new la.s
            java.lang.String r8 = "User didn't grant write permission to requested files."
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Ba.b.d(java.lang.Iterable, boolean, Qa.e):java.lang.Object");
    }
}
