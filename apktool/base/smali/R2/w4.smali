.class public final synthetic LR2/w4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/H4;

.field public final synthetic r:LR2/O6;

.field public final synthetic s:I

.field public final synthetic t:LS2/q$b;

.field public final synthetic u:LR2/H4$i;


# direct methods
.method public synthetic constructor <init>(LR2/H4;LR2/O6;ILS2/q$b;LR2/H4$i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/w4;->q:LR2/H4;

    iput-object p2, p0, LR2/w4;->r:LR2/O6;

    iput p3, p0, LR2/w4;->s:I

    iput-object p4, p0, LR2/w4;->t:LS2/q$b;

    iput-object p5, p0, LR2/w4;->u:LR2/H4$i;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LR2/w4;->q:LR2/H4;

    iget-object v1, p0, LR2/w4;->r:LR2/O6;

    iget v2, p0, LR2/w4;->s:I

    iget-object v3, p0, LR2/w4;->t:LS2/q$b;

    iget-object v4, p0, LR2/w4;->u:LR2/H4$i;

    invoke-static {v0, v1, v2, v3, v4}, LR2/H4;->a0(LR2/H4;LR2/O6;ILS2/q$b;LR2/H4$i;)V

    return-void
.end method
