package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 端末管理レコードロックパラメータ。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] CWK2-0102PT2 対応により追加。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/9/7 西田 淳 初版
 * @see IBusinessObject
 */
public final class SelectTermForUpdateBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SelectTermForUpdateBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 当クラスを取得するキーです。
     */
    public static final String LOCK_INFO = "SELECT_TERM_FOR_UPDATE_BO";

    /**
     * 更新ビルデータです。
     */
    private UpdateBillInfoBO updateBillInfoBO = null;

    /**
     * DBLink使用フラグです。
     */
    private boolean dbLinkUseFlg = false;


    /**
     * <p>[概 要] 更新ビルデータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新ビルデータ
     */
    public UpdateBillInfoBO getUpdateBillInfoBO() {
        return updateBillInfoBO;
    }

    /**
     * <p>[概 要] 更新ビルデータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUpdateBillInfoBO 更新ビルデータ
     */
    public void setUpdateBillInfoBO(UpdateBillInfoBO newUpdateBillInfoBO) {
        updateBillInfoBO = newUpdateBillInfoBO;
    }

    /**
     * <p>[概 要] DBLink使用フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DBLink使用フラグ
     */
    public boolean getDbLinkUseFlg() {
        return dbLinkUseFlg;
    }

    /**
     * <p>[概 要] DBLink使用フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDblinkUseFlg DBLink使用フラグ
     */
    public void setDbLinkUseFlg(boolean newDblinkUseFlg) {
        dbLinkUseFlg = newDblinkUseFlg;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append("updateBillInfoBO = ");
        sb.append(updateBillInfoBO);
        sb.append(", dbLinkUseFlg = ");
        sb.append(dbLinkUseFlg);

        return sb.toString();
    }
}

/*
 * $Log: SelectTermForUpdateBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */