.class public final enum Lexpo/modules/medialibrary/next/records/AssetField;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lexpo/modules/kotlin/types/Enumerable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lexpo/modules/medialibrary/next/records/AssetField$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lexpo/modules/medialibrary/next/records/AssetField;",
        ">;",
        "Lexpo/modules/kotlin/types/Enumerable;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u000c\u0008\u0086\u0081\u0002\u0018\u00002\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0006\u0010\u000f\u001a\u00020\u0004R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008j\u0002\u0008\tj\u0002\u0008\nj\u0002\u0008\u000bj\u0002\u0008\u000cj\u0002\u0008\rj\u0002\u0008\u000e\u00a8\u0006\u0010"
    }
    d2 = {
        "Lexpo/modules/medialibrary/next/records/AssetField;",
        "Lexpo/modules/kotlin/types/Enumerable;",
        "",
        "key",
        "",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;)V",
        "getKey",
        "()Ljava/lang/String;",
        "CREATION_TIME",
        "MODIFICATION_TIME",
        "MEDIA_TYPE",
        "WIDTH",
        "HEIGHT",
        "DURATION",
        "toMediaStoreColumn",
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

.field private static final synthetic $VALUES:[Lexpo/modules/medialibrary/next/records/AssetField;

.field public static final enum CREATION_TIME:Lexpo/modules/medialibrary/next/records/AssetField;

.field public static final enum DURATION:Lexpo/modules/medialibrary/next/records/AssetField;

.field public static final enum HEIGHT:Lexpo/modules/medialibrary/next/records/AssetField;

.field public static final enum MEDIA_TYPE:Lexpo/modules/medialibrary/next/records/AssetField;

.field public static final enum MODIFICATION_TIME:Lexpo/modules/medialibrary/next/records/AssetField;

.field public static final enum WIDTH:Lexpo/modules/medialibrary/next/records/AssetField;


# instance fields
.field private final key:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[Lexpo/modules/medialibrary/next/records/AssetField;
    .locals 6

    sget-object v0, Lexpo/modules/medialibrary/next/records/AssetField;->CREATION_TIME:Lexpo/modules/medialibrary/next/records/AssetField;

    sget-object v1, Lexpo/modules/medialibrary/next/records/AssetField;->MODIFICATION_TIME:Lexpo/modules/medialibrary/next/records/AssetField;

    sget-object v2, Lexpo/modules/medialibrary/next/records/AssetField;->MEDIA_TYPE:Lexpo/modules/medialibrary/next/records/AssetField;

    sget-object v3, Lexpo/modules/medialibrary/next/records/AssetField;->WIDTH:Lexpo/modules/medialibrary/next/records/AssetField;

    sget-object v4, Lexpo/modules/medialibrary/next/records/AssetField;->HEIGHT:Lexpo/modules/medialibrary/next/records/AssetField;

    sget-object v5, Lexpo/modules/medialibrary/next/records/AssetField;->DURATION:Lexpo/modules/medialibrary/next/records/AssetField;

    filled-new-array/range {v0 .. v5}, [Lexpo/modules/medialibrary/next/records/AssetField;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lexpo/modules/medialibrary/next/records/AssetField;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "creationTime"

    .line 5
    .line 6
    const-string v3, "CREATION_TIME"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lexpo/modules/medialibrary/next/records/AssetField;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lexpo/modules/medialibrary/next/records/AssetField;->CREATION_TIME:Lexpo/modules/medialibrary/next/records/AssetField;

    .line 12
    .line 13
    new-instance v0, Lexpo/modules/medialibrary/next/records/AssetField;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "modificationTime"

    .line 17
    .line 18
    const-string v3, "MODIFICATION_TIME"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Lexpo/modules/medialibrary/next/records/AssetField;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lexpo/modules/medialibrary/next/records/AssetField;->MODIFICATION_TIME:Lexpo/modules/medialibrary/next/records/AssetField;

    .line 24
    .line 25
    new-instance v0, Lexpo/modules/medialibrary/next/records/AssetField;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "mediaType"

    .line 29
    .line 30
    const-string v3, "MEDIA_TYPE"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, Lexpo/modules/medialibrary/next/records/AssetField;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lexpo/modules/medialibrary/next/records/AssetField;->MEDIA_TYPE:Lexpo/modules/medialibrary/next/records/AssetField;

    .line 36
    .line 37
    new-instance v0, Lexpo/modules/medialibrary/next/records/AssetField;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    const-string v2, "width"

    .line 41
    .line 42
    const-string v3, "WIDTH"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2}, Lexpo/modules/medialibrary/next/records/AssetField;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lexpo/modules/medialibrary/next/records/AssetField;->WIDTH:Lexpo/modules/medialibrary/next/records/AssetField;

    .line 48
    .line 49
    new-instance v0, Lexpo/modules/medialibrary/next/records/AssetField;

    .line 50
    .line 51
    const/4 v1, 0x4

    .line 52
    const-string v2, "height"

    .line 53
    .line 54
    const-string v3, "HEIGHT"

    .line 55
    .line 56
    invoke-direct {v0, v3, v1, v2}, Lexpo/modules/medialibrary/next/records/AssetField;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lexpo/modules/medialibrary/next/records/AssetField;->HEIGHT:Lexpo/modules/medialibrary/next/records/AssetField;

    .line 60
    .line 61
    new-instance v0, Lexpo/modules/medialibrary/next/records/AssetField;

    .line 62
    .line 63
    const/4 v1, 0x5

    .line 64
    const-string v2, "duration"

    .line 65
    .line 66
    const-string v3, "DURATION"

    .line 67
    .line 68
    invoke-direct {v0, v3, v1, v2}, Lexpo/modules/medialibrary/next/records/AssetField;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lexpo/modules/medialibrary/next/records/AssetField;->DURATION:Lexpo/modules/medialibrary/next/records/AssetField;

    .line 72
    .line 73
    invoke-static {}, Lexpo/modules/medialibrary/next/records/AssetField;->$values()[Lexpo/modules/medialibrary/next/records/AssetField;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    sput-object v0, Lexpo/modules/medialibrary/next/records/AssetField;->$VALUES:[Lexpo/modules/medialibrary/next/records/AssetField;

    .line 78
    .line 79
    invoke-static {v0}, LTa/a;->a([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    sput-object v0, Lexpo/modules/medialibrary/next/records/AssetField;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 84
    .line 85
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
    iput-object p3, p0, Lexpo/modules/medialibrary/next/records/AssetField;->key:Ljava/lang/String;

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

    sget-object v0, Lexpo/modules/medialibrary/next/records/AssetField;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lexpo/modules/medialibrary/next/records/AssetField;
    .locals 1

    .line 1
    const-class v0, Lexpo/modules/medialibrary/next/records/AssetField;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lexpo/modules/medialibrary/next/records/AssetField;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lexpo/modules/medialibrary/next/records/AssetField;
    .locals 1

    .line 1
    sget-object v0, Lexpo/modules/medialibrary/next/records/AssetField;->$VALUES:[Lexpo/modules/medialibrary/next/records/AssetField;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lexpo/modules/medialibrary/next/records/AssetField;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getKey()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lexpo/modules/medialibrary/next/records/AssetField;->key:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final toMediaStoreColumn()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Lexpo/modules/medialibrary/next/records/AssetField$a;->a:[I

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
    packed-switch v0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    new-instance v0, LMa/n;

    .line 13
    .line 14
    invoke-direct {v0}, LMa/n;-><init>()V

    .line 15
    .line 16
    .line 17
    throw v0

    .line 18
    :pswitch_0
    const-string v0, "duration"

    .line 19
    .line 20
    return-object v0

    .line 21
    :pswitch_1
    const-string v0, "height"

    .line 22
    .line 23
    return-object v0

    .line 24
    :pswitch_2
    const-string v0, "width"

    .line 25
    .line 26
    return-object v0

    .line 27
    :pswitch_3
    const-string v0, "media_type"

    .line 28
    .line 29
    return-object v0

    .line 30
    :pswitch_4
    const-string v0, "date_modified"

    .line 31
    .line 32
    return-object v0

    .line 33
    :pswitch_5
    const-string v0, "datetaken"

    .line 34
    .line 35
    return-object v0

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
