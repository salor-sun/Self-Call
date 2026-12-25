package B2;

import D1.C0739v;
import D1.I;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
abstract class k {
    public static String a(C0739v c0739v) {
        String str = c0739v.f3357o;
        if (I.t(str)) {
            return "video/mp4";
        }
        if (I.o(str)) {
            return "audio/mp4";
        }
        if (!I.q(str)) {
            return "application/mp4";
        }
        if (Objects.equals(str, "image/heic")) {
            return "image/heif";
        }
        return Objects.equals(str, "image/avif") ? "image/avif" : "application/mp4";
    }

    public static String b(List list) {
        Iterator it = list.iterator();
        boolean z10 = false;
        String str = null;
        while (it.hasNext()) {
            String str2 = ((w) it.next()).f1234a.f1205g.f3357o;
            if (I.t(str2)) {
                return "video/mp4";
            }
            if (I.o(str2)) {
                z10 = true;
            } else if (I.q(str2)) {
                if (Objects.equals(str2, "image/heic")) {
                    str = "image/heif";
                } else if (Objects.equals(str2, "image/avif")) {
                    str = "image/avif";
                }
            }
        }
        if (z10) {
            return "audio/mp4";
        }
        return str != null ? str : "application/mp4";
    }
}
