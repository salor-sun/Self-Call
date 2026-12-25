.class final Landroidx/compose/ui/layout/w$d;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/layout/w;-><init>(Landroidx/compose/ui/layout/x;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Landroidx/compose/ui/layout/w;


# direct methods
.method constructor <init>(Landroidx/compose/ui/layout/w;)V
    .locals 0

    iput-object p1, p0, Landroidx/compose/ui/layout/w$d;->r:Landroidx/compose/ui/layout/w;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Lo0/I;Landroidx/compose/ui/layout/w;)V
    .locals 2

    .line 1
    iget-object p2, p0, Landroidx/compose/ui/layout/w$d;->r:Landroidx/compose/ui/layout/w;

    .line 2
    .line 3
    invoke-virtual {p1}, Lo0/I;->z0()Landroidx/compose/ui/layout/h;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Landroidx/compose/ui/layout/h;

    .line 10
    .line 11
    iget-object v1, p0, Landroidx/compose/ui/layout/w$d;->r:Landroidx/compose/ui/layout/w;

    .line 12
    .line 13
    invoke-static {v1}, Landroidx/compose/ui/layout/w;->a(Landroidx/compose/ui/layout/w;)Landroidx/compose/ui/layout/x;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {v0, p1, v1}, Landroidx/compose/ui/layout/h;-><init>(Lo0/I;Landroidx/compose/ui/layout/x;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, Lo0/I;->M1(Landroidx/compose/ui/layout/h;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-static {p2, v0}, Landroidx/compose/ui/layout/w;->c(Landroidx/compose/ui/layout/w;Landroidx/compose/ui/layout/h;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Landroidx/compose/ui/layout/w$d;->r:Landroidx/compose/ui/layout/w;

    .line 27
    .line 28
    invoke-static {p1}, Landroidx/compose/ui/layout/w;->b(Landroidx/compose/ui/layout/w;)Landroidx/compose/ui/layout/h;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-virtual {p1}, Landroidx/compose/ui/layout/h;->D()V

    .line 33
    .line 34
    .line 35
    iget-object p1, p0, Landroidx/compose/ui/layout/w$d;->r:Landroidx/compose/ui/layout/w;

    .line 36
    .line 37
    invoke-static {p1}, Landroidx/compose/ui/layout/w;->b(Landroidx/compose/ui/layout/w;)Landroidx/compose/ui/layout/h;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    iget-object p2, p0, Landroidx/compose/ui/layout/w$d;->r:Landroidx/compose/ui/layout/w;

    .line 42
    .line 43
    invoke-static {p2}, Landroidx/compose/ui/layout/w;->a(Landroidx/compose/ui/layout/w;)Landroidx/compose/ui/layout/x;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    invoke-virtual {p1, p2}, Landroidx/compose/ui/layout/h;->N(Landroidx/compose/ui/layout/x;)V

    .line 48
    .line 49
    .line 50
    return-void
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lo0/I;

    .line 2
    .line 3
    check-cast p2, Landroidx/compose/ui/layout/w;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/layout/w$d;->a(Lo0/I;Landroidx/compose/ui/layout/w;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, LMa/D;->a:LMa/D;

    .line 9
    .line 10
    return-object p1
.end method
