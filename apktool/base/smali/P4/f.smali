.class public final synthetic LP4/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LP4/g;

.field public final synthetic r:I

.field public final synthetic s:I


# direct methods
.method public synthetic constructor <init>(LP4/g;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LP4/f;->q:LP4/g;

    iput p2, p0, LP4/f;->r:I

    iput p3, p0, LP4/f;->s:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LP4/f;->q:LP4/g;

    iget v1, p0, LP4/f;->r:I

    iget v2, p0, LP4/f;->s:I

    invoke-static {v0, v1, v2}, LP4/g;->e(LP4/g;II)V

    return-void
.end method
