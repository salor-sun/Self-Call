package D1;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class J extends IOException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f2926q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f2927r;

    protected J(String str, Throwable th, boolean z10, int i10) {
        super(str, th);
        this.f2926q = z10;
        this.f2927r = i10;
    }

    public static J a(String str, Throwable th) {
        return new J(str, th, true, 1);
    }

    public static J b(String str, Throwable th) {
        return new J(str, th, true, 0);
    }

    public static J c(String str, Throwable th) {
        return new J(str, th, true, 4);
    }

    public static J d(String str) {
        return new J(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str;
        String message = super.getMessage();
        StringBuilder sb2 = new StringBuilder();
        if (message != null) {
            str = message + " ";
        } else {
            str = "";
        }
        sb2.append(str);
        sb2.append("{contentIsMalformed=");
        sb2.append(this.f2926q);
        sb2.append(", dataType=");
        sb2.append(this.f2927r);
        sb2.append("}");
        return sb2.toString();
    }
}
