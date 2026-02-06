package jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo;

import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.nttcom.raspberry.common.connection.IBusinessObject;

/**
 * <p>[概 要] 災対・情報・お客様監視端末情報を格納します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2009/10/5 故障管理ID:0000634 対応。</p>
 * <p>Copyright(c) 2005,2009 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2009/10/5 阿部 雄太 故障管理ID:0000634 対応
 * @see IBusinessObject
 */
// 故障管理ID:0000634 変更開始
//public final class MesrTerminalBO implements IBusinessObject {
public final class MesrTerminalBO implements IBusinessObject, ITerminalInfoBO {
// 故障管理ID:0000634 変更終了

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MesrTerminalBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 当クラスを取得するキーです。
     */
    public static final String MESR_TERMINAL = "MESR_TERMINAL";

    /**
     * 端末管理ＩＤです。
     */
    private String termId;

    /**
     * ユーザ区分コードです。
     */
    private int userKbnCd = NullValueConstants.INT_NULL;

    /**
     * DBリンク名称です。
     */
    private String dbLinkNm = null;

    /**
     * DBリンク名称(登録用)です。
     */
    private String dbLinkNmInsert = null;

    /**
     * 資産管理会社識別です。
     */
    private int sisnkaiSbt = NullValueConstants.INT_NULL;

    /**
     * 設定状況CDです。
     */
    private int setteiCd = NullValueConstants.INT_NULL;

    // 故障管理ID:0000634 追加開始
    /**
     * サービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;
    // 故障管理ID:0000634 追加終了

    /**
     * 東西OPC識別CDです。
     */
    private int opcSbtCd = NullValueConstants.INT_NULL;

    /**
     * 全国端末フラグです。
     */
    private boolean allAreasClientFlg = false;

    /**
     * 激甚状態フラグです。
     */
    private boolean svreStatFlg = false;

    /**
     * 更新者IDです。
     */
    private String recUpdateId;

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
     * @param newTermId 端末管理ID
     */
    public void setTermId(String newTermId) {
        termId = newTermId;
    }

    /**
     * <p>[概 要] ユーザ区分コードを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ユーザ区分コード
     */
    public int getUserKbnCd() {
        return userKbnCd;
    }

    /**
     * <p>[概 要] ユーザ区分コードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newUserKbnCd ユーザ区分コード
     */
    public void setUserKbnCd(int newUserKbnCd) {
        this.userKbnCd = newUserKbnCd;
    }

    /**
     * <p>[概 要] DBリンク名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return DBリンク名称
     */
    public String getDbLinkNm() {
        return dbLinkNm;
    }

    /**
     * <p>[概 要] DBリンク名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newDbLinkNm DBリンク名称
     */
    public void setDbLinkNm(String newDbLinkNm) {
        dbLinkNm = newDbLinkNm;
    }

    /**
     * <p>[概 要] 登録用DBリンク名称を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   登録用DBリンク名称
     */
    public String getDbLinkNmInsert() {
        return dbLinkNmInsert;
    }

    /**
     * <p>[概 要] 登録用DBリンク名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newDbLinkNmInsert 登録用DBリンク名称
     */
    public void setDbLinkNmInsert(String newDbLinkNmInsert) {
        dbLinkNmInsert = newDbLinkNmInsert;
    }

    /**
     * <p>[概 要] 資産管理会社識別を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   資産管理会社識別
     */
    public int getSisnkaiSbt() {
        return sisnkaiSbt;
    }

    /**
     * <p>[概 要] 資産管理会社識別を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newSisnkaiSbt 資産管理会社識別
     */
    public void setSisnkaiSbt(int newSisnkaiSbt) {
        sisnkaiSbt = newSisnkaiSbt;
    }


    /**
     * <p>[概 要] 設定状況CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   設定状況CD
     */
    public int getSetteiCd() {
        return setteiCd;
    }

    /**
     * <p>[概 要] 設定状況CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    newSetteiCd 設定状況CD
     */
    public void setSetteiCd(int newSetteiCd) {
        setteiCd = newSetteiCd;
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
     * <p>[概 要] 全国端末フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 全国端末フラグ
     */
    public boolean getAllAreasClientFlg() {
        return allAreasClientFlg;
    }

    /**
     * <p>[概 要] 全国端末フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAllAreasClientFlg 全国端末フラグ
     */
    public void setAllAreasClientFlg(boolean newAllAreasClientFlg) {
        allAreasClientFlg = newAllAreasClientFlg;
    }

    /**
     * <p>[概 要] 激甚状態フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 激甚状態フラグ
     */
    public boolean getSvreStatFlg() {
        return svreStatFlg;
    }

    /**
     * <p>[概 要] 激甚状態フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSvreStatFlg 激甚状態フラグ
     */
    public void setSvreStatFlg(boolean newSvreStatFlg) {
        svreStatFlg = newSvreStatFlg;
    }

    /**
     * <p>[概 要] 更新者IDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 更新者ID
     */
    public String getRecUpdateId() {
        return recUpdateId;
    }

    /**
     * <p>[概 要] 更新者IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newRecUpdateId 更新者ID
     */
    public void setRecUpdateId(String newRecUpdateId) {
        recUpdateId = newRecUpdateId;
    }

    /**
     * <p>[概 要] サービスセンタCDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2009/9/16 故障管理ID:0000634 追加<p>
     * @return サービスセンタCD
     */
    public int getScCd() {
        return scCd;
    }

    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2009/9/16 故障管理ID:0000634 追加<p>
     * @param newScCd サービスセンタCD
     */
    public void setScCd(int newScCd) {
        scCd = newScCd;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();

        sb.append(" termId = ");
        sb.append(termId);
        sb.append(", userKbnCd = ");
        sb.append(userKbnCd);
        sb.append(", dbLinkNm = ");
        sb.append(dbLinkNm);
        sb.append(", dbLinkNmInsert = ");
        sb.append(dbLinkNmInsert);
        sb.append(", sisnkaiSbt = ");
        sb.append(sisnkaiSbt);
        sb.append(", setteiCd = ");
        sb.append(setteiCd);
        sb.append(", opcSbtCd = ");
        sb.append(opcSbtCd);
        sb.append(", allAreasClientFlg = ");
        sb.append(allAreasClientFlg);
        sb.append(", svreStatFlg = ");
        sb.append(svreStatFlg);
        sb.append(", recUpdateId = ");
        sb.append(recUpdateId);
        // 故障管理ID:0000634 追加開始
        sb.append(", scCd = ");
        sb.append(scCd);
        // 故障管理ID:0000634 追加終了

        return sb.toString();
    }
}

/*
 * $Log: MesrTerminalBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */