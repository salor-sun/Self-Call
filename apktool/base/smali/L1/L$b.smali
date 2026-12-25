.class public final LL1/L$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LL1/L;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private a:Lb8/w;

.field private b:Ljava/lang/Double;

.field private c:Ljava/lang/Double;

.field private d:Z

.field private e:Z

.field private f:Z

.field private g:Z


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x5

    .line 10
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-static {v1, v2}, Lb8/w;->G(Ljava/lang/Object;Ljava/lang/Object;)Lb8/w;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iput-object v1, p0, LL1/L$b;->a:Lb8/w;

    .line 19
    .line 20
    iput-boolean v0, p0, LL1/L$b;->d:Z

    .line 21
    .line 22
    iput-boolean v0, p0, LL1/L$b;->e:Z

    .line 23
    .line 24
    iput-boolean v0, p0, LL1/L$b;->f:Z

    .line 25
    .line 26
    iput-boolean v0, p0, LL1/L$b;->g:Z

    .line 27
    .line 28
    return-void
.end method

.method static synthetic a(LL1/L$b;)Lb8/w;
    .locals 0

    .line 1
    iget-object p0, p0, LL1/L$b;->a:Lb8/w;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic b(LL1/L$b;)Ljava/lang/Double;
    .locals 0

    .line 1
    iget-object p0, p0, LL1/L$b;->b:Ljava/lang/Double;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic c(LL1/L$b;)Ljava/lang/Double;
    .locals 0

    .line 1
    iget-object p0, p0, LL1/L$b;->c:Ljava/lang/Double;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic d(LL1/L$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LL1/L$b;->d:Z

    .line 2
    .line 3
    return p0
.end method

.method static synthetic e(LL1/L$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LL1/L$b;->e:Z

    .line 2
    .line 3
    return p0
.end method

.method static synthetic f(LL1/L$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LL1/L$b;->f:Z

    .line 2
    .line 3
    return p0
.end method

.method static synthetic g(LL1/L$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LL1/L$b;->g:Z

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public h()LL1/L;
    .locals 2

    .line 1
    new-instance v0, LL1/L;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LL1/L;-><init>(LL1/L$b;LL1/L$a;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method
