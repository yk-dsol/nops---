package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.termmanageupdate;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 初期ロード対象ビルデータ格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 */
public final class InitLoadBillBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitLoadBillBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 初期ロード対象ビルIDです。
     */
    private String initLoadBillId;


    /**
     * <p>[概 要] 初期ロード対象ビルIDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期ロード対象ビルID
     */
    public String getInitLoadBillId() {
        return initLoadBillId;
    }

    /**
     * <p>[概 要] 初期ロード対象ビルIDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newInitLoadBillId 初期ロード対象ビルID
     */
    public void setInitLoadBillId(String newInitLoadBillId) {
        initLoadBillId = newInitLoadBillId;
    }


    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("initLoadBillId = ");
        sb.append(initLoadBillId);

        return sb.toString();
    }
}

/*
 * $Log: InitLoadBillBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */