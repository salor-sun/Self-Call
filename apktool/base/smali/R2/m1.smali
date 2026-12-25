.class public final synthetic LR2/m1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/N1$d;


# instance fields
.field public final synthetic a:LR2/N1;

.field public final synthetic b:I

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(LR2/N1;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/m1;->a:LR2/N1;

    iput p2, p0, LR2/m1;->b:I

    iput p3, p0, LR2/m1;->c:I

    return-void
.end method


# virtual methods
.method public final a(LR2/r;I)V
    .locals 3

    .line 1
    iget-object v0, p0, LR2/m1;->a:LR2/N1;

    iget v1, p0, LR2/m1;->b:I

    iget v2, p0, LR2/m1;->c:I

    invoke-static {v0, v1, v2, p1, p2}, LR2/N1;->l1(LR2/N1;IILR2/r;I)V

    return-void
.end method
