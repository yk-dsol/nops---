package jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo;

// CWK2-0169MA 追加行
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;
// CWK2-0169MA 削除行
//import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] ロックデータ格納クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/9/7 CWK2-0169MA 機能改善。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/9/7 西田 淳 CWK2-0169MA 機能改善
 * @see IBusinessObject
 */
public final class LockTermBO implements IBusinessObject {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: LockTermBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 当クラスを取得するキーです。
     */
    public static final String LOCK_INFO = "LOCK_INFO";
// CWK2-0169MA 追加開始
    /**
     * ユーザ区分ＣＤ全部です。
     */
    public static final int[] ALL_USERKBN_CD = new int[]{
            UserDivCdConstants.MONITORING_TERMINAL_USER,
            UserDivCdConstants.REGULATION_TERMINAL_USER,
            UserDivCdConstants.RESCUE_TERMINAL_USER,
            UserDivCdConstants.INFO_TERMINAL_USER,
            UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER,
            UserDivCdConstants.CUSTOMER_USER
    };
// CWK2-0169MA 追加終了
// CWK2-0169MA 削除開始
//    /**
//     * 排他ロックを表します。
//     */
//    public static final int LOCK_EXCLUSIVE = 1;
//
//    /**
//     * 行共有ロックを表します。
//     */
//    public static final int LOCK_ROW_SHARE = 2;
//
//    /**
//     * ロックモード区分CDです。
//     */
//    private int lockModeKbnCd = NullValueConstants.INT_NULL;
// CWK2-0169MA 削除終了
// CWK2-0169MA 追加開始
    /**
     * 端末管理ＩＤです。
     */
    private String termId = null;

    /**
     * ユーザ区分ＣＤです。
     */
    private int[] userkbnCd = new int[]{};

    /**
     * DBLink使用フラグです。
     */
    private boolean dbLinkUseFlg = false;

    /**
     * DBLink異常フラグです。
     */
    private boolean dbLinkErrorFlg = false;

    /**
     * 検索結果取得フラグです。
     */
    private boolean resultFlg = false;
// CWK2-0169MA 追加終了
    /**
     * 対向センタロックフラグです。
     */
    private boolean reverseLockFlg = false;
// CWK2-0169MA 削除開始
//    /**
//     * <p>[概 要] ロックモード区分CDを取得します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @return ロックモード区分CD
//     */
//    public int getLockModeKbnCd() {
//        return lockModeKbnCd;
//    }
//
//    /**
//     * <p>[概 要] ロックモード区分CDを設定します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param newLockModeKbnCd ロックモード区分CD
//     */
//    public void setLockModeKbnCd(int newLockModeKbnCd) {
//        lockModeKbnCd = newLockModeKbnCd;
//    }
// CWK2-0169MA 削除終了
// CWK2-0169MA 追加開始
    /**
     * 対向センタ処理継続フラグです。
     */
    private boolean continueFlg;


    /**
     * <p>[概 要] 端末管理ＩＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 端末管理ＩＤ
     */
    public String getTermId() {
        return termId;
    }

    /**
     * <p>[概 要] 端末管理ＩＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTermId 端末管理ＩＤ
     */
    public void setTermId(String newTermId) {
        termId = newTermId;
    }

    /**
     * <p>[概 要] ユーザ区分ＣＤを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ区分ＣＤ
     */
    public int[] getUserkbnCd() {
        return userkbnCd;
    }

    /**
     * <p>[概 要] ユーザ区分ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserkbnCd ユーザ区分ＣＤ
     */
    public void setUserkbnCd(int[] newUserkbnCd) {
        userkbnCd = newUserkbnCd;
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
     * <p>[概 要] DBLink異常フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DBLink異常フラグ
     */
    public boolean getDbLinkErrorFlg() {
        return dbLinkErrorFlg;
    }

    /**
     * <p>[概 要] DBLink異常フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDbLinkErrorFlg DBLink異常フラグ
     */
    public void setDbLinkErrorFlg(boolean newDbLinkErrorFlg) {
        dbLinkErrorFlg = newDbLinkErrorFlg;
    }

    /**
     * <p>[概 要] 検索結果取得フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索結果取得フラグ
     */
    public boolean getResultFlg() {
        return resultFlg;
    }

    /**
     * <p>[概 要] 検索結果取得フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newResultFlg 検索結果取得フラグ
     */
    public void setResultFlg(boolean newResultFlg) {
        resultFlg = newResultFlg;
    }
// CWK2-0169MA 追加終了

    /**
     * <p>[概 要] 対向センタロックフラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対向センタロックフラグ
     */
    public boolean getReverseLockFlg() {
        return reverseLockFlg;
    }

    /**
     * <p>[概 要] 対向センタロックフラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newReverseLockFlg 対向センタロックフラグ
     */
    public void setReverseLockFlg(boolean newReverseLockFlg) {
        reverseLockFlg = newReverseLockFlg;
    }

    /**
     * <p>[概 要] 対向センタ処理継続フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対向センタ処理継続フラグ
     */
    public boolean getContinueFlg() {
        return continueFlg;
    }

    /**
     * <p>[概 要] 対向センタ処理継続フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newContinueFlg 対向センタ処理継続フラグ
     */
    public void setContinueFlg(boolean newContinueFlg) {
        continueFlg = newContinueFlg;
    }


    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

// CWK2-0169MA 削除開始
//        sb.append("lockModeKbnCd = ");
//        sb.append(lockModeKbnCd);
// CWK2-0169MA 削除終了
// CWK2-0169MA 追加開始
        sb.append("termId = ");
        sb.append(termId);
        sb.append(", userkbnCd = ");
        if (userkbnCd == null) {
            sb.append(userkbnCd);
        } else {
            sb.append("[");
            for (int i = 0; i < userkbnCd.length; i++) {
                if (i == 0) {
                    sb.append(userkbnCd[i]);
                } else {
                    sb.append(", " + userkbnCd[i]);
                }
            }
            sb.append("]");
        }
        sb.append(", resultFlg = ");
        sb.append(resultFlg);
        sb.append(", dbLinkUseFlg = ");
        sb.append(dbLinkUseFlg);
        sb.append(", dbLinkErrorFlg = ");
        sb.append(dbLinkErrorFlg);
// CWK2-0169MA 追加終了
        sb.append(", reverseLockFlg = ");
        sb.append(reverseLockFlg);
// CWK2-0169MA 追加開始
        sb.append(", continueFlg = ");
        sb.append(continueFlg);
// CWK2-0169MA 追加終了

        return sb.toString();
    }
}

/*
 * $Log: LockTermBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */