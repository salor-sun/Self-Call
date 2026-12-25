package A9;

import expo.modules.image.ExpoImageViewWrapper;
import expo.modules.image.records.ImageProgressEvent;
import java.lang.ref.WeakReference;
import p026bb.n;
import p064e6.f;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f472a;

    public b(WeakReference weakReference) {
        n.g(weakReference, "expoImageViewWrapper");
        this.f472a = weakReference;
    }

    @Override // p064e6.f
    public void a(long j10, long j11, boolean z10) {
        ExpoImageViewWrapper expoImageViewWrapper;
        p110ha.b onProgress$expo_image_release;
        if (j11 <= 0 || z10 || (expoImageViewWrapper = (ExpoImageViewWrapper) this.f472a.get()) == null || (onProgress$expo_image_release = expoImageViewWrapper.getOnProgress$expo_image_release()) == null) {
            return;
        }
        onProgress$expo_image_release.c(new ImageProgressEvent((int) j10, (int) j11));
    }
}
