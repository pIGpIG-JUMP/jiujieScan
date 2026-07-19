package jxl.read.biff;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import jxl.Cell;
import jxl.CellFeatures;
import jxl.CellReferenceHelper;
import jxl.CellType;
import jxl.HeaderFooter;
import jxl.Range;
import jxl.SheetSettings;
import jxl.WorkbookSettings;
import jxl.biff.AutoFilter;
import jxl.biff.AutoFilterInfoRecord;
import jxl.biff.AutoFilterRecord;
import jxl.biff.ConditionalFormat;
import jxl.biff.ConditionalFormatRangeRecord;
import jxl.biff.ConditionalFormatRecord;
import jxl.biff.ContinueRecord;
import jxl.biff.DataValidation;
import jxl.biff.DataValidityListRecord;
import jxl.biff.DataValiditySettingsRecord;
import jxl.biff.FilterModeRecord;
import jxl.biff.FormattingRecords;
import jxl.biff.Type;
import jxl.biff.WorkspaceInformationRecord;
import jxl.biff.drawing.Button;
import jxl.biff.drawing.Chart;
import jxl.biff.drawing.CheckBox;
import jxl.biff.drawing.ComboBox;
import jxl.biff.drawing.Comment;
import jxl.biff.drawing.Drawing;
import jxl.biff.drawing.Drawing2;
import jxl.biff.drawing.DrawingData;
import jxl.biff.drawing.DrawingDataException;
import jxl.biff.drawing.MsoDrawingRecord;
import jxl.biff.drawing.NoteRecord;
import jxl.biff.drawing.ObjRecord;
import jxl.biff.drawing.TextObjectRecord;
import jxl.biff.formula.FormulaException;
import jxl.common.Assert;
import jxl.common.Logger;
import jxl.format.PageOrder;
import jxl.format.PageOrientation;
import jxl.format.PaperSize;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
final class SheetReader {
    private static Logger logger = Logger.getLogger(SheetReader.class);
    private AutoFilter autoFilter;
    private ButtonPropertySetRecord buttonPropertySet;
    private Cell[][] cells;
    private int[] columnBreaks;
    private DataValidation dataValidation;
    private DrawingData drawingData;
    private File excelFile;
    private FormattingRecords formattingRecords;
    private int maxColumnOutlineLevel;
    private int maxRowOutlineLevel;
    private Range[] mergedCells;
    private boolean nineteenFour;
    private int numCols;
    private int numRows;
    private PLSRecord plsRecord;
    private int[] rowBreaks;
    private SheetSettings settings;
    private SSTRecord sharedStrings;
    private SheetImpl sheet;
    private BOFRecord sheetBof;
    private int startPosition;
    private WorkbookParser workbook;
    private BOFRecord workbookBof;
    private WorkbookSettings workbookSettings;
    private WorkspaceInformationRecord workspaceOptions;
    private ArrayList columnInfosArray = new ArrayList();
    private ArrayList sharedFormulas = new ArrayList();
    private ArrayList hyperlinks = new ArrayList();
    private ArrayList conditionalFormats = new ArrayList();
    private ArrayList rowProperties = new ArrayList(10);
    private ArrayList charts = new ArrayList();
    private ArrayList drawings = new ArrayList();
    private ArrayList outOfBoundsCells = new ArrayList();

    SheetReader(File f, SSTRecord sst, FormattingRecords fr, BOFRecord sb, BOFRecord wb, boolean nf, WorkbookParser wp, int sp, SheetImpl sh) {
        this.excelFile = f;
        this.sharedStrings = sst;
        this.formattingRecords = fr;
        this.sheetBof = sb;
        this.workbookBof = wb;
        this.nineteenFour = nf;
        this.workbook = wp;
        this.startPosition = sp;
        this.sheet = sh;
        this.settings = new SheetSettings(sh);
        this.workbookSettings = this.workbook.getSettings();
    }

    private void addCell(Cell cell) {
        if (cell.getRow() < this.numRows && cell.getColumn() < this.numCols) {
            if (this.cells[cell.getRow()][cell.getColumn()] != null) {
                StringBuffer sb = new StringBuffer();
                CellReferenceHelper.getCellReference(cell.getColumn(), cell.getRow(), sb);
                logger.warn("Cell " + sb.toString() + " already contains data");
            }
            this.cells[cell.getRow()][cell.getColumn()] = cell;
            return;
        }
        this.outOfBoundsCells.add(cell);
    }

    final void read() {
        FilterModeRecord filterMode;
        boolean sharedFormulaAdded;
        AutoFilterInfoRecord autoFilterInfo;
        MsoDrawingRecord msoRecord;
        boolean cont;
        int i;
        int rowOutlineLevel;
        HashMap comments;
        MsoDrawingRecord msoRecord2;
        MsoDrawingRecord msoRecord3;
        ArrayList objectIds;
        MsoDrawingRecord msoRecord4;
        VerticalPageBreaksRecord dr;
        HorizontalPageBreaksRecord dr2;
        FooterRecord fr;
        HeaderRecord hr;
        Cell lr;
        Window2Record window2Record;
        DimensionRecord dr3;
        this.excelFile.setPos(this.startPosition);
        HashMap comments2 = new HashMap();
        ArrayList objectIds2 = new ArrayList();
        Window2Record window2Record2 = null;
        ContinueRecord continueRecord = null;
        boolean sharedFormulaAdded2 = false;
        boolean cont2 = true;
        MsoDrawingRecord msoRecord5 = null;
        boolean firstMsoRecord = true;
        AutoFilterInfoRecord autoFilterInfo2 = null;
        BaseSharedFormulaRecord sharedFormula = null;
        ObjRecord objRecord = null;
        FilterModeRecord filterMode2 = null;
        ConditionalFormat condFormat = null;
        while (cont2) {
            Record r = this.excelFile.next();
            Type type = r.getType();
            if (type == Type.UNKNOWN && r.getCode() == 0) {
                logger.warn("Biff code zero found");
                if (r.getLength() == 10) {
                    logger.warn("Biff code zero found - trying a dimension record.");
                    r.setType(Type.DIMENSION);
                } else {
                    logger.warn("Biff code zero found - Ignoring.");
                }
            }
            if (type == Type.DIMENSION) {
                if (this.workbookBof.isBiff8()) {
                    dr3 = new DimensionRecord(r);
                } else {
                    dr3 = new DimensionRecord(r, DimensionRecord.biff7);
                }
                this.numRows = dr3.getNumberOfRows();
                int numberOfColumns = dr3.getNumberOfColumns();
                this.numCols = numberOfColumns;
                this.cells = (Cell[][]) Array.newInstance((Class<?>) Cell.class, this.numRows, numberOfColumns);
                autoFilterInfo2 = autoFilterInfo2;
                objRecord = objRecord;
                sharedFormulaAdded2 = sharedFormulaAdded2;
                cont2 = cont2;
                msoRecord5 = msoRecord5;
                comments2 = comments2;
                objectIds2 = objectIds2;
                r = r;
                filterMode = filterMode2;
                condFormat = condFormat;
            } else if (type == Type.LABELSST) {
                Cell label = new LabelSSTRecord(r, this.sharedStrings, this.formattingRecords, this.sheet);
                addCell(label);
                autoFilterInfo2 = autoFilterInfo2;
                objRecord = objRecord;
                sharedFormulaAdded2 = sharedFormulaAdded2;
                cont2 = cont2;
                msoRecord5 = msoRecord5;
                comments2 = comments2;
                objectIds2 = objectIds2;
                filterMode = filterMode2;
                r = r;
                condFormat = condFormat;
            } else {
                filterMode = filterMode2;
                if (type == Type.f269RK || type == Type.RK2) {
                    RKRecord rkr = new RKRecord(r, this.formattingRecords, this.sheet);
                    if (this.formattingRecords.isDate(rkr.getXFIndex())) {
                        Cell dc = new DateRecord(rkr, rkr.getXFIndex(), this.formattingRecords, this.nineteenFour, this.sheet);
                        addCell(dc);
                    } else {
                        addCell(rkr);
                    }
                } else if (type == Type.HLINK) {
                    HyperlinkRecord hr2 = new HyperlinkRecord(r, this.sheet, this.workbookSettings);
                    this.hyperlinks.add(hr2);
                    autoFilterInfo2 = autoFilterInfo2;
                    objRecord = objRecord;
                    sharedFormulaAdded2 = sharedFormulaAdded2;
                    cont2 = cont2;
                    msoRecord5 = msoRecord5;
                    comments2 = comments2;
                    objectIds2 = objectIds2;
                    filterMode = filterMode;
                    r = r;
                    condFormat = condFormat;
                } else if (type == Type.MERGEDCELLS) {
                    MergedCellsRecord mc = new MergedCellsRecord(r, this.sheet);
                    Range[] rangeArr = this.mergedCells;
                    if (rangeArr == null) {
                        this.mergedCells = mc.getRanges();
                    } else {
                        Range[] newMergedCells = new Range[rangeArr.length + mc.getRanges().length];
                        Range[] rangeArr2 = this.mergedCells;
                        System.arraycopy(rangeArr2, 0, newMergedCells, 0, rangeArr2.length);
                        System.arraycopy(mc.getRanges(), 0, newMergedCells, this.mergedCells.length, mc.getRanges().length);
                        this.mergedCells = newMergedCells;
                    }
                    sharedFormulaAdded2 = sharedFormulaAdded2;
                    cont2 = cont2;
                    msoRecord5 = msoRecord5;
                    comments2 = comments2;
                    objectIds2 = objectIds2;
                    objRecord = objRecord;
                    filterMode = filterMode;
                    autoFilterInfo2 = autoFilterInfo2;
                    r = r;
                    condFormat = condFormat;
                } else {
                    AutoFilterInfoRecord autoFilterInfo3 = autoFilterInfo2;
                    objRecord = objRecord;
                    if (type == Type.MULRK) {
                        MulRKRecord mulrk = new MulRKRecord(r);
                        int num = mulrk.getNumberOfColumns();
                        int i2 = 0;
                        while (i2 < num) {
                            int ixf = mulrk.getXFIndex(i2);
                            MulRKRecord mulrk2 = mulrk;
                            NumberValue nv = new NumberValue(mulrk.getRow(), mulrk.getFirstColumn() + i2, RKHelper.getDouble(mulrk.getRKNumber(i2)), ixf, this.formattingRecords, this.sheet);
                            if (!this.formattingRecords.isDate(ixf)) {
                                nv.setNumberFormat(this.formattingRecords.getNumberFormat(ixf));
                                addCell(nv);
                            } else {
                                Cell dc2 = new DateRecord(nv, ixf, this.formattingRecords, this.nineteenFour, this.sheet);
                                addCell(dc2);
                            }
                            i2++;
                            mulrk = mulrk2;
                            num = num;
                            condFormat = condFormat;
                        }
                        sharedFormulaAdded2 = sharedFormulaAdded2;
                        cont2 = cont2;
                        msoRecord5 = msoRecord5;
                        comments2 = comments2;
                        objectIds2 = objectIds2;
                        filterMode = filterMode;
                        autoFilterInfo2 = autoFilterInfo3;
                        condFormat = condFormat;
                        r = r;
                        objRecord = objRecord;
                    } else {
                        condFormat = condFormat;
                        if (type == Type.NUMBER) {
                            NumberRecord nr = new NumberRecord(r, this.formattingRecords, this.sheet);
                            if (this.formattingRecords.isDate(nr.getXFIndex())) {
                                Cell dc3 = new DateRecord(nr, nr.getXFIndex(), this.formattingRecords, this.nineteenFour, this.sheet);
                                addCell(dc3);
                            } else {
                                addCell(nr);
                            }
                            sharedFormulaAdded2 = sharedFormulaAdded2;
                            cont2 = cont2;
                            msoRecord5 = msoRecord5;
                            comments2 = comments2;
                            objectIds2 = objectIds2;
                            filterMode = filterMode;
                            autoFilterInfo2 = autoFilterInfo3;
                            condFormat = condFormat;
                            r = r;
                            objRecord = objRecord;
                        } else if (type == Type.BOOLERR) {
                            BooleanRecord br = new BooleanRecord(r, this.formattingRecords, this.sheet);
                            if (br.isError()) {
                                Cell er = new ErrorRecord(br.getRecord(), this.formattingRecords, this.sheet);
                                addCell(er);
                            } else {
                                addCell(br);
                            }
                            sharedFormulaAdded2 = sharedFormulaAdded2;
                            cont2 = cont2;
                            msoRecord5 = msoRecord5;
                            comments2 = comments2;
                            objectIds2 = objectIds2;
                            filterMode = filterMode;
                            autoFilterInfo2 = autoFilterInfo3;
                            condFormat = condFormat;
                            r = r;
                            objRecord = objRecord;
                        } else if (type == Type.PRINTGRIDLINES) {
                            PrintGridLinesRecord printGridLinesRecord = new PrintGridLinesRecord(r);
                            this.settings.setPrintGridLines(printGridLinesRecord.getPrintGridLines());
                            comments2 = comments2;
                            objectIds2 = objectIds2;
                            objRecord = objRecord;
                            filterMode2 = filterMode;
                            autoFilterInfo2 = autoFilterInfo3;
                            condFormat = condFormat;
                            r = r;
                        } else if (type == Type.PRINTHEADERS) {
                            PrintHeadersRecord printHeadersRecord = new PrintHeadersRecord(r);
                            this.settings.setPrintHeaders(printHeadersRecord.getPrintHeaders());
                            comments2 = comments2;
                            objectIds2 = objectIds2;
                            objRecord = objRecord;
                            filterMode2 = filterMode;
                            autoFilterInfo2 = autoFilterInfo3;
                            condFormat = condFormat;
                            r = r;
                        } else if (type == Type.WINDOW2) {
                            if (this.workbookBof.isBiff8()) {
                                window2Record = new Window2Record(r);
                            } else {
                                window2Record = new Window2Record(r, Window2Record.biff7);
                            }
                            this.settings.setShowGridLines(window2Record.getShowGridLines());
                            this.settings.setDisplayZeroValues(window2Record.getDisplayZeroValues());
                            this.settings.setSelected(true);
                            this.settings.setPageBreakPreviewMode(window2Record.isPageBreakPreview());
                            window2Record2 = window2Record;
                            comments2 = comments2;
                            objectIds2 = objectIds2;
                            objRecord = objRecord;
                            filterMode2 = filterMode;
                            autoFilterInfo2 = autoFilterInfo3;
                            condFormat = condFormat;
                            r = r;
                        } else if (type == Type.PANE) {
                            PaneRecord pr = new PaneRecord(r);
                            if (window2Record2 != null && window2Record2.getFrozen()) {
                                this.settings.setVerticalFreeze(pr.getRowsVisible());
                                this.settings.setHorizontalFreeze(pr.getColumnsVisible());
                            }
                            sharedFormulaAdded2 = sharedFormulaAdded2;
                            cont2 = cont2;
                            msoRecord5 = msoRecord5;
                            comments2 = comments2;
                            objectIds2 = objectIds2;
                            filterMode = filterMode;
                            autoFilterInfo2 = autoFilterInfo3;
                            condFormat = condFormat;
                            r = r;
                            objRecord = objRecord;
                        } else if (type == Type.CONTINUE) {
                            continueRecord = new ContinueRecord(r);
                            comments2 = comments2;
                            objectIds2 = objectIds2;
                            objRecord = objRecord;
                            filterMode2 = filterMode;
                            autoFilterInfo2 = autoFilterInfo3;
                            condFormat = condFormat;
                            r = r;
                        } else if (type == Type.NOTE) {
                            if (this.workbookSettings.getDrawingsDisabled()) {
                                sharedFormulaAdded2 = sharedFormulaAdded2;
                                cont2 = cont2;
                                MsoDrawingRecord msoRecord6 = msoRecord5;
                                comments2 = comments2;
                                objectIds2 = objectIds2;
                                filterMode = filterMode;
                                condFormat = condFormat;
                                r = r;
                                objRecord = objRecord;
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord6;
                            } else {
                                NoteRecord nr2 = new NoteRecord(r);
                                Comment comment = (Comment) comments2.remove(new Integer(nr2.getObjectId()));
                                if (comment == null) {
                                    logger.warn(" cannot find comment for note id " + nr2.getObjectId() + "...ignoring");
                                    r = r;
                                } else {
                                    comment.setNote(nr2);
                                    this.drawings.add(comment);
                                    r = r;
                                    addCellComment(comment.getColumn(), comment.getRow(), comment.getText(), comment.getWidth(), comment.getHeight());
                                }
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord5;
                            }
                        } else {
                            sharedFormulaAdded2 = sharedFormulaAdded2;
                            cont2 = cont2;
                            MsoDrawingRecord msoRecord7 = msoRecord5;
                            comments2 = comments2;
                            objectIds2 = objectIds2;
                            filterMode = filterMode;
                            condFormat = condFormat;
                            r = r;
                            objRecord = objRecord;
                            if (type == Type.ARRAY) {
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.PROTECT) {
                                ProtectRecord pr2 = new ProtectRecord(r);
                                this.settings.setProtected(pr2.isProtected());
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.SHAREDFORMULA) {
                                if (sharedFormula == null) {
                                    logger.warn("Shared template formula is null - trying most recent formula template");
                                    ArrayList arrayList = this.sharedFormulas;
                                    SharedFormulaRecord lastSharedFormula = (SharedFormulaRecord) arrayList.get(arrayList.size() - 1);
                                    if (lastSharedFormula != null) {
                                        sharedFormula = lastSharedFormula.getTemplateFormula();
                                    }
                                }
                                WorkbookParser workbookParser = this.workbook;
                                SharedFormulaRecord sfr = new SharedFormulaRecord(r, sharedFormula, workbookParser, workbookParser, this.sheet);
                                this.sharedFormulas.add(sfr);
                                sharedFormula = null;
                                autoFilterInfo2 = autoFilterInfo3;
                                filterMode2 = filterMode;
                                condFormat = condFormat;
                                cont2 = cont2;
                                sharedFormulaAdded2 = sharedFormulaAdded2;
                                objRecord = objRecord;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.FORMULA || type == Type.FORMULA2) {
                                MsoDrawingRecord msoRecord8 = msoRecord7;
                                File file = this.excelFile;
                                FormattingRecords formattingRecords = this.formattingRecords;
                                WorkbookParser workbookParser2 = this.workbook;
                                FormulaRecord fr2 = new FormulaRecord(r, file, formattingRecords, workbookParser2, workbookParser2, this.sheet, this.workbookSettings);
                                if (fr2.isShared()) {
                                    BaseSharedFormulaRecord prevSharedFormula = sharedFormula;
                                    BaseSharedFormulaRecord sharedFormula2 = (BaseSharedFormulaRecord) fr2.getFormula();
                                    sharedFormulaAdded = addToSharedFormulas(sharedFormula2);
                                    if (!sharedFormulaAdded) {
                                        sharedFormula = sharedFormula2;
                                    } else {
                                        sharedFormula = prevSharedFormula;
                                    }
                                    if (!sharedFormulaAdded && prevSharedFormula != null) {
                                        addCell(revertSharedFormula(prevSharedFormula));
                                    }
                                } else {
                                    Cell cell = fr2.getFormula();
                                    try {
                                        if (fr2.getFormula().getType() == CellType.NUMBER_FORMULA) {
                                            NumberFormulaRecord nfr = (NumberFormulaRecord) fr2.getFormula();
                                            if (this.formattingRecords.isDate(nfr.getXFIndex())) {
                                                FormattingRecords formattingRecords2 = this.formattingRecords;
                                                WorkbookParser workbookParser3 = this.workbook;
                                                cell = new DateFormulaRecord(nfr, formattingRecords2, workbookParser3, workbookParser3, this.nineteenFour, this.sheet);
                                            }
                                        }
                                        addCell(cell);
                                    } catch (FormulaException e) {
                                        logger.warn(CellReferenceHelper.getCellReference(cell.getColumn(), cell.getRow()) + StringUtils.SPACE + e.getMessage());
                                    }
                                    sharedFormulaAdded = sharedFormulaAdded2;
                                }
                                filterMode2 = filterMode;
                                condFormat = condFormat;
                                cont2 = cont2;
                                objRecord = objRecord;
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord8;
                                sharedFormulaAdded2 = sharedFormulaAdded;
                            } else if (type == Type.LABEL) {
                                if (this.workbookBof.isBiff8()) {
                                    lr = new LabelRecord(r, this.formattingRecords, this.sheet, this.workbookSettings);
                                } else {
                                    lr = new LabelRecord(r, this.formattingRecords, this.sheet, this.workbookSettings, LabelRecord.biff7);
                                }
                                addCell(lr);
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.RSTRING) {
                                Assert.verify(!this.workbookBof.isBiff8());
                                Cell lr2 = new RStringRecord(r, this.formattingRecords, this.sheet, this.workbookSettings, RStringRecord.biff7);
                                addCell(lr2);
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.NAME) {
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.PASSWORD) {
                                PasswordRecord pr3 = new PasswordRecord(r);
                                this.settings.setPasswordHash(pr3.getPasswordHash());
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.ROW) {
                                RowRecord rr = new RowRecord(r);
                                if (!rr.isDefaultHeight() || !rr.matchesDefaultFontHeight() || rr.isCollapsed() || rr.hasDefaultFormat() || rr.getOutlineLevel() != 0) {
                                    this.rowProperties.add(rr);
                                }
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.BLANK) {
                                if (this.workbookSettings.getIgnoreBlanks()) {
                                    autoFilterInfo2 = autoFilterInfo3;
                                    msoRecord5 = msoRecord7;
                                } else {
                                    Cell bc = new BlankCell(r, this.formattingRecords, this.sheet);
                                    addCell(bc);
                                    autoFilterInfo2 = autoFilterInfo3;
                                    msoRecord5 = msoRecord7;
                                }
                            } else if (type == Type.MULBLANK) {
                                if (this.workbookSettings.getIgnoreBlanks()) {
                                    autoFilterInfo2 = autoFilterInfo3;
                                    msoRecord5 = msoRecord7;
                                } else {
                                    MulBlankRecord mulblank = new MulBlankRecord(r);
                                    int num2 = mulblank.getNumberOfColumns();
                                    for (int i3 = 0; i3 < num2; i3++) {
                                        Cell mbc = new MulBlankCell(mulblank.getRow(), mulblank.getFirstColumn() + i3, mulblank.getXFIndex(i3), this.formattingRecords, this.sheet);
                                        addCell(mbc);
                                    }
                                    autoFilterInfo2 = autoFilterInfo3;
                                    msoRecord5 = msoRecord7;
                                }
                            } else if (type == Type.SCL) {
                                SCLRecord scl = new SCLRecord(r);
                                this.settings.setZoomFactor(scl.getZoomFactor());
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.COLINFO) {
                                ColumnInfoRecord cir = new ColumnInfoRecord(r);
                                this.columnInfosArray.add(cir);
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.HEADER) {
                                if (this.workbookBof.isBiff8()) {
                                    hr = new HeaderRecord(r, this.workbookSettings);
                                } else {
                                    hr = new HeaderRecord(r, this.workbookSettings, HeaderRecord.biff7);
                                }
                                HeaderFooter header = new HeaderFooter(hr.getHeader());
                                this.settings.setHeader(header);
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.FOOTER) {
                                if (this.workbookBof.isBiff8()) {
                                    fr = new FooterRecord(r, this.workbookSettings);
                                } else {
                                    fr = new FooterRecord(r, this.workbookSettings, FooterRecord.biff7);
                                }
                                HeaderFooter footer = new HeaderFooter(fr.getFooter());
                                this.settings.setFooter(footer);
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.SETUP) {
                                SetupRecord sr = new SetupRecord(r);
                                if (sr.getInitialized()) {
                                    if (sr.isPortrait()) {
                                        this.settings.setOrientation(PageOrientation.PORTRAIT);
                                    } else {
                                        this.settings.setOrientation(PageOrientation.LANDSCAPE);
                                    }
                                    if (sr.isRightDown()) {
                                        this.settings.setPageOrder(PageOrder.RIGHT_THEN_DOWN);
                                    } else {
                                        this.settings.setPageOrder(PageOrder.DOWN_THEN_RIGHT);
                                    }
                                    this.settings.setPaperSize(PaperSize.getPaperSize(sr.getPaperSize()));
                                    this.settings.setHeaderMargin(sr.getHeaderMargin());
                                    this.settings.setFooterMargin(sr.getFooterMargin());
                                    this.settings.setScaleFactor(sr.getScaleFactor());
                                    this.settings.setPageStart(sr.getPageStart());
                                    this.settings.setFitWidth(sr.getFitWidth());
                                    this.settings.setFitHeight(sr.getFitHeight());
                                    this.settings.setHorizontalPrintResolution(sr.getHorizontalPrintResolution());
                                    this.settings.setVerticalPrintResolution(sr.getVerticalPrintResolution());
                                    this.settings.setCopies(sr.getCopies());
                                    WorkspaceInformationRecord workspaceInformationRecord = this.workspaceOptions;
                                    if (workspaceInformationRecord != null) {
                                        this.settings.setFitToPages(workspaceInformationRecord.getFitToPages());
                                    }
                                }
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.WSBOOL) {
                                this.workspaceOptions = new WorkspaceInformationRecord(r);
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.DEFCOLWIDTH) {
                                DefaultColumnWidthRecord dcwr = new DefaultColumnWidthRecord(r);
                                this.settings.setDefaultColumnWidth(dcwr.getWidth());
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.DEFAULTROWHEIGHT) {
                                DefaultRowHeightRecord drhr = new DefaultRowHeightRecord(r);
                                if (drhr.getHeight() != 0) {
                                    this.settings.setDefaultRowHeight(drhr.getHeight());
                                }
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.CONDFMT) {
                                ConditionalFormatRangeRecord cfrr = new ConditionalFormatRangeRecord(r);
                                ConditionalFormat condFormat2 = new ConditionalFormat(cfrr);
                                this.conditionalFormats.add(condFormat2);
                                condFormat = condFormat2;
                                autoFilterInfo2 = autoFilterInfo3;
                                filterMode2 = filterMode;
                                cont2 = cont2;
                                sharedFormulaAdded2 = sharedFormulaAdded2;
                                objRecord = objRecord;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.f267CF) {
                                ConditionalFormatRecord cfr = new ConditionalFormatRecord(r);
                                condFormat.addCondition(cfr);
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.FILTERMODE) {
                                filterMode2 = new FilterModeRecord(r);
                                autoFilterInfo2 = autoFilterInfo3;
                                condFormat = condFormat;
                                cont2 = cont2;
                                sharedFormulaAdded2 = sharedFormulaAdded2;
                                objRecord = objRecord;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.AUTOFILTERINFO) {
                                autoFilterInfo2 = new AutoFilterInfoRecord(r);
                                filterMode2 = filterMode;
                                condFormat = condFormat;
                                cont2 = cont2;
                                sharedFormulaAdded2 = sharedFormulaAdded2;
                                objRecord = objRecord;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.AUTOFILTER) {
                                if (this.workbookSettings.getAutoFilterDisabled()) {
                                    autoFilterInfo2 = autoFilterInfo3;
                                    msoRecord5 = msoRecord7;
                                } else {
                                    AutoFilterRecord af = new AutoFilterRecord(r);
                                    if (this.autoFilter == null) {
                                        this.autoFilter = new AutoFilter(filterMode, autoFilterInfo3);
                                        filterMode2 = null;
                                        autoFilterInfo2 = null;
                                    } else {
                                        autoFilterInfo2 = autoFilterInfo3;
                                        filterMode2 = filterMode;
                                    }
                                    this.autoFilter.add(af);
                                    condFormat = condFormat;
                                    cont2 = cont2;
                                    sharedFormulaAdded2 = sharedFormulaAdded2;
                                    objRecord = objRecord;
                                    msoRecord5 = msoRecord7;
                                }
                            } else if (type == Type.LEFTMARGIN) {
                                MarginRecord m = new LeftMarginRecord(r);
                                this.settings.setLeftMargin(m.getMargin());
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.RIGHTMARGIN) {
                                MarginRecord m2 = new RightMarginRecord(r);
                                this.settings.setRightMargin(m2.getMargin());
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.TOPMARGIN) {
                                MarginRecord m3 = new TopMarginRecord(r);
                                this.settings.setTopMargin(m3.getMargin());
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.BOTTOMMARGIN) {
                                MarginRecord m4 = new BottomMarginRecord(r);
                                this.settings.setBottomMargin(m4.getMargin());
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.HORIZONTALPAGEBREAKS) {
                                if (this.workbookBof.isBiff8()) {
                                    dr2 = new HorizontalPageBreaksRecord(r);
                                } else {
                                    dr2 = new HorizontalPageBreaksRecord(r, HorizontalPageBreaksRecord.biff7);
                                }
                                this.rowBreaks = dr2.getRowBreaks();
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.VERTICALPAGEBREAKS) {
                                if (this.workbookBof.isBiff8()) {
                                    dr = new VerticalPageBreaksRecord(r);
                                } else {
                                    dr = new VerticalPageBreaksRecord(r, VerticalPageBreaksRecord.biff7);
                                }
                                this.columnBreaks = dr.getColumnBreaks();
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.PLS) {
                                this.plsRecord = new PLSRecord(r);
                                while (this.excelFile.peek().getType() == Type.CONTINUE) {
                                    r.addContinueRecord(this.excelFile.next());
                                }
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.DVAL) {
                                if (this.workbookSettings.getCellValidationDisabled()) {
                                    autoFilterInfo2 = autoFilterInfo3;
                                    msoRecord5 = msoRecord7;
                                } else {
                                    DataValidityListRecord dvlr = new DataValidityListRecord(r);
                                    if (dvlr.getObjectId() == -1) {
                                        if (msoRecord7 == null || objRecord != null) {
                                            msoRecord3 = msoRecord7;
                                            this.dataValidation = new DataValidation(dvlr);
                                            objectIds = objectIds2;
                                        } else {
                                            if (this.drawingData == null) {
                                                this.drawingData = new DrawingData();
                                            }
                                            Drawing2 d2 = new Drawing2(msoRecord7, this.drawingData, this.workbook.getDrawingGroup());
                                            this.drawings.add(d2);
                                            msoRecord4 = null;
                                            this.dataValidation = new DataValidation(dvlr);
                                            objectIds = objectIds2;
                                        }
                                        objectIds2 = objectIds;
                                        autoFilterInfo2 = autoFilterInfo3;
                                        filterMode2 = filterMode;
                                        condFormat = condFormat;
                                        cont2 = cont2;
                                        sharedFormulaAdded2 = sharedFormulaAdded2;
                                        objRecord = objRecord;
                                        msoRecord5 = msoRecord4;
                                    } else {
                                        msoRecord3 = msoRecord7;
                                        objectIds = objectIds2;
                                        if (objectIds.contains(new Integer(dvlr.getObjectId()))) {
                                            this.dataValidation = new DataValidation(dvlr);
                                        } else {
                                            logger.warn("object id " + dvlr.getObjectId() + " referenced  by data validity list record not found - ignoring");
                                        }
                                    }
                                    msoRecord4 = msoRecord3;
                                    objectIds2 = objectIds;
                                    autoFilterInfo2 = autoFilterInfo3;
                                    filterMode2 = filterMode;
                                    condFormat = condFormat;
                                    cont2 = cont2;
                                    sharedFormulaAdded2 = sharedFormulaAdded2;
                                    objRecord = objRecord;
                                    msoRecord5 = msoRecord4;
                                }
                            } else if (type == Type.HCENTER) {
                                CentreRecord hr3 = new CentreRecord(r);
                                this.settings.setHorizontalCentre(hr3.isCentre());
                                objectIds2 = objectIds2;
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.VCENTER) {
                                CentreRecord vc = new CentreRecord(r);
                                this.settings.setVerticalCentre(vc.isCentre());
                                objectIds2 = objectIds2;
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.f268DV) {
                                if (!this.workbookSettings.getCellValidationDisabled()) {
                                    WorkbookParser workbookParser4 = this.workbook;
                                    DataValiditySettingsRecord dvsr = new DataValiditySettingsRecord(r, workbookParser4, workbookParser4, workbookParser4.getSettings());
                                    DataValidation dataValidation = this.dataValidation;
                                    if (dataValidation != null) {
                                        dataValidation.add(dvsr);
                                        addCellValidation(dvsr.getFirstColumn(), dvsr.getFirstRow(), dvsr.getLastColumn(), dvsr.getLastRow(), dvsr);
                                    } else {
                                        logger.warn("cannot add data validity settings");
                                    }
                                    objectIds2 = objectIds2;
                                    autoFilterInfo2 = autoFilterInfo3;
                                    msoRecord5 = msoRecord7;
                                } else {
                                    objectIds2 = objectIds2;
                                    autoFilterInfo2 = autoFilterInfo3;
                                    msoRecord5 = msoRecord7;
                                }
                            } else if (type == Type.OBJ) {
                                ObjRecord objRecord2 = new ObjRecord(r);
                                if (this.workbookSettings.getDrawingsDisabled()) {
                                    comments = comments2;
                                    msoRecord2 = msoRecord7;
                                } else {
                                    if (msoRecord7 == null && continueRecord != null) {
                                        logger.warn("Cannot find drawing record - using continue record");
                                        msoRecord2 = new MsoDrawingRecord(continueRecord.getRecord());
                                        continueRecord = null;
                                    } else {
                                        msoRecord2 = msoRecord7;
                                    }
                                    comments = comments2;
                                    handleObjectRecord(objRecord2, msoRecord2, comments);
                                    objectIds2.add(new Integer(objRecord2.getObjectId()));
                                }
                                if (objRecord2.getType() != ObjRecord.CHART) {
                                    comments2 = comments;
                                    objectIds2 = objectIds2;
                                    autoFilterInfo2 = autoFilterInfo3;
                                    filterMode2 = filterMode;
                                    condFormat = condFormat;
                                    cont2 = cont2;
                                    sharedFormulaAdded2 = sharedFormulaAdded2;
                                    objRecord = null;
                                    msoRecord5 = null;
                                } else {
                                    comments2 = comments;
                                    objectIds2 = objectIds2;
                                    autoFilterInfo2 = autoFilterInfo3;
                                    filterMode2 = filterMode;
                                    condFormat = condFormat;
                                    cont2 = cont2;
                                    sharedFormulaAdded2 = sharedFormulaAdded2;
                                    objRecord = objRecord2;
                                    msoRecord5 = msoRecord2;
                                }
                            } else if (type == Type.MSODRAWING) {
                                if (this.workbookSettings.getDrawingsDisabled()) {
                                    comments2 = comments2;
                                    objectIds2 = objectIds2;
                                    autoFilterInfo2 = autoFilterInfo3;
                                    msoRecord5 = msoRecord7;
                                } else {
                                    if (msoRecord7 != null) {
                                        this.drawingData.addRawData(msoRecord7.getData());
                                    }
                                    MsoDrawingRecord msoRecord9 = new MsoDrawingRecord(r);
                                    if (!firstMsoRecord) {
                                        comments2 = comments2;
                                        objectIds2 = objectIds2;
                                        autoFilterInfo2 = autoFilterInfo3;
                                        filterMode2 = filterMode;
                                        condFormat = condFormat;
                                        cont2 = cont2;
                                        sharedFormulaAdded2 = sharedFormulaAdded2;
                                        objRecord = objRecord;
                                        msoRecord5 = msoRecord9;
                                    } else {
                                        msoRecord9.setFirst();
                                        firstMsoRecord = false;
                                        comments2 = comments2;
                                        objectIds2 = objectIds2;
                                        autoFilterInfo2 = autoFilterInfo3;
                                        filterMode2 = filterMode;
                                        condFormat = condFormat;
                                        cont2 = cont2;
                                        sharedFormulaAdded2 = sharedFormulaAdded2;
                                        objRecord = objRecord;
                                        msoRecord5 = msoRecord9;
                                    }
                                }
                            } else if (type == Type.BUTTONPROPERTYSET) {
                                this.buttonPropertySet = new ButtonPropertySetRecord(r);
                                comments2 = comments2;
                                objectIds2 = objectIds2;
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.CALCMODE) {
                                CalcModeRecord cmr = new CalcModeRecord(r);
                                this.settings.setAutomaticFormulaCalculation(cmr.isAutomatic());
                                comments2 = comments2;
                                objectIds2 = objectIds2;
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.SAVERECALC) {
                                SaveRecalcRecord cmr2 = new SaveRecalcRecord(r);
                                this.settings.setRecalculateFormulasBeforeSave(cmr2.getRecalculateOnSave());
                                comments2 = comments2;
                                objectIds2 = objectIds2;
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.GUTS) {
                                GuttersRecord gr = new GuttersRecord(r);
                                if (gr.getRowOutlineLevel() > 0) {
                                    i = 1;
                                    rowOutlineLevel = gr.getRowOutlineLevel() - 1;
                                } else {
                                    i = 1;
                                    rowOutlineLevel = 0;
                                }
                                this.maxRowOutlineLevel = rowOutlineLevel;
                                this.maxColumnOutlineLevel = gr.getColumnOutlineLevel() > 0 ? gr.getRowOutlineLevel() - i : 0;
                                comments2 = comments2;
                                objectIds2 = objectIds2;
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                            } else if (type == Type.BOF) {
                                BOFRecord br2 = new BOFRecord(r);
                                Assert.verify(!br2.isWorksheet());
                                int startpos = (this.excelFile.getPos() - r.getLength()) - 4;
                                Record r2 = this.excelFile.next();
                                while (r2.getCode() != Type.EOF.value) {
                                    r2 = this.excelFile.next();
                                }
                                if (!br2.isChart()) {
                                    comments2 = comments2;
                                    objectIds2 = objectIds2;
                                    autoFilterInfo = autoFilterInfo3;
                                    msoRecord = msoRecord7;
                                    objRecord = objRecord;
                                } else {
                                    if (!this.workbook.getWorkbookBof().isBiff8()) {
                                        logger.warn("only biff8 charts are supported");
                                        comments2 = comments2;
                                        objectIds2 = objectIds2;
                                        autoFilterInfo = autoFilterInfo3;
                                    } else {
                                        if (this.drawingData == null) {
                                            this.drawingData = new DrawingData();
                                        }
                                        if (this.workbookSettings.getDrawingsDisabled()) {
                                            comments2 = comments2;
                                            objectIds2 = objectIds2;
                                            autoFilterInfo = autoFilterInfo3;
                                        } else {
                                            autoFilterInfo = autoFilterInfo3;
                                            Chart chart = new Chart(msoRecord7, objRecord, this.drawingData, startpos, this.excelFile.getPos(), this.excelFile, this.workbookSettings);
                                            this.charts.add(chart);
                                            if (this.workbook.getDrawingGroup() != null) {
                                                comments2 = comments2;
                                                objectIds2 = objectIds2;
                                                this.workbook.getDrawingGroup().add(chart);
                                            }
                                        }
                                    }
                                    comments2 = comments2;
                                    objectIds2 = objectIds2;
                                    msoRecord = null;
                                    objRecord = null;
                                }
                                if (!this.sheetBof.isChart()) {
                                    cont = cont2;
                                } else {
                                    cont = false;
                                }
                                filterMode2 = filterMode;
                                condFormat = condFormat;
                                sharedFormulaAdded2 = sharedFormulaAdded2;
                                autoFilterInfo2 = autoFilterInfo;
                                msoRecord5 = msoRecord;
                                cont2 = cont;
                            } else {
                                autoFilterInfo2 = autoFilterInfo3;
                                msoRecord5 = msoRecord7;
                                if (type == Type.EOF) {
                                    comments2 = comments2;
                                    objectIds2 = objectIds2;
                                    filterMode2 = filterMode;
                                    condFormat = condFormat;
                                    objRecord = objRecord;
                                    autoFilterInfo2 = autoFilterInfo2;
                                    cont2 = false;
                                    msoRecord5 = msoRecord5;
                                    sharedFormulaAdded2 = sharedFormulaAdded2;
                                }
                            }
                        }
                    }
                }
                comments2 = comments2;
                objectIds2 = objectIds2;
            }
            comments2 = comments2;
            objectIds2 = objectIds2;
            filterMode2 = filterMode;
            condFormat = condFormat;
            cont2 = cont2;
            objRecord = objRecord;
            autoFilterInfo2 = autoFilterInfo2;
            msoRecord5 = msoRecord5;
            sharedFormulaAdded2 = sharedFormulaAdded2;
            comments2 = comments2;
            objectIds2 = objectIds2;
        }
        ObjRecord objRecord3 = objRecord;
        boolean sharedFormulaAdded3 = sharedFormulaAdded2;
        MsoDrawingRecord msoRecord10 = msoRecord5;
        HashMap comments3 = comments2;
        this.excelFile.restorePos();
        if (this.outOfBoundsCells.size() > 0) {
            handleOutOfBoundsCells();
        }
        for (SharedFormulaRecord sfr2 : this.sharedFormulas) {
            Cell[] sfnr = sfr2.getFormulas(this.formattingRecords, this.nineteenFour);
            for (Cell cell2 : sfnr) {
                addCell(cell2);
            }
        }
        if (!sharedFormulaAdded3 && sharedFormula != null) {
            addCell(revertSharedFormula(sharedFormula));
        }
        if (msoRecord10 != null && this.workbook.getDrawingGroup() != null) {
            this.workbook.getDrawingGroup().setDrawingsOmitted(msoRecord10, objRecord3);
        }
        if (!comments3.isEmpty()) {
            logger.warn("Not all comments have a corresponding Note record");
        }
    }

