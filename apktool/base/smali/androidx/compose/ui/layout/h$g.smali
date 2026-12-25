.class final Landroidx/compose/ui/layout/h$g;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/layout/h;->v(Landroidx/compose/ui/layout/h$b;Lo0/l0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Landroidx/compose/ui/layout/h$b;


# direct methods
.method constructor <init>(Landroidx/compose/ui/layout/h$b;)V
    .locals 0

    iput-object p1, p0, Landroidx/compose/ui/layout/h$g;->r:Landroidx/compose/ui/layout/h$b;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/h$g;->r:Landroidx/compose/ui/layout/h$b;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/layout/h$b;->a()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Landroidx/compose/ui/layout/h$g;->r:Landroidx/compose/ui/layout/h$b;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroidx/compose/ui/layout/h$b;->c()LG/t1;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-interface {v0}, LG/t1;->deactivate()V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/layout/h$g;->a()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object v0
.end method
