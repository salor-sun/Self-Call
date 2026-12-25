.class public final synthetic LW0/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LW0/h$e;

.field public final synthetic r:I


# direct methods
.method public synthetic constructor <init>(LW0/h$e;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LW0/j;->q:LW0/h$e;

    iput p2, p0, LW0/j;->r:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LW0/j;->q:LW0/h$e;

    iget v1, p0, LW0/j;->r:I

    invoke-static {v0, v1}, LW0/h$e;->b(LW0/h$e;I)V

    return-void
.end method
