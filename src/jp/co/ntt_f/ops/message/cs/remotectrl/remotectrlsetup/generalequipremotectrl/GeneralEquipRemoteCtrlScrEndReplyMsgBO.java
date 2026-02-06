package jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;


/**
 * <p>[概 要] 一般設備遠隔制御画面終了応答電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public class GeneralEquipRemoteCtrlScrEndReplyMsgBO extends AbstractCsMessage implements
                IReplyRemoteCtrlEndParamBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlScrEndReplyMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 閉じる確認フラグです。
     */
    private int closeFlg = 0;

    /**
     * 制御依頼グループＩＤです。
     */
    private long seigyoGid = NullValueConstants.LONG_NULL;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public GeneralEquipRemoteCtrlScrEndReplyMsgBO() {

        super();
    }


    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    public GeneralEquipRemoteCtrlScrEndReplyMsgBO(AbstractCsMessage requestMessage) {

        super(requestMessage);
    }


    /**
     * <p>[概 要] 閉じる確認フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 閉じる確認フラグ
     */
    public int getCloseFlg() {

        return closeFlg;
    }


    /**
     * <p>[概 要] 閉じる確認フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newCloseFlg 閉じる確認フラグ
     */
    public void setCloseFlg(int newCloseFlg) {

        closeFlg = newCloseFlg;

    }


    /**
     * <p>[概 要] 制御依頼グループＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 制御依頼グループＩＤ
     */
    public long getSeigyoGid() {

        return seigyoGid;
    }


    /**
     * <p>[概 要] 制御依頼グループＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSeigyoGid 制御依頼グループＩＤ
     */
    public void setSeigyoGid(long newSeigyoGid) {

        seigyoGid = newSeigyoGid;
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
        sb.append(", closeFlg = ");
        sb.append(closeFlg);
        sb.append(", seigyoGid = ");
        sb.append(seigyoGid);
        return sb.toString();
    }

}

/*
 * $Log: GeneralEquipRemoteCtrlScrEndReplyMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */