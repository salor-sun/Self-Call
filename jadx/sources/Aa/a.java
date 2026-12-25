package Aa;

import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;
import p308vc.o;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0004a f473b = new C0004a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f474a;

    /* JADX INFO: renamed from: Aa.a$a, reason: collision with other inner class name */
    public static final class C0004a {
        public /* synthetic */ C0004a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(Uri uri) {
            n.g(uri, "fileUri");
            String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(uri.toString());
            if (fileExtensionFromUrl == null) {
                return a.b(null);
            }
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
            return mimeTypeFromExtension == null ? a.b(null) : a.b(mimeTypeFromExtension);
        }

        private C0004a() {
        }
    }

    private /* synthetic */ a(String str) {
        this.f474a = str;
    }

    public static final /* synthetic */ a a(String str) {
        return new a(str);
    }

    public static String b(String str) {
        if (str == null || new o("^[\\w-]+/([\\w-]+)*$").d(str)) {
            return str;
        }
        throw new IllegalArgumentException(("Invalid MIME type: " + str).toString());
    }

    public static boolean c(String str, Object obj) {
        return (obj instanceof a) && n.c(str, ((a) obj).m());
    }

    public static final File d(String str) {
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(k(str));
        n.f(externalStoragePublicDirectory, "getExternalStoragePublicDirectory(...)");
        return externalStoragePublicDirectory;
    }

    public static final String e(String str) {
        if (str != null) {
            return q.Z0(str, '/', null, 2, null);
        }
        return null;
    }

    public static int f(String str) {
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public static final boolean g(String str) {
        return n.c(e(str), "audio");
    }

    public static final boolean h(String str) {
        return n.c(e(str), "image");
    }

    public static final boolean i(String str) {
        return n.c(e(str), "video");
    }

    public static final Uri j(String str) {
        if (str == null) {
            return p278ta.a.a();
        }
        if (h(str)) {
            Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            n.f(uri, "EXTERNAL_CONTENT_URI");
            return uri;
        }
        if (i(str)) {
            Uri uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            n.f(uri2, "EXTERNAL_CONTENT_URI");
            return uri2;
        }
        if (!g(str)) {
            return p278ta.a.a();
        }
        Uri uri3 = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        n.f(uri3, "EXTERNAL_CONTENT_URI");
        return uri3;
    }

    public static final String k(String str) {
        if (str == null) {
            String str2 = Environment.DIRECTORY_DCIM;
            n.f(str2, "DIRECTORY_DCIM");
            return str2;
        }
        if (h(str) || i(str)) {
            String str3 = Environment.DIRECTORY_DCIM;
            n.f(str3, "DIRECTORY_DCIM");
            return str3;
        }
        if (g(str)) {
            String str4 = Environment.DIRECTORY_MUSIC;
            n.f(str4, "DIRECTORY_MUSIC");
            return str4;
        }
        String str5 = Environment.DIRECTORY_DCIM;
        n.f(str5, "DIRECTORY_DCIM");
        return str5;
    }

    public static String l(String str) {
        return "MimeType(value=" + str + ")";
    }

    public boolean equals(Object obj) {
        return c(this.f474a, obj);
    }

    public int hashCode() {
        return f(this.f474a);
    }

    public final /* synthetic */ String m() {
        return this.f474a;
    }

    public String toString() {
        return l(this.f474a);
    }
}
