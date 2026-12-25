package p199o1;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class g extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f40369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Uri f40370c;

    g(a aVar, Context context, Uri uri) {
        super(aVar);
        this.f40369b = context;
        this.f40370c = uri;
    }

    private static void q(AutoCloseable autoCloseable) {
        if (autoCloseable != null) {
            try {
                b.a(autoCloseable);
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    private static Uri r(Context context, Uri uri, String str, String str2) {
        try {
            return DocumentsContract.createDocument(context.getContentResolver(), uri, str, str2);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p199o1.a
    public boolean a() {
        return e.a(this.f40369b, this.f40370c);
    }

    @Override // p199o1.a
    public boolean b() {
        return e.b(this.f40369b, this.f40370c);
    }

    @Override // p199o1.a
    public a c(String str) {
        Uri uriR = r(this.f40369b, this.f40370c, "vnd.android.document/directory", str);
        if (uriR != null) {
            return new g(this, this.f40369b, uriR);
        }
        return null;
    }

    @Override // p199o1.a
    public a d(String str, String str2) {
        Uri uriR = r(this.f40369b, this.f40370c, str, str2);
        if (uriR != null) {
            return new g(this, this.f40369b, uriR);
        }
        return null;
    }

    @Override // p199o1.a
    public boolean e() {
        try {
            return DocumentsContract.deleteDocument(this.f40369b.getContentResolver(), this.f40370c);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // p199o1.a
    public boolean f() {
        return e.d(this.f40369b, this.f40370c);
    }

    @Override // p199o1.a
    public String i() {
        return e.e(this.f40369b, this.f40370c);
    }

    @Override // p199o1.a
    public String j() {
        return e.g(this.f40369b, this.f40370c);
    }

    @Override // p199o1.a
    public Uri k() {
        return this.f40370c;
    }

    @Override // p199o1.a
    public boolean l() {
        return e.h(this.f40369b, this.f40370c);
    }

    @Override // p199o1.a
    public boolean m() {
        return e.i(this.f40369b, this.f40370c);
    }

    @Override // p199o1.a
    public long n() {
        return e.j(this.f40369b, this.f40370c);
    }

    @Override // p199o1.a
    public long o() {
        return e.k(this.f40369b, this.f40370c);
    }

    @Override // p199o1.a
    public a[] p() {
        ContentResolver contentResolver = this.f40369b.getContentResolver();
        Uri uri = this.f40370c;
        Uri uriBuildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getDocumentId(uri));
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = contentResolver.query(uriBuildChildDocumentsUriUsingTree, new String[]{"document_id"}, null, null, null);
                while (cursorQuery.moveToNext()) {
                    arrayList.add(DocumentsContract.buildDocumentUriUsingTree(this.f40370c, cursorQuery.getString(0)));
                }
            } catch (Exception e10) {
                Log.w("DocumentFile", "Failed query: " + e10);
            }
            q(cursorQuery);
            Uri[] uriArr = (Uri[]) arrayList.toArray(new Uri[0]);
            a[] aVarArr = new a[uriArr.length];
            for (int i10 = 0; i10 < uriArr.length; i10++) {
                aVarArr[i10] = new g(this, this.f40369b, uriArr[i10]);
            }
            return aVarArr;
        } catch (Throwable th) {
            q(cursorQuery);
            throw th;
        }
    }
}
