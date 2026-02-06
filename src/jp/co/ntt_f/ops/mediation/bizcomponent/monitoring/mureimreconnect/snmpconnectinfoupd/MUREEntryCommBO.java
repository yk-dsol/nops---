package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.snmpconnectinfoupd;

import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] センタ接続装置収容通信サーバ共通情報ビジネスオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2017/07/10 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 榎本 只広
 * @author 2017/07/10 陳 ろ III-V1-5-1 変更。
 */
final class MUREEntryCommBO  implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MUREEntryCommBO.java,v 1.2 2017/07/10 04:42:01 chin Exp $";

    /**
     * ビルＩＤです。
     */
    private String billId;

    /**
     * サーバ管理ＩＤです。
     */
    private long servermId;

    /**
     * サーバグループ番号です。
     */
    private int serverGrpNo;

    // III-V1-5-1 追加行
    /**
     * サーバの東西OPC識別CDです。
     */
    private int opcSbtCd;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public MUREEntryCommBO() {
    }

    /**
     * <p>[概 要] ビルＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ビルＩＤ。
     */
    public String getBillId() {
        return billId;
    }

    /**
     * <p>[概 要] サーバグループ番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバグループ番号。
     */
    public int getServerGrpNo() {
        return serverGrpNo;
    }

    /**
     * <p>[概 要] サーバ管理ＩＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サーバ管理ＩＤ
     */
    public long getServermId() {
        return servermId;
    }

    // III-V1-5-1 追加開始
    /**
     * <p>[概 要] サーバの東西OPC識別CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/07/10 III-V1-5-1 新規。</p>
     * @return サーバの東西OPC識別CD
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }
    // III-V1-5-1 追加終了

    /**
     * <p>[概 要] ビルＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newBillId ビルＩＤ。
     */
    public void setBillId(String newBillId) {
        billId = newBillId;
    }

    /**
     * <p>[概 要] サーバグループ番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServerGrpNo サーバグループ番号。
     */
    public void setServerGrpNo(int newServerGrpNo) {
        serverGrpNo = newServerGrpNo;
    }

    /**
     * <p>[概 要] サーバ管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newServermId サーバ管理ＩＤ
     */
    public void setServermId(long newServermId) {
        servermId = newServermId;
    }

    // III-V1-5-1 追加開始
    /**
     * <p>[概 要] サーバの東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/07/10 III-V1-5-1 新規。</p>
     * @param newOpcSbtCd サーバの東西OPC識別CD
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        opcSbtCd = newOpcSbtCd;
    }
    // III-V1-5-1 追加終了

    /**
     * <p>[概 要] オブジェクトの文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/07/10 III-V1-5-1 変更。</p>
     * @return このオブジェクトの文字列表現
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append("billId = [");
        sb.append(billId);
        sb.append("]");

        sb.append("serverGrpNo = [");
        sb.append(serverGrpNo);
        sb.append("]");

        sb.append("servermId = [");
        sb.append(servermId);
        sb.append("]");

        // III-V1-5-1 追加開始
        sb.append("opcSbtCd = [");
        sb.append(opcSbtCd);
        sb.append("]");
        // III-V1-5-1 追加終了

        return new String(sb);

    }

}

/*
 * $Log: MUREEntryCommBO.java,v $
 * Revision 1.2  2017/07/10 04:42:01  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
