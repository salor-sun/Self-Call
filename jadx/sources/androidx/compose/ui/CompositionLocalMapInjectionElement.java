package androidx.compose.ui;

import G.I;
import com.swmansion.reanimated.BuildConfig;
import kotlin.Metadata;
import p026bb.n;
import p198o0.X;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/CompositionLocalMapInjectionElement;", "Lo0/X;", "Landroidx/compose/ui/d;", "LG/I;", "map", "<init>", "(LG/I;)V", "g", "()Landroidx/compose/ui/d;", "node", "LMa/D;", "h", "(Landroidx/compose/ui/d;)V", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "LG/I;", "getMap", "()LG/I;", "ui_release"}, k = 1, mv = {2, BuildConfig.EXOPACKAGE_FLAGS, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class CompositionLocalMapInjectionElement extends X {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final I map;

    public CompositionLocalMapInjectionElement(I i10) {
        this.map = i10;
    }

    public boolean equals(Object other) {
        return (other instanceof CompositionLocalMapInjectionElement) && n.c(((CompositionLocalMapInjectionElement) other).map, this.map);
    }

    @Override // p198o0.X
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public d e() {
        return new d(this.map);
    }

    @Override // p198o0.X
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void f(d node) {
        node.M1(this.map);
    }

    public int hashCode() {
        return this.map.hashCode();
    }
}
