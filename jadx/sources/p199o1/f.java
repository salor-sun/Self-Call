package p199o1;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;

/* JADX INFO: loaded from: classes.dex */
class f extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f40367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Uri f40368c;

    f(a aVar, Context context, Uri uri) {
        super(aVar);
        this.f40367b = context;
        this.f40368c = uri;
    }

    @Override // p199o1.a
    public boolean a() {
        return e.a(this.f40367b, this.f40368c);
    }

    @Override // p199o1.a
    public boolean b() {
        return e.b(this.f40367b, this.f40368c);
    }

    @Override // p199o1.a
    public a c(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // p199o1.a
    public a d(String str, String str2) {
        throw new UnsupportedOperationException();
    }

    @Override // p199o1.a
    public boolean e() {
        try {
            return DocumentsContract.deleteDocument(this.f40367b.getContentResolver(), this.f40368c);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // p199o1.a
    public boolean f() {
        return e.d(this.f40367b, this.f40368c);
    }

    @Override // p199o1.a
    public String i() {
        return e.e(this.f40367b, this.f40368c);
    }

    @Override // p199o1.a
    public String j() {
        return e.g(this.f40367b, this.f40368c);
    }

    @Override // p199o1.a
    public Uri k() {
        return this.f40368c;
    }

    @Override // p199o1.a
    public boolean l() {
        return e.h(this.f40367b, this.f40368c);
    }

    @Override // p199o1.a
    public boolean m() {
        return e.i(this.f40367b, this.f40368c);
    }

    @Override // p199o1.a
    public long n() {
        return e.j(this.f40367b, this.f40368c);
    }

    @Override // p199o1.a
    public long o() {
        return e.k(this.f40367b, this.f40368c);
    }

    @Override // p199o1.a
    public a[] p() {
        throw new UnsupportedOperationException();
    }
}
