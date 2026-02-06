package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 「ＭＡＣＳ空調遠隔制御」画面終了応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 */
public class MACSAirconRemoteCtrlScrEndReplyMsgBO extends
                AbstractMACSAirconRemoteCtrlResponseMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconRemoteCtrlScrEndReplyMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 制御依頼グループIDです。
     */
    private long seigyogId = NullValueConstants.LONG_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 対象の電文
     */
    public MACSAirconRemoteCtrlScrEndReplyMsgBO(AbstractCsMessage requestMessage) {

        super(requestMessage);
    }


    /**
     * <p>[概 要] 制御依頼グループIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御依頼グループID
     */
    public long getSeigyogId() {
        return seigyogId;
    }

    /**
     * <p>[概 要] 制御依頼グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyogId 制御依頼グループID
     */
    public void setSeigyogId(long newSeigyogId) {
        seigyogId = newSeigyogId;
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
        sb.append(", seigyogId = ");
        sb.append(seigyogId);

        return sb.toString();
    }
}
/*
 * $Log: MACSAirconRemoteCtrlScrEndReplyMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
