.class public final enum LF4/l$b;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LF4/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation


# static fields
.field public static final enum q:LF4/l$b;

.field public static final enum r:LF4/l$b;

.field private static final synthetic s:[LF4/l$b;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LF4/l$b;

    .line 2
    .line 3
    const-string v1, "OVERLAY_COLOR"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, LF4/l$b;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LF4/l$b;->q:LF4/l$b;

    .line 10
    .line 11
    new-instance v1, LF4/l$b;

    .line 12
    .line 13
    const-string v2, "CLIPPING"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, LF4/l$b;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, LF4/l$b;->r:LF4/l$b;

    .line 20
    .line 21
    filled-new-array {v0, v1}, [LF4/l$b;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    sput-object v0, LF4/l$b;->s:[LF4/l$b;

    .line 26
    .line 27
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LF4/l$b;
    .locals 1

    .line 1
    const-class v0, LF4/l$b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LF4/l$b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LF4/l$b;
    .locals 1

    .line 1
    sget-object v0, LF4/l$b;->s:[LF4/l$b;

    .line 2
    .line 3
    invoke-virtual {v0}, [LF4/l$b;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LF4/l$b;

    .line 8
    .line 9
    return-object v0
.end method
