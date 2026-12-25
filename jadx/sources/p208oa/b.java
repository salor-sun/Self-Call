package p208oa;

import Qa.e;
import Sa.d;
import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    static final class a extends d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f40758t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f40759u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f40760v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f40761w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f40762x;

        a(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f40761w = obj;
            this.f40762x |= Integer.MIN_VALUE;
            return b.a(null, null, false, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
    
        if (r10 == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(android.content.Context r6, java.lang.String r7, boolean r8, java.lang.String r9, Qa.e r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof oa.b.a
            if (r0 == 0) goto L13
            r0 = r10
            oa.b$a r0 = (oa.b.a) r0
            int r1 = r0.f40762x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f40762x = r1
            goto L18
        L13:
            oa.b$a r0 = new oa.b$a
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f40761w
            java.lang.Object r1 = Ra.b.e()
            int r2 = r0.f40762x
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L44
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            Ma.r.b(r10)
            return r10
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            boolean r8 = r0.f40760v
            java.lang.Object r6 = r0.f40759u
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r0.f40758t
            android.content.Context r6 = (android.content.Context) r6
            Ma.r.b(r10)
            goto L58
        L44:
            Ma.r.b(r10)
            if (r9 == 0) goto L5b
            r0.f40758t = r6
            r0.f40759u = r7
            r0.f40760v = r8
            r0.f40762x = r4
            java.lang.Object r10 = p180ma.d.c(r6, r9, r0)
            if (r10 != r1) goto L58
            goto L6d
        L58:
            java.io.File r10 = (java.io.File) r10
            goto L5c
        L5b:
            r10 = r5
        L5c:
            oa.c r9 = new oa.c
            r9.<init>(r6, r7, r8, r10)
            r0.f40758t = r5
            r0.f40759u = r5
            r0.f40762x = r3
            java.lang.Object r6 = r9.i(r0)
            if (r6 != r1) goto L6e
        L6d:
            return r1
        L6e:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p208oa.b.a(android.content.Context, java.lang.String, boolean, java.lang.String, Qa.e):java.lang.Object");
    }

    public static /* synthetic */ Object b(Context context, String str, boolean z10, String str2, e eVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        return a(context, str, z10, str2, eVar);
    }
}
