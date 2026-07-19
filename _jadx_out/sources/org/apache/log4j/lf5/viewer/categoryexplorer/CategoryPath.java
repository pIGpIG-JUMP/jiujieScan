package org.apache.log4j.lf5.viewer.categoryexplorer;

import java.util.LinkedList;
import java.util.StringTokenizer;
import org.apache.commons.lang3.ClassUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes6.dex */
public class CategoryPath {
    protected LinkedList _categoryElements = new LinkedList();

    public CategoryPath() {
    }

    public CategoryPath(String category) {
        String processedCategory = category;
        processedCategory = processedCategory == null ? "Debug" : processedCategory;
        processedCategory.replace('/', ClassUtils.PACKAGE_SEPARATOR_CHAR);
        StringTokenizer st = new StringTokenizer(processedCategory.replace('\\', ClassUtils.PACKAGE_SEPARATOR_CHAR), ".");
        while (st.hasMoreTokens()) {
            String element = st.nextToken();
            addCategoryElement(new CategoryElement(element));
        }
    }

    public int size() {
        int count = this._categoryElements.size();
        return count;
    }

    public boolean isEmpty() {
        if (this._categoryElements.size() != 0) {
            return false;
        }
        return true;
    }

    public void removeAllCategoryElements() {
        this._categoryElements.clear();
    }

    public void addCategoryElement(CategoryElement categoryElement) {
        this._categoryElements.addLast(categoryElement);
    }

    public CategoryElement categoryElementAt(int index) {
        return (CategoryElement) this._categoryElements.get(index);
    }

    public String toString() {
        StringBuffer out = new StringBuffer(100);
        out.append(StringUtils.f333LF);
        out.append("===========================\n");
        out.append("CategoryPath:                   \n");
        out.append("---------------------------\n");
        out.append("\nCategoryPath:\n\t");
        if (size() > 0) {
            for (int i = 0; i < size(); i++) {
                out.append(categoryElementAt(i).toString());
                out.append("\n\t");
            }
        } else {
            out.append("<<NONE>>");
        }
        out.append(StringUtils.f333LF);
        out.append("===========================\n");
        return out.toString();
    }
}
