package jp.co.ntt_f.ops.measurement.bizcomponent.equipinfoget.fixtimemeasextr.fixtimemeasextr;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;

/**
 * <p>[概 要] 定時計測スケジュール停止依頼クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
final class FixtimeMeasScdulStopReqBO extends AbstractFixtimeMeasExtrTimerReqBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: FixtimeMeasScdulStopReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 要求電文のヘッダの内容をもとにインスタンスを初期化します。
     * <p>[備 考] 特にありません。</p>
     * @param reqMsg 要求電文
     */
    public FixtimeMeasScdulStopReqBO(AbstractRmiRequestMessage reqMsg) {
        setOpcSbtCd(Integer.parseInt(reqMsg.getOpcSbtCd()));
        setUserId(reqMsg.getUserId());
    }

    /**
     * <p>[概 要] 文字列表現を返します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(super.toString());

        return sb.toString();
    }
}

/*
 * $Log: FixtimeMeasScdulStopReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
