package jp.co.ntt_f.ops.operation.mdb.equipinfoget.equipchgnotice.equipchgnotice;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 設備変更通知電文の繰り返し部です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 長野 初美
 */
public class EquipChgNoticeGroup implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipChgNoticeGroup.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 「センタ接続装置」を表す更新テーブル名です。
     */
    public static final String CENTER_DIV = "E_CENTER_DIV";

    /**
     * 「情報転送装置」を表す更新テーブル名です。
     */
    public static final String XFER = "E_XFER";

    /**
     * 「監視装置」を表す更新テーブル名です。
     */
    public static final String SOTI = "E_SOTI";

    /**
     * 「追加」を表す更新フラグです。
     */
    public static final int UPDFLG_ADD = 1;

    /**
     * 「更新」を表す更新フラグです。
     */
    public static final int UPDFLG_UPD = 2;

    /**
     * 「削除」を表す更新フラグです。
     */
    public static final int UPDFLG_DEL = 9;

    /**
     * 更新テーブル名です。
     */
    private String updTablNm;

    /**
     * データ作成対象 ID です。
     */
    private String dataSatblId;

    /**
     * 設備 I/F 種別です。
     */
    private int sotiIfCd = NullValueConstants.INT_NULL;

    /**
     * 更新フラグです。
     */
    private int updateFlg = NullValueConstants.INT_NULL;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public EquipChgNoticeGroup() {
    }

    /**
     * <p>[概 要] 更新テーブル名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新テーブル名
     */
    public String getUpdTablNm() {
        return updTablNm;
    }

    /**
     * <p>[概 要] 更新テーブル名を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdTablNm 更新テーブル名
     */
    public void setUpdTablNm(String newUpdTablNm) {
        updTablNm = newUpdTablNm;
    }

    /**
     * <p>[概 要] データ作成対象 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成対象 ID
     */
    public String getDataSatblId() {
        return dataSatblId;
    }

    /**
     * <p>[概 要] データ作成対象 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSatblId データ作成対象 ID
     */
    public void setDataSatblId(String newDataSatblId) {
        dataSatblId = newDataSatblId;
    }

    /**
     * <p>[概 要] 設備 I/F 種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備 I/F 種別
     */
    public int getSotiIfCd() {
        return sotiIfCd;
    }

    /**
     * <p>[概 要] 設備 I/F 種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiIfCd 設備 I/F 種別
     */
    public void setSotiIfCd(int newSotiIfCd) {
        sotiIfCd = newSotiIfCd;
    }

    /**
     * <p>[概 要] 更新フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新フラグ
     */
    public int getUpdateFlg() {
        return updateFlg;
    }

    /**
     * <p>[概 要] 更新フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdateFlg 更新フラグ
     */
    public void setUpdateFlg(int newUpdateFlg) {
        updateFlg = newUpdateFlg;
    }

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("{");
        sb.append("updTablNm = ");
        sb.append(updTablNm);
        sb.append(", dataSatblId = ");
        sb.append(dataSatblId);
        sb.append(", sotiIfCd = ");
        sb.append(sotiIfCd);
        sb.append(", updateFlg = ");
        sb.append(updateFlg);
        sb.append("}");

        return sb.toString();
    }
}

/*
 * $Log: EquipChgNoticeGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */