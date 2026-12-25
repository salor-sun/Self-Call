.class public final enum Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lexpo/modules/kotlin/types/Enumerable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lexpo/modules/medialibrary/next/objects/wrappers/MediaType$a;,
        Lexpo/modules/medialibrary/next/objects/wrappers/MediaType$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;",
        ">;",
        "Lexpo/modules/kotlin/types/Enumerable;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u000c\u0008\u0086\u0081\u0002\u0018\u0000 \r2\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u000eB\u0011\u0008\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\r\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\n\u001a\u0004\u0008\u000b\u0010\u000cj\u0002\u0008\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011j\u0002\u0008\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;",
        "Lexpo/modules/kotlin/types/Enumerable;",
        "",
        "",
        "value",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;)V",
        "",
        "toMediaStoreValue",
        "()I",
        "Ljava/lang/String;",
        "getValue",
        "()Ljava/lang/String;",
        "Companion",
        "a",
        "AUDIO",
        "IMAGE",
        "VIDEO",
        "UNKNOWN",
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


# static fields
.field private static final synthetic $ENTRIES:Lkotlin/enums/EnumEntries;

.field private static final synthetic $VALUES:[Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;

.field public static final enum AUDIO:Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;

.field public static final Companion:Lexpo/modules/medialibrary/next/objects/wrappers/MediaType$a;

.field public static final enum IMAGE:Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;

.field public static final enum UNKNOWN:Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;

.field public static final enum VIDEO:Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;


# instance fields
.field private final value:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;
    .locals 4

    sget-object v0, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;->AUDIO:Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;

    sget-object v1, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;->IMAGE:Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;

    sget-object v2, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;->VIDEO:Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;

    sget-object v3, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;->UNKNOWN:Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;

    filled-new-array {v0, v1, v2, v3}, [Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "audio"

    .line 5
    .line 6
    const-string v3, "AUDIO"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;->AUDIO:Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;

    .line 12
    .line 13
    new-instance v0, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "image"

    .line 17
    .line 18
    const-string v3, "IMAGE"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;->IMAGE:Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;

    .line 24
    .line 25
    new-instance v0, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "video"

    .line 29
    .line 30
    const-string v3, "VIDEO"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;->VIDEO:Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;

    .line 36
    .line 37
    new-instance v0, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    const-string v2, "unknown"

    .line 41
    .line 42
    const-string v3, "UNKNOWN"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2}, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;->UNKNOWN:Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;

    .line 48
    .line 49
    invoke-static {}, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;->$values()[Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sput-object v0, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;->$VALUES:[Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;

    .line 54
    .line 55
    invoke-static {v0}, LTa/a;->a([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    sput-object v0, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 60
    .line 61
    new-instance v0, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType$a;

    .line 62
    .line 63
    const/4 v1, 0x0

    .line 64
    invoke-direct {v0, v1}, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 65
    .line 66
    .line 67
    sput-object v0, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;->Companion:Lexpo/modules/medialibrary/next/objects/wrappers/MediaType$a;

    .line 68
    .line 69
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;->value:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static getEntries()Lkotlin/enums/EnumEntries;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/enums/EnumEntries;"
        }
    .end annotation

    sget-object v0, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;
    .locals 1

    .line 1
    const-class v0, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;
    .locals 1

    .line 1
    sget-object v0, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;->$VALUES:[Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getValue()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType;->value:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final toMediaStoreValue()I
    .locals 3

    .line 1
    sget-object v0, Lexpo/modules/medialibrary/next/objects/wrappers/MediaType$b;->a:[I

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 8
    .line 9
    const/4 v1, 0x2

    .line 10
    const/4 v2, 0x1

    .line 11
    if-eq v0, v2, :cond_3

    .line 12
    .line 13
    if-eq v0, v1, :cond_2

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    if-eq v0, v1, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x4

    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    return v0

    .line 23
    :cond_0
    new-instance v0, LMa/n;

    .line 24
    .line 25
    invoke-direct {v0}, LMa/n;-><init>()V

    .line 26
    .line 27
    .line 28
    throw v0

    .line 29
    :cond_1
    return v1

    .line 30
    :cond_2
    return v2

    .line 31
    :cond_3
    return v1
.end method
