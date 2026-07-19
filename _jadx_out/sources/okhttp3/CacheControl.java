package okhttp3;

import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import okhttp3.internal.Util;

/* JADX INFO: compiled from: CacheControl.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m53bv = {1, 0, 3}, m54d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u0000 !2\u00020\u0001:\u0002 !Bq\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012J\r\u0010\u000f\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\u0015J\r\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\b\u0016J\r\u0010\u000b\u001a\u00020\u0006H\u0007¢\u0006\u0002\b\u0017J\r\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0002\b\u0018J\r\u0010\n\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\u0019J\r\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\u001aJ\r\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\u001bJ\r\u0010\u000e\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\u001cJ\r\u0010\r\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\u001dJ\r\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0002\b\u001eJ\b\u0010\u001f\u001a\u00020\u0011H\u0016R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u000f\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0013R\u0013\u0010\u0005\u001a\u00020\u00068\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0014R\u0013\u0010\u000b\u001a\u00020\u00068\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0014R\u0013\u0010\f\u001a\u00020\u00068\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0014R\u0013\u0010\n\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0013R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0013R\u0013\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0013R\u0013\u0010\u000e\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0013R\u0013\u0010\r\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0013R\u0013\u0010\u0007\u001a\u00020\u00068\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0014¨\u0006\""}, m55d2 = {"Lokhttp3/CacheControl;", "", "noCache", "", "noStore", "maxAgeSeconds", "", "sMaxAgeSeconds", "isPrivate", "isPublic", "mustRevalidate", "maxStaleSeconds", "minFreshSeconds", "onlyIfCached", "noTransform", "immutable", "headerValue", "", "(ZZIIZZZIIZZZLjava/lang/String;)V", "()Z", "()I", "-deprecated_immutable", "-deprecated_maxAgeSeconds", "-deprecated_maxStaleSeconds", "-deprecated_minFreshSeconds", "-deprecated_mustRevalidate", "-deprecated_noCache", "-deprecated_noStore", "-deprecated_noTransform", "-deprecated_onlyIfCached", "-deprecated_sMaxAgeSeconds", "toString", "Builder", "Companion", "okhttp"}, m56k = 1, m57mv = {1, 4, 0})
public final class CacheControl {
    private String headerValue;
    private final boolean immutable;
    private final boolean isPrivate;
    private final boolean isPublic;
    private final int maxAgeSeconds;
    private final int maxStaleSeconds;
    private final int minFreshSeconds;
    private final boolean mustRevalidate;
    private final boolean noCache;
    private final boolean noStore;
    private final boolean noTransform;
    private final boolean onlyIfCached;
    private final int sMaxAgeSeconds;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final CacheControl FORCE_NETWORK = new Builder().noCache().build();
    public static final CacheControl FORCE_CACHE = new Builder().onlyIfCached().maxStale(Integer.MAX_VALUE, TimeUnit.SECONDS).build();

    @JvmStatic
    public static final CacheControl parse(Headers headers) {
        return INSTANCE.parse(headers);
    }

    private CacheControl(boolean noCache, boolean noStore, int maxAgeSeconds, int sMaxAgeSeconds, boolean isPrivate, boolean isPublic, boolean mustRevalidate, int maxStaleSeconds, int minFreshSeconds, boolean onlyIfCached, boolean noTransform, boolean immutable, String headerValue) {
        this.noCache = noCache;
        this.noStore = noStore;
        this.maxAgeSeconds = maxAgeSeconds;
        this.sMaxAgeSeconds = sMaxAgeSeconds;
        this.isPrivate = isPrivate;
        this.isPublic = isPublic;
        this.mustRevalidate = mustRevalidate;
        this.maxStaleSeconds = maxStaleSeconds;
        this.minFreshSeconds = minFreshSeconds;
        this.onlyIfCached = onlyIfCached;
        this.noTransform = noTransform;
        this.immutable = immutable;
        this.headerValue = headerValue;
    }

    public /* synthetic */ CacheControl(boolean noCache, boolean noStore, int maxAgeSeconds, int sMaxAgeSeconds, boolean isPrivate, boolean isPublic, boolean mustRevalidate, int maxStaleSeconds, int minFreshSeconds, boolean onlyIfCached, boolean noTransform, boolean immutable, String headerValue, DefaultConstructorMarker $constructor_marker) {
        this(noCache, noStore, maxAgeSeconds, sMaxAgeSeconds, isPrivate, isPublic, mustRevalidate, maxStaleSeconds, minFreshSeconds, onlyIfCached, noTransform, immutable, headerValue);
    }

    public final boolean noCache() {
        return this.noCache;
    }

    public final boolean noStore() {
        return this.noStore;
    }

    public final int maxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    public final int sMaxAgeSeconds() {
        return this.sMaxAgeSeconds;
    }

    /* JADX INFO: renamed from: isPrivate, reason: from getter */
    public final boolean getIsPrivate() {
        return this.isPrivate;
    }

    /* JADX INFO: renamed from: isPublic, reason: from getter */
    public final boolean getIsPublic() {
        return this.isPublic;
    }

    public final boolean mustRevalidate() {
        return this.mustRevalidate;
    }

    public final int maxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    public final int minFreshSeconds() {
        return this.minFreshSeconds;
    }

    public final boolean onlyIfCached() {
        return this.onlyIfCached;
    }

    public final boolean noTransform() {
        return this.noTransform;
    }

    public final boolean immutable() {
        return this.immutable;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "noCache", imports = {}))
    /* JADX INFO: renamed from: -deprecated_noCache, reason: not valid java name and from getter */
    public final boolean getNoCache() {
        return this.noCache;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "noStore", imports = {}))
    /* JADX INFO: renamed from: -deprecated_noStore, reason: not valid java name and from getter */
    public final boolean getNoStore() {
        return this.noStore;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "maxAgeSeconds", imports = {}))
    /* JADX INFO: renamed from: -deprecated_maxAgeSeconds, reason: not valid java name and from getter */
    public final int getMaxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "sMaxAgeSeconds", imports = {}))
    /* JADX INFO: renamed from: -deprecated_sMaxAgeSeconds, reason: not valid java name and from getter */
    public final int getSMaxAgeSeconds() {
        return this.sMaxAgeSeconds;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "mustRevalidate", imports = {}))
    /* JADX INFO: renamed from: -deprecated_mustRevalidate, reason: not valid java name and from getter */
    public final boolean getMustRevalidate() {
        return this.mustRevalidate;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "maxStaleSeconds", imports = {}))
    /* JADX INFO: renamed from: -deprecated_maxStaleSeconds, reason: not valid java name and from getter */
    public final int getMaxStaleSeconds() {
        return this.maxStaleSeconds;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "minFreshSeconds", imports = {}))
    /* JADX INFO: renamed from: -deprecated_minFreshSeconds, reason: not valid java name and from getter */
    public final int getMinFreshSeconds() {
        return this.minFreshSeconds;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "onlyIfCached", imports = {}))
    /* JADX INFO: renamed from: -deprecated_onlyIfCached, reason: not valid java name and from getter */
    public final boolean getOnlyIfCached() {
        return this.onlyIfCached;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "noTransform", imports = {}))
    /* JADX INFO: renamed from: -deprecated_noTransform, reason: not valid java name and from getter */
    public final boolean getNoTransform() {
        return this.noTransform;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "immutable", imports = {}))
    /* JADX INFO: renamed from: -deprecated_immutable, reason: not valid java name and from getter */
    public final boolean getImmutable() {
        return this.immutable;
    }

    public String toString() {
        String result = this.headerValue;
        if (result == null) {
            StringBuilder $this$buildString = new StringBuilder();
            if (this.noCache) {
                $this$buildString.append("no-cache, ");
            }
            if (this.noStore) {
                $this$buildString.append("no-store, ");
            }
            if (this.maxAgeSeconds != -1) {
                $this$buildString.append("max-age=").append(this.maxAgeSeconds).append(", ");
            }
            if (this.sMaxAgeSeconds != -1) {
                $this$buildString.append("s-maxage=").append(this.sMaxAgeSeconds).append(", ");
            }
            if (this.isPrivate) {
                $this$buildString.append("private, ");
            }
            if (this.isPublic) {
                $this$buildString.append("public, ");
            }
            if (this.mustRevalidate) {
                $this$buildString.append("must-revalidate, ");
            }
            if (this.maxStaleSeconds != -1) {
                $this$buildString.append("max-stale=").append(this.maxStaleSeconds).append(", ");
            }
            if (this.minFreshSeconds != -1) {
                $this$buildString.append("min-fresh=").append(this.minFreshSeconds).append(", ");
            }
            if (this.onlyIfCached) {
                $this$buildString.append("only-if-cached, ");
            }
            if (this.noTransform) {
                $this$buildString.append("no-transform, ");
            }
            if (this.immutable) {
                $this$buildString.append("immutable, ");
            }
            if ($this$buildString.length() == 0) {
                return "";
            }
            $this$buildString.delete($this$buildString.length() - 2, $this$buildString.length());
            String result2 = $this$buildString.toString();
            Intrinsics.checkNotNullExpressionValue(result2, "StringBuilder().apply(builderAction).toString()");
            this.headerValue = result2;
            return result2;
        }
        return result;
    }

    /* JADX INFO: compiled from: CacheControl.kt */
    @Metadata(m53bv = {1, 0, 3}, m54d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u0003\u001a\u00020\u0000J\u0016\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\t\u001a\u00020\u0000J\u0006\u0010\n\u001a\u00020\u0000J\u0006\u0010\u000b\u001a\u00020\u0000J\u0006\u0010\f\u001a\u00020\u0000J\f\u0010\u0014\u001a\u00020\u0006*\u00020\u0015H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m55d2 = {"Lokhttp3/CacheControl$Builder;", "", "()V", "immutable", "", "maxAgeSeconds", "", "maxStaleSeconds", "minFreshSeconds", "noCache", "noStore", "noTransform", "onlyIfCached", "build", "Lokhttp3/CacheControl;", "maxAge", "timeUnit", "Ljava/util/concurrent/TimeUnit;", "maxStale", "minFresh", "clampToInt", "", "okhttp"}, m56k = 1, m57mv = {1, 4, 0})
    public static final class Builder {
        private boolean immutable;
        private int maxAgeSeconds = -1;
        private int maxStaleSeconds = -1;
        private int minFreshSeconds = -1;
        private boolean noCache;
        private boolean noStore;
        private boolean noTransform;
        private boolean onlyIfCached;

        public final Builder noCache() {
            Builder $this$apply = this;
            $this$apply.noCache = true;
            return this;
        }

        public final Builder noStore() {
            Builder $this$apply = this;
            $this$apply.noStore = true;
            return this;
        }

        public final Builder maxAge(int maxAge, TimeUnit timeUnit) {
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            Builder $this$apply = this;
            if (!(maxAge >= 0)) {
                throw new IllegalArgumentException(("maxAge < 0: " + maxAge).toString());
            }
            long maxAgeSecondsLong = timeUnit.toSeconds(maxAge);
            $this$apply.maxAgeSeconds = $this$apply.clampToInt(maxAgeSecondsLong);
            return this;
        }

        public final Builder maxStale(int maxStale, TimeUnit timeUnit) {
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            Builder $this$apply = this;
            if (!(maxStale >= 0)) {
                throw new IllegalArgumentException(("maxStale < 0: " + maxStale).toString());
            }
            long maxStaleSecondsLong = timeUnit.toSeconds(maxStale);
            $this$apply.maxStaleSeconds = $this$apply.clampToInt(maxStaleSecondsLong);
            return this;
        }

        public final Builder minFresh(int minFresh, TimeUnit timeUnit) {
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            Builder $this$apply = this;
            if (!(minFresh >= 0)) {
                throw new IllegalArgumentException(("minFresh < 0: " + minFresh).toString());
            }
            long minFreshSecondsLong = timeUnit.toSeconds(minFresh);
            $this$apply.minFreshSeconds = $this$apply.clampToInt(minFreshSecondsLong);
            return this;
        }

        public final Builder onlyIfCached() {
            Builder $this$apply = this;
            $this$apply.onlyIfCached = true;
            return this;
        }

        public final Builder noTransform() {
            Builder $this$apply = this;
            $this$apply.noTransform = true;
            return this;
        }

        public final Builder immutable() {
            Builder $this$apply = this;
            $this$apply.immutable = true;
            return this;
        }

        private final int clampToInt(long $this$clampToInt) {
            if ($this$clampToInt > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }
            return (int) $this$clampToInt;
        }

        public final CacheControl build() {
            return new CacheControl(this.noCache, this.noStore, this.maxAgeSeconds, -1, false, false, false, this.maxStaleSeconds, this.minFreshSeconds, this.onlyIfCached, this.noTransform, this.immutable, null, null);
        }
    }

    /* JADX INFO: compiled from: CacheControl.kt */
    @Metadata(m53bv = {1, 0, 3}, m54d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u001e\u0010\t\u001a\u00020\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\nH\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m55d2 = {"Lokhttp3/CacheControl$Companion;", "", "()V", "FORCE_CACHE", "Lokhttp3/CacheControl;", "FORCE_NETWORK", "parse", "headers", "Lokhttp3/Headers;", "indexOfElement", "", "", "characters", "startIndex", "okhttp"}, m56k = 1, m57mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:49:0x012a  */
        /* JADX WARN: Code duplicated, block: B:50:0x0138  */
        /* JADX WARN: Code duplicated, block: B:52:0x0140  */
        /* JADX WARN: Code duplicated, block: B:53:0x014e  */
        /* JADX WARN: Code duplicated, block: B:55:0x0157  */
        /* JADX WARN: Code duplicated, block: B:56:0x0167  */
        /* JADX WARN: Code duplicated, block: B:58:0x016f  */
        /* JADX WARN: Code duplicated, block: B:59:0x0180  */
        /* JADX WARN: Code duplicated, block: B:61:0x0188  */
        /* JADX WARN: Code duplicated, block: B:62:0x0199  */
        /* JADX WARN: Code duplicated, block: B:64:0x01a1  */
        /* JADX WARN: Code duplicated, block: B:65:0x01af  */
        /* JADX WARN: Code duplicated, block: B:67:0x01b7  */
        /* JADX WARN: Code duplicated, block: B:68:0x01c5  */
        /* JADX WARN: Code duplicated, block: B:70:0x01cd  */
        /* JADX WARN: Code duplicated, block: B:71:0x01e3  */
        /* JADX WARN: Code duplicated, block: B:73:0x01eb  */
        /* JADX WARN: Code duplicated, block: B:74:0x01fd  */
        /* JADX WARN: Code duplicated, block: B:76:0x0205  */
        /* JADX WARN: Code duplicated, block: B:77:0x0215  */
        /* JADX WARN: Code duplicated, block: B:79:0x021d  */
        /* JADX WARN: Code duplicated, block: B:80:0x022d  */
        /* JADX WARN: Code duplicated, block: B:82:0x0235  */
        /* JADX WARN: Code duplicated, block: B:83:0x0245  */
        @JvmStatic
        public final CacheControl parse(Headers headers) {
            boolean isPublic;
            String parameter;
            Headers headers2 = headers;
            Intrinsics.checkNotNullParameter(headers2, "headers");
            boolean noCache = false;
            boolean noStore = false;
            int maxAgeSeconds = -1;
            int sMaxAgeSeconds = -1;
            boolean isPrivate = false;
            boolean isPublic2 = false;
            boolean mustRevalidate = false;
            int maxStaleSeconds = -1;
            int minFreshSeconds = -1;
            boolean onlyIfCached = false;
            boolean noTransform = false;
            boolean canUseHeaderValue = true;
            String headerValue = (String) null;
            int size = headers.size();
            boolean immutable = false;
            int i = 0;
            while (i < size) {
                int i2 = size;
                String name = headers2.name(i);
                boolean noTransform2 = noTransform;
                String value = headers2.value(i);
                boolean onlyIfCached2 = onlyIfCached;
                if (StringsKt.equals(name, "Cache-Control", true)) {
                    if (headerValue != null) {
                        canUseHeaderValue = false;
                    } else {
                        headerValue = value;
                    }
                } else {
                    if (StringsKt.equals(name, "Pragma", true)) {
                        canUseHeaderValue = false;
                    } else {
                        continue;
                    }
                    noTransform = noTransform2;
                    onlyIfCached = onlyIfCached2;
                    i++;
                    headers2 = headers;
                    size = i2;
                }
                int pos = 0;
                while (pos < value.length()) {
                    int tokenStart = pos;
                    boolean noCache2 = noCache;
                    boolean noStore2 = noStore;
                    int pos2 = indexOfElement(value, "=,;", pos);
                    if (value == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    String strSubstring = value.substring(tokenStart, pos2);
                    int maxAgeSeconds2 = maxAgeSeconds;
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    int sMaxAgeSeconds2 = sMaxAgeSeconds;
                    if (strSubstring == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                    String directive = StringsKt.trim((CharSequence) strSubstring).toString();
                    boolean isPrivate2 = isPrivate;
                    if (pos2 != value.length()) {
                        isPublic = isPublic2;
                        if (value.charAt(pos2) != ',' && value.charAt(pos2) != ';') {
                            int pos3 = Util.indexOfNonWhitespace(value, pos2 + 1);
                            if (pos3 < value.length() && value.charAt(pos3) == '\"') {
                                int pos4 = pos3 + 1;
                                int pos5 = StringsKt.indexOf$default((CharSequence) value, Typography.quote, pos4, false, 4, (Object) null);
                                if (value != null) {
                                    parameter = value.substring(pos4, pos5);
                                    Intrinsics.checkNotNullExpressionValue(parameter, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    pos = pos5 + 1;
                                    mustRevalidate = mustRevalidate;
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                                }
                            } else {
                                mustRevalidate = mustRevalidate;
                                pos = indexOfElement(value, ",;", pos3);
                                if (value == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                                }
                                String strSubstring2 = value.substring(pos3, pos);
                                Intrinsics.checkNotNullExpressionValue(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                if (strSubstring2 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                                }
                                parameter = StringsKt.trim((CharSequence) strSubstring2).toString();
                            }
                        }
                        if (StringsKt.equals("no-cache", directive, true)) {
                            noCache = true;
                            noStore = noStore2;
                            maxAgeSeconds = maxAgeSeconds2;
                            sMaxAgeSeconds = sMaxAgeSeconds2;
                            isPublic2 = isPublic;
                            mustRevalidate = mustRevalidate;
                        } else if (StringsKt.equals("no-store", directive, true)) {
                            noStore = true;
                            noCache = noCache2;
                            maxAgeSeconds = maxAgeSeconds2;
                            sMaxAgeSeconds = sMaxAgeSeconds2;
                            isPublic2 = isPublic;
                            mustRevalidate = mustRevalidate;
                        } else if (StringsKt.equals("max-age", directive, true)) {
                            maxAgeSeconds = Util.toNonNegativeInt(parameter, -1);
                            noCache = noCache2;
                            noStore = noStore2;
                            sMaxAgeSeconds = sMaxAgeSeconds2;
                            isPublic2 = isPublic;
                            mustRevalidate = mustRevalidate;
                        } else if (StringsKt.equals("s-maxage", directive, true)) {
                            sMaxAgeSeconds = Util.toNonNegativeInt(parameter, -1);
                            noCache = noCache2;
                            noStore = noStore2;
                            maxAgeSeconds = maxAgeSeconds2;
                            isPublic2 = isPublic;
                            mustRevalidate = mustRevalidate;
                        } else if (StringsKt.equals("private", directive, true)) {
                            isPrivate2 = true;
                            noCache = noCache2;
                            noStore = noStore2;
                            maxAgeSeconds = maxAgeSeconds2;
                            sMaxAgeSeconds = sMaxAgeSeconds2;
                            isPublic2 = isPublic;
                            mustRevalidate = mustRevalidate;
                        } else if (StringsKt.equals("public", directive, true)) {
                            isPublic2 = true;
                            noCache = noCache2;
                            noStore = noStore2;
                            maxAgeSeconds = maxAgeSeconds2;
                            sMaxAgeSeconds = sMaxAgeSeconds2;
                            mustRevalidate = mustRevalidate;
                        } else if (StringsKt.equals("must-revalidate", directive, true)) {
                            mustRevalidate = true;
                            noCache = noCache2;
                            noStore = noStore2;
                            maxAgeSeconds = maxAgeSeconds2;
                            sMaxAgeSeconds = sMaxAgeSeconds2;
                            isPublic2 = isPublic;
                        } else if (StringsKt.equals("max-stale", directive, true)) {
                            maxStaleSeconds = Util.toNonNegativeInt(parameter, Integer.MAX_VALUE);
                            noCache = noCache2;
                            noStore = noStore2;
                            maxAgeSeconds = maxAgeSeconds2;
                            sMaxAgeSeconds = sMaxAgeSeconds2;
                            isPublic2 = isPublic;
                            mustRevalidate = mustRevalidate;
                        } else if (StringsKt.equals("min-fresh", directive, true)) {
                            minFreshSeconds = Util.toNonNegativeInt(parameter, -1);
                            noCache = noCache2;
                            noStore = noStore2;
                            maxAgeSeconds = maxAgeSeconds2;
                            sMaxAgeSeconds = sMaxAgeSeconds2;
                            isPublic2 = isPublic;
                            mustRevalidate = mustRevalidate;
                        } else if (StringsKt.equals("only-if-cached", directive, true)) {
                            onlyIfCached2 = true;
                            noCache = noCache2;
                            noStore = noStore2;
                            maxAgeSeconds = maxAgeSeconds2;
                            sMaxAgeSeconds = sMaxAgeSeconds2;
                            isPublic2 = isPublic;
                            mustRevalidate = mustRevalidate;
                        } else if (StringsKt.equals("no-transform", directive, true)) {
                            noTransform2 = true;
                            noCache = noCache2;
                            noStore = noStore2;
                            maxAgeSeconds = maxAgeSeconds2;
                            sMaxAgeSeconds = sMaxAgeSeconds2;
                            isPublic2 = isPublic;
                            mustRevalidate = mustRevalidate;
                        } else if (StringsKt.equals("immutable", directive, true)) {
                            noCache = noCache2;
                            noStore = noStore2;
                            maxAgeSeconds = maxAgeSeconds2;
                            sMaxAgeSeconds = sMaxAgeSeconds2;
                            isPublic2 = isPublic;
                            mustRevalidate = mustRevalidate;
                        } else {
                            immutable = true;
                            noCache = noCache2;
                            noStore = noStore2;
                            maxAgeSeconds = maxAgeSeconds2;
                            sMaxAgeSeconds = sMaxAgeSeconds2;
                            isPublic2 = isPublic;
                            mustRevalidate = mustRevalidate;
                        }
                        isPrivate = isPrivate2;
                    } else {
                        isPublic = isPublic2;
                    }
                    pos = pos2 + 1;
                    parameter = (String) null;
                    if (StringsKt.equals("no-cache", directive, true)) {
                        noCache = true;
                        noStore = noStore2;
                        maxAgeSeconds = maxAgeSeconds2;
                        sMaxAgeSeconds = sMaxAgeSeconds2;
                        isPublic2 = isPublic;
                        mustRevalidate = mustRevalidate;
                    } else if (StringsKt.equals("no-store", directive, true)) {
                        noStore = true;
                        noCache = noCache2;
                        maxAgeSeconds = maxAgeSeconds2;
                        sMaxAgeSeconds = sMaxAgeSeconds2;
                        isPublic2 = isPublic;
                        mustRevalidate = mustRevalidate;
                    } else if (StringsKt.equals("max-age", directive, true)) {
                        maxAgeSeconds = Util.toNonNegativeInt(parameter, -1);
                        noCache = noCache2;
                        noStore = noStore2;
                        sMaxAgeSeconds = sMaxAgeSeconds2;
                        isPublic2 = isPublic;
                        mustRevalidate = mustRevalidate;
                    } else if (StringsKt.equals("s-maxage", directive, true)) {
                        sMaxAgeSeconds = Util.toNonNegativeInt(parameter, -1);
                        noCache = noCache2;
                        noStore = noStore2;
                        maxAgeSeconds = maxAgeSeconds2;
                        isPublic2 = isPublic;
                        mustRevalidate = mustRevalidate;
                    } else if (StringsKt.equals("private", directive, true)) {
                        isPrivate2 = true;
                        noCache = noCache2;
                        noStore = noStore2;
                        maxAgeSeconds = maxAgeSeconds2;
                        sMaxAgeSeconds = sMaxAgeSeconds2;
                        isPublic2 = isPublic;
                        mustRevalidate = mustRevalidate;
                    } else if (StringsKt.equals("public", directive, true)) {
                        isPublic2 = true;
                        noCache = noCache2;
                        noStore = noStore2;
                        maxAgeSeconds = maxAgeSeconds2;
                        sMaxAgeSeconds = sMaxAgeSeconds2;
                        mustRevalidate = mustRevalidate;
                    } else if (StringsKt.equals("must-revalidate", directive, true)) {
                        mustRevalidate = true;
                        noCache = noCache2;
                        noStore = noStore2;
                        maxAgeSeconds = maxAgeSeconds2;
                        sMaxAgeSeconds = sMaxAgeSeconds2;
                        isPublic2 = isPublic;
                    } else if (StringsKt.equals("max-stale", directive, true)) {
                        maxStaleSeconds = Util.toNonNegativeInt(parameter, Integer.MAX_VALUE);
                        noCache = noCache2;
                        noStore = noStore2;
                        maxAgeSeconds = maxAgeSeconds2;
                        sMaxAgeSeconds = sMaxAgeSeconds2;
                        isPublic2 = isPublic;
                        mustRevalidate = mustRevalidate;
                    } else if (StringsKt.equals("min-fresh", directive, true)) {
                        minFreshSeconds = Util.toNonNegativeInt(parameter, -1);
                        noCache = noCache2;
                        noStore = noStore2;
                        maxAgeSeconds = maxAgeSeconds2;
                        sMaxAgeSeconds = sMaxAgeSeconds2;
                        isPublic2 = isPublic;
                        mustRevalidate = mustRevalidate;
                    } else if (StringsKt.equals("only-if-cached", directive, true)) {
                        onlyIfCached2 = true;
                        noCache = noCache2;
                        noStore = noStore2;
                        maxAgeSeconds = maxAgeSeconds2;
                        sMaxAgeSeconds = sMaxAgeSeconds2;
                        isPublic2 = isPublic;
                        mustRevalidate = mustRevalidate;
                    } else if (StringsKt.equals("no-transform", directive, true)) {
                        noTransform2 = true;
                        noCache = noCache2;
                        noStore = noStore2;
                        maxAgeSeconds = maxAgeSeconds2;
                        sMaxAgeSeconds = sMaxAgeSeconds2;
                        isPublic2 = isPublic;
                        mustRevalidate = mustRevalidate;
                    } else if (StringsKt.equals("immutable", directive, true)) {
                        noCache = noCache2;
                        noStore = noStore2;
                        maxAgeSeconds = maxAgeSeconds2;
                        sMaxAgeSeconds = sMaxAgeSeconds2;
                        isPublic2 = isPublic;
                        mustRevalidate = mustRevalidate;
                    } else {
                        immutable = true;
                        noCache = noCache2;
                        noStore = noStore2;
                        maxAgeSeconds = maxAgeSeconds2;
                        sMaxAgeSeconds = sMaxAgeSeconds2;
                        isPublic2 = isPublic;
                        mustRevalidate = mustRevalidate;
                    }
                    isPrivate = isPrivate2;
                }
                noTransform = noTransform2;
                onlyIfCached = onlyIfCached2;
                i++;
                headers2 = headers;
                size = i2;
            }
            boolean onlyIfCached3 = onlyIfCached;
            boolean noTransform3 = noTransform;
            if (!canUseHeaderValue) {
                headerValue = (String) null;
            }
            return new CacheControl(noCache, noStore, maxAgeSeconds, sMaxAgeSeconds, isPrivate, isPublic2, mustRevalidate, maxStaleSeconds, minFreshSeconds, onlyIfCached3, noTransform3, immutable, headerValue, null);
        }

        static /* synthetic */ int indexOfElement$default(Companion companion, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            return companion.indexOfElement(str, str2, i);
        }

        private final int indexOfElement(String $this$indexOfElement, String characters, int startIndex) {
            int length = $this$indexOfElement.length();
            for (int i = startIndex; i < length; i++) {
                if (StringsKt.contains$default((CharSequence) characters, $this$indexOfElement.charAt(i), false, 2, (Object) null)) {
                    return i;
                }
            }
            return $this$indexOfElement.length();
        }
    }
}
