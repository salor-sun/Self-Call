.class public final synthetic Lexpo/modules/kotlin/views/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LL9/j;


# instance fields
.field public final synthetic a:Lexpo/modules/kotlin/views/k;


# direct methods
.method public synthetic constructor <init>(Lexpo/modules/kotlin/views/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lexpo/modules/kotlin/views/j;->a:Lexpo/modules/kotlin/views/k;

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lexpo/modules/kotlin/views/j;->a:Lexpo/modules/kotlin/views/k;

    check-cast p1, Ljava/util/Map$Entry;

    invoke-static {v0, p1}, Lexpo/modules/kotlin/views/k;->a(Lexpo/modules/kotlin/views/k;Ljava/util/Map$Entry;)Z

    move-result p1

    return p1
.end method
