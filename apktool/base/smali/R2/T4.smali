.class public final synthetic LR2/T4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/R4$e;

.field public final synthetic r:LR2/q;

.field public final synthetic s:LS2/q$b;

.field public final synthetic t:LR2/h;

.field public final synthetic u:Z


# direct methods
.method public synthetic constructor <init>(LR2/R4$e;LR2/q;LS2/q$b;LR2/h;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/T4;->q:LR2/R4$e;

    iput-object p2, p0, LR2/T4;->r:LR2/q;

    iput-object p3, p0, LR2/T4;->s:LS2/q$b;

    iput-object p4, p0, LR2/T4;->t:LR2/h;

    iput-boolean p5, p0, LR2/T4;->u:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LR2/T4;->q:LR2/R4$e;

    iget-object v1, p0, LR2/T4;->r:LR2/q;

    iget-object v2, p0, LR2/T4;->s:LS2/q$b;

    iget-object v3, p0, LR2/T4;->t:LR2/h;

    iget-boolean v4, p0, LR2/T4;->u:Z

    invoke-static {v0, v1, v2, v3, v4}, LR2/R4$e;->x(LR2/R4$e;LR2/q;LS2/q$b;LR2/h;Z)V

    return-void
.end method
