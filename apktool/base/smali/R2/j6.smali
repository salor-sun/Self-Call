.class public final synthetic LR2/j6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/D6;

.field public final synthetic r:LR2/c3$g;

.field public final synthetic s:I

.field public final synthetic t:LR2/D3;

.field public final synthetic u:I

.field public final synthetic v:LR2/D6$e;


# direct methods
.method public synthetic constructor <init>(LR2/D6;LR2/c3$g;ILR2/D3;ILR2/D6$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/j6;->q:LR2/D6;

    iput-object p2, p0, LR2/j6;->r:LR2/c3$g;

    iput p3, p0, LR2/j6;->s:I

    iput-object p4, p0, LR2/j6;->t:LR2/D3;

    iput p5, p0, LR2/j6;->u:I

    iput-object p6, p0, LR2/j6;->v:LR2/D6$e;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget-object v0, p0, LR2/j6;->q:LR2/D6;

    iget-object v1, p0, LR2/j6;->r:LR2/c3$g;

    iget v2, p0, LR2/j6;->s:I

    iget-object v3, p0, LR2/j6;->t:LR2/D3;

    iget v4, p0, LR2/j6;->u:I

    iget-object v5, p0, LR2/j6;->v:LR2/D6$e;

    invoke-static/range {v0 .. v5}, LR2/D6;->g3(LR2/D6;LR2/c3$g;ILR2/D3;ILR2/D6$e;)V

    return-void
.end method
