.class public final enum LLb/y;
.super Ljava/lang/Enum;
.source "SourceFile"

# interfaces
.implements LSb/j$a;


# static fields
.field public static final enum r:LLb/y;

.field public static final enum s:LLb/y;

.field public static final enum t:LLb/y;

.field public static final enum u:LLb/y;

.field public static final enum v:LLb/y;

.field public static final enum w:LLb/y;

.field private static x:LSb/j$b;

.field private static final synthetic y:[LLb/y;


# instance fields
.field private final q:I


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, LLb/y;

    .line 2
    .line 3
    const-string v1, "INTERNAL"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2, v2, v2}, LLb/y;-><init>(Ljava/lang/String;III)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LLb/y;->r:LLb/y;

    .line 10
    .line 11
    new-instance v1, LLb/y;

    .line 12
    .line 13
    const-string v2, "PRIVATE"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3, v3}, LLb/y;-><init>(Ljava/lang/String;III)V

    .line 17
    .line 18
    .line 19
    sput-object v1, LLb/y;->s:LLb/y;

    .line 20
    .line 21
    new-instance v2, LLb/y;

    .line 22
    .line 23
    const-string v3, "PROTECTED"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4, v4, v4}, LLb/y;-><init>(Ljava/lang/String;III)V

    .line 27
    .line 28
    .line 29
    sput-object v2, LLb/y;->t:LLb/y;

    .line 30
    .line 31
    new-instance v3, LLb/y;

    .line 32
    .line 33
    const-string v4, "PUBLIC"

    .line 34
    .line 35
    const/4 v5, 0x3

    .line 36
    invoke-direct {v3, v4, v5, v5, v5}, LLb/y;-><init>(Ljava/lang/String;III)V

    .line 37
    .line 38
    .line 39
    sput-object v3, LLb/y;->u:LLb/y;

    .line 40
    .line 41
    new-instance v4, LLb/y;

    .line 42
    .line 43
    const-string v5, "PRIVATE_TO_THIS"

    .line 44
    .line 45
    const/4 v6, 0x4

    .line 46
    invoke-direct {v4, v5, v6, v6, v6}, LLb/y;-><init>(Ljava/lang/String;III)V

    .line 47
    .line 48
    .line 49
    sput-object v4, LLb/y;->v:LLb/y;

    .line 50
    .line 51
    new-instance v5, LLb/y;

    .line 52
    .line 53
    const-string v6, "LOCAL"

    .line 54
    .line 55
    const/4 v7, 0x5

    .line 56
    invoke-direct {v5, v6, v7, v7, v7}, LLb/y;-><init>(Ljava/lang/String;III)V

    .line 57
    .line 58
    .line 59
    sput-object v5, LLb/y;->w:LLb/y;

    .line 60
    .line 61
    filled-new-array/range {v0 .. v5}, [LLb/y;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    sput-object v0, LLb/y;->y:[LLb/y;

    .line 66
    .line 67
    new-instance v0, LLb/y$a;

    .line 68
    .line 69
    invoke-direct {v0}, LLb/y$a;-><init>()V

    .line 70
    .line 71
    .line 72
    sput-object v0, LLb/y;->x:LSb/j$b;

    .line 73
    .line 74
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;III)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p4, p0, LLb/y;->q:I

    .line 5
    .line 6
    return-void
.end method

.method public static a(I)LLb/y;
    .locals 1

    .line 1
    if-eqz p0, :cond_5

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eq p0, v0, :cond_4

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_3

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p0, v0, :cond_2

    .line 11
    .line 12
    const/4 v0, 0x4

    .line 13
    if-eq p0, v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x5

    .line 16
    if-eq p0, v0, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    return-object p0

    .line 20
    :cond_0
    sget-object p0, LLb/y;->w:LLb/y;

    .line 21
    .line 22
    return-object p0

    .line 23
    :cond_1
    sget-object p0, LLb/y;->v:LLb/y;

    .line 24
    .line 25
    return-object p0

    .line 26
    :cond_2
    sget-object p0, LLb/y;->u:LLb/y;

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_3
    sget-object p0, LLb/y;->t:LLb/y;

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_4
    sget-object p0, LLb/y;->s:LLb/y;

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_5
    sget-object p0, LLb/y;->r:LLb/y;

    .line 36
    .line 37
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)LLb/y;
    .locals 1

    .line 1
    const-class v0, LLb/y;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LLb/y;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LLb/y;
    .locals 1

    .line 1
    sget-object v0, LLb/y;->y:[LLb/y;

    .line 2
    .line 3
    invoke-virtual {v0}, [LLb/y;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LLb/y;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final b()I
    .locals 1

    .line 1
    iget v0, p0, LLb/y;->q:I

    .line 2
    .line 3
    return v0
.end method
