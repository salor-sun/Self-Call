.class public final synthetic Ly0/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:La0/o0;

.field public final synthetic r:I

.field public final synthetic s:I


# direct methods
.method public synthetic constructor <init>(La0/o0;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly0/l;->q:La0/o0;

    iput p2, p0, Ly0/l;->r:I

    iput p3, p0, Ly0/l;->s:I

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Ly0/l;->q:La0/o0;

    iget v1, p0, Ly0/l;->r:I

    iget v2, p0, Ly0/l;->s:I

    check-cast p1, Ly0/v;

    invoke-static {v0, v1, v2, p1}, Ly0/m;->b(La0/o0;IILy0/v;)LMa/D;

    move-result-object p1

    return-object p1
.end method
