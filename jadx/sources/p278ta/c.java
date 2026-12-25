package p278ta;

import android.content.ContentUris;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final Uri a(Cursor cursor, int i10, int i11) {
        Uri uriA;
        n.g(cursor, "<this>");
        long j10 = cursor.getLong(i10);
        int i12 = cursor.getInt(i11);
        if (i12 == 1) {
            uriA = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        } else if (i12 != 2) {
            uriA = i12 != 3 ? a.a() : MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        } else {
            uriA = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        }
        Uri uriWithAppendedId = ContentUris.withAppendedId(uriA, j10);
        n.f(uriWithAppendedId, "withAppendedId(...)");
        return uriWithAppendedId;
    }
}
