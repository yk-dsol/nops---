package jp.co.ntt_f.ops.message.cs.support.supportbasic.common;

import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportStatusChgAndDelBO;

/**
 * <p>[概 要] 対応情報検索・一覧用用BOです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/4/20  CWK2-0053 SI4 対応。
 *            2006/5/15  CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 対応。
 *            2006/07/26 CWK2-0027MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/4/20 山中 泉 CWK2-0053 SI4 バグ修正
 * @author 2006/5/15 山中 泉 CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 対応
 * @author 2006/07/26 内海 淳 CWK2-0027MA 対応
 */
public class SupportInfoReqBO  extends SComSupportStatusChgAndDelBO {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportInfoReqBO.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 検索モード定数定義（対応情報一覧）です。
     */
    public static final int SEARCH_MODE_BASIC = 1;

    /**
     * 検索モード定数定義（対応監視エリア外一覧）です。
     */
    public static final int SEARCH_MODE_OUTAREA = 2;

    /**
     * 検索モード定数定義（対応検索一覧）です。
     */
    public static final int SEARCH_MODE_SERACH = 3;

    /**
     * 検索モード定数定義（対応情報詳細）です。
     */
    public static final int SEARCH_MODE_DETAIL = 4;

    // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 追加開始
    /**
     * 検索モード定数定義（対応情報一覧の件数取得）です。
     */
    public static final int SEARCH_COUNT_BASIC = 5;

    /**
     * 検索モード定数定義（監視エリア外の件数取得）です。
     */
    public static final int SEARCH_COUNT_OUTAREA = 6;

    /**
     * 検索モード定数定義（対応情報検索一覧の件数取得）です。
     */
    public static final int SEARCH_COUNT_SERACH = 7;
    // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 追加終了

    /**
     * 検索モードです。
     */
    private int searchMode = NullValueConstants.INT_NULL;

    /**
     * 要求種別定数（検索）です。
     */
    public static final int REQ_SBT_SEARCH = 0;

    /**
     * 要求種別定数（対応完了）です。
     */
    public static final int REQ_SBT_TAIOU_END = 1;

    /**
     * 要求種別定数（再対応）です。
     */
    public static final int REQ_SBT_TAIOU_REDO = 2;

    /**
     * 要求種別定数（対応削除）です。
     */
    public static final int REQ_SBT_TAIOU_DEL = 3;

    /**
     * 要求種別定数（記事設定）です。
     */
    public static final int REQ_SBT_TAIOU_KIJI = 4;

    /**
     * 要求種別定数（帳票出力）です。
     */
    public static final int REQ_SBT_OUTPUT = 5;

    /**
     * コンボボックス用検索タイプです（検索しない）。
     */
    public static final String SEARCH_TYPE_OFF = "0";

    /**
     * コンボボックス用検索タイプです（検索する）。
     */
    public static final String SEARCH_TYPE_ON = "1";

    /**
     * 検索種別です。
     */
    private String srchType = null;

    /**
     * 初期表示フラグです。
     */
    private boolean initFlg = true;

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
     * 検索条件ＢＯです。
     */
    private SupportInfoSearchBO searchBo = null;

    /**
     * 激甚状態(サーバ側)です。
     */
    private int srvGekijinFlg = NullValueConstants.INT_NULL;

    // CWK2-0053 SI4 追加開始
    /**
     * 管理単位ＣＤです。
     */
    private int mngunitCd = NullValueConstants.INT_NULL;
    // CWK2-0053 SI4 追加終了

    //CWK2-0027MA 追加開始
    /**
     * ブロック支店CDです。
     */
    private int sitenCd = NullValueConstants.INT_NULL;
    //CWK2-0027MA 追加終了

    //CWK2-0027MA 追加開始
    /**
     * 県域支店CDです。
     */
    private int eigyoCd = NullValueConstants.INT_NULL;
    //CWK2-0027MA 追加終了

