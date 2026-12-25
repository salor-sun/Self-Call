.class public final enum LV4/e;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LV4/e$a;,
        LV4/e$b;
    }
.end annotation


# static fields
.field private static final synthetic A:[LV4/e;

.field private static final synthetic B:Lkotlin/enums/EnumEntries;

.field public static final r:LV4/e$a;

.field private static final s:[LV4/e;

.field public static final enum t:LV4/e;

.field public static final enum u:LV4/e;

.field public static final enum v:LV4/e;

.field public static final enum w:LV4/e;

.field public static final enum x:LV4/e;

.field public static final enum y:LV4/e;

.field public static final enum z:LV4/e;


# instance fields
.field private final q:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LV4/e;

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    const-string v2, "UNKNOWN"

    .line 5
    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-direct {v0, v2, v3, v1}, LV4/e;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, LV4/e;->t:LV4/e;

    .line 11
    .line 12
    new-instance v0, LV4/e;

    .line 13
    .line 14
    const-string v1, "REQUESTED"

    .line 15
    .line 16
    const/4 v2, 0x1

    .line 17
    invoke-direct {v0, v1, v2, v3}, LV4/e;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v0, LV4/e;->u:LV4/e;

    .line 21
    .line 22
    new-instance v0, LV4/e;

    .line 23
    .line 24
    const-string v1, "INTERMEDIATE_AVAILABLE"

    .line 25
    .line 26
    const/4 v2, 0x2

    .line 27
    invoke-direct {v0, v1, v2, v2}, LV4/e;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v0, LV4/e;->v:LV4/e;

    .line 31
    .line 32
    new-instance v0, LV4/e;

    .line 33
    .line 34
    const-string v1, "SUCCESS"

    .line 35
    .line 36
    const/4 v2, 0x3

    .line 37
    invoke-direct {v0, v1, v2, v2}, LV4/e;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v0, LV4/e;->w:LV4/e;

    .line 41
    .line 42
    new-instance v0, LV4/e;

    .line 43
    .line 44
    const-string v1, "ERROR"

    .line 45
    .line 46
    const/4 v2, 0x4

    .line 47
    const/4 v3, 0x5

    .line 48
    invoke-direct {v0, v1, v2, v3}, LV4/e;-><init>(Ljava/lang/String;II)V

    .line 49
    .line 50
    .line 51
    sput-object v0, LV4/e;->x:LV4/e;

    .line 52
    .line 53
    new-instance v0, LV4/e;

    .line 54
    .line 55
    const-string v1, "EMPTY_EVENT"

    .line 56
    .line 57
    const/4 v2, 0x7

    .line 58
    invoke-direct {v0, v1, v3, v2}, LV4/e;-><init>(Ljava/lang/String;II)V

    .line 59
    .line 60
    .line 61
    sput-object v0, LV4/e;->y:LV4/e;

    .line 62
    .line 63
    new-instance v0, LV4/e;

    .line 64
    .line 65
    const/4 v1, 0x6

    .line 66
    const/16 v2, 0x8

    .line 67
    .line 68
    const-string v3, "RELEASED"

    .line 69
    .line 70
    invoke-direct {v0, v3, v1, v2}, LV4/e;-><init>(Ljava/lang/String;II)V

    .line 71
    .line 72
    .line 73
    sput-object v0, LV4/e;->z:LV4/e;

    .line 74
    .line 75
    invoke-static {}, LV4/e;->a()[LV4/e;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    sput-object v0, LV4/e;->A:[LV4/e;

    .line 80
    .line 81
    invoke-static {v0}, LTa/a;->a([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    sput-object v0, LV4/e;->B:Lkotlin/enums/EnumEntries;

    .line 86
    .line 87
    new-instance v0, LV4/e$a;

    .line 88
    .line 89
    const/4 v1, 0x0

    .line 90
    invoke-direct {v0, v1}, LV4/e$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 91
    .line 92
    .line 93
    sput-object v0, LV4/e;->r:LV4/e$a;

    .line 94
    .line 95
    invoke-static {}, LV4/e;->values()[LV4/e;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    sput-object v0, LV4/e;->s:[LV4/e;

    .line 100
    .line 101
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, LV4/e;->q:I

    .line 5
    .line 6
    return-void
.end method

.method private static final synthetic a()[LV4/e;
    .locals 7

    .line 1
    sget-object v0, LV4/e;->t:LV4/e;

    .line 2
    .line 3
    sget-object v1, LV4/e;->u:LV4/e;

    .line 4
    .line 5
    sget-object v2, LV4/e;->v:LV4/e;

    .line 6
    .line 7
    sget-object v3, LV4/e;->w:LV4/e;

    .line 8
    .line 9
    sget-object v4, LV4/e;->x:LV4/e;

    .line 10
    .line 11
    sget-object v5, LV4/e;->y:LV4/e;

    .line 12
    .line 13
    sget-object v6, LV4/e;->z:LV4/e;

    .line 14
    .line 15
    filled-new-array/range {v0 .. v6}, [LV4/e;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LV4/e;
    .locals 1

    .line 1
    const-class v0, LV4/e;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LV4/e;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LV4/e;
    .locals 1

    .line 1
    sget-object v0, LV4/e;->A:[LV4/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LV4/e;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, LV4/e$b;->a:[I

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
    if-eq v0, v1, :cond_4

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-eq v0, v1, :cond_3

    .line 14
    .line 15
    const/4 v1, 0x3

    .line 16
    if-eq v0, v1, :cond_2

    .line 17
    .line 18
    const/4 v1, 0x4

    .line 19
    if-eq v0, v1, :cond_1

    .line 20
    .line 21
    const/4 v1, 0x5

    .line 22
    if-eq v0, v1, :cond_0

    .line 23
    .line 24
    const-string v0, "unknown"

    .line 25
    .line 26
    return-object v0

    .line 27
    :cond_0
    const-string v0, "released"

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_1
    const-string v0, "error"

    .line 31
    .line 32
    return-object v0

    .line 33
    :cond_2
    const-string v0, "intermediate_available"

    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_3
    const-string v0, "success"

    .line 37
    .line 38
    return-object v0

    .line 39
    :cond_4
    const-string v0, "requested"

    .line 40
    .line 41
    return-object v0
.end method
