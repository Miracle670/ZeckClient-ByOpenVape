package gg.zeck.runtime.model;

import gg.zeck.runtime.model.DetachedStringTree;
import gg.zeck.runtime.model.DetachedStringTreeEntry;
import java.util.List;

class DetachedStringTreeNode {
    List<DetachedStringTreeEntry> entries;
    final DetachedStringTree ownerTree;
    String primaryValue;
    String secondaryValue;

    DetachedStringTreeNode(DetachedStringTree ownerTree) {
        this.ownerTree = ownerTree;
    }
}
