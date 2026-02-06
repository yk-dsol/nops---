package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.endnotice;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] データ作成要求管理情報格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE6, Raspberry 1.3.7</p>
 * <p>[履 歴] 2012/08/22 CWII-1532 SIバグ修正。</p>
 * <p>Copyright(c) 2005, 2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 智明
 * @author 2012/08/22 林 範そく CWII-1532 SIバグ修正
 */
public final class DataSakuseiBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataSakuseiBO.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * データ作成要求IDです。
     */
    // CWII-1532 SI 修正行
    //private int dataSaId = NullValueConstants.INT_NULL;
    private long dataSaId = NullValueConstants.LONG_NULL;

    /**
     * データ作成フラグです。
     */
    private int dataSaFlg = NullValueConstants.INT_NULL;

    /**
     * ユーザーIDです。
     */
    private String userId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public DataSakuseiBO() {
    }

    /**
     * <p>[概 要] データ作成要求IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataSaId
     */
    // CWII-1532 SI 修正行
    //public int getDataSaId() {
    public long getDataSaId() {
        return dataSaId;
    }

    /**
     * <p>[概 要] データ作成要求IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSaId データ作成要求ID
     */
    // CWII-1532 SI 修正行
    //public void setDataSaId(int newDataSaId) {
    public void setDataSaId(long newDataSaId) {
        this.dataSaId = newDataSaId;
    }

    /**
     * <p>[概 要] データ作成フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return dataSaFlg
     */
    public int getDataSaFlg() {
        return dataSaFlg;
    }

    /**
     * <p>[概 要] データ作成フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDataSaFlg データ作成フラグ
     */
    public void setDataSaFlg(int newDataSaFlg) {
       this.dataSaFlg = newDataSaFlg;
    }

    /**
     * <p>[概 要] ユーザーIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザーID
     */
    public String getUserId() {
        return userId;
    }

    /**
     * <p>[概 要] ユーザーIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザーID
     */
    public void setUserId(String newUserId) {
        this.userId = newUserId;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {
         StringBuffer sb = new StringBuffer();
         sb.append("dataSaId = ").append(dataSaId);
         sb.append(", dataSaFlg = ").append(dataSaFlg);
         sb.append(", userId = ").append(userId);
         return sb.toString();
    }
}

/*
 * $Log: DataSakuseiBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
