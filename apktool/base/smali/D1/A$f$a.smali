.class public final LD1/A$f$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LD1/A$f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private a:Ljava/util/UUID;

.field private b:Landroid/net/Uri;

.field private c:Lb8/v;

.field private d:Z

.field private e:Z

.field private f:Z

.field private g:Lb8/u;

.field private h:[B


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-static {}, Lb8/v;->l()Lb8/v;

    move-result-object v0

    iput-object v0, p0, LD1/A$f$a;->c:Lb8/v;

    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, LD1/A$f$a;->e:Z

    .line 8
    invoke-static {}, Lb8/u;->F()Lb8/u;

    move-result-object v0

    iput-object v0, p0, LD1/A$f$a;->g:Lb8/u;

    return-void
.end method

.method synthetic constructor <init>(LD1/A$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LD1/A$f$a;-><init>()V

    return-void
.end method

.method private constructor <init>(LD1/A$f;)V
    .locals 1

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iget-object v0, p1, LD1/A$f;->a:Ljava/util/UUID;

    iput-object v0, p0, LD1/A$f$a;->a:Ljava/util/UUID;

    .line 11
    iget-object v0, p1, LD1/A$f;->c:Landroid/net/Uri;

    iput-object v0, p0, LD1/A$f$a;->b:Landroid/net/Uri;

    .line 12
    iget-object v0, p1, LD1/A$f;->e:Lb8/v;

    iput-object v0, p0, LD1/A$f$a;->c:Lb8/v;

    .line 13
    iget-boolean v0, p1, LD1/A$f;->f:Z

    iput-boolean v0, p0, LD1/A$f$a;->d:Z

    .line 14
    iget-boolean v0, p1, LD1/A$f;->g:Z

    iput-boolean v0, p0, LD1/A$f$a;->e:Z

    .line 15
    iget-boolean v0, p1, LD1/A$f;->h:Z

    iput-boolean v0, p0, LD1/A$f$a;->f:Z

    .line 16
    iget-object v0, p1, LD1/A$f;->j:Lb8/u;

    iput-object v0, p0, LD1/A$f$a;->g:Lb8/u;

    .line 17
    invoke-static {p1}, LD1/A$f;->a(LD1/A$f;)[B

    move-result-object p1

    iput-object p1, p0, LD1/A$f$a;->h:[B

    return-void
.end method

.method synthetic constructor <init>(LD1/A$f;LD1/A$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, LD1/A$f$a;-><init>(LD1/A$f;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/UUID;)V
    .locals 0

    .line 3
    invoke-direct {p0}, LD1/A$f$a;-><init>()V

    .line 4
    iput-object p1, p0, LD1/A$f$a;->a:Ljava/util/UUID;

    return-void
.end method

.method static synthetic a(LD1/A$f$a;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LD1/A$f$a;->d:Z

    .line 2
    .line 3
    return p0
.end method

.method static synthetic b(LD1/A$f$a;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LD1/A$f$a;->e:Z

    .line 2
    .line 3
    return p0
.end method

.method static synthetic c(LD1/A$f$a;)Lb8/u;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/A$f$a;->g:Lb8/u;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic d(LD1/A$f$a;)[B
    .locals 0

    .line 1
    iget-object p0, p0, LD1/A$f$a;->h:[B

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic e(LD1/A$f$a;)Landroid/net/Uri;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/A$f$a;->b:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic f(LD1/A$f$a;)Ljava/util/UUID;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/A$f$a;->a:Ljava/util/UUID;

    .line 2
    .line 3
    return-object p0
.end method

.method static synthetic g(LD1/A$f$a;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, LD1/A$f$a;->f:Z

    .line 2
    .line 3
    return p0
.end method

.method static synthetic h(LD1/A$f$a;)Lb8/v;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/A$f$a;->c:Lb8/v;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public i()LD1/A$f;
    .locals 2

    .line 1
    new-instance v0, LD1/A$f;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, LD1/A$f;-><init>(LD1/A$f$a;LD1/A$a;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public j(Z)LD1/A$f$a;
    .locals 0

    .line 1
    iput-boolean p1, p0, LD1/A$f$a;->f:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public k(Ljava/util/List;)LD1/A$f$a;
    .locals 0

    .line 1
    invoke-static {p1}, Lb8/u;->z(Ljava/util/Collection;)Lb8/u;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, LD1/A$f$a;->g:Lb8/u;

    .line 6
    .line 7
    return-object p0
.end method

.method public l([B)LD1/A$f$a;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    array-length v0, p1

    .line 4
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x0

    .line 10
    :goto_0
    iput-object p1, p0, LD1/A$f$a;->h:[B

    .line 11
    .line 12
    return-object p0
.end method

.method public m(Ljava/util/Map;)LD1/A$f$a;
    .locals 0

    .line 1
    invoke-static {p1}, Lb8/v;->c(Ljava/util/Map;)Lb8/v;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, LD1/A$f$a;->c:Lb8/v;

    .line 6
    .line 7
    return-object p0
.end method

.method public n(Landroid/net/Uri;)LD1/A$f$a;
    .locals 0

    .line 1
    iput-object p1, p0, LD1/A$f$a;->b:Landroid/net/Uri;

    .line 2
    .line 3
    return-object p0
.end method

.method public o(Z)LD1/A$f$a;
    .locals 0

    .line 1
    iput-boolean p1, p0, LD1/A$f$a;->d:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public p(Z)LD1/A$f$a;
    .locals 0

    .line 1
    iput-boolean p1, p0, LD1/A$f$a;->e:Z

    .line 2
    .line 3
    return-object p0
.end method
