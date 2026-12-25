package p180ma;

import android.content.ContentUris;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import java.io.File;
import java.io.IOException;
import p026bb.n;
import p166la.j;
import p166la.p;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public interface g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f39494a = a.f39495a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f39495a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final g f39496b = new g() { // from class: ma.e
            @Override // p180ma.g
            public final File a(File file, File file2, Context context) {
                return g.a.c(file, file2, context);
            }
        };

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final g f39497c = new g() { // from class: ma.f
            @Override // p180ma.g
            public final File a(File file, File file2, Context context) {
                return g.a.f(file, file2, context);
            }
        };

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final File c(File file, File file2, Context context) {
            n.g(file, "src");
            n.g(file2, "dir");
            n.g(context, "<unused var>");
            return p.f38880a.m(file, file2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final File f(File file, File file2, Context context) throws IOException {
            n.g(file, "src");
            n.g(file2, "dir");
            n.g(context, "context");
            if (Build.VERSION.SDK_INT < 30 || !(file instanceof p.a)) {
                File fileN = p.f38880a.n(file, file2);
                context.getContentResolver().delete(j.c(), "_data=?", new String[]{file.getPath()});
                return fileN;
            }
            p.a aVar = (p.a) file;
            String strA = aVar.a();
            Uri uriWithAppendedId = q.N(aVar.f(), "video", false, 2, null) ? ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, Long.parseLong(strA)) : ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, Long.parseLong(strA));
            n.d(uriWithAppendedId);
            File fileM = p.f38880a.m(file, file2);
            context.getContentResolver().delete(uriWithAppendedId, null);
            return fileM;
        }

        public final g d() {
            return f39496b;
        }

        public final g e() {
            return f39497c;
        }
    }

    File a(File file, File file2, Context context);
}
