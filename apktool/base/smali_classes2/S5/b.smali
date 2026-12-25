.class public final synthetic LS5/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic q:LS5/c;

.field public final synthetic r:I


# direct methods
.method public synthetic constructor <init>(LS5/c;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LS5/b;->q:LS5/c;

    iput p2, p0, LS5/b;->r:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LS5/b;->q:LS5/c;

    iget v1, p0, LS5/b;->r:I

    invoke-static {v0, v1}, LS5/c;->a(LS5/c;I)V

    return-void
.end method
