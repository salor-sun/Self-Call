.class final LS3/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LS3/b;


# instance fields
.field private final q:Landroid/content/Context;

.field final r:LS3/b$a;


# direct methods
.method constructor <init>(Landroid/content/Context;LS3/b$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, LS3/d;->q:Landroid/content/Context;

    .line 9
    .line 10
    iput-object p2, p0, LS3/d;->r:LS3/b$a;

    .line 11
    .line 12
    return-void
.end method

.method private i()V
    .locals 2

    .line 1
    iget-object v0, p0, LS3/d;->q:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, LS3/r;->a(Landroid/content/Context;)LS3/r;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LS3/d;->r:LS3/b$a;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LS3/r;->d(LS3/b$a;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method private l()V
    .locals 2

    .line 1
    iget-object v0, p0, LS3/d;->q:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, LS3/r;->a(Landroid/content/Context;)LS3/r;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LS3/d;->r:LS3/b$a;

    .line 8
    .line 9
    invoke-virtual {v0, v1}, LS3/r;->e(LS3/b$a;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a()V
    .locals 0

    .line 1
    invoke-direct {p0}, LS3/d;->l()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public c()V
    .locals 0

    .line 1
    invoke-direct {p0}, LS3/d;->i()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public d()V
    .locals 0

    .line 1
    return-void
.end method
