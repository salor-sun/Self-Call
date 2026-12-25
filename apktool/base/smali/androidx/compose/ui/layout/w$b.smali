.class final Landroidx/compose/ui/layout/w$b;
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

    iput-object p1, p0, Landroidx/compose/ui/layout/w$b;->r:Landroidx/compose/ui/layout/w;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Lo0/I;LG/y;)V
    .locals 0

    .line 1
    iget-object p1, p0, Landroidx/compose/ui/layout/w$b;->r:Landroidx/compose/ui/layout/w;

    .line 2
    .line 3
    invoke-static {p1}, Landroidx/compose/ui/layout/w;->b(Landroidx/compose/ui/layout/w;)Landroidx/compose/ui/layout/h;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1, p2}, Landroidx/compose/ui/layout/h;->M(LG/y;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public bridge synthetic w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lo0/I;

    .line 2
    .line 3
    check-cast p2, LG/y;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/ui/layout/w$b;->a(Lo0/I;LG/y;)V

    .line 6
    .line 7
    .line 8
    sget-object p1, LMa/D;->a:LMa/D;

    .line 9
    .line 10
    return-object p1
.end method
