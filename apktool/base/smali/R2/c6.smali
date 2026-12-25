.class public final synthetic LR2/c6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/m;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LR2/c6;->a:I

    iput p2, p0, LR2/c6;->b:I

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, LR2/c6;->a:I

    iget v1, p0, LR2/c6;->b:I

    check-cast p1, LR2/I6;

    invoke-static {v0, v1, p1}, LR2/D6;->o3(IILR2/I6;)V

    return-void
.end method
