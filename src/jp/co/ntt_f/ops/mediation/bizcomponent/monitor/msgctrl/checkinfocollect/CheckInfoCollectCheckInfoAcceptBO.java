package jp.co.ntt_f.ops.mediation.bizcomponent.monitor.msgctrl.checkinfocollect;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 診断情報収集診断情報受付処理のパラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class CheckInfoCollectCheckInfoAcceptBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CheckInfoCollectCheckInfoAcceptBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * BusinessComponentContextに設定する時のキー名です。
     */
    public static final String PARAM_KEY = "CHECKINFOCOLLECTCHECKINFOACCEPTBO_PARAM_KEY";

    /**
     * 監視装置情報です。
     */
    private CheckInfoCollectMonitorEquipInfoGetBO monitorEquipBO;

    /**
     * <p>[概 要] 監視装置情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置情報
     */
    public CheckInfoCollectMonitorEquipInfoGetBO getMonitorEquipBO() {
        return monitorEquipBO;
    }

    /**
     * <p>[概 要] 監視装置情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMonitorEquipBO 監視装置情報
     */
    public void setMonitorEquipBO(CheckInfoCollectMonitorEquipInfoGetBO newMonitorEquipBO) {
        monitorEquipBO = newMonitorEquipBO;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("monitorEquipBO = ");
        sb.append(monitorEquipBO);

        return sb.toString();

    }

}

/*
 * $Log: CheckInfoCollectCheckInfoAcceptBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
