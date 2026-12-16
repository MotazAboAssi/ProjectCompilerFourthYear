import org.antlr.v4.gui.TreeViewer;
import org.antlr.v4.runtime.tree.Tree;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

final class TreeWindow {
    private TreeWindow() {}

    static TreeViewer viewer(SyntaxTree.Node root) {
        DisplayNode display = new DisplayNode(root, null);
        TreeViewer viewer = new TreeViewer(null, display);
        viewer.setFontSize(14);
        viewer.setTree(display);
        viewer.setBorderColor(new Color(80, 110, 150));
        viewer.setBoxColor(new Color(231, 240, 252));
        viewer.setArcSize(8);
        return viewer;
    }

    private static final class DisplayNode implements Tree {
        private final DisplayNode parent;
        private final String label;
        private final List<DisplayNode> children = new ArrayList<>();

        DisplayNode(SyntaxTree.Node node, DisplayNode parent) {
            this.parent = parent;
            this.label = node.line() == 0 ? node.label() : "[" + node.line() + "] " + node.label();
            for (SyntaxTree.Node child : node.children()) {
                children.add(new DisplayNode(child, this));
            }
        }

        @Override public Tree getParent() { return parent; }
        @Override public Object getPayload() { return label; }
        @Override public Tree getChild(int index) { return children.get(index); }
        @Override public int getChildCount() { return children.size(); }
        @Override public String toStringTree() { return label; }
    }
}
