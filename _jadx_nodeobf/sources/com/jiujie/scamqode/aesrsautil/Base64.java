package com.jiujie.scamqode.aesrsautil;

import java.io.UnsupportedEncodingException;
import kotlin.jvm.internal.ByteCompanionObject;
import okio.Utf8;

/* JADX INFO: loaded from: classes3.dex */
public class Base64 {
    static final int BASELENGTH = 255;
    static final int CHUNK_SIZE = 76;
    static final int EIGHTBIT = 8;
    static final int FOURBYTE = 4;
    static final int LOOKUPLENGTH = 64;
    static final byte PAD = 61;
    static final int SIGN = -128;
    static final int SIXTEENBIT = 16;
    static final int TWENTYFOURBITGROUP = 24;
    static final byte[] CHUNK_SEPARATOR = "\r\n".getBytes();
    private static byte[] base64Alphabet = new byte[255];
    private static byte[] lookUpBase64Alphabet = new byte[64];

    static {
        for (int i = 0; i < 255; i++) {
            base64Alphabet[i] = -1;
        }
        for (int i2 = 90; i2 >= 65; i2--) {
            base64Alphabet[i2] = (byte) (i2 - 65);
        }
        for (int i3 = 122; i3 >= 97; i3--) {
            base64Alphabet[i3] = (byte) ((i3 - 97) + 26);
        }
        for (int i4 = 57; i4 >= 48; i4--) {
            base64Alphabet[i4] = (byte) ((i4 - 48) + 52);
        }
        byte[] bArr = base64Alphabet;
        bArr[43] = 62;
        bArr[47] = Utf8.REPLACEMENT_BYTE;
        for (int i5 = 0; i5 <= 25; i5++) {
            lookUpBase64Alphabet[i5] = (byte) (i5 + 65);
        }
        int i6 = 26;
        int j = 0;
        while (i6 <= 51) {
            lookUpBase64Alphabet[i6] = (byte) (j + 97);
            i6++;
            j++;
        }
        int i7 = 52;
        int j2 = 0;
        while (i7 <= 61) {
            lookUpBase64Alphabet[i7] = (byte) (j2 + 48);
            i7++;
            j2++;
        }
        byte[] bArr2 = lookUpBase64Alphabet;
        bArr2[62] = 43;
        bArr2[63] = 47;
    }

    private static boolean isBase64(byte octect) {
        if (octect == 61 || base64Alphabet[octect] != -1) {
            return true;
        }
        return false;
    }

    public static boolean isArrayByteBase64(byte[] arrayOctect) {
        byte[] arrayOctect2 = discardWhitespace(arrayOctect);
        int length = arrayOctect2.length;
        if (length == 0) {
            return true;
        }
        for (byte b : arrayOctect2) {
            if (!isBase64(b)) {
                return false;
            }
        }
        return true;
    }

    public static byte[] encodeBase64(byte[] binaryData) {
        return encodeBase64(binaryData, false);
    }

    public static byte[] encodeBase64Chunked(byte[] binaryData) {
        return encodeBase64(binaryData, true);
    }

    public static byte[] decode(byte[] pArray) {
        return decodeBase64(pArray);
    }

