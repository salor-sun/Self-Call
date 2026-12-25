.class public final synthetic LR2/Z3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/D3$e;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(ZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LR2/Z3;->a:Z

    iput p2, p0, LR2/Z3;->b:I

    return-void
.end method


# virtual methods
.method public final a(LR2/c3$f;I)V
    .locals 2

    .line 1
    iget-boolean v0, p0, LR2/Z3;->a:Z

    iget v1, p0, LR2/Z3;->b:I

    invoke-static {v0, v1, p1, p2}, LR2/D3$d;->r0(ZILR2/c3$f;I)V

    return-void
.end method
