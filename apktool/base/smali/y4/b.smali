.class public Ly4/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ly4/b$a;
    }
.end annotation


# instance fields
.field private final a:Lj4/f;

.field private final b:Ly4/h;

.field private final c:Lj4/n;


# direct methods
.method private constructor <init>(Ly4/b$a;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, Ly4/b$a;->a(Ly4/b$a;)Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 4
    invoke-static {p1}, Ly4/b$a;->a(Ly4/b$a;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lj4/f;->f(Ljava/util/List;)Lj4/f;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 5
    :goto_0
    iput-object v0, p0, Ly4/b;->a:Lj4/f;

    .line 6
    invoke-static {p1}, Ly4/b$a;->b(Ly4/b$a;)Lj4/n;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 7
    invoke-static {p1}, Ly4/b$a;->b(Ly4/b$a;)Lj4/n;

    move-result-object v0

    goto :goto_1

    .line 8
    :cond_1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lj4/o;->a(Ljava/lang/Object;)Lj4/n;

    move-result-object v0

    :goto_1
    iput-object v0, p0, Ly4/b;->c:Lj4/n;

    .line 9
    invoke-static {p1}, Ly4/b$a;->d(Ly4/b$a;)Ly4/h;

    move-result-object v0

    iput-object v0, p0, Ly4/b;->b:Ly4/h;

    .line 10
    invoke-static {p1}, Ly4/b$a;->c(Ly4/b$a;)LV4/g;

    return-void
.end method

.method synthetic constructor <init>(Ly4/b$a;Ly4/c;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ly4/b;-><init>(Ly4/b$a;)V

    return-void
.end method

.method public static e()Ly4/b$a;
    .locals 1

    .line 1
    new-instance v0, Ly4/b$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ly4/b$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public a()Lj4/f;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/b;->a:Lj4/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()Lj4/n;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/b;->c:Lj4/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()LV4/g;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public d()Ly4/h;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/b;->b:Ly4/h;

    .line 2
    .line 3
    return-object v0
.end method
