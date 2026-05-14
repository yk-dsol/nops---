package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.alarmmask;


import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "KeihoMskIdArrayBO", propOrder = { "keihoMskId" })
public class KeihoMskIdArrayBO {

    @XmlElement(nillable = true)
    private List<String> keihoMskId;

    public List<String> getkeihoMskId() {
        if (keihoMskId == null) {
            keihoMskId = new ArrayList<String>();
        }
        return this.keihoMskId;
    }
    public void setKeihoMskId(List<String> keihoMskId) {
        this.keihoMskId = keihoMskId;
    }
}
