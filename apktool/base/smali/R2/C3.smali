.class public final synthetic LR2/C3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/D3$a;

.field public final synthetic r:LR2/c3$i;

.field public final synthetic s:Z

.field public final synthetic t:LR2/c3$g;

.field public final synthetic u:LD1/N$b;


# direct methods
.method public synthetic constructor <init>(LR2/D3$a;LR2/c3$i;ZLR2/c3$g;LD1/N$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/C3;->q:LR2/D3$a;

    iput-object p2, p0, LR2/C3;->r:LR2/c3$i;

    iput-boolean p3, p0, LR2/C3;->s:Z

    iput-object p4, p0, LR2/C3;->t:LR2/c3$g;

    iput-object p5, p0, LR2/C3;->u:LD1/N$b;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LR2/C3;->q:LR2/D3$a;

    iget-object v1, p0, LR2/C3;->r:LR2/c3$i;

    iget-boolean v2, p0, LR2/C3;->s:Z

    iget-object v3, p0, LR2/C3;->t:LR2/c3$g;

    iget-object v4, p0, LR2/C3;->u:LD1/N$b;

    invoke-static {v0, v1, v2, v3, v4}, LR2/D3$a;->c(LR2/D3$a;LR2/c3$i;ZLR2/c3$g;LD1/N$b;)V

    return-void
.end method
