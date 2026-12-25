.class public final synthetic Lexpo/modules/kotlin/views/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic q:Lexpo/modules/kotlin/views/p;


# direct methods
.method public synthetic constructor <init>(Lexpo/modules/kotlin/views/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lexpo/modules/kotlin/views/o;->q:Lexpo/modules/kotlin/views/p;

    return-void
.end method


# virtual methods
.method public final w(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lexpo/modules/kotlin/views/o;->q:Lexpo/modules/kotlin/views/p;

    check-cast p1, Landroid/content/Context;

    check-cast p2, LL9/c;

    invoke-static {v0, p1, p2}, Lexpo/modules/kotlin/views/p;->a(Lexpo/modules/kotlin/views/p;Landroid/content/Context;LL9/c;)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method
