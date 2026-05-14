package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.alarmmask;


import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SotiIdArrayBO", propOrder = { "sotiId" })
public class SotiIdArrayBO {

    @XmlElement(nillable = true)
    private List<String> sotiId;

    public List<String> getSotiId() {
        if (sotiId == null) {
            sotiId = new ArrayList<String>();
        }
        return this.sotiId;
    }
    public void setSotiId(List<String> sotiId) {
        this.sotiId = sotiId;
    }
}
