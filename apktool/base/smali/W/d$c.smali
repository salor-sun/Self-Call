.class final LW/d$c;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LW/d;->Q0(LW/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:LW/b;


# direct methods
.method constructor <init>(LW/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LW/d$c;->r:LW/b;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(LW/d;)Lo0/E0;
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/e$c;->e0()Landroidx/compose/ui/e$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/e$c;->t1()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    sget-object p1, Lo0/E0;->r:Lo0/E0;

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    invoke-static {p1}, LW/d;->P1(LW/d;)LW/f;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v1, p0, LW/d$c;->r:LW/b;

    .line 21
    .line 22
    invoke-interface {v0, v1}, LW/f;->Q0(LW/b;)V

    .line 23
    .line 24
    .line 25
    :cond_1
    const/4 v0, 0x0

    .line 26
    invoke-static {p1, v0}, LW/d;->R1(LW/d;LW/f;)V

    .line 27
    .line 28
    .line 29
    invoke-static {p1, v0}, LW/d;->Q1(LW/d;LW/d;)V

    .line 30
    .line 31
    .line 32
    sget-object p1, Lo0/E0;->q:Lo0/E0;

    .line 33
    .line 34
    return-object p1
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LW/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LW/d$c;->a(LW/d;)Lo0/E0;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
