.class public final synthetic LR2/X5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/m;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(ZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LR2/X5;->a:Z

    iput p2, p0, LR2/X5;->b:I

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, LR2/X5;->a:Z

    iget v1, p0, LR2/X5;->b:I

    check-cast p1, LR2/I6;

    invoke-static {v0, v1, p1}, LR2/D6;->B2(ZILR2/I6;)V

    return-void
.end method
