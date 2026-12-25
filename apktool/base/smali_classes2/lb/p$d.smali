.class public final Llb/p$d;
.super Llb/p;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llb/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field private final a:Llb/n$e;

.field private final b:Llb/n$e;


# direct methods
.method public constructor <init>(Llb/n$e;Llb/n$e;)V
    .locals 1

    .line 1
    const-string v0, "getterSignature"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, v0}, Llb/p;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Llb/p$d;->a:Llb/n$e;

    .line 11
    .line 12
    iput-object p2, p0, Llb/p$d;->b:Llb/n$e;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Llb/p$d;->a:Llb/n$e;

    .line 2
    .line 3
    invoke-virtual {v0}, Llb/n$e;->a()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final b()Llb/n$e;
    .locals 1

    .line 1
    iget-object v0, p0, Llb/p$d;->a:Llb/n$e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()Llb/n$e;
    .locals 1

    .line 1
    iget-object v0, p0, Llb/p$d;->b:Llb/n$e;

    .line 2
    .line 3
    return-object v0
.end method
