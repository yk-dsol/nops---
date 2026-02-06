package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.ctrlexclus;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 統制排他機能パラメータクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/6/13 CWK2-0126PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 笹本 雅也
 * @author 2006/6/13 戸谷 孝太郎 CWK2-0126PT2 バグ修正
 * @see IBusinessObject
 */
public final class CtrlExclusBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CtrlExclusBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 当クラスを取得するキーです。
     */
    public static final String CTRLEXCLUS = "CTRLEXCLUS";

    /**
     * 取得処理を示すキーです。
     */
    public static final int GETPROC = 1;

    /**
     * 開放処理を示すキーです。
     */
    public static final int CANCELPROC = 2;

    /**
     * 処理CDです。
     */
    private int procCd;

    /**
     * 画面/機能CDです。
     */
    private int gamenCd;

    /**
     * 東西OPC識別CD。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * 端末管理IDです。
     */
    private String termId;

    //CWK2-0126PT2 修正開始
    ///**
    // * 使用するDBLINK名です。
    // */
    //private String dblinkNm;
    //CWK2-0126PT2 修正終了

    /**
     * 排他管理結果です。
     */
    private boolean ctrlexclusFlg;

    /**
     * レコード更新者です。
     */
    private String recUpdateId;

    //CWK2-0126PT2 修正開始
    /**
     * 対向センタアクセス有無フラグです。
     */
    private boolean reverseOpcAccessFlg = false;
    //CWK2-0126PT2 修正終了

    /**
    * <p>[概 要] コンストラクタです。</p>
    * <p>[詳 細] this(<code>null</code>) へ処理を委譲します。</p>
    * <p>[備 考] 特にありません。</p>
    */
   public CtrlExclusBO() {
       super();
   }

    /**
     * <p>[概 要] 処理CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面/機能CD
     */
    public int getProcCd() {
        return procCd;
    }

    /**
     * <p>[概 要] 処理CDを設定します。</p>
     * <p>[詳 細] 1: 取得 2: 削除 です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newprocCd 画面/機能CD
     */
    public void setProcCd(int newprocCd) {
        procCd = newprocCd;
    }

    /**
     * <p>[概 要] 画面/機能CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 画面/機能CD
     */
    public int getGamenCd() {
        return gamenCd;
    }

    /**
     * <p>[概 要] 画面/機能CDを設定します。</p>
     * <p>[詳 細] 1: 監視端末 2: お客様端末 です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newgamenCd 画面/機能CD
     */
    public void setGamenCd(int newgamenCd) {
        gamenCd = newgamenCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 東西OPC識別CD
     */
    public int getOpcSbtCd() {
        return opcSbtCd;
    }

    /**
     * <p>[概 要] 東西OPC識別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newOpcSbtCd 東西OPC識別CD
     */
    public void setOpcSbtCd(int newOpcSbtCd) {
        this.opcSbtCd = newOpcSbtCd;
    }

    /**
     * <p>[概 要] 端末管理IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理ID
     */
    public String getTermId() {
        return termId;
    }

    /**
     * <p>[概 要] 端末管理IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newtermId 端末管理ID
     */
    public void setTermId(String newtermId) {
        termId = newtermId;
    }

    //CWK2-0126PT2 修正開始
//    /**
//     * <p>[概 要] DBLink名を取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return DBLink名
//     */
//    public String getDblinkNm() {
//        return dblinkNm;
//    }
//
//    /**
//     * <p>[概 要] DBLink名を設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newdblinkNm DBLink名
//     */
//    public void setDblinkNm(String newdblinkNm) {
//        dblinkNm = newdblinkNm;
//    }
    //CWK2-0126PT2 修正終了

    /**
     * <p>[概 要] 排他設定結果フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DBLink名
     */
    public boolean getCtrlExclusFlg() {
        return ctrlexclusFlg;
    }

    /**
     * <p>[概 要] 排他設定結果フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newctrlexclusFlg 排他処理結果フラグ
     */
    public void setCtrlExclusFlg(boolean newctrlexclusFlg) {
        ctrlexclusFlg = newctrlexclusFlg;
    }

    /**
     * <p>[概 要] レコード更新者を取得します。</p>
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

    //CWK2-0126PT2 修正開始
    /**
     * <p>[概 要] 対向センタアクセス有無フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対向センタアクセス有無フラグ
     */
    public boolean getReverseOpcAccessFlg() {
        return reverseOpcAccessFlg;
    }

    /**
     * <p>[概 要] 対向センタアクセス有無フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReverseOpcAccessFlg 対向センタアクセス有無フラグ
     */
    public void setReverseOpcAccessFlg(boolean newReverseOpcAccessFlg) {
        reverseOpcAccessFlg = newReverseOpcAccessFlg;
    }
    //CWK2-0126PT2 修正終了

    /**
     * <p>[概 要] 保持情報を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 保持情報
     */
    public String toString() {

        StringBuffer sb = new StringBuffer("");

        sb.append("procCd = ");
        sb.append(procCd);
        sb.append(", gamenCd = ");
        sb.append(gamenCd);
        sb.append(", termId = ");
        sb.append(termId);
        sb.append(", opcSbtCd = ");
        sb.append(opcSbtCd);
        //CWK2-0126PT2 修正開始
        //sb.append(", dblinkNm = ");
        //sb.append(dblinkNm);
        //CWK2-0126PT2 修正終了
        sb.append(", ctrlexclusFlg = ");
        sb.append(ctrlexclusFlg);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);
        //CWK2-0126PT2 修正開始
        sb.append(", reverseOpcAccessFlg = ");
        sb.append(reverseOpcAccessFlg);
        //CWK2-0126PT2 修正終了

        return sb.toString();
    }
}

/*
 * $Log: CtrlExclusBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */