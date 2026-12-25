.class public final synthetic LN1/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LN1/y$a;

.field public final synthetic r:I


# direct methods
.method public synthetic constructor <init>(LN1/y$a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN1/o;->q:LN1/y$a;

    iput p2, p0, LN1/o;->r:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LN1/o;->q:LN1/y$a;

    iget v1, p0, LN1/o;->r:I

    invoke-static {v0, v1}, LN1/y$a;->j(LN1/y$a;I)V

    return-void
.end method
