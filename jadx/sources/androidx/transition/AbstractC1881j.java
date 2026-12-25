package androidx.transition;

import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.transition.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1881j {
    public static AbstractC1881j a(ViewGroup viewGroup) {
        android.support.v4.media.session.b.a(viewGroup.getTag(AbstractC1879h.f26143c));
        return null;
    }

    static void b(ViewGroup viewGroup, AbstractC1881j abstractC1881j) {
        viewGroup.setTag(AbstractC1879h.f26143c, abstractC1881j);
    }
}