    public static byte[] encodeBase64(byte[] binaryData, boolean isChunked) {
        int encodedDataLength;
        int lengthDataBits = binaryData.length * 8;
        int fewerThan24bits = lengthDataBits % 24;
        int numberTriplets = lengthDataBits / 24;
        int nbrChunks = 0;
        if (fewerThan24bits != 0) {
            encodedDataLength = (numberTriplets + 1) * 4;
        } else {
            encodedDataLength = numberTriplets * 4;
        }
        if (isChunked) {
            byte[] bArr = CHUNK_SEPARATOR;
            nbrChunks = bArr.length == 0 ? 0 : (int) Math.ceil(encodedDataLength / 76.0f);
            encodedDataLength += bArr.length * nbrChunks;
        }
        byte[] encodedData = new byte[encodedDataLength];
        int encodedIndex = 0;
        int i = 0;
        int nextSeparatorIndex = 76;
        int chunksSoFar = 0;
        while (i < numberTriplets) {
            int dataIndex = i * 3;
            byte b1 = binaryData[dataIndex];
            byte b2 = binaryData[dataIndex + 1];
            byte b3 = binaryData[dataIndex + 2];
            int numberTriplets2 = numberTriplets;
            byte l = (byte) (b2 & 15);
            byte k = (byte) (b1 & 3);
            byte val1 = (byte) ((b1 & ByteCompanionObject.MIN_VALUE) == 0 ? b1 >> 2 : (b1 >> 2) ^ 192);
            byte val2 = (byte) ((b2 & ByteCompanionObject.MIN_VALUE) == 0 ? b2 >> 4 : (b2 >> 4) ^ 240);
            byte val3 = (byte) ((b3 & ByteCompanionObject.MIN_VALUE) == 0 ? b3 >> 6 : (b3 >> 6) ^ 252);
            byte[] bArr2 = lookUpBase64Alphabet;
            encodedData[encodedIndex] = bArr2[val1];
            encodedData[encodedIndex + 1] = bArr2[val2 | (k << 4)];
            encodedData[encodedIndex + 2] = bArr2[(l << 2) | val3];
            encodedData[encodedIndex + 3] = bArr2[b3 & Utf8.REPLACEMENT_BYTE];
            encodedIndex += 4;
            if (!isChunked || encodedIndex != nextSeparatorIndex) {
                nextSeparatorIndex = nextSeparatorIndex;
            } else {
                byte[] bArr3 = CHUNK_SEPARATOR;
                int nextSeparatorIndex2 = bArr3.length;
                k = k;
                System.arraycopy(bArr3, 0, encodedData, encodedIndex, nextSeparatorIndex2);
                chunksSoFar++;
                nextSeparatorIndex = ((chunksSoFar + 1) * 76) + (bArr3.length * chunksSoFar);
                encodedIndex += bArr3.length;
            }
            i++;
            numberTriplets = numberTriplets2;
        }
        int numberTriplets3 = i * 3;
        if (fewerThan24bits == 8) {
            byte b4 = binaryData[numberTriplets3];
            byte k2 = (byte) (b4 & 3);
            byte val4 = (byte) ((b4 & ByteCompanionObject.MIN_VALUE) == 0 ? b4 >> 2 : (b4 >> 2) ^ 192);
            byte[] bArr4 = lookUpBase64Alphabet;
            encodedData[encodedIndex] = bArr4[val4];
            encodedData[encodedIndex + 1] = bArr4[k2 << 4];
            encodedData[encodedIndex + 2] = PAD;
            encodedData[encodedIndex + 3] = PAD;
        } else if (fewerThan24bits == 16) {
            byte b5 = binaryData[numberTriplets3];
            byte b6 = binaryData[numberTriplets3 + 1];
            byte l2 = (byte) (b6 & 15);
            byte k3 = (byte) (b5 & 3);
            byte val5 = (byte) ((b5 & ByteCompanionObject.MIN_VALUE) == 0 ? b5 >> 2 : (b5 >> 2) ^ 192);
            int i2 = b6 >> 4;
            if ((b6 & ByteCompanionObject.MIN_VALUE) != 0) {
                i2 ^= 240;
            }
            byte val6 = (byte) i2;
            byte[] bArr5 = lookUpBase64Alphabet;
            encodedData[encodedIndex] = bArr5[val5];
            encodedData[encodedIndex + 1] = bArr5[val6 | (k3 << 4)];
            encodedData[encodedIndex + 2] = bArr5[l2 << 2];
            encodedData[encodedIndex + 3] = PAD;
        }
        if (isChunked && chunksSoFar < nbrChunks) {
            byte[] bArr6 = CHUNK_SEPARATOR;
            System.arraycopy(bArr6, 0, encodedData, encodedDataLength - bArr6.length, bArr6.length);
        }
        return encodedData;
    }

    public static byte[] decodeBase64(byte[] base64Data) {
        byte[] base64Data2 = discardNonBase64(base64Data);
        if (base64Data2.length == 0) {
            return new byte[0];
        }
        int numberQuadruple = base64Data2.length / 4;
        int encodedIndex = 0;
        int lastData = base64Data2.length;
        while (base64Data2[lastData - 1] == 61) {
            lastData--;
            if (lastData == 0) {
                return new byte[0];
            }
        }
        byte[] decodedData = new byte[lastData - numberQuadruple];
        for (int i = 0; i < numberQuadruple; i++) {
            int dataIndex = i * 4;
            byte marker0 = base64Data2[dataIndex + 2];
            byte marker1 = base64Data2[dataIndex + 3];
            byte[] bArr = base64Alphabet;
            byte b1 = bArr[base64Data2[dataIndex]];
            byte b2 = bArr[base64Data2[dataIndex + 1]];
            if (marker0 != 61 && marker1 != 61) {
                byte b3 = bArr[marker0];
                byte b4 = bArr[marker1];
                decodedData[encodedIndex] = (byte) ((b1 << 2) | (b2 >> 4));
                decodedData[encodedIndex + 1] = (byte) (((b2 & 15) << 4) | ((b3 >> 2) & 15));
                decodedData[encodedIndex + 2] = (byte) ((b3 << 6) | b4);
            } else if (marker0 == 61) {
                decodedData[encodedIndex] = (byte) ((b1 << 2) | (b2 >> 4));
            } else if (marker1 == 61) {
                byte b5 = bArr[marker0];
                decodedData[encodedIndex] = (byte) ((b1 << 2) | (b2 >> 4));
                decodedData[encodedIndex + 1] = (byte) (((b2 & 15) << 4) | ((b5 >> 2) & 15));
            }
            encodedIndex += 3;
        }
        return decodedData;
    }

    static byte[] discardWhitespace(byte[] data) {
        byte[] groomedData = new byte[data.length];
        int bytesCopied = 0;
        for (int i = 0; i < data.length; i++) {
            switch (data[i]) {
                case 9:
                case 10:
                case 13:
                case 32:
                    break;
                default:
                    groomedData[bytesCopied] = data[i];
                    bytesCopied++;
                    break;
            }
        }
        byte[] packedData = new byte[bytesCopied];
        System.arraycopy(groomedData, 0, packedData, 0, bytesCopied);
        return packedData;
    }

    static byte[] discardNonBase64(byte[] data) {
        byte[] groomedData = new byte[data.length];
        int bytesCopied = 0;
        for (int i = 0; i < data.length; i++) {
            if (isBase64(data[i])) {
                groomedData[bytesCopied] = data[i];
                bytesCopied++;
            }
        }
        byte[] packedData = new byte[bytesCopied];
        System.arraycopy(groomedData, 0, packedData, 0, bytesCopied);
        return packedData;
    }

    public static byte[] encode(byte[] pArray) {
        return encodeBase64(pArray, false);
    }

    public static String encode(String str) throws UnsupportedEncodingException {
        String baseStr = new String(encode(str.getBytes("UTF-8")));
        String tempStr = Digest.digest(str).toUpperCase();
        String result = tempStr + baseStr;
        return new String(encode(result.getBytes("UTF-8")));
    }

    public static String decode(String cryptoStr) throws UnsupportedEncodingException {
        if (cryptoStr.length() < 40) {
            return "";
        }
        try {
            String tempStr = new String(decode(cryptoStr.getBytes("UTF-8")));
            String result = tempStr.substring(40, tempStr.length());
            return new String(decode(result.getBytes("UTF-8")));
        } catch (ArrayIndexOutOfBoundsException e) {
            return "";
        }
    }

    public static byte[] decode2(String encoded) {
        if (encoded == null) {
            return null;
        }
        char[] base64Data = encoded.toCharArray();
        int len = removeWhiteSpace(base64Data);
        if (len % 4 != 0) {
            return null;
        }
        int numberQuadruple = len / 4;
        if (numberQuadruple == 0) {
            return new byte[0];
        }
        int i = 0;
        int encodedIndex = 0;
        int dataIndex = 0;
        byte[] decodedData = new byte[numberQuadruple * 3];
        while (i < numberQuadruple - 1) {
            int dataIndex2 = dataIndex + 1;
            char d1 = base64Data[dataIndex];
            if (!isData(d1)) {
                return null;
            }
            int dataIndex3 = dataIndex2 + 1;
            char d2 = base64Data[dataIndex2];
            if (isData(d2)) {
                int dataIndex4 = dataIndex3 + 1;
                char d3 = base64Data[dataIndex3];
                if (isData(d3)) {
                    dataIndex = dataIndex4 + 1;
                    char d4 = base64Data[dataIndex4];
                    if (!isData(d4)) {
                        return null;
                    }
                    byte[] bArr = base64Alphabet;
                    byte b1 = bArr[d1];
                    byte b2 = bArr[d2];
                    byte b3 = bArr[d3];
                    byte b4 = bArr[d4];
                    int encodedIndex2 = encodedIndex + 1;
                    decodedData[encodedIndex] = (byte) ((b1 << 2) | (b2 >> 4));
                    int encodedIndex3 = encodedIndex2 + 1;
                    decodedData[encodedIndex2] = (byte) (((b2 & 15) << 4) | ((b3 >> 2) & 15));
                    encodedIndex = encodedIndex3 + 1;
                    decodedData[encodedIndex3] = (byte) ((b3 << 6) | b4);
                    i++;
                } else {
                    return null;
                }
            } else {
                return null;
            }
        }
        int dataIndex5 = dataIndex + 1;
        char d5 = base64Data[dataIndex];
        if (!isData(d5)) {
            return null;
        }
        int dataIndex6 = dataIndex5 + 1;
        char d6 = base64Data[dataIndex5];
        if (!isData(d6)) {
            return null;
        }
        byte[] bArr2 = base64Alphabet;
        byte b5 = bArr2[d5];
        byte b6 = bArr2[d6];
        int dataIndex7 = dataIndex6 + 1;
        char d7 = base64Data[dataIndex6];
        int i2 = dataIndex7 + 1;
        char d8 = base64Data[dataIndex7];
        if (!isData(d7) || !isData(d8)) {
            if (isPad(d7) && isPad(d8)) {
                if ((b6 & 15) != 0) {
                    return null;
                }
                byte[] tmp = new byte[(i * 3) + 1];
                System.arraycopy(decodedData, 0, tmp, 0, i * 3);
                tmp[encodedIndex] = (byte) ((b5 << 2) | (b6 >> 4));
                return tmp;
            }
            if (!isPad(d7) && isPad(d8)) {
                byte b7 = base64Alphabet[d7];
                if ((b7 & 3) != 0) {
                    return null;
                }
                byte[] tmp2 = new byte[(i * 3) + 2];
                System.arraycopy(decodedData, 0, tmp2, 0, i * 3);
                tmp2[encodedIndex] = (byte) ((b5 << 2) | (b6 >> 4));
                tmp2[encodedIndex + 1] = (byte) (((b6 & 15) << 4) | ((b7 >> 2) & 15));
                return tmp2;
            }
            return null;
        }
        byte[] bArr3 = base64Alphabet;
        byte b8 = bArr3[d7];
        byte b9 = bArr3[d8];
        int encodedIndex4 = encodedIndex + 1;
        decodedData[encodedIndex] = (byte) ((b5 << 2) | (b6 >> 4));
        int encodedIndex5 = encodedIndex4 + 1;
        decodedData[encodedIndex4] = (byte) (((b6 & 15) << 4) | ((b8 >> 2) & 15));
        int i3 = encodedIndex5 + 1;
        decodedData[encodedIndex5] = (byte) ((b8 << 6) | b9);
        return decodedData;
    }

    private static boolean isWhiteSpace(char octect) {
        return octect == ' ' || octect == '\r' || octect == '\n' || octect == '\t';
    }

    private static boolean isData(char octect) {
        return octect < 255 && base64Alphabet[octect] != -1;
    }

    private static boolean isPad(char octect) {
        return octect == '=';
    }

    private static int removeWhiteSpace(char[] data) {
        if (data == null) {
            return 0;
        }
        int newSize = 0;
        int len = data.length;
        for (int i = 0; i < len; i++) {
            if (!isWhiteSpace(data[i])) {
                data[newSize] = data[i];
                newSize++;
            }
        }
        return newSize;
    }
}
