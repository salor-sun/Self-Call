package p219p7;

import com.google.android.gms.common.api.Status;
import p191n7.b;
import p191n7.g;

/* JADX INFO: renamed from: p7.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2795b {
    public static b a(Status status) {
        return status.d() ? new g(status) : new b(status);
    }
}
