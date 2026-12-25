package p235q9;

import Na.AbstractC1199u;
import Xa.j;
import android.net.Uri;
import android.os.Build;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p294uc.i;
import p294uc.l;
import p322wc.a;
import p322wc.c;
import p322wc.d;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends File implements k {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Uri f42053q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Uri uri) {
        super(URI.create(uri.toString()));
        n.g(uri, "uri");
        this.f42053q = uri;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h r(File file) {
        n.g(file, "it");
        return new h(Uri.fromFile(file));
    }

    @Override // p235q9.k
    public k a(String str, String str2) throws IOException {
        n.g(str, "mimeType");
        n.g(str2, "displayName");
        File file = new File(super.getParentFile(), str2);
        file.createNewFile();
        return new h(Uri.fromFile(file));
    }

    @Override // p235q9.k
    public Uri f() {
        return this.f42053q;
    }

    @Override // p235q9.k
    public i g() {
        return l.J(j.c(this, Xa.i.TOP_DOWN), new Function1() { // from class: q9.g
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return h.r((File) obj);
            }
        });
    }

    @Override // p235q9.k
    public Long getCreationTime() throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            return null;
        }
        String path = getPath();
        n.f(path, "getPath(...)");
        Path path2 = Paths.get(path, new String[0]);
        n.f(path2, "get(...)");
        BasicFileAttributes attributes = Files.readAttributes(path2, (Class<BasicFileAttributes>) c.a(), (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0));
        n.f(attributes, "readAttributes(...)");
        a.C0612a c0612a = a.f45090r;
        return Long.valueOf(a.q(c.j(attributes.creationTime().toMillis(), d.MILLISECONDS)));
    }

    @Override // p235q9.k
    public String getFileName() {
        return super.getName();
    }

    @Override // p235q9.k
    public String getType() {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(getPath());
        if (fileExtensionFromUrl == null) {
            return null;
        }
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String lowerCase = fileExtensionFromUrl.toLowerCase(Locale.ROOT);
        n.f(lowerCase, "toLowerCase(...)");
        return singleton.getMimeTypeFromExtension(lowerCase);
    }

    @Override // p235q9.k
    public Uri h(L9.c cVar) {
        n.g(cVar, "appContext");
        Uri uriH = V0.c.h(cVar.A().getApplication(), cVar.A().getApplication().getPackageName() + ".FileSystemFileProvider", this);
        n.f(uriH, "getUriForFile(...)");
        return uriH;
    }

    @Override // p235q9.k
    public k j(String str) {
        n.g(str, "displayName");
        File file = new File(super.getParentFile(), str);
        file.mkdir();
        return new h(Uri.fromFile(file));
    }

    @Override // p235q9.k
    public List l() {
        File[] fileArrListFiles = super.listFiles();
        if (fileArrListFiles == null) {
            return AbstractC1199u.l();
        }
        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
        for (File file : fileArrListFiles) {
            n.d(file);
            arrayList.add(new h(Uri.fromFile(file)));
        }
        return arrayList;
    }

    @Override // p235q9.k
    public boolean m() {
        File[] fileArrListFiles;
        if (isDirectory() && (fileArrListFiles = listFiles()) != null) {
            for (File file : fileArrListFiles) {
                n.d(file);
                j.l(file);
            }
        }
        return super.delete();
    }

    @Override // p235q9.k
    public /* bridge */ /* synthetic */ Long n() {
        return Long.valueOf(lastModified());
    }

    @Override // p235q9.k
    public OutputStream p() {
        return new FileOutputStream(this);
    }

    @Override // p235q9.k
    public InputStream q() {
        return new FileInputStream(this);
    }
}
