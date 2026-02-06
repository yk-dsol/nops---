package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.equipstatsel;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;


/**
 * <p>[概 要] スナップグループ管理の取得処理実行パラメータです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 */
public class SnapGroupManageSrchBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    static final String rcsid = "$Id: SnapGroupManageSrchBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * スナップグループ管理ＩＤです。
     */
    private long snapGId;

    /**
     * ビルＩＤです。
     */
    private String billId;

    /**
     * ユーザＩＤです。
     */
    private String userId;

    /**
     * スナップ種別です。
     */
    private String snapSbt;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SnapGroupManageSrchBO() {

    }


    /**
     * <p>[概 要] スナップグループ管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スナップグループ管理ＩＤ
     */
    public long getSnapGId() {

        return snapGId;
    }


    /**
     * <p>[概 要] スナップグループ管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSnapGId スナップグループ管理ＩＤ
     */
    public void setSnapGId(long newSnapGId) {

        snapGId = newSnapGId;
    }


    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ
     */
    public String getBillId() {

        return billId;
    }


    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ
     */
    public void setBillId(String newBillId) {

        billId = newBillId;
    }


    /**
     * <p>[概 要] ユーザＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザＩＤ
     */
    public String getUserId() {

        return userId;
    }


    /**
     * <p>[概 要] ユーザＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserId ユーザＩＤ
     */
    public void setUserId(String newUserId) {

        userId = newUserId;
    }


    /**
     * <p>[概 要] スナップ種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return スナップ種別
     */
    public String getSnapSbt() {

        return snapSbt;
    }


    /**
     * <p>[概 要] スナップ種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSnapSbt スナップ種別
     */
    public void setSnapSbt(String newSnapSbt) {

        snapSbt = newSnapSbt;
    }


    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] "name = value, name = value, ..." の書式で全てのパラメータの内容を
     *            書式編集した文字列を返します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        // スナップグループ管理ＩＤ
        sb.append("snapGId = ");
        sb.append(snapGId);
        // ビルＩＤ
        sb.append(", billId = ");
        sb.append(billId);
        // ユーザＩＤ
        sb.append(", userId = ");
        sb.append(userId);
        // スナップ種別
        sb.append(", snapSbt = ");
        sb.append(snapSbt);

        return new String(sb);
    }
}


/*
 * $Log: SnapGroupManageSrchBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */