package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.commtrblmanage.commtrblmanage;

import java.sql.Timestamp;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 通信異常管理情報（更新用）クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, Oracle JDBC Driver 10.1.0</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鈴木 貞祥
 */
final class CommTrblManageInfoUpdBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommTrblManageInfoUpdBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public CommTrblManageInfoUpdBO() {
        super();
    }

    /**
     * 警報ID。
     */
    private long keihoId;

    /**
     * 発生中警報IDです。
     */
    private long hAKeihoId;

    /**
     * マスク終了日時。
     */
    private Timestamp mskEndDt;

    /**
     * <p>[概 要] 警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報ID
     */
    public long getKeihoId() {
        return keihoId;
    }

    /**
     * <p>[概 要] 警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihoId 警報ID
     */
    public void setKeihoId(long newKeihoId) {
        this.keihoId = newKeihoId;
    }

    /**
     * <p>[概 要] 発生中警報IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 発生中警報ID
     */
    public long getHAKeihoId() {
        return hAKeihoId;
    }

    /**
     * <p>[概 要] 発生中警報IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newHAKeihoId 発生中警報ID
     */
    public void setHAKeihoId(long newHAKeihoId) {
        hAKeihoId = newHAKeihoId;
    }

    /**
     * <p>[概 要] マスク終了日時を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return マスク終了日時
     */
    public Timestamp getMskEndDt() {
        return mskEndDt;
    }

    /**
     * <p>[概 要] マスク終了日時を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMskEndDt マスク終了日時
     */
    public void setMskEndDt(Timestamp newMskEndDt) {
        this.mskEndDt = newMskEndDt;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer(1024);

        // 共通項目系ダンプ
        sb.append("keihoId = ");
        sb.append(keihoId);
        sb.append(", mskEndDt = ");
        sb.append(mskEndDt);

        return sb.toString();
    }
}

/*
 * $Log: CommTrblManageInfoUpdBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
