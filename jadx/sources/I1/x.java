package I1;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f7480a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map f7481b;

    public synchronized void a(Map map) {
        this.f7481b = null;
        this.f7480a.clear();
        this.f7480a.putAll(map);
    }

    public synchronized Map b() {
        try {
            if (this.f7481b == null) {
                this.f7481b = Collections.unmodifiableMap(new HashMap(this.f7480a));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f7481b;
    }
}
