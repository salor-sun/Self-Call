.class public final synthetic LR2/e4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/H4;

.field public final synthetic r:I

.field public final synthetic s:LS2/q$b;

.field public final synthetic t:LR2/H4$i;

.field public final synthetic u:Z


# direct methods
.method public synthetic constructor <init>(LR2/H4;ILS2/q$b;LR2/H4$i;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/e4;->q:LR2/H4;

    iput p2, p0, LR2/e4;->r:I

    iput-object p3, p0, LR2/e4;->s:LS2/q$b;

    iput-object p4, p0, LR2/e4;->t:LR2/H4$i;

    iput-boolean p5, p0, LR2/e4;->u:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LR2/e4;->q:LR2/H4;

    iget v1, p0, LR2/e4;->r:I

    iget-object v2, p0, LR2/e4;->s:LS2/q$b;

    iget-object v3, p0, LR2/e4;->t:LR2/H4$i;

    iget-boolean v4, p0, LR2/e4;->u:Z

    invoke-static {v0, v1, v2, v3, v4}, LR2/H4;->f0(LR2/H4;ILS2/q$b;LR2/H4$i;Z)V

    return-void
.end method
