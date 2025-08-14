package com.geocomply.internal;

import java.util.ArrayList;
import java.util.List;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public final class setCarbonUrl {
    private final String CancelReason;
    private final List<setCarbonUrl> getCode;

    public setCarbonUrl(String str, List<setCarbonUrl> list) {
        this.CancelReason = str;
        if (list != null) {
            this.getCode = list;
        } else {
            this.getCode = new ArrayList();
        }
    }

    private Node values(Node node, List<setCarbonUrl> list, Document document, XPath xPath) throws XPathExpressionException {
        if (!(node == null || list == null || list.isEmpty())) {
            node = node.cloneNode(false);
            for (setCarbonUrl next : list) {
                NodeList nodeList = (NodeList) xPath.compile(next.CancelReason).evaluate(document, XPathConstants.NODESET);
                if (nodeList != null && nodeList.getLength() > 0) {
                    for (int i10 = 0; i10 < nodeList.getLength(); i10++) {
                        node.appendChild(values(nodeList.item(i10), next.getCode, document, xPath));
                    }
                }
            }
        }
        return node;
    }

    public final Node getCode(Document document, XPath xPath) throws XPathExpressionException {
        NodeList nodeList;
        if (document == null || xPath == null || (nodeList = (NodeList) xPath.compile(this.CancelReason).evaluate(document, XPathConstants.NODESET)) == null || nodeList.getLength() <= 0) {
            return null;
        }
        return values(nodeList.item(0), this.getCode, document, xPath);
    }
}
