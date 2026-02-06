package jp.co.ntt_f.ops.message.cs.support.supportbasic.common;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.AbstractSupportRequestMsgBO;

/**
 * <p>[概 要] 対応基本TBL登録･更新,対応履歴登録・更新用BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] v2_2-50 変更。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝
 * @author 2007/01/17 田中 正晃 v2_2-50 変更
 */
public class SupportEntryReqBO extends AbstractSupportRequestMsgBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportEntryReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 呼び出し元(システム自動発行) です。
     */
    public static final int CALL_ORIGIN_SYSTEM = 1;

    /**
     * 呼び出し元(警報画面、イベント履歴) です。
     */
    public static final int CALL_ORIGIN_EVENT = 2;

    /**
     * 呼び出し元(個別入力) です。
     */
    public static final int CALL_ORIGIN_INDIVIDUAL = 3;

    /**
     * 呼び出し元(履歴画面) です。
     */
    public static final int CALL_ORIGIN_TAIOU_R = 4;

    /**
     * 共通クラスの呼び出し元です。
     */
    private int callOrigin = NullValueConstants.INT_NULL;

    /**
     * 対応情報要求種別CDです。
     */
    private int reqSbtCd = NullValueConstants.INT_NULL;

    /**
     * コンボボックス用検索タイプです（検索しない）。
     */
    public static final String SEARCH_TYPE_OFF = "0";

    /**
     * コンボボックス用検索タイプです（検索します、タイプ１）。
     */
    public static final String SEARCH_TYPE_ON = "1";

    /**
     * コンボボックス用検索タイプです（検索します、タイプ２）。
     */
    public static final String SEARCH_TYPE_ON2 = "2";

    /**
     * 検索種別です。
     */
    private String srchType = null;

    /**
     * 初期表示フラグです。
     */
    private boolean initFlg = true;

    /**
     * 対応基本IDです。
     */
    private long taiouId = NullValueConstants.LONG_NULL;

    /**
     * 警報IDです。
     */
    private long keihoId = NullValueConstants.LONG_NULL;

    /**
     * 対応履歴IDです。
     */
    private long taiouRid = NullValueConstants.LONG_NULL;

    /**
     * 個別監視フラグです。
     */
    private int kansiFlg = NullValueConstants.INT_NULL;

    /**
     * 激甚状態です。
     */
    private int gekijinFlg = NullValueConstants.INT_NULL;

    /**
     * ブロック支店存在フラグです。
     */
    private int sitenFlg = NullValueConstants.INT_NULL;

    /**
     * 業拡用監視フラグです。
     */
    private int gykknsFlg = NullValueConstants.INT_NULL;

    /**
     * 全国フラグです（基本監視エリアの場合のみ指定可）。
     */
    private boolean allOpcFlg = false;

    /**
     * 警報内容名称です。
     */
    private String keihouNm = null;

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

    // v2_2-50 追加開始
    /**
     * ＳＣ再引継ぎデータです。
     */
    private SupportEntryBO[] scData = null;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportEntryReqBO() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピー元のメッセージ
     */
    public SupportEntryReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
    }

    /**
     * <p>[概 要] 共通クラスの呼び出し元を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 共通クラスの呼び出し元
     */
    public int getCallOrigin() {
        return callOrigin;
    }

    /**
     * <p>[概 要] 共通クラスの呼び出し元を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 共通クラスの呼び出し元
     */
    public void setCallOrigin(int value) {
        callOrigin = value;
    }

    /**
     * <p>[概 要] 対応情報要求種別CDを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応情報要求種別CD
     */
    public int getReqSbtCd() {
        return reqSbtCd;
    }

    /**
     * <p>[概 要] 対応情報要求種別CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 対応情報要求種別CD
     */
    public void setReqSbtCd(int value) {
        reqSbtCd = value;
    }

    /**
     * <p>[概 要] 検索タイプを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索タイプ
     */
    public String getSrchType() {
        return srchType;
    }

    /**
     * <p>[概 要] 検索タイプを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSrchType 検索タイプ
     */
    public void setSrchType(String newSrchType) {
        srchType = newSrchType;
    }

    /**
     * <p>[概 要] 初期表示フラグを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 初期表示フラグ
     */
    public boolean getInitFlg() {
        return initFlg;
    }

    /**
     * <p>[概 要] 初期表示フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param value 初期表示フラグ
     */
    public void setInitFlg(boolean value) {
        initFlg = value;
    }

    /**
     * <p>[概 要] 対応基本IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応基本ID
     */
    public long getTaiouId() {
        return taiouId;
    }

    /**
     * <p>[概 要] 対応基本IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouId 対応基本ID
     */
    public void setTaiouId(long newTaiouId) {
        taiouId = newTaiouId;
    }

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
        keihoId = newKeihoId;
    }

    /**
     * <p>[概 要] 対応履歴IDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 対応履歴ID
     */
    public long getTaiouRid() {
        return taiouRid;
    }

    /**
     * <p>[概 要] 対応履歴IDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newTaiouRid 対応履歴ID
     */
    public void setTaiouRid(long newTaiouRid) {
        taiouRid = newTaiouRid;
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
     * <p>[概 要] 業拡用監視フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 業拡用監視フラグ
     */
    public int getGykknsFlg() {
        return gykknsFlg;
    }

    /**
     * <p>[概 要] 業拡用監視フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGykknsFlg 業拡用監視フラグ
     */
    public void setGykknsFlg(int newGykknsFlg) {
        gykknsFlg = newGykknsFlg;
    }

    /**
     * <p>[概 要] 激甚状態を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 激甚状態
     */
    public int getGekijinFlg() {
        return gekijinFlg;
    }

    /**
     * <p>[概 要] 激甚状態を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newGekijinFlg 激甚状態
     */
    public void setGekijinFlg(int newGekijinFlg) {
        gekijinFlg = newGekijinFlg;
    }

    /**
     * <p>[概 要] ブロック支店存在フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店存在フラグ
     */
    public int getSitenFlg() {
        return sitenFlg;
    }

    /**
     * <p>[概 要] ブロック支店存在フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenFlg ブロック支店存在フラグ
     */
    public void setSitenFlg(int newSitenFlg) {
        sitenFlg = newSitenFlg;
    }

    /**
     * <p>[概 要] 全国フラグを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 全国フラグ
     */
    public boolean isAllOpcFlg() {
        return allOpcFlg;
    }
    /**
     * <p>[概 要] 全国フラグを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newAllOpcFlg 全国フラグ
     */
    public void setAllOpcFlg(boolean newAllOpcFlg) {
        allOpcFlg = newAllOpcFlg;
    }

    /**
     * <p>[概 要] 警報内容名称を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 警報内容名称
     */
    public String getKeihouNm() {
        return keihouNm;
    }

    /**
     * <p>[概 要] 警報内容名称を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newKeihouNm 警報内容名称
     */
    public void setKeihouNm(String newKeihouNm) {
        keihouNm = newKeihouNm;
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
     * <p>[概 要] ＳＣ再引継ぎデータを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-50追加
     * @return ＳＣ再引継ぎデータ
     */
    public SupportEntryBO[] getScData() {
        return scData;
    }

    /**
     * <p>[概 要] ＳＣ再引継ぎデータを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-50追加
     * @param newScData ＳＣ再引継ぎデータ
     */
    public void setScData(SupportEntryBO[] newScData) {
        scData = newScData;
    }

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", reqSbtCd = ");
        sb.append(reqSbtCd);
        sb.append(", callOrigin = ");
        sb.append(callOrigin);
        sb.append(", srchType = ");
        sb.append(srchType);
        sb.append(", initFlg = ");
        sb.append(initFlg);
        sb.append(", taiouId = ");
        sb.append(taiouId);
        sb.append(", keihoId = ");
        sb.append(keihoId);
        sb.append(", taiouRid = ");
        sb.append(taiouRid);
        sb.append(", kansiFlg = ");
        sb.append(kansiFlg);
        sb.append(", gekijinFlg = ");
        sb.append(gekijinFlg);
        sb.append(", sitenFlg = ");
        sb.append(sitenFlg);
        sb.append(", gykknsFlg = ");
        sb.append(gykknsFlg);
        sb.append(", allOpcFlg = ");
        sb.append(allOpcFlg);
        sb.append(", keihouNm = ");
        sb.append(keihouNm);
        sb.append(", keihousbtNm = ");
        sb.append(keihousbtNm);
        sb.append(", taioubunruiNm = ");
        sb.append(taioubunruiNm);
        sb.append(", sisnkaiBkRid = ");
        sb.append(sisnkaiBkRid);
        sb.append(", entryData = ");
        sb.append(entryData);
        // v2_2-50追加開始
        sb.append(", scData = ");
        sb.append(scData);
        // v2_2-50追加終了

        return sb.toString();
    }
}

/*
 * $Log: SupportEntryReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
