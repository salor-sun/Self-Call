package expo.modules.medialibrary;

import Z9.b;
import Z9.c;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.swmansion.reanimated.BuildConfig;
import java.util.List;
import kotlin.Metadata;
import p026bb.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJv\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0013J\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010'\u0012\u0004\b)\u0010*\u001a\u0004\b(\u0010\u0011R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010+\u0012\u0004\b-\u0010*\u001a\u0004\b,\u0010\u0013R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010+\u0012\u0004\b/\u0010*\u001a\u0004\b.\u0010\u0013R&\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u00100\u0012\u0004\b2\u0010*\u001a\u0004\b1\u0010\u0016R&\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u00100\u0012\u0004\b4\u0010*\u001a\u0004\b3\u0010\u0016R\"\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u00105\u0012\u0004\b7\u0010*\u001a\u0004\b6\u0010\u0019R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000b\u00105\u0012\u0004\b9\u0010*\u001a\u0004\b8\u0010\u0019R\"\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010:\u0012\u0004\b<\u0010*\u001a\u0004\b;\u0010\u001c¨\u0006="}, d2 = {"Lexpo/modules/medialibrary/AssetsOptions;", "LZ9/c;", "", "first", "", "after", "album", "", "sortBy", "mediaType", "createdAfter", "createdBefore", "", "resolveWithFullInfo", "<init>", "(DLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;)V", "component1", "()D", "component2", "()Ljava/lang/String;", "component3", "component4", "()Ljava/util/List;", "component5", "component6", "()Ljava/lang/Double;", "component7", "component8", "()Ljava/lang/Boolean;", "copy", "(DLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;)Lexpo/modules/medialibrary/AssetsOptions;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "D", "getFirst", "getFirst$annotations", "()V", "Ljava/lang/String;", "getAfter", "getAfter$annotations", "getAlbum", "getAlbum$annotations", "Ljava/util/List;", "getSortBy", "getSortBy$annotations", "getMediaType", "getMediaType$annotations", "Ljava/lang/Double;", "getCreatedAfter", "getCreatedAfter$annotations", "getCreatedBefore", "getCreatedBefore$annotations", "Ljava/lang/Boolean;", "getResolveWithFullInfo", "getResolveWithFullInfo$annotations", "expo-media-library_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final /* data */ class AssetsOptions implements c {
    private final String after;
    private final String album;
    private final Double createdAfter;
    private final Double createdBefore;
    private final double first;
    private final List<String> mediaType;
    private final Boolean resolveWithFullInfo;
    private final List<String> sortBy;

    public AssetsOptions(double d10, String str, String str2, List<String> list, List<String> list2, Double d11, Double d12, Boolean bool) {
        n.g(list, "sortBy");
        n.g(list2, "mediaType");
        this.first = d10;
        this.after = str;
        this.album = str2;
        this.sortBy = list;
        this.mediaType = list2;
        this.createdAfter = d11;
        this.createdBefore = d12;
        this.resolveWithFullInfo = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AssetsOptions copy$default(AssetsOptions assetsOptions, double d10, String str, String str2, List list, List list2, Double d11, Double d12, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = assetsOptions.first;
        }
        double d13 = d10;
        if ((i10 & 2) != 0) {
            str = assetsOptions.after;
        }
        String str3 = str;
        if ((i10 & 4) != 0) {
            str2 = assetsOptions.album;
        }
        String str4 = str2;
        if ((i10 & 8) != 0) {
            list = assetsOptions.sortBy;
        }
        return assetsOptions.copy(d13, str3, str4, list, (i10 & 16) != 0 ? assetsOptions.mediaType : list2, (i10 & 32) != 0 ? assetsOptions.createdAfter : d11, (i10 & 64) != 0 ? assetsOptions.createdBefore : d12, (i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? assetsOptions.resolveWithFullInfo : bool);
    }

    @b
    public static /* synthetic */ void getAfter$annotations() {
    }

    @b
    public static /* synthetic */ void getAlbum$annotations() {
    }

    @b
    public static /* synthetic */ void getCreatedAfter$annotations() {
    }

    @b
    public static /* synthetic */ void getCreatedBefore$annotations() {
    }

    @b
    public static /* synthetic */ void getFirst$annotations() {
    }

    @b
    public static /* synthetic */ void getMediaType$annotations() {
    }

    @b
    public static /* synthetic */ void getResolveWithFullInfo$annotations() {
    }

    @b
    public static /* synthetic */ void getSortBy$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getFirst() {
        return this.first;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAfter() {
        return this.after;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAlbum() {
        return this.album;
    }

    public final List<String> component4() {
        return this.sortBy;
    }

    public final List<String> component5() {
        return this.mediaType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getCreatedAfter() {
        return this.createdAfter;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getCreatedBefore() {
        return this.createdBefore;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getResolveWithFullInfo() {
        return this.resolveWithFullInfo;
    }

    public final AssetsOptions copy(double first, String after, String album, List<String> sortBy, List<String> mediaType, Double createdAfter, Double createdBefore, Boolean resolveWithFullInfo) {
        n.g(sortBy, "sortBy");
        n.g(mediaType, "mediaType");
        return new AssetsOptions(first, after, album, sortBy, mediaType, createdAfter, createdBefore, resolveWithFullInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssetsOptions)) {
            return false;
        }
        AssetsOptions assetsOptions = (AssetsOptions) other;
        return Double.compare(this.first, assetsOptions.first) == 0 && n.c(this.after, assetsOptions.after) && n.c(this.album, assetsOptions.album) && n.c(this.sortBy, assetsOptions.sortBy) && n.c(this.mediaType, assetsOptions.mediaType) && n.c(this.createdAfter, assetsOptions.createdAfter) && n.c(this.createdBefore, assetsOptions.createdBefore) && n.c(this.resolveWithFullInfo, assetsOptions.resolveWithFullInfo);
    }

    public final String getAfter() {
        return this.after;
    }

    public final String getAlbum() {
        return this.album;
    }

    public final Double getCreatedAfter() {
        return this.createdAfter;
    }

    public final Double getCreatedBefore() {
        return this.createdBefore;
    }

    public final double getFirst() {
        return this.first;
    }

    public final List<String> getMediaType() {
        return this.mediaType;
    }

    public final Boolean getResolveWithFullInfo() {
        return this.resolveWithFullInfo;
    }

    public final List<String> getSortBy() {
        return this.sortBy;
    }

    public int hashCode() {
        int iHashCode = Double.hashCode(this.first) * 31;
        String str = this.after;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.album;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.sortBy.hashCode()) * 31) + this.mediaType.hashCode()) * 31;
        Double d10 = this.createdAfter;
        int iHashCode4 = (iHashCode3 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.createdBefore;
        int iHashCode5 = (iHashCode4 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Boolean bool = this.resolveWithFullInfo;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "AssetsOptions(first=" + this.first + ", after=" + this.after + ", album=" + this.album + ", sortBy=" + this.sortBy + ", mediaType=" + this.mediaType + ", createdAfter=" + this.createdAfter + ", createdBefore=" + this.createdBefore + ", resolveWithFullInfo=" + this.resolveWithFullInfo + ")";
    }
}
