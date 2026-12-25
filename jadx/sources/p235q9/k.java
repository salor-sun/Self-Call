package p235q9;

import L9.c;
import android.net.Uri;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import p294uc.i;

/* JADX INFO: loaded from: classes2.dex */
public interface k {
    k a(String str, String str2);

    boolean delete();

    boolean exists();

    Uri f();

    i g();

    Long getCreationTime();

    String getFileName();

    String getType();

    Uri h(c cVar);

    boolean isDirectory();

    boolean isFile();

    k j(String str);

    List l();

    long length();

    boolean m();

    Long n();

    OutputStream p();

    InputStream q();
}
