.class public final LM8/T$g;
.super LM8/T;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM8/T;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "g"
.end annotation


# static fields
.field public static final A:I

.field public static final w:LM8/T$g;

.field private static final x:Ljava/lang/String;

.field private static final y:Ljava/lang/String;

.field private static final z:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LM8/T$g;

    .line 2
    .line 3
    invoke-direct {v0}, LM8/T$g;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LM8/T$g;->w:LM8/T$g;

    .line 7
    .line 8
    sget-object v0, LM8/x;->U:LM8/x;

    .line 9
    .line 10
    invoke-virtual {v0}, LM8/x;->f()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, LM8/T$g;->x:Ljava/lang/String;

    .line 15
    .line 16
    sput-object v0, LM8/T$g;->y:Ljava/lang/String;

    .line 17
    .line 18
    const-string v0, "Failed to initialize billing connection"

    .line 19
    .line 20
    sput-object v0, LM8/T$g;->z:Ljava/lang/String;

    .line 21
    .line 22
    const/16 v0, 0x8

    .line 23
    .line 24
    sput v0, LM8/T$g;->A:I

    .line 25
    .line 26
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, LM8/T;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public d()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LM8/T$g;->y:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMessage()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LM8/T$g;->z:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, LM8/T$g;->x:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
