package p179m9;

import Xa.c;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import expo.modules.documentpicker.DocumentInfo;
import java.io.File;
import java.io.IOException;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f39465a;

    public a(Context context) {
        n.g(context, "context");
        this.f39465a = context;
    }

    public final DocumentInfo a(Uri uri) throws IOException {
        long jCurrentTimeMillis;
        n.g(uri, "uri");
        Cursor cursorQuery = this.f39465a.getContentResolver().query(uri, null, null, null, null);
        if (cursorQuery == null) {
            throw new IOException("Failed to read document details for URI: " + uri);
        }
        try {
            cursorQuery.moveToFirst();
            String string = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
            int columnIndex = cursorQuery.getColumnIndex("_size");
            Long lValueOf = !cursorQuery.isNull(columnIndex) ? Long.valueOf(cursorQuery.getLong(columnIndex)) : null;
            String type = this.f39465a.getContentResolver().getType(uri);
            try {
                int columnIndex2 = cursorQuery.getColumnIndex("last_modified");
                if (columnIndex2 == -1 || cursorQuery.isNull(columnIndex2)) {
                    String path = uri.getPath();
                    if (path == null) {
                        path = "";
                    }
                    File file = new File(path);
                    jCurrentTimeMillis = file.exists() ? file.lastModified() : System.currentTimeMillis();
                } else {
                    jCurrentTimeMillis = cursorQuery.getLong(columnIndex2);
                }
            } catch (Exception unused) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            n.d(string);
            DocumentInfo documentInfo = new DocumentInfo(uri, string, type, lValueOf, jCurrentTimeMillis);
            c.a(cursorQuery, null);
            return documentInfo;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                c.a(cursorQuery, th);
                throw th2;
            }
        }
    }
}
