package jp.co.ntt_f.ops.message.cs.support.supportbasic.common;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;

/**
 * <p>[概 要] 対応基本TBL登録･更新,対応履歴登録・更新用BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/08/01 CWK2-0028MA 対応。
 *            2007/03/21 CW22-0211SI 対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/08/01 内海 淳 CWK2-0028MA 対応
 * @author 2007/03/21 松島 寿 CW22-0211SI 対応
 */
public class SupportEntryResBO extends AbstractCsMessage {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportEntryResBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * エラー内容(正常) です。
     */
    public static final int ERROR_NAIYO_NORMAL = 0;

    /**
     * エラー内容(必須項目不足) です。
     */
    public static final int ERROR_NAIYO_INDISPENSABLE = 1;

    /**
     * エラー内容(激甚中更新不可) です。
     */
    public static final int ERROR_NAIYO_SVRE = 2;

    /**
     * エラー内容(更新権限なし) です。
     */
    public static final int ERROR_NAIYO_UPD_AUTH_NONE = 3;

    /**
     * エラー内容(ＤＢエラー) です。
     */
    public static final int ERROR_NAIYO_DB = 7;

    /**
     * エラー内容(システム異常) です。
     */
    public static final int ERROR_NAIYO_SYSTEM = 8;

    /**
     * エラー内容(該当データなし) です。
     */
    public static final int ERROR_NAIYO_DATA_NONE = 9;

    /**
     * エラー内容です。
     */
    private int errorNaiyo = NullValueConstants.INT_NULL;

    /**
     * 基本登録結果フラグ（履歴のみ追加）です。
     */
    public static final int BASIC_NEW_FLG_OFF = 0;

    /**
     * 基本登録結果フラグ（対応基本追加）です。
     */
    public static final int BASIC_NEW_FLG_ON = 1;

    /**
     * 個別監視フラグです。
     */
    private int kansiFlg = NullValueConstants.INT_NULL;

    /**
     * 基本登録結果フラグです。
     */
    private int basicNewFlg = NullValueConstants.INT_NULL;

    /**
     * 対応番号です。
     */
    private String taiouNo;

    /**
     * 警報種別名称です。
     */
    private String keihousbtNm = null;

    /**
     * 対応分類名称です。
     */
    private String taioubunruiNm = null;

    /**
     * 資産管理会社履歴ID(ビル)です。
     */
    private long sisnkaiBkRid = NullValueConstants.LONG_NULL;

    /**
     * 登録／変更データです。
     */
    private SupportEntryBO entryData = null;

    /**
     * 登録／変更データです。
     */
    private SupportEntryBO wkData = null;

    /**
     * コンボボックスデータです。
     */
    private SupportEntryComboBO comboData = null;

    //CWK2-0028MA 追加開始
    /**
     * 対応基本IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;
    //CWK2-0028MA 追加終了

    //CWK2-0028MA 追加開始
    /**
     * 対応履歴IDです。
     */
    private long taiouRid = NullValueConstants.LONG_NULL;
    //CWK2-0028MA 追加終了

    // CW22-0211SI 追加開始
    /**
     * ダイアログメッセージ種別です。
     */
    private int dialogMessageKind = NullValueConstants.INT_NULL;
    // CW22-0211SI 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportEntryResBO() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピー元のメッセージ
     */
    public SupportEntryResBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 個別監視フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 個別監視フラグ
     */
    public int getKansiFlg() {
        return kansiFlg;
    }

    /**
     * <p>[概 要] 個別監視フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKansiFlg 個別監視フラグ
     */
    public void setKansiFlg(int newKansiFlg) {
        kansiFlg = newKansiFlg;
    }

    /**
     * <p>[概 要] エラー内容を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return エラー内容
     */
    public int getErrorNaiyo() {
        return errorNaiyo;
    }

    /**
     * <p>[概 要] エラー内容の呼び出し元を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value エラー内容の呼び出し元
     */
    public void setErrorNaiyo(int value) {
        errorNaiyo = value;
    }

    /**
     * <p>[概 要] 基本登録結果フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 基本登録結果フラグ
     */
    public int getBasicNewFlg() {
        return basicNewFlg;
    }

    /**
     * <p>[概 要] 基本登録結果フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newFlg 基本登録結果フラグ
     */
    public void setBasicNewFlg(int newFlg) {
        basicNewFlg = newFlg;
    }

    /**
     * <p>[概 要] 対応番号を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応番号
     */
    public String getTaiouNo() {
        return taiouNo;
    }

    /**
     * <p>[概 要] 対応番号を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouNo 対応番号
     */
    public void setTaiouNo(String newTaiouNo) {
        taiouNo = newTaiouNo;
    }

    /**
     * <p>[概 要] 警報種別名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報種別名称
     */
    public String getKeihousbtNm() {
        return keihousbtNm;
    }

