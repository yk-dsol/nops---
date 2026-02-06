package jp.co.ntt_f.ops.message.cs.monitoring.commonitormanage.commonitormanage;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 特定作業中状態取得の要求電文クラスです。</p>
 * <p>[詳 細] 特定作業中状態取得の要求のためのＣＳ電文クラスです。
 *            特定作業中状態取得の要求がこのクラスを通じてサーバ側へ渡されます。
 *            ビル状態情報をリスト型で保持します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
public class SpecifyWorkFlgGetReqBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SpecifyWorkFlgGetReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 特定作業中状態取得の電文IDです。
     */
    public static final String SPECIFY_WORK_FLG_GET_MESSAGE_ID = "BA20001";

    /**
     * ビル状態情報のリストです。
     */
    private List specifyWorkFlgGetReqListBO = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SpecifyWorkFlgGetReqBO() {
        super();
    }

    /**
     * <p>[概 要] ビル状態情報のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSpecifyWorkFlgGetReqListBO ビル状態情報のリスト
     */
    public void setSpecifyWorkFlgGetReqListBO(List newSpecifyWorkFlgGetReqListBO) {
        specifyWorkFlgGetReqListBO = newSpecifyWorkFlgGetReqListBO;
    }

    /**
     * <p>[概 要] ビル状態情報のリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return specifyWorkFlgGetListBO　ビル状態情報のリスト
     */
    public List getSpecifyWorkFlgGetReqListBO() {
        return specifyWorkFlgGetReqListBO;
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
        sb.append(", specifyWorkFlgGetReqListBO = {");
        int size = specifyWorkFlgGetReqListBO.size();
        for (int i = 0; i < size; i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(((IBusinessObject) specifyWorkFlgGetReqListBO.get(i)).toString());
            sb.append("}");
        }
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: SpecifyWorkFlgGetReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */