package okio.internal;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import java.io.EOFException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;
import okhttp3.internal.connection.RealConnection;
import okio.Buffer;
import okio.ByteString;
import okio.Options;
import okio.Platform;
import okio.Segment;
import okio.SegmentPool;
import okio.SegmentedByteString;
import okio.Sink;
import okio.Source;
import okio.Utf8;
import okio.Util;

/* JADX INFO: compiled from: Buffer.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m53bv = {1, 0, 3}, m54d1 = {"\u0000v\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a0\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0000\u001a\r\u0010\u0011\u001a\u00020\u0012*\u00020\u0013H\u0080\b\u001a\r\u0010\u0014\u001a\u00020\u0005*\u00020\u0013H\u0080\b\u001a\r\u0010\u0015\u001a\u00020\u0013*\u00020\u0013H\u0080\b\u001a%\u0010\u0016\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0080\b\u001a\u0017\u0010\u001a\u001a\u00020\n*\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0080\b\u001a\u0015\u0010\u001d\u001a\u00020\u001e*\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0005H\u0080\b\u001a\r\u0010 \u001a\u00020\b*\u00020\u0013H\u0080\b\u001a%\u0010!\u001a\u00020\u0005*\u00020\u00132\u0006\u0010\"\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\u0005H\u0080\b\u001a\u001d\u0010!\u001a\u00020\u0005*\u00020\u00132\u0006\u0010\u000e\u001a\u00020%2\u0006\u0010#\u001a\u00020\u0005H\u0080\b\u001a\u001d\u0010&\u001a\u00020\u0005*\u00020\u00132\u0006\u0010'\u001a\u00020%2\u0006\u0010#\u001a\u00020\u0005H\u0080\b\u001a-\u0010(\u001a\u00020\n*\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bH\u0080\b\u001a\u0015\u0010)\u001a\u00020\b*\u00020\u00132\u0006\u0010*\u001a\u00020\u0001H\u0080\b\u001a%\u0010)\u001a\u00020\b*\u00020\u00132\u0006\u0010*\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bH\u0080\b\u001a\u001d\u0010)\u001a\u00020\u0005*\u00020\u00132\u0006\u0010*\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0005H\u0080\b\u001a\u0015\u0010+\u001a\u00020\u0005*\u00020\u00132\u0006\u0010*\u001a\u00020,H\u0080\b\u001a\r\u0010-\u001a\u00020\u001e*\u00020\u0013H\u0080\b\u001a\r\u0010.\u001a\u00020\u0001*\u00020\u0013H\u0080\b\u001a\u0015\u0010.\u001a\u00020\u0001*\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0005H\u0080\b\u001a\r\u0010/\u001a\u00020%*\u00020\u0013H\u0080\b\u001a\u0015\u0010/\u001a\u00020%*\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0005H\u0080\b\u001a\r\u00100\u001a\u00020\u0005*\u00020\u0013H\u0080\b\u001a\u0015\u00101\u001a\u00020\u0012*\u00020\u00132\u0006\u0010*\u001a\u00020\u0001H\u0080\b\u001a\u001d\u00101\u001a\u00020\u0012*\u00020\u00132\u0006\u0010*\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0005H\u0080\b\u001a\r\u00102\u001a\u00020\u0005*\u00020\u0013H\u0080\b\u001a\r\u00103\u001a\u00020\b*\u00020\u0013H\u0080\b\u001a\r\u00104\u001a\u00020\u0005*\u00020\u0013H\u0080\b\u001a\r\u00105\u001a\u000206*\u00020\u0013H\u0080\b\u001a\u0015\u00107\u001a\u000208*\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0005H\u0080\b\u001a\r\u00109\u001a\u00020\b*\u00020\u0013H\u0080\b\u001a\u000f\u0010:\u001a\u0004\u0018\u000108*\u00020\u0013H\u0080\b\u001a\u0015\u0010;\u001a\u000208*\u00020\u00132\u0006\u0010<\u001a\u00020\u0005H\u0080\b\u001a\u0015\u0010=\u001a\u00020\b*\u00020\u00132\u0006\u0010>\u001a\u00020?H\u0080\b\u001a\u0015\u0010@\u001a\u00020\u0012*\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0005H\u0080\b\u001a\r\u0010A\u001a\u00020%*\u00020\u0013H\u0080\b\u001a\u0015\u0010A\u001a\u00020%*\u00020\u00132\u0006\u0010\u0019\u001a\u00020\bH\u0080\b\u001a\u0015\u0010B\u001a\u00020\f*\u00020\u00132\u0006\u0010C\u001a\u00020\bH\u0080\b\u001a\u0015\u0010D\u001a\u00020\u0013*\u00020\u00132\u0006\u0010E\u001a\u00020\u0001H\u0080\b\u001a%\u0010D\u001a\u00020\u0013*\u00020\u00132\u0006\u0010E\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bH\u0080\b\u001a\u001d\u0010D\u001a\u00020\u0012*\u00020\u00132\u0006\u0010E\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0005H\u0080\b\u001a)\u0010D\u001a\u00020\u0013*\u00020\u00132\u0006\u0010F\u001a\u00020%2\b\b\u0002\u0010\u0018\u001a\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\bH\u0080\b\u001a\u001d\u0010D\u001a\u00020\u0013*\u00020\u00132\u0006\u0010E\u001a\u00020G2\u0006\u0010\u0019\u001a\u00020\u0005H\u0080\b\u001a\u0015\u0010H\u001a\u00020\u0005*\u00020\u00132\u0006\u0010E\u001a\u00020GH\u0080\b\u001a\u0015\u0010I\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\"\u001a\u00020\bH\u0080\b\u001a\u0015\u0010J\u001a\u00020\u0013*\u00020\u00132\u0006\u0010K\u001a\u00020\u0005H\u0080\b\u001a\u0015\u0010L\u001a\u00020\u0013*\u00020\u00132\u0006\u0010K\u001a\u00020\u0005H\u0080\b\u001a\u0015\u0010M\u001a\u00020\u0013*\u00020\u00132\u0006\u0010N\u001a\u00020\bH\u0080\b\u001a\u0015\u0010O\u001a\u00020\u0013*\u00020\u00132\u0006\u0010K\u001a\u00020\u0005H\u0080\b\u001a\u0015\u0010P\u001a\u00020\u0013*\u00020\u00132\u0006\u0010Q\u001a\u00020\bH\u0080\b\u001a%\u0010R\u001a\u00020\u0013*\u00020\u00132\u0006\u0010S\u001a\u0002082\u0006\u0010T\u001a\u00020\b2\u0006\u0010U\u001a\u00020\bH\u0080\b\u001a\u0015\u0010V\u001a\u00020\u0013*\u00020\u00132\u0006\u0010W\u001a\u00020\bH\u0080\b\u001a\u0014\u0010X\u001a\u000208*\u00020\u00132\u0006\u0010Y\u001a\u00020\u0005H\u0000\u001a?\u0010Z\u001a\u0002H[\"\u0004\b\u0000\u0010[*\u00020\u00132\u0006\u0010#\u001a\u00020\u00052\u001a\u0010\\\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H[0]H\u0080\bø\u0001\u0000¢\u0006\u0002\u0010^\u001a\u001e\u0010_\u001a\u00020\b*\u00020\u00132\u0006\u0010>\u001a\u00020?2\b\b\u0002\u0010`\u001a\u00020\nH\u0000\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006a"}, m55d2 = {"HEX_DIGIT_BYTES", "", "getHEX_DIGIT_BYTES", "()[B", "OVERFLOW_DIGIT_START", "", "OVERFLOW_ZONE", "SEGMENTING_THRESHOLD", "", "rangeEquals", "", "segment", "Lokio/Segment;", "segmentPos", "bytes", "bytesOffset", "bytesLimit", "commonClear", "", "Lokio/Buffer;", "commonCompleteSegmentByteCount", "commonCopy", "commonCopyTo", "out", TypedValues.CycleType.S_WAVE_OFFSET, "byteCount", "commonEquals", "other", "", "commonGet", "", "pos", "commonHashCode", "commonIndexOf", "b", "fromIndex", "toIndex", "Lokio/ByteString;", "commonIndexOfElement", "targetBytes", "commonRangeEquals", "commonRead", "sink", "commonReadAll", "Lokio/Sink;", "commonReadByte", "commonReadByteArray", "commonReadByteString", "commonReadDecimalLong", "commonReadFully", "commonReadHexadecimalUnsignedLong", "commonReadInt", "commonReadLong", "commonReadShort", "", "commonReadUtf8", "", "commonReadUtf8CodePoint", "commonReadUtf8Line", "commonReadUtf8LineStrict", "limit", "commonSelect", "options", "Lokio/Options;", "commonSkip", "commonSnapshot", "commonWritableSegment", "minimumCapacity", "commonWrite", "source", "byteString", "Lokio/Source;", "commonWriteAll", "commonWriteByte", "commonWriteDecimalLong", "v", "commonWriteHexadecimalUnsignedLong", "commonWriteInt", "i", "commonWriteLong", "commonWriteShort", "s", "commonWriteUtf8", TypedValues.Custom.S_STRING, "beginIndex", "endIndex", "commonWriteUtf8CodePoint", "codePoint", "readUtf8Line", "newline", "seek", ExifInterface.GPS_DIRECTION_TRUE, "lambda", "Lkotlin/Function2;", "(Lokio/Buffer;JLkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "selectPrefix", "selectTruncated", "okio"}, m56k = 2, m57mv = {1, 4, 0})
public final class BufferKt {
    private static final byte[] HEX_DIGIT_BYTES = Platform.asUtf8ToByteArray("0123456789abcdef");
    public static final long OVERFLOW_DIGIT_START = -7;
    public static final long OVERFLOW_ZONE = -922337203685477580L;
    public static final int SEGMENTING_THRESHOLD = 4096;

    public static final byte[] getHEX_DIGIT_BYTES() {
        return HEX_DIGIT_BYTES;
    }

    public static final boolean rangeEquals(Segment segment, int segmentPos, byte[] bytes, int bytesOffset, int bytesLimit) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Segment segment2 = segment;
        int segmentPos2 = segmentPos;
        int segmentLimit = segment2.limit;
        byte[] data = segment2.data;
        for (int i = bytesOffset; i < bytesLimit; i++) {
            if (segmentPos2 == segmentLimit) {
                Segment segment3 = segment2.next;
                Intrinsics.checkNotNull(segment3);
                segment2 = segment3;
                data = segment2.data;
                segmentPos2 = segment2.pos;
                segmentLimit = segment2.limit;
            }
            if (data[segmentPos2] != bytes[i]) {
                return false;
            }
            segmentPos2++;
        }
        return true;
    }

    public static final String readUtf8Line(Buffer readUtf8Line, long newline) throws EOFException {
        Intrinsics.checkNotNullParameter(readUtf8Line, "$this$readUtf8Line");
        if (newline > 0 && readUtf8Line.getByte(newline - 1) == ((byte) 13)) {
            String result = readUtf8Line.readUtf8(newline - 1);
            readUtf8Line.skip(2L);
            return result;
        }
        String result2 = readUtf8Line.readUtf8(newline);
        readUtf8Line.skip(1L);
        return result2;
    }

    public static final <T> T seek(Buffer seek, long fromIndex, Function2<? super Segment, ? super Long, ? extends T> lambda) {
        Intrinsics.checkNotNullParameter(seek, "$this$seek");
        Intrinsics.checkNotNullParameter(lambda, "lambda");
        Segment s = seek.head;
        if (s == null) {
            return lambda.invoke(null, -1L);
        }
        if (seek.size() - fromIndex < fromIndex) {
            long offset = seek.size();
            while (offset > fromIndex) {
                Segment segment = s.prev;
                Intrinsics.checkNotNull(segment);
                s = segment;
                offset -= (long) (s.limit - s.pos);
            }
            return lambda.invoke(s, Long.valueOf(offset));
        }
        long offset2 = 0;
        while (true) {
            long nextOffset = ((long) (s.limit - s.pos)) + offset2;
            if (nextOffset <= fromIndex) {
                Segment segment2 = s.next;
                Intrinsics.checkNotNull(segment2);
                s = segment2;
                offset2 = nextOffset;
            } else {
                return lambda.invoke(s, Long.valueOf(offset2));
            }
        }
    }

    public static /* synthetic */ int selectPrefix$default(Buffer buffer, Options options, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return selectPrefix(buffer, options, z);
    }

    public static final int selectPrefix(Buffer selectPrefix, Options options, boolean selectTruncated) {
        int nextStep;
        int pos;
        Intrinsics.checkNotNullParameter(selectPrefix, "$this$selectPrefix");
        Intrinsics.checkNotNullParameter(options, "options");
        Segment head = selectPrefix.head;
        int i = -1;
        if (head == null) {
            return selectTruncated ? -2 : -1;
        }
        Segment s = head;
        byte[] data = head.data;
        int pos2 = head.pos;
        int limit = head.limit;
        int[] trie = options.getTrie();
        int scanOrSelect = 0;
        int prefixIndex = -1;
        loop0: while (true) {
            int triePos = scanOrSelect + 1;
            int scanOrSelect2 = trie[scanOrSelect];
            int triePos2 = triePos + 1;
            int possiblePrefixIndex = trie[triePos];
            if (possiblePrefixIndex != i) {
                prefixIndex = possiblePrefixIndex;
            }
            if (s == null) {
                break;
            }
            if (scanOrSelect2 < 0) {
                int scanByteCount = scanOrSelect2 * (-1);
                int trieLimit = triePos2 + scanByteCount;
                while (true) {
                    int pos3 = pos2 + 1;
                    byte $this$and$iv = data[pos2];
                    int triePos3 = triePos2 + 1;
                    if (($this$and$iv & UByte.MAX_VALUE) != trie[triePos2]) {
                        return prefixIndex;
                    }
                    boolean scanComplete = triePos3 == trieLimit;
                    if (pos3 == limit) {
                        Intrinsics.checkNotNull(s);
                        Segment segment = s.next;
                        Intrinsics.checkNotNull(segment);
                        s = segment;
                        pos = s.pos;
                        data = s.data;
                        limit = s.limit;
                        if (s == head) {
                            if (!scanComplete) {
                                break loop0;
                            }
                            s = (Segment) null;
                        }
                    } else {
                        pos = pos3;
                    }
                    if (!scanComplete) {
                        pos2 = pos;
                        triePos2 = triePos3;
                    } else {
                        nextStep = trie[triePos3];
                        pos2 = pos;
                        break;
                    }
                }
            } else {
                int pos4 = pos2 + 1;
                byte $this$and$iv2 = data[pos2];
                int i2 = $this$and$iv2 & UByte.MAX_VALUE;
                int selectLimit = triePos2 + scanOrSelect2;
                while (triePos2 != selectLimit) {
                    if (i2 == trie[triePos2]) {
                        nextStep = trie[triePos2 + scanOrSelect2];
                        if (pos4 != limit) {
                            pos2 = pos4;
                        } else {
                            Segment segment2 = s.next;
                            Intrinsics.checkNotNull(segment2);
                            s = segment2;
                            int pos5 = s.pos;
                            data = s.data;
                            limit = s.limit;
                            if (s != head) {
                                pos2 = pos5;
                            } else {
                                s = (Segment) null;
                                pos2 = pos5;
                            }
                        }
                    } else {
                        triePos2++;
                    }
                }
                return prefixIndex;
            }
            if (nextStep >= 0) {
                return nextStep;
            }
            scanOrSelect = -nextStep;
            i = -1;
        }
        if (selectTruncated) {
            return -2;
        }
        return prefixIndex;
    }

    public static final Buffer commonCopyTo(Buffer commonCopyTo, Buffer out, long offset, long byteCount) {
        Intrinsics.checkNotNullParameter(commonCopyTo, "$this$commonCopyTo");
        Intrinsics.checkNotNullParameter(out, "out");
        long offset2 = offset;
        long byteCount2 = byteCount;
        Util.checkOffsetAndCount(commonCopyTo.size(), offset2, byteCount2);
        if (byteCount2 == 0) {
            return commonCopyTo;
        }
        out.setSize$okio(out.size() + byteCount2);
        Segment s = commonCopyTo.head;
        while (true) {
            Intrinsics.checkNotNull(s);
            if (offset2 < s.limit - s.pos) {
                break;
            }
            offset2 -= (long) (s.limit - s.pos);
            s = s.next;
        }
        while (byteCount2 > 0) {
            Intrinsics.checkNotNull(s);
            Segment copy = s.sharedCopy();
            copy.pos += (int) offset2;
            copy.limit = Math.min(copy.pos + ((int) byteCount2), copy.limit);
            if (out.head == null) {
                copy.prev = copy;
                copy.next = copy.prev;
                out.head = copy.next;
            } else {
                Segment segment = out.head;
                Intrinsics.checkNotNull(segment);
                Segment segment2 = segment.prev;
                Intrinsics.checkNotNull(segment2);
                segment2.push(copy);
            }
            byteCount2 -= (long) (copy.limit - copy.pos);
            offset2 = 0;
            s = s.next;
        }
        return commonCopyTo;
    }

    public static final long commonCompleteSegmentByteCount(Buffer commonCompleteSegmentByteCount) {
        Intrinsics.checkNotNullParameter(commonCompleteSegmentByteCount, "$this$commonCompleteSegmentByteCount");
        long result = commonCompleteSegmentByteCount.size();
        if (result == 0) {
            return 0L;
        }
        Segment segment = commonCompleteSegmentByteCount.head;
        Intrinsics.checkNotNull(segment);
        Segment tail = segment.prev;
        Intrinsics.checkNotNull(tail);
        if (tail.limit < 8192 && tail.owner) {
            return result - ((long) (tail.limit - tail.pos));
        }
        return result;
    }

    public static final byte commonReadByte(Buffer commonReadByte) throws EOFException {
        Intrinsics.checkNotNullParameter(commonReadByte, "$this$commonReadByte");
        if (commonReadByte.size() == 0) {
            throw new EOFException();
        }
        Segment segment = commonReadByte.head;
        Intrinsics.checkNotNull(segment);
        int pos = segment.pos;
        int limit = segment.limit;
        byte[] data = segment.data;
        int pos2 = pos + 1;
        byte b = data[pos];
        commonReadByte.setSize$okio(commonReadByte.size() - 1);
        if (pos2 == limit) {
            commonReadByte.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = pos2;
        }
        return b;
    }

    public static final short commonReadShort(Buffer commonReadShort) throws EOFException {
        Intrinsics.checkNotNullParameter(commonReadShort, "$this$commonReadShort");
        if (commonReadShort.size() < 2) {
            throw new EOFException();
        }
        Segment segment = commonReadShort.head;
        Intrinsics.checkNotNull(segment);
        int pos = segment.pos;
        int limit = segment.limit;
        if (limit - pos < 2) {
            byte $this$and$iv = commonReadShort.readByte();
            int i = ($this$and$iv & UByte.MAX_VALUE) << 8;
            byte $this$and$iv2 = commonReadShort.readByte();
            int s = i | ($this$and$iv2 & UByte.MAX_VALUE);
            return (short) s;
        }
        byte[] data = segment.data;
        int pos2 = pos + 1;
        byte $this$and$iv3 = data[pos];
        int i2 = ($this$and$iv3 & UByte.MAX_VALUE) << 8;
        int pos3 = pos2 + 1;
        byte $this$and$iv4 = data[pos2];
        int s2 = i2 | ($this$and$iv4 & UByte.MAX_VALUE);
        commonReadShort.setSize$okio(commonReadShort.size() - 2);
        if (pos3 == limit) {
            commonReadShort.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = pos3;
        }
        return (short) s2;
    }

    public static final int commonReadInt(Buffer commonReadInt) throws EOFException {
        Intrinsics.checkNotNullParameter(commonReadInt, "$this$commonReadInt");
        if (commonReadInt.size() < 4) {
            throw new EOFException();
        }
        Segment segment = commonReadInt.head;
        Intrinsics.checkNotNull(segment);
        int pos = segment.pos;
        int limit = segment.limit;
        if (limit - pos < 4) {
            byte $this$and$iv = commonReadInt.readByte();
            int i = ($this$and$iv & UByte.MAX_VALUE) << 24;
            byte $this$and$iv2 = commonReadInt.readByte();
            int i2 = i | (($this$and$iv2 & UByte.MAX_VALUE) << 16);
            byte $this$and$iv3 = commonReadInt.readByte();
            int i3 = i2 | (($this$and$iv3 & UByte.MAX_VALUE) << 8);
            byte $this$and$iv4 = commonReadInt.readByte();
            return i3 | ($this$and$iv4 & UByte.MAX_VALUE);
        }
        byte[] data = segment.data;
        int pos2 = pos + 1;
        byte $this$and$iv5 = data[pos];
        int i4 = ($this$and$iv5 & UByte.MAX_VALUE) << 24;
        int pos3 = pos2 + 1;
        byte $this$and$iv6 = data[pos2];
        int i5 = i4 | (($this$and$iv6 & UByte.MAX_VALUE) << 16);
        int pos4 = pos3 + 1;
        byte $this$and$iv7 = data[pos3];
        int i6 = i5 | (($this$and$iv7 & UByte.MAX_VALUE) << 8);
        int pos5 = pos4 + 1;
        byte $this$and$iv8 = data[pos4];
        int i7 = i6 | ($this$and$iv8 & UByte.MAX_VALUE);
        commonReadInt.setSize$okio(commonReadInt.size() - 4);
        if (pos5 == limit) {
            commonReadInt.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = pos5;
        }
        return i7;
    }

    public static final long commonReadLong(Buffer commonReadLong) throws EOFException {
        Intrinsics.checkNotNullParameter(commonReadLong, "$this$commonReadLong");
        if (commonReadLong.size() < 8) {
            throw new EOFException();
        }
        Segment segment = commonReadLong.head;
        Intrinsics.checkNotNull(segment);
        int pos = segment.pos;
        int limit = segment.limit;
        if (limit - pos < 8) {
            int $this$and$iv = commonReadLong.readInt();
            int $this$and$iv2 = commonReadLong.readInt();
            return ((((long) $this$and$iv) & 4294967295L) << 32) | (((long) $this$and$iv2) & 4294967295L);
        }
        byte[] data = segment.data;
        int pos2 = pos + 1;
        byte $this$and$iv3 = data[pos];
        long other$iv = 255 & ((long) $this$and$iv3);
        int pos3 = pos2 + 1;
        byte $this$and$iv4 = data[pos2];
        long j = ((((long) $this$and$iv4) & 255) << 48) | (other$iv << 56);
        int pos4 = pos3 + 1;
        byte $this$and$iv5 = data[pos3];
        long other$iv2 = 255 & ((long) $this$and$iv5);
        int pos5 = pos4 + 1;
        byte $this$and$iv6 = data[pos4];
        long j2 = j | (other$iv2 << 40) | ((((long) $this$and$iv6) & 255) << 32);
        int pos6 = pos5 + 1;
        byte $this$and$iv7 = data[pos5];
        long other$iv3 = 255 & ((long) $this$and$iv7);
        int pos7 = pos6 + 1;
        byte $this$and$iv8 = data[pos6];
        long j3 = j2 | (other$iv3 << 24) | ((((long) $this$and$iv8) & 255) << 16);
        int pos8 = pos7 + 1;
        byte $this$and$iv9 = data[pos7];
        long other$iv4 = 255 & ((long) $this$and$iv9);
        int pos9 = pos8 + 1;
        byte $this$and$iv10 = data[pos8];
        long v = j3 | (other$iv4 << 8) | (((long) $this$and$iv10) & 255);
        commonReadLong.setSize$okio(commonReadLong.size() - 8);
        if (pos9 == limit) {
            commonReadLong.head = segment.pop();
            SegmentPool.recycle(segment);
        } else {
            segment.pos = pos9;
        }
        return v;
    }

    public static final byte commonGet(Buffer commonGet, long pos) {
        Intrinsics.checkNotNullParameter(commonGet, "$this$commonGet");
        Util.checkOffsetAndCount(commonGet.size(), pos, 1L);
        Segment s$iv = commonGet.head;
        if (s$iv == null) {
            Segment s = (Segment) null;
            Intrinsics.checkNotNull(s);
            return s.data[(int) ((((long) s.pos) + pos) - (-1))];
        }
        if (commonGet.size() - pos < pos) {
            long offset$iv = commonGet.size();
            while (offset$iv > pos) {
                Segment segment = s$iv.prev;
                Intrinsics.checkNotNull(segment);
                s$iv = segment;
                offset$iv -= (long) (s$iv.limit - s$iv.pos);
            }
            Segment s2 = s$iv;
            long offset = offset$iv;
            Intrinsics.checkNotNull(s2);
            return s2.data[(int) ((((long) s2.pos) + pos) - offset)];
        }
        long offset$iv2 = 0;
        while (true) {
            long nextOffset$iv = ((long) (s$iv.limit - s$iv.pos)) + offset$iv2;
            if (nextOffset$iv > pos) {
                Segment s3 = s$iv;
                long offset2 = offset$iv2;
                Intrinsics.checkNotNull(s3);
                return s3.data[(int) ((((long) s3.pos) + pos) - offset2)];
            }
            Segment segment2 = s$iv.next;
            Intrinsics.checkNotNull(segment2);
            s$iv = segment2;
            offset$iv2 = nextOffset$iv;
        }
    }

    public static final void commonClear(Buffer commonClear) throws EOFException {
        Intrinsics.checkNotNullParameter(commonClear, "$this$commonClear");
        commonClear.skip(commonClear.size());
    }

    public static final void commonSkip(Buffer commonSkip, long byteCount) throws EOFException {
        Intrinsics.checkNotNullParameter(commonSkip, "$this$commonSkip");
        long byteCount2 = byteCount;
        while (byteCount2 > 0) {
            Segment head = commonSkip.head;
            if (head == null) {
                throw new EOFException();
            }
            int b$iv = (int) Math.min(byteCount2, head.limit - head.pos);
            commonSkip.setSize$okio(commonSkip.size() - ((long) b$iv));
            byteCount2 -= (long) b$iv;
            head.pos += b$iv;
            if (head.pos == head.limit) {
                commonSkip.head = head.pop();
                SegmentPool.recycle(head);
            }
        }
    }

    public static /* synthetic */ Buffer commonWrite$default(Buffer commonWrite, ByteString byteString, int offset, int byteCount, int i, Object obj) {
        if ((i & 2) != 0) {
            offset = 0;
        }
        if ((i & 4) != 0) {
            byteCount = byteString.size();
        }
        Intrinsics.checkNotNullParameter(commonWrite, "$this$commonWrite");
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.write$okio(commonWrite, offset, byteCount);
        return commonWrite;
    }

    public static final Buffer commonWrite(Buffer commonWrite, ByteString byteString, int offset, int byteCount) {
        Intrinsics.checkNotNullParameter(commonWrite, "$this$commonWrite");
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.write$okio(commonWrite, offset, byteCount);
        return commonWrite;
    }

    public static final Buffer commonWriteDecimalLong(Buffer commonWriteDecimalLong, long v) {
        int width;
        Intrinsics.checkNotNullParameter(commonWriteDecimalLong, "$this$commonWriteDecimalLong");
        long v2 = v;
        if (v2 == 0) {
            return commonWriteDecimalLong.writeByte(48);
        }
        boolean negative = false;
        if (v2 < 0) {
            v2 = -v2;
            if (v2 < 0) {
                return commonWriteDecimalLong.writeUtf8("-9223372036854775808");
            }
            negative = true;
        }
        if (v2 < 100000000) {
            if (v2 < 10000) {
                if (v2 < 100) {
                    width = v2 < 10 ? 1 : 2;
                } else {
                    width = v2 < 1000 ? 3 : 4;
                }
            } else if (v2 < 1000000) {
                width = v2 < 100000 ? 5 : 6;
            } else {
                width = v2 < 10000000 ? 7 : 8;
            }
        } else if (v2 < 1000000000000L) {
            if (v2 < RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
                width = v2 < 1000000000 ? 9 : 10;
            } else {
                width = v2 < 100000000000L ? 11 : 12;
            }
        } else if (v2 < 1000000000000000L) {
            if (v2 < 10000000000000L) {
                width = 13;
            } else {
                width = v2 < 100000000000000L ? 14 : 15;
            }
        } else if (v2 < 100000000000000000L) {
            width = v2 < 10000000000000000L ? 16 : 17;
        } else {
            width = v2 < 1000000000000000000L ? 18 : 19;
        }
        if (negative) {
            width++;
        }
        Segment tail = commonWriteDecimalLong.writableSegment$okio(width);
        byte[] data = tail.data;
        int pos = tail.limit + width;
        while (v2 != 0) {
            long j = 10;
            int digit = (int) (v2 % j);
            pos--;
            data[pos] = getHEX_DIGIT_BYTES()[digit];
            v2 /= j;
        }
        if (negative) {
            data[pos - 1] = (byte) 45;
        }
        tail.limit += width;
        commonWriteDecimalLong.setSize$okio(commonWriteDecimalLong.size() + ((long) width));
        return commonWriteDecimalLong;
    }

    public static final Buffer commonWriteHexadecimalUnsignedLong(Buffer commonWriteHexadecimalUnsignedLong, long v) {
        Intrinsics.checkNotNullParameter(commonWriteHexadecimalUnsignedLong, "$this$commonWriteHexadecimalUnsignedLong");
        long v2 = v;
        if (v2 == 0) {
            return commonWriteHexadecimalUnsignedLong.writeByte(48);
        }
        long x = v2 | (v2 >>> 1);
        long x2 = x | (x >>> 2);
        long x3 = x2 | (x2 >>> 4);
        long x4 = x3 | (x3 >>> 8);
        long x5 = x4 | (x4 >>> 16);
        long x6 = x5 | (x5 >>> 32);
        long x7 = x6 - ((x6 >>> 1) & 6148914691236517205L);
        long x8 = ((x7 >>> 2) & 3689348814741910323L) + (3689348814741910323L & x7);
        long x9 = ((x8 >>> 4) + x8) & 1085102592571150095L;
        long x10 = x9 + (x9 >>> 8);
        long x11 = x10 + (x10 >>> 16);
        int width = (int) ((((long) 3) + ((x11 & 63) + (63 & (x11 >>> 32)))) / ((long) 4));
        Segment tail = commonWriteHexadecimalUnsignedLong.writableSegment$okio(width);
        byte[] data = tail.data;
        int start = tail.limit;
        for (int pos = (tail.limit + width) - 1; pos >= start; pos--) {
            data[pos] = getHEX_DIGIT_BYTES()[(int) (15 & v2)];
            v2 >>>= 4;
        }
        tail.limit += width;
        commonWriteHexadecimalUnsignedLong.setSize$okio(commonWriteHexadecimalUnsignedLong.size() + ((long) width));
        return commonWriteHexadecimalUnsignedLong;
    }

    public static final Segment commonWritableSegment(Buffer commonWritableSegment, int minimumCapacity) {
        Intrinsics.checkNotNullParameter(commonWritableSegment, "$this$commonWritableSegment");
        if (!(minimumCapacity >= 1 && minimumCapacity <= 8192)) {
            throw new IllegalArgumentException("unexpected capacity".toString());
        }
        if (commonWritableSegment.head == null) {
            Segment result = SegmentPool.take();
            commonWritableSegment.head = result;
            result.prev = result;
            result.next = result;
            return result;
        }
        Segment segment = commonWritableSegment.head;
        Intrinsics.checkNotNull(segment);
        Segment tail = segment.prev;
        Intrinsics.checkNotNull(tail);
        if (tail.limit + minimumCapacity > 8192 || !tail.owner) {
            return tail.push(SegmentPool.take());
        }
        return tail;
    }

    public static final Buffer commonWrite(Buffer commonWrite, byte[] source) {
        Intrinsics.checkNotNullParameter(commonWrite, "$this$commonWrite");
        Intrinsics.checkNotNullParameter(source, "source");
        return commonWrite.write(source, 0, source.length);
    }

    public static final Buffer commonWrite(Buffer commonWrite, byte[] source, int offset, int byteCount) {
        Intrinsics.checkNotNullParameter(commonWrite, "$this$commonWrite");
        Intrinsics.checkNotNullParameter(source, "source");
        int offset2 = offset;
        Util.checkOffsetAndCount(source.length, offset2, byteCount);
        int limit = offset2 + byteCount;
        while (offset2 < limit) {
            Segment tail = commonWrite.writableSegment$okio(1);
            int toCopy = Math.min(limit - offset2, 8192 - tail.limit);
            ArraysKt.copyInto(source, tail.data, tail.limit, offset2, offset2 + toCopy);
            offset2 += toCopy;
            tail.limit += toCopy;
        }
        commonWrite.setSize$okio(commonWrite.size() + ((long) byteCount));
        return commonWrite;
    }

    public static final byte[] commonReadByteArray(Buffer commonReadByteArray) {
        Intrinsics.checkNotNullParameter(commonReadByteArray, "$this$commonReadByteArray");
        return commonReadByteArray.readByteArray(commonReadByteArray.size());
    }

    public static final byte[] commonReadByteArray(Buffer commonReadByteArray, long byteCount) throws EOFException {
        Intrinsics.checkNotNullParameter(commonReadByteArray, "$this$commonReadByteArray");
        if (!(byteCount >= 0 && byteCount <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (commonReadByteArray.size() < byteCount) {
            throw new EOFException();
        }
        byte[] result = new byte[(int) byteCount];
        commonReadByteArray.readFully(result);
        return result;
    }

    public static final int commonRead(Buffer commonRead, byte[] sink) {
        Intrinsics.checkNotNullParameter(commonRead, "$this$commonRead");
        Intrinsics.checkNotNullParameter(sink, "sink");
        return commonRead.read(sink, 0, sink.length);
    }

    public static final void commonReadFully(Buffer commonReadFully, byte[] sink) throws EOFException {
        Intrinsics.checkNotNullParameter(commonReadFully, "$this$commonReadFully");
        Intrinsics.checkNotNullParameter(sink, "sink");
        int offset = 0;
        while (offset < sink.length) {
            int read = commonReadFully.read(sink, offset, sink.length - offset);
            if (read == -1) {
                throw new EOFException();
            }
            offset += read;
        }
    }

    public static final int commonRead(Buffer commonRead, byte[] sink, int offset, int byteCount) {
        Intrinsics.checkNotNullParameter(commonRead, "$this$commonRead");
        Intrinsics.checkNotNullParameter(sink, "sink");
        Util.checkOffsetAndCount(sink.length, offset, byteCount);
        Segment s = commonRead.head;
        if (s == null) {
            return -1;
        }
        int toCopy = Math.min(byteCount, s.limit - s.pos);
        ArraysKt.copyInto(s.data, sink, offset, s.pos, s.pos + toCopy);
        s.pos += toCopy;
        commonRead.setSize$okio(commonRead.size() - ((long) toCopy));
        if (s.pos == s.limit) {
            commonRead.head = s.pop();
            SegmentPool.recycle(s);
        }
        return toCopy;
    }

    public static final long commonReadDecimalLong(Buffer $this$commonReadDecimalLong) throws EOFException {
        Buffer buffer;
        byte b;
        Buffer commonReadDecimalLong = $this$commonReadDecimalLong;
        int $i$f$commonReadDecimalLong = 0;
        Intrinsics.checkNotNullParameter(commonReadDecimalLong, "$this$commonReadDecimalLong");
        if ($this$commonReadDecimalLong.size() == 0) {
            throw new EOFException();
        }
        long value = 0;
        int seen = 0;
        boolean negative = false;
        boolean done = false;
        long overflowDigit = -7;
        loop0: while (true) {
            Segment segment = commonReadDecimalLong.head;
            Intrinsics.checkNotNull(segment);
            byte[] data = segment.data;
            int pos = segment.pos;
            int limit = segment.limit;
            while (true) {
                if (pos >= limit) {
                    $i$f$commonReadDecimalLong = $i$f$commonReadDecimalLong;
                    break;
                }
                b = data[pos];
                byte b2 = (byte) 48;
                if (b < b2 || b > ((byte) 57)) {
                    $i$f$commonReadDecimalLong = $i$f$commonReadDecimalLong;
                    if (b == ((byte) 45) && seen == 0) {
                        negative = true;
                        overflowDigit--;
                    } else {
                        if (seen == 0) {
                            throw new NumberFormatException("Expected leading [0-9] or '-' character but was 0x" + Util.toHexString(b));
                        }
                        done = true;
                        break;
                    }
                } else {
                    int digit = b2 - b;
                    if (value < OVERFLOW_ZONE) {
                        break loop0;
                    }
                    if (value == OVERFLOW_ZONE && digit < overflowDigit) {
                        break loop0;
                    }
                    value = (value * 10) + ((long) digit);
                }
                pos++;
                seen++;
                $i$f$commonReadDecimalLong = $i$f$commonReadDecimalLong;
                done = done;
                data = data;
            }
            if (pos == limit) {
                buffer = $this$commonReadDecimalLong;
                buffer.head = segment.pop();
                SegmentPool.recycle(segment);
            } else {
                buffer = $this$commonReadDecimalLong;
                segment.pos = pos;
            }
            if (done || buffer.head == null) {
                buffer.setSize$okio($this$commonReadDecimalLong.size() - ((long) seen));
                return negative ? value : -value;
            }
            commonReadDecimalLong = buffer;
            $i$f$commonReadDecimalLong = $i$f$commonReadDecimalLong;
        }
        Buffer buffer2 = new Buffer().writeDecimalLong(value).writeByte((int) b);
        if (!negative) {
            buffer2.readByte();
        }
        throw new NumberFormatException("Number too large: " + buffer2.readUtf8());
    }

    public static final long commonReadHexadecimalUnsignedLong(Buffer commonReadHexadecimalUnsignedLong) throws EOFException {
        int digit;
        Intrinsics.checkNotNullParameter(commonReadHexadecimalUnsignedLong, "$this$commonReadHexadecimalUnsignedLong");
        if (commonReadHexadecimalUnsignedLong.size() == 0) {
            throw new EOFException();
        }
        long value = 0;
        int seen = 0;
        boolean done = false;
        do {
            Segment segment = commonReadHexadecimalUnsignedLong.head;
            Intrinsics.checkNotNull(segment);
            byte[] data = segment.data;
            int pos = segment.pos;
            int limit = segment.limit;
            while (pos < limit) {
                byte b = data[pos];
                byte b2 = (byte) 48;
                if (b >= b2 && b <= ((byte) 57)) {
                    digit = b - b2;
                } else {
                    byte b3 = (byte) 97;
                    if (b >= b3 && b <= ((byte) 102)) {
                        digit = (b - b3) + 10;
                    } else {
                        byte b4 = (byte) 65;
                        if (b >= b4 && b <= ((byte) 70)) {
                            digit = (b - b4) + 10;
                        } else {
                            if (seen == 0) {
                                throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + Util.toHexString(b));
                            }
                            done = true;
                            break;
                        }
                    }
                }
                if (((-1152921504606846976L) & value) != 0) {
                    Buffer buffer = new Buffer().writeHexadecimalUnsignedLong(value).writeByte((int) b);
                    throw new NumberFormatException("Number too large: " + buffer.readUtf8());
                }
                value = (value << 4) | ((long) digit);
                pos++;
                seen++;
            }
            if (pos == limit) {
                commonReadHexadecimalUnsignedLong.head = segment.pop();
                SegmentPool.recycle(segment);
            } else {
                segment.pos = pos;
            }
            if (done) {
                break;
            }
        } while (commonReadHexadecimalUnsignedLong.head != null);
        commonReadHexadecimalUnsignedLong.setSize$okio(commonReadHexadecimalUnsignedLong.size() - ((long) seen));
        return value;
    }

    public static final ByteString commonReadByteString(Buffer commonReadByteString) {
        Intrinsics.checkNotNullParameter(commonReadByteString, "$this$commonReadByteString");
        return commonReadByteString.readByteString(commonReadByteString.size());
    }

    public static final ByteString commonReadByteString(Buffer commonReadByteString, long byteCount) throws EOFException {
        Intrinsics.checkNotNullParameter(commonReadByteString, "$this$commonReadByteString");
        if (!(byteCount >= 0 && byteCount <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (commonReadByteString.size() < byteCount) {
            throw new EOFException();
        }
        if (byteCount >= 4096) {
            ByteString byteStringSnapshot = commonReadByteString.snapshot((int) byteCount);
            commonReadByteString.skip(byteCount);
            return byteStringSnapshot;
        }
        return new ByteString(commonReadByteString.readByteArray(byteCount));
    }

    public static final int commonSelect(Buffer commonSelect, Options options) throws EOFException {
        Intrinsics.checkNotNullParameter(commonSelect, "$this$commonSelect");
        Intrinsics.checkNotNullParameter(options, "options");
        int index = selectPrefix$default(commonSelect, options, false, 2, null);
        if (index == -1) {
            return -1;
        }
        int selectedSize = options.getByteStrings()[index].size();
        commonSelect.skip(selectedSize);
        return index;
    }

    public static final void commonReadFully(Buffer commonReadFully, Buffer sink, long byteCount) throws EOFException {
        Intrinsics.checkNotNullParameter(commonReadFully, "$this$commonReadFully");
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (commonReadFully.size() < byteCount) {
            sink.write(commonReadFully, commonReadFully.size());
            throw new EOFException();
        }
        sink.write(commonReadFully, byteCount);
    }

    public static final long commonReadAll(Buffer commonReadAll, Sink sink) throws IOException {
        Intrinsics.checkNotNullParameter(commonReadAll, "$this$commonReadAll");
        Intrinsics.checkNotNullParameter(sink, "sink");
        long byteCount = commonReadAll.size();
        if (byteCount > 0) {
            sink.write(commonReadAll, byteCount);
        }
        return byteCount;
    }

    public static final String commonReadUtf8(Buffer commonReadUtf8, long byteCount) throws EOFException {
        Intrinsics.checkNotNullParameter(commonReadUtf8, "$this$commonReadUtf8");
        if (!(byteCount >= 0 && byteCount <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalArgumentException(("byteCount: " + byteCount).toString());
        }
        if (commonReadUtf8.size() < byteCount) {
            throw new EOFException();
        }
        if (byteCount == 0) {
            return "";
        }
        Segment s = commonReadUtf8.head;
        Intrinsics.checkNotNull(s);
        if (((long) s.pos) + byteCount > s.limit) {
            return _Utf8Kt.commonToUtf8String$default(commonReadUtf8.readByteArray(byteCount), 0, 0, 3, null);
        }
        String result = _Utf8Kt.commonToUtf8String(s.data, s.pos, s.pos + ((int) byteCount));
        s.pos += (int) byteCount;
        commonReadUtf8.setSize$okio(commonReadUtf8.size() - byteCount);
        if (s.pos == s.limit) {
            commonReadUtf8.head = s.pop();
            SegmentPool.recycle(s);
        }
        return result;
    }

    public static final String commonReadUtf8Line(Buffer commonReadUtf8Line) {
        Intrinsics.checkNotNullParameter(commonReadUtf8Line, "$this$commonReadUtf8Line");
        long newline = commonReadUtf8Line.indexOf((byte) 10);
        if (newline != -1) {
            return readUtf8Line(commonReadUtf8Line, newline);
        }
        if (commonReadUtf8Line.size() != 0) {
            return commonReadUtf8Line.readUtf8(commonReadUtf8Line.size());
        }
        return null;
    }

    public static final String commonReadUtf8LineStrict(Buffer commonReadUtf8LineStrict, long limit) throws EOFException {
        Intrinsics.checkNotNullParameter(commonReadUtf8LineStrict, "$this$commonReadUtf8LineStrict");
        if (!(limit >= 0)) {
            throw new IllegalArgumentException(("limit < 0: " + limit).toString());
        }
        long scanLength = limit != Long.MAX_VALUE ? limit + 1 : Long.MAX_VALUE;
        byte b = (byte) 10;
        long newline = commonReadUtf8LineStrict.indexOf(b, 0L, scanLength);
        if (newline != -1) {
            return readUtf8Line(commonReadUtf8LineStrict, newline);
        }
        if (scanLength < commonReadUtf8LineStrict.size() && commonReadUtf8LineStrict.getByte(scanLength - 1) == ((byte) 13) && commonReadUtf8LineStrict.getByte(scanLength) == b) {
            return readUtf8Line(commonReadUtf8LineStrict, scanLength);
        }
        Buffer data = new Buffer();
        long b$iv = commonReadUtf8LineStrict.size();
        commonReadUtf8LineStrict.copyTo(data, 0L, Math.min(32, b$iv));
        throw new EOFException("\\n not found: limit=" + Math.min(commonReadUtf8LineStrict.size(), limit) + " content=" + data.readByteString().hex() + Typography.ellipsis);
    }

    public static final int commonReadUtf8CodePoint(Buffer commonReadUtf8CodePoint) throws EOFException {
        int codePoint;
        int byteCount;
        int min;
        Intrinsics.checkNotNullParameter(commonReadUtf8CodePoint, "$this$commonReadUtf8CodePoint");
        if (commonReadUtf8CodePoint.size() == 0) {
            throw new EOFException();
        }
        byte b0 = commonReadUtf8CodePoint.getByte(0L);
        int other$iv = 128 & b0;
        if (other$iv == 0) {
            codePoint = b0 & ByteCompanionObject.MAX_VALUE;
            byteCount = 1;
            min = 0;
        } else {
            int other$iv2 = 224 & b0;
            if (other$iv2 == 192) {
                codePoint = b0 & 31;
                byteCount = 2;
                min = 128;
            } else {
                int other$iv3 = 240 & b0;
                if (other$iv3 == 224) {
                    codePoint = b0 & 15;
                    byteCount = 3;
                    min = 2048;
                } else {
                    int other$iv4 = 248 & b0;
                    if (other$iv4 != 240) {
                        commonReadUtf8CodePoint.skip(1L);
                        return Utf8.REPLACEMENT_CODE_POINT;
                    }
                    codePoint = b0 & 7;
                    byteCount = 4;
                    min = 65536;
                }
            }
        }
        if (commonReadUtf8CodePoint.size() < byteCount) {
            throw new EOFException("size < " + byteCount + ": " + commonReadUtf8CodePoint.size() + " (to read code point prefixed 0x" + Util.toHexString(b0) + ')');
        }
        for (int i = 1; i < byteCount; i++) {
            int b = commonReadUtf8CodePoint.getByte(i);
            int other$iv5 = 192 & b;
            if (other$iv5 != 128) {
                commonReadUtf8CodePoint.skip(i);
                return Utf8.REPLACEMENT_CODE_POINT;
            }
            int other$iv6 = 63 & b;
            codePoint = (codePoint << 6) | other$iv6;
        }
        commonReadUtf8CodePoint.skip(byteCount);
        if (codePoint > 1114111) {
            return Utf8.REPLACEMENT_CODE_POINT;
        }
        return ((55296 <= codePoint && 57343 >= codePoint) || codePoint < min) ? Utf8.REPLACEMENT_CODE_POINT : codePoint;
    }

    public static final Buffer commonWriteUtf8(Buffer commonWriteUtf8, String string, int beginIndex, int endIndex) {
        int runLimit;
        Intrinsics.checkNotNullParameter(commonWriteUtf8, "$this$commonWriteUtf8");
        Intrinsics.checkNotNullParameter(string, "string");
        int i = 1;
        if (!(beginIndex >= 0)) {
            throw new IllegalArgumentException(("beginIndex < 0: " + beginIndex).toString());
        }
        if (!(endIndex >= beginIndex)) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + endIndex + " < " + beginIndex).toString());
        }
        if (!(endIndex <= string.length())) {
            throw new IllegalArgumentException(("endIndex > string.length: " + endIndex + " > " + string.length()).toString());
        }
        int runSize = beginIndex;
        while (runSize < endIndex) {
            int c = string.charAt(runSize);
            if (c < 128) {
                Segment tail = commonWriteUtf8.writableSegment$okio(i);
                byte[] data = tail.data;
                int segmentOffset = tail.limit - runSize;
                int runLimit2 = Math.min(endIndex, 8192 - segmentOffset);
                int i2 = runSize + 1;
                int i3 = runSize + segmentOffset;
                data[i3] = (byte) c;
                while (i2 < runLimit2) {
                    int c2 = string.charAt(i2);
                    if (c2 >= 128) {
                        break;
                    }
                    data[i2 + segmentOffset] = (byte) c2;
                    i2++;
                }
                int runSize2 = (i2 + segmentOffset) - tail.limit;
                tail.limit += runSize2;
                commonWriteUtf8.setSize$okio(((long) runSize2) + commonWriteUtf8.size());
                runSize = i2;
                runLimit = 1;
            } else if (c < 2048) {
                Segment tail2 = commonWriteUtf8.writableSegment$okio(2);
                tail2.data[tail2.limit] = (byte) ((c >> 6) | 192);
                tail2.data[tail2.limit + 1] = (byte) (128 | (c & 63));
                tail2.limit += 2;
                commonWriteUtf8.setSize$okio(commonWriteUtf8.size() + 2);
                runSize++;
                runLimit = 1;
            } else if (c < 55296 || c > 57343) {
                Segment tail3 = commonWriteUtf8.writableSegment$okio(3);
                tail3.data[tail3.limit] = (byte) ((c >> 12) | 224);
                runLimit = 1;
                tail3.data[tail3.limit + 1] = (byte) ((63 & (c >> 6)) | 128);
                tail3.data[tail3.limit + 2] = (byte) ((c & 63) | 128);
                tail3.limit += 3;
                commonWriteUtf8.setSize$okio(commonWriteUtf8.size() + 3);
                runSize++;
            } else {
                int low = runSize + 1 < endIndex ? string.charAt(runSize + 1) : 0;
                if (c > 56319 || 56320 > low || 57343 < low) {
                    commonWriteUtf8.writeByte(63);
                    runSize++;
                    runLimit = 1;
                } else {
                    int codePoint = (((c & 1023) << 10) | (low & 1023)) + 65536;
                    Segment tail4 = commonWriteUtf8.writableSegment$okio(4);
                    tail4.data[tail4.limit] = (byte) ((codePoint >> 18) | 240);
                    tail4.data[tail4.limit + 1] = (byte) (((codePoint >> 12) & 63) | 128);
                    tail4.data[tail4.limit + 2] = (byte) (((codePoint >> 6) & 63) | 128);
                    tail4.data[tail4.limit + 3] = (byte) (128 | (codePoint & 63));
                    tail4.limit += 4;
                    commonWriteUtf8.setSize$okio(commonWriteUtf8.size() + 4);
                    runSize += 2;
                    runLimit = 1;
                }
            }
            i = runLimit;
        }
        return commonWriteUtf8;
    }

    public static final Buffer commonWriteUtf8CodePoint(Buffer commonWriteUtf8CodePoint, int codePoint) {
        Intrinsics.checkNotNullParameter(commonWriteUtf8CodePoint, "$this$commonWriteUtf8CodePoint");
        if (codePoint < 128) {
            commonWriteUtf8CodePoint.writeByte(codePoint);
        } else if (codePoint < 2048) {
            Segment tail = commonWriteUtf8CodePoint.writableSegment$okio(2);
            tail.data[tail.limit] = (byte) ((codePoint >> 6) | 192);
            tail.data[tail.limit + 1] = (byte) (128 | (codePoint & 63));
            tail.limit += 2;
            commonWriteUtf8CodePoint.setSize$okio(commonWriteUtf8CodePoint.size() + 2);
        } else if (55296 <= codePoint && 57343 >= codePoint) {
            commonWriteUtf8CodePoint.writeByte(63);
        } else if (codePoint < 65536) {
            Segment tail2 = commonWriteUtf8CodePoint.writableSegment$okio(3);
            tail2.data[tail2.limit] = (byte) ((codePoint >> 12) | 224);
            tail2.data[tail2.limit + 1] = (byte) ((63 & (codePoint >> 6)) | 128);
            tail2.data[tail2.limit + 2] = (byte) (128 | (codePoint & 63));
            tail2.limit += 3;
            commonWriteUtf8CodePoint.setSize$okio(commonWriteUtf8CodePoint.size() + 3);
        } else if (codePoint <= 1114111) {
            Segment tail3 = commonWriteUtf8CodePoint.writableSegment$okio(4);
            tail3.data[tail3.limit] = (byte) ((codePoint >> 18) | 240);
            tail3.data[tail3.limit + 1] = (byte) (((codePoint >> 12) & 63) | 128);
            tail3.data[tail3.limit + 2] = (byte) (((codePoint >> 6) & 63) | 128);
            tail3.data[tail3.limit + 3] = (byte) (128 | (codePoint & 63));
            tail3.limit += 4;
            commonWriteUtf8CodePoint.setSize$okio(commonWriteUtf8CodePoint.size() + 4);
        } else {
            throw new IllegalArgumentException("Unexpected code point: 0x" + Util.toHexString(codePoint));
        }
        return commonWriteUtf8CodePoint;
    }

    public static final long commonWriteAll(Buffer commonWriteAll, Source source) throws IOException {
        Intrinsics.checkNotNullParameter(commonWriteAll, "$this$commonWriteAll");
        Intrinsics.checkNotNullParameter(source, "source");
        long totalBytesRead = 0;
        while (true) {
            long readCount = source.read(commonWriteAll, 8192);
            if (readCount != -1) {
                totalBytesRead += readCount;
            } else {
                return totalBytesRead;
            }
        }
    }

    public static final Buffer commonWrite(Buffer commonWrite, Source source, long byteCount) throws IOException {
        Intrinsics.checkNotNullParameter(commonWrite, "$this$commonWrite");
        Intrinsics.checkNotNullParameter(source, "source");
        long byteCount2 = byteCount;
        while (byteCount2 > 0) {
            long read = source.read(commonWrite, byteCount2);
            if (read == -1) {
                throw new EOFException();
            }
            byteCount2 -= read;
        }
        return commonWrite;
    }

    public static final Buffer commonWriteByte(Buffer commonWriteByte, int b) {
        Intrinsics.checkNotNullParameter(commonWriteByte, "$this$commonWriteByte");
        Segment tail = commonWriteByte.writableSegment$okio(1);
        byte[] bArr = tail.data;
        int i = tail.limit;
        tail.limit = i + 1;
        bArr[i] = (byte) b;
        commonWriteByte.setSize$okio(commonWriteByte.size() + 1);
        return commonWriteByte;
    }

    public static final Buffer commonWriteShort(Buffer commonWriteShort, int s) {
        Intrinsics.checkNotNullParameter(commonWriteShort, "$this$commonWriteShort");
        Segment tail = commonWriteShort.writableSegment$okio(2);
        byte[] data = tail.data;
        int limit = tail.limit;
        int limit2 = limit + 1;
        data[limit] = (byte) ((s >>> 8) & 255);
        data[limit2] = (byte) (s & 255);
        tail.limit = limit2 + 1;
        commonWriteShort.setSize$okio(commonWriteShort.size() + 2);
        return commonWriteShort;
    }

    public static final Buffer commonWriteInt(Buffer commonWriteInt, int i) {
        Intrinsics.checkNotNullParameter(commonWriteInt, "$this$commonWriteInt");
        Segment tail = commonWriteInt.writableSegment$okio(4);
        byte[] data = tail.data;
        int limit = tail.limit;
        int limit2 = limit + 1;
        data[limit] = (byte) ((i >>> 24) & 255);
        int limit3 = limit2 + 1;
        data[limit2] = (byte) ((i >>> 16) & 255);
        int limit4 = limit3 + 1;
        data[limit3] = (byte) ((i >>> 8) & 255);
        data[limit4] = (byte) (i & 255);
        tail.limit = limit4 + 1;
        commonWriteInt.setSize$okio(commonWriteInt.size() + 4);
        return commonWriteInt;
    }

    public static final Buffer commonWriteLong(Buffer commonWriteLong, long v) {
        Intrinsics.checkNotNullParameter(commonWriteLong, "$this$commonWriteLong");
        Segment tail = commonWriteLong.writableSegment$okio(8);
        byte[] data = tail.data;
        int limit = tail.limit;
        int limit2 = limit + 1;
        data[limit] = (byte) ((v >>> 56) & 255);
        int limit3 = limit2 + 1;
        data[limit2] = (byte) ((v >>> 48) & 255);
        int limit4 = limit3 + 1;
        data[limit3] = (byte) ((v >>> 40) & 255);
        int limit5 = limit4 + 1;
        data[limit4] = (byte) ((v >>> 32) & 255);
        int limit6 = limit5 + 1;
        data[limit5] = (byte) ((v >>> 24) & 255);
        int limit7 = limit6 + 1;
        data[limit6] = (byte) ((v >>> 16) & 255);
        int limit8 = limit7 + 1;
        data[limit7] = (byte) ((v >>> 8) & 255);
        data[limit8] = (byte) (v & 255);
        tail.limit = limit8 + 1;
        commonWriteLong.setSize$okio(commonWriteLong.size() + 8);
        return commonWriteLong;
    }

    public static final void commonWrite(Buffer commonWrite, Buffer source, long byteCount) {
        Segment tail;
        Intrinsics.checkNotNullParameter(commonWrite, "$this$commonWrite");
        Intrinsics.checkNotNullParameter(source, "source");
        long byteCount2 = byteCount;
        if (!(source != commonWrite)) {
            throw new IllegalArgumentException("source == this".toString());
        }
        Util.checkOffsetAndCount(source.size(), 0L, byteCount2);
        while (byteCount2 > 0) {
            Segment segment = source.head;
            Intrinsics.checkNotNull(segment);
            int i = segment.limit;
            Segment segment2 = source.head;
            Intrinsics.checkNotNull(segment2);
            if (byteCount2 < i - segment2.pos) {
                if (commonWrite.head != null) {
                    Segment segment3 = commonWrite.head;
                    Intrinsics.checkNotNull(segment3);
                    tail = segment3.prev;
                } else {
                    tail = null;
                }
                if (tail != null && tail.owner) {
                    if ((((long) tail.limit) + byteCount2) - ((long) (tail.shared ? 0 : tail.pos)) <= 8192) {
                        Segment segment4 = source.head;
                        Intrinsics.checkNotNull(segment4);
                        segment4.writeTo(tail, (int) byteCount2);
                        source.setSize$okio(source.size() - byteCount2);
                        commonWrite.setSize$okio(commonWrite.size() + byteCount2);
                        return;
                    }
                }
                Segment segment5 = source.head;
                Intrinsics.checkNotNull(segment5);
                source.head = segment5.split((int) byteCount2);
            }
            Segment segmentToMove = source.head;
            Intrinsics.checkNotNull(segmentToMove);
            long movedByteCount = segmentToMove.limit - segmentToMove.pos;
            source.head = segmentToMove.pop();
            if (commonWrite.head == null) {
                commonWrite.head = segmentToMove;
                segmentToMove.prev = segmentToMove;
                segmentToMove.next = segmentToMove.prev;
            } else {
                Segment segment6 = commonWrite.head;
                Intrinsics.checkNotNull(segment6);
                Segment tail2 = segment6.prev;
                Intrinsics.checkNotNull(tail2);
                tail2.push(segmentToMove).compact();
            }
            source.setSize$okio(source.size() - movedByteCount);
            commonWrite.setSize$okio(commonWrite.size() + movedByteCount);
            byteCount2 -= movedByteCount;
        }
    }

    public static final long commonRead(Buffer commonRead, Buffer sink, long byteCount) {
        Intrinsics.checkNotNullParameter(commonRead, "$this$commonRead");
        Intrinsics.checkNotNullParameter(sink, "sink");
        long byteCount2 = byteCount;
        if (!(byteCount2 >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount2).toString());
        }
        if (commonRead.size() == 0) {
            return -1L;
        }
        if (byteCount2 > commonRead.size()) {
            byteCount2 = commonRead.size();
        }
        sink.write(commonRead, byteCount2);
        return byteCount2;
    }

    public static final long commonIndexOf(Buffer commonIndexOf, byte b, long fromIndex, long toIndex) {
        Intrinsics.checkNotNullParameter(commonIndexOf, "$this$commonIndexOf");
        long fromIndex2 = fromIndex;
        long toIndex2 = toIndex;
        if (!(0 <= fromIndex2 && toIndex2 >= fromIndex2)) {
            throw new IllegalArgumentException(("size=" + commonIndexOf.size() + " fromIndex=" + fromIndex2 + " toIndex=" + toIndex2).toString());
        }
        if (toIndex2 > commonIndexOf.size()) {
            toIndex2 = commonIndexOf.size();
        }
        if (fromIndex2 == toIndex2) {
            return -1L;
        }
        Buffer $this$seek$iv = commonIndexOf;
        int $i$f$seek = 0;
        Segment s$iv = $this$seek$iv.head;
        if (s$iv == null) {
            return -1L;
        }
        if ($this$seek$iv.size() - fromIndex2 >= fromIndex2) {
            long offset$iv = 0;
            while (true) {
                long nextOffset$iv = ((long) (s$iv.limit - s$iv.pos)) + offset$iv;
                if (nextOffset$iv > fromIndex2) {
                    break;
                }
                Segment segment = s$iv.next;
                Intrinsics.checkNotNull(segment);
                s$iv = segment;
                offset$iv = nextOffset$iv;
            }
            Segment s = s$iv;
            long offset = offset$iv;
            if (s == null) {
                return -1L;
            }
            Segment s2 = s;
            long offset2 = offset;
            while (offset2 < toIndex2) {
                byte[] data = s2.data;
                long offset$iv2 = offset$iv;
                Segment s3 = s;
                long offset3 = offset;
                int limit = (int) Math.min(s2.limit, (((long) s2.pos) + toIndex2) - offset2);
                for (int pos = (int) ((((long) s2.pos) + fromIndex2) - offset2); pos < limit; pos++) {
                    if (data[pos] == b) {
                        return ((long) (pos - s2.pos)) + offset2;
                    }
                }
                offset2 += (long) (s2.limit - s2.pos);
                fromIndex2 = offset2;
                Segment segment2 = s2.next;
                Intrinsics.checkNotNull(segment2);
                s2 = segment2;
                offset$iv = offset$iv2;
                s = s3;
                offset = offset3;
            }
            return -1L;
        }
        long offset$iv3 = $this$seek$iv.size();
        while (offset$iv3 > fromIndex2) {
            Segment segment3 = s$iv.prev;
            Intrinsics.checkNotNull(segment3);
            s$iv = segment3;
            offset$iv3 -= (long) (s$iv.limit - s$iv.pos);
        }
        Segment s4 = s$iv;
        long offset4 = offset$iv3;
        int i = 0;
        if (s4 == null) {
            return -1L;
        }
        long offset5 = offset4;
        Segment s5 = s4;
        while (offset5 < toIndex2) {
            Buffer $this$seek$iv2 = $this$seek$iv;
            byte[] data2 = s5.data;
            Segment s6 = s4;
            int i2 = i;
            int $i$f$seek2 = $i$f$seek;
            Segment s$iv2 = s$iv;
            int limit2 = (int) Math.min(s5.limit, (((long) s5.pos) + toIndex2) - offset5);
            for (int pos2 = (int) ((((long) s5.pos) + fromIndex2) - offset5); pos2 < limit2; pos2++) {
                if (data2[pos2] == b) {
                    return ((long) (pos2 - s5.pos)) + offset5;
                }
            }
            offset5 += (long) (s5.limit - s5.pos);
            fromIndex2 = offset5;
            Segment segment4 = s5.next;
            Intrinsics.checkNotNull(segment4);
            s5 = segment4;
            $this$seek$iv = $this$seek$iv2;
            s4 = s6;
            i = i2;
            $i$f$seek = $i$f$seek2;
            s$iv = s$iv2;
        }
        return -1L;
    }

    public static final long commonIndexOf(Buffer commonIndexOf, ByteString bytes, long fromIndex) {
        Intrinsics.checkNotNullParameter(commonIndexOf, "$this$commonIndexOf");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        long fromIndex2 = fromIndex;
        if (!(bytes.size() > 0)) {
            throw new IllegalArgumentException("bytes is empty".toString());
        }
        if (!(fromIndex2 >= 0)) {
            throw new IllegalArgumentException(("fromIndex < 0: " + fromIndex2).toString());
        }
        long fromIndex$iv = fromIndex2;
        int $i$f$seek = 0;
        Segment s$iv = commonIndexOf.head;
        if (s$iv == null) {
            return -1L;
        }
        if (commonIndexOf.size() - fromIndex$iv < fromIndex$iv) {
            long offset$iv = commonIndexOf.size();
            while (offset$iv > fromIndex$iv) {
                Segment segment = s$iv.prev;
                Intrinsics.checkNotNull(segment);
                s$iv = segment;
                offset$iv -= (long) (s$iv.limit - s$iv.pos);
            }
            Segment s = s$iv;
            long offset = offset$iv;
            if (s == null) {
                return -1L;
            }
            long offset2 = offset;
            byte[] targetByteArray = bytes.internalArray$okio();
            byte b0 = targetByteArray[0];
            int bytesSize = bytes.size();
            long resultLimit = (commonIndexOf.size() - ((long) bytesSize)) + 1;
            Segment s2 = s;
            while (offset2 < resultLimit) {
                byte[] data = s2.data;
                int a$iv = s2.limit;
                int $i$f$seek2 = $i$f$seek;
                Segment s$iv2 = s$iv;
                long b$iv = (((long) s2.pos) + resultLimit) - offset2;
                long offset3 = offset;
                Segment s3 = s;
                int a$iv2 = (int) Math.min(a$iv, b$iv);
                for (int pos = (int) ((((long) s2.pos) + fromIndex2) - offset2); pos < a$iv2; pos++) {
                    if (data[pos] == b0 && rangeEquals(s2, pos + 1, targetByteArray, 1, bytesSize)) {
                        return ((long) (pos - s2.pos)) + offset2;
                    }
                }
                offset2 += (long) (s2.limit - s2.pos);
                fromIndex2 = offset2;
                Segment segment2 = s2.next;
                Intrinsics.checkNotNull(segment2);
                s2 = segment2;
                s = s3;
                $i$f$seek = $i$f$seek2;
                s$iv = s$iv2;
                offset = offset3;
            }
            return -1L;
        }
        long offset$iv2 = 0;
        while (true) {
            long nextOffset$iv = ((long) (s$iv.limit - s$iv.pos)) + offset$iv2;
            if (nextOffset$iv > fromIndex$iv) {
                break;
            }
            Segment segment3 = s$iv.next;
            Intrinsics.checkNotNull(segment3);
            s$iv = segment3;
            offset$iv2 = nextOffset$iv;
            fromIndex$iv = fromIndex$iv;
        }
        Segment s4 = s$iv;
        long offset4 = offset$iv2;
        int i = 0;
        if (s4 == null) {
            return -1L;
        }
        Segment s5 = s4;
        long offset5 = offset4;
        byte[] targetByteArray2 = bytes.internalArray$okio();
        byte b1 = targetByteArray2[0];
        int bytesSize2 = bytes.size();
        long resultLimit2 = (commonIndexOf.size() - ((long) bytesSize2)) + 1;
        while (offset5 < resultLimit2) {
            byte[] data2 = s5.data;
            int a$iv3 = s5.limit;
            int i2 = i;
            long fromIndex$iv2 = fromIndex$iv;
            long b$iv2 = (((long) s5.pos) + resultLimit2) - offset5;
            long offset6 = offset4;
            int a$iv4 = (int) Math.min(a$iv3, b$iv2);
            for (int pos2 = (int) ((((long) s5.pos) + fromIndex2) - offset5); pos2 < a$iv4; pos2++) {
                if (data2[pos2] == b1 && rangeEquals(s5, pos2 + 1, targetByteArray2, 1, bytesSize2)) {
                    return ((long) (pos2 - s5.pos)) + offset5;
                }
            }
            offset5 += (long) (s5.limit - s5.pos);
            fromIndex2 = offset5;
            Segment segment4 = s5.next;
            Intrinsics.checkNotNull(segment4);
            s5 = segment4;
            i = i2;
            fromIndex$iv = fromIndex$iv2;
            offset4 = offset6;
        }
        return -1L;
    }

    public static final long commonIndexOfElement(Buffer commonIndexOfElement, ByteString targetBytes, long fromIndex) {
        ByteString targetBytes2 = targetBytes;
        int $i$f$commonIndexOfElement = 0;
        Intrinsics.checkNotNullParameter(commonIndexOfElement, "$this$commonIndexOfElement");
        Intrinsics.checkNotNullParameter(targetBytes2, "targetBytes");
        long fromIndex2 = fromIndex;
        if (!(fromIndex2 >= 0)) {
            throw new IllegalArgumentException(("fromIndex < 0: " + fromIndex2).toString());
        }
        Buffer $this$seek$iv = commonIndexOfElement;
        Segment s$iv = $this$seek$iv.head;
        if (s$iv == null) {
            return -1L;
        }
        if ($this$seek$iv.size() - fromIndex2 < fromIndex2) {
            long offset$iv = $this$seek$iv.size();
            while (offset$iv > fromIndex2) {
                Segment segment = s$iv.prev;
                Intrinsics.checkNotNull(segment);
                s$iv = segment;
                offset$iv -= (long) (s$iv.limit - s$iv.pos);
            }
            Segment s = s$iv;
            long offset = offset$iv;
            if (s == null) {
                return -1L;
            }
            long offset2 = offset;
            if (targetBytes.size() == 2) {
                int b0 = targetBytes2.getByte(0);
                int b1 = targetBytes2.getByte(1);
                Segment s2 = s;
                while (offset2 < commonIndexOfElement.size()) {
                    int $i$f$commonIndexOfElement2 = $i$f$commonIndexOfElement;
                    byte[] data = s2.data;
                    Buffer $this$seek$iv2 = $this$seek$iv;
                    int pos = (int) ((((long) s2.pos) + fromIndex2) - offset2);
                    int limit = s2.limit;
                    while (pos < limit) {
                        int limit2 = limit;
                        int limit3 = data[pos];
                        if (limit3 == b0 || limit3 == b1) {
                            return ((long) (pos - s2.pos)) + offset2;
                        }
                        pos++;
                        limit = limit2;
                    }
                    offset2 += (long) (s2.limit - s2.pos);
                    fromIndex2 = offset2;
                    Segment segment2 = s2.next;
                    Intrinsics.checkNotNull(segment2);
                    s2 = segment2;
                    $i$f$commonIndexOfElement = $i$f$commonIndexOfElement2;
                    $this$seek$iv = $this$seek$iv2;
                }
                return -1L;
            }
            byte[] targetByteArray = targetBytes.internalArray$okio();
            Segment s3 = s;
            while (offset2 < commonIndexOfElement.size()) {
                byte[] data2 = s3.data;
                int pos2 = (int) ((((long) s3.pos) + fromIndex2) - offset2);
                int limit4 = s3.limit;
                while (pos2 < limit4) {
                    byte b = data2[pos2];
                    byte[] data3 = data2;
                    long fromIndex3 = fromIndex2;
                    for (byte t : targetByteArray) {
                        if (b == t) {
                            return ((long) (pos2 - s3.pos)) + offset2;
                        }
                    }
                    pos2++;
                    data2 = data3;
                    fromIndex2 = fromIndex3;
                }
                offset2 += (long) (s3.limit - s3.pos);
                fromIndex2 = offset2;
                Segment segment3 = s3.next;
                Intrinsics.checkNotNull(segment3);
                s3 = segment3;
            }
            return -1L;
        }
        long offset$iv2 = 0;
        while (true) {
            long nextOffset$iv = ((long) (s$iv.limit - s$iv.pos)) + offset$iv2;
            if (nextOffset$iv > fromIndex2) {
                break;
            }
            Segment segment4 = s$iv.next;
            Intrinsics.checkNotNull(segment4);
            s$iv = segment4;
            offset$iv2 = nextOffset$iv;
            targetBytes2 = targetBytes;
        }
        Segment s4 = s$iv;
        long offset3 = offset$iv2;
        if (s4 == null) {
            return -1L;
        }
        Segment s5 = s4;
        long offset4 = offset3;
        if (targetBytes.size() == 2) {
            int b2 = targetBytes2.getByte(0);
            int b3 = targetBytes2.getByte(1);
            while (offset4 < commonIndexOfElement.size()) {
                byte[] data4 = s5.data;
                long offset$iv3 = offset$iv2;
                int pos3 = (int) ((((long) s5.pos) + fromIndex2) - offset4);
                int limit5 = s5.limit;
                while (pos3 < limit5) {
                    int limit6 = limit5;
                    int limit7 = data4[pos3];
                    if (limit7 == b2 || limit7 == b3) {
                        return ((long) (pos3 - s5.pos)) + offset4;
                    }
                    pos3++;
                    limit5 = limit6;
                }
                offset4 += (long) (s5.limit - s5.pos);
                fromIndex2 = offset4;
                Segment segment5 = s5.next;
                Intrinsics.checkNotNull(segment5);
                s5 = segment5;
                offset$iv2 = offset$iv3;
            }
            return -1L;
        }
        byte[] targetByteArray2 = targetBytes.internalArray$okio();
        while (offset4 < commonIndexOfElement.size()) {
            byte[] data5 = s5.data;
            int pos4 = (int) ((((long) s5.pos) + fromIndex2) - offset4);
            int limit8 = s5.limit;
            while (pos4 < limit8) {
                byte b4 = data5[pos4];
                byte[] data6 = data5;
                int length = targetByteArray2.length;
                Segment s6 = s4;
                int i = 0;
                while (i < length) {
                    int i2 = length;
                    byte t2 = targetByteArray2[i];
                    if (b4 == t2) {
                        return ((long) (pos4 - s5.pos)) + offset4;
                    }
                    i++;
                    length = i2;
                }
                pos4++;
                data5 = data6;
                s4 = s6;
            }
            byte[] targetByteArray3 = targetByteArray2;
            offset4 += (long) (s5.limit - s5.pos);
            fromIndex2 = offset4;
            Segment segment6 = s5.next;
            Intrinsics.checkNotNull(segment6);
            s5 = segment6;
            targetByteArray2 = targetByteArray3;
        }
        return -1L;
    }

    public static final boolean commonRangeEquals(Buffer commonRangeEquals, long offset, ByteString bytes, int bytesOffset, int byteCount) {
        Intrinsics.checkNotNullParameter(commonRangeEquals, "$this$commonRangeEquals");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (offset < 0 || bytesOffset < 0 || byteCount < 0 || commonRangeEquals.size() - offset < byteCount || bytes.size() - bytesOffset < byteCount) {
            return false;
        }
        for (int i = 0; i < byteCount; i++) {
            if (commonRangeEquals.getByte(((long) i) + offset) != bytes.getByte(bytesOffset + i)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean commonEquals(Buffer commonEquals, Object other) {
        Intrinsics.checkNotNullParameter(commonEquals, "$this$commonEquals");
        if (commonEquals == other) {
            return true;
        }
        if (!(other instanceof Buffer) || commonEquals.size() != ((Buffer) other).size()) {
            return false;
        }
        if (commonEquals.size() == 0) {
            return true;
        }
        Segment sa = commonEquals.head;
        Intrinsics.checkNotNull(sa);
        Segment sb = ((Buffer) other).head;
        Intrinsics.checkNotNull(sb);
        int posA = sa.pos;
        int posB = sb.pos;
        long pos = 0;
        while (pos < commonEquals.size()) {
            long count = Math.min(sa.limit - posA, sb.limit - posB);
            for (long i = 0; i < count; i++) {
                int posA2 = posA + 1;
                int posB2 = posB + 1;
                if (sa.data[posA] != sb.data[posB]) {
                    return false;
                }
                posA = posA2;
                posB = posB2;
            }
            if (posA == sa.limit) {
                Segment segment = sa.next;
                Intrinsics.checkNotNull(segment);
                sa = segment;
                posA = sa.pos;
            }
            if (posB == sb.limit) {
                Segment segment2 = sb.next;
                Intrinsics.checkNotNull(segment2);
                sb = segment2;
                posB = sb.pos;
            }
            pos += count;
        }
        return true;
    }

    public static final int commonHashCode(Buffer commonHashCode) {
        Intrinsics.checkNotNullParameter(commonHashCode, "$this$commonHashCode");
        Segment s = commonHashCode.head;
        if (s == null) {
            return 0;
        }
        int result = 1;
        do {
            int limit = s.limit;
            for (int pos = s.pos; pos < limit; pos++) {
                result = (result * 31) + s.data[pos];
            }
            Segment segment = s.next;
            Intrinsics.checkNotNull(segment);
            s = segment;
        } while (s != commonHashCode.head);
        return result;
    }

    public static final Buffer commonCopy(Buffer commonCopy) {
        Intrinsics.checkNotNullParameter(commonCopy, "$this$commonCopy");
        Buffer result = new Buffer();
        if (commonCopy.size() == 0) {
            return result;
        }
        Segment head = commonCopy.head;
        Intrinsics.checkNotNull(head);
        Segment headCopy = head.sharedCopy();
        result.head = headCopy;
        headCopy.prev = result.head;
        headCopy.next = headCopy.prev;
        for (Segment s = head.next; s != head; s = s.next) {
            Segment segment = headCopy.prev;
            Intrinsics.checkNotNull(segment);
            Intrinsics.checkNotNull(s);
            segment.push(s.sharedCopy());
        }
        result.setSize$okio(commonCopy.size());
        return result;
    }

    public static final ByteString commonSnapshot(Buffer commonSnapshot) {
        Intrinsics.checkNotNullParameter(commonSnapshot, "$this$commonSnapshot");
        if (!(commonSnapshot.size() <= ((long) Integer.MAX_VALUE))) {
            throw new IllegalStateException(("size > Int.MAX_VALUE: " + commonSnapshot.size()).toString());
        }
        return commonSnapshot.snapshot((int) commonSnapshot.size());
    }

    public static final ByteString commonSnapshot(Buffer commonSnapshot, int byteCount) {
        Intrinsics.checkNotNullParameter(commonSnapshot, "$this$commonSnapshot");
        if (byteCount == 0) {
            return ByteString.EMPTY;
        }
        Util.checkOffsetAndCount(commonSnapshot.size(), 0L, byteCount);
        int offset = 0;
        int segmentCount = 0;
        Segment s = commonSnapshot.head;
        while (offset < byteCount) {
            Intrinsics.checkNotNull(s);
            if (s.limit == s.pos) {
                throw new AssertionError("s.limit == s.pos");
            }
            offset += s.limit - s.pos;
            segmentCount++;
            s = s.next;
        }
        byte[][] segments = new byte[segmentCount][];
        int[] directory = new int[segmentCount * 2];
        int offset2 = 0;
        int segmentCount2 = 0;
        Segment s2 = commonSnapshot.head;
        while (offset2 < byteCount) {
            Intrinsics.checkNotNull(s2);
            segments[segmentCount2] = s2.data;
            offset2 += s2.limit - s2.pos;
            directory[segmentCount2] = Math.min(offset2, byteCount);
            directory[segments.length + segmentCount2] = s2.pos;
            s2.shared = true;
            segmentCount2++;
            s2 = s2.next;
        }
        return new SegmentedByteString(segments, directory);
    }
}
