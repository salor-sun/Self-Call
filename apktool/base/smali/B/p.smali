.class public final synthetic LB/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:Ly0/R0;

.field public final synthetic r:LK0/t;

.field public final synthetic s:Ljava/util/List;

.field public final synthetic t:Ly0/d;

.field public final synthetic u:LK0/d;

.field public final synthetic v:LB0/h$b;


# direct methods
.method public synthetic constructor <init>(Ly0/R0;LK0/t;Ljava/util/List;Ly0/d;LK0/d;LB0/h$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB/p;->q:Ly0/R0;

    iput-object p2, p0, LB/p;->r:LK0/t;

    iput-object p3, p0, LB/p;->s:Ljava/util/List;

    iput-object p4, p0, LB/p;->t:Ly0/d;

    iput-object p5, p0, LB/p;->u:LK0/d;

    iput-object p6, p0, LB/p;->v:LB0/h$b;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, LB/p;->q:Ly0/R0;

    iget-object v1, p0, LB/p;->r:LK0/t;

    iget-object v2, p0, LB/p;->s:Ljava/util/List;

    iget-object v3, p0, LB/p;->t:Ly0/d;

    iget-object v4, p0, LB/p;->u:LK0/d;

    iget-object v5, p0, LB/p;->v:LB0/h$b;

    invoke-static/range {v0 .. v5}, LB/r;->b(Ly0/R0;LK0/t;Ljava/util/List;Ly0/d;LK0/d;LB0/h$b;)V

    return-void
.end method
