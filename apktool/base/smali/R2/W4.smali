.class public final synthetic LR2/W4;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/D6$b;


# instance fields
.field public final synthetic a:LR2/D6;

.field public final synthetic b:I

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(LR2/D6;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/W4;->a:LR2/D6;

    iput p2, p0, LR2/W4;->b:I

    iput p3, p0, LR2/W4;->c:I

    return-void
.end method


# virtual methods
.method public final a(LR2/I6;LR2/c3$g;)V
    .locals 3

    .line 1
    iget-object v0, p0, LR2/W4;->a:LR2/D6;

    iget v1, p0, LR2/W4;->b:I

    iget v2, p0, LR2/W4;->c:I

    invoke-static {v0, v1, v2, p1, p2}, LR2/D6;->w3(LR2/D6;IILR2/I6;LR2/c3$g;)V

    return-void
.end method
