package jp.co.ntt_f.ops.operation.rmi.equipinfoget;

import jp.co.ntt_f.ops.base.message.rmi.AbstractRmiRequestMessage;

/**
 * <p>[概 要] 運転状態取得開始要求パラメータオブジェクトです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, WebLogic 8.1J</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 藤本 薫
 */
public final class ReqStartOpeStatGet extends AbstractRmiRequestMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: ReqStartOpeStatGet.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * 監視装置 ID です。
     */
    private String sotiId;

    /**
     * 処理番号です。
     */
    private String shoriNo;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public ReqStartOpeStatGet() {
    }

    /**
     * <p>[概 要] 監視装置 ID を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 監視装置 ID
     */
    public String getSotiId() {
        return sotiId;
    }

    /**
     * <p>[概 要] 処理番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 処理番号
     */
    public String getShoriNo() {
        return shoriNo;
    }

    /**
     * <p>[概 要] 監視装置 ID を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSotiId 監視装置 ID
     */
    public void setSotiId(String newSotiId) {
        sotiId = newSotiId;
    }

    /**
     * <p>[概 要] 処理番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newShoriNo 処理番号
     */
    public void setShoriNo(String newShoriNo) {
        shoriNo = newShoriNo;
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
        sb.append(", sotiId = ");
        sb.append(sotiId);
        sb.append(", shoriNo = ");
        sb.append(shoriNo);

        return new String(sb);

    }

}

/*
 * $Log: ReqStartOpeStatGet.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
