package jp.co.ntt_f.ops.message.cs.common.utihonkoseisrch;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;


/**
 * <p>[概 要] 内訳本体／構成品情報結果電文です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2 WebLogic8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕
 */
public class UtiHonKoseiInfoRsltMsgBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: UtiHonKoseiInfoRsltMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 該当データ無しの場合に出力する画面用のメッセージ ID(定間隔計測表示)です。
     */
    public static final String NODATA_REGINTMEASDISP = "CC01011";

    /**
     * 該当データ無しの場合に出力する画面用のメッセージ ID(運転状態情報設定)です。
     */
    public static final String NODATA_OPESTATINFOSETUP = "CC04003";

    /**
     * 該当データ無しの場合に出力する画面用のメッセージ ID(遠隔制御設定)です。
     */
    public static final String NODATA_REMOTECTRLSETUP = "CD02009";

    /**
     * 監視装置ＩＤ件数です。
     */
    private int sotiIdCnt = 0;

    /**
     * 監視装置ＩＤです。
     */
    private String[] sotiId = null;


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public UtiHonKoseiInfoRsltMsgBO() {

        super();
    }


    /**
     * <p>[概 要] コピーコンストラクタです。電文共通項目のみコピーします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage 要求電文
     */
    public UtiHonKoseiInfoRsltMsgBO(AbstractCsMessage requestMessage) {

        super(requestMessage);
    }


    /**
     * <p>[概 要] 監視装置ＩＤ件数を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIdCnt 監視装置ＩＤ件数
     */
    public void setSotiIdCnt(int newSotiIdCnt) {

        this.sotiIdCnt = newSotiIdCnt;
    }


    /**
     * <p>[概 要] 監視装置ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ＩＤ
     */
    public void setSotiId(String[] newSotiId) {

        this.sotiId = newSotiId;
    }


    /**
     * <p>[概 要] 監視装置ＩＤ件数を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ件数
     */
    public int getSotiIdCnt() {

        return sotiIdCnt;
    }


    /**
     * <p>[概 要] 監視装置ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ＩＤ
     */
    public String[] getSotiId() {

        return sotiId;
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
        sb.append(", sotiIdCnt = ");
        sb.append(sotiIdCnt);
        if (sotiId != null) {
            for (int i = 0; i < sotiId.length; i++) {
                sb.append(", sotiId[" + i + "] = ");
                sb.append(sotiId[i]);
            }
        } else {
            sb.append(", sotiId =" + sotiId);
        }

        return sb.toString();
    }
}

/*
 * $Log: UtiHonKoseiInfoRsltMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */