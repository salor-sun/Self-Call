package I1;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class k extends IOException {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f7401q;

    public k(int i10) {
        this.f7401q = i10;
    }

    public static boolean a(IOException iOException) {
        for (Throwable cause = iOException; cause != null; cause = cause.getCause()) {
            if ((cause instanceof k) && ((k) cause).f7401q == 2008) {
                return true;
            }
        }
        return false;
    }

    public k(Throwable th, int i10) {
        super(th);
        this.f7401q = i10;
    }

    public k(String str, int i10) {
        super(str);
        this.f7401q = i10;
    }

    public k(String str, Throwable th, int i10) {
        super(str, th);
        this.f7401q = i10;
    }
}
