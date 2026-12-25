package expo.modules.filesystem;

import H9.b;
import H9.c;
import Xa.j;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.swmansion.reanimated.BuildConfig;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.io.File;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.EnumSet;
import kotlin.Metadata;
import p026bb.n;
import p207o9.l;
import p207o9.m;
import p207o9.s;
import p207o9.t;
import p235q9.a;
import p235q9.h;
import p235q9.i;
import p235q9.k;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0000¢\u0006\u0004\b \u0010\u001fJ\u0015\u0010!\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010\u0005R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0011\u0010.\u001a\u00020(8F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0011\u00101\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b/\u00100R\u0013\u00105\u001a\u0004\u0018\u0001028F¢\u0006\u0006\u001a\u0004\b3\u00104R\u0013\u00107\u001a\u0004\u0018\u0001028F¢\u0006\u0006\u001a\u0004\b6\u00104¨\u00068"}, d2 = {"Lexpo/modules/filesystem/FileSystemPath;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "Landroid/net/Uri;", "uri", "<init>", "(Landroid/net/Uri;)V", "", "newName", "B0", "(Ljava/lang/String;)Landroid/net/Uri;", "LMa/D;", "W", "()V", "N0", "destination", "Ljava/io/File;", "p0", "(Lexpo/modules/filesystem/FileSystemPath;)Ljava/io/File;", "LH9/c;", "permission", "M0", "(LH9/c;)V", "", "T", "(LH9/c;)Z", "Lexpo/modules/filesystem/CreateOptions;", "options", "G0", "(Lexpo/modules/filesystem/CreateOptions;)V", "to", "U", "(Lexpo/modules/filesystem/FileSystemPath;)V", "v0", "x0", "(Ljava/lang/String;)V", "s", "Landroid/net/Uri;", "r0", "()Landroid/net/Uri;", "setUri", "Lq9/k;", "t", "Lq9/k;", "fileAdapter", "a0", "()Lq9/k;", "file", "b0", "()Ljava/io/File;", "javaFile", "", "o0", "()Ljava/lang/Long;", "modificationTime", "Y", "creationTime", "expo-file-system_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public abstract class FileSystemPath extends SharedObject {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private Uri uri;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private k fileAdapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystemPath(Uri uri) {
        super(null, 1, null);
        n.g(uri, "uri");
        this.uri = uri;
    }

    private final Uri B0(String newName) {
        String string = this.uri.toString();
        n.f(string, "toString(...)");
        String strSubstring = string.substring(0, q.l0(q.g1(string, '/'), '/', 0, false, 6, null) + 1);
        n.f(strSubstring, "substring(...)");
        String string2 = Uri.withAppendedPath(Uri.parse(strSubstring), newName).toString();
        n.f(string2, "toString(...)");
        if (this instanceof FileSystemDirectory) {
            string2 = string2 + "/";
        }
        Uri uri = Uri.parse(string2);
        n.f(uri, "parse(...)");
        return uri;
    }

    public final void G0(CreateOptions options) {
        n.g(options, "options");
        if (!options.getOverwrite() && a0().exists()) {
            throw new s("it already exists");
        }
    }

    public final void M0(c permission) {
        n.g(permission, "permission");
        if (!T(permission)) {
            throw new m(permission);
        }
    }

    public abstract void N0();

    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    public final boolean T(c permission) {
        EnumSet enumSetNoneOf;
        b bVarQ;
        n.g(permission, "permission");
        if (l.b(this.uri) || l.a(this.uri)) {
            return true;
        }
        L9.c cVarO = o();
        if (cVarO == null || (bVarQ = cVarO.q()) == null) {
            enumSetNoneOf = EnumSet.noneOf(c.class);
        } else {
            L9.c cVarO2 = o();
            enumSetNoneOf = bVarQ.a(cVarO2 != null ? cVarO2.y() : null, b0().getPath());
            if (enumSetNoneOf == null) {
                enumSetNoneOf = EnumSet.noneOf(c.class);
            }
        }
        return enumSetNoneOf.contains(permission);
    }

    public final void U(FileSystemPath to) {
        n.g(to, "to");
        N0();
        to.N0();
        M0(c.READ);
        to.M0(c.WRITE);
        j.h(b0(), p0(to), false, null, 6, null);
    }

    public final void W() throws t {
        M0(c.WRITE);
        if (!a0().exists()) {
            throw new t("uri '" + a0().f() + "' does not exist");
        }
        if (a0().isDirectory()) {
            if (a0().m()) {
                return;
            }
            throw new t("failed to delete '" + a0().f() + "'");
        }
        if (a0().delete()) {
            return;
        }
        throw new t("failed to delete '" + a0().f() + "'");
    }

    public final Long Y() {
        return a0().getCreationTime();
    }

    public final k a0() {
        k hVar;
        Context contextY;
        Context contextY2;
        k kVar = this.fileAdapter;
        if (n.c(kVar != null ? kVar.f() : null, this.uri)) {
            return kVar;
        }
        if (l.b(this.uri)) {
            L9.c cVarO = o();
            if (cVarO == null || (contextY2 = cVarO.y()) == null) {
                throw new Exception("No context");
            }
            hVar = new i(contextY2, this.uri);
        } else if (l.a(this.uri)) {
            L9.c cVarO2 = o();
            if (cVarO2 == null || (contextY = cVarO2.y()) == null) {
                throw new Exception("No context");
            }
            hVar = new a(contextY, this.uri);
        } else {
            hVar = new h(this.uri);
        }
        this.fileAdapter = hVar;
        return hVar;
    }

    public final File b0() throws Exception {
        if (!l.b(this.uri)) {
            Object objA0 = a0();
            n.e(objA0, "null cannot be cast to non-null type java.io.File");
            return (File) objA0;
        }
        throw new Exception("This method cannot be used with content URIs: " + this.uri);
    }

    public final Long o0() {
        N0();
        return a0().n();
    }

    public final File p0(FileSystemPath destination) throws p207o9.c, p207o9.a {
        n.g(destination, "destination");
        if (!(destination instanceof FileSystemDirectory)) {
            if (!(this instanceof FileSystemFile)) {
                throw new p207o9.a();
            }
            File parentFile = destination.b0().getParentFile();
            if (parentFile == null || !parentFile.exists()) {
                throw new p207o9.c();
            }
            return destination.b0();
        }
        if (this instanceof FileSystemFile) {
            if (((FileSystemDirectory) destination).b1()) {
                return new File(destination.b0(), b0().getName());
            }
            throw new p207o9.c();
        }
        if (((FileSystemDirectory) destination).b1()) {
            return new File(destination.b0(), b0().getName());
        }
        File parentFile2 = destination.b0().getParentFile();
        if (parentFile2 == null || !parentFile2.exists()) {
            throw new p207o9.c();
        }
        return destination.b0();
    }

    /* JADX INFO: renamed from: r0, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    public final void v0(FileSystemPath to) throws p207o9.c, p207o9.a {
        n.g(to, "to");
        N0();
        to.N0();
        c cVar = c.WRITE;
        M0(cVar);
        to.M0(cVar);
        if (Build.VERSION.SDK_INT < 26) {
            j.k(b0(), p0(to), false, 0, 6, null);
            b0().delete();
            this.uri = Uri.fromFile(p0(to));
            return;
        }
        File fileP0 = p0(to);
        Path path = b0().toPath();
        n.f(path, "toPath(...)");
        Path path2 = fileP0.toPath();
        n.f(path2, "toPath(...)");
        n.f(Files.move(path, path2, (CopyOption[]) Arrays.copyOf(new CopyOption[0], 0)), "move(...)");
        this.uri = Uri.fromFile(fileP0);
    }

    public final void x0(String newName) throws IOException, s {
        n.g(newName, "newName");
        N0();
        M0(c.WRITE);
        l.d(newName);
        File parentFile = b0().getParentFile();
        if (parentFile == null) {
            throw new s("parent directory does not exist");
        }
        String canonicalPath = parentFile.getCanonicalPath();
        File file = new File(parentFile, newName);
        File parentFile2 = file.getCanonicalFile().getParentFile();
        if (!n.c(parentFile2 != null ? parentFile2.getCanonicalPath() : null, canonicalPath)) {
            throw new s("child path escapes parent directory");
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Path path = b0().toPath();
            n.f(path, "toPath(...)");
            Path path2 = file.toPath();
            n.f(path2, "toPath(...)");
            n.f(Files.move(path, path2, (CopyOption[]) Arrays.copyOf(new CopyOption[0], 0)), "move(...)");
        } else {
            j.k(b0(), file, false, 0, 6, null);
            b0().delete();
        }
        this.uri = B0(newName);
    }
}
