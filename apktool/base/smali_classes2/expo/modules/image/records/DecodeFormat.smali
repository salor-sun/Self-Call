.class public final enum Lexpo/modules/image/records/DecodeFormat;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements Lexpo/modules/kotlin/types/Enumerable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lexpo/modules/image/records/DecodeFormat$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lexpo/modules/image/records/DecodeFormat;",
        ">;",
        "Lexpo/modules/kotlin/types/Enumerable;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0008\u0008\u0086\u0081\u0002\u0018\u00002\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\u0008\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\r\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\r\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0004\u0010\r\u001a\u0004\u0008\u000e\u0010\u000fj\u0002\u0008\u0010j\u0002\u0008\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Lexpo/modules/image/records/DecodeFormat;",
        "Lexpo/modules/kotlin/types/Enumerable;",
        "",
        "",
        "value",
        "<init>",
        "(Ljava/lang/String;ILjava/lang/String;)V",
        "LD3/b;",
        "toGlideFormat",
        "()LD3/b;",
        "",
        "toBytes",
        "()I",
        "Ljava/lang/String;",
        "getValue",
        "()Ljava/lang/String;",
        "ARGB_8888",
        "RGB_565",
        "expo-image_release"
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

.field private static final synthetic $VALUES:[Lexpo/modules/image/records/DecodeFormat;

.field public static final enum ARGB_8888:Lexpo/modules/image/records/DecodeFormat;

.field public static final enum RGB_565:Lexpo/modules/image/records/DecodeFormat;


# instance fields
.field private final value:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[Lexpo/modules/image/records/DecodeFormat;
    .locals 2

    sget-object v0, Lexpo/modules/image/records/DecodeFormat;->ARGB_8888:Lexpo/modules/image/records/DecodeFormat;

    sget-object v1, Lexpo/modules/image/records/DecodeFormat;->RGB_565:Lexpo/modules/image/records/DecodeFormat;

    filled-new-array {v0, v1}, [Lexpo/modules/image/records/DecodeFormat;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lexpo/modules/image/records/DecodeFormat;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "argb"

    .line 5
    .line 6
    const-string v3, "ARGB_8888"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lexpo/modules/image/records/DecodeFormat;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lexpo/modules/image/records/DecodeFormat;->ARGB_8888:Lexpo/modules/image/records/DecodeFormat;

    .line 12
    .line 13
    new-instance v0, Lexpo/modules/image/records/DecodeFormat;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "rgb"

    .line 17
    .line 18
    const-string v3, "RGB_565"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Lexpo/modules/image/records/DecodeFormat;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lexpo/modules/image/records/DecodeFormat;->RGB_565:Lexpo/modules/image/records/DecodeFormat;

    .line 24
    .line 25
    invoke-static {}, Lexpo/modules/image/records/DecodeFormat;->$values()[Lexpo/modules/image/records/DecodeFormat;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Lexpo/modules/image/records/DecodeFormat;->$VALUES:[Lexpo/modules/image/records/DecodeFormat;

    .line 30
    .line 31
    invoke-static {v0}, LTa/a;->a([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lexpo/modules/image/records/DecodeFormat;->$ENTRIES:Lkotlin/enums/EnumEntries;

    .line 36
    .line 37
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
    iput-object p3, p0, Lexpo/modules/image/records/DecodeFormat;->value:Ljava/lang/String;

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

    sget-object v0, Lexpo/modules/image/records/DecodeFormat;->$ENTRIES:Lkotlin/enums/EnumEntries;

    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lexpo/modules/image/records/DecodeFormat;
    .locals 1

    .line 1
    const-class v0, Lexpo/modules/image/records/DecodeFormat;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lexpo/modules/image/records/DecodeFormat;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lexpo/modules/image/records/DecodeFormat;
    .locals 1

    .line 1
    sget-object v0, Lexpo/modules/image/records/DecodeFormat;->$VALUES:[Lexpo/modules/image/records/DecodeFormat;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lexpo/modules/image/records/DecodeFormat;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final getValue()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lexpo/modules/image/records/DecodeFormat;->value:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final toBytes()I
    .locals 2

    .line 1
    sget-object v0, Lexpo/modules/image/records/DecodeFormat$a;->a:[I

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
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_1

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    return v1

    .line 16
    :cond_0
    new-instance v0, LMa/n;

    .line 17
    .line 18
    invoke-direct {v0}, LMa/n;-><init>()V

    .line 19
    .line 20
    .line 21
    throw v0

    .line 22
    :cond_1
    const/4 v0, 0x4

    .line 23
    return v0
.end method

.method public final toGlideFormat()LD3/b;
    .locals 2

    .line 1
    sget-object v0, Lexpo/modules/image/records/DecodeFormat$a;->a:[I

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
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_1

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    sget-object v0, LD3/b;->r:LD3/b;

    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_0
    new-instance v0, LMa/n;

    .line 19
    .line 20
    invoke-direct {v0}, LMa/n;-><init>()V

    .line 21
    .line 22
    .line 23
    throw v0

    .line 24
    :cond_1
    sget-object v0, LD3/b;->q:LD3/b;

    .line 25
    .line 26
    return-object v0
.end method
