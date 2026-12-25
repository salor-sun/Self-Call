.class public final synthetic Lg3/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic q:Lg3/c;


# direct methods
.method public synthetic constructor <init>(Lg3/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lg3/b;->q:Lg3/c;

    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lg3/b;->q:Lg3/c;

    check-cast p1, Ljava/io/IOException;

    invoke-static {v0, p1}, Lg3/c;->a(Lg3/c;Ljava/io/IOException;)LMa/D;

    move-result-object p1

    return-object p1
.end method
