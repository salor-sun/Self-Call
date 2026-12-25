.class public abstract LSb/i$d;
.super LSb/i;
.source "SourceFile"

# interfaces
.implements LSb/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LSb/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LSb/i$d$a;
    }
.end annotation


# instance fields
.field private final r:LSb/h;


# direct methods
.method protected constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, LSb/i;-><init>()V

    .line 2
    invoke-static {}, LSb/h;->t()LSb/h;

    move-result-object v0

    iput-object v0, p0, LSb/i$d;->r:LSb/h;

    return-void
.end method

.method protected constructor <init>(LSb/i$c;)V
    .locals 0

    .line 3
    invoke-direct {p0}, LSb/i;-><init>()V

    .line 4
    invoke-static {p1}, LSb/i$c;->m(LSb/i$c;)LSb/h;

    move-result-object p1

    iput-object p1, p0, LSb/i$d;->r:LSb/h;

    return-void
.end method

.method static synthetic q(LSb/i$d;)LSb/h;
    .locals 0

    .line 1
    iget-object p0, p0, LSb/i$d;->r:LSb/h;

    .line 2
    .line 3
    return-object p0
.end method

.method private z(LSb/i$f;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, LSb/i$f;->b()LSb/p;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-interface {p0}, LSb/q;->h()LSb/p;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 13
    .line 14
    const-string v0, "This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings."

    .line 15
    .line 16
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p1
.end method


# virtual methods
.method protected l()V
    .locals 1

    .line 1
    iget-object v0, p0, LSb/i$d;->r:LSb/h;

    .line 2
    .line 3
    invoke-virtual {v0}, LSb/h;->q()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method protected o(LSb/e;LSb/f;LSb/g;I)Z
    .locals 6

    .line 1
    iget-object v0, p0, LSb/i$d;->r:LSb/h;

    .line 2
    .line 3
    invoke-interface {p0}, LSb/q;->h()LSb/p;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    move-object v2, p1

    .line 8
    move-object v3, p2

    .line 9
    move-object v4, p3

    .line 10
    move v5, p4

    .line 11
    invoke-static/range {v0 .. v5}, LSb/i;->i(LSb/h;LSb/p;LSb/e;LSb/f;LSb/g;I)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method protected r()Z
    .locals 1

    .line 1
    iget-object v0, p0, LSb/i$d;->r:LSb/h;

    .line 2
    .line 3
    invoke-virtual {v0}, LSb/h;->n()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method protected t()I
    .locals 1

    .line 1
    iget-object v0, p0, LSb/i$d;->r:LSb/h;

    .line 2
    .line 3
    invoke-virtual {v0}, LSb/h;->k()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final u(LSb/i$f;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-direct {p0, p1}, LSb/i$d;->z(LSb/i$f;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LSb/i$d;->r:LSb/h;

    .line 5
    .line 6
    iget-object v1, p1, LSb/i$f;->d:LSb/i$e;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, LSb/h;->h(LSb/h$b;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    iget-object p1, p1, LSb/i$f;->b:Ljava/lang/Object;

    .line 15
    .line 16
    return-object p1

    .line 17
    :cond_0
    invoke-virtual {p1, v0}, LSb/i$f;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public final v(LSb/i$f;I)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-direct {p0, p1}, LSb/i$d;->z(LSb/i$f;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LSb/i$d;->r:LSb/h;

    .line 5
    .line 6
    iget-object v1, p1, LSb/i$f;->d:LSb/i$e;

    .line 7
    .line 8
    invoke-virtual {v0, v1, p2}, LSb/h;->i(LSb/h$b;I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    invoke-virtual {p1, p2}, LSb/i$f;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public final w(LSb/i$f;)I
    .locals 1

    .line 1
    invoke-direct {p0, p1}, LSb/i$d;->z(LSb/i$f;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LSb/i$d;->r:LSb/h;

    .line 5
    .line 6
    iget-object p1, p1, LSb/i$f;->d:LSb/i$e;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LSb/h;->j(LSb/h$b;)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public final x(LSb/i$f;)Z
    .locals 1

    .line 1
    invoke-direct {p0, p1}, LSb/i$d;->z(LSb/i$f;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LSb/i$d;->r:LSb/h;

    .line 5
    .line 6
    iget-object p1, p1, LSb/i$f;->d:LSb/i$e;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, LSb/h;->m(LSb/h$b;)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method protected y()LSb/i$d$a;
    .locals 3

    .line 1
    new-instance v0, LSb/i$d$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, p0, v1, v2}, LSb/i$d$a;-><init>(LSb/i$d;ZLSb/i$a;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
