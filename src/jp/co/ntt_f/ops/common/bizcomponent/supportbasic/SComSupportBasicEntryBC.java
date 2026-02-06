package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;


import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.AbstractLogHelper;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
// CW22-0211SI 追加行
import jp.co.ntt_f.ops.client.common.constants.DialogConstants;
import jp.co.ntt_f.ops.common.constants.EKnsaConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
//CWK2-0098MA 削除開始
//import jp.co.ntt_f.ops.common.constants.JohosbtCdConstants;
//CWK2-0098MA 削除終了
import jp.co.ntt_f.ops.common.constants.KaketukeCdConstants;
import jp.co.ntt_f.ops.common.constants.KaketukeReCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
//CWK2-0083PT2 削除
//import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeizokuFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWK2-0140SP 追加
// v2_2-23 削除行
//import jp.co.ntt_f.ops.common.constants.OpcHyoujiFlgConstants;
import jp.co.ntt_f.ops.common.constants.OpsSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.RenDenCdConstants;
import jp.co.ntt_f.ops.common.constants.RenEndCdConstants;
import jp.co.ntt_f.ops.common.constants.SupportInfoReqSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.SyuuriCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouJyoutaiCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouKbnConstants;
// v2_2-23 削除行
//import jp.co.ntt_f.ops.common.constants.TaiouKbnConstants;
import jp.co.ntt_f.ops.common.constants.TaiouYusenCdConstants;
import jp.co.ntt_f.ops.common.constants.TcardUmFlgConstants;
import jp.co.ntt_f.ops.common.constants.ZerohouCdConstants;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
import jp.co.nttcom.parts.io.MessageHandler;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応基本登録共通クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaS6, Raspberry 1.3.7, WebLogic 10.3.5</p>
 * <p>[履 歴] 2006/03/06 CWK2-0258PT 対応。
 *            2006/04/07 前田 淳子 CWK2-0175 SI3 対応。
 *            2006/04/28 CWK2-0140SP 対応。
 *            2006/05/31 CWK2-0083PT2 対応。
 *            2006/06/13 CWK2-0158PT2 対応。
 *            2006/06/13 CWK2-0159PT2 対応。
 *            2006/06/28 CWK2-0176PT2 対応。
 *            2006/07/25 CWK2-0004MA 対応。
 *            2006/08/16 CWK2-0098MA 対応。
 *            2006/08/21 CWK2-0029FC2 対応。
 *            2007/01/25 v2_2-23,50 変更。
 *            2007/03/06 v2_2-23 変更。
 *            2007/03/14 CW22-0186SI 変更。
 *            2007/03/12 CW22-0177SI 対応。
 *            2007/03/21 CW22-0211SI 対応。
 *            2007/08/20 故障番号ID：0000397 対応
 *            2012/09/28 CWII-1655 SIバグ修正</p>
 * <p>Copyright(c) 2005,2012 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瀬尾 高史 初版
 * @author 2006/03/06 武正 貴嗣 CWK2-0258 PT 対応
 * @author 2006/04/07 前田 淳子 CWK2-0175 SI3 SQL改善対応
 * @author 2006/04/28 内海 淳 CWK2-0140SP 対応
 * @author 2006/05/31 内海 淳 CWK2-0083PT2 対応
 * @author 2006/06/13 武正 貴嗣 CWK2-0158 PT2, CWK2-0159 PT2 保守支援Webへの戻り値対応
 * @author 2006/06/28 内海 淳 CWK2-0176PT2 対応
 * @author 2006/07/25 内海 淳 CWK2-0004MA 対応
 * @author 2006/08/16 内海 淳 CWK2-0098MA 対応
 * @author 2006/08/21 内海 淳 CWK2-0029FC2 対応
 * @author 2007/01/25 田中 正晃 v2_2-23,50 変更
 * @author 2007/03/06 松島 寿 v2_2-23 変更
 * @author 2007/03/14 松島 寿 CW22-0186SI 変更
 * @author 2007/03/12 小西仁志 CW22-0177SI 対応
 * @author 2007/03/21 松島 寿 CW22-0211SI 対応
 * @author 2007/08/20 井堀 亮佑 故障番号ID：0000397 対応
 * @author 2012/09/28 水野 陽一 CWII-1655 SIバグ修正
 */
