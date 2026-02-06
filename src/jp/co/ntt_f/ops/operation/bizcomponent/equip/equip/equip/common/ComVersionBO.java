package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.common;

import java.sql.Timestamp;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] バージョン管理テーブル格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/10/06 CWK2-0063MA 対応。
 *            2006/12/15 CWK2-0026S後 対応によりパッケージ移動。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/10/06 広瀬 直之 初版
 */
public final class ComVersionBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ComVersionBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * テーブル名称です。
     */
    private String tableNm = null;

    /**
     * 設備管理テーブル名称です。
     */
    private String setubiTblNm = null;

    /**
     * バージョンNOです。
     */
    private int versionNo = NullValueConstants.INT_NULL;

    /**
     * データ作成日時です。
     */
    private Timestamp dataTimestamp = null;

    /**
     * レコード更新日時です。
     */
    private Timestamp recTimestamp = null;

    /**
     * レコード更新者です。
     */
    private String recUpdateId = null;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ComVersionBO() {
        super();
    }

    /**
     * <p>[概 要] テーブル名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return テーブル名称
     */
    public String getTableNm() {
        return tableNm;
    }

    /**
     * <p>[概 要] テーブル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTableNm テーブル名称
     */
    public void setTableNm(String newTableNm) {
        tableNm = newTableNm;
    }

    /**
     * <p>[概 要] 設備管理テーブル名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 設備管理テーブル名称
     */
    public String getSetubiTblNm() {
        return setubiTblNm;
    }

    /**
     * <p>[概 要] 設備管理テーブル名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSetubiTblNm 設備管理テーブル名称
     */
    public void setSetubiTblNm(String newSetubiTblNm) {
        setubiTblNm = newSetubiTblNm;
    }

    /**
     * <p>[概 要] バージョンNOを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return バージョンNO
     */
    public int getVersionNo() {
        return versionNo;
    }

    /**
     * <p>[概 要] バージョンNOを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newVersionNo バージョンNO
     */
    public void setVersionNo(int newVersionNo) {
        versionNo = newVersionNo;
    }

    /**
     * <p>[概 要] データ作成日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return データ作成日時
     */
    public Timestamp getDataTimestanp() {
        return dataTimestamp;
    }

    /**
     * <p>[概 要] データ作成日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataTimestanp データ作成日時
     */
    public void setDataTimestanp(Timestamp newDataTimestanp) {
        dataTimestamp = newDataTimestanp;
    }

    /**
     * <p>[概 要] レコード更新日時を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新日時
     */
    public Timestamp getRecTimestamp() {
        return recTimestamp;
    }

    /**
     * <p>[概 要] レコード更新日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecTimestamp レコード更新日時
     */
    public void setRecTimestamp(Timestamp newRecTimestamp) {
        recTimestamp = newRecTimestamp;
    }

    /**
     * <p>[概 要] レコード更新者を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return レコード更新者
     */
    public String getRecUpdateId() {
        return recUpdateId;
    }

    /**
     * <p>[概 要] レコード更新者を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecUpdateId レコード更新者
     */
    public void setRecUpdateId(String newRecUpdateId) {
        recUpdateId = newRecUpdateId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("tableNm = ");
        sb.append(tableNm);
        sb.append(", setubiTblNm = ");
        sb.append(setubiTblNm);
        sb.append(", versionNo = ");
        sb.append(versionNo);
        sb.append(", dataTimestanp = ");
        sb.append(dataTimestamp);
        sb.append(", recTimestamp = ");
        sb.append(recTimestamp);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);

        return sb.toString();

    }
}

/*
 * $Log: ComVersionBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
