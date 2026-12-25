.class public final synthetic LR2/K4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LR2/I6;

.field public final synthetic r:I

.field public final synthetic s:I


# direct methods
.method public synthetic constructor <init>(LR2/I6;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/K4;->q:LR2/I6;

    iput p2, p0, LR2/K4;->r:I

    iput p3, p0, LR2/K4;->s:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LR2/K4;->q:LR2/I6;

    iget v1, p0, LR2/K4;->r:I

    iget v2, p0, LR2/K4;->s:I

    invoke-static {v0, v1, v2}, LR2/H4$c;->e(LR2/I6;II)V

    return-void
.end method
