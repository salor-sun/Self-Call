.class public final synthetic LR2/X3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR2/D3$e;


# instance fields
.field public final synthetic a:LD1/N$e;

.field public final synthetic b:LD1/N$e;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(LD1/N$e;LD1/N$e;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR2/X3;->a:LD1/N$e;

    iput-object p2, p0, LR2/X3;->b:LD1/N$e;

    iput p3, p0, LR2/X3;->c:I

    return-void
.end method


# virtual methods
.method public final a(LR2/c3$f;I)V
    .locals 3

    .line 1
    iget-object v0, p0, LR2/X3;->a:LD1/N$e;

    iget-object v1, p0, LR2/X3;->b:LD1/N$e;

    iget v2, p0, LR2/X3;->c:I

    invoke-static {v0, v1, v2, p1, p2}, LR2/D3$d;->u0(LD1/N$e;LD1/N$e;ILR2/c3$f;I)V

    return-void
.end method
