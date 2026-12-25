.class public final synthetic LR2/i6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/D6;

.field public final synthetic r:LR2/c3$g;

.field public final synthetic s:LR2/O6;

.field public final synthetic t:LR2/D3;

.field public final synthetic u:I

.field public final synthetic v:I

.field public final synthetic w:LR2/D6$e;


# direct methods
.method public synthetic constructor <init>(LR2/D6;LR2/c3$g;LR2/O6;LR2/D3;IILR2/D6$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/i6;->q:LR2/D6;

    iput-object p2, p0, LR2/i6;->r:LR2/c3$g;

    iput-object p3, p0, LR2/i6;->s:LR2/O6;

    iput-object p4, p0, LR2/i6;->t:LR2/D3;

    iput p5, p0, LR2/i6;->u:I

    iput p6, p0, LR2/i6;->v:I

    iput-object p7, p0, LR2/i6;->w:LR2/D6$e;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, LR2/i6;->q:LR2/D6;

    iget-object v1, p0, LR2/i6;->r:LR2/c3$g;

    iget-object v2, p0, LR2/i6;->s:LR2/O6;

    iget-object v3, p0, LR2/i6;->t:LR2/D3;

    iget v4, p0, LR2/i6;->u:I

    iget v5, p0, LR2/i6;->v:I

    iget-object v6, p0, LR2/i6;->w:LR2/D6$e;

    invoke-static/range {v0 .. v6}, LR2/D6;->x(LR2/D6;LR2/c3$g;LR2/O6;LR2/D3;IILR2/D6$e;)V

    return-void
.end method
