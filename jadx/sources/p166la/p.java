package p166la;

import Ma.D;
import Ma.q;
import Ma.r;
import Na.AbstractC1193n;
import Na.X;
import Qa.e;
import Qa.k;
import Sa.h;
import Sa.m;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import p026bb.n;
import p336xc.AbstractC3145i;
import p336xc.AbstractC3179z0;
import p336xc.C3134c0;
import p336xc.N;

/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f38880a = new p();

    public static final class a extends File {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final String f38881q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final String f38882r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, String str3) {
            super(str);
            n.g(str, "pathname");
            n.g(str2, "assetId");
            n.g(str3, "mimeType");
            this.f38881q = str2;
            this.f38882r = str3;
        }

        public final String a() {
            return this.f38881q;
        }

        public final String f() {
            return this.f38882r;
        }
    }

    static final class b extends m implements Function2 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f38883u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f38884v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Context f38885w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ String f38886x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ String[] f38887y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, String str, String[] strArr, e eVar) {
            super(2, eVar);
            this.f38885w = context;
            this.f38886x = str;
            this.f38887y = strArr;
        }

        @Override // Sa.a
        public final e m(Object obj, e eVar) {
            b bVar = new b(this.f38885w, this.f38886x, this.f38887y, eVar);
            bVar.f38884v = obj;
            return bVar;
        }

        @Override // Sa.a
        public final Object t(Object obj) throws v {
            Ra.b.e();
            if (this.f38883u != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            N n10 = (N) this.f38884v;
            try {
                Cursor cursorQuery = this.f38885w.getContentResolver().query(j.c(), new String[]{"_id", "_data"}, this.f38886x, this.f38887y, null);
                Context context = this.f38885w;
                try {
                    if (cursorQuery == null) {
                        throw new f("Could not delete assets. Cursor is null.");
                    }
                    while (cursorQuery.moveToNext()) {
                        AbstractC3179z0.i(n10.getCoroutineContext());
                        if (Build.VERSION.SDK_INT >= 30) {
                            Uri uriWithAppendedId = ContentUris.withAppendedId(j.c(), cursorQuery.getLong(cursorQuery.getColumnIndex("_id")));
                            n.f(uriWithAppendedId, "withAppendedId(...)");
                            if (context.getContentResolver().delete(uriWithAppendedId, null) == 0) {
                                throw new f("Could not delete file.");
                            }
                        } else {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
                            if (!new File(string).delete()) {
                                throw new f("Could not delete file.");
                            }
                            Sa.b.c(context.getContentResolver().delete(j.c(), "_data=?", new String[]{string}));
                        }
                    }
                    D d10 = D.f10906a;
                    Xa.c.a(cursorQuery, null);
                    return Sa.b.a(true);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Xa.c.a(cursorQuery, th);
                        throw th2;
                    }
                }
            } catch (SecurityException e10) {
                throw new v("Could not delete asset: need WRITE_EXTERNAL_STORAGE permission.", e10);
            } catch (Exception e11) {
                throw new v("Could not delete file: " + e11.getMessage(), e11);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public final Object w(N n10, e eVar) {
            return ((b) m(n10, eVar)).t(D.f10906a);
        }
    }

    static final class c implements MediaScannerConnection.OnScanCompletedListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f38888a;

        c(e eVar) {
            this.f38888a = eVar;
        }

        @Override // android.media.MediaScannerConnection.OnScanCompletedListener
        public final void onScanCompleted(String str, Uri uri) {
            n.g(str, "path");
            e eVar = this.f38888a;
            q.a aVar = q.f10928r;
            eVar.H(q.b(new Pair(str, uri)));
        }
    }

    private p() {
    }

    private final Set f(Context context) {
        Set setV0;
        PackageManager packageManager = context.getPackageManager();
        n.f(packageManager, "getPackageManager(...)");
        try {
            String[] strArr = packageManager.getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            if (strArr != null && (setV0 = AbstractC1193n.V0(strArr)) != null) {
                return setV0;
            }
            return X.d();
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("expo-media-library", "Failed to list AndroidManifest.xml permissions");
            e10.printStackTrace();
            return X.d();
        }
    }

    private final String h(String str) {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (fileExtensionFromUrl == null) {
            return null;
        }
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
    }

    public final Object a(Context context, String str, String[] strArr, e eVar) {
        return AbstractC3145i.f(C3134c0.b(), new b(context, str, strArr, null), eVar);
    }

    public final List b(Context context, String... strArr) throws IOException {
        n.g(context, "context");
        n.g(strArr, "assetsId");
        Cursor cursorQuery = context.getContentResolver().query(j.c(), new String[]{"_id", "_data", "bucket_id", "mime_type"}, "_id IN ( " + l(strArr) + " )", strArr, null);
        try {
            if (cursorQuery == null) {
                throw new f("Could not get assets. Query returns null.");
            }
            if (cursorQuery.getCount() != strArr.length) {
                throw new f("Could not get all of the requested assets");
            }
            ArrayList arrayList = new ArrayList();
            while (cursorQuery.moveToNext()) {
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
                int columnIndex = cursorQuery.getColumnIndex("_id");
                int columnIndex2 = cursorQuery.getColumnIndex("mime_type");
                n.d(string);
                String string2 = cursorQuery.getString(columnIndex);
                n.f(string2, "getString(...)");
                String string3 = cursorQuery.getString(columnIndex2);
                n.f(string3, "getString(...)");
                a aVar = new a(string, string2, string3);
                if (!aVar.exists() || !aVar.isFile()) {
                    throw new f("Path " + string + " does not exist or isn't file.");
                }
                arrayList.add(aVar);
            }
            Xa.c.a(cursorQuery, null);
            return arrayList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Xa.c.a(cursorQuery, th);
                throw th2;
            }
        }
    }

    public final List c(Context context, String[] strArr) throws IOException {
        n.g(context, "context");
        n.g(strArr, "assetsId");
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = context.getContentResolver().query(j.c(), new String[]{"_id", "mime_type"}, "_id IN (" + TextUtils.join(",", strArr) + " )", null, null);
        if (cursorQuery == null) {
            return arrayList;
        }
        while (cursorQuery.moveToNext()) {
            try {
                int columnIndex = cursorQuery.getColumnIndex("_id");
                Uri uriWithAppendedId = ContentUris.withAppendedId(f38880a.k(cursorQuery.getString(cursorQuery.getColumnIndex("mime_type"))), cursorQuery.getLong(columnIndex));
                n.f(uriWithAppendedId, "withAppendedId(...)");
                arrayList.add(uriWithAppendedId);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Xa.c.a(cursorQuery, th);
                    throw th2;
                }
            }
        }
        D d10 = D.f10906a;
        Xa.c.a(cursorQuery, null);
        return arrayList;
    }

    public final File d(String str, boolean z10) {
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(i(str, z10));
        n.f(externalStoragePublicDirectory, "getExternalStoragePublicDirectory(...)");
        return externalStoragePublicDirectory;
    }

    public final Pair e(String str) {
        n.g(str, "name");
        Integer numValueOf = Integer.valueOf(p308vc.q.m0(str, ".", 0, false, 6, null));
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : str.length();
        String strSubstring = str.substring(iIntValue);
        n.f(strSubstring, "substring(...)");
        String strSubstring2 = str.substring(0, iIntValue);
        n.f(strSubstring2, "substring(...)");
        return new Pair(strSubstring2, strSubstring);
    }

    public final String g(ContentResolver contentResolver, Uri uri) {
        n.g(contentResolver, "contentResolver");
        n.g(uri, "uri");
        String type = contentResolver.getType(uri);
        if (type != null) {
            return type;
        }
        String string = uri.toString();
        n.f(string, "toString(...)");
        return h(string);
    }

    public final String i(String str, boolean z10) {
        if ((str != null && p308vc.q.T(str, "image", false, 2, null)) || (str != null && p308vc.q.T(str, "video", false, 2, null))) {
            if (z10) {
                String str2 = Environment.DIRECTORY_DCIM;
                n.f(str2, "DIRECTORY_DCIM");
                return str2;
            }
            String str3 = Environment.DIRECTORY_PICTURES;
            n.f(str3, "DIRECTORY_PICTURES");
            return str3;
        }
        if (str != null && p308vc.q.T(str, "audio", false, 2, null)) {
            String str4 = Environment.DIRECTORY_MUSIC;
            n.f(str4, "DIRECTORY_MUSIC");
            return str4;
        }
        if (z10) {
            String str5 = Environment.DIRECTORY_DCIM;
            n.f(str5, "DIRECTORY_DCIM");
            return str5;
        }
        String str6 = Environment.DIRECTORY_PICTURES;
        n.f(str6, "DIRECTORY_PICTURES");
        return str6;
    }

    public final boolean j(Context context, String str) {
        n.g(context, "context");
        n.g(str, "permission");
        return f(context).contains(str);
    }

    public final Uri k(String str) {
        if (str == null) {
            Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            n.f(uri, "EXTERNAL_CONTENT_URI");
            return uri;
        }
        if (p308vc.q.T(str, "image", false, 2, null)) {
            Uri uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            n.f(uri2, "EXTERNAL_CONTENT_URI");
            return uri2;
        }
        if (p308vc.q.T(str, "video", false, 2, null)) {
            Uri uri3 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            n.f(uri3, "EXTERNAL_CONTENT_URI");
            return uri3;
        }
        if (!p308vc.q.T(str, "audio", false, 2, null)) {
            return j.c();
        }
        Uri uri4 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        n.f(uri4, "EXTERNAL_CONTENT_URI");
        return uri4;
    }

    public final String l(String[] strArr) {
        n.g(strArr, "assetIds");
        String[] strArr2 = new String[strArr.length];
        AbstractC1193n.y(strArr2, "?", 0, 0, 6, null);
        return AbstractC1193n.n0(strArr2, ",", null, null, 0, null, null, 62, null);
    }

    public final File m(File file, File file2) throws IOException {
        n.g(file, "src");
        n.g(file2, "destDir");
        File file3 = new File(file2, file.getName());
        String name = file.getName();
        n.f(name, "getName(...)");
        Pair pairE = e(name);
        String str = (String) pairE.getFirst();
        String str2 = (String) pairE.getSecond();
        int i10 = 0;
        while (file3.exists()) {
            file3 = new File(file2, str + "_" + i10 + str2);
            i10++;
            if (i10 > 32767) {
                throw new IOException("File name suffix limit reached (32767)");
            }
        }
        FileChannel channel = new FileInputStream(file).getChannel();
        try {
            try {
                FileChannel channel2 = new FileOutputStream(file3).getChannel();
                try {
                    if (channel.transferTo(0L, channel.size(), channel2) == channel.size()) {
                        Xa.c.a(channel2, null);
                        Xa.c.a(channel, null);
                        return file3;
                    }
                    file3.delete();
                    throw new IOException("Could not save file to " + file2 + " Not enough space.");
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        Xa.c.a(channel2, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
            throw th3;
        } catch (Throwable th4) {
            Xa.c.a(channel, th3);
            throw th4;
        }
    }

    public final File n(File file, File file2) throws IOException {
        n.g(file, "src");
        n.g(file2, "destDir");
        File fileM = m(file, file2);
        file.delete();
        return fileM;
    }

    public final Object o(Context context, String[] strArr, String[] strArr2, e eVar) throws Throwable {
        k kVar = new k(Ra.b.c(eVar));
        MediaScannerConnection.scanFile(context, strArr, strArr2, new c(kVar));
        Object objC = kVar.c();
        if (objC == Ra.b.e()) {
            h.c(eVar);
        }
        return objC;
    }
}