    /**
     * <p>[概 要] 警報種別名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihousbtNm 警報種別名称
     */
    public void setKeihousbtNm(String newKeihousbtNm) {
        keihousbtNm = newKeihousbtNm;
    }

    /**
     * <p>[概 要] 対応分類名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応分類名称
     */
    public String getTaioubunruiNm() {
        return taioubunruiNm;
    }

    /**
     * <p>[概 要] 対応分類名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaioubunruiNm 対応分類名称
     */
    public void setTaioubunruiNm(String newTaioubunruiNm) {
        taioubunruiNm = newTaioubunruiNm;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ID(ビル)を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 資産管理会社履歴ID(ビル)
     */
    public long getSisnkaiBkRid() {
        return sisnkaiBkRid;
    }

    /**
     * <p>[概 要] 資産管理会社履歴ID(ビル)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSisnkaiBkRid 資産管理会社履歴ID(ビル)
     */
    public void setSisnkaiBkRid(long newSisnkaiBkRid) {
        sisnkaiBkRid = newSisnkaiBkRid;
    }

    /**
     * <p>[概 要] 登録／変更データを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録／変更データ
     */
    public SupportEntryBO getWkData() {
        return wkData;
    }

    /**
     * <p>[概 要] 登録／変更データを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newWkData 登録／変更データ
     */
    public void setWkData(SupportEntryBO newWkData) {
        wkData = newWkData;
    }

    /**
     * <p>[概 要] 登録／変更データを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 登録／変更データ
     */
    public SupportEntryBO getEntryData() {
        return entryData;
    }

    /**
     * <p>[概 要] 登録／変更データを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEntryData 登録／変更データ
     */
    public void setEntryData(SupportEntryBO newEntryData) {
        entryData = newEntryData;
    }

    /**
     * <p>[概 要] コンボボックスデータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return コンボボックスデータ
     */
    public SupportEntryComboBO getComboData() {
        return comboData;
    }

    /**
     * <p>[概 要] コンボボックスデータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newComboData コンボボックスデータ
     */
    public void setComboData(SupportEntryComboBO newComboData) {
        comboData = newComboData;
    }

    //CWK2-0028MA 追加開始
    /**
     * <p>[概 要] 対応基本IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ID
     */
    public long getTaiouId() {
        return taiouId;
    }
    //CWK2-0028MA 追加終了

    //CWK2-0028MA 追加開始
    /**
     * <p>[概 要] 対応基本IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応基本ID
     */
    public void setTaiouId(long newTaiouId) {
        taiouId = newTaiouId;
    }
    //CWK2-0028MA 追加終了

    //CWK2-0028MA 追加開始
    /**
     * <p>[概 要] 対応履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応履歴ID
     */
    public long getTaiouRid() {
        return taiouRid;
    }
    //CWK2-0028MA 追加終了

    //CWK2-0028MA 追加開始
    /**
     * <p>[概 要] 対応履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouRid 対応履歴ID
     */
    public void setTaiouRid(long newTaiouRid) {
        taiouRid = newTaiouRid;
    }
    //CWK2-0028MA 追加終了

    //CWK2-0028MA 追加開始
    /**
     * <p>[概 要] ダイアログメッセージ種別を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/21 CW22-0211SI 追加。</p>
     * @return ダイアログメッセージ種別
     */
    public int getDialogMessageKind() {
        return dialogMessageKind;
    }

    /**
     * <p>[概 要] ダイアログメッセージ種別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/03/21 CW22-0211SI 追加。</p>
     * @param newDialogMessageKind ダイアログメッセージ種別
     */
    public void setDialogMessageKind(int newDialogMessageKind) {
        dialogMessageKind = newDialogMessageKind;
    }
    //CWK2-0028MA 追加終了

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", errorNaiyo = ");
        sb.append(errorNaiyo);
        sb.append(", kansiFlg = ");
        sb.append(kansiFlg);
        sb.append(", basicNewFlg = ");
        sb.append(basicNewFlg);
        sb.append(", taiouNo = ");
        sb.append(taiouNo);
        sb.append(", keihousbtNm = ");
        sb.append(keihousbtNm);
        sb.append(", taioubunruiNm = ");
        sb.append(taioubunruiNm);
        sb.append(", sisnkaiBkRid = ");
        sb.append(sisnkaiBkRid);
        //CWK2-0028MA 追加開始
        sb.append(", taiouId = ");
        sb.append(taiouId);
        sb.append(", taiouRid = ");
        sb.append(taiouRid);
        //CWK2-0028MA 追加終了
        // CW22-0211SI 追加開始
        sb.append(", dialogMessageKind = ");
        sb.append(dialogMessageKind);
        // CW22-0211SI 追加終了

        return sb.toString();
    }
}

/*
 * $Log: SupportEntryResBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
