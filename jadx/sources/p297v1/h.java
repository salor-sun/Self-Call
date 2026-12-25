package p297v1;

import android.view.ViewGroup;
import androidx.fragment.app.i;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class h extends g {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ViewGroup f44553r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, ViewGroup viewGroup) {
        super(iVar, "Attempting to add fragment " + iVar + " to container " + viewGroup + " which is not a FragmentContainerView");
        n.g(iVar, "fragment");
        n.g(viewGroup, "container");
        this.f44553r = viewGroup;
    }
}
