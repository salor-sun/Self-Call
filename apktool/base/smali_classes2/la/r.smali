.class public final enum Lla/r;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lla/r$a;
    }
.end annotation


# static fields
.field public static final s:Lla/r$a;

.field public static final enum t:Lla/r;

.field public static final enum u:Lla/r;

.field public static final enum v:Lla/r;

.field public static final enum w:Lla/r;

.field public static final enum x:Lla/r;

.field private static final synthetic y:[Lla/r;

.field private static final synthetic z:Lkotlin/enums/EnumEntries;


# instance fields
.field private final q:Ljava/lang/String;

.field private final r:Ljava/lang/Integer;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, Lla/r;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v2

    .line 8
    const-string v3, "AUDIO"

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    const-string v5, "audio"

    .line 12
    .line 13
    invoke-direct {v0, v3, v4, v5, v2}, Lla/r;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)V

    .line 14
    .line 15
    .line 16
    sput-object v0, Lla/r;->t:Lla/r;

    .line 17
    .line 18
    new-instance v0, Lla/r;

    .line 19
    .line 20
    const-string v2, "photo"

    .line 21
    .line 22
    const/4 v3, 0x1

    .line 23
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    const-string v6, "PHOTO"

    .line 28
    .line 29
    invoke-direct {v0, v6, v3, v2, v5}, Lla/r;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)V

    .line 30
    .line 31
    .line 32
    sput-object v0, Lla/r;->u:Lla/r;

    .line 33
    .line 34
    new-instance v0, Lla/r;

    .line 35
    .line 36
    const/4 v2, 0x3

    .line 37
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    const-string v5, "VIDEO"

    .line 42
    .line 43
    const-string v6, "video"

    .line 44
    .line 45
    invoke-direct {v0, v5, v1, v6, v3}, Lla/r;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)V

    .line 46
    .line 47
    .line 48
    sput-object v0, Lla/r;->v:Lla/r;

    .line 49
    .line 50
    new-instance v0, Lla/r;

    .line 51
    .line 52
    const-string v1, "unknown"

    .line 53
    .line 54
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    const-string v4, "UNKNOWN"

    .line 59
    .line 60
    invoke-direct {v0, v4, v2, v1, v3}, Lla/r;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)V

    .line 61
    .line 62
    .line 63
    sput-object v0, Lla/r;->w:Lla/r;

    .line 64
    .line 65
    new-instance v0, Lla/r;

    .line 66
    .line 67
    const-string v1, "ALL"

    .line 68
    .line 69
    const/4 v2, 0x4

    .line 70
    const-string v3, "all"

    .line 71
    .line 72
    const/4 v4, 0x0

    .line 73
    invoke-direct {v0, v1, v2, v3, v4}, Lla/r;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)V

    .line 74
    .line 75
    .line 76
    sput-object v0, Lla/r;->x:Lla/r;

    .line 77
    .line 78
    invoke-static {}, Lla/r;->a()[Lla/r;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    sput-object v0, Lla/r;->y:[Lla/r;

    .line 83
    .line 84
    invoke-static {v0}, LTa/a;->a([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    sput-object v0, Lla/r;->z:Lkotlin/enums/EnumEntries;

    .line 89
    .line 90
    new-instance v0, Lla/r$a;

    .line 91
    .line 92
    invoke-direct {v0, v4}, Lla/r$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 93
    .line 94
    .line 95
    sput-object v0, Lla/r;->s:Lla/r$a;

    .line 96
    .line 97
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lla/r;->q:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p4, p0, Lla/r;->r:Ljava/lang/Integer;

    .line 7
    .line 8
    return-void
.end method

.method private static final synthetic a()[Lla/r;
    .locals 5

    .line 1
    sget-object v0, Lla/r;->t:Lla/r;

    .line 2
    .line 3
    sget-object v1, Lla/r;->u:Lla/r;

    .line 4
    .line 5
    sget-object v2, Lla/r;->v:Lla/r;

    .line 6
    .line 7
    sget-object v3, Lla/r;->w:Lla/r;

    .line 8
    .line 9
    sget-object v4, Lla/r;->x:Lla/r;

    .line 10
    .line 11
    filled-new-array {v0, v1, v2, v3, v4}, [Lla/r;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lla/r;
    .locals 1

    .line 1
    const-class v0, Lla/r;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lla/r;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lla/r;
    .locals 1

    .line 1
    sget-object v0, Lla/r;->y:[Lla/r;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lla/r;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final f()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lla/r;->q:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lla/r;->r:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method
