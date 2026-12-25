.class public final synthetic LR2/D5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/D6;

.field public final synthetic r:LR2/c3$g;

.field public final synthetic s:LR2/D3;

.field public final synthetic t:LR2/q;


# direct methods
.method public synthetic constructor <init>(LR2/D6;LR2/c3$g;LR2/D3;LR2/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/D5;->q:LR2/D6;

    iput-object p2, p0, LR2/D5;->r:LR2/c3$g;

    iput-object p3, p0, LR2/D5;->s:LR2/D3;

    iput-object p4, p0, LR2/D5;->t:LR2/q;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LR2/D5;->q:LR2/D6;

    iget-object v1, p0, LR2/D5;->r:LR2/c3$g;

    iget-object v2, p0, LR2/D5;->s:LR2/D3;

    iget-object v3, p0, LR2/D5;->t:LR2/q;

    invoke-static {v0, v1, v2, v3}, LR2/D6;->j3(LR2/D6;LR2/c3$g;LR2/D3;LR2/q;)V

    return-void
.end method