    //CWK2-0027MA 追加開始
    /**
     * サービスセンタCDです。
     */
    private int scCd = NullValueConstants.INT_NULL;
    //CWK2-0027MA 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     */
    public SupportInfoReqBO() {
        super();
    }

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param requestMessage コピー元のメッセージ
     */
    public SupportInfoReqBO(AbstractCsMessage requestMessage) {
        super(requestMessage);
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
     * <p>[概 要] 検索モードを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索モード
     */
    public int getSearchMode() {
        return searchMode;
    }

    /**
     * <p>[概 要] 検索モードを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSearchMode 検索モード
     */
    public void setSearchMode(int newSearchMode) {
        searchMode = newSearchMode;
    }

    /**
     * <p>[概 要] 検索条件データを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSearchBo 検索条件データ
     */
    public void setSearchBO(SupportInfoSearchBO newSearchBo) {
        searchBo = newSearchBo;
    }

    /**
     * <p>[概 要] 検索条件データを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 検索条件データ
     */
    public SupportInfoSearchBO getSearchBO() {
        return searchBo;
    }

    /**
     * <p>[概 要] 激甚状態(サーバ側)を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 激甚状態(サーバ側)
     */
    public int getSrvGekijinFlg() {
        return srvGekijinFlg;
    }

    /**
     * <p>[概 要] 激甚状態(サーバ側)を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSrvGekijinFlg 激甚状態(サーバ側)
     */
    public void setSrvGekijinFlg(int newSrvGekijinFlg) {
        srvGekijinFlg = newSrvGekijinFlg;
    }

    // CWK2-0053 SI4 追加開始
    /**
     * <p>[概 要] 管理単位ＣＤを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 管理単位ＣＤ
     */
    public int getMngunitCd() {
        return mngunitCd;
    }

    /**
     * <p>[概 要] 管理単位ＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newMngunitCd 管理単位ＣＤ
     */
    public void setMngunitCd(int newMngunitCd) {
        mngunitCd = newMngunitCd;
    }
    // CWK2-0053 SI4 追加終了

    //CWK2-0027MA 追加開始
    /**
     * <p>[概 要] ブロック支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return ブロック支店CD
     */
    public int getSitenCd() {
        return sitenCd;
    }
    //CWK2-0027MA 追加終了

    //CWK2-0027MA 追加開始
    /**
     * <p>[概 要] ブロック支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newSitenCd ブロック支店CD
     */
    public void setSitenCd(int newSitenCd) {
        sitenCd = newSitenCd;
    }
    //CWK2-0027MA 追加終了

    //CWK2-0027MA 追加開始
    /**
     * <p>[概 要] 県域支店CDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 県域支店CD
     */
    public int getEigyoCd() {
        return eigyoCd;
    }
    //CWK2-0027MA 追加終了

    //CWK2-0027MA 追加開始
    /**
     * <p>[概 要] 県域支店CDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newEigyoCd 県域支店CD
     */
    public void setEigyoCd(int newEigyoCd) {
        eigyoCd = newEigyoCd;
    }
    //CWK2-0027MA 追加終了

    //CWK2-0027MA 追加開始
    /**
     * <p>[概 要] サービスセンタCDを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return サービスセンタCD
     */
    public int getScCd() {
        return scCd;
    }
    //CWK2-0027MA 追加終了

    //CWK2-0027MA 追加開始
    /**
     * <p>[概 要] サービスセンタCDを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param newScCd サービスセンタCD
     */
    public void setScCd(int newScCd) {
        scCd = newScCd;
    }
    //CWK2-0027MA 追加終了

    /**
     * <p>[概 要] 本オブジェクトの文字列表現を返却します。</p>
     * <p>[詳 細] クラス内に設定されている情報をダンプします。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列
     */
    public String toString() {

        StringBuffer sb = new StringBuffer();
        sb.append(super.toString());
        sb.append(", srchType = ");
        sb.append(srchType);
        sb.append(", initFlg = ");
        sb.append(initFlg);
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
        // CWK2-0053 SI4 追加開始
        sb.append(", mngunitCd = ");
        sb.append(mngunitCd);
        // CWK2-0053 SI4 追加終了
        // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 追加開始
        sb.append(", searchMode = ");
        sb.append(searchMode);
        sb.append(", srvGekijinFlg = ");
        sb.append(srvGekijinFlg);
        // CWK2-0105 SP, CWK2-0107 SP, CWK2-0108 SP 追加終了
        //CWK2-0027MA 追加開始
        sb.append(", sitenCd = ");
        sb.append(sitenCd);
        sb.append(", eigyoCd = ");
        sb.append(eigyoCd);
        sb.append(", scCd = ");
        sb.append(scCd);
        //CWK2-0027MA 追加終了

        return sb.toString();
    }
}

/*
 * $Log: SupportInfoReqBO.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
