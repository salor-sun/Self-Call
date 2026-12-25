package p105h5;

import android.net.Uri;
import p048d4.d;
import p048d4.i;
import p287u5.b;

/* JADX INFO: loaded from: classes.dex */
public class p implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static p f37153a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f37154b = false;

    protected p() {
    }

    public static synchronized p f() {
        try {
            if (f37153a == null) {
                f37153a = new p();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f37153a;
    }

    @Override // p105h5.k
    public d a(b bVar, Uri uri, Object obj) {
        return new i(e(uri).toString());
    }

    @Override // p105h5.k
    public d b(b bVar, Object obj) {
        C2477b c2477b = new C2477b(e(bVar.v()).toString(), bVar.r(), bVar.t(), bVar.h(), null, null);
        if (f37154b) {
            c2477b.d(null);
            return c2477b;
        }
        c2477b.d(obj);
        return c2477b;
    }

    @Override // p105h5.k
    public d c(b bVar, Object obj) {
        d dVar;
        String name;
        p287u5.d dVarL = bVar.l();
        if (dVarL != null) {
            d dVarA = dVarL.a();
            name = dVarL.getClass().getName();
            dVar = dVarA;
        } else {
            dVar = null;
            name = null;
        }
        C2477b c2477b = new C2477b(e(bVar.v()).toString(), bVar.r(), bVar.t(), bVar.h(), dVar, name);
        if (f37154b) {
            c2477b.d(null);
            return c2477b;
        }
        c2477b.d(obj);
        return c2477b;
    }

    @Override // p105h5.k
    public d d(b bVar, Object obj) {
        return a(bVar, bVar.v(), obj);
    }

    protected Uri e(Uri uri) {
        return uri;
    }
}
