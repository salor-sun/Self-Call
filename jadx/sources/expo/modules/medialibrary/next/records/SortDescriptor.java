package expo.modules.medialibrary.next.records;

import Z9.b;
import Z9.c;
import com.swmansion.reanimated.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ&\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0011\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u0019\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001a\u0010\fR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u001d\u0012\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u001e\u0010\u000e¨\u0006 "}, d2 = {"Lexpo/modules/medialibrary/next/records/SortDescriptor;", "LZ9/c;", "Lexpo/modules/medialibrary/next/records/AssetField;", "key", "", "ascending", "<init>", "(Lexpo/modules/medialibrary/next/records/AssetField;Ljava/lang/Boolean;)V", "", "toMediaStoreQueryString", "()Ljava/lang/String;", "component1", "()Lexpo/modules/medialibrary/next/records/AssetField;", "component2", "()Ljava/lang/Boolean;", "copy", "(Lexpo/modules/medialibrary/next/records/AssetField;Ljava/lang/Boolean;)Lexpo/modules/medialibrary/next/records/SortDescriptor;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lexpo/modules/medialibrary/next/records/AssetField;", "getKey", "getKey$annotations", "()V", "Ljava/lang/Boolean;", "getAscending", "getAscending$annotations", "expo-media-library_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final /* data */ class SortDescriptor implements c {
    private final Boolean ascending;
    private final AssetField key;

    public SortDescriptor(AssetField assetField, Boolean bool) {
        n.g(assetField, "key");
        this.key = assetField;
        this.ascending = bool;
    }

    public static /* synthetic */ SortDescriptor copy$default(SortDescriptor sortDescriptor, AssetField assetField, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            assetField = sortDescriptor.key;
        }
        if ((i10 & 2) != 0) {
            bool = sortDescriptor.ascending;
        }
        return sortDescriptor.copy(assetField, bool);
    }

    @b
    public static /* synthetic */ void getAscending$annotations() {
    }

    @b
    public static /* synthetic */ void getKey$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AssetField getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getAscending() {
        return this.ascending;
    }

    public final SortDescriptor copy(AssetField key, Boolean ascending) {
        n.g(key, "key");
        return new SortDescriptor(key, ascending);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SortDescriptor)) {
            return false;
        }
        SortDescriptor sortDescriptor = (SortDescriptor) other;
        return this.key == sortDescriptor.key && n.c(this.ascending, sortDescriptor.ascending);
    }

    public final Boolean getAscending() {
        return this.ascending;
    }

    public final AssetField getKey() {
        return this.key;
    }

    public int hashCode() {
        int iHashCode = this.key.hashCode() * 31;
        Boolean bool = this.ascending;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final String toMediaStoreQueryString() {
        Boolean bool = this.ascending;
        String str = bool != null ? bool.booleanValue() : true ? "ASC" : "DESC";
        return this.key.toMediaStoreColumn() + " " + str;
    }

    public String toString() {
        return "SortDescriptor(key=" + this.key + ", ascending=" + this.ascending + ")";
    }

    public /* synthetic */ SortDescriptor(AssetField assetField, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(assetField, (i10 & 2) != 0 ? Boolean.TRUE : bool);
    }
}
