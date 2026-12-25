package expo.modules.filesystem;

import H9.c;
import Ma.D;
import Xa.b;
import android.net.Uri;
import android.util.Base64;
import com.swmansion.reanimated.BuildConfig;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import p025ba.j;
import p026bb.n;
import p207o9.l;
import p207o9.p;
import p207o9.s;
import p235q9.k;
import p308vc.AbstractC3088f;
import p308vc.C3086d;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u0019J\r\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u0019J\r\u0010\u001c\u001a\u00020\u0015¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020!2\b\u0010\u000b\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#R\u0011\u0010'\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0017\u0010*\u001a\u00020\u000e8F¢\u0006\f\u0012\u0004\b)\u0010\b\u001a\u0004\b(\u0010\u0019R\u0013\u0010.\u001a\u0004\u0018\u00010+8F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0013\u00100\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b/\u0010\u0019¨\u00061"}, d2 = {"Lexpo/modules/filesystem/FileSystemFile;", "Lexpo/modules/filesystem/FileSystemPath;", "Landroid/net/Uri;", "uri", "<init>", "(Landroid/net/Uri;)V", "LMa/D;", "f1", "()V", "N0", "Lexpo/modules/filesystem/CreateOptions;", "options", "X0", "(Lexpo/modules/filesystem/CreateOptions;)V", "", "content", "h1", "(Ljava/lang/String;)V", "Lba/j;", "g1", "(Lba/j;)V", "", "write", "([B)V", "R0", "()Ljava/lang/String;", "e1", "V0", "W0", "()[B", "Q0", "()Landroid/net/Uri;", "Lexpo/modules/filesystem/InfoOptions;", "Lexpo/modules/filesystem/FileInfo;", "d1", "(Lexpo/modules/filesystem/InfoOptions;)Lexpo/modules/filesystem/FileInfo;", "", "Z0", "()Z", "exists", "a1", "getMd5$annotations", "md5", "", "b1", "()Ljava/lang/Long;", "size", "c1", "type", "expo-file-system_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class FileSystemFile extends FileSystemPath {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystemFile(Uri uri) {
        super(uri);
        n.g(uri, "uri");
    }

    public static /* synthetic */ void Y0(FileSystemFile fileSystemFile, CreateOptions createOptions, int i10, Object obj) throws p207o9.n, s {
        if ((i10 & 1) != 0) {
            createOptions = new CreateOptions(false, false, false, 7, null);
        }
        fileSystemFile.X0(createOptions);
    }

    @Override // expo.modules.filesystem.FileSystemPath
    public void N0() throws p207o9.n {
        M0(c.READ);
        if (a0().exists() && a0().isDirectory()) {
            throw new p207o9.n();
        }
    }

    public final Uri Q0() throws p207o9.n, p {
        N0();
        M0(c.READ);
        k kVarA0 = a0();
        L9.c cVarO = o();
        if (cVarO != null) {
            return kVarA0.h(cVarO);
        }
        throw new p();
    }

    public final String R0() {
        String string = a0().f().toString();
        n.f(string, "toString(...)");
        return q.x(string, "/", false, 2, null) ? q.j1(string, 1) : string;
    }

    public final String V0() throws p207o9.n, IOException {
        N0();
        M0(c.READ);
        InputStream inputStreamQ = a0().q();
        try {
            String strEncodeToString = Base64.encodeToString(b.c(inputStreamQ), 2);
            n.f(strEncodeToString, "encodeToString(...)");
            Xa.c.a(inputStreamQ, null);
            return strEncodeToString;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Xa.c.a(inputStreamQ, th);
                throw th2;
            }
        }
    }

    public final byte[] W0() throws p207o9.n, IOException {
        N0();
        M0(c.READ);
        InputStream inputStreamQ = a0().q();
        try {
            byte[] bArrC = b.c(inputStreamQ);
            Xa.c.a(inputStreamQ, null);
            return bArrC;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Xa.c.a(inputStreamQ, th);
                throw th2;
            }
        }
    }

    public final void X0(CreateOptions options) throws p207o9.n, s {
        File parentFile;
        n.g(options, "options");
        N0();
        M0(c.WRITE);
        G0(options);
        if (l.b(getUri())) {
            throw new s("create function does not work with SAF Uris, use `createDirectory` and `createFile` instead");
        }
        if (options.getOverwrite() && Z0()) {
            b0().delete();
        }
        if (options.getIntermediates() && (parentFile = b0().getParentFile()) != null) {
            parentFile.mkdirs();
        }
        if (!b0().createNewFile()) {
            throw new s("file already exists or could not be created");
        }
    }

    public final boolean Z0() {
        if (T(c.READ)) {
            return a0().isFile();
        }
        return false;
    }

    public final String a1() throws NoSuchAlgorithmException, IOException {
        M0(c.READ);
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        InputStream inputStreamQ = a0().q();
        try {
            byte[] bArrDigest = messageDigest.digest(b.c(inputStreamQ));
            n.d(bArrDigest);
            String strI = AbstractC3088f.i(bArrDigest, null, 1, null);
            Xa.c.a(inputStreamQ, null);
            return strI;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Xa.c.a(inputStreamQ, th);
                throw th2;
            }
        }
    }

    public final Long b1() {
        if (a0().exists()) {
            return Long.valueOf(a0().length());
        }
        return null;
    }

    public final String c1() {
        return a0().getType();
    }

    public final FileInfo d1(InfoOptions options) throws p207o9.n {
        N0();
        M0(c.READ);
        if (!a0().exists()) {
            return new FileInfo(false, l.c(a0().f().toString()), null, null, null, null, 60, null);
        }
        FileInfo fileInfo = new FileInfo(true, l.c(a0().f().toString()), null, b1(), o0(), Y(), 4, null);
        if (options != null && n.c(options.getMd5(), Boolean.TRUE)) {
            fileInfo.setMd5(a1());
        }
        return fileInfo;
    }

    public final String e1() throws p207o9.n, IOException {
        N0();
        M0(c.READ);
        InputStream inputStreamQ = a0().q();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamQ, C3086d.f44783b), 8192);
            try {
                String strC = Xa.s.c(bufferedReader);
                Xa.c.a(bufferedReader, null);
                Xa.c.a(inputStreamQ, null);
                return strC;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Xa.c.a(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                Xa.c.a(inputStreamQ, th3);
                throw th4;
            }
        }
    }

    public final void f1() {
    }

    public final void g1(j content) throws p207o9.n, IOException, s {
        n.g(content, "content");
        N0();
        M0(c.WRITE);
        if (!Z0()) {
            Y0(this, null, 1, null);
        }
        if (!l.b(getUri())) {
            FileOutputStream fileOutputStream = new FileOutputStream(b0());
            try {
                fileOutputStream.getChannel().write(content.toDirectBuffer());
                Xa.c.a(fileOutputStream, null);
                return;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Xa.c.a(fileOutputStream, th);
                    throw th2;
                }
            }
        }
        OutputStream outputStreamP = a0().p();
        try {
            byte[] bArr = new byte[content.getLength()];
            content.toDirectBuffer().get(bArr);
            outputStreamP.write(bArr);
            D d10 = D.f10906a;
            Xa.c.a(outputStreamP, null);
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                Xa.c.a(outputStreamP, th3);
                throw th4;
            }
        }
    }

    public final void h1(String content) throws p207o9.n, IOException, s {
        n.g(content, "content");
        N0();
        M0(c.WRITE);
        if (!Z0()) {
            Y0(this, null, 1, null);
        }
        OutputStream outputStreamP = a0().p();
        try {
            byte[] bytes = content.getBytes(C3086d.f44783b);
            n.f(bytes, "getBytes(...)");
            outputStreamP.write(bytes);
            D d10 = D.f10906a;
            Xa.c.a(outputStreamP, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                Xa.c.a(outputStreamP, th);
                throw th2;
            }
        }
    }

    public final void write(byte[] content) throws p207o9.n, IOException, s {
        n.g(content, "content");
        N0();
        M0(c.WRITE);
        if (!Z0()) {
            Y0(this, null, 1, null);
        }
        if (l.b(getUri())) {
            OutputStream outputStreamP = a0().p();
            try {
                outputStreamP.write(content);
                D d10 = D.f10906a;
                Xa.c.a(outputStreamP, null);
                return;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Xa.c.a(outputStreamP, th);
                    throw th2;
                }
            }
        }
        FileOutputStream fileOutputStream = new FileOutputStream(b0());
        try {
            fileOutputStream.write(content);
            D d11 = D.f10906a;
            Xa.c.a(fileOutputStream, null);
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                Xa.c.a(fileOutputStream, th3);
                throw th4;
            }
        }
    }
}