    private boolean addToSharedFormulas(BaseSharedFormulaRecord fr) {
        boolean added = false;
        int size = this.sharedFormulas.size();
        for (int i = 0; i < size && !added; i++) {
            SharedFormulaRecord sfr = (SharedFormulaRecord) this.sharedFormulas.get(i);
            added = sfr.add(fr);
        }
        return added;
    }

    private Cell revertSharedFormula(BaseSharedFormulaRecord f) {
        int pos = this.excelFile.getPos();
        this.excelFile.setPos(f.getFilePos());
        Record record = f.getRecord();
        File file = this.excelFile;
        FormattingRecords formattingRecords = this.formattingRecords;
        WorkbookParser workbookParser = this.workbook;
        FormulaRecord fr = new FormulaRecord(record, file, formattingRecords, workbookParser, workbookParser, FormulaRecord.ignoreSharedFormula, this.sheet, this.workbookSettings);
        try {
            Cell cell = fr.getFormula();
            if (fr.getFormula().getType() == CellType.NUMBER_FORMULA) {
                NumberFormulaRecord nfr = (NumberFormulaRecord) fr.getFormula();
                if (this.formattingRecords.isDate(fr.getXFIndex())) {
                    FormattingRecords formattingRecords2 = this.formattingRecords;
                    WorkbookParser workbookParser2 = this.workbook;
                    cell = new DateFormulaRecord(nfr, formattingRecords2, workbookParser2, workbookParser2, this.nineteenFour, this.sheet);
                }
            }
            this.excelFile.setPos(pos);
            return cell;
        } catch (FormulaException e) {
            logger.warn(CellReferenceHelper.getCellReference(fr.getColumn(), fr.getRow()) + StringUtils.SPACE + e.getMessage());
            return null;
        }
    }

