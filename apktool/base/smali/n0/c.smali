.class public abstract Ln0/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lab/a;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method private constructor <init>(Lab/a;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln0/c;->a:Lab/a;

    return-void
.end method

.method public synthetic constructor <init>(Lab/a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ln0/c;-><init>(Lab/a;)V

    return-void
.end method


# virtual methods
.method public final a()Lab/a;
    .locals 1

    .line 1
    iget-object v0, p0, Ln0/c;->a:Lab/a;

    .line 2
    .line 3
    return-object v0
.end method
