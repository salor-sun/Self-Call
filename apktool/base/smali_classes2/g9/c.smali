.class public final enum Lg9/c;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lg9/c$a;
    }
.end annotation


# static fields
.field private static final synthetic A:[Lg9/c;

.field private static final synthetic B:Lkotlin/enums/EnumEntries;

.field public static final r:Lg9/c$a;

.field public static final enum s:Lg9/c;

.field public static final enum t:Lg9/c;

.field public static final enum u:Lg9/c;

.field public static final enum v:Lg9/c;

.field public static final enum w:Lg9/c;

.field public static final enum x:Lg9/c;

.field public static final enum y:Lg9/c;

.field public static final enum z:Lg9/c;


# instance fields
.field private final q:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lg9/c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "trace"

    .line 5
    .line 6
    const-string v3, "Trace"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lg9/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lg9/c;->s:Lg9/c;

    .line 12
    .line 13
    new-instance v0, Lg9/c;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "timer"

    .line 17
    .line 18
    const-string v3, "Timer"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Lg9/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lg9/c;->t:Lg9/c;

    .line 24
    .line 25
    new-instance v0, Lg9/c;

    .line 26
    .line 27
    const/4 v1, 0x2

    .line 28
    const-string v2, "stacktrace"

    .line 29
    .line 30
    const-string v3, "Stacktrace"

    .line 31
    .line 32
    invoke-direct {v0, v3, v1, v2}, Lg9/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lg9/c;->u:Lg9/c;

    .line 36
    .line 37
    new-instance v0, Lg9/c;

    .line 38
    .line 39
    const/4 v1, 0x3

    .line 40
    const-string v2, "debug"

    .line 41
    .line 42
    const-string v3, "Debug"

    .line 43
    .line 44
    invoke-direct {v0, v3, v1, v2}, Lg9/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v0, Lg9/c;->v:Lg9/c;

    .line 48
    .line 49
    new-instance v0, Lg9/c;

    .line 50
    .line 51
    const/4 v1, 0x4

    .line 52
    const-string v2, "info"

    .line 53
    .line 54
    const-string v3, "Info"

    .line 55
    .line 56
    invoke-direct {v0, v3, v1, v2}, Lg9/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v0, Lg9/c;->w:Lg9/c;

    .line 60
    .line 61
    new-instance v0, Lg9/c;

    .line 62
    .line 63
    const/4 v1, 0x5

    .line 64
    const-string v2, "warn"

    .line 65
    .line 66
    const-string v3, "Warn"

    .line 67
    .line 68
    invoke-direct {v0, v3, v1, v2}, Lg9/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v0, Lg9/c;->x:Lg9/c;

    .line 72
    .line 73
    new-instance v0, Lg9/c;

    .line 74
    .line 75
    const/4 v1, 0x6

    .line 76
    const-string v2, "error"

    .line 77
    .line 78
    const-string v3, "Error"

    .line 79
    .line 80
    invoke-direct {v0, v3, v1, v2}, Lg9/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 81
    .line 82
    .line 83
    sput-object v0, Lg9/c;->y:Lg9/c;

    .line 84
    .line 85
    new-instance v0, Lg9/c;

    .line 86
    .line 87
    const/4 v1, 0x7

    .line 88
    const-string v2, "fatal"

    .line 89
    .line 90
    const-string v3, "Fatal"

    .line 91
    .line 92
    invoke-direct {v0, v3, v1, v2}, Lg9/c;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 93
    .line 94
    .line 95
    sput-object v0, Lg9/c;->z:Lg9/c;

    .line 96
    .line 97
    invoke-static {}, Lg9/c;->a()[Lg9/c;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    sput-object v0, Lg9/c;->A:[Lg9/c;

    .line 102
    .line 103
    invoke-static {v0}, LTa/a;->a([Ljava/lang/Enum;)Lkotlin/enums/EnumEntries;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    sput-object v0, Lg9/c;->B:Lkotlin/enums/EnumEntries;

    .line 108
    .line 109
    new-instance v0, Lg9/c$a;

    .line 110
    .line 111
    const/4 v1, 0x0

    .line 112
    invoke-direct {v0, v1}, Lg9/c$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 113
    .line 114
    .line 115
    sput-object v0, Lg9/c;->r:Lg9/c$a;

    .line 116
    .line 117
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lg9/c;->q:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method private static final synthetic a()[Lg9/c;
    .locals 8

    .line 1
    sget-object v0, Lg9/c;->s:Lg9/c;

    .line 2
    .line 3
    sget-object v1, Lg9/c;->t:Lg9/c;

    .line 4
    .line 5
    sget-object v2, Lg9/c;->u:Lg9/c;

    .line 6
    .line 7
    sget-object v3, Lg9/c;->v:Lg9/c;

    .line 8
    .line 9
    sget-object v4, Lg9/c;->w:Lg9/c;

    .line 10
    .line 11
    sget-object v5, Lg9/c;->x:Lg9/c;

    .line 12
    .line 13
    sget-object v6, Lg9/c;->y:Lg9/c;

    .line 14
    .line 15
    sget-object v7, Lg9/c;->z:Lg9/c;

    .line 16
    .line 17
    filled-new-array/range {v0 .. v7}, [Lg9/c;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lg9/c;
    .locals 1

    .line 1
    const-class v0, Lg9/c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lg9/c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lg9/c;
    .locals 1

    .line 1
    sget-object v0, Lg9/c;->A:[Lg9/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lg9/c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final f()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lg9/c;->q:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
