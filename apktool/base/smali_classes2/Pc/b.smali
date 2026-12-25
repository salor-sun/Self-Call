.class public final enum LPc/b;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LPc/b$a;
    }
.end annotation


# static fields
.field public static final enum A:LPc/b;

.field public static final enum B:LPc/b;

.field public static final enum C:LPc/b;

.field public static final enum D:LPc/b;

.field public static final enum E:LPc/b;

.field public static final enum F:LPc/b;

.field private static final synthetic G:[LPc/b;

.field public static final r:LPc/b$a;

.field public static final enum s:LPc/b;

.field public static final enum t:LPc/b;

.field public static final enum u:LPc/b;

.field public static final enum v:LPc/b;

.field public static final enum w:LPc/b;

.field public static final enum x:LPc/b;

.field public static final enum y:LPc/b;

.field public static final enum z:LPc/b;


# instance fields
.field private final q:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LPc/b;

    .line 2
    .line 3
    const-string v1, "NO_ERROR"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2}, LPc/b;-><init>(Ljava/lang/String;II)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LPc/b;->s:LPc/b;

    .line 10
    .line 11
    new-instance v0, LPc/b;

    .line 12
    .line 13
    const-string v1, "PROTOCOL_ERROR"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2, v2}, LPc/b;-><init>(Ljava/lang/String;II)V

    .line 17
    .line 18
    .line 19
    sput-object v0, LPc/b;->t:LPc/b;

    .line 20
    .line 21
    new-instance v0, LPc/b;

    .line 22
    .line 23
    const-string v1, "INTERNAL_ERROR"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2, v2}, LPc/b;-><init>(Ljava/lang/String;II)V

    .line 27
    .line 28
    .line 29
    sput-object v0, LPc/b;->u:LPc/b;

    .line 30
    .line 31
    new-instance v0, LPc/b;

    .line 32
    .line 33
    const-string v1, "FLOW_CONTROL_ERROR"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2, v2}, LPc/b;-><init>(Ljava/lang/String;II)V

    .line 37
    .line 38
    .line 39
    sput-object v0, LPc/b;->v:LPc/b;

    .line 40
    .line 41
    new-instance v0, LPc/b;

    .line 42
    .line 43
    const-string v1, "SETTINGS_TIMEOUT"

    .line 44
    .line 45
    const/4 v2, 0x4

    .line 46
    invoke-direct {v0, v1, v2, v2}, LPc/b;-><init>(Ljava/lang/String;II)V

    .line 47
    .line 48
    .line 49
    sput-object v0, LPc/b;->w:LPc/b;

    .line 50
    .line 51
    new-instance v0, LPc/b;

    .line 52
    .line 53
    const-string v1, "STREAM_CLOSED"

    .line 54
    .line 55
    const/4 v2, 0x5

    .line 56
    invoke-direct {v0, v1, v2, v2}, LPc/b;-><init>(Ljava/lang/String;II)V

    .line 57
    .line 58
    .line 59
    sput-object v0, LPc/b;->x:LPc/b;

    .line 60
    .line 61
    new-instance v0, LPc/b;

    .line 62
    .line 63
    const-string v1, "FRAME_SIZE_ERROR"

    .line 64
    .line 65
    const/4 v2, 0x6

    .line 66
    invoke-direct {v0, v1, v2, v2}, LPc/b;-><init>(Ljava/lang/String;II)V

    .line 67
    .line 68
    .line 69
    sput-object v0, LPc/b;->y:LPc/b;

    .line 70
    .line 71
    new-instance v0, LPc/b;

    .line 72
    .line 73
    const-string v1, "REFUSED_STREAM"

    .line 74
    .line 75
    const/4 v2, 0x7

    .line 76
    invoke-direct {v0, v1, v2, v2}, LPc/b;-><init>(Ljava/lang/String;II)V

    .line 77
    .line 78
    .line 79
    sput-object v0, LPc/b;->z:LPc/b;

    .line 80
    .line 81
    new-instance v0, LPc/b;

    .line 82
    .line 83
    const-string v1, "CANCEL"

    .line 84
    .line 85
    const/16 v2, 0x8

    .line 86
    .line 87
    invoke-direct {v0, v1, v2, v2}, LPc/b;-><init>(Ljava/lang/String;II)V

    .line 88
    .line 89
    .line 90
    sput-object v0, LPc/b;->A:LPc/b;

    .line 91
    .line 92
    new-instance v0, LPc/b;

    .line 93
    .line 94
    const-string v1, "COMPRESSION_ERROR"

    .line 95
    .line 96
    const/16 v2, 0x9

    .line 97
    .line 98
    invoke-direct {v0, v1, v2, v2}, LPc/b;-><init>(Ljava/lang/String;II)V

    .line 99
    .line 100
    .line 101
    sput-object v0, LPc/b;->B:LPc/b;

    .line 102
    .line 103
    new-instance v0, LPc/b;

    .line 104
    .line 105
    const-string v1, "CONNECT_ERROR"

    .line 106
    .line 107
    const/16 v2, 0xa

    .line 108
    .line 109
    invoke-direct {v0, v1, v2, v2}, LPc/b;-><init>(Ljava/lang/String;II)V

    .line 110
    .line 111
    .line 112
    sput-object v0, LPc/b;->C:LPc/b;

    .line 113
    .line 114
    new-instance v0, LPc/b;

    .line 115
    .line 116
    const-string v1, "ENHANCE_YOUR_CALM"

    .line 117
    .line 118
    const/16 v2, 0xb

    .line 119
    .line 120
    invoke-direct {v0, v1, v2, v2}, LPc/b;-><init>(Ljava/lang/String;II)V

    .line 121
    .line 122
    .line 123
    sput-object v0, LPc/b;->D:LPc/b;

    .line 124
    .line 125
    new-instance v0, LPc/b;

    .line 126
    .line 127
    const-string v1, "INADEQUATE_SECURITY"

    .line 128
    .line 129
    const/16 v2, 0xc

    .line 130
    .line 131
    invoke-direct {v0, v1, v2, v2}, LPc/b;-><init>(Ljava/lang/String;II)V

    .line 132
    .line 133
    .line 134
    sput-object v0, LPc/b;->E:LPc/b;

    .line 135
    .line 136
    new-instance v0, LPc/b;

    .line 137
    .line 138
    const-string v1, "HTTP_1_1_REQUIRED"

    .line 139
    .line 140
    const/16 v2, 0xd

    .line 141
    .line 142
    invoke-direct {v0, v1, v2, v2}, LPc/b;-><init>(Ljava/lang/String;II)V

    .line 143
    .line 144
    .line 145
    sput-object v0, LPc/b;->F:LPc/b;

    .line 146
    .line 147
    invoke-static {}, LPc/b;->a()[LPc/b;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    sput-object v0, LPc/b;->G:[LPc/b;

    .line 152
    .line 153
    new-instance v0, LPc/b$a;

    .line 154
    .line 155
    const/4 v1, 0x0

    .line 156
    invoke-direct {v0, v1}, LPc/b$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 157
    .line 158
    .line 159
    sput-object v0, LPc/b;->r:LPc/b$a;

    .line 160
    .line 161
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, LPc/b;->q:I

    .line 5
    .line 6
    return-void
.end method

.method private static final synthetic a()[LPc/b;
    .locals 14

    .line 1
    sget-object v0, LPc/b;->s:LPc/b;

    .line 2
    .line 3
    sget-object v1, LPc/b;->t:LPc/b;

    .line 4
    .line 5
    sget-object v2, LPc/b;->u:LPc/b;

    .line 6
    .line 7
    sget-object v3, LPc/b;->v:LPc/b;

    .line 8
    .line 9
    sget-object v4, LPc/b;->w:LPc/b;

    .line 10
    .line 11
    sget-object v5, LPc/b;->x:LPc/b;

    .line 12
    .line 13
    sget-object v6, LPc/b;->y:LPc/b;

    .line 14
    .line 15
    sget-object v7, LPc/b;->z:LPc/b;

    .line 16
    .line 17
    sget-object v8, LPc/b;->A:LPc/b;

    .line 18
    .line 19
    sget-object v9, LPc/b;->B:LPc/b;

    .line 20
    .line 21
    sget-object v10, LPc/b;->C:LPc/b;

    .line 22
    .line 23
    sget-object v11, LPc/b;->D:LPc/b;

    .line 24
    .line 25
    sget-object v12, LPc/b;->E:LPc/b;

    .line 26
    .line 27
    sget-object v13, LPc/b;->F:LPc/b;

    .line 28
    .line 29
    filled-new-array/range {v0 .. v13}, [LPc/b;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)LPc/b;
    .locals 1

    .line 1
    const-class v0, LPc/b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LPc/b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LPc/b;
    .locals 1

    .line 1
    sget-object v0, LPc/b;->G:[LPc/b;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LPc/b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final f()I
    .locals 1

    .line 1
    iget v0, p0, LPc/b;->q:I

    .line 2
    .line 3
    return v0
.end method
