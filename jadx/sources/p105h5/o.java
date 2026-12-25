package p105h5;

import android.app.ActivityManager;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.concurrent.TimeUnit;
import p132j4.n;

/* JADX INFO: loaded from: classes.dex */
public class o implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f37151b = TimeUnit.MINUTES.toMillis(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ActivityManager f37152a;

    public o(ActivityManager activityManager) {
        this.f37152a = activityManager;
    }

    private int b() {
        int iMin = Math.min(this.f37152a.getMemoryClass() * 1048576, Integer.MAX_VALUE);
        if (iMin < 33554432) {
            return 4194304;
        }
        if (iMin < 67108864) {
            return 6291456;
        }
        return iMin / 4;
    }

    @Override // p132j4.n
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public y get() {
        return new y(b(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, f37151b);
    }
}
