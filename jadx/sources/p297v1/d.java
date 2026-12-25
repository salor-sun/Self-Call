package p297v1;

import android.view.ViewGroup;
import androidx.fragment.app.i;
import p026bb.n;

/* JADX INFO: loaded from: classes.dex */
public final class d extends g {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ViewGroup f44551r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i iVar, ViewGroup viewGroup) {
        super(iVar, "Attempting to use <fragment> tag to add fragment " + iVar + " to container " + viewGroup);
        n.g(iVar, "fragment");
        this.f44551r = viewGroup;
    }
}