public class SComSupportBasicEntryBC extends AbstractSupportBasicEntryBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportBasicEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * SQLエラーメッセージIDです。
     */
    private static final String SQL_ERROR = "CZ00101";

    //CW22-0177SI修正開始
    // v2_2-50 追加開始
    ///**
    // * SQLエラーメッセージIDです。(SC再引継ぎ)
    // */
    //private static final String SQL_ERROR_SC = "CF00013";
    // v2_2-50 追加終了
    //CW22-0177SI修正終了

    /**
     * システムエラーメッセージIDです。
     */
    private static final String SYS_ERROR = "CZ00102";

    /**
     * 該当データ削除され済みエラーメッセージIDです。
     */
    private static final String DATA_DELETED_ERROR = "CZ00121";

    // v2_2-50 追加開始
    /**
     * 該当データ削除され済みエラーメッセージIDです。(SC再引継ぎ)
     */
    private static final String DATA_DELETED_ERROR_SC = "CF00011";
    // v2_2-50 追加終了
    /**
     * 該当データなしエラーメッセージIDです。
     */
    private static final String DATA_ERROR = "CZ00014";

    /**
     * 必須項目不足エラーメッセージIDです。
     */
    private static final String INDISPENSABLE_ERROR = "CF16002";

    /**
     * 排他エラーメッセージIDです。
     */
    private static final String LOCK_ERROR = "CZ00120";

    // v2_2-50 追加開始
    /**
     * 排他エラーメッセージIDです。(SC再引継ぎ)
     */
    private static final String LOCK_ERROR_SC = "CF00012";
    // v2_2-50 追加終了

    // v2_2-23 削除開始
    ///**
    // * 重複エラーメッセージIDです。
    // */
    //private static final String TYOUFUKU_ERROR = "CF16011";

    ///**
    // * 重複エラーログメッセージIDです。
    // */
    //private static final String TYOUFUKU_ERROR_LOG = "LF15002";
    // v2_2-23 削除終了

    // v2_2-23 追加開始
    /**
     * 既に対応発行されているエラーメッセージIDです。
     */
    private static final String ALREADY_HAKKOU = "CF16018";
    // v2_2-23 追加終了

    //CW22-0177SI修正開始
    /**
     * Oracle RDBMS エラーメッセージに含まれるエラーコードの長さです。
     */
    private static final int ERROR_CODE_LENGTH = 9;
    //CW22-0177SI修正終了

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "対応基本登録共通クラス";

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS =
        DBUtil.createInsHintComment("SComSupportBasicEntryBC");

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD =
        DBUtil.createUpdHintComment("SComSupportBasicEntryBC");

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL =
        DBUtil.createSelHintComment("SComSupportBasicEntryBC");

    /**
     * 東 です。(対応番号の編集に使用します。)
     */
    private static final String EAST = "E";

    /**
     * 西 です。(対応番号の編集に使用します。)
     */
    private static final String WEST = "W";

    /**
     * デフェルト
     */
    private static final int ZERO = 0;

    /**
     * DBでNullを設定。
     */
    private static final int DB_INT_NULL = -1;

    /**
     * 時分秒初期化。
     */
    private static final String INIT_HHMISS = " 00:00:00.0";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SComSupportBasicEntryBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SComSupportBasicEntryBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 対応基本TBLの登録,更新を制御します。</p>
     * <p>[詳 細] 要求種別コードが”登録”の時登録を行い。”更新”のとき更新を行います。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext componentContext)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("#####対応基本登録BCSTART");
        }
        // リクエストBO
        SComSupportBasicEntryBO reqBo = (SComSupportBasicEntryBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // レスポンスBO
        SComSupportBasicEntryBO resBo = new SComSupportBasicEntryBO();

        if (SupportInfoReqSbtCdConstants.INSERT == (reqBo.getReqSbtCd())) {
            if (MHH.isDebug()) {
                MHH.debug("#####要求種別コードが“登録”の時登録する。");
            }

            // 要求種別コードが”登録”の時登録する。
            insertControl(componentContext);
        // v2_2-50 変更開始
        //} else if (SupportInfoReqSbtCdConstants.UPDATE == (reqBo.getReqSbtCd()) {
        } else if (SupportInfoReqSbtCdConstants.UPDATE == (reqBo.getReqSbtCd())
                || SupportInfoReqSbtCdConstants.SC_UPDATE == (reqBo.getReqSbtCd())) {
        // v2_2-50 変更終了
            if (MHH.isDebug()) {
                MHH.debug("#####要求種別コードが“更新”の時更新を行う。");
            }

            // 要求種別コードが“更新”の時更新を行う。
            // v2_2-50 変更開始
            //updateControl(componentContext);
            updateControl(componentContext, reqBo);
            // v2_2-50 変更終了
        } else {
            if (MHH.isDebug()) {
                MHH.debug("#####不正な要求種別コードが指定されています。");
            }

            // レスポンスBO
            resBo.setProcessResult(ProcessResultConstants.ERROR);
            resBo.setDialogMessageId(SYS_ERROR);
            resBo.setDialogMessage(MessageHandlerUtil.getMessage(SYS_ERROR));
            resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_SYSTEM);

            // コンテキストに登録
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
            throw new EscapeBusinessComponentException();
        }

    }

    /**
     * <p>[概 要] 対応情報の登録処理の制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/08/20 故障管理ID:0000397対応により修正</p>
     * @param componentContext コンテキスト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void insertControl(BusinessComponentContext componentContext)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("◆◆◆対応基本登録BC 登録START");
        }
        // データコネクション
        DBConnection conn = (DBConnection)componentContext.get(DB_CONNECTION_KEY);

        // BO
        // リクエストBO
        SComSupportBasicEntryBO reqBo = (SComSupportBasicEntryBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // レスポンスBO
        SComSupportBasicEntryBO resBo = new SComSupportBasicEntryBO(reqBo);

        // 優先度を設定する。
        if (reqBo.getTaiouYusenCd() == NullValueConstants.INT_NULL) {
            reqBo.setTaiouYusenCd(getUsendo(reqBo));
        }

        // 対応基本TBLのレコード存在チェックを行うDAO
        SComSupportBasicJudgeDAO selDao = new SComSupportBasicJudgeDAO();
        // 対応履歴登録BC
        SComSupportHistoryEntryBC insRBc = null;
        // 対応履歴ID取得用
        SComSupportBasicEntryBO reqBoWK = null;
        long lngTaiouRId = NullValueConstants.LONG_NULL;

        List chkRslt = null;

        try {
            //CWK2-0176PT2 追加開始
            // 発生警報が警報履歴に存在するかを判定し、存在する場合は発生警報の情報を取得し、値の設定を行う。
            if (reqBo.getCallOrigin() != SComSupportBasicEntryBO.CALL_ORIGIN_SYSTEM) {
                if (reqBo.getKeihoId() != DB_INT_NULL
                        && reqBo.getKeihoId() != NullValueConstants.LONG_NULL) {
                    setHatuInfo(conn, reqBo);
                }
            }
            //CWK2-0176PT2 追加終了

            if (reqBo.getHatuDt() != null) {

                // v2_2-23 変更開始
                // 警報IDが設定されている場合に対応基本レコードの存在チェックを行う。
                if (reqBo.getKeihoId() != DB_INT_NULL
                        && reqBo.getKeihoId() != NullValueConstants.LONG_NULL) {
                    if (MHH.isDebug()) {
                        MHH.debug("◆◆対応基本情報検索(発行)");
                    }

                    // 対応基本のレコード存在チェックを行います。
                    // チェック結果（存在する場合、値は対応基本ID となります。）
                    chkRslt = (ArrayList)selDao.select(conn, reqBo);
                //if (MHH.isDebug()) {
                    //MHH.debug("◆◆対応基本情報検索(発行)");
                //}

                //// 対応基本のレコード存在チェックを行います。
                //// チェック結果（存在する場合、値は対応基本ID となります。）
                //chkRslt = (ArrayList)selDao.select(conn, reqBo);
                }

                // 対応基本レコードの存在チェックが行われていない場合
                // v2_2-23 変更終了
                if (chkRslt == null) {

                    if (MHH.isDebug()) {
                        MHH.debug("◆◆対応基本TBL登録処理");
                    }
                    // 対応基本への登録を行います。
                    preprocessing(conn, reqBo);

                    // 警報種別名称取得
                    if (reqBo.getKeihousbtNm() == null
                            && reqBo.getKeihousbtCd() != NullValueConstants.INT_NULL) {
                        getKeihousbtNm(conn, reqBo);
                    }

                    // エラー検出時、処理を抜ける
                    if (reqBo.getDialogMessageId() != null) {

                        // CWK2-0158 PT2, CWK2-0159 PT2 修正開始
                        // SQLExceptionを発生させるので、この処理に入ることはないと思いますが。。
//                        resBo.setErrorNaiyo(reqBo.getErrorNaiyo());
                        resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_SYSTEM);
                        // CWK2-0158 PT2, CWK2-0159 PT2 修正終了
                        resBo.setProcessResult(ProcessResultConstants.ERROR);
                        // コンテキストに登録
                        componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
                        return;
                    }

                    // 対応基本ID を採番しBOへ格納します。
                    if (reqBo.getTaiouId() == NullValueConstants.LONG_NULL
                            || reqBo.getTaiouId() == DB_INT_NULL) {
                        reqBo.setTaiouId(OracleSequenceGenerator.nextLongValue(conn, "A_TAIOU_ID_SEQ"));
                    }

                    // SQLを実行
                    int count = insert(conn, reqBo, componentContext);

                    if (count != 0) {
                        //CWK2-0098MA 削除開始
                        //// 前日に未完了の対応基本レコードを存在チェック
                        //List rslt = (ArrayList)selDao.selectMikanryo(conn, reqBo);
                        //
                        //if (rslt != null) {
                        //
                        //    HashMap rs = (HashMap)rslt.get(ZERO);
                        //
                        //    long taiyoIdMae = 0; // 前日に未完了の対応基本ID
                        //
                        //    taiyoIdMae = Long.parseLong(String.valueOf(rs.get("A_TAIOU_ID")));
                        //
                        //    // 前日に未完了の対応基本レコードと関連する対応履歴レコードをコピーして対応履歴テーブルで登録
                        //    // 警報継続中フラグをOFFで設定
                        //    setKeizoku(conn, reqBo, componentContext, taiyoIdMae, KeizokuFlgConstants.OFF);
                        //}
                        //CWK2-0098MA 削除終了

                        // 対応登録パターン設定
                        reqBo.setTourokuPtn(SComSupportBasicEntryBO.TOUROKU_PTN_TAIOU);
                        // v2_2-23　変更開始
                    }
                    //} else {
                        //if (MHH.isDebug()) {
                        //    MHH.debug("一意制約エラーの場合");
                        //}
                        //// 対応基本情報TBLの発生警報に紐付く対応基本IDを取得
                        //// v2_2-23 変更開始
                        ////chkRslt = (ArrayList)selDao.selectRepair(conn, reqBo);
                        //chkRslt = (ArrayList)selDao.selectKeiho(conn, reqBo);
                        //// v2_2-23 変更終了
                        //
                        //if (chkRslt == null) {
                        //    if (MHH.isDebug()) {
                        //        MHH.debug("◆◆対応基本情報TBLに紐付く対応基本IDがない場合のエラー");
                        //    }
                        //    resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_DATA_NONE);
                        //    resBo.setProcessResult(ProcessResultConstants.ERROR);
                        //    resBo.setDialogMessageId(DATA_ERROR);
                        //    resBo.setDialogMessage(MessageHandlerUtil.getMessage(DATA_ERROR));
                        //    // コンテキストに登録
                        //    componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
                        //    // 終了
                        //    return;
                        //}
                        //HashMap rs = (HashMap)chkRslt.get(ZERO);
                        //
                        //// 対応情報ID設定処理
                        //long taiouId = Long.parseLong(String.valueOf(rs.get("A_TAIOU_ID")));
                        //reqBo.setTaiouId(taiouId);
                        //// 対応基本番号設定
                        //reqBo.setTaiouNo(String.valueOf(rs.get("A_TAIOU_NO")))
                        //
                        //// 対応登録パターン設定
                        //reqBo.setTourokuPtn(SComSupportBasicEntryBO.TOUROKU_PTN_RIREKI);
                    //}

                } else {
                    // v2_2-23 変更開始
                    // 対応基本判定共通処理結果が取得できた場合
                    if (MHH.isDebug()) {
                        MHH.debug("◆◆警報ＩＤに紐付く対応基本情報がない場合のエラー");
                    }
                    resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_LOCK);
                    resBo.setProcessResult(ProcessResultConstants.ERROR);
                    resBo.setDialogMessageId(ALREADY_HAKKOU);
                    resBo.setDialogMessage(MessageHandlerUtil.getMessage(ALREADY_HAKKOU));
                    // CW22-0211SI 追加行
                    resBo.setDialogMessageKind(DialogConstants.MESSAGE_KIND_INFORMATION);
                    // コンテキストに登録
                    componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
                    // 終了
                    return;
                    //if (MHH.isDebug()) {
                        //MHH.debug("◆◆対応履歴TBL登録処理");
                    //}
                    //// レコードが存在した場合、直近の未完了対応情報の対応履歴TBLへ追加を行います。
                    //// 対応基本IDを取得し、BOへ設定します。

                    //HashMap rs = (HashMap)chkRslt.get(ZERO);

                    //// 対応情報ID設定処理
                    //long taiouId = Long.parseLong(String.valueOf(rs.get("A_TAIOU_ID")));
                    //reqBo.setTaiouId(taiouId);
                    //// 対応基本番号設定
                    //reqBo.setTaiouNo(String.valueOf(rs.get("A_TAIOU_NO")));

                    //// 対応登録パターン設定
                    //reqBo.setTourokuPtn(SComSupportBasicEntryBO.TOUROKU_PTN_RIREKI);

                    ////CWK2-0140SP 追加開始
                    //if (reqBo.getOpcHyoujiFlg() == OpcHyoujiFlgConstants.HYOUJI) {
                    //    updOpcHyoujiFlg(conn, reqBo, componentContext, OpcHyoujiFlgConstants.HYOUJI);
                    //}
                    ////CWK2-0140SP 追加終了
                    // v2_2-23 変更終了
                }
            // v2_2-33 変更開始
            //} else if (reqBo.getHukuDt() != null
            //        && reqBo.getHukuDt().getTime() != new Timestamp(0).getTime()) {
            } else {
                // 発生日時が存在しない場合
                if (MHH.isDebug()) {
                    MHH.debug("◆◆発生日時が存在しない場合のエラー");
                }
                // レスポンスBO
                resBo.setProcessResult(ProcessResultConstants.ERROR);
                resBo.setDialogMessageId(SYS_ERROR);
                resBo.setDialogMessage(MessageHandlerUtil.getMessage(SYS_ERROR));
                resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_SYSTEM);

                // コンテキストに登録
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
                throw new EscapeBusinessComponentException();
                //if (MHH.isDebug()) {
                //    MHH.debug("◆◆対応基本情報検索(復旧)");
                //}

                //// 対応基本情報TBLの発生警報に紐付く対応基本IDを取得
                //// v2_2-23 変更開始
                ////chkRslt = (ArrayList)selDao.selectRepair(conn, reqBo);
                //chkRslt = (ArrayList)selDao.selectKeiho(conn, reqBo);
                //// v2_2-23 変更終了
                //
                //if (chkRslt == null) {
                //    if (MHH.isDebug()) {
                //        MHH.debug("◆◆対応基本情報TBLに紐付く対応基本IDがない場合のエラー");
                //    }
                //    resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_DATA_NONE);
                //    resBo.setProcessResult(ProcessResultConstants.ERROR);
                //    resBo.setDialogMessageId(DATA_ERROR);
                //    resBo.setDialogMessage(MessageHandlerUtil.getMessage(DATA_ERROR));
                //    // コンテキストに登録
                //    componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
                //    // 終了
                //    return;
                //}
                //HashMap rs = (HashMap)chkRslt.get(ZERO);
                //
                //// 対応情報ID設定処理
                //long taiouId = Long.parseLong(String.valueOf(rs.get("A_TAIOU_ID")));
                //reqBo.setTaiouId(taiouId);
                //// 対応基本番号設定
                //reqBo.setTaiouNo(String.valueOf(rs.get("A_TAIOU_NO")));
                //
                //// 対応登録パターン設定
                //reqBo.setTourokuPtn(SComSupportBasicEntryBO.TOUROKU_PTN_RIREKI);
                //v2_2-23 変更終了
            }

            //CWK2-0176PT2 削除開始
            //// 発生警報が警報履歴に存在するかを判定し、存在する場合は発生警報の情報を取得し、値の設定を行う。
            //if (reqBo.getCallOrigin() != SComSupportBasicEntryBO.CALL_ORIGIN_SYSTEM) {
            //    if (reqBo.getKeihoId() != DB_INT_NULL
            //            && reqBo.getKeihoId() != NullValueConstants.LONG_NULL) {
            //        setHatuInfo(conn, reqBo);
            //    }
            //}
            //CWK2-0176PT2 削除終了

            // 発生日時判定
            if (reqBo.getHatuDt() != null && reqBo.getTaiouId() != NullValueConstants.LONG_NULL) {
                if (MHH.isDebug()) {
                    MHH.debug("◆◆発生警報");
                }

                // v2_2-23 削除開始
                //// 対応日時を設定
                //if (reqBo.getTaiouMdt() == null
                //        || reqBo.getTaiouMdt().getTime() == new Timestamp(0).getTime()) {
                //    reqBo.setTaiouMdt(reqBo.getHatuDt());
                //}
                //
                //// 対応履歴TBLへの登録を行います。
                //reqBo.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT_R);
                //reqBo.setHeHuFlg(HeHuFlgConstants.GENERATING);
                //componentContext.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBo);
                //insRBc = new SComSupportHistoryEntryBC(componentContext);
                //insRBc.action();
                //
                //// 対応履歴ID取得用 履歴登録クラスからのレスポンスから取得
                //reqBoWK = (SComSupportBasicEntryBO)componentContext.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                //lngTaiouRId = reqBoWK.getTaiouRId();
                //reqBoWK = null;
                // v2_2-23 削除終了

                // 故障管理ID:0000397 追加開始
                // 対応履歴登録画面より呼ばれた場合
                if (reqBo.getCallOrigin() == SComSupportBasicEntryBO.CALL_ORIGIN_TAIOU_R) {
                    // 対応履歴TBLに値を設定
                    SComSupportBasicEntryBO hisTblBo = setSupportHistoryEntryInfo(reqBo);
                    // コンテキストに登録
                    componentContext.put(ICsMessage.REQUEST_MESSAGE_KEY, hisTblBo);
                    insRBc = new SComSupportHistoryEntryBC(componentContext);
                    insRBc.action();
                    // 対応履歴ID取得用 履歴登録クラスからのレスポンスから取得
                    reqBoWK = (SComSupportBasicEntryBO)componentContext.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                    lngTaiouRId = reqBoWK.getTaiouRId();
                    reqBoWK = null;
                // 対応履歴登録画面以外より呼ばれた場合
                } else {
                // 故障管理ID:0000397 追加終了
                    // CW22-0186SI 追加開始
                    // 発生日時の更新を行う
                    reqBo.setHeHuFlg(HeHuFlgConstants.GENERATING);
                    reqBo.setTaiouKbn(TaiouKbnConstants.ALARM_GEN);
                    insRBc = new SComSupportHistoryEntryBC(componentContext);
                    insRBc.callSetTaiouJotai(conn, reqBo, componentContext);
                    // CW22-0186SI 追加終了
                // 故障管理ID:0000397 追加開始
                }
                // 故障管理ID:0000397 追加終了

                // ＢＬ監視対象、業拡監視対象 の場合のみ、メーカ公開、故障カードの登録処理を行わない。
                if (reqBo.getJohokbnCd() == JohoKbnCdConstants.BL_MONITOR_ON
                        || reqBo.getJohokbnCd() == JohoKbnCdConstants.EXBIZ_MONITOR_ON) {
                    // メーカ公開の登録を行います。
                    insertMakerOpen(componentContext, reqBo);

                    // 故障カードの登録を行います。
                    insertCard(componentContext, reqBo);
                }
            }

            // v2_2-23 削除開始
            //// 復旧警報が警報履歴に存在するかを判定し、存在する場合は復旧警報の情報を取得し、値の設定を行う。
            //if (reqBo.getCallOrigin() != SComSupportBasicEntryBO.CALL_ORIGIN_SYSTEM) {
            //    if (reqBo.getKeihoId() != DB_INT_NULL
            //            && reqBo.getKeihoId() != NullValueConstants.LONG_NULL) {
            //        setFukuInfo(conn, reqBo);
            //    }
            //}
            //
            //// 復旧日時判定
            //if (reqBo.getHukuDt() != null
            //        && reqBo.getHukuDt().getTime() != new Timestamp(0).getTime()
            //        && reqBo.getTaiouId() != NullValueConstants.LONG_NULL) {
            //
            //    if (MHH.isDebug()) {
            //        MHH.debug("◆◆復旧警報");
            //    }
            //
            //    // 対応日時を設定
            //    reqBo.setTaiouMdt(reqBo.getHukuDt());
            //
            //    // 対応履歴TBLへの登録を行います。
            //    reqBo.setTaiouKbn(NullValueConstants.INT_NULL);
            //    reqBo.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT_R);
            //    reqBo.setHeHuFlg(HeHuFlgConstants.RESTORATION);
            //    componentContext.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBo);
            //    insRBc = new SComSupportHistoryEntryBC(componentContext);
            //    insRBc.action();
            //
            //// 対応履歴ID取得 履歴登録クラスからのレスポンスから取得
            //    reqBoWK = (SComSupportBasicEntryBO)componentContext.get(ICsMessage.RESPONSE_MESSAGE_KEY);
            //    lngTaiouRId = reqBoWK.getTaiouRId();
            //    reqBoWK = null;
            //}
            // v2_2-23 削除開始
            // CW22-0186SI 追加開始
            // 復旧警報が警報履歴に存在するかを判定し、存在する場合は復旧警報の情報を取得し、値の設定を行う。
            if (reqBo.getCallOrigin() != SComSupportBasicEntryBO.CALL_ORIGIN_SYSTEM) {
                if (reqBo.getKeihoId() != DB_INT_NULL
                        && reqBo.getKeihoId() != NullValueConstants.LONG_NULL) {
                    setFukuInfo(conn, reqBo);
                }
            }
            // 復旧日時判定
            if (reqBo.getHukuDt() != null
                    && reqBo.getHukuDt().getTime() != new Timestamp(0).getTime()
                    && reqBo.getTaiouId() != NullValueConstants.LONG_NULL) {
                // 復旧日時の更新を行う
                reqBo.setTaiouMdt(reqBo.getHukuDt());
                reqBo.setTaiouKbn(TaiouKbnConstants.ALARM_REST);
                reqBo.setHeHuFlg(HeHuFlgConstants.RESTORATION);
                insRBc = new SComSupportHistoryEntryBC(componentContext);
                insRBc.callSetTaiouJotai(conn, reqBo, componentContext);
            }
            // CW22-0186SI 追加終了

            // 共通ビジネスオブジェクト取得
            resBo.setProcessResult(ProcessResultConstants.NORMAL);
            resBo.setTaiouId(reqBo.getTaiouId());
            resBo.setTaiouNo(reqBo.getTaiouNo());
            resBo.setTaiouRId(lngTaiouRId);
            resBo.setTourokuPtn(reqBo.getTourokuPtn());

            // コンテキストに登録
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
            if (MHH.isDebug()) {
                MHH.debug("◆◆◆対応基本登録BC 登録　END");
            }

        } catch (SQLException e) {
            //エラーレスポンスBO
            resBo.setProcessResult(ProcessResultConstants.ERROR);
            if (e.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                // 排他中の場合の処理をここに書きます。
                resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_LOCK);
                resBo.setDialogMessageId(LOCK_ERROR);
                resBo.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR));
                if (MHH.isDebug()) {
                    MHH.debug("#####ERR :更新 排他エラー");
                }
            } else {
                resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_DB);
                resBo.setDialogMessageId(SQL_ERROR);
                resBo.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR));
                if (MHH.isDebug()) {
                    MHH.debug("#####ERR :更新 SQLエラー");
                }
            }
            if (MHH.isDebug()) {
                MHH.debug("◆◆◆ERR :insert(Simple)");
                MHH.debug("◆◆◆対応基本登録BC END");
            }
            // コンテキストに登録
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);

            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 対応情報の更新処理制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンテキスト
     * @param reqBo リクエストBO
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void updateControl(BusinessComponentContext componentContext, SComSupportBasicEntryBO reqBo)
    //private void updateControl(BusinessComponentContext componentContext)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("#####対応基本更新 制御START");
        }
        // データコネクション
        DBConnection conn = (DBConnection)componentContext.get(DB_CONNECTION_KEY);
        // BO
        // リクエストBO
        // v2_2-50 削除行
        //SComSupportBasicEntryBO reqBo = (SComSupportBasicEntryBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // レスポンスBO
        SComSupportBasicEntryBO resBo = new SComSupportBasicEntryBO();

        // 変更前情報BO
        SComSupportBasicEntryBO fBo = null;
        // v2_2-23 削除開始
        //// 対応履歴登録BC
        //SComSupportHistoryEntryBC insRBc = null;
        //// 対応履歴ID取得用
        //SComSupportBasicEntryBO reqBoWK = null;
        // v2_2-23 削除終了
        long lngTaiouRId = NullValueConstants.LONG_NULL;

        try {
            if (reqBo.getTaiouId() == NullValueConstants.LONG_NULL) {

                if (MHH.isDebug()) {
                    MHH.debug("■■■　対応基本IDがありません。　■■■");
                    MHH.debug("■■■　処理を終了します。　■■■");
                }

                resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_INDISPENSABLE);
                resBo.setProcessResult(ProcessResultConstants.ERROR);
                resBo.setDialogMessageId(INDISPENSABLE_ERROR);
                resBo.setDialogMessage("対応基本ID" + MessageHandlerUtil.getMessage(INDISPENSABLE_ERROR));
                // コンテキストに登録
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
                // 終了
                return;
            }

            // 更新前(現在)の対応基本情報取得を行います。
            fBo = select(conn, reqBo);
            // 取得できなかった場合エラー
            if (fBo == null) {
                if (MHH.isDebug()) {
                    MHH.debug("更新前レコードを取得できなかった場合エラー");
                }

                // レスポンスに異常を示す値を設定
                resBo.setProcessResult(ProcessResultConstants.ERROR);
                resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_DATA_NONE);
                // v2_2-50 変更開始
                //resBo.setDialogMessageId(DATA_DELETED_ERROR);
                //resBo.setDialogMessage(MessageHandlerUtil.getMessage(DATA_DELETED_ERROR));
                if (SupportInfoReqSbtCdConstants.SC_UPDATE == (reqBo.getReqSbtCd())) {
                    resBo.setDialogMessageId(DATA_DELETED_ERROR_SC);
                    resBo.setDialogMessage(MessageHandlerUtil.getMessage(DATA_DELETED_ERROR_SC));
                    // CW22-0211SI 追加行
                    resBo.setDialogMessageKind(DialogConstants.MESSAGE_KIND_INFORMATION);
                } else {
                    resBo.setDialogMessageId(DATA_DELETED_ERROR);
                    resBo.setDialogMessage(MessageHandlerUtil.getMessage(DATA_DELETED_ERROR));
                }
                // v2_2-50 変更終了

                // コンテキストに登録
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
                // 終了
                return;
            }

            // v2_2-23 削除開始
            //// 重複チェック
            ////CWK2-0258PT 修正開始
            ////if (reqBo.getHatuDt() != null
            ////        && reqBo.getHatuDt().getTime() != new Timestamp(0).getTime()) {
            //// 発生日時、警報種別CDが更新対象外の場合、
            //// また、対応完了時は、重複チェックは行はない。
            //if (reqBo.getHatuDt() != null
                    //&& reqBo.getHatuDt().getTime() != new Timestamp(0).getTime()
                    //&& reqBo.getKeihousbtCd() != NullValueConstants.INT_NULL
                    //&& fBo.getTaiouJyoutai() != TaiouJyoutaiCdConstants.FIN) {
            ////CWK2-0258PT 修正終了

                //if (!checkDT(fBo.getHatuDt(), reqBo.getHatuDt(), "yyyyMMdd")
                        //|| !checkKeihousbt(fBo.getKeihousbtCd(), reqBo.getKeihousbtCd())) {

                    //if (MHH.isDebug()) {
                        //MHH.debug("○発生日時変更時 重複チェック");
                    //}
                    //// 発生日時に変更が加えられた場合は、変更後の発生日時を使用し存在チェックを行う。
                    //List chkRslt = null;
                    //// 対応基本TBLのレコード存在チェックを行うDAO
                    //SComSupportBasicJudgeDAO selDao = new SComSupportBasicJudgeDAO();

                    //// 対応基本のレコード存在チェックを行います。
                    //// チェック結果（存在する場合、値は対応基本ID となります。）
                    //chkRslt = (ArrayList)selDao.select(conn, reqBo);
                    //if (chkRslt != null) {
                        //// データが存在する場合は重複エラーとし、以降の処理を行わない。
                        //if (MHH.isDebug()) {
                            //MHH.debug("○重複チェックエラー");
                        //}

                        //// レスポンスに異常を示す値を設定
                        //resBo.setProcessResult(ProcessResultConstants.ERROR);
                        //resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_DB);
                        //resBo.setDialogMessageId(TYOUFUKU_ERROR);
                        //resBo.setDialogMessage(MessageHandlerUtil.getMessage(TYOUFUKU_ERROR));

                        //// コンテキストに登録
                        //componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
                        ////CWK2-0029FC2 修正開始
                        ////// ワーニングログの出力
                        ////writeLog(componentContext, MessageHandler.WARNING, TYOUFUKU_ERROR_LOG, new String[]{"E_TAIOU", "A_TAIOU_ID"});
                        //// インフォメーションログの出力
                        //writeLog(componentContext,
                                //MessageHandler.INFO,
                                //TYOUFUKU_ERROR_LOG,
                                //new String[]{"E_TAIOU", "A_TAIOU_ID"});
                        ////CWK2-0029FC2 修正終了
                        //// 終了
                        //return;
                    //}
                    //if (MHH.isDebug()) {
                        //MHH.debug("○重複チェック問題なし");
                    //}
                ////CWK2-0258PT 追加開始
                //} else {
                    //if (MHH.isDebug()) {
                        //MHH.debug("○キー項目に変更が無いため、重複チェック無し。");
                    //}
                ////CWK2-0258PT 追加終了
                //}
            ////CWK2-0258PT 追加開始
            //} else {
                //if (MHH.isDebug()) {
                    //MHH.debug("○キー項目が無いため、重複チェック無し。");
                //}
            ////CWK2-0258PT 追加終了
            //}
            // v2_2-23削除終了

            // 警報種別名称取得
            if (reqBo.getKeihousbtNm() == null
                    && reqBo.getKeihousbtCd() != NullValueConstants.INT_NULL) {
                getKeihousbtNm(conn, reqBo);
            }

            // エラー検出時、処理を抜ける
            if (reqBo.getDialogMessageId() != null) {

                resBo.setDialogMessageId(reqBo.getDialogMessageId());
                resBo.setDialogMessage(reqBo.getDialogMessage());
                // CWK2-0158 PT2, CWK2-0159 PT2 修正開始
//                resBo.setErrorNaiyo(reqBo.getErrorNaiyo());
                resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_SYSTEM);
                // CWK2-0158 PT2, CWK2-0159 PT2 修正終了
                resBo.setProcessResult(ProcessResultConstants.ERROR);
                // コンテキストに登録
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
                return;
            }

            preprocessing(conn, reqBo);

            int count = 0; // 登録結果件数
            count = update(conn, reqBo, componentContext, fBo);
            if (MHH.isDebug()) {
                if (count == 1) {
                    MHH.debug("□OK : 更新(Interface)");
                // CWK2-0158 PT2, CWK2-0159 PT2 修正開始
//                }
                } else if (count == 0) {
                    MHH.debug("□NG : 更新(Interface)");
                }
                // CWK2-0158 PT2, CWK2-0159 PT2 修正終了
            }

            // CWK2-0158 PT2, CWK2-0159 PT2 追加開始
            // 対応基本情報更新に失敗した場合、処理を終了します。
            if (count == 0) {
                resBo = new SComSupportBasicEntryBO();
                resBo.setProcessResult(ProcessResultConstants.ERROR);
                // v2_2-50 変更開始
                //resBo.setDialogMessageId(DATA_DELETED_ERROR);
                //resBo.setDialogMessage(MessageHandlerUtil.getMessage(DATA_DELETED_ERROR));
                if (SupportInfoReqSbtCdConstants.SC_UPDATE == (reqBo.getReqSbtCd())) {
                    resBo.setDialogMessageId(DATA_DELETED_ERROR_SC);
                    resBo.setDialogMessage(MessageHandlerUtil.getMessage(DATA_DELETED_ERROR_SC));
                    // CW22-0211SI 追加行
                    resBo.setDialogMessageKind(DialogConstants.MESSAGE_KIND_INFORMATION);
                } else {
                    resBo.setDialogMessageId(DATA_DELETED_ERROR);
                    resBo.setDialogMessage(MessageHandlerUtil.getMessage(DATA_DELETED_ERROR));
                }
                // v2_2-50 変更終了
                resBo.setTaiouId(reqBo.getTaiouId());
                resBo.setTaiouNo(reqBo.getTaiouNo());
                resBo.setTaiouRId(lngTaiouRId);
                resBo.setTourokuPtn(reqBo.getTourokuPtn());
                // 保守支援Web用パラメータは、9(該当データなし)を設定(処理結果は正常)
                resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_DATA_NONE);

                // コンテキストに登録
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
                if (MHH.isDebug()) {
                    MHH.debug("#####対応基本更新(失敗) END");
                }
                return;
            }
            // CWK2-0158 PT2, CWK2-0159 PT2 追加終了

            // v2_2-23 削除開始
            //if ((fBo.getHukuDt() == null
                    //|| fBo.getHukuDt().getTime() == new Timestamp(0).getTime())
                    //&& (reqBo.getHukuDt() != null
                    //&& reqBo.getHukuDt().getTime() != new Timestamp(0).getTime())) {

                //// 新規で復旧日時を登録した場合は、復旧履歴を新規に登録する。
                //if (MHH.isDebug()) {
                    //MHH.debug("新規復旧履歴追加処理");
                //}
                //// 対応日時を設定
                //reqBo.setTaiouMdt(reqBo.getHukuDt());
                //// 対応区分を設定
                //reqBo.setTaiouKbn(TaiouKbnConstants.ALARM_REST);

                //// 対応履歴TBLへの登録を行います。
                //reqBo.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT_R);
                //reqBo.setHeHuFlg(HeHuFlgConstants.RESTORATION);
                //componentContext.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBo);
                //insRBc = new SComSupportHistoryEntryBC(componentContext);
                //insRBc.action();

                //// 対応履歴ID取得 履歴登録クラスからのレスポンスから取得
                //reqBoWK = (SComSupportBasicEntryBO)componentContext.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                //lngTaiouRId = reqBoWK.getTaiouRId();
                //reqBoWK = null;
            //}
            // v2_2-23 削除終了

            // ＢＬ監視対象、業拡監視対象 の場合のみ、メーカ公開、故障カードの登録処理を行わない。
            if (reqBo.getJohokbnCd() == JohoKbnCdConstants.BL_MONITOR_ON
                    || reqBo.getJohokbnCd() == JohoKbnCdConstants.EXBIZ_MONITOR_ON) {
                // メーカ公開の登録を行います。
                insertMakerOpen(componentContext, reqBo);

                // 故障カードの登録を行います。
                insertCard(componentContext, reqBo);
            }

            // レスポンスBO
            resBo = new SComSupportBasicEntryBO();
            resBo.setProcessResult(ProcessResultConstants.NORMAL);
            resBo.setTaiouId(reqBo.getTaiouId());
            resBo.setTaiouNo(reqBo.getTaiouNo());
            resBo.setTaiouRId(lngTaiouRId);
            resBo.setTourokuPtn(reqBo.getTourokuPtn());

            // コンテキストに登録
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
            if (MHH.isDebug()) {
                MHH.debug("#####対応基本更新　制御 END");
            }

        } catch (SQLException e) {
            // データベース異常
            resBo.setProcessResult(ProcessResultConstants.ERROR);
            if (e.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                // 排他中の場合の処理をここに書きます。
                resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_LOCK);
                // v2_2-50 変更開始
                //resBo.setDialogMessageId(LOCK_ERROR);
                //resBo.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR));
                if (SupportInfoReqSbtCdConstants.SC_UPDATE == (reqBo.getReqSbtCd())) {
                    resBo.setDialogMessageId(LOCK_ERROR_SC);
                    resBo.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR_SC));
                    // CW22-0211SI 追加行
                    resBo.setDialogMessageKind(DialogConstants.MESSAGE_KIND_INFORMATION);
                } else {
                    resBo.setDialogMessageId(LOCK_ERROR);
                    resBo.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR));
                }
                // v2_2-50 変更終了
                if (MHH.isDebug()) {
                    MHH.debug("#####ERR :更新 排他エラー");
                }
            } else {
                resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_DB);
                // v2_2-50 変更開始
                //resBo.setDialogMessageId(SQL_ERROR);
                //resBo.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR));
                if (SupportInfoReqSbtCdConstants.SC_UPDATE == (reqBo.getReqSbtCd())) {
                    //CW22-0177SI修正開始
                    //resBo.setDialogMessageId(SQL_ERROR_SC);
                    //resBo.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR_SC));
                    resBo.setDialogMessageId(SQL_ERROR);
                    resBo.setDialogMessage(MessageHandlerUtil.getMessage(
                            SQL_ERROR, new String[]{"" + e.getMessage().substring(0, ERROR_CODE_LENGTH)}));
                    //CW22-0177SI修正終了
                } else {
                    resBo.setDialogMessageId(SQL_ERROR);
                    resBo.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR));
                }
                // v2_2-50 変更終了
                if (MHH.isDebug()) {
                    MHH.debug("#####ERR :更新 SQLエラー");
                }
            }
            // コンテキストに登録
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);

            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 故障カードの登録を行います。</p>
     * <p>[詳 細] パラメータの状態によって複数件登録を行います。<br>
     * パラメータに故障カードの情報がない場合、何も処理を行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンテキスト
     * @param reqBo リクエストBO
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void insertCard(BusinessComponentContext componentContext, SComSupportBasicEntryBO reqBo)
                    throws BusinessComponentException, EscapeBusinessComponentException {

        if (reqBo.getFdcInfoNum() > 0) {

            if (MHH.isDebug()) {
                MHH.debug("##############################");
                MHH.debug("###### 故障カードの登録を行います 故障カード（情報数）: " + reqBo.getFdcInfoNum());
                MHH.debug("##############################");
            }

            // 故障カード登録用リクエストBO
            SComTroubleCardEntryReqBO reqCardBo = null;
            SComTroubleCardCancelBO reqCardCancelBo = null;

            reqCardBo = new SComTroubleCardEntryReqBO();

            // パラメータの編集
            // FDC(FDC番号)の配列
            String[] cardNos = reqBo.getCardNo();
            // FDC(SOPHIA故障カードID)の配列
            String[] sophiaCNos = reqBo.getSophiaCardNo();
            // FDC(故障カードID)の配列
            long[] fdcIds = reqBo.getFdcId();
            //追加と削除のフラグ
            int[] addDeleteKosyoFlg = reqBo.getFdcCd();

            ArrayList param = new ArrayList();

            for (int i = 0; i < reqBo.getFdcInfoNum(); i++) {
                //0:削除　１：追加
                if (addDeleteKosyoFlg[i] == TcardUmFlgConstants.FLAG_ON) {
                    // 複数件登録する。
                    reqCardBo = new SComTroubleCardEntryReqBO(reqBo);
                    // リクエスト情報を登録用BOに設定する
                    reqCardBo.setCardNo(cardNos[i]);
                    reqCardBo.setSophiaCardNo(sophiaCNos[i]);
                    reqCardBo.setTaiouId(reqBo.getTaiouId());
                    reqCardBo.setUserId(reqBo.getUserId());

                    // コンテキストに登録
                    componentContext.put(ICsMessage.REQUEST_MESSAGE_KEY, reqCardBo);
                    SComTroubleCardEntryBC tCardbc = new SComTroubleCardEntryBC(componentContext);
                    tCardbc.action();
                } else if (addDeleteKosyoFlg[i] == TcardUmFlgConstants.FLAG_OFF) {

                    if (fdcIds[i] != NullValueConstants.LONG_NULL) {
                        reqCardCancelBo = new SComTroubleCardCancelBO(reqBo);
                        // リクエスト情報を削除用BOに設定する
                        HashMap paramMap = new HashMap();
                        paramMap.put(SComTroubleCardCancelBO.REC_ID_KEY, String.valueOf(fdcIds[i]));
                        param.add(paramMap);

                        reqCardCancelBo.setTaiouId(reqBo.getTaiouId());
                    }

                }

            }

            if (param.size() != ZERO) {
                reqCardCancelBo.setRecordList(param);

                // コンテキストに登録
                componentContext.put(ICsMessage.REQUEST_MESSAGE_KEY, reqCardCancelBo);
                SComTroubleCardCancelBC tCardbc = new SComTroubleCardCancelBC(componentContext);
                tCardbc.action();
            }

        }
    }

    /**
     * <p>[概 要]メーカ公開の登録を行います 。</p>
     * <p>[詳 細] パラメータの内容によっては複数件登録します。
     * パラメータにメーカの情報がない場合、何も処理を行いません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンテキスト
     * @param reqBo 対応基本登録のリクエストBo
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void insertMakerOpen(BusinessComponentContext componentContext, SComSupportBasicEntryBO reqBo)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (reqBo.getMakerNum() > 0) {

            if (MHH.isDebug()) {
                MHH.debug("##############################");
                MHH.debug("###### メーカ公開の登録を行います メーカ公開（情報数）: " + reqBo.getMakerNum());
                MHH.debug("##############################");
            }

            // メーカ公開登録用リクエストBO
            SComMakerOpenEntryReqBO reqMakerBo = null;
            SComMakerOpenCancelReqBO reqMakerCancelBo = null;

            reqMakerBo = new SComMakerOpenEntryReqBO(reqBo);
            // パラメータの編集
            ArrayList paramList = new ArrayList();
            ArrayList param = new ArrayList();

            // メーカ公開(メーカ名CD)の配列
            int[] makerCds = reqBo.getMakerCd();
            // メーカ公開(メーカ名称)の配列
            String[] makerNms = reqBo.getMakerNm();
            //
            int[] addDeleteMakerFlg = reqBo.getMakerKbnFlg();
            reqMakerBo.setTaiouId(reqBo.getTaiouId());

            for (int i = 0; i < reqBo.getMakerNum(); i++) {
                if (addDeleteMakerFlg[i] == TcardUmFlgConstants.FLAG_ON) {
                    HashMap paramMap = new HashMap();
                    paramMap.put(SComMakerOpenEntryReqBO.MAKER_CD_KEY, String.valueOf(makerCds[i]));
                    paramMap.put(SComMakerOpenEntryReqBO.MAKER_NM_KEY, makerNms[i]);
                    paramList.add(paramMap);
                } else if (addDeleteMakerFlg[i] == TcardUmFlgConstants.FLAG_OFF) {
                    reqMakerCancelBo = new SComMakerOpenCancelReqBO(reqBo);

                    reqMakerCancelBo.setTaiouId(reqBo.getTaiouId());

                    HashMap paramMap = new HashMap();
                    paramMap.put(SComMakerOpenEntryReqBO.MAKER_CD_KEY, String.valueOf(makerCds[i]));
                    param.add(paramMap);

                }
            }
            if (paramList.size() != ZERO) {
                reqMakerBo.setRecordList(paramList);
                // コンテキストに登録
                componentContext.put(ICsMessage.REQUEST_MESSAGE_KEY, reqMakerBo);
                SComMakerOpenEntryBC makerIbc = new SComMakerOpenEntryBC(componentContext);
                makerIbc.action();
            }
            if (param.size() != ZERO) {
                reqMakerCancelBo.setRecordList(param);
                // コンテキストに登録
                componentContext.put(ICsMessage.REQUEST_MESSAGE_KEY, reqMakerCancelBo);
                SComMakerOpenCancelBC tCardbc = new SComMakerOpenCancelBC(componentContext);
                tCardbc.action();
            }
        }
    }

    /**
     * <p>[概 要] 対応基本の登録(SQLの実行)を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo 登録情報
     * @param componentContext コンテキスト
     * @return 登録結果件数
     * @throws SQLException SQL例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     * @throws BusinessComponentException ロジック例外
     */
    private int insert(DBConnection conn, SComSupportBasicEntryBO reqBo, BusinessComponentContext componentContext)
            throws SQLException, EscapeBusinessComponentException, BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("#####対応基本登録処理 START");
        }

        // 対応番号を編集します。
        reqBo.setTaiouNo(edtTaiouNo(conn, reqBo));

        // BL_MONITOR_ON
        //
        // 登録値(1)
        InsertClause insClause = new InsertClause();
        int count = 0; // 登録結果件数
        // ヒント句の設定
        HintClause hintClauseIns = new HintClause();
        hintClauseIns.clear();
        hintClauseIns.setComment(HINT_INS);

        insClause.clear();
        if (reqBo.getTaiouId() != NullValueConstants.LONG_NULL
                && reqBo.getTaiouId() != DB_INT_NULL) {
            insClause.longColumn("A_TAIOU_ID").setValue(reqBo.getTaiouId());
        }
        if (reqBo.getTaiouNo() != null
                && reqBo.getTaiouNo().length() != 0) {
            insClause.stringColumn("A_TAIOU_NO").setValue(reqBo.getTaiouNo());
        }
        if (reqBo.getJohosbtCd() != NullValueConstants.INT_NULL
                && reqBo.getJohosbtCd() != DB_INT_NULL) {
            insClause.intColumn("A_JOHOSBT_CD").setValue(reqBo.getJohosbtCd());
        } else {
            insClause.intColumn("A_JOHOSBT_CD").setValue(ZERO);
        }
        if (reqBo.getJohokbnCd() != NullValueConstants.INT_NULL
                && reqBo.getJohokbnCd() != DB_INT_NULL) {
            insClause.intColumn("A_JOHOKBN_CD").setValue(reqBo.getJohokbnCd());
        } else {
            insClause.intColumn("A_JOHOKBN_CD").setValue(ZERO);
        }
        // 対応状態ＣＤ  （登録なので０を設定する。）
        insClause.intColumn("A_TAIOU_JYOUTAI").setValue(TaiouJyoutaiCdConstants.YET);

        if (reqBo.getTaiocyuFlg() != NullValueConstants.INT_NULL
                && reqBo.getTaiocyuFlg() != DB_INT_NULL) {
            insClause.intColumn("A_TAIOCYU_FLG").setValue(reqBo.getTaiocyuFlg());
        } else {
            insClause.intColumn("A_TAIOCYU_FLG").setValue(ZERO);
        }
        // 故障カード有無フラグ                    （カードがあるとき有り、ないとき無し）
        insClause.intColumn("A_TCARD_UM_FLG").setValue(reqBo.getFdcInfoNum() <= 0 ? 0 : 1);
        if (reqBo.getTaiouYusenCd() != NullValueConstants.INT_NULL
                && reqBo.getTaiouYusenCd() != DB_INT_NULL) {
            insClause.intColumn("A_TAIOU_YUSEN_CD").setValue(reqBo.getTaiouYusenCd());
        }
        // 情報公開フラグ
        insClause.intColumn("A_JOHOSBT_FLG").setValue(reqBo.getMakerNum() <= 0 ? 0 : 1);

        if (reqBo.getHaSitenCd() != NullValueConstants.INT_NULL
                && reqBo.getHaSitenCd() != DB_INT_NULL) {
            insClause.intColumn("A_HA_SITEN_CD").setValue(reqBo.getHaSitenCd());
        }

        if (reqBo.getTaiouHakkouKnm() != null
                && reqBo.getTaiouHakkouKnm().length() != 0) {
            insClause.stringColumn("A_TAIOU_HAKKOU_KNM").setValue(reqBo.getTaiouHakkouKnm());
        }
        if (reqBo.getTaiouHakkouBnm() != null
                && reqBo.getTaiouHakkouBnm().length() != 0) {
            insClause.stringColumn("A_TAIOU_HAKKOU_BNM").setValue(reqBo.getTaiouHakkouBnm());
        }
        if (reqBo.getPersonalUserId() != null
                && reqBo.getPersonalUserId().length() != 0) {
            insClause.stringColumn("A_USER_ID").setValue(reqBo.getPersonalUserId());
        }
        if (reqBo.getTaiouHakkouNm() != null
                && reqBo.getTaiouHakkouNm().length() != 0) {
            insClause.stringColumn("A_TAIOU_HAKKOU_NM").setValue(reqBo.getTaiouHakkouNm());
        }
        if (reqBo.getHaUserKbnCd() != NullValueConstants.INT_NULL
                && reqBo.getHaUserKbnCd() != DB_INT_NULL) {
            insClause.intColumn("A_HA_USERKBN_CD").setValue(reqBo.getHaUserKbnCd());
        }

        insClause.timestampColumn("A_TAIOU_HAKKOU_MDT").setSysdate();

        if (reqBo.getTaiouEndKnm() != null
                && reqBo.getTaiouEndKnm().length() != 0) {
            insClause.stringColumn("A_TAIOU_END_KNM").setValue(reqBo.getTaiouEndKnm());
        }
        if (reqBo.getTaiouEndBnm() != null
                && reqBo.getTaiouEndBnm().length() != 0) {
            insClause.stringColumn("A_TAIOU_END_BNM").setValue(reqBo.getTaiouEndBnm());
        }
        if (reqBo.getTaiouEndNm() != null
                && reqBo.getTaiouEndNm().length() != 0) {
            insClause.stringColumn("A_TAIOU_END_NM").setValue(reqBo.getTaiouEndNm());
        }
        if (reqBo.getSitenCd() != NullValueConstants.INT_NULL
                && reqBo.getSitenCd() != DB_INT_NULL) {
            insClause.intColumn("A_SITEN_CD").setValue(reqBo.getSitenCd());
        }
        if (reqBo.getSitenRid() != NullValueConstants.LONG_NULL
                && reqBo.getSitenRid() != DB_INT_NULL) {
            insClause.longColumn("A_SITEN_RID").setValue(reqBo.getSitenRid());
        }
        if (reqBo.getEigyoCd() != NullValueConstants.INT_NULL
                && reqBo.getEigyoCd() != DB_INT_NULL) {
            insClause.intColumn("A_EIGYO_CD").setValue(reqBo.getEigyoCd());
        }
        if (reqBo.getEigyoRid() != NullValueConstants.LONG_NULL
                && reqBo.getEigyoRid() != DB_INT_NULL) {
            insClause.longColumn("A_EIGYO_RID").setValue(reqBo.getEigyoRid());
        }
        if (reqBo.getScCd() != NullValueConstants.INT_NULL
                && reqBo.getScCd() != DB_INT_NULL) {
            insClause.intColumn("A_SC_CD").setValue(reqBo.getScCd());
        }
        if (reqBo.getScRid() != NullValueConstants.LONG_NULL
                && reqBo.getScRid() != DB_INT_NULL) {
            insClause.longColumn("A_SC_RID").setValue(reqBo.getScRid());
        }
        if (reqBo.getBillId() != null
                && reqBo.getBillId().length() != 0) {
            insClause.stringColumn("A_BILL_ID").setValue(reqBo.getBillId());
        }
        if (reqBo.getBillRid() != NullValueConstants.LONG_NULL
                && reqBo.getBillRid() != DB_INT_NULL) {
            insClause.longColumn("A_BILL_RID").setValue(reqBo.getBillRid());
        }
        if (reqBo.getBillNm() != null
                && reqBo.getBillNm().length() != 0) {
            insClause.stringColumn("A_BILL_TA_NM").setValue(reqBo.getBillNm());
        }
        if (reqBo.getFloorCd() != NullValueConstants.INT_NULL
                && reqBo.getFloorCd() != DB_INT_NULL) {
            insClause.intColumn("A_FLOOR_CD").setValue(reqBo.getFloorCd());
        }
        if (reqBo.getFloorNm() != null
                && reqBo.getFloorNm().length() != 0) {
            insClause.stringColumn("A_FLOOR_TA_NM").setValue(reqBo.getFloorNm());
        }
        if (reqBo.getTaiouSotiSbtCd() != NullValueConstants.INT_NULL
                && reqBo.getTaiouSotiSbtCd() != DB_INT_NULL) {
            insClause.intColumn("A_TAIOU_SOTISBT_CD").setValue(reqBo.getTaiouSotiSbtCd());
        }
        if (reqBo.getSotiId() != null
                && reqBo.getSotiId().length() != 0) {
            insClause.stringColumn("A_SOTI_ID").setValue(reqBo.getSotiId());
        }
        if (reqBo.getKsouchiRid() != NullValueConstants.LONG_NULL
                && reqBo.getKsouchiRid() != DB_INT_NULL) {
            insClause.longColumn("A_KSOUCHI_RID").setValue(reqBo.getKsouchiRid());
        }
        if (reqBo.getTaiouSotNm() != null
                && reqBo.getTaiouSotNm().length() != 0) {
            insClause.stringColumn("A_TAIOU_SOT_NM").setValue(reqBo.getTaiouSotNm());
        }
        if (reqBo.getSotNm2() != null
                && reqBo.getSotNm2().length() != 0) {
            insClause.stringColumn("A_SOT_NM2").setValue(reqBo.getSotNm2());
        }
        if (reqBo.getGoki() != NullValueConstants.INT_NULL
                && reqBo.getGoki() != DB_INT_NULL) {
            insClause.intColumn("A_GOKI").setValue(reqBo.getGoki());
        }
        if (reqBo.getSisnkaiBkRid() != NullValueConstants.LONG_NULL
                && reqBo.getSisnkaiBkRid() != DB_INT_NULL) {
            insClause.longColumn("A_SISNKAI_BK_RID").setValue(reqBo.getSisnkaiBkRid());
        }
        if (reqBo.getSisnkaiSoCd() != NullValueConstants.INT_NULL
                && reqBo.getSisnkaiSoCd() != DB_INT_NULL) {
            insClause.intColumn("A_SISNKAI_SOTA_CD").setValue(reqBo.getSisnkaiSoCd());
        }
        if (reqBo.getSisnkaiSoRid() != NullValueConstants.LONG_NULL
                && reqBo.getSisnkaiSoRid() != DB_INT_NULL) {
            insClause.longColumn("A_SISNKAI_SO_RID").setValue(reqBo.getSisnkaiSoRid());
        }
        if (reqBo.getSisnkaiTaNm() != null
                && reqBo.getSisnkaiTaNm().length() != 0) {
            insClause.stringColumn("A_SISNKAI_TA_NM").setValue(reqBo.getSisnkaiTaNm());
        }
        if (reqBo.getSisnjghbCd() != NullValueConstants.INT_NULL
                && reqBo.getSisnjghbCd() != DB_INT_NULL) {
            insClause.intColumn("A_SISNJGHB_CD").setValue(reqBo.getSisnjghbCd());
        }
        if (reqBo.getSisnjgbuCd() != NullValueConstants.INT_NULL
                && reqBo.getSisnjgbuCd() != DB_INT_NULL) {
            insClause.intColumn("A_SISNJGBU_CD").setValue(reqBo.getSisnjgbuCd());
        }
        if (reqBo.getSisnjgshCd() != NullValueConstants.INT_NULL
                && reqBo.getSisnjgshCd() != DB_INT_NULL) {
            insClause.intColumn("A_SISNJGSH_CD").setValue(reqBo.getSisnjgshCd());
        }
        if (reqBo.getSisnjgshRid() != NullValueConstants.LONG_NULL
                && reqBo.getSisnjgshRid() != DB_INT_NULL) {
            insClause.longColumn("A_SISNJGSH_RID").setValue(reqBo.getSisnjgshRid());
        }
        if (reqBo.getSisnjgshNm() != null
                && reqBo.getSisnjgshNm().length() != 0) {
            insClause.stringColumn("A_SISNJGSH_NM").setValue(reqBo.getSisnjgshNm());
        }
        if (reqBo.getUnitSu() != NullValueConstants.INT_NULL
                && reqBo.getUnitSu() != DB_INT_NULL) {
            insClause.intColumn("A_UNIT_SU").setValue(reqBo.getUnitSu());
        }
        //CWK2-0098MA 削除開始
        //// 警報継続中フラグ:入力．情報種別CDが警報であり、かつ発生・復旧フラグ＝発生の時１を設定する。
        //int keizokuFlg = KeizokuFlgConstants.OFF; // 継続中フラグ
        //if (JohosbtCdConstants.ALARM == reqBo.getJohosbtCd()
        //        && (reqBo.getHukuDt() == null
        //                || reqBo.getHukuDt().getTime() == new Timestamp(0).getTime())) {
        //    keizokuFlg = KeizokuFlgConstants.ON;
        //}
        //
        //insClause.intColumn("A_KEIZOKU_FLG").setValue(keizokuFlg);
        // 警報継続中フラグ 警報継続なしを設定
        insClause.intColumn("A_KEIZOKU_FLG").setValue(KeizokuFlgConstants.OFF);
        //CWK2-0098MA 削除終了

        if (reqBo.getHatuDt() != null) {
            insClause.timestampColumn("A_HATU_DT").setValue(reqBo.getHatuDt());

            // 監視対象の場合、下記発生日を登録する。
            // ユニークインデックスの発生日をセットします。
            // 年月日以外の部分を切り捨てて（初期化して）、再度Timestamp型に修正します。
            if (reqBo.getJohokbnCd() == JohoKbnCdConstants.BL_MONITOR_ON
                    || reqBo.getJohokbnCd() == JohoKbnCdConstants.EXBIZ_MONITOR_ON) {
                String strNowDt = reqBo.getHatuDt().toString();
                insClause.timestampColumn("A_HATU_YMD").
                    setValue(Timestamp.valueOf(strNowDt.substring(0, 10) + INIT_HHMISS));
            }
        } else {
            // 現在日付を取得します。
            Calendar cal = Calendar.getInstance();
            Timestamp now = new Timestamp(cal.getTimeInMillis());

            // ユニークインデックスの発生日をセットします。
            // 年月日以外の部分を切り捨てて（初期化して）、再度Timestamp型に修正します。
            String strNowDt = now.toString();
            insClause.timestampColumn("A_HATU_YMD").
                setValue(Timestamp.valueOf(strNowDt.substring(0, 10) + INIT_HHMISS));

        }
        if (reqBo.getHukuDt() != null
                && reqBo.getHukuDt().getTime() != new Timestamp(0).getTime()) {
            insClause.timestampColumn("A_HUKU_DT").setValue(reqBo.getHukuDt());
        }

        //CWK2-0176PT2 削除開始
        //if (reqBo.getHukuDt() != null
        //        && reqBo.getHukuDt().getTime() != new Timestamp(0).getTime()) {
        //    // 「入力．発生復旧フラグ」の値=「復旧」のとき、値を設定する。
        //    if (reqBo.getKeihodtSbt() != NullValueConstants.INT_NULL) {
        //        insClause.intColumn("A_KEIHODT_FU_SBT").setValue(reqBo.getKeihodtSbt());
        //    }
        //} else {
        //    // 警報日時識別
        //    // 「 入力．発生復旧フラグ」の値=「発生」のとき、値を設定する。
        //
        //    if (reqBo.getKeihodtSbt() != NullValueConstants.INT_NULL) {
        //        insClause.intColumn("A_KEIHODT_HA_SBT").setValue(reqBo.getKeihodtSbt());
        //    }
        //}
        //CWK2-0176PT2 削除終了

        if (reqBo.getKeihoId() != NullValueConstants.LONG_NULL
                && reqBo.getKeihoId() != DB_INT_NULL) {
            insClause.longColumn("A_KEIHO_ID").setValue(reqBo.getKeihoId());
            //CWK2-0176PT2 追加開始
            if (reqBo.getHukuDt() != null
                    && reqBo.getHukuDt().getTime() != new Timestamp(0).getTime()) {
                // 「入力．発生復旧フラグ」の値=「復旧」のとき、値を設定する。
                if (reqBo.getKeihodtSbt() != NullValueConstants.INT_NULL) {
                    insClause.intColumn("A_KEIHODT_FU_SBT").setValue(reqBo.getKeihodtSbt());
                }
            } else {
                // 警報日時識別
                // 「 入力．発生復旧フラグ」の値=「発生」のとき、値を設定する。

                if (reqBo.getKeihodtSbt() != NullValueConstants.INT_NULL) {
                    insClause.intColumn("A_KEIHODT_HA_SBT").setValue(reqBo.getKeihodtSbt());
                }
            }
            if (reqBo.getKeihouCd() != NullValueConstants.INT_NULL
                    && reqBo.getKeihouCd() != DB_INT_NULL) {
                insClause.intColumn("A_KEIHOU_CD").setValue(reqBo.getKeihouCd());
            }
            if (reqBo.getKeihoSibtCd() != NullValueConstants.INT_NULL
                    && reqBo.getKeihoSibtCd() != DB_INT_NULL) {
                insClause.intColumn("A_KEIHO_SIBT_CD").setValue(reqBo.getKeihoSibtCd());
            }
            if (reqBo.getkeihoSistCd() != NullValueConstants.INT_NULL
                    && reqBo.getkeihoSistCd() != DB_INT_NULL) {
                insClause.intColumn("A_KEIHO_SIST_CD").setValue(reqBo.getkeihoSistCd());
            }
            //CWK2-0176PT2 追加終了
        }
        //CWK2-0176PT2 削除開始
        //if (reqBo.getKeihouCd() != NullValueConstants.INT_NULL
        //        && reqBo.getKeihouCd() != DB_INT_NULL) {
        //    insClause.intColumn("A_KEIHOU_CD").setValue(reqBo.getKeihouCd());
        //}
        //CWK2-0176PT2 削除終了
        if (reqBo.getKeihouNm() != null
                && reqBo.getKeihouNm().length() != 0) {
            insClause.stringColumn("A_KEIHOU_TA_NM").setValue(reqBo.getKeihouNm());
        }
        if (reqBo.getKeihousbtCd() != NullValueConstants.INT_NULL
                && reqBo.getKeihousbtCd() != DB_INT_NULL) {
            insClause.intColumn("A_KEIHOUSBT_CD").setValue(reqBo.getKeihousbtCd());
        }
        if (reqBo.getKeihousbtNm() != null
                && reqBo.getKeihousbtNm().length() != 0) {
            insClause.stringColumn("A_KEIHOUSBT_NM").setValue(reqBo.getKeihousbtNm());
        }
        //CWK2-0176PT2 削除開始
        //if (reqBo.getKeihoSibtCd() != NullValueConstants.INT_NULL
        //        && reqBo.getKeihoSibtCd() != DB_INT_NULL) {
        //    insClause.intColumn("A_KEIHO_SIBT_CD").setValue(reqBo.getKeihoSibtCd());
        //}
        //if (reqBo.getkeihoSistCd() != NullValueConstants.INT_NULL
        //        && reqBo.getkeihoSistCd() != DB_INT_NULL) {
        //    insClause.intColumn("A_KEIHO_SIST_CD").setValue(reqBo.getkeihoSistCd());
        //}
        //CWK2-0176PT2 削除終了
        if (reqBo.getTaioubunruiCd() != NullValueConstants.INT_NULL
                && reqBo.getTaioubunruiCd() != DB_INT_NULL) {
            insClause.intColumn("A_TAIOUBUNRUI_CD").setValue(reqBo.getTaioubunruiCd());
        }
        if (reqBo.getTaioubunruiNm() != null
                && reqBo.getTaioubunruiNm().length() != 0) {
            insClause.stringColumn("A_TAIOUBUNRUI_NM").setValue(reqBo.getTaioubunruiNm());
        }
        if (reqBo.getTokuteiOnFlg() != NullValueConstants.INT_NULL
                && reqBo.getTokuteiOnFlg() != DB_INT_NULL) {
            insClause.intColumn("A_TOKUTEI_FLG").setValue(reqBo.getTokuteiOnFlg());
        } else {
            insClause.intColumn("A_TOKUTEI_FLG").setValue(ZERO);
        }
        if (reqBo.getTidenGain() != NullValueConstants.INT_NULL
                && reqBo.getTidenGain() != DB_INT_NULL) {
            insClause.intColumn("A_TIDEN_GEIN_CD").setValue(reqBo.getTidenGain());
        }
        insClause.intColumn("A_ZEROHOU_CD").setValue(ZerohouCdConstants.YET);
        insClause.intColumn("A_ZEROHOU_SU").setValue(ZERO);
        insClause.intColumn("A_ZEROHOU_E").setValue(ZERO);
        insClause.intColumn("A_REN_DEN_CD").setValue(RenDenCdConstants.YET);
        insClause.intColumn("A_KAKETUKE_RE_CD").setValue(KaketukeReCdConstants.YET);
        insClause.intColumn("A_KAKETUKE_CD").setValue(KaketukeCdConstants.YET);
        insClause.intColumn("A_SYUURI_CD").setValue(SyuuriCdConstants.YET);
        insClause.intColumn("A_EKNSA_CD").setValue(EKnsaConstants.YET);
        insClause.intColumn("A_REN_END_CD").setValue(RenEndCdConstants.YET);
        insClause.intColumn("A_REN_END_E").setValue(ZERO);

        if (reqBo.getScHikitugiFlg() != NullValueConstants.INT_NULL
                && reqBo.getScHikitugiFlg() != DB_INT_NULL) {
            insClause.intColumn("A_SC_HIKITUGI_FLG").setValue(reqBo.getScHikitugiFlg());
        } else {
            insClause.intColumn("A_SC_HIKITUGI_FLG").setValue(ZERO);
        }
        if (reqBo.getSyukeiKbn() != null
                && reqBo.getSyukeiKbn().length() != 0) {
            insClause.stringColumn("A_SYUKEI_KBN").setValue(reqBo.getSyukeiKbn());
        }
        if (reqBo.getKiji400() != null
                && reqBo.getKiji400().length() != 0) {
            insClause.stringColumn("A_KIJI_400").setValue(reqBo.getKiji400());
        }
        insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        if (reqBo.getPersonalUserId() != null
                && reqBo.getPersonalUserId().length() != 0) {
            insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getPersonalUserId());
        }
        if (reqBo.getKyoyuFlg() != NullValueConstants.INT_NULL
                && reqBo.getKyoyuFlg() != DB_INT_NULL) {
            insClause.intColumn("A_KYOYU_FLG").setValue(reqBo.getKyoyuFlg());
        } else {
            insClause.intColumn("A_KYOYU_FLG").setValue(ZERO);
        }

        if (reqBo.getJohokbnCd() == JohoKbnCdConstants.BL_MONITOR_ON
                || reqBo.getJohokbnCd() == JohoKbnCdConstants.EXBIZ_MONITOR_ON) {
            // ユニークインデックスのパターンＣＤを設定します。
            insClause.intColumn("A_MNGUNIT_CD").
                setValue(editPtn(reqBo.getJohokbnCd(), reqBo.getTaiouYusenCd(), reqBo.getKeihousbtCd()));

            // ユニークインデックスの対象ＩＤを設定（監視装置ＩＤ）します。
            //CWK2-0083PT2 修正開始
            //insClause.stringColumn("A_MNGOBJ_ID").setValue(reqBo.getSotiId());
            if (reqBo.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
                insClause.stringColumn("A_MNGOBJ_ID").setValue(reqBo.getBillId());
            } else {
                insClause.stringColumn("A_MNGOBJ_ID").setValue(reqBo.getSotiId());
            }
            //CWK2-0083PT2 修正終了
        }
        //CWK2-0140SP 追加開始
        if (reqBo.getOpcHyoujiFlg() != NullValueConstants.INT_NULL
                && reqBo.getOpcHyoujiFlg() != DB_INT_NULL) {
            insClause.intColumn("A_OPC_HYOUJI_FLG").setValue(reqBo.getOpcHyoujiFlg());
        }
        //CWK2-0140SP 追加終了
        try {
            // 処理実行
            count = SimpleSQLExecuter.insert(conn, "E_TAIOU", insClause, hintClauseIns);
        } catch (SQLException e) {
//            throw e;
            // 一意制約エラー
            // v2_2-23 変更開始
//            if (e.getErrorCode() == 1) {
//                count = 0;
//            } else {
//                throw e;
//            }
            if (MHH.isDebug()) {
                MHH.debug("#####ＳＱＬエラー:" + e.getMessage() + " END");
            }
            throw e;
            // v2_2-23 変更終了
        }

        if (MHH.isDebug()) {
            if (count == 1) {
                MHH.debug("□OK : insert(Simple)");
            }
            MHH.debug("#####対応基本登録処理 END");
        }
        return count;
    }

    /**
     * <p>[概 要] 対応基本の更新(SQL実行)を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo 更新情報
     * @param componentContext コンテキスト
     * @param fBo 更新前基本情報
     * @return 更新結果件数
     * @throws SQLException SQL例外
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     */
    private int update(DBConnection conn,
                        SComSupportBasicEntryBO reqBo,
                        BusinessComponentContext componentContext,
                        SComSupportBasicEntryBO fBo)
                throws SQLException, BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("#####対応基本更新処理(SQL実行) START ");
        }

        // レスポンスBO
        SComSupportBasicEntryBO resBo = new SComSupportBasicEntryBO();

        // 現在日付の取得
        Calendar calendar = Calendar.getInstance();
        Timestamp now = new Timestamp(calendar.getTimeInMillis());

        // BL_MONITOR_ON
        //
        // 更新値
        UpdateClause updClause = new UpdateClause();
        WhereClause where = new WhereClause();

        int count = 0; // 更新結果件数
        // ヒント句の設定
        HintClause hintClauseUpd = new HintClause();
        hintClauseUpd.clear();
        hintClauseUpd.setComment(HINT_UPD);

        updClause.clear();
        where.clear();

        //CWK2-0083PT2 追加開始
        // 発生日時、復旧日時は秒のみの変更は 変更前と同じとして扱い、更新しない。(更新前情報で上書く)
        if (reqBo.getHatuDt() != null) {
            if (timeCheck(reqBo.getHatuDt(), fBo.getHatuDt())
                    && (reqBo.getHatuDt().getTime() != fBo.getHatuDt().getTime())) {
                // YYYYMMDDHHMI までの情報が同値で 秒の単位のみ値が一致しない場合は、取得元の値で変更処理を行う。
                reqBo.setHatuDt(fBo.getHatuDt());
            }
        }
        if (reqBo.getHukuDt() != null
                && reqBo.getHukuDt().getTime() != new Timestamp(0).getTime()
                && fBo.getHukuDt() != null
                && fBo.getHukuDt().getTime() != new Timestamp(0).getTime()) {
            if (timeCheck(reqBo.getHukuDt(), fBo.getHukuDt())
                    && (reqBo.getHukuDt().getTime() != fBo.getHukuDt().getTime())) {
                // YYYYMMDDHHMI までの情報が同値で 秒の単位のみ値が一致しない場合は、取得元の値で変更処理を行う。
                reqBo.setHukuDt(fBo.getHukuDt());
            }
        }
        //CWK2-0083PT2 追加終了

        if (reqBo.getJohosbtCd() != NullValueConstants.INT_NULL) {
            if (reqBo.getJohosbtCd() == DB_INT_NULL) {
                updClause.intColumn("A_JOHOSBT_CD").setNull();
            } else {
                updClause.intColumn("A_JOHOSBT_CD").setValue(reqBo.getJohosbtCd());
            }
        }
        if (reqBo.getJohokbnCd() != NullValueConstants.INT_NULL) {
            if (reqBo.getJohokbnCd() == DB_INT_NULL) {
                updClause.intColumn("A_JOHOKBN_CD").setNull();
            } else {
                updClause.intColumn("A_JOHOKBN_CD").setValue(reqBo.getJohokbnCd());
            }
        }
        if (reqBo.getTaiouYusenCd() != NullValueConstants.INT_NULL) {
            if (reqBo.getTaiouYusenCd() == DB_INT_NULL) {
                updClause.intColumn("A_TAIOU_YUSEN_CD").setNull();
            } else {
                updClause.intColumn("A_TAIOU_YUSEN_CD").setValue(reqBo.getTaiouYusenCd());
            }
        }
        if (reqBo.getTaiouHakkouKnm() != null) {
            if (reqBo.getTaiouHakkouKnm().length() == 0) {
                updClause.stringColumn("A_TAIOU_HAKKOU_KNM").setNull();
            } else {
                updClause.stringColumn("A_TAIOU_HAKKOU_KNM").setValue(reqBo.getTaiouHakkouKnm());
            }
        }
        if (reqBo.getTaiouHakkouBnm() != null) {
            if (reqBo.getTaiouHakkouBnm().length() == 0) {
                updClause.stringColumn("A_TAIOU_HAKKOU_BNM").setNull();
            } else {
                updClause.stringColumn("A_TAIOU_HAKKOU_BNM").setValue(reqBo.getTaiouHakkouBnm());
            }
        }
        if (reqBo.getTaiouHakkouNm() != null) {
            if (reqBo.getTaiouHakkouNm().length() == 0) {
                updClause.stringColumn("A_TAIOU_HAKKOU_NM").setNull();
            } else {
                updClause.stringColumn("A_TAIOU_HAKKOU_NM").setValue(reqBo.getTaiouHakkouNm());
            }
        }
        if (reqBo.getTaiouEndKnm() != null) {
            if (reqBo.getTaiouEndKnm().length() == 0) {
                updClause.stringColumn("A_TAIOU_END_KNM").setNull();
            } else {
                updClause.stringColumn("A_TAIOU_END_KNM").setValue(reqBo.getTaiouEndKnm());
            }
        }
        if (reqBo.getTaiouEndBnm() != null) {
            if (reqBo.getTaiouEndBnm().length() == 0) {
                updClause.stringColumn("A_TAIOU_END_BNM").setNull();
            } else {
                updClause.stringColumn("A_TAIOU_END_BNM").setValue(reqBo.getTaiouEndBnm());
            }
        }
        if (reqBo.getTaiouEndNm() != null) {
            if (reqBo.getTaiouEndNm().length() == 0) {
                updClause.stringColumn("A_TAIOU_END_NM").setNull();
            } else {
                updClause.stringColumn("A_TAIOU_END_NM").setValue(reqBo.getTaiouEndNm());
            }
        }
        if (reqBo.getScHikitugiFlg() != NullValueConstants.INT_NULL) {
            if (reqBo.getScHikitugiFlg() == DB_INT_NULL) {
                updClause.intColumn("A_SC_HIKITUGI_FLG").setNull();
            } else {
                updClause.intColumn("A_SC_HIKITUGI_FLG").setValue(reqBo.getScHikitugiFlg());
            }
        }
        if (reqBo.getSitenCd() != NullValueConstants.INT_NULL) {
            if (reqBo.getSitenCd() == DB_INT_NULL) {
                updClause.intColumn("A_SITEN_CD").setNull();
            } else {
                updClause.intColumn("A_SITEN_CD").setValue(reqBo.getSitenCd());
            }
        }
        if (reqBo.getSitenRid() != NullValueConstants.LONG_NULL) {
            if (reqBo.getSitenRid() == DB_INT_NULL) {
                updClause.longColumn("A_SITEN_RID").setNull();
            } else {
                updClause.longColumn("A_SITEN_RID").setValue(reqBo.getSitenRid());
            }
        }
        if (reqBo.getEigyoCd() != NullValueConstants.INT_NULL) {
            if (reqBo.getEigyoCd() == DB_INT_NULL) {
                updClause.intColumn("A_EIGYO_CD").setNull();
            } else {
                updClause.intColumn("A_EIGYO_CD").setValue(reqBo.getEigyoCd());
            }
        }
        if (reqBo.getEigyoRid() != NullValueConstants.LONG_NULL) {
            if (reqBo.getEigyoRid() == DB_INT_NULL) {
                updClause.longColumn("A_EIGYO_RID").setNull();
            } else {
                updClause.longColumn("A_EIGYO_RID").setValue(reqBo.getEigyoRid());
            }
        }
        if (reqBo.getScCd() != NullValueConstants.INT_NULL) {
            if (reqBo.getScCd() == DB_INT_NULL) {
                updClause.intColumn("A_SC_CD").setNull();
            } else {
                updClause.intColumn("A_SC_CD").setValue(reqBo.getScCd());
            }
        }
        if (reqBo.getScRid() != NullValueConstants.LONG_NULL) {
            if (reqBo.getScRid() == DB_INT_NULL) {
                updClause.longColumn("A_SC_RID").setNull();
            } else {
                updClause.longColumn("A_SC_RID").setValue(reqBo.getScRid());
            }
        }
        if (reqBo.getBillId() != null) {
            if (reqBo.getBillId().length() == 0) {
                updClause.stringColumn("A_BILL_ID").setNull();
            } else {
                updClause.stringColumn("A_BILL_ID").setValue(reqBo.getBillId());
            }
        }
        if (reqBo.getBillRid() != NullValueConstants.LONG_NULL) {
            if (reqBo.getBillRid() == DB_INT_NULL) {
                updClause.longColumn("A_BILL_RID").setNull();
            } else {
                updClause.longColumn("A_BILL_RID").setValue(reqBo.getBillRid());
            }
        }
        if (reqBo.getBillNm() != null) {
            if (reqBo.getBillNm().length() == 0) {
                updClause.stringColumn("A_BILL_TA_NM").setNull();
            } else {
                updClause.stringColumn("A_BILL_TA_NM").setValue(reqBo.getBillNm());
            }
        }
        if (reqBo.getFloorCd() != NullValueConstants.INT_NULL) {
            if (reqBo.getFloorCd() == DB_INT_NULL) {
                updClause.intColumn("A_FLOOR_CD").setNull();
            } else {
                updClause.intColumn("A_FLOOR_CD").setValue(reqBo.getFloorCd());
            }
        }
        if (reqBo.getFloorNm() != null) {
            if (reqBo.getFloorNm().length() == 0) {
                updClause.stringColumn("A_FLOOR_TA_NM").setNull();
            } else {
                updClause.stringColumn("A_FLOOR_TA_NM").setValue(reqBo.getFloorNm());
            }
        }
        if (reqBo.getTaiouSotiSbtCd() != NullValueConstants.INT_NULL) {
            if (reqBo.getTaiouSotiSbtCd() == DB_INT_NULL) {
                updClause.intColumn("A_TAIOU_SOTISBT_CD").setNull();
            } else {
                updClause.intColumn("A_TAIOU_SOTISBT_CD").setValue(reqBo.getTaiouSotiSbtCd());
            }
        }
        if (reqBo.getSotiId() != null) {
            if (reqBo.getSotiId().length() == 0) {
                updClause.stringColumn("A_SOTI_ID").setNull();
            } else {
                updClause.stringColumn("A_SOTI_ID").setValue(reqBo.getSotiId());
            }
        }
        if (reqBo.getKsouchiRid() != NullValueConstants.LONG_NULL) {
            if (reqBo.getKsouchiRid() == DB_INT_NULL) {
                updClause.longColumn("A_KSOUCHI_RID").setNull();
            } else {
                updClause.longColumn("A_KSOUCHI_RID").setValue(reqBo.getKsouchiRid());
            }
        }
        if (reqBo.getTaiouSotNm() != null) {
            if (reqBo.getTaiouSotNm().length() == 0) {
                updClause.stringColumn("A_TAIOU_SOT_NM").setNull();
            } else {
                updClause.stringColumn("A_TAIOU_SOT_NM").setValue(reqBo.getTaiouSotNm());
            }
        }
        if (reqBo.getSotNm2() != null) {
            if (reqBo.getSotNm2().length() == 0) {
                updClause.stringColumn("A_SOT_NM2").setNull();
            } else {
                updClause.stringColumn("A_SOT_NM2").setValue(reqBo.getSotNm2());
            }
        }
        if (reqBo.getGoki() != NullValueConstants.INT_NULL) {
            if (reqBo.getGoki() == DB_INT_NULL) {
                updClause.intColumn("A_GOKI").setNull();
            } else {
                updClause.intColumn("A_GOKI").setValue(reqBo.getGoki());
            }
        }
        if (reqBo.getSisnkaiSoCd() != NullValueConstants.INT_NULL) {
            if (reqBo.getSisnkaiSoCd() == DB_INT_NULL) {
                updClause.intColumn("A_SISNKAI_SOTA_CD").setNull();
            } else {
                updClause.intColumn("A_SISNKAI_SOTA_CD").setValue(reqBo.getSisnkaiSoCd());
            }
        }
        if (reqBo.getSisnkaiSoRid() != NullValueConstants.LONG_NULL) {
            if (reqBo.getSisnkaiSoRid() == DB_INT_NULL) {
                updClause.longColumn("A_SISNKAI_SO_RID").setNull();
            } else {
                updClause.longColumn("A_SISNKAI_SO_RID").setValue(reqBo.getSisnkaiSoRid());
            }
        }
        if (reqBo.getSisnkaiBkRid() != NullValueConstants.LONG_NULL) {
            if (reqBo.getSisnkaiBkRid() == DB_INT_NULL) {
                updClause.longColumn("A_SISNKAI_BK_RID").setNull();
            } else {
                updClause.longColumn("A_SISNKAI_BK_RID").setValue(reqBo.getSisnkaiBkRid());
            }
        }
        if (reqBo.getSisnkaiTaNm() != null) {
            if (reqBo.getSisnkaiTaNm().length() == 0) {
                updClause.stringColumn("A_SISNKAI_TA_NM").setNull();
            } else {
                updClause.stringColumn("A_SISNKAI_TA_NM").setValue(reqBo.getSisnkaiTaNm());
            }
        }
        if (reqBo.getSisnjgshCd() != NullValueConstants.INT_NULL) {
            if (reqBo.getSisnjgshCd() == DB_INT_NULL) {
                updClause.intColumn("A_SISNJGSH_CD").setNull();
            } else {
                updClause.intColumn("A_SISNJGSH_CD").setValue(reqBo.getSisnjgshCd());
            }
        }
        if (reqBo.getSisnjgshRid() != NullValueConstants.LONG_NULL) {
            if (reqBo.getSisnjgshRid() == DB_INT_NULL) {
                updClause.longColumn("A_SISNJGSH_RID").setNull();
            } else {
                updClause.longColumn("A_SISNJGSH_RID").setValue(reqBo.getSisnjgshRid());
            }
        }
        if (reqBo.getSisnjgshNm() != null) {
            if (reqBo.getSisnjgshNm().length() == 0) {
                updClause.stringColumn("A_SISNJGSH_NM").setNull();
            } else {
                updClause.stringColumn("A_SISNJGSH_NM").setValue(reqBo.getSisnjgshNm());
            }
        }

        if (reqBo.getHatuDt() != null) {
            updClause.timestampColumn("A_HATU_DT").setValue(reqBo.getHatuDt());

            if (fBo.getTaiouJyoutai() != TaiouJyoutaiCdConstants.FIN) {
                // ユニークインデックスの発生日をセットします。
                // 年月日以外の部分を切り捨てて（初期化して）、再度Timestamp型に修正します。
                if (reqBo.getJohokbnCd() == JohoKbnCdConstants.BL_MONITOR_ON
                        || reqBo.getJohokbnCd() == JohoKbnCdConstants.EXBIZ_MONITOR_ON) {
                        String strNowDt = reqBo.getHatuDt().toString();
                        updClause.timestampColumn("A_HATU_YMD").
                            setValue(Timestamp.valueOf(strNowDt.substring(0, 10) + INIT_HHMISS));
                }
            } else {
                updClause.timestampColumn("A_HATU_YMD").setNull();
            }
        }
        if (reqBo.getHukuDt() != null) {
            if (reqBo.getHukuDt().getTime() == new Timestamp(0).getTime()) {
                updClause.timestampColumn("A_HUKU_DT").setNull();
            } else {
                updClause.timestampColumn("A_HUKU_DT").setValue(reqBo.getHukuDt());
            }
        }

        if (reqBo.getKeihousbtCd() != NullValueConstants.INT_NULL) {
            if (reqBo.getKeihousbtCd() == DB_INT_NULL) {
                updClause.intColumn("A_KEIHOUSBT_CD").setNull();
            } else {
                updClause.intColumn("A_KEIHOUSBT_CD").setValue(reqBo.getKeihousbtCd());
            }
        }
        if (reqBo.getKeihousbtNm() != null) {
            if (reqBo.getKeihousbtNm().length() == 0) {
                updClause.stringColumn("A_KEIHOUSBT_NM").setNull();
            } else {
                updClause.stringColumn("A_KEIHOUSBT_NM").setValue(reqBo.getKeihousbtNm());
            }
        }
        if (reqBo.getTaioubunruiCd() != NullValueConstants.INT_NULL) {
            if (reqBo.getTaioubunruiCd() == DB_INT_NULL) {
                updClause.intColumn("A_TAIOUBUNRUI_CD").setNull();
            } else {
                updClause.intColumn("A_TAIOUBUNRUI_CD").setValue(reqBo.getTaioubunruiCd());
            }
        }
        if (reqBo.getTaioubunruiNm() != null) {
            if (reqBo.getTaioubunruiNm().length() == 0) {
                updClause.stringColumn("A_TAIOUBUNRUI_NM").setNull();
            } else {
                updClause.stringColumn("A_TAIOUBUNRUI_NM").setValue(reqBo.getTaioubunruiNm());
            }
        }
        if (reqBo.getTidenGain() != NullValueConstants.INT_NULL) {
            if (reqBo.getTidenGain() == DB_INT_NULL) {
                updClause.intColumn("A_TIDEN_GEIN_CD").setNull();
            } else {
                updClause.intColumn("A_TIDEN_GEIN_CD").setValue(reqBo.getTidenGain());
            }
        }
        if (reqBo.getSyukeiKbn() != null) {
            if (reqBo.getSyukeiKbn().length() == 0) {
                updClause.stringColumn("A_SYUKEI_KBN").setNull();
            } else {
                updClause.stringColumn("A_SYUKEI_KBN").setValue(reqBo.getSyukeiKbn());
            }
        }
        if (reqBo.getKiji400() != null) {
            if (reqBo.getKiji400().length() == 0) {
                updClause.stringColumn("A_KIJI_400").setNull();
            } else {
                updClause.stringColumn("A_KIJI_400").setValue(reqBo.getKiji400());
            }
        }

        updClause.timestampColumn("A_REC_TIMESTAMP").setValue(now);

        if (reqBo.getPersonalUserId() != null) {
            if (reqBo.getPersonalUserId().length() == 0) {
                updClause.stringColumn("A_REC_UPDATE_ID").setNull();
            } else {
                updClause.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getPersonalUserId());
            }
        }
        if (reqBo.getKyoyuFlg() != NullValueConstants.INT_NULL) {
            if (reqBo.getKyoyuFlg() == DB_INT_NULL) {
                updClause.intColumn("A_KYOYU_FLG").setNull();
            } else {
                updClause.intColumn("A_KYOYU_FLG").setValue(reqBo.getKyoyuFlg());
            }
        }
        //CWK2-0176PT2 削除開始
        //if (reqBo.getKeihouCd() != NullValueConstants.INT_NULL) {
        //    if (reqBo.getKeihouCd() == DB_INT_NULL) {
        //        updClause.intColumn("A_KEIHOU_CD").setNull();
        //    } else {
        //        updClause.intColumn("A_KEIHOU_CD").setValue(reqBo.getKeihouCd());
        //    }
        //}
        //CWK2-0176PT2 削除終了
        if (reqBo.getKeihouNm() != null) {
            if (reqBo.getKeihouNm().length() == 0) {
                updClause.stringColumn("A_KEIHOU_TA_NM").setNull();
            } else {
                updClause.stringColumn("A_KEIHOU_TA_NM").setValue(reqBo.getKeihouNm());
            }
        }
        if (reqBo.getSisnjghbCd() != NullValueConstants.INT_NULL) {
            if (reqBo.getSisnjghbCd() == DB_INT_NULL) {
                updClause.intColumn("A_SISNJGHB_CD").setNull();
            } else {
                updClause.intColumn("A_SISNJGHB_CD").setValue(reqBo.getSisnjghbCd());
            }
        }
        if (reqBo.getSisnjgbuCd() != NullValueConstants.INT_NULL) {
            if (reqBo.getSisnjgbuCd() == DB_INT_NULL) {
                updClause.intColumn("A_SISNJGBU_CD").setNull();
            } else {
                updClause.intColumn("A_SISNJGBU_CD").setValue(reqBo.getSisnjgbuCd());
            }
        }
        if (reqBo.getTokuteiOnFlg() != NullValueConstants.INT_NULL) {
            if (reqBo.getTokuteiOnFlg() == DB_INT_NULL) {
                updClause.intColumn("A_TOKUTEI_FLG").setValue(ZERO);
            } else {
                updClause.intColumn("A_TOKUTEI_FLG").setValue(reqBo.getTokuteiOnFlg());
            }
        }
        //CWK2-0176PT2 修正開始
        //// 発生日時に値変更があった場合は警報日時識別(発生)の値をクリアする。
        //if (reqBo.getHatuDt() != null) {
        //    if (reqBo.getHatuDt().getTime() != fBo.getHatuDt().getTime()) {
        //        updClause.intColumn("A_KEIHODT_HA_SBT").setNull();
        //    }
        //}
        //// 復旧日時に値変更があった場合は警報日時識別(復旧)の値をクリアする。
        //if (reqBo.getHukuDt() != null
        //        && reqBo.getHukuDt().getTime() != new Timestamp(0).getTime()) {
        //    if (fBo.getHukuDt() != null) {
        //        if (reqBo.getHukuDt().getTime() != fBo.getHukuDt().getTime()) {
        //            updClause.intColumn("A_KEIHODT_FU_SBT").setNull();
        //        }
        //    }
        //}
        if (reqBo.getKeihoId() == DB_INT_NULL) {
            // 警報IDと、警報IDをクリアする場合。
            // CWII-1655 SI 修正行
            // updClause.intColumn("A_KEIHO_ID").setNull();
            updClause.longColumn("A_KEIHO_ID").setNull();
            updClause.intColumn("A_KEIHO_SIBT_CD").setNull();
            updClause.intColumn("A_KEIHO_SIST_CD").setNull();
            updClause.intColumn("A_KEIHOU_CD").setNull();
            updClause.intColumn("A_KEIHODT_HA_SBT").setNull();
            updClause.intColumn("A_KEIHODT_FU_SBT").setNull();
        } else {
            // 発生日時に値変更があった場合は警報日時識別(発生)の値をクリアする。
            if (reqBo.getHatuDt() != null) {
                if (reqBo.getHatuDt().getTime() != fBo.getHatuDt().getTime()) {
                    updClause.intColumn("A_KEIHODT_HA_SBT").setNull();
                }
            }
            // 復旧日時に値変更があった場合は警報日時識別(復旧)の値をクリアする。
            if (reqBo.getHukuDt() != null
                    && reqBo.getHukuDt().getTime() != new Timestamp(0).getTime()) {
                if (fBo.getHukuDt() != null) {
                    if (reqBo.getHukuDt().getTime() != fBo.getHukuDt().getTime()) {
                        updClause.intColumn("A_KEIHODT_FU_SBT").setNull();
                    }
                }
            }
        }
        //CWK2-0176PT2 修正終了

        if (fBo.getTaiouJyoutai() != TaiouJyoutaiCdConstants.FIN) {
            if (reqBo.getJohokbnCd() == JohoKbnCdConstants.BL_MONITOR_ON
                    || reqBo.getJohokbnCd() == JohoKbnCdConstants.EXBIZ_MONITOR_ON) {
                // ユニークインデックスのパターンＣＤを設定します。
                //CWK2-0083PT2 修正開始
                //updClause.intColumn("A_MNGUNIT_CD").
                //    setValue(editPtn(reqBo.getJohokbnCd(), reqBo.getTaiouYusenCd(), reqBo.getKeihousbtCd()));
                int iKeihousbtcd = reqBo.getKeihousbtCd();
                if (iKeihousbtcd == NullValueConstants.INT_NULL
                        || iKeihousbtcd == DB_INT_NULL) {
                    // ユニークインデックス処理対象で、警報種別を持っていない場合は、更新対象外とし、更新前情報を使用する。
                    iKeihousbtcd = fBo.getKeihousbtCd();
                }
                updClause.intColumn("A_MNGUNIT_CD").
                    setValue(editPtn(reqBo.getJohokbnCd(), reqBo.getTaiouYusenCd(), iKeihousbtcd));
                //CWK2-0083PT2 修正終了

                // ユニークインデックスの対象ＩＤを設定（監視装置ＩＤ）します。
                //CWK2-0083PT2 修正開始
                //updClause.stringColumn("A_MNGOBJ_ID").setValue(reqBo.getSotiId());
                if (iKeihousbtcd == KeihouSbtCdConstants.POWER_FAILURE) {
                    updClause.stringColumn("A_MNGOBJ_ID").setValue(reqBo.getBillId());
                } else {
                    updClause.stringColumn("A_MNGOBJ_ID").setValue(reqBo.getSotiId());
                }
                //CWK2-0083PT2 修正終了
            }
        } else {
            // ユニークインデックスのパターンＣＤを設定します。
            updClause.intColumn("A_MNGUNIT_CD").setNull();

            // ユニークインデックスの対象ＩＤを設定（監視装置ＩＤ）します。
            updClause.stringColumn("A_MNGOBJ_ID").setNull();

        }

        // 更新条件
        where.longColumn("A_TAIOU_ID").equal(reqBo.getTaiouId());
        try {
            // 処理実行
            count = SimpleSQLExecuter.update(conn, "E_TAIOU", updClause, where, hintClauseUpd, true);

        } catch (SQLException e) {
            // データベース異常
            resBo.setProcessResult(ProcessResultConstants.ERROR);
            if (e.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                // 排他中の場合の処理をここに書きます。
                resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_LOCK);
                // v2_2-50 変更開始
                //resBo.setDialogMessageId(LOCK_ERROR);
                //resBo.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR));
                resBo.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR));
                if (SupportInfoReqSbtCdConstants.SC_UPDATE == (reqBo.getReqSbtCd())) {
                    resBo.setDialogMessageId(LOCK_ERROR_SC);
                    resBo.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR_SC));
                    // CW22-0211SI 追加行
                    resBo.setDialogMessageKind(DialogConstants.MESSAGE_KIND_INFORMATION);
                } else {
                    resBo.setDialogMessageId(LOCK_ERROR);
                    resBo.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR));
                }
                // v2_2-50 変更終了
                if (MHH.isDebug()) {
                    MHH.debug("#####ERR :更新 排他エラー");
                }
            } else {
                resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_DB);
                // v2_2-50 変更開始
                //resBo.setDialogMessageId(SQL_ERROR);
                //resBo.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR));
                if (SupportInfoReqSbtCdConstants.SC_UPDATE == (reqBo.getReqSbtCd())) {
                    //CW22-0177SI修正開始
                    //resBo.setDialogMessageId(SQL_ERROR_SC);
                    //resBo.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR_SC));
                    resBo.setDialogMessageId(SQL_ERROR);
                    resBo.setDialogMessage(MessageHandlerUtil.getMessage(
                            SQL_ERROR, new String[]{"" + e.getMessage().substring(0, ERROR_CODE_LENGTH)}));
                    //CW22-0177SI修正終了
                } else {
                    resBo.setDialogMessageId(SQL_ERROR);
                    resBo.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR));
                }
                // v2_2-50 変更終了
                if (MHH.isDebug()) {
                    MHH.debug("#####ERR :更新 SQLエラー");
                }
            }
            // コンテキストに登録
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);

            throw new BusinessComponentException(e.getMessage(), e);

        }
        if (MHH.isDebug()) {
            MHH.debug("#####対応基本更新処理 (SQL実行)END");
        }
        return count;
    }

    /**
     * <p>[概 要] 対応番号を編集して返します。</p>
     * <p>[詳 細] 対応番号のフォーマットは以下とおりです。<br>
     * '東西を示す値(WかE)' + '-' + '西暦下二桁' + '-' + 'シーケンス'</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param req リクエストBO
     * @return 対応番号
     * @throws SQLException SQL例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private String edtTaiouNo (DBConnection conn, SComSupportBasicEntryBO req)
            throws SQLException, EscapeBusinessComponentException {

        String strTaiouNo = ""; // DBへ格納する対応番号です。
        String seq = null;
        String hyphen = "-";
        String underscore = "_";
        String strSeq = "";
        Calendar calendar = Calendar.getInstance();

        calendar.setTime(req.getHatuDt());

        int iMM = calendar.get(Calendar.MONTH);
        if (iMM == Calendar.JANUARY
                || iMM == Calendar.FEBRUARY
                || iMM == Calendar.MARCH) {
            // １月～３月までは前年の年度とする。
            calendar.add(Calendar.YEAR, -1);
        }

        if (req.getOpcSbtCd() == OpsSbtCdConstants.EAST) {
            // 東の場合
            strTaiouNo = EAST + hyphen +  getYyYear(calendar);
        } else {
            // 西の場合
            strTaiouNo = WEST + hyphen +  getYyYear(calendar);
        }

        // シーケンス名生成
        strSeq = "A_TAIOU_NO_SEQ";
        // 年度をシーケンス名の後に連結する。
        strSeq = strSeq + underscore + calendar.get(Calendar.YEAR);

        seq = Long.toString(OracleSequenceGenerator.nextLongValue(conn, strSeq));

        strTaiouNo = strTaiouNo + hyphen +  StringUtil.leftPadding(seq, "0", 6);
        if (MHH.isDebug()) {
            MHH.debug("#####登録対象の「対応番号」＝" + strTaiouNo);
        }
        return strTaiouNo;
    }

    /**
     * <p>[概 要] 現在日付のフォーマットをYYにした文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param calendar カレンダーオブジェクト
     * @return YYフォーマットの現在日付文字列
     */
    private String getYyYear(Calendar calendar) {

        String yyYear = null;
        // 西暦の下二桁を取得します。
        // SimpleDateFormatクラスのオブジェクトを生成
        SimpleDateFormat yyFormat    = new SimpleDateFormat("yy");
        yyYear = (String)yyFormat.format(calendar.getTime());
        return yyYear;
    }

    /**
     * <p>[概 要] 優先度を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqBo リクエストBO
     * @return usendo 処理結果
     */
    private int getUsendo(SComSupportBasicEntryBO reqBo) {

        // 対応優先CDで一般（初期値）を表します
        int usendo = TaiouYusenCdConstants.GENERAL;

        //CWK2-0083PT2 修正開始
        //if (reqBo.getKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD
        if (reqBo.getKeihousbtCd() == KeihouSbtCdConstants.US
        //CWK2-0083PT2 修正終了
                && (reqBo.getkeihoSistCd() == KeihoSistCdConstants.MAINTENANCE_MAX
                    || reqBo.getkeihoSistCd() == KeihoSistCdConstants.MAINTENANCE_MIN)) {
            // 保全（保全ＵＳしきい値警報の時）を表します。
            usendo = TaiouYusenCdConstants.PRESERVATION;
        } else if (reqBo.getKeihousbtCd() == KeihouSbtCdConstants.SMJ
                || reqBo.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
            // 重要（停電警報、ＳＭＪ）を表します。
            usendo = TaiouYusenCdConstants.IMPORTANT;
        }

        return usendo;
    }

    //CWK2-0098MA 削除開始
    ///**
    // * <p>[概 要] 警報継続中フラグを変更します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param conn DBコネクション
    // * @param reqBo 更新情報
    // * @param componentContext コンテキスト
    // * @param taiyoId 対応基本テーブルの対応基本ID
    // * @param keizoku 対応基本テーブルの警報継続中フラグ
    // * @throws BusinessComponentException SQL例外  コンポーネント実行例外
    // */
    //private void setKeizoku(DBConnection conn,
    //            SComSupportBasicEntryBO reqBo,
    //            BusinessComponentContext componentContext,
    //            long taiyoId,
    //            int keizoku)
    //        throws BusinessComponentException {
    //
    //    // レスポンスBO
    //    SComSupportBasicEntryBO resBo = new SComSupportBasicEntryBO();
    //
    //    // 更新値
    //    UpdateClause updClause = new UpdateClause();
    //    WhereClause where = new WhereClause();
    //
    //    // ヒント句の設定
    //    HintClause hintClauseUpd = new HintClause();
    //    hintClauseUpd.clear();
    //    hintClauseUpd.setComment(HINT_UPD);
    //
    //    updClause.clear();
    //    where.clear();
    //    updClause.intColumn("A_KEIZOKU_FLG").setValue(keizoku);
    //    updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
    //    if (reqBo.getPersonalUserId() != null
    //            && reqBo.getPersonalUserId().length() != 0) {
    //        updClause.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getPersonalUserId());
    //    }
    //    // 検索条件
    //    where.longColumn("A_TAIOU_ID").equal(taiyoId);
    //
    //    try {
    //        // 処理実行
    //        SimpleSQLExecuter.update(conn, "E_TAIOU", updClause, where, hintClauseUpd, true);
    //
    //    } catch (SQLException e) {
    //        // データベース異常
    //        resBo.setProcessResult(ProcessResultConstants.ERROR);
    //        if (e.getErrorCode() == OracleErrCdConstants.ORA_00054) {
    //            // 排他中の場合の処理をここに書きます。
    //            resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_LOCK);
    //            resBo.setDialogMessageId(LOCK_ERROR);
    //            resBo.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR));
    //            if (MHH.isDebug()) {
    //                MHH.debug("#####ERR :更新 排他エラー");
    //            }
    //        } else {
    //            resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_DB);
    //            resBo.setDialogMessageId(SQL_ERROR);
    //            resBo.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR));
    //            if (MHH.isDebug()) {
    //                MHH.debug("#####ERR :更新 SQLエラー");
    //            }
    //        }
    //        // コンテキストに登録
    //        componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
    //
    //        throw new BusinessComponentException(e.getMessage(), e);
    //
    //    }
    //
    //    if (MHH.isDebug()) {
    //        MHH.debug("##### 警報継続中フラグを変更 ########");
    //        MHH.debug("警報継続中フラグ : " + keizoku);
    //    }
    //
    //}
    //CWK2-0098MA 削除終了

    //CWK2-0140SP 追加開始
    /**
     * <p>[概 要] ＯＰＣ表示フラグを変更します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[削 除] v2_2-23 削除</p>
     * @param conn DBコネクション
     * @param reqBo 更新情報
     * @param componentContext コンテキスト
     * @param opcHyoujiFlg ＯＰＣ表示フラグ
     * @throws BusinessComponentException SQL例外  コンポーネント実行例外
     */
    //private void updOpcHyoujiFlg(DBConnection conn,
                //SComSupportBasicEntryBO reqBo,
                //BusinessComponentContext componentContext,
                //int opcHyoujiFlg)
            //throws BusinessComponentException {

        //// レスポンスBO
        //SComSupportBasicEntryBO resBo = new SComSupportBasicEntryBO();

        //// 更新値
        //UpdateClause updClause = new UpdateClause();
        //WhereClause where = new WhereClause();

        //// ヒント句の設定
        //HintClause hintClauseUpd = new HintClause();
        //hintClauseUpd.clear();
        //hintClauseUpd.setComment(HINT_UPD);

        //updClause.clear();
        //where.clear();
        //updClause.intColumn("A_OPC_HYOUJI_FLG").setValue(opcHyoujiFlg);
        //updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        //if (reqBo.getPersonalUserId() != null
                //&& reqBo.getPersonalUserId().length() != 0) {
            //updClause.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getPersonalUserId());
        //}
        //// 検索条件
        //where.longColumn("A_TAIOU_ID").equal(reqBo.getTaiouId());

        //try {
            //// 処理実行
            //SimpleSQLExecuter.update(conn, "E_TAIOU", updClause, where, hintClauseUpd, true);

        //} catch (SQLException e) {
            //// データベース異常
            //resBo.setProcessResult(ProcessResultConstants.ERROR);
            //if (e.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                //// 排他中の場合の処理をここに書きます。
                //resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_LOCK);
                //resBo.setDialogMessageId(LOCK_ERROR);
                //resBo.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR));
                //if (MHH.isDebug()) {
                    //MHH.debug("#####ERR :更新 排他エラー");
                //}
            //} else {
                //resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_DB);
                //resBo.setDialogMessageId(SQL_ERROR);
                //resBo.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR));
                //if (MHH.isDebug()) {
                    //MHH.debug("#####ERR :更新 SQLエラー");
                //}
            //}
            //// コンテキストに登録
            //componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);

            //throw new BusinessComponentException(e.getMessage(), e);

        //}

        //if (MHH.isDebug()) {
            //MHH.debug("##### ＯＰＣ表示フラグを変更 ########");
            //MHH.debug("ＯＰＣ表示フラグ : " + opcHyoujiFlg);
        //}

    //}
    ////CWK2-0140SP 追加終了

    /**
     * <p>[概 要] 入力チェックのために（更新前後の値の比較）対応基本の取得(SQL実行)を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo 更新情報
     * @return 更新結果件数
     * @throws SQLException SQL例外  コンポーネント実行例外
     * @throws EscapeBusinessComponentException  コンポーネント実行例外
     */
    private SComSupportBasicEntryBO select(DBConnection conn, SComSupportBasicEntryBO reqBo)
            throws SQLException, EscapeBusinessComponentException {

        // BO
        if (MHH.isDebug()) {
            MHH.debug("#####対応基本取得処理(SQL実行) START");
        }
        //
        // SELECT
        //
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HashMap data = null; //取得データ
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);

        selClause.clear();
        where.clear();
        // 項目
        selClause.setDistinct(true);

        selClause.column("A_HA_USERKBN_CD");
        selClause.column("A_HA_SITEN_CD");
        selClause.column("A_SITEN_CD");
        selClause.column("A_EIGYO_CD");
        selClause.column("A_SC_CD");
        selClause.column("A_BILL_ID");
        selClause.column("A_BILL_TA_NM");
        selClause.column("A_FLOOR_CD");
        selClause.column("A_FLOOR_TA_NM");
        selClause.column("A_SOTI_ID");
        selClause.column("A_TAIOU_SOT_NM");
        selClause.column("A_GOKI");
        selClause.column("A_TAIOU_YUSEN_CD");
        selClause.column("A_JOHOKBN_CD");
        selClause.column("A_JOHOSBT_CD");
        selClause.column("A_SISNKAI_SOTA_CD");
        selClause.column("A_SISNJGSH_CD");
        selClause.column("A_KEIHOUSBT_CD");
        selClause.column("A_KEIHOU_CD");
        selClause.column("A_TAIOUBUNRUI_CD");
        selClause.column("A_HATU_DT");
        selClause.column("A_HUKU_DT");
        selClause.column("A_KIJI_400");
        selClause.column("A_SYUKEI_KBN");
        selClause.column("A_TOKUTEI_FLG");
        selClause.column("A_TAIOU_JYOUTAI");

        // 検索条件
        where.longColumn("A_TAIOU_ID").equal(reqBo.getTaiouId());
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_TAIOU", selClause, where
                , hintClauseSel).iterator();
        SComSupportBasicEntryBO fbo = new SComSupportBasicEntryBO();
        if (it.hasNext()) {
            data = (HashMap)it.next();

            if (data.get("A_HA_USERKBN_CD") != null) {
                fbo.setHaUserKbnCd(Integer.parseInt(String.valueOf(data.get("A_HA_USERKBN_CD"))));
            }
            if (data.get("A_HA_SITEN_CD") != null) {
                fbo.setHaSitenCd(Integer.parseInt(String.valueOf(data.get("A_HA_SITEN_CD"))));
            }
            fbo.setSitenCd(Integer.parseInt(String.valueOf(data.get("A_SITEN_CD"))));
            fbo.setEigyoCd(Integer.parseInt(String.valueOf(data.get("A_EIGYO_CD"))));
            if (data.get("A_SC_CD") != null) {
                fbo.setScCd(Integer.parseInt(String.valueOf(data.get("A_SC_CD"))));
            }
            if (data.get("A_BILL_ID") != null) {
                fbo.setBillId((String)data.get("A_BILL_ID"));
            }
            if (data.get("A_BILL_TA_NM") != null) {
                fbo.setBillNm((String)data.get("A_BILL_TA_NM"));
            }
            if (data.get("A_FLOOR_CD") != null) {
                fbo.setFloorCd(Integer.parseInt(String.valueOf(data.get("A_FLOOR_CD"))));
            }
            if (data.get("A_FLOOR_TA_NM") != null) {
                fbo.setFloorNm((String)data.get("A_FLOOR_TA_NM"));
            }
            if (data.get("A_SOTI_ID") != null) {
                fbo.setSotiId((String)data.get("A_SOTI_ID"));
            }
            if (data.get("A_TAIOU_SOT_NM") != null) {
                fbo.setTaiouSotNm((String)data.get("A_TAIOU_SOT_NM"));
            }
            if (data.get("A_GOKI") != null) {
                fbo.setGoki(Integer.parseInt(String.valueOf(data.get("A_GOKI"))));
            }

            if (data.get("A_TAIOU_YUSEN_CD") != null) {
                fbo.setTaiouYusenCd(Integer.parseInt(String.valueOf(data.get("A_TAIOU_YUSEN_CD"))));
            }
            if (data.get("A_JOHOKBN_CD") != null) {
                fbo.setJohokbnCd(Integer.parseInt(String.valueOf(data.get("A_JOHOKBN_CD"))));
            }
            if (data.get("A_JOHOSBT_CD") != null) {
                fbo.setJohosbtCd(Integer.parseInt(String.valueOf(data.get("A_JOHOSBT_CD"))));
            }
            if (data.get("A_SISNKAI_SOTA_CD") != null) {
                fbo.setSisnkaiSoCd(Integer.parseInt(String.valueOf(data.get("A_SISNKAI_SOTA_CD"))));
            }
            if (data.get("A_SISNJGSH_CD") != null) {
                fbo.setSisnjgshCd(Integer.parseInt(String.valueOf(data.get("A_SISNJGSH_CD"))));
            }
            if (data.get("A_KEIHOUSBT_CD") != null) {
                fbo.setKeihousbtCd(Integer.parseInt(String.valueOf(data.get("A_KEIHOUSBT_CD"))));
            }
            if (data.get("A_KEIHOU_CD") != null) {
                fbo.setKeihouCd(Integer.parseInt(String.valueOf(data.get("A_KEIHOU_CD"))));
            }
            if (data.get("A_TAIOUBUNRUI_CD") != null) {
                fbo.setTaioubunruiCd(Integer.parseInt(String.valueOf(data.get("A_TAIOUBUNRUI_CD"))));
            }
            if (data.get("A_HATU_DT") != null) {
                fbo.setHatuDt((Timestamp)data.get("A_HATU_DT"));
            }
            if (data.get("A_HUKU_DT") != null) {
                fbo.setHukuDt((Timestamp)data.get("A_HUKU_DT"));
            }
            if (data.get("A_KIJI_400") != null) {
                fbo.setKiji400(String.valueOf(data.get("A_KIJI_400")));
            }
            if (data.get("A_SYUKEI_KBN") != null) {
                fbo.setSyukeiKbn(String.valueOf(data.get("A_SYUKEI_KBN")));
            }
            if (data.get("A_TOKUTEI_FLG") != null) {
                fbo.setTokuteiOnFlg(Integer.parseInt(String.valueOf(data.get("A_TOKUTEI_FLG"))));
            }
            if (data.get("A_TAIOU_JYOUTAI") != null) {
                fbo.setTaiouJyoutai(Integer.parseInt(String.valueOf(data.get("A_TAIOU_JYOUTAI"))));
            }

        } else {
            if (MHH.isDebug()) {
                MHH.debug("#####更新対象レコードなし");
            }
            return null;
        }

        if (MHH.isDebug()) {
            MHH.debug("#####対応基本取得処理 (SQL実行)END");
        }
        return fbo;
    }

    /**
     * <p>[概 要] 警報種別名称取得。</p>
     * <p>[詳 細] 警報種別テーブルより警報種別名称の取得を行なう。</p>
     * <p>[備 考] 対象データが存在しない場合。</p>
     * @param conn DBコネクション
     * @param reqBo 共通ビジネスオブジェクト
     * @throws SQLException SQL例外  コンポーネント実行例外
     */
    private void getKeihousbtNm(DBConnection conn, SComSupportBasicEntryBO reqBo)
                    throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("###### 警報種別の検索処理開始: " + reqBo.getFdcInfoNum());
        }

        // SELECT
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HashMap data = null; //取得データ
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);

        selClause.clear();
        where.clear();
        // 項目
        selClause.setDistinct(true);

        selClause.column("A_KEIHOUSBT_NM");

        // 検索条件
        where.longColumn("A_KEIHOUSBT_CD").equal(reqBo.getKeihousbtCd());

        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_KEIHOUSBT", selClause, where, hintClauseSel).iterator();

        if (it.hasNext()) {
            if (MHH.isDebug()) {
                MHH.debug("#####取得レコードあり");
            }

            data = (HashMap)it.next();

            if (data.get("A_KEIHOUSBT_NM") != null) {
                reqBo.setKeihousbtNm(String.valueOf(data.get("A_KEIHOUSBT_NM")));
            }

        } else {
            if (MHH.isDebug()) {
                MHH.debug("#####取得レコードなし");
            }

            // 対象データが存在しない場合は、"？"をフル桁埋めを設定する。
            reqBo.setKeihousbtNm(fillString("？", 5));
        }

        if (MHH.isDebug()) {
            MHH.debug("###### 警報種別の検索処理終了: " + reqBo.getFdcInfoNum());
        }
    }

    /**
     * <p>[概 要] 発生警報履歴情報取得。</p>
     * <p>[詳 細] 警報履歴Enより発生警報の情報の取得を行なう。</p>
     * <p>[備 考] 対象データが存在しない場合。</p>
     * @param conn DBコネクション
     * @param reqBo 共通ビジネスオブジェクト
     * @throws SQLException SQL例外  コンポーネント実行例外
     */
    private void setHatuInfo(DBConnection conn, SComSupportBasicEntryBO reqBo)
                    throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("###### 発生警報履歴日時取得開始");
        }

        // SELECT
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HashMap data = null; //取得データ
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);

        selClause.clear();
        where.clear();
        // 項目
        selClause.setDistinct(true);

        selClause.column("A_HE_HU_FLG");
        selClause.column("A_TIDENMSK_FLG");
        selClause.column("A_TIDENMSKC_FLG");
        selClause.column("A_KEIHO_MSK_FLG");
        selClause.column("A_KEIHO_MSKC_FLG");
        selClause.column("A_BKEI_FLG");
        selClause.column("A_SINSETU_FLG");
        selClause.column("A_RESIKEN_FLG");
        selClause.column("A_SIKEN_FLG");
        selClause.column("A_ENSIKEN_FLG");
        selClause.column("A_TUSHINC_FLG");
        selClause.column("A_HOUDEN_FLG");
        selClause.column("A_UNIT_SU");
        selClause.column("A_KYOYU_FLG");
        selClause.column("A_SHINDAN_G");
        selClause.column("A_KEISOKU_GID");
        selClause.column("A_KEIHODT_SBT");
        //CWK2-0176PT2 追加開始
        selClause.column("A_KHAFU_DT");
        //CWK2-0176PT2 追加終了

        // 検索条件
        where.longColumn("A_KEIHO_ID").equal(reqBo.getKeihoId());
        where.intColumn("A_HE_HU_FLG").equal(1);

        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_KEIHOR", selClause, where, hintClauseSel).iterator();

        if (it.hasNext()) {
            // 発生警報が存在する。
            if (MHH.isDebug()) {
                MHH.debug("##### 発生警報あり");
            }

            data = (HashMap)it.next();

            // 発生警報情報の取得を行い、取得した情報の登録を行う。
            if (MHH.isDebug()) {
                MHH.debug("##### 発生警報登録");
            }
            // 取得した情報を使用し対応履歴追加処理を行う。
            reqBo.setHeHuFlg(Integer.parseInt(data.get("A_HE_HU_FLG").toString()));
            reqBo.setTidenmskFlg(Integer.parseInt(data.get("A_TIDENMSK_FLG").toString()));
            reqBo.setTidenmskcFlg(Integer.parseInt(data.get("A_TIDENMSKC_FLG").toString()));
            reqBo.setKeihoMskFlg(Integer.parseInt(data.get("A_KEIHO_MSK_FLG").toString()));
            reqBo.setKeihoMskcFlg(Integer.parseInt(data.get("A_KEIHO_MSKC_FLG").toString()));
            if (data.get("A_BKEI_FLG") == null) {
                reqBo.setBkeiFlg(NullValueConstants.INT_NULL);
            } else {
                reqBo.setBkeiFlg(Integer.parseInt(data.get("A_BKEI_FLG").toString()));
            }
            reqBo.setSinsetuFlg(Integer.parseInt(data.get("A_SINSETU_FLG").toString()));
            if (data.get("A_RESIKEN_FLG") == null) {
                reqBo.setResikenFlg(NullValueConstants.INT_NULL);
            } else {
                reqBo.setResikenFlg(Integer.parseInt(data.get("A_RESIKEN_FLG").toString()));
            }
            reqBo.setSikenFlg(Integer.parseInt(data.get("A_SIKEN_FLG").toString()));
            reqBo.setEnsikenFlg(Integer.parseInt(data.get("A_ENSIKEN_FLG").toString()));
            reqBo.setTushincFlg(Integer.parseInt(data.get("A_TUSHINC_FLG").toString()));
            reqBo.setHoudenFlg(Integer.parseInt(data.get("A_HOUDEN_FLG").toString()));
            if (data.get("A_UNIT_SU") == null) {
                reqBo.setUnitSu(NullValueConstants.INT_NULL);
            } else {
                reqBo.setUnitSu(Integer.parseInt(data.get("A_UNIT_SU").toString()));
            }
            if (data.get("A_KYOYU_FLG") == null) {
                reqBo.setKyoyuFlg(NullValueConstants.INT_NULL);
            } else {
                reqBo.setKyoyuFlg(Integer.parseInt(data.get("A_KYOYU_FLG").toString()));
            }
            if (data.get("A_SHINDAN_G") == null) {
                reqBo.setShindanG(null);
            } else {
                reqBo.setShindanG(data.get("A_SHINDAN_G").toString());
            }
            if (data.get("A_KEISOKU_GID") == null) {
                reqBo.setKeihoKeisokutiGrpId(NullValueConstants.LONG_NULL);
            } else {
                reqBo.setKeihoKeisokutiGrpId(Long.parseLong(data.get("A_KEISOKU_GID").toString()));
            }
            reqBo.setKeihodtSbt(Integer.parseInt(data.get("A_KEIHODT_SBT").toString()));
            //CWK2-0176PT2 追加開始
            reqBo.setHatuDt(Timestamp.valueOf(data.get("A_KHAFU_DT").toString()));
            //CWK2-0176PT2 追加終了
        } else {
            // 発生警報が存在しない。
            if (MHH.isDebug()) {
                MHH.debug("##### 発生警報なし");
            }
            // 設定されている発生日時を対応履歴に登録する。
            reqBo.setKeihoId(NullValueConstants.LONG_NULL);
            reqBo.setKeihodtSbt(KeihoDtSbtFlgConstants.CHG_INFO);
        }

        if (MHH.isDebug()) {
            MHH.debug("###### 発生警報履歴日時取得終了");
        }
    }

    /**
     * <p>[概 要] 復旧警報履歴情報取得。</p>
     * <p>[詳 細] 警報履歴Enより復旧警報の情報の取得を行なう。</p>
     * <p>[備 考] 対象データが存在しない場合。</p>
     * @param conn DBコネクション
     * @param reqBo 共通ビジネスオブジェクト
     * @throws SQLException SQL例外  コンポーネント実行例外
     */
    private void setFukuInfo(DBConnection conn, SComSupportBasicEntryBO reqBo)
                    throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("###### 復旧警報履歴日時取得開始");
        }

        //CWK2-0004MA 追加開始
        long lngKeihoId = NullValueConstants.LONG_NULL;
        lngKeihoId = getRecvKeihoId(conn, reqBo.getKeihoId());
        if (lngKeihoId == NullValueConstants.LONG_NULL) {
            // 復旧警報が存在しない。
            if (MHH.isDebug()) {
                MHH.debug("##### 発生警報なし");
                MHH.debug("###### 復旧警報履歴日時取得終了");
            }
            // 設定されている復旧日時を対応履歴に登録する。
            reqBo.setKeihoId(NullValueConstants.LONG_NULL);
            reqBo.setKeihodtSbt(KeihoDtSbtFlgConstants.CHG_INFO);
            return;
        }
        //CWK2-0004MA 追加終了
        // SELECT
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HashMap data = null; //取得データ
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        //CWK2-0004MA 修正開始
        //// CWK2-0175 SI3 追加行
        //hintClauseSel.setAccessPath("INDEX_SS(E_KEIHOR E_KEIHOR_N9)");
        hintClauseSel.setAccessPath("INDEX_SS(E_KEIHOR E_KEIHOR_P)");
        //CWK2-0004MA 修正終了

        selClause.clear();
        where.clear();
        // 項目
        selClause.setDistinct(true);

        selClause.column("A_KEIHO_ID");
        selClause.column("A_HE_HU_FLG");
        selClause.column("A_KHAFU_DT");
        selClause.column("A_TIDENMSK_FLG");
        selClause.column("A_TIDENMSKC_FLG");
        selClause.column("A_KEIHO_MSK_FLG");
        selClause.column("A_KEIHO_MSKC_FLG");
        selClause.column("A_BKEI_FLG");
        selClause.column("A_SINSETU_FLG");
        selClause.column("A_RESIKEN_FLG");
        selClause.column("A_SIKEN_FLG");
        selClause.column("A_ENSIKEN_FLG");
        selClause.column("A_TUSHINC_FLG");
        selClause.column("A_HOUDEN_FLG");
        selClause.column("A_UNIT_SU");
        selClause.column("A_KYOYU_FLG");
        selClause.column("A_SHINDAN_G");
        selClause.column("A_KEISOKU_GID");
        selClause.column("A_KEIHODT_SBT");

        // 検索条件
        //CWK2-0004MA 修正開始
        //where.longColumn("A_GEN_ID").equal(reqBo.getKeihoId());
        where.longColumn("A_KEIHO_ID").equal(lngKeihoId);
        //CWK2-0004MA 修正終了
        where.intColumn("A_HE_HU_FLG").equal(0);

        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_KEIHOR", selClause, where, hintClauseSel).iterator();

        if (it.hasNext()) {
            // 復旧警報が存在する。
            if (MHH.isDebug()) {
                MHH.debug("##### 復旧警報あり");
            }

            data = (HashMap)it.next();

            if (reqBo.getHukuDt() == null
                    || reqBo.getHukuDt().getTime() == 0
                    || checkDT(reqBo.getHukuDt(), Timestamp.valueOf(data.get("A_KHAFU_DT").toString()), "yyyyMMddHHmm")) {
                // 復旧警報情報の取得を行い、取得した情報の登録を行う。
                if (MHH.isDebug()) {
                    MHH.debug("##### 復旧警報登録");
                }
                // 取得した情報を使用し対応履歴追加処理を行う。
                reqBo.setKeihoId(Long.parseLong(data.get("A_KEIHO_ID").toString()));
                reqBo.setHeHuFlg(Integer.parseInt(data.get("A_HE_HU_FLG").toString()));
                reqBo.setHukuDt(Timestamp.valueOf(data.get("A_KHAFU_DT").toString()));
                reqBo.setTidenmskFlg(Integer.parseInt(data.get("A_TIDENMSK_FLG").toString()));
                reqBo.setTidenmskcFlg(Integer.parseInt(data.get("A_TIDENMSKC_FLG").toString()));
                reqBo.setKeihoMskFlg(Integer.parseInt(data.get("A_KEIHO_MSK_FLG").toString()));
                reqBo.setKeihoMskcFlg(Integer.parseInt(data.get("A_KEIHO_MSKC_FLG").toString()));
                if (data.get("A_BKEI_FLG") == null) {
                    reqBo.setBkeiFlg(NullValueConstants.INT_NULL);
                } else {
                    reqBo.setBkeiFlg(Integer.parseInt(data.get("A_BKEI_FLG").toString()));
                }
                reqBo.setSinsetuFlg(Integer.parseInt(data.get("A_SINSETU_FLG").toString()));
                if (data.get("A_RESIKEN_FLG") == null) {
                    reqBo.setResikenFlg(NullValueConstants.INT_NULL);
                } else {
                    reqBo.setResikenFlg(Integer.parseInt(data.get("A_RESIKEN_FLG").toString()));
                }
                reqBo.setSikenFlg(Integer.parseInt(data.get("A_SIKEN_FLG").toString()));
                reqBo.setEnsikenFlg(Integer.parseInt(data.get("A_ENSIKEN_FLG").toString()));
                reqBo.setTushincFlg(Integer.parseInt(data.get("A_TUSHINC_FLG").toString()));
                reqBo.setHoudenFlg(Integer.parseInt(data.get("A_HOUDEN_FLG").toString()));
                if (data.get("A_UNIT_SU") == null) {
                    reqBo.setUnitSu(NullValueConstants.INT_NULL);
                } else {
                    reqBo.setUnitSu(Integer.parseInt(data.get("A_UNIT_SU").toString()));
                }
                if (data.get("A_KYOYU_FLG") == null) {
                    reqBo.setKyoyuFlg(NullValueConstants.INT_NULL);
                } else {
                    reqBo.setKyoyuFlg(Integer.parseInt(data.get("A_KYOYU_FLG").toString()));
                }
                if (data.get("A_SHINDAN_G") == null) {
                    reqBo.setShindanG(null);
                } else {
                    reqBo.setShindanG(data.get("A_SHINDAN_G").toString());
                }
                if (data.get("A_KEISOKU_GID") == null) {
                    reqBo.setKeihoKeisokutiGrpId(NullValueConstants.LONG_NULL);
                } else {
                    reqBo.setKeihoKeisokutiGrpId(Long.parseLong(data.get("A_KEISOKU_GID").toString()));
                }
                reqBo.setKeihodtSbt(Integer.parseInt(data.get("A_KEIHODT_SBT").toString()));
            } else {
                // 設定されている復旧日時を対応履歴に登録する。
                if (MHH.isDebug()) {
                    MHH.debug("##### 復旧情報登録");
                }
                reqBo.setKeihoId(NullValueConstants.LONG_NULL);
                reqBo.setKeihodtSbt(KeihoDtSbtFlgConstants.CHG_INFO);
            }
        } else {
            // 復旧警報が存在しない。
            if (MHH.isDebug()) {
                MHH.debug("##### 復旧警報なし");
            }
            // 設定されている復旧日時を対応履歴に登録する。
            reqBo.setKeihoId(NullValueConstants.LONG_NULL);
            reqBo.setKeihodtSbt(KeihoDtSbtFlgConstants.CHG_INFO);
        }

        if (MHH.isDebug()) {
            MHH.debug("###### 復旧警報履歴日時取得終了");
        }
    }

    //CWK2-0004MA 追加開始
    /**
     * <p>[概 要] 復旧警報ＩＤ取得。</p>
     * <p>[詳 細] 警報履歴Enより復旧警報の警報ＩＤの取得を行なう。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param keihoId 発生警報ＩＤ
     * @return 復旧警報ＩＤ
     * @throws SQLException SQL例外  コンポーネント実行例外
     */
    private long getRecvKeihoId(DBConnection conn, long keihoId)
                    throws SQLException {
        // SELECT
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HashMap data = null; //取得データ
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        String strData = null;
        long returnValue = NullValueConstants.LONG_NULL;
        // CWK2-0175 SI3 追加行
        hintClauseSel.setAccessPath("INDEX_SS(E_KEIHOR E_KEIHOR_P)");

        selClause.clear();
        where.clear();
        // 項目
        selClause.setDistinct(true);

        selClause.column("A_RECV_ID");

        // 検索条件
        where.longColumn("A_KEIHO_ID").equal(keihoId);
        where.intColumn("A_HE_HU_FLG").equal(1);

        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_KEIHOR", selClause, where, hintClauseSel).iterator();

        if (it.hasNext()) {
            data = (HashMap)it.next();
            if (data.get("A_RECV_ID") != null && data.get("A_RECV_ID").toString().length() > 0) {
                returnValue = Long.parseLong(data.get("A_RECV_ID").toString());
            }
        }

        return returnValue;
    }
    //CWK2-0004MA 追加終了

    /**
     * <p>[概 要] 対象文字列の指定文字埋め処理。</p>
     * <p>[詳 細] 対象文字列に対して指定文字埋め処理を行なう。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strValue 対象文字列
     * @param iFill 文字列繰り返し数
     * @return 繰り返し後文字列
     */
    private String fillString(String strValue, int iFill) {

        StringBuffer stbFill = new StringBuffer("");

        // 入力値チェック
        if (strValue == null
                || strValue.length() == 0) {
            return null;
        }
        if (iFill < 1) {
            return null;
        }

        for (int i = 0; i < iFill; i++) {
            stbFill.append(strValue);
        }

        return stbFill.toString();
    }

    /**
     * <p>[概 要] 対象日時の日付判定。</p>
     * <p>[詳 細] 対象日時１、２の日付が同じかどうかを判定する。</p>
     * <p>[備 考] 特にありません。</p>
     * @param timeValue1 対象日時１
     * @param timeValue2 対象日時２
     * @param strFormat 判定フォーマット "yyyyMMdd" "yyyyMMddHHmm"
     * @return 日付判定 true:同日付 false:異日付
     */
    private boolean checkDT(Timestamp timeValue1, Timestamp timeValue2, String strFormat) {

        SimpleDateFormat format = new SimpleDateFormat(strFormat);
        String strValue1 = format.format(timeValue1);
        String strValue2 = format.format(timeValue2);

        if (MHH.isDebug()) {
            MHH.debug("#####日付判定 (" + strValue1 + ") (" + strValue2 + ")");
        }

        return strValue1.equals(strValue2);
    }

    /**
     * <p>[概 要] 警報種別の判定。</p>
     * <p>[詳 細] 警報種別１、２の属性が同じかどうかを判定する。</p>
     * <p>[備 考] 特にありません。</p>
     * @param iKeihousbt1 警報種別１
     * @param iKeihousbt2 警報種別２
     * @return 警報種別判定 true:同属性 false:異属性
     */
    private boolean checkKeihousbt(int iKeihousbt1, int iKeihousbt2) {

        boolean isTeiden1 = (iKeihousbt1 == KeihouSbtCdConstants.POWER_FAILURE);
        boolean isTeiden2 = (iKeihousbt2 == KeihouSbtCdConstants.POWER_FAILURE);
        if (MHH.isDebug()) {
            MHH.debug("#####警報種別判定 (" + isTeiden1 + ") (" + isTeiden2 + ")");
        }

        return isTeiden1 == isTeiden2;
    }

    /**
     * <p>[概 要] パターンＣＤを設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param johokbnCd 情報区分ＣＤ
     * @param taiouYusenCd 対応優先ＣＤ
     * @param keihousbtCd 警報種別ＣＤ
     * @return パターンＣＤ
     */
    private int editPtn(int johokbnCd, int taiouYusenCd, int keihousbtCd) {

        int mngunitCd = 1;

        // 情報区分ＣＤが監視装置の場合
        if (JohoKbnCdConstants.BL_MONITOR_ON == johokbnCd
            || JohoKbnCdConstants.EXBIZ_MONITOR_ON == johokbnCd) {
            // 対応優先ＣＤが２（保全）の場合
            if (TaiouYusenCdConstants.PRESERVATION == taiouYusenCd) {
                mngunitCd = 2;
            // 対応優先ＣＤが２（保全）以外の場合
            } else {
                // 警報種別ＣＤが停電の場合
                if (KeihouSbtCdConstants.POWER_FAILURE == keihousbtCd) {
                    mngunitCd = 3;
                // 警報種別ＣＤが停電以外の場合
                } else {
                    mngunitCd = 4;
                }
            }
        }
        return mngunitCd;

    }

    //CWK2-0083PT2 追加開始
    /**
     * <p>[概 要] 日時条件の判定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] YYYYMMDDHHMI が一致すれば同値とみなす。</p>
     * @param value1 日時条件１
     * @param value2 日時条件２
     * @return 判定結果 true:一致 false:不一致
     */
    private boolean timeCheck(Timestamp value1, Timestamp value2) {
        if (MHH.isDebug()) {
            MHH.debug("value1:" + value1.toString().substring(0, 16));
            MHH.debug("value2:" + value2.toString().substring(0, 16));
        }
        return value1.toString().substring(0, 16).equals(value2.toString().substring(0, 16));
    }
    //CWK2-0083PT2 追加終了

    // 故障管理ID:0000397 追加開始
    /**
     * <p>[概 要] 対応履歴TBL設定。</p>
     * <p>[詳 細] リクエストBOより対応履歴TBLの設定を行なう。</p>
     * <p>[備 考] 対応履歴登録画面の入力情報を対応履歴へ設定。</p>
     * <p>[履 歴] 2007/08/20 故障管理ID:0000397対応により追加</p>
     * @param reqBo リクエストBO
     * @return 対応履歴TBL
     */
  private SComSupportBasicEntryBO setSupportHistoryEntryInfo(
          SComSupportBasicEntryBO reqBo) {

        SComSupportBasicEntryBO hisInfBo = new SComSupportBasicEntryBO();
        hisInfBo.setReqSbtCd(SupportInfoReqSbtCdConstants.INSERT_R);
        hisInfBo.setTaiouId(reqBo.getTaiouId()); //対応基本ＩＤ
        hisInfBo.setTaiouMdt(reqBo.getTaiouMdt()); //対応日時
        hisInfBo.setTaiouKbn(reqBo.getTaiouKbn()); //対応区分ＣＤ
        hisInfBo.setTaiouNaiyo(reqBo.getTaiouNaiyo()); //対応内容
        hisInfBo.setRenrakuSCd(reqBo.getRenrakuSCd()); //連絡手段ＣＤ
        hisInfBo.setRenrakuDom(reqBo.getRenrakuDom()); //連絡方向
        hisInfBo.setRenrakuKeka(reqBo.getRenrakuKeka()); //連絡結果
        hisInfBo.setHaSitenCd(reqBo.getHaSitenCd()); //発行者ブロック支店ＣＤ
        hisInfBo.setJisya(reqBo.getJisya()); //自社名称
        hisInfBo.setJiBmn(reqBo.getJiBmn()); //自部門名称
        hisInfBo.setUserId(reqBo.getUserId()); //ユーザＩＤ
        hisInfBo.setTaiouNm(reqBo.getTaiouNm()); //対応者名称
        hisInfBo.setHaUserKbnCd(reqBo.getHaUserKbnCd()); //発行者ユーザ区分ＣＤ
        hisInfBo.setAudiCompNm(reqBo.getAudiCompNm()); //相手先会社名称
        hisInfBo.setAudiBumnNm(reqBo.getAudiBumnNm()); //相手先部門名称
        hisInfBo.setAudiTaioTaNm(reqBo.getAudiTaioTaNm()); //相手先対応者名（混在）
        hisInfBo.setAudiTel(reqBo.getAudiTel()); //相手先連絡番号
        hisInfBo.setKyoyuFlg(reqBo.getKyoyuFlg()); //共有フラグ
        hisInfBo.setNgYouin(reqBo.getNgYouin()); //ＮＧ要因
        hisInfBo.setRenHaisnSId(reqBo.getRenHaisnSId()); //連絡・情報配信履歴ＩＤ
        hisInfBo.setTempFileList(reqBo.getTempFileList()); //関連ファイル登録・削除情報
        hisInfBo.setTempFileNum(reqBo.getTempFileNum()); //関連ファイル数
        hisInfBo.setPersonalUserId(reqBo.getPersonalUserId()); //レコード更新者

        if (MHH.isDebug()) {
            MHH.debug("#####対応履歴TBL設定 (" + hisInfBo + ") ");
        }

        return hisInfBo;
    }
    // 故障管理ID:0000397 追加終了

    /**
     * <p>[概 要] 実行機能名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param logLevel ログレベル
     * @param msgId ログ出力メッセージID
     * @param msgValues ログ出力編集パラメータ
     */
    private void writeLog(BusinessComponentContext context, int logLevel, String msgId, Object[] msgValues) {
        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
        AbstractLogHelper logHelper = null;
        if (logLevel == MessageHandler.FATAL) {
            logHelper = new FatalErrorLogHelper();
        } else if (logLevel == MessageHandler.ERROR) {
            logHelper = new ErrorLogHelper();
        } else if (logLevel == MessageHandler.WARNING) {
            logHelper = new WarningLogHelper();
        } else if (logLevel == MessageHandler.INFO) {
            logHelper = new InformationLogHelper();
        } else {
            return;
        }
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(msgId);
        if (msgValues != null) {
            logHelper.setMessageValues(msgValues);
        }
        logHelper.writeLog();
    }

    //CWK2-0176PT2 削除開始
    ///**
    // * <p>[概 要] ログを出力します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param context 共有オブジェクト格納オブジェクト
    // * @param logLevel ログレベル
    // * @param msgId ログ出力メッセージID
    // */
    //private void writeLog(BusinessComponentContext context, int logLevel, String msgId) {
    //    writeLog(context, logLevel, msgId, null);
    //}
    //CWK2-0176PT2 削除終了
}

/*
 * $Log: SComSupportBasicEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
