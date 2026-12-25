.class public final LR2/o$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR2/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:Landroid/content/Context;

.field private b:LR2/o$c;

.field private c:Ljava/lang/String;

.field private d:I

.field private e:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR2/o$b;->a:Landroid/content/Context;

    .line 5
    .line 6
    new-instance p1, LR2/p;

    .line 7
    .line 8
    invoke-direct {p1}, LR2/p;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LR2/o$b;->b:LR2/o$c;

    .line 12
    .line 13
    const-string p1, "default_channel_id"

    .line 14
    .line 15
    iput-object p1, p0, LR2/o$b;->c:Ljava/lang/String;

    .line 16
    .line 17
    sget p1, LR2/o;->g:I

    .line 18
    .line 19
    iput p1, p0, LR2/o$b;->d:I

    .line 20
    .line 21
    return-void
.end method

.method static synthetic a(LR2/o$b;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, LR2/o$b;->a:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic b(LR2/o$b;)LR2/o$c;
    .locals 0

    .line 1
    iget-object p0, p0, LR2/o$b;->b:LR2/o$c;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic c(LR2/o$b;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LR2/o$b;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic d(LR2/o$b;)I
    .locals 0

    .line 1
    iget p0, p0, LR2/o$b;->d:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public e()LR2/o;
    .locals 3

    .line 1
    iget-boolean v0, p0, LR2/o$b;->e:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    xor-int/2addr v0, v1

    .line 5
    invoke-static {v0}, LG1/a;->g(Z)V

    .line 6
    .line 7
    .line 8
    new-instance v0, LR2/o;

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-direct {v0, p0, v2}, LR2/o;-><init>(LR2/o$b;LR2/o$a;)V

    .line 12
    .line 13
    .line 14
    iput-boolean v1, p0, LR2/o$b;->e:Z

    .line 15
    .line 16
    return-object v0
.end method
