.class final Landroidx/compose/ui/focus/k$b;
.super Lbb/p;
.source "SourceFile"

# interfaces
.implements Lab/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/focus/k;->V1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic r:Lbb/D;

.field final synthetic s:Landroidx/compose/ui/focus/k;


# direct methods
.method constructor <init>(Lbb/D;Landroidx/compose/ui/focus/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/focus/k$b;->r:Lbb/D;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/compose/ui/focus/k$b;->s:Landroidx/compose/ui/focus/k;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lbb/p;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/compose/ui/focus/k$b;->r:Lbb/D;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/compose/ui/focus/k$b;->s:Landroidx/compose/ui/focus/k;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroidx/compose/ui/focus/k;->R1()Landroidx/compose/ui/focus/f;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iput-object v1, v0, Lbb/D;->q:Ljava/lang/Object;

    .line 10
    .line 11
    return-void
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/focus/k$b;->a()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LMa/D;->a:LMa/D;

    .line 5
    .line 6
    return-object v0
.end method
