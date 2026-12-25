package expo.modules.filesystem;

import H9.c;
import Ma.v;
import Na.AbstractC1199u;
import Na.O;
import android.net.Uri;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.filesystem.FileSystemDirectory;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import p026bb.n;
import p207o9.l;
import p207o9.o;
import p207o9.s;
import p235q9.k;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001d0\u001c0\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0006¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\"2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b#\u0010$R\u0011\u0010'\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0011\u0010+\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lexpo/modules/filesystem/FileSystemDirectory;", "Lexpo/modules/filesystem/FileSystemPath;", "Landroid/net/Uri;", "uri", "<init>", "(Landroid/net/Uri;)V", "", "fileName", "LMa/D;", "g1", "(Ljava/lang/String;)V", "h1", "()V", "N0", "Lexpo/modules/filesystem/DirectoryInfo;", "d1", "()Lexpo/modules/filesystem/DirectoryInfo;", "Lexpo/modules/filesystem/CreateOptions;", "options", "Y0", "(Lexpo/modules/filesystem/CreateOptions;)V", "mimeType", "Lexpo/modules/filesystem/FileSystemFile;", "a1", "(Ljava/lang/String;Ljava/lang/String;)Lexpo/modules/filesystem/FileSystemFile;", "Z0", "(Ljava/lang/String;)Lexpo/modules/filesystem/FileSystemDirectory;", "", "", "", "e1", "()Ljava/util/List;", "X0", "()Ljava/lang/String;", "", "f1", "(Lexpo/modules/filesystem/CreateOptions;)Z", "b1", "()Z", "exists", "", "c1", "()J", "size", "expo-file-system_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class FileSystemDirectory extends FileSystemPath {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystemDirectory(Uri uri) {
        super(uri);
        n.g(uri, "uri");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean V0(k kVar) {
        n.g(kVar, "it");
        return kVar.isFile();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long W0(k kVar) {
        n.g(kVar, "it");
        return kVar.length();
    }

    private final void g1(String fileName) throws IOException, s {
        l.d(fileName);
        if (l.b(getUri()) || l.a(getUri())) {
            return;
        }
        File canonicalFile = b0().getCanonicalFile();
        File parentFile = new File(canonicalFile, fileName).getCanonicalFile().getParentFile();
        if (!n.c(parentFile != null ? parentFile.getCanonicalPath() : null, canonicalFile.getCanonicalPath())) {
            throw new s("child path escapes parent directory");
        }
    }

    @Override // expo.modules.filesystem.FileSystemPath
    public void N0() throws o {
        if (a0().exists() && !a0().isDirectory()) {
            throw new o();
        }
    }

    public final String X0() {
        String string = a0().f().toString();
        n.f(string, "toString(...)");
        if (q.x(string, "/", false, 2, null)) {
            return string;
        }
        return string + "/";
    }

    public final void Y0(CreateOptions options) throws o, s {
        n.g(options, "options");
        N0();
        M0(c.WRITE);
        if (f1(options)) {
            if (l.b(getUri())) {
                throw new s("create function does not work with SAF Uris, use `createDirectory` and `createFile` instead");
            }
            G0(options);
            if (options.getOverwrite() && a0().exists()) {
                a0().delete();
            }
            if (!(options.getIntermediates() ? b0().mkdirs() : b0().mkdir())) {
                throw new s("directory already exists or could not be created");
            }
        }
    }

    public final FileSystemDirectory Z0(String fileName) throws o, IOException, s {
        n.g(fileName, "fileName");
        N0();
        M0(c.WRITE);
        g1(fileName);
        k kVarJ = a0().j(fileName);
        if (kVarJ != null) {
            return new FileSystemDirectory(kVarJ.f());
        }
        throw new s("directory could not be created");
    }

    public final FileSystemFile a1(String mimeType, String fileName) throws o, IOException, s {
        n.g(fileName, "fileName");
        N0();
        M0(c.WRITE);
        g1(fileName);
        k kVarA0 = a0();
        if (mimeType == null) {
            mimeType = "text/plain";
        }
        k kVarA = kVarA0.a(mimeType, fileName);
        if (kVarA != null) {
            return new FileSystemFile(kVarA.f());
        }
        throw new s("file could not be created");
    }

    public final boolean b1() {
        if (T(c.READ)) {
            return a0().isDirectory();
        }
        return false;
    }

    public final long c1() throws o {
        M0(c.READ);
        N0();
        return p294uc.l.O(p294uc.l.J(p294uc.l.y(a0().g(), new Function1() { // from class: o9.g
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return Boolean.valueOf(FileSystemDirectory.V0((k) obj));
            }
        }), new Function1() { // from class: o9.h
            @Override // kotlin.jvm.functions.Function1
            public final Object c(Object obj) {
                return Long.valueOf(FileSystemDirectory.W0((k) obj));
            }
        }));
    }

    public final DirectoryInfo d1() throws o {
        N0();
        M0(c.READ);
        if (!a0().exists()) {
            return new DirectoryInfo(false, l.c(a0().f().toString()), null, null, null, null, null, 124, null);
        }
        String strC = l.c(a0().f().toString());
        List listL = a0().l();
        ArrayList arrayList = new ArrayList();
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            String fileName = ((k) it.next()).getFileName();
            if (fileName != null) {
                arrayList.add(fileName);
            }
        }
        return new DirectoryInfo(true, strC, arrayList, null, Long.valueOf(c1()), o0(), Y(), 8, null);
    }

    public final List e1() throws o {
        N0();
        M0(c.READ);
        List<k> listL = a0().l();
        ArrayList arrayList = new ArrayList(AbstractC1199u.w(listL, 10));
        for (k kVar : listL) {
            String string = kVar.f().toString();
            n.f(string, "toString(...)");
            Pair pairA = v.a("isDirectory", Boolean.valueOf(kVar.isDirectory()));
            if (!q.x(string, "/", false, 2, null)) {
                string = string + "/";
            }
            arrayList.add(O.l(pairA, v.a("uri", string)));
        }
        return arrayList;
    }

    public final boolean f1(CreateOptions options) {
        n.g(options, "options");
        return (a0().exists() && options.getIdempotent()) ? false : true;
    }

    public final void h1() {
    }
}
