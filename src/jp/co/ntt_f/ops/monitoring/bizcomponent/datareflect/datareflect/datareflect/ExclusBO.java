package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import jp.co.ntt_f.ops.common.bizcomponent.data.AbstractDataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;

/**
 * <p>[概 要] 排他テーブル用パラメータ格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/04/03 広瀬 直之 初版
 */
class ExclusBO extends AbstractDataSakuseiBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ExclusBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * ビルIDです。
     */
    private String billId = null;

    /**
     * 排他グループIDです。
     */
    private String haitagrpId = null;

    /**
     * 排他グループID(設備)もしくは(更新前)です。
     */
    private String haitagrpIdBef = null;

    /**
     * 排他グループID(上位)もしくは(更新後)です。
     */
    private String haitagrpIdAft = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ExclusBO() {
        super();
    }

    /**
     * <p>[概 要] コピーコンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDbo データ作成要求管理テーブル格納クラス
     */
    public ExclusBO(DataSakuseiBO newDbo) {
        super(newDbo);
    }

    /**
     * <p>[概 要] ビルIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルID
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルID
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] 排他グループIDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 排他グループID
     */
    public String getHaitagrpId() {
        return haitagrpId;
    }

    /**
     * <p>[概 要] 排他グループIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHaitagrpId 排他グループID
     */
    public void setHaitagrpId(String newHaitagrpId) {
        haitagrpId = newHaitagrpId;
    }

    /**
     * <p>[概 要] 排他グループID(設備)もしくは(更新前)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 排他グループID(設備)
     */
    public String getHaitagrpIdBef() {
        return haitagrpIdBef;
    }

    /**
     * <p>[概 要] 排他グループID(設備)もしくは(更新前)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHaitagrpIdBef 排他グループID(設備)
     */
    public void setHaitagrpIdBef(String newHaitagrpIdBef) {
        haitagrpIdBef = newHaitagrpIdBef;
    }

    /**
     * <p>[概 要] 排他グループID(上位)もしくは(更新後)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 排他グループID(上位)
     */
    public String getHaitagrpIdAft() {
        return haitagrpIdAft;
    }

    /**
     * <p>[概 要] 排他グループID(上位)もしくは(更新後)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHaitagrpIdAft 排他グループID(上位)
     */
    public void setHaitagrpIdAft(String newHaitagrpIdAft) {
        haitagrpIdAft = newHaitagrpIdAft;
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
        sb.append(", billId = ");
        sb.append(billId);
        sb.append(", haitagrpId = ");
        sb.append(haitagrpId);
        sb.append(", haitagrpIdBef = ");
        sb.append(haitagrpIdBef);
        sb.append(", haitagrpIdAft = ");
        sb.append(haitagrpIdAft);

        return sb.toString();

    }
}

/*
 * $Log: ExclusBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
