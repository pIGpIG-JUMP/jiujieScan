package org.apache.log4j.lf5.viewer.categoryexplorer;

import java.awt.event.MouseEvent;
import javax.swing.JTree;
import javax.swing.event.TreeModelEvent;
import javax.swing.tree.TreePath;

/* JADX INFO: loaded from: classes6.dex */
public class CategoryExplorerTree extends JTree {
    protected CategoryExplorerModel _model;
    protected boolean _rootAlreadyExpanded;

    public CategoryExplorerTree(CategoryExplorerModel model) {
        super(model);
        this._rootAlreadyExpanded = false;
        this._model = model;
        init();
    }

    public CategoryExplorerTree() {
        this._rootAlreadyExpanded = false;
        CategoryNode rootNode = new CategoryNode("Categories");
        CategoryExplorerModel categoryExplorerModel = new CategoryExplorerModel(rootNode);
        this._model = categoryExplorerModel;
        setModel(categoryExplorerModel);
        init();
    }

    public CategoryExplorerModel getExplorerModel() {
        return this._model;
    }

    public String getToolTipText(MouseEvent e) {
        try {
            return super.getToolTipText(e);
        } catch (Exception e2) {
            return "";
        }
    }

    protected void init() {
        putClientProperty("JTree.lineStyle", "Angled");
        CategoryNodeRenderer renderer = new CategoryNodeRenderer();
        setEditable(true);
        setCellRenderer(renderer);
        CategoryNodeEditor editor = new CategoryNodeEditor(this._model);
        setCellEditor(new CategoryImmediateEditor(this, new CategoryNodeRenderer(), editor));
        setShowsRootHandles(true);
        setToolTipText("");
        ensureRootExpansion();
    }

    protected void expandRootNode() {
        if (this._rootAlreadyExpanded) {
            return;
        }
        this._rootAlreadyExpanded = true;
        TreePath path = new TreePath(this._model.getRootCategoryNode().getPath());
        expandPath(path);
    }

    protected void ensureRootExpansion() {
        this._model.addTreeModelListener(new TreeModelAdapter() { // from class: org.apache.log4j.lf5.viewer.categoryexplorer.CategoryExplorerTree.1
            @Override // org.apache.log4j.lf5.viewer.categoryexplorer.TreeModelAdapter
            public void treeNodesInserted(TreeModelEvent e) {
                CategoryExplorerTree.this.expandRootNode();
            }
        });
    }
}
