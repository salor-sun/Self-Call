package p180ma;

import Ma.D;
import Ma.r;
import Qa.e;
import Sa.d;
import Sa.m;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import java.io.File;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p166la.p;
import p208oa.c;
import p336xc.AbstractC3145i;
import p336xc.C3134c0;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    static final class a extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f39498u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f39499v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ boolean f39500w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Context f39501x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ String f39502y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ String f39503z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z10, Context context, String str, String str2, e eVar) {
            super(2, eVar);
            this.f39500w = z10;
            this.f39501x = context;
            this.f39502y = str;
            this.f39503z = str2;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            a aVar = new a(this.f39500w, this.f39501x, this.f39502y, this.f39503z, eVar);
            aVar.f39499v = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x00ab, code lost:
        
            if (r10 == r0) goto L29;
         */
        @Override // Sa.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object t(java.lang.Object r10) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 239
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ma.h.a.t(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((a) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class b extends d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f39504t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f39505u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f39506v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f39507w;

        b(e eVar) {
            super(eVar);
        }

        @Override // Sa.a
        public final Object t(Object obj) {
            this.f39506v = obj;
            this.f39507w |= Integer.MIN_VALUE;
            return h.b(null, null, null, this);
        }
    }

    public static final Object a(Context context, String str, String str2, boolean z10, e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new a(z10, context, str2, str, null), eVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(Context context, String str, Uri uri, e eVar) {
        b bVar;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i10 = bVar.f39507w;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f39507w = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(eVar);
            }
        } else {
            bVar = new b(eVar);
        }
        Object obj = bVar.f39506v;
        Object objE = Ra.b.e();
        int i11 = bVar.f39507w;
        if (i11 == 0) {
            r.b(obj);
            p pVar = p.f38880a;
            ContentResolver contentResolver = context.getContentResolver();
            n.f(contentResolver, "getContentResolver(...)");
            String strG = pVar.g(contentResolver, uri);
            if (strG == null) {
                throw new p166la.b("Failed to create album: could not determine MIME type of the asset with uri: `" + uri + "`.");
            }
            String path = uri.getPath();
            if (path == null) {
                throw new p166la.b("Failed to create album: could not determine path of the asset with uri: `" + uri + "`.");
            }
            File fileA = d.a(strG, str);
            if (!new File(path).exists()) {
                throw new p166la.b("Failed to create album: the local media file with uri: `" + uri + "` does not exist.");
            }
            String string = uri.toString();
            n.f(string, "toString(...)");
            c cVar = new c(context, string, false, fileA);
            bVar.f39504t = context;
            bVar.f39505u = str;
            bVar.f39507w = 1;
            if (cVar.i(bVar) != objE) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        str = (String) bVar.f39505u;
        context = (Context) bVar.f39504t;
        r.b(obj);
        bVar.f39504t = null;
        bVar.f39505u = null;
        bVar.f39507w = 2;
        Object objA = j.a(context, str, bVar);
        return objA == objE ? objE : objA;
    }
}
