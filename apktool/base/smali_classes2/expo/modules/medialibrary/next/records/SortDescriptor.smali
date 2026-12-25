.class public final Lexpo/modules/medialibrary/next/records/SortDescriptor;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ9/c;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\t\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u000b\u0008\u0086\u0008\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\r\u0010\u000eJ&\u0010\u000f\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u00c6\u0001\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0008H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0011\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u0012H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00042\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u00d6\u0003\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0003\u0010\u0019\u0012\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001a\u0010\u000cR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010\u001d\u0012\u0004\u0008\u001f\u0010\u001c\u001a\u0004\u0008\u001e\u0010\u000e\u00a8\u0006 "
    }
    d2 = {
        "Lexpo/modules/medialibrary/next/records/SortDescriptor;",
        "LZ9/c;",
        "Lexpo/modules/medialibrary/next/records/AssetField;",
        "key",
        "",
        "ascending",
        "<init>",
        "(Lexpo/modules/medialibrary/next/records/AssetField;Ljava/lang/Boolean;)V",
        "",
        "toMediaStoreQueryString",
        "()Ljava/lang/String;",
        "component1",
        "()Lexpo/modules/medialibrary/next/records/AssetField;",
        "component2",
        "()Ljava/lang/Boolean;",
        "copy",
        "(Lexpo/modules/medialibrary/next/records/AssetField;Ljava/lang/Boolean;)Lexpo/modules/medialibrary/next/records/SortDescriptor;",
        "toString",
        "",
        "hashCode",
        "()I",
        "",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Lexpo/modules/medialibrary/next/records/AssetField;",
        "getKey",
        "getKey$annotations",
        "()V",
        "Ljava/lang/Boolean;",
        "getAscending",
        "getAscending$annotations",
        "expo-media-library_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final ascending:Ljava/lang/Boolean;

.field private final key:Lexpo/modules/medialibrary/next/records/AssetField;


# direct methods
.method public constructor <init>(Lexpo/modules/medialibrary/next/records/AssetField;Ljava/lang/Boolean;)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lexpo/modules/medialibrary/next/records/SortDescriptor;->key:Lexpo/modules/medialibrary/next/records/AssetField;

    .line 3
    iput-object p2, p0, Lexpo/modules/medialibrary/next/records/SortDescriptor;->ascending:Ljava/lang/Boolean;

    return-void
.end method

.method public synthetic constructor <init>(Lexpo/modules/medialibrary/next/records/AssetField;Ljava/lang/Boolean;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 4
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 5
    :cond_0
    invoke-direct {p0, p1, p2}, Lexpo/modules/medialibrary/next/records/SortDescriptor;-><init>(Lexpo/modules/medialibrary/next/records/AssetField;Ljava/lang/Boolean;)V

    return-void
.end method

.method public static synthetic copy$default(Lexpo/modules/medialibrary/next/records/SortDescriptor;Lexpo/modules/medialibrary/next/records/AssetField;Ljava/lang/Boolean;ILjava/lang/Object;)Lexpo/modules/medialibrary/next/records/SortDescriptor;
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    iget-object p1, p0, Lexpo/modules/medialibrary/next/records/SortDescriptor;->key:Lexpo/modules/medialibrary/next/records/AssetField;

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    iget-object p2, p0, Lexpo/modules/medialibrary/next/records/SortDescriptor;->ascending:Ljava/lang/Boolean;

    :cond_1
    invoke-virtual {p0, p1, p2}, Lexpo/modules/medialibrary/next/records/SortDescriptor;->copy(Lexpo/modules/medialibrary/next/records/AssetField;Ljava/lang/Boolean;)Lexpo/modules/medialibrary/next/records/SortDescriptor;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic getAscending$annotations()V
    .locals 0
    .annotation runtime LZ9/b;
    .end annotation

    return-void
.end method

.method public static synthetic getKey$annotations()V
    .locals 0
    .annotation runtime LZ9/b;
    .end annotation

    return-void
.end method


# virtual methods
.method public final component1()Lexpo/modules/medialibrary/next/records/AssetField;
    .locals 1

    iget-object v0, p0, Lexpo/modules/medialibrary/next/records/SortDescriptor;->key:Lexpo/modules/medialibrary/next/records/AssetField;

    return-object v0
.end method

.method public final component2()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lexpo/modules/medialibrary/next/records/SortDescriptor;->ascending:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final copy(Lexpo/modules/medialibrary/next/records/AssetField;Ljava/lang/Boolean;)Lexpo/modules/medialibrary/next/records/SortDescriptor;
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lexpo/modules/medialibrary/next/records/SortDescriptor;

    invoke-direct {v0, p1, p2}, Lexpo/modules/medialibrary/next/records/SortDescriptor;-><init>(Lexpo/modules/medialibrary/next/records/AssetField;Ljava/lang/Boolean;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lexpo/modules/medialibrary/next/records/SortDescriptor;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lexpo/modules/medialibrary/next/records/SortDescriptor;

    iget-object v1, p0, Lexpo/modules/medialibrary/next/records/SortDescriptor;->key:Lexpo/modules/medialibrary/next/records/AssetField;

    iget-object v3, p1, Lexpo/modules/medialibrary/next/records/SortDescriptor;->key:Lexpo/modules/medialibrary/next/records/AssetField;

    if-eq v1, v3, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lexpo/modules/medialibrary/next/records/SortDescriptor;->ascending:Ljava/lang/Boolean;

    iget-object p1, p1, Lexpo/modules/medialibrary/next/records/SortDescriptor;->ascending:Ljava/lang/Boolean;

    invoke-static {v1, p1}, Lbb/n;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public final getAscending()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lexpo/modules/medialibrary/next/records/SortDescriptor;->ascending:Ljava/lang/Boolean;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getKey()Lexpo/modules/medialibrary/next/records/AssetField;
    .locals 1

    .line 1
    iget-object v0, p0, Lexpo/modules/medialibrary/next/records/SortDescriptor;->key:Lexpo/modules/medialibrary/next/records/AssetField;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Lexpo/modules/medialibrary/next/records/SortDescriptor;->key:Lexpo/modules/medialibrary/next/records/AssetField;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lexpo/modules/medialibrary/next/records/SortDescriptor;->ascending:Ljava/lang/Boolean;

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :goto_0
    add-int/2addr v0, v1

    return v0
.end method

.method public final toMediaStoreQueryString()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lexpo/modules/medialibrary/next/records/SortDescriptor;->ascending:Ljava/lang/Boolean;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x1

    .line 11
    :goto_0
    if-eqz v0, :cond_1

    .line 12
    .line 13
    const-string v0, "ASC"

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    const-string v0, "DESC"

    .line 17
    .line 18
    :goto_1
    iget-object v1, p0, Lexpo/modules/medialibrary/next/records/SortDescriptor;->key:Lexpo/modules/medialibrary/next/records/AssetField;

    .line 19
    .line 20
    invoke-virtual {v1}, Lexpo/modules/medialibrary/next/records/AssetField;->toMediaStoreColumn()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    const-string v1, " "

    .line 33
    .line 34
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    iget-object v0, p0, Lexpo/modules/medialibrary/next/records/SortDescriptor;->key:Lexpo/modules/medialibrary/next/records/AssetField;

    iget-object v1, p0, Lexpo/modules/medialibrary/next/records/SortDescriptor;->ascending:Ljava/lang/Boolean;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "SortDescriptor(key="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", ascending="

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
