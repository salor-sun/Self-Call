package p064e6;

import Hc.C;
import Hc.x;
import Na.AbstractC1199u;
import Wc.AbstractC1568c;
import Wc.C1576k;
import Wc.InterfaceC1574i;
import Wc.a0;
import Xa.c;
import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.List;
import java.util.ListIterator;
import java.util.zip.GZIPOutputStream;
import p026bb.n;
import p308vc.C3086d;
import p308vc.o;
import p308vc.q;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f34602a = new k();

    public static final class a extends C {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ x f34603b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InputStream f34604c;

        a(x xVar, InputStream inputStream) {
            this.f34603b = xVar;
            this.f34604c = inputStream;
        }

        @Override // Hc.C
        public long a() {
            try {
                return this.f34604c.available();
            } catch (IOException unused) {
                return 0L;
            }
        }

        @Override // Hc.C
        public x b() {
            return this.f34603b;
        }

        @Override // Hc.C
        public void f(InterfaceC1574i interfaceC1574i) {
            n.g(interfaceC1574i, "sink");
            a0 a0VarE = null;
            try {
                a0VarE = AbstractC1568c.a().e(this.f34604c);
                interfaceC1574i.K(a0VarE);
            } finally {
                if (a0VarE != null) {
                    k.f34602a.b(a0VarE);
                }
            }
        }
    }

    private k() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(a0 a0Var) {
        try {
            a0Var.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final C c(x xVar, InputStream inputStream) {
        n.g(inputStream, "inputStream");
        return new a(xVar, inputStream);
    }

    public static final C d(x xVar, String str) {
        n.g(str, "body");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            byte[] bytes = str.getBytes(C3086d.f44783b);
            n.f(bytes, "getBytes(...)");
            gZIPOutputStream.write(bytes);
            gZIPOutputStream.close();
            C.a aVar = C.f6795a;
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            n.f(byteArray, "toByteArray(...)");
            return C.a.i(aVar, xVar, byteArray, 0, 0, 12, null);
        } catch (IOException unused) {
            return null;
        }
    }

    public static final g e(C c10, f fVar) {
        n.g(c10, "requestBody");
        n.g(fVar, "listener");
        return new g(c10, fVar);
    }

    private final InputStream f(Context context, Uri uri) throws IOException {
        File fileCreateTempFile = File.createTempFile("RequestBodyUtil", "temp", context.getApplicationContext().getCacheDir());
        fileCreateTempFile.deleteOnExit();
        URL url = new URL(uri.toString());
        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
        try {
            InputStream inputStreamOpenStream = url.openStream();
            try {
                ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(inputStreamOpenStream);
                try {
                    fileOutputStream.getChannel().transferFrom(readableByteChannelNewChannel, 0L, Long.MAX_VALUE);
                    FileInputStream fileInputStream = new FileInputStream(fileCreateTempFile);
                    c.a(readableByteChannelNewChannel, null);
                    c.a(inputStreamOpenStream, null);
                    c.a(fileOutputStream, null);
                    return fileInputStream;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        c.a(readableByteChannelNewChannel, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    c.a(inputStreamOpenStream, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                c.a(fileOutputStream, th5);
                throw th6;
            }
        }
    }

    public static final C g(String str) {
        n.g(str, "method");
        int iHashCode = str.hashCode();
        if (iHashCode == 79599 ? str.equals("PUT") : iHashCode == 2461856 ? str.equals("POST") : iHashCode == 75900968 && str.equals("PATCH")) {
            return C.f6795a.a(null, C1576k.f18364u);
        }
        return null;
    }

    public static final InputStream h(Context context, String str) {
        List listL;
        n.g(context, "context");
        n.g(str, "fileContentUriStr");
        try {
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            if (scheme != null && q.N(scheme, "http", false, 2, null)) {
                k kVar = f34602a;
                n.d(uri);
                return kVar.f(context, uri);
            }
            if (!q.N(str, "data:", false, 2, null)) {
                return context.getContentResolver().openInputStream(uri);
            }
            List listF = new o(",").f(str, 0);
            if (listF.isEmpty()) {
                listL = AbstractC1199u.l();
            } else {
                ListIterator listIterator = listF.listIterator(listF.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        listL = AbstractC1199u.O0(listF, listIterator.nextIndex() + 1);
                    }
                }
                listL = AbstractC1199u.l();
            }
            return new ByteArrayInputStream(Base64.decode(((String[]) listL.toArray(new String[0]))[1], 0));
        } catch (Exception e10) {
            p146k4.a.n("ReactNative", "Could not retrieve file for contentUri " + str, e10);
            return null;
        }
    }

    public static final boolean i(String str) {
        return q.y("gzip", str, true);
    }
}
