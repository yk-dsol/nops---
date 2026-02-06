package jp.co.ntt_f.ops.message.cs.monitoring.bkupequipinfo.bkupequipinfo;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;

/**
 * <p>[概 要] Ｂ系装置情報要求電文クラスです。</p>
 * <p>[詳 細] Ｂ系装置情報の要求のためのＣＳ電文クラスです。
 *            Ｂ系装置情報の要求がこのクラスを通じてサーバ側へ渡されます。</p>
 * <p>        Ｂ系装置情報の要求のためには、装置ＩＤは必須となります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class BkupEquipInfoReqMsgBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: BkupEquipInfoReqMsgBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 電文IDです。
     */
    public static final String BKUP_EQUIP_INFO_MESSAGE_ID = "BA17001";

    /**
     * 監視装置IDです。
     */
    private String sotiId = null;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public BkupEquipInfoReqMsgBO() {
        super();
    }

    /**
     * <p>[概 要] 監視装置IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 監視装置IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置ID
     */
    public String getSotiId() {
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
        sb.append(", sotiId = ");
        sb.append(sotiId);

        return sb.toString();
    }

}

/*
 * $Log: BkupEquipInfoReqMsgBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */