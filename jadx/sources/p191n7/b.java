package p191n7;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public class b extends Exception {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final Status f39703q;

    public b(Status status) {
        int iB = status.b();
        String strC = status.c() != null ? status.c() : "";
        StringBuilder sb2 = new StringBuilder(String.valueOf(iB).length() + 2 + String.valueOf(strC).length());
        sb2.append(iB);
        sb2.append(": ");
        sb2.append(strC);
        super(sb2.toString());
        this.f39703q = status;
    }

    public Status a() {
        return this.f39703q;
    }
}