    final int getNumRows() {
        return this.numRows;
    }

    final int getNumCols() {
        return this.numCols;
    }

    final Cell[][] getCells() {
        return this.cells;
    }

    final ArrayList getRowProperties() {
        return this.rowProperties;
    }

    final ArrayList getColumnInfosArray() {
        return this.columnInfosArray;
    }

    final ArrayList getHyperlinks() {
        return this.hyperlinks;
    }

    final ArrayList getConditionalFormats() {
        return this.conditionalFormats;
    }

    final AutoFilter getAutoFilter() {
        return this.autoFilter;
    }

    final ArrayList getCharts() {
        return this.charts;
    }

    final ArrayList getDrawings() {
        return this.drawings;
    }

    final DataValidation getDataValidation() {
        return this.dataValidation;
    }

    final Range[] getMergedCells() {
        return this.mergedCells;
    }

    final SheetSettings getSettings() {
        return this.settings;
    }

    final int[] getRowBreaks() {
        return this.rowBreaks;
    }

    final int[] getColumnBreaks() {
        return this.columnBreaks;
    }

    final WorkspaceInformationRecord getWorkspaceOptions() {
        return this.workspaceOptions;
    }

    final PLSRecord getPLS() {
        return this.plsRecord;
    }

    final ButtonPropertySetRecord getButtonPropertySet() {
        return this.buttonPropertySet;
    }

    private void addCellComment(int col, int row, String text, double width, double height) {
        Cell c = this.cells[row][col];
        if (c == null) {
            logger.warn("Cell at " + CellReferenceHelper.getCellReference(col, row) + " not present - adding a blank");
            MulBlankCell mbc = new MulBlankCell(row, col, 0, this.formattingRecords, this.sheet);
            CellFeatures cf = new CellFeatures();
            cf.setReadComment(text, width, height);
            mbc.setCellFeatures(cf);
            addCell(mbc);
            return;
        }
        if (c instanceof CellFeaturesAccessor) {
            CellFeaturesAccessor cv = (CellFeaturesAccessor) c;
            CellFeatures cf2 = cv.getCellFeatures();
            if (cf2 == null) {
                cf2 = new CellFeatures();
                cv.setCellFeatures(cf2);
            }
            cf2.setReadComment(text, width, height);
            return;
        }
        logger.warn("Not able to add comment to cell type " + c.getClass().getName() + " at " + CellReferenceHelper.getCellReference(col, row));
    }

    private void addCellValidation(int col1, int row1, int col2, int row2, DataValiditySettingsRecord dvsr) {
        Cell c;
        for (int row = row1; row <= row2; row++) {
            for (int col = col1; col <= col2; col++) {
                Cell[][] cellArr = this.cells;
                if (cellArr.length > row && cellArr[row].length > col) {
                    Cell c2 = cellArr[row][col];
                    c = c2;
                } else {
                    c = null;
                }
                if (c == null) {
                    MulBlankCell mbc = new MulBlankCell(row, col, 0, this.formattingRecords, this.sheet);
                    CellFeatures cf = new CellFeatures();
                    cf.setValidationSettings(dvsr);
                    mbc.setCellFeatures(cf);
                    addCell(mbc);
                } else if (c instanceof CellFeaturesAccessor) {
                    CellFeaturesAccessor cv = (CellFeaturesAccessor) c;
                    CellFeatures cf2 = cv.getCellFeatures();
                    if (cf2 == null) {
                        cf2 = new CellFeatures();
                        cv.setCellFeatures(cf2);
                    }
                    cf2.setValidationSettings(dvsr);
                } else {
                    logger.warn("Not able to add comment to cell type " + c.getClass().getName() + " at " + CellReferenceHelper.getCellReference(col, row));
                }
            }
        }
    }

    private void handleObjectRecord(ObjRecord objRecord, MsoDrawingRecord msoRecord, HashMap comments) {
        if (msoRecord == null) {
            logger.warn("Object record is not associated with a drawing  record - ignoring");
            return;
        }
        try {
            if (objRecord.getType() == ObjRecord.PICTURE) {
                if (this.drawingData == null) {
                    this.drawingData = new DrawingData();
                }
                Drawing drawing = new Drawing(msoRecord, objRecord, this.drawingData, this.workbook.getDrawingGroup(), this.sheet);
                this.drawings.add(drawing);
                return;
            }
            if (objRecord.getType() == ObjRecord.EXCELNOTE) {
                if (this.drawingData == null) {
                    this.drawingData = new DrawingData();
                }
                Comment comment = new Comment(msoRecord, objRecord, this.drawingData, this.workbook.getDrawingGroup(), this.workbookSettings);
                Record r2 = this.excelFile.next();
                if (r2.getType() == Type.MSODRAWING || r2.getType() == Type.CONTINUE) {
                    MsoDrawingRecord mso = new MsoDrawingRecord(r2);
                    comment.addMso(mso);
                    r2 = this.excelFile.next();
                }
                Assert.verify(r2.getType() == Type.TXO);
                comment.setTextObject(new TextObjectRecord(r2));
                Record r3 = this.excelFile.next();
                Assert.verify(r3.getType() == Type.CONTINUE);
                ContinueRecord text = new ContinueRecord(r3);
                comment.setText(text);
                Record r4 = this.excelFile.next();
                if (r4.getType() == Type.CONTINUE) {
                    ContinueRecord formatting = new ContinueRecord(r4);
                    comment.setFormatting(formatting);
                }
                comments.put(new Integer(comment.getObjectId()), comment);
                return;
            }
            if (objRecord.getType() == ObjRecord.COMBOBOX) {
                if (this.drawingData == null) {
                    this.drawingData = new DrawingData();
                }
                ComboBox comboBox = new ComboBox(msoRecord, objRecord, this.drawingData, this.workbook.getDrawingGroup(), this.workbookSettings);
                this.drawings.add(comboBox);
                return;
            }
            if (objRecord.getType() == ObjRecord.CHECKBOX) {
                if (this.drawingData == null) {
                    this.drawingData = new DrawingData();
                }
                CheckBox checkBox = new CheckBox(msoRecord, objRecord, this.drawingData, this.workbook.getDrawingGroup(), this.workbookSettings);
                Record r5 = this.excelFile.next();
                Assert.verify(r5.getType() == Type.MSODRAWING || r5.getType() == Type.CONTINUE);
                if (r5.getType() == Type.MSODRAWING || r5.getType() == Type.CONTINUE) {
                    MsoDrawingRecord mso2 = new MsoDrawingRecord(r5);
                    checkBox.addMso(mso2);
                    r5 = this.excelFile.next();
                }
                Assert.verify(r5.getType() == Type.TXO);
                TextObjectRecord txo = new TextObjectRecord(r5);
                checkBox.setTextObject(txo);
                if (txo.getTextLength() == 0) {
                    return;
                }
                Record r6 = this.excelFile.next();
                Assert.verify(r6.getType() == Type.CONTINUE);
                ContinueRecord text2 = new ContinueRecord(r6);
                checkBox.setText(text2);
                Record r7 = this.excelFile.next();
                if (r7.getType() == Type.CONTINUE) {
                    ContinueRecord formatting2 = new ContinueRecord(r7);
                    checkBox.setFormatting(formatting2);
                }
                this.drawings.add(checkBox);
                return;
            }
            if (objRecord.getType() == ObjRecord.BUTTON) {
                if (this.drawingData == null) {
                    this.drawingData = new DrawingData();
                }
                Button button = new Button(msoRecord, objRecord, this.drawingData, this.workbook.getDrawingGroup(), this.workbookSettings);
                Record r8 = this.excelFile.next();
                Assert.verify(r8.getType() == Type.MSODRAWING || r8.getType() == Type.CONTINUE);
                if (r8.getType() == Type.MSODRAWING || r8.getType() == Type.CONTINUE) {
                    MsoDrawingRecord mso3 = new MsoDrawingRecord(r8);
                    button.addMso(mso3);
                    r8 = this.excelFile.next();
                }
                Assert.verify(r8.getType() == Type.TXO);
                button.setTextObject(new TextObjectRecord(r8));
                Record r9 = this.excelFile.next();
                Assert.verify(r9.getType() == Type.CONTINUE);
                ContinueRecord text3 = new ContinueRecord(r9);
                button.setText(text3);
                Record r10 = this.excelFile.next();
                if (r10.getType() == Type.CONTINUE) {
                    ContinueRecord formatting3 = new ContinueRecord(r10);
                    button.setFormatting(formatting3);
                }
                this.drawings.add(button);
                return;
            }
            if (objRecord.getType() == ObjRecord.TEXT) {
                logger.warn(objRecord.getType() + " Object on sheet \"" + this.sheet.getName() + "\" not supported - omitting");
                if (this.drawingData == null) {
                    this.drawingData = new DrawingData();
                }
                this.drawingData.addData(msoRecord.getData());
                Record r11 = this.excelFile.next();
                Assert.verify(r11.getType() == Type.MSODRAWING || r11.getType() == Type.CONTINUE);
                if (r11.getType() == Type.MSODRAWING || r11.getType() == Type.CONTINUE) {
                    MsoDrawingRecord mso4 = new MsoDrawingRecord(r11);
                    this.drawingData.addRawData(mso4.getData());
                    r11 = this.excelFile.next();
                }
                Assert.verify(r11.getType() == Type.TXO);
                if (this.workbook.getDrawingGroup() != null) {
                    this.workbook.getDrawingGroup().setDrawingsOmitted(msoRecord, objRecord);
                    return;
                }
                return;
            }
            if (objRecord.getType() != ObjRecord.CHART) {
                logger.warn(objRecord.getType() + " Object on sheet \"" + this.sheet.getName() + "\" not supported - omitting");
                if (this.drawingData == null) {
                    this.drawingData = new DrawingData();
                }
                this.drawingData.addData(msoRecord.getData());
                if (this.workbook.getDrawingGroup() != null) {
                    this.workbook.getDrawingGroup().setDrawingsOmitted(msoRecord, objRecord);
                }
            }
        } catch (DrawingDataException e) {
            logger.warn(e.getMessage() + "...disabling drawings for the remainder of the workbook");
            this.workbookSettings.setDrawingsDisabled(true);
        }
    }

