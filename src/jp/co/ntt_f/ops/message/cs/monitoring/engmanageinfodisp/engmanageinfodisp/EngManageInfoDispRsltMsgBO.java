package jp.co.ntt_f.ops.message.cs.monitoring.engmanageinfodisp.engmanageinfodisp;

import java.util.ArrayList;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] ＥＮＧ管理情報結果電文です。</p>
 * <p>[詳 細] ＥＮＧ管理情報の結果のためのＣＳ電文クラスです。
 *            ＥＮＧ管理情報の結果がこのクラスを通じてクライアント側へ返されます。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class EngManageInfoDispRsltMsgBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EngManageInfoDispRsltMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビル情報です。
     */
    private BillInfoBO billInfoBO = null;

    /**
     * 共有ビル情報です。
     */
    private ArrayList listEmInfoDispBO = null;

    /**
     * エンジン設備情報です。
     */
    private ArrayList listEngEquipInfoBO = null;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EngManageInfoDispRsltMsgBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    public EngManageInfoDispRsltMsgBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] ビル情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillInfoBO ビル情報
     */
    public void setBillInfoBO(BillInfoBO newBillInfoBO) {
        billInfoBO = newBillInfoBO;
    }

    /**
     * <p>[概 要] 共有ビル情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newListEmInfoDispBO 共有ビル情報
     */
    public void setListEmInfoDispBO(ArrayList newListEmInfoDispBO) {
        listEmInfoDispBO = newListEmInfoDispBO;
    }

    /**
     * <p>[概 要] エンジン設備情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newListEngEquipInfoBO エンジン設備情報
     */
    public void setListEngEquipInfoBO(ArrayList newListEngEquipInfoBO) {
        listEngEquipInfoBO = newListEngEquipInfoBO;
    }

    /**
     * <p>[概 要] ビル情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報
     */
    public BillInfoBO getBillInfoBO() {
        return billInfoBO;
    }

    /**
     * <p>[概 要] 共有ビル情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共有ビル情報
     */
    public ArrayList getListEmInfoDispBO() {
        return listEmInfoDispBO;
    }

    /**
     * <p>[概 要] エンジン設備情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エンジン設備情報
     */
    public ArrayList getListEngEquipInfoBO() {
        return listEngEquipInfoBO;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());
        sb.append(", billInfoBO = {");
        sb.append(billInfoBO);
        sb.append("}");
        sb.append(", listEmInfoDispBO = {");
        int emInfoSize = (listEmInfoDispBO == null ? 0 : listEmInfoDispBO.size());
        for (int i = 0; i < emInfoSize; i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(listEmInfoDispBO.get(i).toString());
            sb.append("}");
        }
        sb.append("}");

        sb.append(", listEngEquipInfoBO = {");
        int engEquipInfoSize = (listEngEquipInfoBO == null ? 0 : listEngEquipInfoBO.size());
        for (int i = 0; i < engEquipInfoSize; i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(listEngEquipInfoBO.get(i).toString());
            sb.append("}");
        }
        sb.append("}");

        return sb.toString();
    }

}

/*
 * $Log: EngManageInfoDispRsltMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */