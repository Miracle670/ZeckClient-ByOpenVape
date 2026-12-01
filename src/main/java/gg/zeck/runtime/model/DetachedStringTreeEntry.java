package gg.zeck.runtime.model;

import gg.zeck.runtime.model.DetachedStringTreeNode;

class DetachedStringTreeEntry {
    String value;
    final DetachedStringTreeNode ownerNode;

    DetachedStringTreeEntry(DetachedStringTreeNode ownerNode) {
        this.ownerNode = ownerNode;
    }
}
