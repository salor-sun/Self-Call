.class public Lb4/f;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field a:Lb4/b$r;

.field b:Lb4/e;

.field c:Ljava/lang/String;

.field d:Lb4/g$b;

.field e:Ljava/lang/String;

.field f:Lb4/g$b;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lb4/f;->a:Lb4/b$r;

    .line 3
    iput-object v0, p0, Lb4/f;->b:Lb4/e;

    .line 4
    iput-object v0, p0, Lb4/f;->c:Ljava/lang/String;

    .line 5
    iput-object v0, p0, Lb4/f;->d:Lb4/g$b;

    .line 6
    iput-object v0, p0, Lb4/f;->e:Ljava/lang/String;

    .line 7
    iput-object v0, p0, Lb4/f;->f:Lb4/g$b;

    return-void
.end method

.method public constructor <init>(Lb4/f;)V
    .locals 1

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lb4/f;->a:Lb4/b$r;

    .line 10
    iput-object v0, p0, Lb4/f;->b:Lb4/e;

    .line 11
    iput-object v0, p0, Lb4/f;->c:Ljava/lang/String;

    .line 12
    iput-object v0, p0, Lb4/f;->d:Lb4/g$b;

    .line 13
    iput-object v0, p0, Lb4/f;->e:Ljava/lang/String;

    .line 14
    iput-object v0, p0, Lb4/f;->f:Lb4/g$b;

    if-nez p1, :cond_0

    return-void

    .line 15
    :cond_0
    iget-object v0, p1, Lb4/f;->a:Lb4/b$r;

    iput-object v0, p0, Lb4/f;->a:Lb4/b$r;

    .line 16
    iget-object v0, p1, Lb4/f;->b:Lb4/e;

    iput-object v0, p0, Lb4/f;->b:Lb4/e;

    .line 17
    iget-object v0, p1, Lb4/f;->d:Lb4/g$b;

    iput-object v0, p0, Lb4/f;->d:Lb4/g$b;

    .line 18
    iget-object v0, p1, Lb4/f;->e:Ljava/lang/String;

    iput-object v0, p0, Lb4/f;->e:Ljava/lang/String;

    .line 19
    iget-object p1, p1, Lb4/f;->f:Lb4/g$b;

    iput-object p1, p0, Lb4/f;->f:Lb4/g$b;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)Lb4/f;
    .locals 2

    .line 1
    new-instance v0, Lb4/b;

    .line 2
    .line 3
    sget-object v1, Lb4/b$u;->r:Lb4/b$u;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lb4/b;-><init>(Lb4/b$u;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lb4/b;->d(Ljava/lang/String;)Lb4/b$r;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lb4/f;->a:Lb4/b$r;

    .line 13
    .line 14
    return-object p0
.end method

.method public b()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lb4/f;->a:Lb4/b$r;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lb4/b$r;->f()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public c()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lb4/f;->b:Lb4/e;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public d()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lb4/f;->c:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public e()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lb4/f;->e:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public f()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lb4/f;->d:Lb4/g$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public g()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lb4/f;->f:Lb4/g$b;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public h(FFFF)Lb4/f;
    .locals 1

    .line 1
    new-instance v0, Lb4/g$b;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p3, p4}, Lb4/g$b;-><init>(FFFF)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lb4/f;->f:Lb4/g$b;

    .line 7
    .line 8
    return-object p0
.end method
