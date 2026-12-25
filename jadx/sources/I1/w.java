package I1;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class w extends u {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f7476t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f7477u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Map f7478v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final byte[] f7479w;

    public w(int i10, String str, IOException iOException, Map map, n nVar, byte[] bArr) {
        super("Response code: " + i10, iOException, nVar, 2004, 1);
        this.f7476t = i10;
        this.f7477u = str;
        this.f7478v = map;
        this.f7479w = bArr;
    }
}
