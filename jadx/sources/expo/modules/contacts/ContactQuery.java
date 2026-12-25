package expo.modules.contacts;

import Z8.n;
import Z9.b;
import Z9.c;
import com.swmansion.reanimated.BuildConfig;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010 \n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\n\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\bR&\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0014\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u001a\u0010\u0017R(\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b!\u0010\u0003\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lexpo/modules/contacts/ContactQuery;", "LZ9/c;", "<init>", "()V", "", "pageSize", "I", "getPageSize", "()I", "getPageSize$annotations", "pageOffset", "getPageOffset", "getPageOffset$annotations", "", "", "fields", "Ljava/util/Set;", "getFields", "()Ljava/util/Set;", "getFields$annotations", "sort", "Ljava/lang/String;", "getSort", "()Ljava/lang/String;", "getSort$annotations", "name", "getName", "getName$annotations", "", "id", "Ljava/util/List;", "getId", "()Ljava/util/List;", "getId$annotations", "expo-contacts_release"}, k = 1, mv = {2, 1, BuildConfig.EXOPACKAGE_FLAGS}, xi = 48)
public final class ContactQuery implements c {
    private final Set<String> fields = n.f19656a;
    private final List<String> id;
    private final String name;
    private final int pageOffset;
    private final int pageSize;
    private final String sort;

    @b
    public static /* synthetic */ void getFields$annotations() {
    }

    @b
    public static /* synthetic */ void getId$annotations() {
    }

    @b
    public static /* synthetic */ void getName$annotations() {
    }

    @b
    public static /* synthetic */ void getPageOffset$annotations() {
    }

    @b
    public static /* synthetic */ void getPageSize$annotations() {
    }

    @b
    public static /* synthetic */ void getSort$annotations() {
    }

    public final Set<String> getFields() {
        return this.fields;
    }

    public final List<String> getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getPageOffset() {
        return this.pageOffset;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public final String getSort() {
        return this.sort;
    }
}
