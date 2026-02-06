package jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] 多発警報マスク一覧要求電文abstractクラスです。</p>
 * <p>[詳 細] 多発警報マスク一覧の要求のためのＣＳ電文abstractクラスです。</p>
 *            多発警報マスク一覧の要求がこのクラスを通じてサーバ側へ渡されます。
 *            多発警報マスク一覧の要求のためには、振分情報は必須となります。</p>
 * <p>[備 考] 特にありません。
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public abstract class AbstractManyAlarmMaskListReqMsgBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AbstractManyAlarmMaskListReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 多発警報マスク一覧の電文ＩＤです。
     */
    public static final String MANYALARM_MASKLIST_MESSAGE_ID = "BA18001";

    /**
     * 多発警報マスク一覧表示です。
     */
    public static final String DESISION_TYPE_P_1 = "多発警報マスク一覧表示";

    /**
     * 多発警報マスク解除です。
     */
    public static final String DESISION_TYPE_P_2 = "多発警報マスク解除";

    /**
     * 振分情報です。
     */
    private String desisionType;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public AbstractManyAlarmMaskListReqMsgBO() {
        super();
    }

    /**
     * <p>[概 要] 振分情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DP1の分岐タイプ
     */
    public String getDesisionType() {
        return desisionType;
    }

    /**
     * <p>[概 要] 振分情報を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDesisionType DP1の分岐タイプ
     */
    public void setDesisionType(String newDesisionType) {
        this.desisionType = newDesisionType;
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
        sb.append(", desisionType = ");
        sb.append(desisionType);

        return sb.toString();
    }

}

/*
 * $Log: AbstractManyAlarmMaskListReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */