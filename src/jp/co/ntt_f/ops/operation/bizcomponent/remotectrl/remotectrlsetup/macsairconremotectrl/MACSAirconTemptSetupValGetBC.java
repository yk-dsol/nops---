package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.macsairconremotectrl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.UketukeCdConstants;
//CWK2-0083 SP 追加開始
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.CtrlReqStatGroup;
//CWK2-0083 SP 追加終了
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.DaihyoOndoGroup;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.ITemptSetupValGetInfo;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.MACSAirconCtrlOpeStatRsltGroup;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.macsairconremotectrl.UnitSetupStatGroup;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] ＭＡＣＳ空調温度設定値取得処理ビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/04/05 CWK2-0064 SI4 対応。
              2006/05/19 梅崎 聡 CWK2-0083 SP 対応。
              2006/06/06 梅崎 聡 CWK2-0095 PT2 対応。
              2006/08/18 瀧宮 善正 CWK2-0041 MA 対応。
              2006/09/14 瀧宮 善正 CWK2-0174 PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 中嶋 崇明
 * @author 2006/04/05 梅崎 聡 CWK2-0064 SI4 バグ修正
 * @author 2006/05/19 梅崎 聡 CWK2-0083 SP 故障対応
 * @author 2006/06/06 梅崎 聡 CWK2-0095 PT2 故障対応
 * @author 2006/08/18 瀧宮 善正 CWK2-0041 MA 故障対応
 * @author 2006/09/14 瀧宮 善正 CWK2-0174PT2 故障対応
 */
public final class MACSAirconTemptSetupValGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MACSAirconTemptSetupValGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "ＭＡＣＳ空調遠隔制御";

    /**
     * 取得データ無しの場合に出力する画面用メッセージIDです。
     */
    public static final String TEMPT_NODATA_MESSAGE = "CZ00019";

    /**
     * 代表点温度無しの場合に出力する画面用メッセージIDです。
     */
    public static final String TEMPT_UNDEFINE_MESSAGE = "CD04008";

    /**
     * 異常により制御が実行できない場合に出力する画面用メッセージＩＤです。
     */
    public static final String SOTI_ABNORMAl_ERROR = "CD04012";

    /**
     * ＭＵＲＥ通信異常により制御できない場合に出力する画面用メッセージＩＤです。
     */
    private static final String REQUEST_EQUIPCTRL_WARNING = "CD04018";

    /**
     * 代表点温度が取得できない場合に出力する文字列です。
     */
    private static final String TEMPT_UNDEFINE = "　　－　　";

    /**
     * ゾーン結果が正常の場合に出力する文字列です。
     */
    private static final String ZONE_KEKKA_NORMAL = "";

    /**
     * 結果が正常の場合に出力する文字列です。
     */
    private static final String KEKKA_OK = "0";

    /**
     * 結果が異常の場合に出力する文字列です。
     */
    private static final String KEKKA_NG = "1";

    // CWK2-0083 SP 追加開始
    /**
     * 結果が要求中の場合に出力する文字列です。
     */
    private static final String KEKKA_REQ = "2";
    // CWK2-0083 SP 追加終了

    /**
     * 半角→全角のコードの差です。
     */
    private static final int CHAR_OFFSET = 65248;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(MACSAirconTemptSetupValGetBC.class);


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンポネントコンテキスト
     */
    public MACSAirconTemptSetupValGetBC(BusinessComponentContext context) {

        super(context);
    }


    //--------------------------------------------------------------------------
    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        ReqMACSAirconTemptSetupValGetParamBO reqBO =
            (ReqMACSAirconTemptSetupValGetParamBO)
            context.get(ReqMACSAirconTemptSetupValGetParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("ＭＡＣＳ空調温度設定値取得処理（開始）");
            MHH.debug(reqBO.toString());
        }
    }


    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        ReplyMACSAirconTemptSetupValGetParamBO replyBO =
            (ReplyMACSAirconTemptSetupValGetParamBO)
            context.get(ReplyMACSAirconTemptSetupValGetParamBO.PARAM_KEY);

        if (MHH.isDebug()) {
            MHH.debug("ＭＡＣＳ空調温度設定値取得処理（終了）");
            MHH.debug(replyBO.toString());
        }
    }


    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // DBコネクション
        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);
        // 共通パラメータ（要求）
        AbstractMACSAirconRemoteCtrlComponentReqParamBO reqCommonBO =
            (AbstractMACSAirconRemoteCtrlComponentReqParamBO)
            context.get(ReqMACSAirconTemptSetupValGetParamBO.PARAM_KEY);
        // 共通パラメータ（応答）
        AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO =
            (AbstractMACSAirconRemoteCtrlComponentReplyParamBO)
            context.get(ReplyMACSAirconTemptSetupValGetParamBO.PARAM_KEY);
        // 個別パラメータ（要求）
        ReqMACSAirconTemptSetupValGetParamBO reqBO =
            (ReqMACSAirconTemptSetupValGetParamBO)
            context.get(ReqMACSAirconTemptSetupValGetParamBO.PARAM_KEY);
        // 個別パラメータ（応答）
        ReplyMACSAirconTemptSetupValGetParamBO replyBO =
            (ReplyMACSAirconTemptSetupValGetParamBO)
            context.get(ReplyMACSAirconTemptSetupValGetParamBO.PARAM_KEY);

        // CWK2-0083 SP 追加開始
        ReplyMACSAirconScrInitDispParamBO macsAirconScrInitDispParamBO =
            (ReplyMACSAirconScrInitDispParamBO)
            context.get(ReplyMACSAirconScrInitDispParamBO.PARAM_KEY);
        // CWK2-0083 SP 追加終了

        // ユーザID
        String userId = reqCommonBO.getUserId();
        // 温度情報グループID
        long ondgId = reqBO.getOndgId();

        // 温度設定値情報の取得格納オブジェクト
        TemptSetupValInfoGetBO temptSetupValInfoGetBO = new TemptSetupValInfoGetBO();
        // 温度情報グループID
        temptSetupValInfoGetBO.setOndgId(ondgId);

        try {
            // 温度設定値情報の取得 ⇒ 設定
            this.setTemptSetupValInfo(conn, userId, temptSetupValInfoGetBO,
                            replyCommonBO, replyBO);
        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // ＭＡＣＳ空調遠隔制御結果の取得格納オブジェクト
        MACSAirconRemoteCtrlResultGetBO remoteCtrlResultGetBO
                = new MACSAirconRemoteCtrlResultGetBO();
        // 監視装置ID
        remoteCtrlResultGetBO.setSotiId(reqBO.getSotiId());
        // 制御区分（温度取得）
        remoteCtrlResultGetBO.setContlKbn(ContlKbnCdConstants.TEMPT_CHANGE);

        try {
            // ＭＡＣＳ空調遠隔制御結果の取得 ⇒ 設定
            // CWK2-0083 SP 修正開始
//          this.setMACSAirconRemoteCtrlOpeStatResult(conn, userId,
//                  remoteCtrlResultGetBO, replyCommonBO, replyBO);
            this.setMACSAirconRemoteCtrlOpeStatResult(conn, userId,
                    remoteCtrlResultGetBO, replyCommonBO, replyBO,
                    macsAirconScrInitDispParamBO);
            // CWK2-0083 SP 修正終了

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        // 共通パラメータ（応答）に処理結果"正常"を設定
        replyCommonBO.setProcessResult(ProcessResultConstants.NORMAL);
    }


    /**
     * <p>[概 要] 温度設定値情報を設定します。</p>
     * <p>[詳 細] 温度設定値情報を取得し、応答パラメータに設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param userId ユーザID
     * @param reqBO 温度設定値情報の取得格納オブジェクト
     * @param replyCommonBO 共通パラメータ（応答）
     * @param replyBO 個別パラメータ（応答）
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void setTemptSetupValInfo(DBConnection conn, String userId,
            TemptSetupValInfoGetBO reqBO,
            AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO,
            ReplyMACSAirconTemptSetupValGetParamBO replyBO)
            throws SQLException {

        // CWK2-0064 SI4 修正開始
        boolean zoneNone = false;
        // CWK2-0064 SI4 修正終了

        // 温度設定値情報の取得
        TemptSetupValInfoGetDAO dao = new TemptSetupValInfoGetDAO(userId);
        List resultList = (List) dao.select(conn, reqBO);

        // 取得件数
        if (resultList.size() > 0) {
            // 件数ありの場合
            String prevZoneNo = null;
            boolean unitNoFlg = false;
            List groupList = new ArrayList();
            List daihyoOndGroupList = new ArrayList();
            UnitSetupStatGroup group = null;
            for (int i = 0; i < resultList.size(); i++) {
                TemptSetupValInfoGetBO result = (TemptSetupValInfoGetBO) resultList.get(i);

                // 受付結果CD
                if (result.getUketukeCd() == UketukeCdConstants.ZONE_NONE) {
                    // CWK2-0064 SI4 修正開始
                    zoneNone = true;
                    // CWK2-0064 SI4 修正終了
                    // 結果を破棄
                    continue;
                }

                // CWK2-0064 SI4 修正開始
//              // ＭＵＲＥ無応答の場合
//              if (ErrorCdConstants.MURE_RES_NONE.equals(result.getErrorCd())) {
//                  // ダイアログメッセージＩＤ
//                  replyCommonBO.setDialogMessageId(SOTI_ABNORMAl_ERROR);
//                  // ダイアログメッセージ
//                  replyCommonBO.setDialogMessage(MessageHandlerUtil.getMessage(SOTI_ABNORMAl_ERROR,
//                          new String[]{result.getMessageNyu()}));
//              }
//
//              // ＭＵＲＥ通信異常の場合
//              if (ErrorCdConstants.MURE_COMM_ERROR.equals(result.getErrorCd())) {
//                  // ダイアログメッセージＩＤ
//                  replyCommonBO.setDialogMessageId(REQUEST_EQUIPCTRL_WARNING);
//                  // ダイアログメッセージ
//                  replyCommonBO.setDialogMessage(MessageHandlerUtil.getMessage(REQUEST_EQUIPCTRL_WARNING,
//                          new String[]{result.getMessageNyu()}));
//              }
                if (result.getErrorCd() != null && !"".equals(result.getErrorCd())) {
                    String errorCd = result.getErrorCd();
                    // エラーＣＤ >= ＭＵＲＥ無応答の場合
                    if (errorCd.compareTo(ErrorCdConstants.MURE_RES_NONE) >= 0) {
                        // ダイアログメッセージＩＤ
                        replyCommonBO.setDialogMessageId(SOTI_ABNORMAl_ERROR);
                        // ダイアログメッセージ
                        replyCommonBO.setDialogMessage(MessageHandlerUtil.getMessage(SOTI_ABNORMAl_ERROR,
                                new String[]{result.getMessageNyu()}));
                    } else {
                        // エラーＣＤ != "正常"の場合
                        if (!ErrorCdConstants.NORMAL.equals(result.getErrorCd())) {
                            // ダイアログメッセージＩＤ
                            replyCommonBO.setDialogMessageId(REQUEST_EQUIPCTRL_WARNING);
                            // ダイアログメッセージ
                            replyCommonBO.setDialogMessage(MessageHandlerUtil.getMessage(REQUEST_EQUIPCTRL_WARNING,
                                    new String[]{result.getMessageNyu()}));
                        }
                    }
                }
                // CWK2-0064 SI4 修正終了

                // ユニット番号フラグ
                if (!unitNoFlg) {
                    // （０なし）の場合
                    // エラーCD
                    if (!ErrorCdConstants.NORMAL.equals(result.getErrorCd())) {
                        // （正常）以外の場合
                        // 受付結果CD
                        if (result.getUketukeCd() != UketukeCdConstants.NORMAL) {
                            // （正常）以外の場合
                            // ユニット番号フラグ（０あり）
                            unitNoFlg = true;
                        }
                    }
                }

                // ゾーン番号
                if (!result.getZoneNo().equals(prevZoneNo)) {
                    // ゾーンが変わった場合
                    // 代表点温度情報
                    DaihyoOndoGroup daihyoOndoGroup = new DaihyoOndoGroup();
                    // ゾーン番号
                    daihyoOndoGroup.setZone(result.getZoneNo());
                    // 代表温度
                    if (!unitNoFlg && result.getOndo() != null && !"".equals(result.getOndo().trim())) {
                        // ユニット番号フラグ（０なし）の場合
                        daihyoOndoGroup.setDaihyoOndo(result.getOndo());
                    } else {
                        // 上記以外（０あり）の場合
                        daihyoOndoGroup.setDaihyoOndo(TEMPT_UNDEFINE);
                    }
                    daihyoOndGroupList.add(daihyoOndoGroup);

                    // ゾーン番号を保持
                    prevZoneNo = result.getZoneNo();

                    // ユニット番号フラグ
                    if (unitNoFlg) {
                        // （０あり）の場合
                        group = new UnitSetupStatGroup();
                        // ゾーン結果
                        group.setZoneKekka(result.getErrorCd());
                        // ゾーン番号
                        group.setZoneNo(result.getZoneNo());
                        // 運転モード
                        group.setUntn(result.getUntnCd());
                        // ユニット番号（00）
                        group.setUnitNo("00");
                        // ユニット
                        // CWK2-0095 PT2 修正開始
//                      group.setUnit(toMultiByteChar("No.0"));
                        group.setUnit(toMultiByteChar("No. 0"));
                        // CWK2-0095 PT2 修正終了
                        //CWK2-0041MA 追加開始
                        // 受付結果ＣＤ
                        group.setUketukeCd(result.getUketukeCd());
                        //CWK2-0041MA 追加終了
                        // 状態情報
                        group.setJyotai(result.getJyotai());
                        // 状態情報ＣＤ
                        group.setJyotaiCd(result.getJyotaiCd());
                        // 吸込温度設定値
                        group.setOndoSetS(result.getOndoSetS());
                        // 吹出温度設定値
                        group.setOndoSetH(result.getOndoSetH());
                    }
                }

                // ユニット番号フラグ
                if (!unitNoFlg) {
                    // （０なし）の場合
                    group = new UnitSetupStatGroup();
                }

                // ユニット番号(左ゼロ削除)
                String unitNo = String.valueOf(Integer.parseInt(result.getUnitNo()));

                // ゾーン結果
                if (ErrorCdConstants.NORMAL.equals(result.getErrorCd())) {
                    // エラーＣＤが正常の場合
                    group.setZoneKekka(ZONE_KEKKA_NORMAL);
                } else {
                    // 上記以外の場合
                    group.setZoneKekka(result.getErrorCd());
                }
                // ゾーン番号
                group.setZoneNo(result.getZoneNo());
                // 運転モード
                group.setUntn(result.getUntnCd());
                // ユニット番号
                group.setUnitNo(StringUtil.leftPadding(unitNo, "0", 2));
                // ユニット
                // CWK2-0095 PT2 修正開始
//              group.setUnit(toMultiByteChar("No." + unitNo));
                if (unitNo.length() < 2) {
                    group.setUnit(toMultiByteChar("No." + " " + unitNo));
                } else {
                    group.setUnit(toMultiByteChar("No." + unitNo));
                }
                // CWK2-0095 PT2 修正終了
                //CWK2-0041MA 追加開始
                // 受付結果ＣＤ
                group.setUketukeCd(result.getUketukeCd());
                //CWK2-0041MA 追加終了
                // 状態情報
                group.setJyotai(result.getJyotai());
                // 状態情報ＣＤ
                group.setJyotaiCd(result.getJyotaiCd());
                // 吸込温度設定値
                group.setOndoSetS(result.getOndoSetS());
                // 吹出温度設定値
                group.setOndoSetH(result.getOndoSetH());

                groupList.add(group);
            }

            // CWK2-0064 SI4 修正開始
//          // 代表点温度未設定チェック
//          if (reqBO.getOndgId() != NullValueConstants.LONG_NULL) {
//              boolean temptUndefFlg = true;
//              for (int i = 0; i < resultList.size(); i++) {
//                  TemptSetupValInfoGetBO result = (TemptSetupValInfoGetBO) resultList.get(i);
//                  if (ErrorCdConstants.NORMAL.equals(result.getErrorCd())
//                          && result.getUketukeCd() == UketukeCdConstants.NORMAL) {
//                      temptUndefFlg = false;
//                      break;
//                  }
//              }
//              if (temptUndefFlg) {
//                  // エラーＣＤ="正常" かつ 受付結果="正常" が存在しない場合
//                  // ダイアログメッセージＩＤ
//                  replyCommonBO.setDialogMessageId(TEMPT_UNDEFINE_MESSAGE);
//                  // ダイアログメッセージ
//                  replyCommonBO.setDialogMessage(MessageHandlerUtil.getMessage(TEMPT_UNDEFINE_MESSAGE));
//              }
//          }
            // 代表点温度未設定チェック
            if (reqBO.getOndgId() != NullValueConstants.LONG_NULL) {
                boolean temptUndefFlg1 = true;
                boolean temptUndefFlg2 = false;
                for (int i = 0; i < resultList.size(); i++) {
                    TemptSetupValInfoGetBO result = (TemptSetupValInfoGetBO) resultList.get(i);
                    if (ErrorCdConstants.NORMAL.equals(result.getErrorCd())) {
                        if (result.getUketukeCd() == UketukeCdConstants.NORMAL) {
                            temptUndefFlg1 = false;
                            break;
                        } else {
                            if (result.getUketukeCd() != UketukeCdConstants.ZONE_NONE) {
                                temptUndefFlg2 = true;
                            }
                        }
                    }
                }
                if (temptUndefFlg1 && temptUndefFlg2) {
                    // エラーＣＤ="正常" かつ 受付結果="正常" が存在しない場合
                    // ダイアログメッセージＩＤ
                    replyCommonBO.setDialogMessageId(TEMPT_UNDEFINE_MESSAGE);
                    // ダイアログメッセージ
                    replyCommonBO.setDialogMessage(MessageHandlerUtil.getMessage(TEMPT_UNDEFINE_MESSAGE));
                }
            }
            // CWK2-0064 SI4 修正終了

            // 空調温度設定取得結果
            replyBO.setOndoKekka(ITemptSetupValGetInfo.ONDOKEKKA_FLGON);
            // 採取時刻
            replyBO.setTime(((TemptSetupValInfoGetBO) resultList.get(0)).getTime());
            // 代表点温度情報件数
            replyBO.setDaihyoOndoGroupNum(daihyoOndGroupList.size());
            // 代表点温度情報
            replyBO.setDaihyoOndoGroup((DaihyoOndoGroup[]) daihyoOndGroupList.toArray(new DaihyoOndoGroup[0]));
            // ユニット設定値情報件数
            replyBO.setUnitSetupStatGroupNum(groupList.size());
            // ユニット設定値情報
            replyBO.setUnitSetupStatGroup((UnitSetupStatGroup[]) groupList.toArray(new UnitSetupStatGroup[0]));
        }

        // 編集結果件数
        if (replyBO.getUnitSetupStatGroupNum() > 0) {
            // 結果ありの場合
            // 空調温度設定取得結果
            replyBO.setOndoKekka(ITemptSetupValGetInfo.ONDOKEKKA_FLGON);

            // 代表点温度情報
            if (replyBO.getDaihyoOndoGroupNum() != 0) {

                // 代表点温度未設定ゾーン数
                int unDefineCnt = 0;

                // 上記以外の場合
                for (int i = 0; i < replyBO.getDaihyoOndoGroupNum() && i < replyBO.getDaihyoOndoGroup().length; i++) {
                    DaihyoOndoGroup group = replyBO.getDaihyoOndoGroup()[i];
                    // 代表点温度
                    if (group.getDaihyoOndo().equals(TEMPT_UNDEFINE)) {
                        unDefineCnt++;
                    }
                }
            }
        } else {
            // ０件の場合
            // 空調温度設定取得結果
            replyBO.setOndoKekka(ITemptSetupValGetInfo.ONDOKEKKA_FLGOFF);
            // CWK2-0064 SI4 修正開始
//          // ダイアログメッセージＩＤ
//          replyCommonBO.setDialogMessageId(TEMPT_NODATA_MESSAGE);
//          // ダイアログメッセージ
//          replyCommonBO.setDialogMessage(MessageHandlerUtil.getMessage(TEMPT_NODATA_MESSAGE, new String[] {"温度情報"}));
            // 指定ゾーンなしフラグ
            if (!zoneNone) {
                // ダイアログメッセージＩＤ
                replyCommonBO.setDialogMessageId(TEMPT_NODATA_MESSAGE);
                // ダイアログメッセージ
                replyCommonBO.setDialogMessage(
                        MessageHandlerUtil.getMessage(TEMPT_NODATA_MESSAGE, new String[] {"温度情報"}));
            }
            // CWK2-0064 SI4 修正終了
        }
    }


    /**
     * <p>[概 要] ＭＡＣＳ空調遠隔制御結果を設定します。</p>
     * <p>[詳 細] ＭＡＣＳ空調遠隔制御結果を取得し、応答パラメータに設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param userId ユーザID
     * @param reqBO ＭＡＣＳ空調遠隔制御結果の取得格納オブジェクト
     * @param replyCommonBO 共通パラメータ（応答）
     * @param replyBO 個別パラメータ（応答）
     * @param paramBO 画面初期表示処理（応答）パラメータ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void setMACSAirconRemoteCtrlOpeStatResult(DBConnection conn, String userId,
            MACSAirconRemoteCtrlResultGetBO reqBO,
            AbstractMACSAirconRemoteCtrlComponentReplyParamBO replyCommonBO,
            // CWK2-0083 SP 修正開始
//          ReplyMACSAirconTemptSetupValGetParamBO replyBO)
            ReplyMACSAirconTemptSetupValGetParamBO replyBO,
            ReplyMACSAirconScrInitDispParamBO paramBO)
            // CWK2-0083 SP 修正終了
            throws SQLException {

        // ＭＡＣＳ空調遠隔制御結果の取得
        MACSAirconRemoteCtrlResultGetDAO dao
                = new MACSAirconRemoteCtrlResultGetDAO(userId);
        List resultList = (List) dao.select(conn, reqBO);

        // 取得件数
        if (resultList.size() > 0) {
            List groupList = new ArrayList();

            String unitNo = "  ";
            //CWK2-0174PT2 追加開始
            String zoneNo = "  ";
            //CWK2-0174PT2 追加終了
            for (int i = 0; i < resultList.size(); i++) {
                MACSAirconRemoteCtrlResultGetBO result
                        = (MACSAirconRemoteCtrlResultGetBO) resultList.get(i);

                //CWK2-0174PT2 修正開始
//                // 同一ユニット番号の場合は処理を行わない
//                if (!unitNo.equals(result.getUnitNo())) {
                // 同一ユニットではないまたは同一ユニット番号でゾーン番号が異なる場合は処理を行う
                if (!unitNo.equals(result.getUnitNo())
                        || unitNo.equals(result.getUnitNo()) && !zoneNo.equals(result.getZoneNo())) {
                //CWK2-0174PT2 修正終了

                    // エラーコード
                    if (result.getErrorCd() != null) {
                        // エラーCDが設定されている場合
                        // 温度設定値
                        if ((result.getOndoSet() != null && !"".equals(result.getOndoSet().trim()))) {
                            // 温度設定値が設定されている場合
                            MACSAirconCtrlOpeStatRsltGroup group = new MACSAirconCtrlOpeStatRsltGroup();

                            // ゾーン番号
                            group.setZoneNo(result.getZoneNo());
                            // ユニット番号
                            group.setUnitNo(result.getUnitNo());
                            // 結果
                            if (result.getErrorCd().equals(ErrorCdConstants.NORMAL)) {
                                // エラーコード（正常）の場合
                                group.setKekka(KEKKA_OK);
                            } else {
                                // 上記以外の場合
                                group.setKekka(KEKKA_NG);
                            }
                            groupList.add(group);

                            // エラーコード(MURE無応答)
                            if (result.getErrorCd().equals(ErrorCdConstants.MURE_RES_NONE)) {
                                // 未設定の場合
                                // ダイアログメッセージＩＤ
                                replyCommonBO.setDialogMessageId(SOTI_ABNORMAl_ERROR);
                                // ダイアログメッセージ
                                replyCommonBO.setDialogMessage(MessageHandlerUtil.getMessage(
                                        SOTI_ABNORMAl_ERROR, new String[] {result.getMessageNyu()}));
                            }
                        }
                    }
                    unitNo = result.getUnitNo();
                    //CWK2-0174PT2 追加開始
                    zoneNo = result.getZoneNo();
                    //CWK2-0174PT2 追加終了
                }
            }

            // MACS空調制御結果情報
            replyBO.setMacsAirconCtrlOpeStatRsltGroup((MACSAirconCtrlOpeStatRsltGroup[])
                    groupList.toArray(new MACSAirconCtrlOpeStatRsltGroup[0]));
            // MACS空調制御結果情報繰り返し数
            replyBO.setMacsAirconCtrlOpeStatRsltGroupNum(groupList.size());
        }

        // CWK2-0083 SP 追加開始
        CtrlReqStatGroup[] paramGroup = paramBO.getCtrlReqStatGroup();

        if (paramGroup != null) {

            List groupList = new ArrayList();

            if (replyBO.getMacsAirconCtrlOpeStatRsltGroup() != null) {
                for (int cnt = 0; cnt < replyBO.getMacsAirconCtrlOpeStatRsltGroupNum(); cnt++) {
                    groupList.add(replyBO.getMacsAirconCtrlOpeStatRsltGroup()[cnt]);
                }
            }

            for (int i = 0; i < paramGroup.length; i++) {

                //CWK2-0174PT2 追加開始
                MACSAirconCtrlOpeStatRsltGroup group = new MACSAirconCtrlOpeStatRsltGroup();
                //CWK2-0174PT2 追加終了

                // 制御区分が温度変更の場合
                if (paramGroup[i].getContlKbn() == ContlKbnCdConstants.TEMPT_CHANGE) {

                    boolean extFlg = false;

                    //CWK2-0174PT2 削除開始
//                    MACSAirconCtrlOpeStatRsltGroup group = new MACSAirconCtrlOpeStatRsltGroup();
                    //CWK2-0174PT2 削除終了

                    // ゾーン番号
                    group.setZoneNo(paramGroup[i].getZoneNo());
                    // ユニット番号
                    group.setUnitNo(paramGroup[i].getUnitNo());
                    // 結果
                    group.setKekka(KEKKA_REQ);

                    for (int j = 0; j < groupList.size(); j++) {

                        String zoneNo = ((MACSAirconCtrlOpeStatRsltGroup)groupList.get(j)).getZoneNo();
                        String unitNo = ((MACSAirconCtrlOpeStatRsltGroup)groupList.get(j)).getUnitNo();

                        if (zoneNo.equals(group.getZoneNo())
                            && unitNo.equals(group.getUnitNo())) {

                            // 結果
                            ((MACSAirconCtrlOpeStatRsltGroup)groupList.get(j)).setKekka(KEKKA_REQ);
                            extFlg = true;
                            break;
                        }
                    }

                    if (!extFlg) {
                        groupList.add(group);
                    }
                }
                //CWK2-0174PT2 追加開始
                group.setCtrlReqStatFlg(paramBO.getCtrlReqStatFlg());
                //CWK2-0174PT2 追加終了
            }

            // MACS空調制御結果情報
            replyBO.setMacsAirconCtrlOpeStatRsltGroup((MACSAirconCtrlOpeStatRsltGroup[])
                    groupList.toArray(new MACSAirconCtrlOpeStatRsltGroup[0]));
            // MACS空調制御結果情報繰り返し数
            replyBO.setMacsAirconCtrlOpeStatRsltGroupNum(groupList.size());
        }
        // CWK2-0083 SP 追加終了
    }


    /**
     * <p>[概 要] 指定された文字列の半角文字を全角文字にした文字列を作成しそれを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param byteChar 指定された文字列
     * @return 半角文字を全角文字にした文字列
     */
    private String toMultiByteChar(String byteChar) {

        int length = byteChar.length();
        char[] tmp = new char[length];
        for (int i = 0; i < length; i++) {
            // CWK2-0095 PT2 修正開始
//          if (Byte.MIN_VALUE <= byteChar.charAt(i)
//                          && byteChar.charAt(i) <= Byte.MAX_VALUE) {
            if (byteChar.charAt(i) == 0x0020) {
                // 半角スペースの場合
                tmp[i] = (char) 0x3000;
            } else if (Byte.MIN_VALUE <= byteChar.charAt(i)
                            && byteChar.charAt(i) <= Byte.MAX_VALUE) {
            // CWK2-0095 PT2 修正終了
                tmp[i] = (char) ((byteChar.charAt(i) + CHAR_OFFSET));
            } else {
                tmp[i] = byteChar.charAt(i);
            }
        }
        return new String(tmp);
    }


    /**
     * <p>[概 要] 機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;
    }
}
/*
 * $Log: MACSAirconTemptSetupValGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
