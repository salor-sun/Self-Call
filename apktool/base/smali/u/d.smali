.class public final synthetic Lu/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic q:Landroidx/compose/ui/e;

.field public final synthetic r:Lkotlin/jvm/functions/Function1;

.field public final synthetic s:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu/d;->q:Landroidx/compose/ui/e;

    iput-object p2, p0, Lu/d;->r:Lkotlin/jvm/functions/Function1;

    iput p3, p0, Lu/d;->s:I

    return-void
.end method


# virtual methods
.method public final w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lu/d;->q:Landroidx/compose/ui/e;

    iget-object v1, p0, Lu/d;->r:Lkotlin/jvm/functions/Function1;

    iget v2, p0, Lu/d;->s:I

    check-cast p1, LG/m;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p2

    invoke-static {v0, v1, v2, p1, p2}, Lu/e;->a(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;ILG/m;I)LMa/D;

    move-result-object p1

    return-object p1
.end method
