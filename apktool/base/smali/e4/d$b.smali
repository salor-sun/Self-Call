.class public final Le4/d$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le4/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private a:I

.field private b:Ljava/lang/String;

.field private c:Lj4/n;

.field private d:J

.field private e:J

.field private f:J

.field private g:Le4/j;

.field private h:Ld4/a;

.field private i:Ld4/c;

.field private j:Lg4/b;

.field private k:Z

.field private final l:Landroid/content/Context;


# direct methods
.method private constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 3
    iput v0, p0, Le4/d$b;->a:I

    .line 4
    const-string v0, "image_cache"

    iput-object v0, p0, Le4/d$b;->b:Ljava/lang/String;

    const-wide/32 v0, 0x2800000

    .line 5
    iput-wide v0, p0, Le4/d$b;->d:J

    const-wide/32 v0, 0xa00000

    .line 6
    iput-wide v0, p0, Le4/d$b;->e:J

    const-wide/32 v0, 0x200000

    .line 7
    iput-wide v0, p0, Le4/d$b;->f:J

    .line 8
    new-instance v0, Le4/c;

    invoke-direct {v0}, Le4/c;-><init>()V

    iput-object v0, p0, Le4/d$b;->g:Le4/j;

    .line 9
    iput-object p1, p0, Le4/d$b;->l:Landroid/content/Context;

    return-void
.end method

.method synthetic constructor <init>(Landroid/content/Context;Le4/e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Le4/d$b;-><init>(Landroid/content/Context;)V

    return-void
.end method

.method static bridge synthetic a(Le4/d$b;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Le4/d$b;->b:Ljava/lang/String;

    return-object p0
.end method

.method static bridge synthetic b(Le4/d$b;)Lj4/n;
    .locals 0

    .line 1
    iget-object p0, p0, Le4/d$b;->c:Lj4/n;

    return-object p0
.end method

.method static bridge synthetic c(Le4/d$b;)Ld4/a;
    .locals 0

    .line 1
    iget-object p0, p0, Le4/d$b;->h:Ld4/a;

    return-object p0
.end method

.method static bridge synthetic d(Le4/d$b;)Ld4/c;
    .locals 0

    .line 1
    iget-object p0, p0, Le4/d$b;->i:Ld4/c;

    return-object p0
.end method

.method static bridge synthetic e(Le4/d$b;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Le4/d$b;->l:Landroid/content/Context;

    return-object p0
.end method

.method static bridge synthetic f(Le4/d$b;)Lg4/b;
    .locals 0

    .line 1
    iget-object p0, p0, Le4/d$b;->j:Lg4/b;

    return-object p0
.end method

.method static bridge synthetic g(Le4/d$b;)Le4/j;
    .locals 0

    .line 1
    iget-object p0, p0, Le4/d$b;->g:Le4/j;

    return-object p0
.end method

.method static bridge synthetic h(Le4/d$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Le4/d$b;->k:Z

    return p0
.end method

.method static bridge synthetic i(Le4/d$b;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Le4/d$b;->d:J

    return-wide v0
.end method

.method static bridge synthetic j(Le4/d$b;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Le4/d$b;->e:J

    return-wide v0
.end method

.method static bridge synthetic k(Le4/d$b;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Le4/d$b;->f:J

    return-wide v0
.end method

.method static bridge synthetic l(Le4/d$b;)I
    .locals 0

    .line 1
    iget p0, p0, Le4/d$b;->a:I

    return p0
.end method

.method static bridge synthetic m(Le4/d$b;Lj4/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le4/d$b;->c:Lj4/n;

    return-void
.end method


# virtual methods
.method public n()Le4/d;
    .locals 1

    .line 1
    new-instance v0, Le4/d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Le4/d;-><init>(Le4/d$b;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
