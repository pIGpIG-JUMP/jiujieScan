package com.google.zxing.common.detector;

import com.google.zxing.NotFoundException;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class MonochromeRectangleDetector {
    private static final int MAX_MODULES = 32;
    private final BitMatrix image;

    public MonochromeRectangleDetector(BitMatrix image) {
        this.image = image;
    }

    public ResultPoint[] detect() throws NotFoundException {
        int height = this.image.getHeight();
        int width = this.image.getWidth();
        int halfHeight = height / 2;
        int halfWidth = width / 2;
        int deltaY = Math.max(1, height / 256);
        int deltaX = Math.max(1, width / 256);
        ResultPoint pointA = findCornerFromCenter(halfWidth, 0, 0, width, halfHeight, -deltaY, 0, height, halfWidth / 2);
        int top = ((int) pointA.getY()) - 1;
        ResultPoint pointB = findCornerFromCenter(halfWidth, -deltaX, 0, width, halfHeight, 0, top, height, halfHeight / 2);
        int left = ((int) pointB.getX()) - 1;
        ResultPoint pointC = findCornerFromCenter(halfWidth, deltaX, left, width, halfHeight, 0, top, height, halfHeight / 2);
        int right = ((int) pointC.getX()) + 1;
        ResultPoint pointD = findCornerFromCenter(halfWidth, 0, left, right, halfHeight, deltaY, top, height, halfWidth / 2);
        int bottom = ((int) pointD.getY()) + 1;
        ResultPoint pointA2 = findCornerFromCenter(halfWidth, 0, left, right, halfHeight, -deltaY, top, bottom, halfWidth / 4);
        return new ResultPoint[]{pointA2, pointB, pointC, pointD};
    }

    private ResultPoint findCornerFromCenter(int centerX, int deltaX, int left, int right, int centerY, int deltaY, int top, int bottom, int maxWhiteRun) throws NotFoundException {
        int[] range;
        int[] lastRange = null;
        int y = centerY;
        int x = centerX;
        while (y < bottom && y >= top && x < right && x >= left) {
            if (deltaX == 0) {
                range = blackWhiteRange(y, maxWhiteRun, left, right, true);
            } else {
                range = blackWhiteRange(x, maxWhiteRun, top, bottom, false);
            }
            if (range == null) {
                if (lastRange == null) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (deltaX == 0) {
                    int lastY = y - deltaY;
                    if (lastRange[0] < centerX) {
                        if (lastRange[1] > centerX) {
                            return new ResultPoint(lastRange[deltaY > 0 ? (char) 0 : (char) 1], lastY);
                        }
                        return new ResultPoint(lastRange[0], lastY);
                    }
                    return new ResultPoint(lastRange[1], lastY);
                }
                int lastY2 = x - deltaX;
                if (lastRange[0] < centerY) {
                    if (lastRange[1] > centerY) {
                        return new ResultPoint(lastY2, lastRange[deltaX < 0 ? (char) 0 : (char) 1]);
                    }
                    return new ResultPoint(lastY2, lastRange[0]);
                }
                return new ResultPoint(lastY2, lastRange[1]);
            }
            lastRange = range;
            y += deltaY;
            x += deltaX;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0020  */
    /* JADX WARN: Code duplicated, block: B:41:0x0057  */
    /* JADX WARN: Code duplicated, block: B:69:0x002b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0031 A[EDGE_INSN: B:70:0x0031->B:22:0x0031 BREAK  A[LOOP:1: B:13:0x001c->B:74:0x001c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0031 A[EDGE_INSN: B:71:0x0031->B:22:0x0031 BREAK  A[LOOP:1: B:13:0x001c->B:74:0x001c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0024 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0031 A[EDGE_INSN: B:73:0x0031->B:22:0x0031 BREAK  A[LOOP:1: B:13:0x001c->B:74:0x001c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x001c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x001c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0068 A[EDGE_INSN: B:87:0x0068->B:48:0x0068 BREAK  A[LOOP:3: B:39:0x0054->B:92:0x0054], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0068 A[EDGE_INSN: B:89:0x0068->B:48:0x0068 BREAK  A[LOOP:3: B:39:0x0054->B:92:0x0054], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x005b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0068 A[EDGE_INSN: B:91:0x0068->B:48:0x0068 BREAK  A[LOOP:3: B:39:0x0054->B:92:0x0054], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0054 A[SYNTHETIC] */
    private int[] blackWhiteRange(int fixedDimension, int maxWhiteRun, int minDim, int maxDim, boolean horizontal) {
        BitMatrix bitMatrix;
        BitMatrix bitMatrix2;
        int center = (minDim + maxDim) / 2;
        int start = center;
        while (start >= minDim) {
            BitMatrix bitMatrix3 = this.image;
            if (!horizontal) {
                if (bitMatrix3.get(fixedDimension, start)) {
                    start--;
                } else {
                    int whiteRunStart = start;
                    while (true) {
                        start--;
                        if (start >= minDim) {
                            break;
                            break;
                        }
                        bitMatrix2 = this.image;
                        if (horizontal) {
                            if (bitMatrix2.get(start, fixedDimension)) {
                                break;
                                break;
                            }
                        } else if (bitMatrix2.get(fixedDimension, start)) {
                            break;
                            break;
                        }
                    }
                    int whiteRunSize = whiteRunStart - start;
                    if (start >= minDim) {
                    }
                    start = whiteRunStart;
                    break;
                }
            } else if (bitMatrix3.get(start, fixedDimension)) {
                start--;
            } else {
                int whiteRunStart2 = start;
                while (true) {
                    start--;
                    if (start >= minDim) {
                        break;
                    }
                    bitMatrix2 = this.image;
                    if (horizontal) {
                        if (bitMatrix2.get(start, fixedDimension)) {
                            break;
                        }
                    } else if (bitMatrix2.get(fixedDimension, start)) {
                        break;
                    }
                }
                int whiteRunSize2 = whiteRunStart2 - start;
                if (start >= minDim || whiteRunSize2 > maxWhiteRun) {
                    start = whiteRunStart2;
                    break;
                }
            }
        }
        int start2 = start + 1;
        int end = center;
        while (end < maxDim) {
            BitMatrix bitMatrix4 = this.image;
            if (!horizontal) {
                if (bitMatrix4.get(fixedDimension, end)) {
                    end++;
                } else {
                    int whiteRunStart3 = end;
                    while (true) {
                        end++;
                        if (end < maxDim) {
                            break;
                            break;
                        }
                        bitMatrix = this.image;
                        if (horizontal) {
                            if (bitMatrix.get(end, fixedDimension)) {
                                break;
                                break;
                            }
                        } else if (bitMatrix.get(fixedDimension, end)) {
                            break;
                            break;
                        }
                    }
                    int whiteRunSize3 = end - whiteRunStart3;
                    if (end < maxDim) {
                    }
                    end = whiteRunStart3;
                    break;
                }
            } else if (bitMatrix4.get(end, fixedDimension)) {
                end++;
            } else {
                int whiteRunStart4 = end;
                while (true) {
                    end++;
                    if (end < maxDim) {
                        break;
                    }
                    bitMatrix = this.image;
                    if (horizontal) {
                        if (bitMatrix.get(end, fixedDimension)) {
                            break;
                        }
                    } else if (bitMatrix.get(fixedDimension, end)) {
                        break;
                    }
                }
                int whiteRunSize4 = end - whiteRunStart4;
                if (end < maxDim || whiteRunSize4 > maxWhiteRun) {
                    end = whiteRunStart4;
                    break;
                }
            }
        }
        int end2 = end - 1;
        if (end2 > start2) {
            return new int[]{start2, end2};
        }
        return null;
    }
}
