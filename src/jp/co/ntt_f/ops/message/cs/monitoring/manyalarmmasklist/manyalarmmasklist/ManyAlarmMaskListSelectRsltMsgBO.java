package jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist;

import java.util.List;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 多発警報マスク一覧結果電文です。</p>
 * <p>[詳 細] 多発警報マスク一覧の結果のためのＣＳ電文クラスです。</p>
 * <p>[備 考] 多発警報マスク一覧の結果がこのクラスを通じてクライアント側へ返されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class ManyAlarmMaskListSelectRsltMsgBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmMaskListSelectRsltMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 多発警報マスク一覧です。
     */
    private List listManyAlarmMaskBO = null;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ManyAlarmMaskListSelectRsltMsgBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    public ManyAlarmMaskListSelectRsltMsgBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 多発警報マスク一覧を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newListManyAlarmMaskBO 多発警報マスク一覧
     */
    public void setListManyAlarmMaskBO(List newListManyAlarmMaskBO) {
        listManyAlarmMaskBO = newListManyAlarmMaskBO;
    }

    /**
     * <p>[概 要] 多発警報マスク一覧を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 多発警報マスク一覧
     */
    public List getListManyAlarmMaskBO() {
        return listManyAlarmMaskBO;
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
        sb.append(", listManyAlarmMaskBO = {");
        if (listManyAlarmMaskBO != null) {

            int size = listManyAlarmMaskBO.size();
            for (int i = 0; i < size; i++) {
                if (0 < i) {
                    sb.append(", ");
                }
                sb.append("[");
                sb.append(i);
                sb.append("] = ");
                sb.append("{");
                sb.append(listManyAlarmMaskBO.get(i).toString());
                sb.append("}");
            }
        }
        sb.append("}");
        return sb.toString();
    }

}

/*
 * $Log: ManyAlarmMaskListSelectRsltMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */