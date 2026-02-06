package jp.co.ntt_f.ops.message.cs.monitoring.commonitormanage.commonitormanage;

import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 特定作業中状態取得の結果電文クラスです。</p>
 * <p>[詳 細] 特定作業中状態取得の処理結果のためのＣＳ電文クラスです。
 *            特定作業中状態取得の処理結果がこのクラスを通じてクライアント側へ渡されます。
 *            取得したビルEnの情報をリスト型で保持します。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 久保 崇
 */
public class SpecifyWorkFlgGetRsltBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SpecifyWorkFlgGetRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビル情報のリストです。
     */
    private List specifyWorkFlgGetRsltListBO = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SpecifyWorkFlgGetRsltBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    public SpecifyWorkFlgGetRsltBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] ビル情報のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSpecifyWorkFlgGetRsltListBO ビル情報のリスト
     */
    public void setSpecifyWorkFlgGetRsltListBO(List newSpecifyWorkFlgGetRsltListBO) {
        specifyWorkFlgGetRsltListBO = newSpecifyWorkFlgGetRsltListBO;
    }

    /**
     * <p>[概 要] ビル情報のリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビル情報のリスト
     */
    public List getSpecifyWorkFlgGetRsltListBO() {
        return specifyWorkFlgGetRsltListBO;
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

        sb.append(", specifyWorkFlgGetRsltListBO = {");
        int size = specifyWorkFlgGetRsltListBO.size();
        for (int i = 0; i < size; i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(((IBusinessObject)specifyWorkFlgGetRsltListBO.get(i)).toString());
            sb.append("}");
        }
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: SpecifyWorkFlgGetRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */