.class public final synthetic Ln9/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ln9/p;

    invoke-static {p1}, Lexpo/modules/fetch/NativeResponse;->U(Ln9/p;)Ljava/lang/CharSequence;

    move-result-object p1

    return-object p1
.end method
