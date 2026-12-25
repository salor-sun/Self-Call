.class public final Ls6/n$b$b;
.super Ls6/n$b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ls6/n$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:Ls6/n$b$c;


# direct methods
.method public constructor <init>(Ls6/n$b$c;)V
    .locals 1

    .line 1
    const-string v0, "keyword"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lbb/n;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, v0}, Ls6/n$b;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Ls6/n$b$b;->a:Ls6/n$b$c;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a()Ls6/n$b$c;
    .locals 1

    .line 1
    iget-object v0, p0, Ls6/n$b$b;->a:Ls6/n$b$c;

    .line 2
    .line 3
    return-object v0
.end method
