.class public final Lc0/a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc0/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc0/a;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field private final a:Lc0/h;

.field private b:Ld0/c;

.field final synthetic c:Lc0/a;


# direct methods
.method constructor <init>(Lc0/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lc0/a$b;->c:Lc0/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {p0}, Lc0/b;->a(Lc0/d;)Lc0/h;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    iput-object p1, p0, Lc0/a$b;->a:Lc0/h;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public B()J
    .locals 2

    .line 1
    iget-object v0, p0, Lc0/a$b;->c:Lc0/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lc0/a;->z()Lc0/a$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lc0/a$a;->h()J

    .line 8
    .line 9
    .line 10
    move-result-wide v0

    .line 11
    return-wide v0
.end method

.method public C(LK0/t;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lc0/a$b;->c:Lc0/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lc0/a;->z()Lc0/a$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lc0/a$a;->k(LK0/t;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public D()Lc0/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lc0/a$b;->a:Lc0/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public E(Ld0/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lc0/a$b;->b:Ld0/c;

    .line 2
    .line 3
    return-void
.end method

.method public F()La0/S;
    .locals 1

    .line 1
    iget-object v0, p0, Lc0/a$b;->c:Lc0/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lc0/a;->z()Lc0/a$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lc0/a$a;->e()La0/S;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public G(J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lc0/a$b;->c:Lc0/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lc0/a;->z()Lc0/a$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1, p2}, Lc0/a$a;->l(J)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public H()Ld0/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lc0/a$b;->b:Ld0/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public I(La0/S;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lc0/a$b;->c:Lc0/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lc0/a;->z()Lc0/a$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lc0/a$a;->i(La0/S;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public b(LK0/d;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lc0/a$b;->c:Lc0/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lc0/a;->z()Lc0/a$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1}, Lc0/a$a;->j(LK0/d;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public getDensity()LK0/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lc0/a$b;->c:Lc0/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lc0/a;->z()Lc0/a$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lc0/a$a;->f()LK0/d;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public getLayoutDirection()LK0/t;
    .locals 1

    .line 1
    iget-object v0, p0, Lc0/a$b;->c:Lc0/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lc0/a;->z()Lc0/a$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lc0/a$a;->g()LK0/t;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
