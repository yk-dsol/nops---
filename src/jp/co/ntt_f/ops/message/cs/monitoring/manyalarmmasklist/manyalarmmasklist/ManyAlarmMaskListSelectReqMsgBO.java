package jp.co.ntt_f.ops.message.cs.monitoring.manyalarmmasklist.manyalarmmasklist;

/**
 * <p>[概 要] 多発警報マスク一覧要求電文クラスです。</p>
 * <p>[詳 細] 多発警報マスク一覧の要求のためのＣＳ電文クラスです。
 *            多発警報マスク一覧の要求がこのクラスを通じてサーバ側へ渡されます。</p>
 * <p>[備 考] 多発警報マスク一覧の要求のためには、端末管理ＩＤは必須となります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class ManyAlarmMaskListSelectReqMsgBO extends AbstractManyAlarmMaskListReqMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ManyAlarmMaskListSelectReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ManyAlarmMaskListSelectReqMsgBO() {
        super();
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

        return sb.toString();
    }

}

/*
 * $Log: ManyAlarmMaskListSelectReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */