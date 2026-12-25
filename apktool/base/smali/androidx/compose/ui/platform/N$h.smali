.class final Landroidx/compose/ui/platform/N$h;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/N;->a(Landroidx/compose/ui/platform/AndroidComposeView;Lkotlin/jvm/functions/Function2;LG/m;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Landroidx/compose/ui/platform/t0;


# direct methods
.method constructor <init>(Landroidx/compose/ui/platform/t0;)V
    .locals 0

    iput-object p1, p0, Landroidx/compose/ui/platform/N$h;->r:Landroidx/compose/ui/platform/t0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(LG/Y;)LG/X;
    .locals 1

    .line 1
    iget-object p1, p0, Landroidx/compose/ui/platform/N$h;->r:Landroidx/compose/ui/platform/t0;

    .line 2
    .line 3
    new-instance v0, Landroidx/compose/ui/platform/N$h$a;

    .line 4
    .line 5
    invoke-direct {v0, p1}, Landroidx/compose/ui/platform/N$h$a;-><init>(Landroidx/compose/ui/platform/t0;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public bridge synthetic c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LG/Y;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/N$h;->a(LG/Y;)LG/X;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
