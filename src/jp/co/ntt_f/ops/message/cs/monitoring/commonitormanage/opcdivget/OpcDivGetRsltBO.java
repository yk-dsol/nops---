package jp.co.ntt_f.ops.message.cs.monitoring.commonitormanage.opcdivget;

import java.util.ArrayList;
import java.util.List;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 東西ＯＰＣ区分取得の結果電文クラスです。</p>
 * <p>[詳 細] 東西ＯＰＣ区分取得の処理結果のためのＣＳ電文クラスです。
 *            東西ＯＰＣ区分取得の処理結果がこのクラスを通じてクライアント側へ渡されます。
 *            取得したブロック支店Enの情報をリスト型で保持します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 服部 真一
 */
public final class OpcDivGetRsltBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: OpcDivGetRsltBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 東西ＯＰＣ区分情報のリストです。
     */
    private List opcDivGetRsltListBO = new ArrayList();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public OpcDivGetRsltBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRequestMessage 要求電文
     */
    public OpcDivGetRsltBO(AbstractCsMessage newRequestMessage) {
        super(newRequestMessage);
    }

    /**
     * <p>[概 要] 東西ＯＰＣ区分情報のリストを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西ＯＰＣ区分情報のリスト
     */
    public List getOpcDivGetRsltListBO() {
        return opcDivGetRsltListBO;
    }

    /**
     * <p>[概 要] 東西ＯＰＣ区分情報のリストを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcDivGetRsltListBO 東西ＯＰＣ区分情報のリスト
     */
    public void setOpcDivGetRsltListBO(List newOpcDivGetRsltListBO) {
        opcDivGetRsltListBO = newOpcDivGetRsltListBO;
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

        sb.append(", opcDivGetRsltListBO = {");
        int size = opcDivGetRsltListBO.size();
        for (int i = 0; i < size; i++) {
            if (0 < i) {
                sb.append(", ");
            }
            sb.append("[");
            sb.append(i);
            sb.append("] = ");
            sb.append("{");
            sb.append(((IBusinessObject) opcDivGetRsltListBO.get(i)).toString());
            sb.append("}");
        }
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: OpcDivGetRsltBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */