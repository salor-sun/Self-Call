.class public final synthetic LB/L;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:LB/P;

.field public final synthetic r:Ly0/d$d;


# direct methods
.method public synthetic constructor <init>(LB/P;Ly0/d$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB/L;->q:LB/P;

    iput-object p2, p0, LB/L;->r:Ly0/d$d;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LB/L;->q:LB/P;

    iget-object v1, p0, LB/L;->r:Ly0/d$d;

    check-cast p1, Landroidx/compose/ui/graphics/f;

    invoke-static {v0, v1, p1}, LB/P;->f(LB/P;Ly0/d$d;Landroidx/compose/ui/graphics/f;)LMa/D;

    move-result-object p1

    return-object p1
.end method
