.class public final synthetic LR2/B5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG1/m;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(III)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LR2/B5;->a:I

    iput p2, p0, LR2/B5;->b:I

    iput p3, p0, LR2/B5;->c:I

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget v0, p0, LR2/B5;->a:I

    iget v1, p0, LR2/B5;->b:I

    iget v2, p0, LR2/B5;->c:I

    check-cast p1, LR2/I6;

    invoke-static {v0, v1, v2, p1}, LR2/D6;->Z2(IIILR2/I6;)V

    return-void
.end method
