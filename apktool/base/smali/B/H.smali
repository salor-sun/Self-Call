.class public final synthetic LB/H;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lab/a;


# instance fields
.field public final synthetic q:LB/P;

.field public final synthetic r:Ly0/d$d;

.field public final synthetic s:Landroidx/compose/ui/platform/a1;


# direct methods
.method public synthetic constructor <init>(LB/P;Ly0/d$d;Landroidx/compose/ui/platform/a1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB/H;->q:LB/P;

    iput-object p2, p0, LB/H;->r:Ly0/d$d;

    iput-object p3, p0, LB/H;->s:Landroidx/compose/ui/platform/a1;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LB/H;->q:LB/P;

    iget-object v1, p0, LB/H;->r:Ly0/d$d;

    iget-object v2, p0, LB/H;->s:Landroidx/compose/ui/platform/a1;

    invoke-static {v0, v1, v2}, LB/P;->a(LB/P;Ly0/d$d;Landroidx/compose/ui/platform/a1;)LMa/D;

    move-result-object v0

    return-object v0
.end method
