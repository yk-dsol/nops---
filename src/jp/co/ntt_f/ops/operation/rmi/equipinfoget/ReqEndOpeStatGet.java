package jp.co.ntt_f.ops.operation.rmi.equipinfoget;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;

/**
 * <p>[概 要] 運転状態取得終了要求パラメータオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class ReqEndOpeStatGet extends AbstractRmiRequestMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqEndOpeStatGet.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 要求管理 ID です。
     */
    private String youkyukId;

    /**
     * 運転状態グループ ID です。
     */
    private String untngId;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReqEndOpeStatGet() {
    }

    /**
     * <p>[概 要] 要求管理 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 要求管理 ID
     */
    public String getYoukyukId() {
        return youkyukId;
    }

    /**
     * <p>[概 要] 運転状態グループ ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 運転状態グループ ID
     */
    public String getUntngId() {
        return untngId;
    }

    /**
     * <p>[概 要] 要求管理 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newYoukyukId 要求管理 ID
     */
    public void setYoukyukId(String newYoukyukId) {
        youkyukId = newYoukyukId;
    }

    /**
     * <p>[概 要] 運転状態グループ ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUntngId 運転状態グループ ID
     */
    public void setUntngId(String newUntngId) {
        untngId = newUntngId;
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

        sb.append(super.toString());
        sb.append(", youkyukId = ");
        sb.append(youkyukId);
        sb.append(", untngId = ");
        sb.append(untngId);

        return new String(sb);

    }

}

/*
 * $Log: ReqEndOpeStatGet.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
