.class final Lo0/E$b;
.super Lo0/T;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo0/E;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation


# instance fields
.field final synthetic M:Lo0/E;


# direct methods
.method public constructor <init>(Lo0/E;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo0/E$b;->M:Lo0/E;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lo0/T;-><init>(Lo0/d0;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public U(J)Landroidx/compose/ui/layout/m;
    .locals 2

    .line 1
    iget-object v0, p0, Lo0/E$b;->M:Lo0/E;

    .line 2
    .line 3
    invoke-static {p0, p1, p2}, Lo0/T;->G1(Lo0/T;J)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1, p2}, LK0/b;->a(J)LK0/b;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Lo0/E;->r3(LK0/b;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Lo0/E;->n3()Lo0/D;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0}, Lo0/E;->o3()Lo0/d0;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Lo0/d0;->m2()Lo0/T;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Lbb/n;->d(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-interface {v1, p0, v0, p1, p2}, Lo0/D;->d0(Landroidx/compose/ui/layout/j;Lm0/r;J)Lm0/t;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {p0, p1}, Lo0/T;->H1(Lo0/T;Lm0/t;)V

    .line 33
    .line 34
    .line 35
    return-object p0
.end method

.method public c1(Lm0/a;)I
    .locals 2

    .line 1
    invoke-static {p0, p1}, Lo0/F;->a(Lo0/S;Lm0/a;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lo0/T;->K1()Lq/K;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1, p1, v0}, Lq/K;->u(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    return v0
.end method