    DrawingData getDrawingData() {
        return this.drawingData;
    }

    private void handleOutOfBoundsCells() {
        int resizedRows = this.numRows;
        int resizedCols = this.numCols;
        for (Cell cell : this.outOfBoundsCells) {
            resizedRows = Math.max(resizedRows, cell.getRow() + 1);
            resizedCols = Math.max(resizedCols, cell.getColumn() + 1);
        }
        if (resizedCols > this.numCols) {
            for (int r = 0; r < this.numRows; r++) {
                Cell[] newRow = new Cell[resizedCols];
                Cell[] oldRow = this.cells[r];
                System.arraycopy(oldRow, 0, newRow, 0, oldRow.length);
                this.cells[r] = newRow;
            }
        }
        int r2 = this.numRows;
        if (resizedRows > r2) {
            Cell[][] newCells = new Cell[resizedRows][];
            Cell[][] cellArr = this.cells;
            System.arraycopy(cellArr, 0, newCells, 0, cellArr.length);
            this.cells = newCells;
            for (int i = this.numRows; i < resizedRows; i++) {
                newCells[i] = new Cell[resizedCols];
            }
        }
        this.numRows = resizedRows;
        this.numCols = resizedCols;
        Iterator i2 = this.outOfBoundsCells.iterator();
        while (i2.hasNext()) {
            addCell((Cell) i2.next());
        }
        this.outOfBoundsCells.clear();
    }

    public int getMaxColumnOutlineLevel() {
        return this.maxColumnOutlineLevel;
    }

    public int getMaxRowOutlineLevel() {
        return this.maxRowOutlineLevel;
    }
}
