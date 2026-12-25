package p350yc;

import Cc.r;
import android.os.Looper;
import java.util.List;
import p336xc.G0;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements r {
    @Override // Cc.r
    public String a() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // Cc.r
    public G0 b(List list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new e(g.a(mainLooper, true), null, 2, null);
        }
        throw new IllegalStateException("The main looper is not available");
    }

    @Override // Cc.r
    public int c() {
        return 1073741823;
    }
}
