package jp.co.ntt_f.ops.common.bizcomponent.supportbasic;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
//CWK2-0054FC 削除
//import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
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
//CWK2-0054FC 削除開始
//import jp.co.ntt_f.ops.base.util.log.AbstractLogHelper;
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
//import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
//CWK2-0054FC 削除終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0054FC 削除
//import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.JohosbtCdConstants;
//CWK2-0098MA 削除開始
//import jp.co.ntt_f.ops.common.constants.KeizokuFlgConstants;
//CWK2-0098MA 削除終了
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OracleErrCdConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.RenrakuDomConstants;
import jp.co.ntt_f.ops.common.constants.SupportInfoReqSbtCdConstants;
//CWK2-0054FC 削除
//import jp.co.ntt_f.ops.common.constants.TaiouJyoutaiCdConstants;
import jp.co.ntt_f.ops.common.constants.TaiouKbnConstants;
import jp.co.ntt_f.ops.message.cs.support.common.SComRelatedFileBO;
import jp.co.ntt_f.ops.message.cs.support.common.SComSupportBasicEntryBO;
//CWK2-0054FC 削除
//import jp.co.nttcom.parts.io.MessageHandler;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.common.bizcomponent.alarm.SComSystemAlarmManageSupportBC;

/**
 * <p>[概 要] 対応履歴登録の共通クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2005/11/26 CWK2-0049PT 対応。
 *            2006/03/29 CWK2-0319PT 対応。
 *            2006/04/03 CWK2-0070SI4 対応。
 *            2006/04/28 CWK2-0139SP 対応。
 *            2006/05/17 CWK2-0054FC 対応。
 *            2006/06/02 CWK2-0083PT2 対応。
 *            2006/06/12 CWK2-0158PT2,CWK2-0159PT2 対応。
 *            2006/08/02 CWK2-0028MA 対応。
 *            2006/08/16 CWK2-0098MA 対応。
 *            2006/09/06 CWK2-0145MA 対応。
 *            2007/03/14 CW22-0186SI 対応。</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瀬尾 高史 初版
 * @author 2006/03/29 内海 淳 CWK2-0319PT 対応
 * @author 2006/04/03 内海 淳 CWK2-0070SI4 対応
 * @author 2006/04/28 内海 淳 CWK2-0139SP 対応
 * @author 2006/05/17 内海 淳 CWK2-0054FC 対応
 * @author 2006/06/02 内海 淳 CWK2-0083PT2 対応
 * @author 2006/06/12 内海 淳 CWK2-0158PT2,CWK2-0159PT2 対応
 * @author 2006/08/02 内海 淳 CWK2-0028MA 対応
 * @author 2006/08/16 内海 淳 CWK2-0098MA 対応
 * @author 2006/09/06 内海 淳 CWK2-0145MA 対応
 * @author 2007/03/14 松島 寿 CW22-0186SI 対応
 */
public class SComSupportHistoryEntryBC extends AbstractSupportBasicEntryBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComSupportHistoryEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "対応履歴登録の共通クラス";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SComSupportHistoryEntryBC.class);

    /**
     * ヒント句 (BL_MONITOR_ON) です。
     */
    private static final String HINT_INS =
        DBUtil.createInsHintComment("SComSupportHistoryEntryBC");

    /**
     * ヒント句 (BL_MONITOR_OFF) です。
     */
    private static final String HINT_UPD =
        DBUtil.createUpdHintComment("SComSupportHistoryEntryBC");

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL =
        DBUtil.createSelHintComment("SComSupportHistoryEntryBC");

    /**
     *  デフォルト
     */
    private static final int ZERO = 0;

    /**
     * SQLエラーメッセージIDです。
     */
    private static final String SQL_ERROR = "CZ00101";

    /**
     * 必須項目不足エラーメッセージIDです。
     */
    private static final String INDISPENSABLE_ERROR = "CF16002";

    /**
     * 該当データなしエラーメッセージIDです。
     */
    private static final String DATA_ERROR = "CZ00121";

    /**
     * 排他エラーメッセージIDです。
     */
    private static final String LOCK_ERROR = "CZ00120";

    /**
     * DBでNullをせってい。
     */
    public static final int DB_INT_NULL = -1;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SComSupportHistoryEntryBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 対応履歴TBL の登録・更新制御を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext componentContext)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("■対応履歴登録BCSTART");
        }
        // リクエストBO
        SComSupportBasicEntryBO reqBo = (SComSupportBasicEntryBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // レスポンスBO
        SComSupportBasicEntryBO resBo = new SComSupportBasicEntryBO();

        // 直接に呼び出す場合 対応基本ID確認。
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
        } else {
            // ログ出力用の対応履歴ID
            resBo.setTaiouRId(reqBo.getTaiouRId());
        }

        if (SupportInfoReqSbtCdConstants.INSERT_R == (reqBo.getReqSbtCd())) {
            if (MHH.isDebug()) {
                MHH.debug("■要求種別コードが”対応履歴登録”の時登録する。");
            }

            // 要求種別コードが”登録”の時登録する。
            if (!insert(componentContext)) {
                return;
            } else {
                // アラームの情報を登録する。
                componentContext.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBo); // リクエスト電文
                // アラーム管理機能を呼び出します。
                // ！！！！！ ＲＭＩ呼び出しが行われるので注意(業務サーバ -> 監視サーバ)　！！！！！
                this.callSystemAlarmManageSupportViaRMI(componentContext);
            }

        } else if (SupportInfoReqSbtCdConstants.UPDATE_R == (reqBo.getReqSbtCd())) {
            if (MHH.isDebug()) {
                MHH.debug("■要求種別コードが“更新”の時更新する。");
            }

            // 要求種別コードが“更新”の時更新する。
            if (!update(componentContext)) {
                return;
            } else {
                // アラームの情報を登録する。
                componentContext.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBo); // リクエスト電文
                // アラーム管理機能を呼び出します。
                // ！！！！！ ＲＭＩ呼び出しが行われるので注意(業務サーバ -> 監視サーバ)　！！！！！
                this.callSystemAlarmManageSupportViaRMI(componentContext);
            }

        } else {
            if (MHH.isDebug()) {
                MHH.debug("■不正な要求種別コードが指定されています。");
            }

            resBo.setProcessResult(ProcessResultConstants.ERROR);
            resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_SYSTEM);
            // コンテキストに登録
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
            throw new EscapeBusinessComponentException();
        }

        // 関連ファイルを登録と削除する。
        List relatedFileList = reqBo.getTempFileList();
        if (relatedFileList != null && !relatedFileList.isEmpty()) {
            resBo =  (SComSupportBasicEntryBO)componentContext.get(ICsMessage.RESPONSE_MESSAGE_KEY);

            SComRelatedFileBO fileReq = new SComRelatedFileBO(reqBo);

            // 関連ファイル情報リスト設定
            fileReq.setRelatedFileList(relatedFileList);

            // 連絡・情報配信履歴ＩＤ
            fileReq.setRenHaisnSId(resBo.getRenHaisnSId());

            // 機能区分設定
            fileReq.setOpSbt(SComRelatedFileBO.OPSBT_ADD_AND_DEL);

            // 対応履歴ID設定
            fileReq.setTaiouRId(resBo.getTaiouRId());

            if (resBo.getTaiouRId() == NullValueConstants.LONG_NULL) {
                fileReq.setTaiouRId(reqBo.getTaiouRId());
            }

            // コンテキストに登録
            componentContext.put(ICsMessage.REQUEST_MESSAGE_KEY, fileReq);
            if (MHH.isDebug()) {
                MHH.debug("関連ファイル登録・削除機能呼び出し：fileReq : " + fileReq.toString());
            }

            SComRelatedFileBC fileBC = new SComRelatedFileBC(componentContext);
            try {
                fileBC.action();
            } finally {
                SComRelatedFileBO fileRes = (SComRelatedFileBO)componentContext.get(ICsMessage.RESPONSE_MESSAGE_KEY);
                resBo.setProcessResult(fileRes.getProcessResult());
                resBo.setDialogMessageId(fileRes.getDialogMessageId());
                resBo.setDialogMessage(fileRes.getDialogMessage());
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
            }

        }

    }

    /**
     * <p>[概 要] アラーム管理機能（対応）</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンテキスト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private void callSystemAlarmManageSupportViaRMI(BusinessComponentContext componentContext)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // コンテキストより情報の取得を行う。
        SComSupportBasicEntryBO resBo = (SComSupportBasicEntryBO)componentContext.get(ICsMessage.RESPONSE_MESSAGE_KEY);

        // ビジネスコンポーネントの呼出
        SComSystemAlarmManageSupportBC systemAlarmManageSupportBC
            = new SComSystemAlarmManageSupportBC(componentContext);

        // ！！！！！ ＲＭＩ呼び出しが行われるので注意(業務サーバ -> 監視サーバ)　！！！！！
        systemAlarmManageSupportBC.action();

        // レスポンスBO
        resBo.setProcessResult(ProcessResultConstants.NORMAL);
        // コンテキストに更新
        componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
    }

    /**
     * <p>[概 要] 対応履歴の登録(SQL実行)を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンテキスト
     * @return 処理結果
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private boolean insert(BusinessComponentContext componentContext)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // コネクション
        DBConnection conn = (DBConnection)componentContext.get(DB_CONNECTION_KEY);
        // BO
        // リクエストBO
        SComSupportBasicEntryBO reqBo = (SComSupportBasicEntryBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // レスポンスBO
        SComSupportBasicEntryBO resBo = new SComSupportBasicEntryBO();

        boolean flg = true;

        if (MHH.isDebug()) {
            MHH.debug("■対応履歴登録(SQL実行) START");
        }

        try {
            preprocessing(conn, reqBo);

            //CWK2-0158PT2,CWK2-0159PT2 追加開始
            // 対応基本排他処理。
            List supportBasic = checkSupportBasic(componentContext, reqBo.getTaiouId(), reqBo);
            if (supportBasic == null
                    || supportBasic.size() == 0) {
                if (MHH.isDebug()) {
                    MHH.debug("更新該当データなし");
                }

                // レスポンスに異常を示す値を設定
                resBo.setProcessResult(ProcessResultConstants.ERROR);
                resBo.setDialogMessageId(DATA_ERROR);
                resBo.setDialogMessage(MessageHandlerUtil.getMessage(DATA_ERROR));
                resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_DATA_NONE);
                // コンテキストに登録
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
                // 終了
                return false;
            }
            //CWK2-0158PT2,CWK2-0159PT2 追加終了

            // 警報種別名称取得
            if (reqBo.getKeihousbtNm() == null
                    && reqBo.getKeihousbtCd() != NullValueConstants.INT_NULL) {
                getKeihousbtNm(conn, reqBo);
            }

            // エラー検出時、処理を抜ける。
            if (reqBo.getDialogMessageId() != null) {

                resBo.setErrorNaiyo(reqBo.getErrorNaiyo());

                resBo.setProcessResult(ProcessResultConstants.ERROR);
                resBo.setDialogMessage(reqBo.getDialogMessage());
                resBo.setDialogMessageId(reqBo.getDialogMessageId());
                // コンテキストに登録
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
                return false;
            }

            //CWK2-0054FC 削除開始
            //// 対応基本情報更新情報取得
            //if (!selectKihon(conn, reqBo)) {
            //
            //    // 更新対象の対応基本情報が存在しない場合は
            //    resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_DATA_NONE);
            //
            //    resBo.setProcessResult(ProcessResultConstants.ERROR);
            //    resBo.setDialogMessageId(DATA_ERROR);
            //    resBo.setDialogMessage(MessageHandlerUtil.getMessage(DATA_ERROR));
            //    // コンテキストに登録
            //    componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
            //    return false;
            //}
            //CWK2-0054FC 削除終了

            // 登録値
            InsertClause insClause = new InsertClause();
            int count = 0; // 登録結果件数
            // ヒント句の設定
            HintClause hintClauseIns = new HintClause();
            hintClauseIns.clear();
            hintClauseIns.setComment(HINT_INS);

            //CWK2-0054FC 修正開始
            //int taioRId =
            //    Integer.parseInt(Long.toString(OracleSequenceGenerator.nextLongValue(conn, "A_TAIOU_RID_SEQ")));
            long taioRId = OracleSequenceGenerator.nextLongValue(conn, "A_TAIOU_RID_SEQ");
            //CWK2-0054FC 修正終了

            insClause.clear();
            insClause.longColumn("A_TAIOU_RID").setValue(taioRId);
            insClause.longColumn("A_TAIOU_ID").setValue(reqBo.getTaiouId());

            // 現在日付の取得
            Calendar calendar = Calendar.getInstance();
            Timestamp now = new Timestamp(calendar.getTimeInMillis());

            // 警報日時識別の設定。
            if (reqBo.getKeihoId() != NullValueConstants.LONG_NULL
                    && reqBo.getKeihoId() != DB_INT_NULL) {

                // 警報IDが設定されている場合、警報日時識別の取得を行う。
                getKeihodtSbt(conn, reqBo);
            }

            if (judgeTaiouMdt(reqBo) != null) {
                insClause.timestampColumn("A_TAIOU_MDT").setValue(judgeTaiouMdt(reqBo));
            } else {
                insClause.timestampColumn("A_TAIOU_MDT").setValue(now);
            }
            int iTaiouKbn = judgeTaiouKbn(reqBo);
            reqBo.setTaiouKbn(iTaiouKbn);
            if (iTaiouKbn != NullValueConstants.INT_NULL) {
                insClause.intColumn("A_TAIOU_KBN").setValue(iTaiouKbn);
            }
            if (reqBo.getTaiouNaiyo() != null
                    && reqBo.getTaiouNaiyo().length() != 0) {
                insClause.stringColumn("A_TAIOU_NAIYO").setValue(reqBo.getTaiouNaiyo());
            }
            if (reqBo.getRenrakuSCd() != NullValueConstants.INT_NULL
                    && reqBo.getRenrakuSCd() != DB_INT_NULL) {
                insClause.intColumn("A_RENRAKUS_CD").setValue(reqBo.getRenrakuSCd());
            }
            if (reqBo.getRenrakuDom() != NullValueConstants.INT_NULL
                    && reqBo.getRenrakuDom() != DB_INT_NULL) {
                insClause.intColumn("A_RENRAKU_DOM").setValue(reqBo.getRenrakuDom());
            } else {
                insClause.intColumn("A_RENRAKU_DOM").setValue(RenrakuDomConstants.INIT);
            }
            if (reqBo.getRenrakuKeka() != NullValueConstants.INT_NULL
                    && reqBo.getRenrakuKeka() != DB_INT_NULL) {
                insClause.intColumn("A_RENRAKU_KEKA").setValue(reqBo.getRenrakuKeka());
            }
            if (reqBo.getAudiCompNm() != null
                    && reqBo.getAudiCompNm().length() != 0) {
                insClause.stringColumn("A_AUDI_COMP_NM").setValue(reqBo.getAudiCompNm());
            }
            if (reqBo.getAudiBumnNm() != null
                    && reqBo.getAudiBumnNm().length() != 0) {
                insClause.stringColumn("A_AUDI_BUMN_NM").setValue(reqBo.getAudiBumnNm());
            }
            if (reqBo.getAudiTaioTaNm() != null
                    && reqBo.getAudiTaioTaNm().length() != 0) {
                insClause.stringColumn("A_AUDI_TAIO_TA_NM").setValue(reqBo.getAudiTaioTaNm());
            }
            if (reqBo.getAudiTel() != null
                    && reqBo.getAudiTel().length() != 0) {
                insClause.stringColumn("A_AUDI_TEL").setValue(reqBo.getAudiTel());
            }
            if (reqBo.getHaSitenCd() != NullValueConstants.INT_NULL
                    && reqBo.getHaSitenCd() != DB_INT_NULL) {
                insClause.intColumn("A_HA_SITEN_CD").setValue(reqBo.getHaSitenCd());
            }
            if (reqBo.getJisya() != null
                    && reqBo.getJisya().length() != 0) {
                insClause.stringColumn("A_JISYA").setValue(reqBo.getJisya());
            }
            if (reqBo.getJiBmn() != null
                    && reqBo.getJiBmn().length() != 0) {
                insClause.stringColumn("A_JIBMN").setValue(reqBo.getJiBmn());
            }
            if (reqBo.getPersonalUserId() != null
                    && reqBo.getPersonalUserId().length() != 0) {
                insClause.stringColumn("A_USER_ID").setValue(reqBo.getPersonalUserId());
            }
            if (reqBo.getTaiouNm() != null
                    && reqBo.getTaiouNm().length() != 0) {
                insClause.stringColumn("A_TAIOU_NM").setValue(reqBo.getTaiouNm());
            }
            if (reqBo.getHaUserKbnCd() != NullValueConstants.INT_NULL
                    && reqBo.getHaUserKbnCd() != DB_INT_NULL) {
                insClause.intColumn("A_HA_USERKBN_CD").setValue(reqBo.getHaUserKbnCd());
            }
            insClause.timestampColumn("A_REC_TIMESTAMP").setValue(now);
            if (reqBo.getPersonalUserId() != null
                    && reqBo.getPersonalUserId().length() != 0) {
                insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getPersonalUserId());
            }
            if (reqBo.getUnitSu() != NullValueConstants.INT_NULL
                    && reqBo.getUnitSu() != DB_INT_NULL) {
                insClause.intColumn("A_UNIT_SU").setValue(reqBo.getUnitSu());
            }
            if (reqBo.getHeHuFlg() != NullValueConstants.INT_NULL
                    && reqBo.getHeHuFlg() != DB_INT_NULL) {
                insClause.intColumn("A_HE_HU_FLG").setValue(reqBo.getHeHuFlg());
            }
            if (reqBo.getKeihouCd() != NullValueConstants.INT_NULL
                    && reqBo.getKeihouCd() != DB_INT_NULL) {
                insClause.intColumn("A_KEIHOU_CD").setValue(reqBo.getKeihouCd());
            }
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
            if (reqBo.getKeihodtSbt() != NullValueConstants.INT_NULL
                    && reqBo.getKeihodtSbt() != DB_INT_NULL) {
                insClause.intColumn("A_KEIHODT_SBT").setValue(reqBo.getKeihodtSbt());
            }
            if (reqBo.getTaioubunruiCd() != NullValueConstants.INT_NULL
                    && reqBo.getTaioubunruiCd() != DB_INT_NULL) {
                insClause.intColumn("A_TAIOUBUNRUI_CD").setValue(reqBo.getTaioubunruiCd());
            }
            if (reqBo.getTaioubunruiNm() != null
                    && reqBo.getTaioubunruiNm().length() != 0) {
                insClause.stringColumn("A_TAIOUBUNRUI_NM").setValue(reqBo.getTaioubunruiNm());
            }
            if (reqBo.getKeihoSibtCd() != NullValueConstants.INT_NULL
                    && reqBo.getKeihoSibtCd() != DB_INT_NULL) {
                insClause.intColumn("A_KEIHO_SIBT_CD").setValue(reqBo.getKeihoSibtCd());
            }
            if (reqBo.getkeihoSistCd() != NullValueConstants.INT_NULL
                    && reqBo.getkeihoSistCd() != DB_INT_NULL) {
                insClause.intColumn("A_KEIHO_SIST_CD").setValue(reqBo.getkeihoSistCd());
            }
            if (reqBo.getShindanG() != null
                    && reqBo.getShindanG().length() != 0) {
                insClause.stringColumn("A_SHINDAN_G").setValue(reqBo.getShindanG());
            }
            if (reqBo.getKeihoKeisokutiGrpId() != NullValueConstants.LONG_NULL
                    && reqBo.getKeihoKeisokutiGrpId() != DB_INT_NULL) {
                insClause.longColumn("A_KEISOKU_GID").setValue(reqBo.getKeihoKeisokutiGrpId());
            }
            if (reqBo.getKyoyuFlg() != NullValueConstants.INT_NULL
                    && reqBo.getKyoyuFlg() != DB_INT_NULL) {
                insClause.intColumn("A_KYOYU_FLG").setValue(reqBo.getKyoyuFlg());
            } else {
                insClause.intColumn("A_KYOYU_FLG").setValue(ZERO);
            }
            if (reqBo.getRenHaisnSId() != NullValueConstants.LONG_NULL
                    && reqBo.getRenHaisnSId() != DB_INT_NULL) {
                insClause.longColumn("A_REN_HAISN_S_ID").setValue(reqBo.getRenHaisnSId());
            }
            if (reqBo.getNgYouin() != null
                    && reqBo.getNgYouin().length() != 0) {
                insClause.stringColumn("A_NG_YOUIN").setValue(reqBo.getNgYouin());
            }
            //CWK2-0070SI4 修正開始
            //if (reqBo.getKeihoId() != NullValueConstants.LONG_NULL
            //        && reqBo.getKeihoId() != DB_INT_NULL) {
            // イベント履歴画面からの遷移時、もしくは警報IDが設定されている場合のみ登録処理を行う。
            if (reqBo.getIsEventFlg()
                    || (reqBo.getKeihoId() != NullValueConstants.LONG_NULL
                    && reqBo.getKeihoId() != DB_INT_NULL)) {
            //CWK2-0070SI4 修正終了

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
                if (reqBo.getTidenmskFlg() != NullValueConstants.INT_NULL
                        && reqBo.getTidenmskFlg() != DB_INT_NULL) {
                    insClause.intColumn("A_TIDENMSK_FLG").setValue(reqBo.getTidenmskFlg());
                }
                if (reqBo.getTidenmskcFlg() != NullValueConstants.INT_NULL
                        && reqBo.getTidenmskcFlg() != DB_INT_NULL) {
                    insClause.intColumn("A_TIDENMSKC_FLG").setValue(reqBo.getTidenmskcFlg());
                }
                if (reqBo.getKeihoMskFlg() != NullValueConstants.INT_NULL
                        && reqBo.getKeihoMskFlg() != DB_INT_NULL) {
                    insClause.intColumn("A_KEIHO_MSK_FLG").setValue(reqBo.getKeihoMskFlg());
                }
                if (reqBo.getKeihoMskcFlg() != NullValueConstants.INT_NULL
                        && reqBo.getKeihoMskcFlg() != DB_INT_NULL) {
                    insClause.intColumn("A_KEIHO_MSKC_FLG").setValue(reqBo.getKeihoMskcFlg());
                }
                if (reqBo.getBkeiFlg() != NullValueConstants.INT_NULL
                        && reqBo.getBkeiFlg() != DB_INT_NULL) {
                    insClause.intColumn("A_BKEI_FLG").setValue(reqBo.getBkeiFlg());
                }
                if (reqBo.getSinsetuFlg() != NullValueConstants.INT_NULL
                        && reqBo.getSinsetuFlg() != DB_INT_NULL) {
                    insClause.intColumn("A_SINSETU_FLG").setValue(reqBo.getSinsetuFlg());
                }
                if (reqBo.getResikenFlg() != NullValueConstants.INT_NULL
                        && reqBo.getResikenFlg() != DB_INT_NULL) {
                    insClause.intColumn("A_RESIKEN_FLG").setValue(reqBo.getResikenFlg());
                }
                if (reqBo.getSikenFlg() != NullValueConstants.INT_NULL
                        && reqBo.getSikenFlg() != DB_INT_NULL) {
                    insClause.intColumn("A_SIKEN_FLG").setValue(reqBo.getSikenFlg());
                }
                if (reqBo.getEnsikenFlg() != NullValueConstants.INT_NULL
                        && reqBo.getEnsikenFlg() != DB_INT_NULL) {
                    insClause.intColumn("A_ENSIKEN_FLG").setValue(reqBo.getEnsikenFlg());
                }
                if (reqBo.getTushincFlg() != NullValueConstants.INT_NULL
                        && reqBo.getTushincFlg() != DB_INT_NULL) {
                    insClause.intColumn("A_TUSHINC_FLG").setValue(reqBo.getTushincFlg());
                }
                if (reqBo.getHoudenFlg() != NullValueConstants.INT_NULL
                        && reqBo.getHoudenFlg() != DB_INT_NULL) {
                    insClause.intColumn("A_HOUDEN_FLG").setValue(reqBo.getHoudenFlg());
                }
            }

            count = SimpleSQLExecuter.insert(conn, "E_TAIOUR", insClause, hintClauseIns);

            if (count == 1) {
                // レスポンスBO
                resBo.setProcessResult(ProcessResultConstants.NORMAL);
                //CWK2-0028MA 追加開始
                resBo.setTaiouId(reqBo.getTaiouId());
                //CWK2-0028MA 追加終了
                resBo.setTaiouRId(taioRId);
                resBo.setRenHaisnSId(reqBo.getRenHaisnSId());
                if (MHH.isDebug()) {
                    MHH.debug("□OK : insert(Simple)");
                }
            }

            //CWK2-0054FC 削除開始
            //// 進捗状況を設定。
            //setSintyoku(reqBo, reqBo.getTaiouKbn());
            //CWK2-0054FC 削除終了
            // 対応基本テーブルの対応状態を更新する。
            setTaiouJotai(conn, reqBo, componentContext);

            //CWK2-0054FC 追加開始
            // 対応進捗更新処理
            SComSupportProgressChangeBO supportProgressChangeBo = new SComSupportProgressChangeBO(reqBo);
            supportProgressChangeBo.setTaiouId(reqBo.getTaiouId());
            componentContext.put(SComSupportProgressChangeBO.REQUEST_MESSAGE_KEY, supportProgressChangeBo);
            SComSupportProgressChangeBC supportProgressChangeBc = new SComSupportProgressChangeBC(componentContext);
            supportProgressChangeBc.action();
            //CWK2-0054FC 追加終了

            // コンテキストに登録
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
            if (MHH.isDebug()) {
                MHH.debug("===========対応履歴登録(SQL実行) END==================");
            }

        } catch (SQLException e) {
            if (MHH.isDebug()) {
                    MHH.debug("■ERR :insert(Simple)");
            }
            // データベース異常
            resBo.setProcessResult(ProcessResultConstants.ERROR);
            resBo.setDialogMessageId(SQL_ERROR);
            resBo.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR));
            resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_DB);
            // コンテキストに登録
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);

            throw new BusinessComponentException(e.getMessage(), e);
        }

        return flg;
    }

    /**
     * <p>[概 要] 対応区分を決定し、返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo リクエストBO
     * @return 対応区分
     */
    private int judgeTaiouKbn(SComSupportBasicEntryBO bo) {

        int rslt = TaiouKbnConstants.ELSE;  // 返却値

        // 処理が対応基本への登録の場合（以下の５つの値のみをとる）
        if (bo.getTaiouKbn() == NullValueConstants.INT_NULL) {

            if (JohosbtCdConstants.ALARM == bo.getJohosbtCd()
                    && HeHuFlgConstants.GENERATING == bo.getHeHuFlg()) {
                // 情報種別CD = 警報　＆　発信復旧フラグ　=発生 の場合警報発生を設定する。
                rslt = TaiouKbnConstants.ALARM_GEN;
            } else if (JohosbtCdConstants.ALARM == bo.getJohosbtCd()
                    && HeHuFlgConstants.RESTORATION == bo.getHeHuFlg()) {
                // 情報種別CD = 警報　＆　発信復旧フラグ　=復旧 の場合警報復旧を設定する。
                rslt = TaiouKbnConstants.ALARM_REST;
            } else if (JohosbtCdConstants.INQUIRY == bo.getJohosbtCd()) {
                // 情報種別CD = 問い合わせ  の場合,その値を設定する。
                rslt = TaiouKbnConstants.REQ;
            } else if (JohosbtCdConstants.DECLARATION == bo.getJohosbtCd()) {
                // 情報種別CD = 申告        の場合,その値を設定する。
                rslt = TaiouKbnConstants.DECLARATION;
            } else if (JohosbtCdConstants.WORK_DISCOVERY == bo.getJohosbtCd()) {
                // 情報種別CD = 作業発見    の場合,その値を設定する。
                rslt = TaiouKbnConstants.WORK_DISCOVERY;
            }
        } else {
            // 処理が対応基本への登録の場合
            // パラメータ．対応区分CD を設定する。
            rslt = bo.getTaiouKbn();
        }
        return rslt;
    }

    /**
     * <p>[概 要] 対応履歴の更新(SQL実行)を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンテキスト
     * @return 処理結果
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    private boolean update(BusinessComponentContext componentContext)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // コネクション
        DBConnection conn = (DBConnection)componentContext.get(DB_CONNECTION_KEY);
        // BO
        // リクエストBO
        SComSupportBasicEntryBO reqBo = (SComSupportBasicEntryBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);
        // レスポンスBO
        SComSupportBasicEntryBO resBo = new SComSupportBasicEntryBO();
        // 変更前情報BO
        SComSupportBasicEntryBO fBo = null;

        if (MHH.isDebug()) {
            MHH.debug("■対応履歴更新(SQL実行) START");
        }

        boolean flg = true;

        try {
            if (reqBo.getTaiouRId() == NullValueConstants.LONG_NULL) {

                if (MHH.isDebug()) {
                    MHH.debug("■■■　対応履歴IDがありません。　■■■");
                    MHH.debug("■■■　処理を終了します。　■■■");
                }

                resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_INDISPENSABLE);
                resBo.setProcessResult(ProcessResultConstants.ERROR);
                resBo.setDialogMessageId(INDISPENSABLE_ERROR);
                resBo.setDialogMessage("対応履歴ID" + MessageHandlerUtil.getMessage(INDISPENSABLE_ERROR));
                // コンテキストに登録
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
                // 終了
                return false;
            }
            //CWK2-0158PT2,CWK2-0159PT2 追加開始
            // 対応基本排他処理。
            List supportBasic = checkSupportBasic(componentContext, reqBo.getTaiouId(), reqBo);
            if (supportBasic == null
                    || supportBasic.size() == 0) {
                if (MHH.isDebug()) {
                    MHH.debug("更新該当データなし");
                }

                // レスポンスに異常を示す値を設定
                resBo.setProcessResult(ProcessResultConstants.ERROR);
                resBo.setDialogMessageId(DATA_ERROR);
                resBo.setDialogMessage(MessageHandlerUtil.getMessage(DATA_ERROR));
                resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_DATA_NONE);
                // コンテキストに登録
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
                // 終了
                return false;
            }
            //CWK2-0158PT2,CWK2-0159PT2 追加終了

            //CWK2-0158PT2,CWK2-0159PT2 追加開始
            // 対応履歴排他処理。
            List supportHistory = checkSupportHistory(componentContext, reqBo.getTaiouRId(), reqBo);
            if (supportHistory == null
                    || supportHistory.size() == 0) {
                if (MHH.isDebug()) {
                    MHH.debug("更新該当データなし");
                }

                // レスポンスに異常を示す値を設定
                resBo.setProcessResult(ProcessResultConstants.ERROR);
                resBo.setDialogMessageId(DATA_ERROR);
                resBo.setDialogMessage(MessageHandlerUtil.getMessage(DATA_ERROR));
                resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_DATA_NONE);
                // コンテキストに登録
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
                // 終了
                return false;
            }
            //CWK2-0158PT2,CWK2-0159PT2 追加終了

            // 更新前（現在）の状態を取得します。
            preprocessing2(conn, reqBo);

            // 更新前情報取得 対応履歴情報取得を行います。
            fBo = select(conn, reqBo);

            //CWK2-0083PT2 追加開始
            // 対応日時は秒のみの変更は 変更前と同じとして扱い、更新しない。(更新前情報で上書く)
            if (reqBo.getTaiouMdt() != null) {
                if (timeCheck(reqBo.getTaiouMdt(), fBo.getTaiouMdt())
                        && (reqBo.getTaiouMdt().getTime() != fBo.getTaiouMdt().getTime())) {
                    // YYYYMMDDHHMI までの情報が同値で 秒の単位のみ値が一致しない場合は、取得元の値で変更処理を行う。
                    reqBo.setTaiouMdt(fBo.getTaiouMdt());
                }
            }
            //CWK2-0083PT2 追加終了

            //CWK2-0158PT2,CWK2-0159PT2 削除開始 排他チェックを前段階で行う為不要
            //// 取得できなかった場合エラー
            //if (fBo == null) {
            //    if (MHH.isDebug()) {
            //        MHH.debug("更新該当データなし");
            //    }
            //
            //    // レスポンスに異常を示す値を設定
            //    resBo.setProcessResult(ProcessResultConstants.ERROR);
            //    resBo.setDialogMessageId(DATA_ERROR);
            //    resBo.setDialogMessage(MessageHandlerUtil.getMessage(DATA_ERROR));
            //    resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_DATA_NONE);
            //    // コンテキストに登録
            //    componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
            //    // 終了
            //    return false;
            //}
            //CWK2-0158PT2,CWK2-0159PT2 削除終了

            fBo.setUserKbnCd(fBo.getHaUserKbnCd());

            if (reqBo.getUserKbnCd() == NullValueConstants.INT_NULL) {
                reqBo.setUserKbnCd(reqBo.getUserKbn());
            }

            // エラー検出時、処理を抜ける。
            if (reqBo.getDialogMessageId() != null) {

                resBo.setErrorNaiyo(reqBo.getErrorNaiyo());

                resBo.setProcessResult(ProcessResultConstants.ERROR);
                resBo.setDialogMessage(reqBo.getDialogMessage());
                resBo.setDialogMessageId(reqBo.getDialogMessageId());
                // コンテキストに登録
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
                return false;
            }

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

            updClause.timestampColumn("A_TAIOU_MDT").setValue(judgeTaiouMdt(reqBo));
            updClause.intColumn("A_TAIOU_KBN").setValue(judgeTaiouKbn(reqBo));

            if (reqBo.getRenrakuDom() != NullValueConstants.INT_NULL) {
                if (reqBo.getRenrakuDom() == DB_INT_NULL) {
                    updClause.intColumn("A_RENRAKU_DOM").setNull();
                } else {
                    updClause.intColumn("A_RENRAKU_DOM").setValue(reqBo.getRenrakuDom());
                }
            }
            if (reqBo.getJisya() != null) {
                if (reqBo.getJisya().length() == 0) {
                    updClause.stringColumn("A_JISYA").setNull();
                } else {
                    updClause.stringColumn("A_JISYA").setValue(reqBo.getJisya());
                }
            }
            if (reqBo.getJiBmn() != null) {
                if (reqBo.getJiBmn().length() == 0) {
                    updClause.stringColumn("A_JIBMN").setNull();
                } else {
                    updClause.stringColumn("A_JIBMN").setValue(reqBo.getJiBmn());
                }
            }
            if (reqBo.getTaiouNm() != null) {
                if (reqBo.getTaiouNm().length() == 0) {
                    updClause.stringColumn("A_TAIOU_NM").setNull();
                } else {
                    updClause.stringColumn("A_TAIOU_NM").setValue(reqBo.getTaiouNm());
                }
            }
            if (reqBo.getTaiouNaiyo() != null) {
                if (reqBo.getTaiouNaiyo().length() == 0) {
                    updClause.stringColumn("A_TAIOU_NAIYO").setNull();
                } else {
                    updClause.stringColumn("A_TAIOU_NAIYO").setValue(reqBo.getTaiouNaiyo());
                }
            }
            if (reqBo.getRenrakuSCd() != NullValueConstants.INT_NULL) {
                if (reqBo.getRenrakuSCd() == DB_INT_NULL) {
                    updClause.intColumn("A_RENRAKUS_CD").setNull();
                } else {
                    updClause.intColumn("A_RENRAKUS_CD").setValue(reqBo.getRenrakuSCd());
                }
            }
            if (reqBo.getRenrakuKeka() != NullValueConstants.INT_NULL) {
                if (reqBo.getRenrakuKeka() == DB_INT_NULL) {
                    updClause.intColumn("A_RENRAKU_KEKA").setNull();
                } else {
                    updClause.intColumn("A_RENRAKU_KEKA").setValue(reqBo.getRenrakuKeka());
                }
            }
            if (reqBo.getAudiCompNm() != null) {
                if (reqBo.getAudiCompNm().length() == 0) {
                    updClause.stringColumn("A_AUDI_COMP_NM").setNull();
                } else {
                    updClause.stringColumn("A_AUDI_COMP_NM").setValue(reqBo.getAudiCompNm());
                }
            }
            if (reqBo.getAudiBumnNm() != null) {
                if (reqBo.getAudiBumnNm().length() == 0) {
                    updClause.stringColumn("A_AUDI_BUMN_NM").setNull();
                } else {
                    updClause.stringColumn("A_AUDI_BUMN_NM").setValue(reqBo.getAudiBumnNm());
                }
            }
            if (reqBo.getAudiTaioTaNm() != null) {
                if (reqBo.getAudiTaioTaNm().length() == 0) {
                    updClause.stringColumn("A_AUDI_TAIO_TA_NM").setNull();
                } else {
                    updClause.stringColumn("A_AUDI_TAIO_TA_NM").setValue(reqBo.getAudiTaioTaNm());
                }
            }
            if (reqBo.getAudiTel() != null) {
                if (reqBo.getAudiTel().length() == 0) {
                    updClause.stringColumn("A_AUDI_TEL").setNull();
                } else {
                    updClause.stringColumn("A_AUDI_TEL").setValue(reqBo.getAudiTel());
                }
            }
            if (reqBo.getNgYouin() != null) {
                if (reqBo.getNgYouin().length() == 0) {
                    updClause.stringColumn("A_NG_YOUIN").setNull();
                } else {
                    updClause.stringColumn("A_NG_YOUIN").setValue(reqBo.getNgYouin());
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
            if (reqBo.getSisnkaiBkRid() != NullValueConstants.LONG_NULL) {
                if (reqBo.getSisnkaiBkRid() == DB_INT_NULL) {
                    updClause.longColumn("A_SISNKAI_BK_RID").setNull();
                } else {
                    updClause.longColumn("A_SISNKAI_BK_RID").setValue(reqBo.getSisnkaiBkRid());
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
            if (reqBo.getKeihouCd() != NullValueConstants.INT_NULL) {
                if (reqBo.getKeihouCd() == DB_INT_NULL) {
                    updClause.intColumn("A_KEIHOU_CD").setNull();
                } else {
                    updClause.intColumn("A_KEIHOU_CD").setValue(reqBo.getKeihouCd());
                }
            }
            if (reqBo.getKeihouNm() != null) {
                if (reqBo.getKeihouNm().length() == 0) {
                    updClause.stringColumn("A_KEIHOU_TA_NM").setNull();
                } else {
                    updClause.stringColumn("A_KEIHOU_TA_NM").setValue(reqBo.getKeihouNm());
                }
            }
            updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
            if (reqBo.getPersonalUserId() != null) {
                if (reqBo.getPersonalUserId().length() == 0) {
                    updClause.stringColumn("A_REC_UPDATE_ID").setNull();
                } else {
                    updClause.stringColumn("A_REC_UPDATE_ID").setValue(reqBo.getPersonalUserId());
                }
            }

            // 更新条件
            where.longColumn("A_TAIOU_RID").equal(reqBo.getTaiouRId());

            try {
                // 処理実行
                //CWK2-0158PT2,CWK2-0159PT2 修正開始
                //count = SimpleSQLExecuter.update(conn, "E_TAIOUR", updClause, where, hintClauseUpd, true);
                count = SimpleSQLExecuter.update(conn, "E_TAIOUR", updClause, where, hintClauseUpd, false);
                //CWK2-0158PT2,CWK2-0159PT2 修正終了
            } catch (SQLException e) {
                // データベース異常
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
                // コンテキストに登録
                componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);

                throw new BusinessComponentException(e.getMessage(), e);
            }
            if (count == 1) {
                // レスポンスBO
                //CWK2-0028MA 追加開始
                resBo.setTaiouId(reqBo.getTaiouId());
                //CWK2-0028MA 追加終了
                resBo.setTaiouRId(reqBo.getTaiouRId());
                resBo.setRenHaisnSId(reqBo.getRenHaisnSId());
                resBo.setProcessResult(ProcessResultConstants.NORMAL);
                if (MHH.isDebug()) {
                    MHH.debug("□OK : update(Simple)");
                }
            }

            //CWK2-0054FC 追加開始
            // 対応進捗更新処理
            SComSupportProgressChangeBO supportProgressChangeBo = new SComSupportProgressChangeBO(reqBo);
            supportProgressChangeBo.setTaiouId(reqBo.getTaiouId());
            componentContext.put(SComSupportProgressChangeBO.REQUEST_MESSAGE_KEY, supportProgressChangeBo);
            SComSupportProgressChangeBC supportProgressChangeBc = new SComSupportProgressChangeBC(componentContext);
            supportProgressChangeBc.action();
            //CWK2-0054FC 追加終了

            // コンテキストに更新
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);
            if (MHH.isDebug()) {
                MHH.debug("■対応履歴更新(SQL実行) END");
            }

        } catch (SQLException e) {
            // データベース異常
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
            // コンテキストに登録
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);

            throw new BusinessComponentException(e.getMessage(), e);
        }
        return flg;
    }

    /**
     * <p>[概 要] 対応日時に設定する値を判定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo リクエストBo
     * @return 対応日時
     */
    private Timestamp judgeTaiouMdt(SComSupportBasicEntryBO bo) {

        Timestamp rslt = null;
        if (bo.getTaiouMdt() != null) {
            rslt = bo.getTaiouMdt();
        } else if (JohosbtCdConstants.ALARM == bo.getJohosbtCd()
                && HeHuFlgConstants.GENERATING == bo.getHeHuFlg()) {
            // 入力．情報種別＝警報　＆　入力．発生復旧フラグ＝発生　のとき：発生日時を設定する。
            rslt = bo.getHatuDt();
        } else if (JohosbtCdConstants.ALARM == bo.getJohosbtCd()
                && HeHuFlgConstants.RESTORATION == bo.getHeHuFlg()) {
            // 入力．情報種別＝警報　＆　入力．発生復旧フラグ＝復旧　のとき：復旧日時を設定する。
            rslt = bo.getHukuDt();
        } else {
            // 上記以外は現在日付
            Calendar calendar = Calendar.getInstance();
            rslt = new Timestamp(calendar.getTimeInMillis());
        }
        return rslt;
    }

    /**
     * <p>[概 要] 対応基本テーブルの対応状態CDを変更します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param kihonBo 対応基本テーブルの更新情報
     * @param componentContext コンテキスト
     * @throws BusinessComponentException SQL例外  コンポーネント実行例外
     * @throws SQLException SQL例外  コンポーネント実行例外
     */
    private void setTaiouJotai(DBConnection conn, SComSupportBasicEntryBO kihonBo, 
            BusinessComponentContext componentContext) throws SQLException, BusinessComponentException {
        long taiyoId = kihonBo.getTaiouId();
        //CWK2-0054FC 削除
        //int taiouJotai = kihonBo.getTaiouJyoutai();

        // レスポンスBO
        SComSupportBasicEntryBO resBo = new SComSupportBasicEntryBO();

        // 更新値
        UpdateClause updClause = new UpdateClause();
        WhereClause where = new WhereClause();

        // ヒント句の設定
        HintClause hintClauseUpd = new HintClause();
        hintClauseUpd.clear();
        hintClauseUpd.setComment(HINT_UPD);

        updClause.clear();
        where.clear();
        //CWK2-0054FC 削除開始
        //if (taiouJotai != NullValueConstants.LONG_NULL) {
        //    updClause.intColumn("A_TAIOU_JYOUTAI").setValue(taiouJotai);
        //    if (taiouJotai != TaiouJyoutaiCdConstants.FIN) {
        //        // 対応完了以外の場合、対応状態の値を設定する。
        //        updClause.intColumn("A_TAIOCYU_FLG").setValue(taiouJotai);
        //    }
        //}
        //if (kihonBo.getZerohouCd() != NullValueConstants.INT_NULL) {
        //    updClause.intColumn("A_ZEROHOU_CD").setValue(kihonBo.getZerohouCd());
        //}
        //if (kihonBo.getZerohouSu() != NullValueConstants.INT_NULL) {
        //    updClause.intColumn("A_ZEROHOU_SU").setValue(kihonBo.getZerohouSu());
        //}
        //if (kihonBo.getZerohouE() != NullValueConstants.INT_NULL) {
        //    updClause.intColumn("A_ZEROHOU_E").setValue(kihonBo.getZerohouE());
        //}
        //if (kihonBo.getRenDenCd() != NullValueConstants.INT_NULL) {
        //    updClause.intColumn("A_REN_DEN_CD").setValue(kihonBo.getRenDenCd());
        //}
        //if (kihonBo.getKaketukeReCd() != NullValueConstants.INT_NULL) {
        //    updClause.intColumn("A_KAKETUKE_RE_CD").setValue(kihonBo.getKaketukeReCd());
        //}
        //if (kihonBo.getKaketukeCd() != NullValueConstants.INT_NULL) {
        //    updClause.intColumn("A_KAKETUKE_CD").setValue(kihonBo.getKaketukeCd());
        //}
        //if (kihonBo.getSyuuriCd() != NullValueConstants.INT_NULL) {
        //    updClause.intColumn("A_SYUURI_CD").setValue(kihonBo.getSyuuriCd());
        //}
        //if (kihonBo.getEknsaCd() != NullValueConstants.INT_NULL) {
        //    updClause.intColumn("A_EKNSA_CD").setValue(kihonBo.getEknsaCd());
        //}
        //if (kihonBo.getRenEndCd() != NullValueConstants.INT_NULL) {
        //    updClause.intColumn("A_REN_END_CD").setValue(kihonBo.getRenEndCd());
        //}
        //if (kihonBo.getRenEndE() != NullValueConstants.INT_NULL) {
        //    updClause.intColumn("A_REN_END_E").setValue(kihonBo.getRenEndE());
        //}
        ////CWK2-0139SP 追加開始
        //if (kihonBo.getOpcHyoujiFlg() != NullValueConstants.INT_NULL) {
        //    updClause.intColumn("A_OPC_HYOUJI_FLG").setValue(kihonBo.getOpcHyoujiFlg());
        //}
        ////CWK2-0139SP 追加終了
        //CWK2-0054FC 削除終了
        //CWK2-0319PT 削除開始
        //if (kihonBo.getTaiouKbn() == TaiouKbnConstants.ALARM_REST
        //        && !isHukuDtCheck(conn, kihonBo)) {
        //    updClause.timestampColumn("A_HUKU_DT").setValue(kihonBo.getTaiouMdt());
        //}
        //CWK2-0319PT 削除終了
        if (kihonBo.getTaiouKbn() == TaiouKbnConstants.ALARM_GEN) {
            // 発生警報の場合
            if (kihonBo.getKeihodtSbt() != NullValueConstants.INT_NULL) {
                updClause.intColumn("A_KEIHODT_HA_SBT").setValue(kihonBo.getKeihodtSbt());
            }
            //CWK2-0098MA 削除開始
            //// 警報継続中フラグ ON
            //updClause.intColumn("A_KEIZOKU_FLG").setValue(KeizokuFlgConstants.ON);
            //CWK2-0098MA 削除終了
        } else if (kihonBo.getTaiouKbn() == TaiouKbnConstants.ALARM_REST) {
            // 復旧警報の場合
            //CWK2-0319PT 修正開始
            //if (kihonBo.getKeihodtSbt() != NullValueConstants.INT_NULL) {
            //    updClause.intColumn("A_KEIHODT_FU_SBT").setValue(kihonBo.getKeihodtSbt());
            //// 警報継続中フラグ OFF
            //updClause.intColumn("A_KEIZOKU_FLG").setValue(KeizokuFlgConstants.OFF);
            //}
            if (kihonBo.getKeihoId() != NullValueConstants.LONG_NULL
                    && kihonBo.getKeihoId() != DB_INT_NULL
                    && isHaFuChk(conn, kihonBo.getTaiouId(), kihonBo.getKeihoId())) {
                if (kihonBo.getKeihodtSbt() != NullValueConstants.INT_NULL) {
                    updClause.intColumn("A_KEIHODT_FU_SBT").setValue(kihonBo.getKeihodtSbt());
                }
                updClause.timestampColumn("A_HUKU_DT").setValue(kihonBo.getTaiouMdt());
            }
            //CWK2-0098MA 削除開始
            //// 警報継続中フラグ OFF
            //updClause.intColumn("A_KEIZOKU_FLG").setValue(KeizokuFlgConstants.OFF);
            //CWK2-0098MA 削除終了
            //CWK2-0319PT 修正終了
        }
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        if (kihonBo.getUserId() != null) {
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(kihonBo.getUserId());
        }
        // 検索条件
        where.longColumn("A_TAIOU_ID").equal(taiyoId);
        try {
            // 処理実行
            //CWK2-0158PT2,CWK2-0159PT2 修正開始
            //SimpleSQLExecuter.update(conn, "E_TAIOU", updClause, where, hintClauseUpd, true);
            SimpleSQLExecuter.update(conn, "E_TAIOU", updClause, where, hintClauseUpd, false);
            //CWK2-0158PT2,CWK2-0159PT2 修正終了
        } catch (SQLException e) {
            // データベース異常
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
            // コンテキストに登録
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);

            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] SetTaiouJotaiを実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CW22-0186SI 追加。</p>
     * @param conn DBコネクション
     * @param kihonBo 対応基本テーブルの更新情報
     * @param componentContext コンテキスト
     * @throws BusinessComponentException SQL例外  コンポーネント実行例外
     * @throws SQLException SQL例外  コンポーネント実行例外
     */
    protected void callSetTaiouJotai(DBConnection conn, SComSupportBasicEntryBO kihonBo,
            BusinessComponentContext componentContext) throws SQLException, BusinessComponentException {

        try {
            setTaiouJotai(conn, kihonBo, componentContext);
        } catch (SQLException e) {
            throw e;
        } catch (BusinessComponentException e) {
            throw e;
        }
    }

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
            MHH.debug("#####対応履歴取得処理(SQL実行) START");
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

        selClause.column("A_TAIOU_ID");
        selClause.column("A_HA_USERKBN_CD");
        selClause.column("A_HA_SITEN_CD");
        selClause.column("A_SITEN_CD");
        selClause.column("A_TAIOU_KBN");
        selClause.column("A_EIGYO_CD");
        selClause.column("A_SC_CD");
        selClause.column("A_BILL_ID");
        selClause.column("A_SOTI_ID");
        selClause.column("A_SISNKAI_SOTA_CD");
        selClause.column("A_TAIOU_SOTISBT_CD");
        //CWK2-0083PT2 追加
        selClause.column("A_TAIOU_MDT");

        // 検索条件
        where.longColumn("A_TAIOU_RID").equal(reqBo.getTaiouRId());
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_TAIOUR", selClause, where
                , hintClauseSel).iterator();

        SComSupportBasicEntryBO fbo = new SComSupportBasicEntryBO();

        if (it.hasNext()) {
            data = (HashMap)it.next();

            if (data.get("A_TAIOU_ID") != null) {
                //CWK2-0145MA 修正開始
                //fbo.setTaiouId(Integer.parseInt(String.valueOf(data.get("A_TAIOU_ID"))));
                fbo.setTaiouId(Long.parseLong(String.valueOf(data.get("A_TAIOU_ID"))));
                //CWK2-0145MA 修正終了
            }
            if (data.get("A_HA_USERKBN_CD") != null) {
                fbo.setHaUserKbnCd(Integer.parseInt(String.valueOf(data.get("A_HA_USERKBN_CD"))));
            }
            if (data.get("A_HA_SITEN_CD") != null) {
                fbo.setHaSitenCd(Integer.parseInt(String.valueOf(data.get("A_HA_SITEN_CD"))));
            }
            if (data.get("A_SITEN_CD") != null) {
                fbo.setSitenCd(Integer.parseInt(String.valueOf(data.get("A_SITEN_CD"))));
            }
            if (data.get("A_TAIOU_KBN") != null) {
                fbo.setTaiouKbn(Integer.parseInt(String.valueOf(data.get("A_TAIOU_KBN"))));
            }
            if (data.get("A_EIGYO_CD") != null) {
                fbo.setEigyoCd(Integer.parseInt(String.valueOf(data.get("A_EIGYO_CD"))));
            }
            if (data.get("A_SC_CD") != null) {
                fbo.setScCd(Integer.parseInt(String.valueOf(data.get("A_SC_CD"))));
            }
            if (data.get("A_SISNKAI_SOTA_CD") != null) {
                fbo.setSisnkaiSoCd(Integer.parseInt(String.valueOf(data.get("A_SISNKAI_SOTA_CD"))));
            }
            if (data.get("A_TAIOU_SOTISBT_CD") != null) {
                fbo.setTaiouSotiSbtCd(Integer.parseInt(String.valueOf(data.get("A_TAIOU_SOTISBT_CD"))));
            }
            if (data.get("A_BILL_ID") != null) {
                fbo.setBillId(String.valueOf(data.get("A_BILL_ID")));
            }
            if (data.get("A_SOTI_ID") != null) {
                fbo.setSotiId(String.valueOf(data.get("A_SOTI_ID")));
            }
            //CWK2-0083PT2 追加開始
            if (data.get("A_TAIOU_MDT") != null) {
                fbo.setTaiouMdt((Timestamp)data.get("A_TAIOU_MDT"));
            }
            //CWK2-0083PT2 追加終了

        } else {
            if (MHH.isDebug()) {
                MHH.debug("#####更新対象レコードなし");
            }
            return null;
        }

        if (MHH.isDebug()) {
            MHH.debug("#####対応履歴取得処理 (SQL実行)END");
        }
        return fbo;
    }

    //CWK2-0054FC 削除開始
    ///**
    // * <p>[概 要] 入力チェックのために（更新前後の値の比較）対応基本の取得(SQL実行)を行います。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <p>[履 歴] CWK2-0054FC 対応により削除。</p>
    // * @param conn DBコネクション
    // * @param reqBo 更新情報
    // * @return 対応基本情報存在判定 true:対応情報存在 false:対応情報無し
    // * @throws SQLException SQL例外  コンポーネント実行例外
    // * @throws EscapeBusinessComponentException  コンポーネント実行例外
    // */
    //private boolean selectKihon(DBConnection conn, SComSupportBasicEntryBO reqBo)
    //        throws SQLException, EscapeBusinessComponentException {
    //
    //    // BO
    //    if (MHH.isDebug()) {
    //        MHH.debug("#####対応基本取得処理(SQL実行) START");
    //    }
    //    //
    //    // SELECT
    //    //
    //    SelectClause selClause = new SelectClause();
    //    WhereClause where = new WhereClause();
    //    HashMap data = null; //取得データ
    //    HintClause hintClauseSel = new HintClause();
    //    hintClauseSel.setComment(HINT_SEL);
    //
    //    selClause.clear();
    //    where.clear();
    //    // 項目
    //    selClause.setDistinct(true);
    //
    //    selClause.column("A_TAIOU_JYOUTAI");    // 対応状態
    //    selClause.column("A_ZEROHOU_CD");       // 0報連絡状態CD
    //    selClause.column("A_ZEROHOU_SU");       // 0報・終報連絡必要数
    //    selClause.column("A_ZEROHOU_E");        // 0報連絡終了数
    //    selClause.column("A_REN_DEN_CD");       // 電力会社連絡状態CD
    //    selClause.column("A_KAKETUKE_RE_CD");   // 駆付要請状態CD
    //    selClause.column("A_KAKETUKE_CD");      // 駆付状態CD
    //    selClause.column("A_SYUURI_CD");        // 修理措置状態CD
    //    selClause.column("A_EKNSA_CD");         // 最終検査状態CD
    //    selClause.column("A_REN_END_CD");       // 終報連絡状態CD
    //    selClause.column("A_REN_END_E");        // 終報連絡終了数
    //
    //    // 検索条件
    //    where.longColumn("A_TAIOU_ID").equal(reqBo.getTaiouId());
    //    // 処理実行
    //    Iterator it = SimpleSQLExecuter.select(conn, "E_TAIOU", selClause, where
    //            , hintClauseSel).iterator();
    //
    //    if (it.hasNext()) {
    //        data = (HashMap)it.next();
    //
    //        if (data.get("A_TAIOU_JYOUTAI") != null) {
    //            reqBo.setTaiouJyoutai(Integer.parseInt(String.valueOf(data.get("A_TAIOU_JYOUTAI"))));
    //        }
    //        if (data.get("A_ZEROHOU_CD") != null) {
    //            reqBo.setZerohouCd(Integer.parseInt(String.valueOf(data.get("A_ZEROHOU_CD"))));
    //        }
    //        if (data.get("A_ZEROHOU_SU") != null) {
    //            reqBo.setZerohouSu(Integer.parseInt(String.valueOf(data.get("A_ZEROHOU_SU"))));
    //        }
    //        if (data.get("A_ZEROHOU_E") != null) {
    //            reqBo.setZerohouE(Integer.parseInt(String.valueOf(data.get("A_ZEROHOU_E"))));
    //        }
    //        if (data.get("A_REN_DEN_CD") != null) {
    //            reqBo.setRenDenCd(Integer.parseInt(String.valueOf(data.get("A_REN_DEN_CD"))));
    //        }
    //        if (data.get("A_KAKETUKE_RE_CD") != null) {
    //            reqBo.setKaketukeReCd(Integer.parseInt(String.valueOf(data.get("A_KAKETUKE_RE_CD"))));
    //        }
    //        if (data.get("A_KAKETUKE_CD") != null) {
    //            reqBo.setKaketukeCd(Integer.parseInt(String.valueOf(data.get("A_KAKETUKE_CD"))));
    //        }
    //        if (data.get("A_SYUURI_CD") != null) {
    //            reqBo.setSyuuriCd(Integer.parseInt(String.valueOf(data.get("A_SYUURI_CD"))));
    //        }
    //        if (data.get("A_EKNSA_CD") != null) {
    //            reqBo.setEknsaCd(Integer.parseInt(String.valueOf(data.get("A_EKNSA_CD"))));
    //        }
    //        if (data.get("A_REN_END_CD") != null) {
    //            reqBo.setRenEndCd(Integer.parseInt(String.valueOf(data.get("A_REN_END_CD"))));
    //        }
    //        if (data.get("A_REN_END_E") != null) {
    //            reqBo.setRenEndE(Integer.parseInt(String.valueOf(data.get("A_REN_END_E"))));
    //        }
    //
    //        if (MHH.isDebug()) {
    //            MHH.debug("#####更新対象レコードあり");
    //            MHH.debug("#####対応基本取得処理 (SQL実行)END");
    //        }
    //        return true;
    //    } else {
    //        if (MHH.isDebug()) {
    //            MHH.debug("#####更新対象レコードなし");
    //            MHH.debug("#####対応基本取得処理 (SQL実行)END");
    //        }
    //        return false;
    //    }
    //}
    //CWK2-0054FC 削除終了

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
     * <p>[概 要] 警報日時識別取得。</p>
     * <p>[詳 細] 警報履歴テーブルより警報日時識別の取得を行なう。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo 共通ビジネスオブジェクト
     * @throws SQLException SQL例外  コンポーネント実行例外
     */
    private void getKeihodtSbt(DBConnection conn, SComSupportBasicEntryBO reqBo)
                    throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("###### 警報履歴の検索処理開始: " + reqBo.getFdcInfoNum());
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

        selClause.column("A_KEIHODT_SBT");

        // 検索条件
        where.longColumn("A_KEIHO_ID").equal(reqBo.getKeihoId());

        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_KEIHOR", selClause, where, hintClauseSel).iterator();

        if (it.hasNext()) {
            if (MHH.isDebug()) {
                MHH.debug("#####取得レコードあり");
            }

            data = (HashMap)it.next();

            if (data.get("A_KEIHODT_SBT") != null) {
                reqBo.setKeihodtSbt(Integer.parseInt(String.valueOf(data.get("A_KEIHODT_SBT"))));
            }

        } else {
            if (MHH.isDebug()) {
                MHH.debug("#####取得レコードなし");
            }

            reqBo.setKeihodtSbt(NullValueConstants.INT_NULL);
        }

        if (MHH.isDebug()) {
            MHH.debug("###### 警報履歴の検索処理終了: " + reqBo.getFdcInfoNum());
        }
    }

    //CWK2-0319PT 削除開始
    ///**
    // * <p>[概 要] 復旧日時が設定されているかどうかを判定する。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <p>[履 歴] CWK2-0319PT 対応により削除。</p>
    // * @param conn DBコネクション
    // * @param reqBo 対応基本テーブルの情報
    // * @return 復旧日時判定 true:設定済み false:未設定
    // * @throws SQLException SQL例外  コンポーネント実行例外
    // */
    //private boolean isHukuDtCheck(DBConnection conn, SComSupportBasicEntryBO reqBo) throws SQLException {
    //
    //    // SELECT
    //    SelectClause selClause = new SelectClause();
    //    WhereClause where = new WhereClause();
    //    HashMap data = null; //取得データ
    //    HintClause hintClauseSel = new HintClause();
    //    hintClauseSel.setComment(HINT_SEL);
    //
    //    selClause.clear();
    //    where.clear();
    //    // 項目
    //    selClause.setDistinct(true);
    //
    //    selClause.column("A_HUKU_DT");
    //
    //    // 検索条件
    //    where.longColumn("A_TAIOU_ID").equal(reqBo.getTaiouId());
    //
    //    // 処理実行
    //    Iterator it = SimpleSQLExecuter.select(conn, "E_TAIOU", selClause, where, hintClauseSel).iterator();
    //
    //    if (it.hasNext()) {
    //        data = (HashMap)it.next();
    //        if (data.get("A_HUKU_DT") != null) {
    //            if (MHH.isDebug()) {
    //                MHH.debug("#####取得レコードあり");
    //                MHH.debug("#####復旧日時設定済み");
    //            }
    //            return true;
    //        } else {
    //            if (MHH.isDebug()) {
    //                MHH.debug("#####取得レコードあり");
    //                MHH.debug("#####復旧日時未設定");
    //            }
    //            return false;
    //        }
    //
    //    } else {
    //        if (MHH.isDebug()) {
    //            MHH.debug("#####取得レコードなし");
    //        }
    //
    //        return false;
    //    }
    //
    //}
    //CWK2-0319PT 削除終了

    //CWK2-0319PT 追加開始
    /**
     * <p>[概 要] 発生復旧警報ペアチェック。</p>
     * <p>[詳 細] 復旧警報が発生警報にペアと成っているかを判定する。</p>
     * <p>[備 考] true: 発生復旧警報がペアとなっている。
     *            false: 発生復旧警報がペアとなっていない。</p>
     * <p>[履 歴] CWK2-0319PT 対応により追加。</p>
     * @param conn DBコネクション
     * @param lngTaiouID 履歴追加対象の対応基本ＩＤ
     * @param lngKeihoID 復旧警報ＩＤ
     * @return 判定結果
     * @throws SQLException SQL例外 コンポーネント実行例外
     */
    private boolean isHaFuChk(DBConnection conn, long lngTaiouID, long lngKeihoID) throws SQLException {
        boolean isReturn = false;
        long lngHatuKeihouID1 = NullValueConstants.LONG_NULL;
        long lngHatuKeihouID2 = NullValueConstants.LONG_NULL;
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HashMap data = null; //取得データ
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        Iterator it = null;

        if (MHH.isDebug()) {
            MHH.debug("##### Start 発生復旧警報紐付けチェック");
        }

        // 履歴追加対象の対応基本ＩＤより 警報ＩＤ 取得
        selClause.clear();
        where.clear();
        // 項目
        selClause.setDistinct(true);

        selClause.column("A_KEIHO_ID");

        // 検索条件
        where.longColumn("A_TAIOU_ID").equal(lngTaiouID);

        // 処理実行
        it = SimpleSQLExecuter.select(conn, "E_TAIOU", selClause, where, hintClauseSel).iterator();

        if (it.hasNext()) {
            data = (HashMap)it.next();
            if (data.get("A_KEIHO_ID") != null) {
                lngHatuKeihouID1 = Long.parseLong(data.get("A_KEIHO_ID").toString());
            }
        }
        if (lngHatuKeihouID1 == NullValueConstants.LONG_NULL) {
            if (MHH.isDebug()) {
                MHH.debug("##### 対応基本En.警報ＩＤ = null");
                MHH.debug("##### End 発生復旧警報紐付けチェック");
            }
            return isReturn;
        } else {
            if (MHH.isDebug()) {
                MHH.debug("##### 対応基本En.警報ＩＤ = " + lngHatuKeihouID1);
            }
        }

        // 復旧警報ＩＤに紐付く発生警報ＩＤ 取得
        selClause.clear();
        where.clear();
        // 項目
        selClause.setDistinct(true);

        selClause.column("A_GEN_ID");

        // 検索条件
        where.longColumn("A_KEIHO_ID").equal(lngKeihoID);

        // 処理実行
        it = SimpleSQLExecuter.select(conn, "E_KEIHOR", selClause, where, hintClauseSel).iterator();

        if (it.hasNext()) {
            data = (HashMap)it.next();
            if (data.get("A_GEN_ID") != null) {
                lngHatuKeihouID2 = Long.parseLong(data.get("A_GEN_ID").toString());
            }
        }
        if (lngHatuKeihouID2 == NullValueConstants.LONG_NULL) {
            if (MHH.isDebug()) {
                MHH.debug("##### 警報履歴En.発生警報ＩＤ = null");
                MHH.debug("##### End 発生復旧警報紐付けチェック");
            }
            return isReturn;
        } else {
            if (MHH.isDebug()) {
                MHH.debug("##### 警報履歴En.発生警報ＩＤ = " + lngHatuKeihouID2);
            }
        }

        // 警報ＩＤ判定
        if (lngHatuKeihouID1 == lngHatuKeihouID2) {
            if (MHH.isDebug()) {
                MHH.debug("##### 対応基本En.警報ＩＤ ＝ 警報履歴En.発生警報ＩＤ");
            }
            isReturn = true;
        } else {
            if (MHH.isDebug()) {
                MHH.debug("##### 対応基本En.警報ＩＤ ≠ 警報履歴En.発生警報ＩＤ");
            }
        }

        if (MHH.isDebug()) {
            MHH.debug("##### End 発生復旧警報紐付けチェック");
        }

        return isReturn;
    }
    //CWK2-0319PT 追加終了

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

    //CWK2-0158PT2,CWK2-0159PT2 追加開始
    /**
     * <p>[概 要] 対応基本情報を排他検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンテキスト
     * @param taiouId 対応基本ID
     * @param resBo レスポンスＢＯ
     * @return 対応基本ID
     * @throws BusinessComponentException コンポーネント実行例外
     */
    private List checkSupportBasic(BusinessComponentContext componentContext,
                                    long taiouId,
                                    SComSupportBasicEntryBO resBo)
            throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("###対応基本情報排他検索 Start");
        }
        List returnList = null;
        try {
            // データコネクション
            DBConnection conn = (DBConnection) componentContext.get(DB_CONNECTION_KEY);

            // 対応基本排他処理
            SComSupportInfoSearchBO checkBO = new SComSupportInfoSearchBO();
            SComSupportInfoSearchDAO checkDAO = new SComSupportInfoSearchDAO();
            checkBO.setTaiouId(taiouId);
            returnList = (List)checkDAO.select(conn, checkBO);
        } catch (SQLException e) {
            resBo.setProcessResult(ProcessResultConstants.ERROR);
            if (e.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                if (MHH.isDebug()) {
                    MHH.debug("#####ERR :更新 排他エラー");
                }
                resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_LOCK);
                resBo.setDialogMessageId(LOCK_ERROR);
                resBo.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR));
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("#####ERR :更新 SQLエラー");
                }
                resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_DB);
                resBo.setDialogMessageId(SQL_ERROR);
                resBo.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR));
            }
            // コンテキストに登録
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);

            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            if (MHH.isDebug()) {
                MHH.debug("###対応基本情報排他検索 End");
            }
        }

        return returnList;
    }
    //CWK2-0158PT2,CWK2-0159PT2 追加終了

    //CWK2-0158PT2,CWK2-0159PT2 追加開始
    /**
     * <p>[概 要] 対応履歴情報を排他検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext コンテキスト
     * @param taiouRid 対応履歴ID
     * @param resBo レスポンスＢＯ
     * @return 対応履歴ID
     * @throws BusinessComponentException コンポーネント実行例外
     */
    private List checkSupportHistory(BusinessComponentContext componentContext,
                                    long taiouRid,
                                    SComSupportBasicEntryBO resBo)
            throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("###対応履歴情報排他検索 Start");
        }
        List returnList = null;
        try {
            // データコネクション
            DBConnection conn = (DBConnection) componentContext.get(DB_CONNECTION_KEY);

            // 対応基本排他処理
            SComSupportInfoSearchBO checkBO = new SComSupportInfoSearchBO();
            SComSupportInfoSearchDAO checkDAO = new SComSupportInfoSearchDAO();
            checkBO.setTaiouRid(taiouRid);
            returnList = (List)checkDAO.select(conn, checkBO);
        } catch (SQLException e) {
            resBo.setProcessResult(ProcessResultConstants.ERROR);
            if (e.getErrorCode() == OracleErrCdConstants.ORA_00054) {
                if (MHH.isDebug()) {
                    MHH.debug("#####ERR :更新 排他エラー");
                }
                resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_LOCK);
                resBo.setDialogMessageId(LOCK_ERROR);
                resBo.setDialogMessage(MessageHandlerUtil.getMessage(LOCK_ERROR));
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("#####ERR :更新 SQLエラー");
                }
                resBo.setErrorNaiyo(SComSupportBasicEntryBO.ERROR_NAIYO_DB);
                resBo.setDialogMessageId(SQL_ERROR);
                resBo.setDialogMessage(MessageHandlerUtil.getMessage(SQL_ERROR));
            }
            // コンテキストに登録
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBo);

            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            if (MHH.isDebug()) {
                MHH.debug("###対応履歴情報排他検索 End");
            }
        }

        return returnList;
    }
    //CWK2-0158PT2,CWK2-0159PT2 追加終了

    /**
     * <p>[概 要] 実行機能名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    //CWK2-0054FC 削除開始
    ///**
    // * <p>[概 要] ログを出力します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <p>[履 歴] CWK2-0319PT 対応により削除。</p>
    // * @param context 共有オブジェクト格納オブジェクト
    // * @param logLevel ログレベル
    // * @param msgId ログ出力メッセージID
    // * @param msgValues ログ出力編集パラメータ
    // */
    //private void writeLog(BusinessComponentContext context, int logLevel, String msgId, Object[] msgValues) {
    //    AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
    //    AbstractLogHelper logHelper = null;
    //    if (logLevel == MessageHandler.FATAL) {
    //        logHelper = new FatalErrorLogHelper();
    //    } else if (logLevel == MessageHandler.ERROR) {
    //        logHelper = new ErrorLogHelper();
    //    } else if (logLevel == MessageHandler.WARNING) {
    //        logHelper = new WarningLogHelper();
    //    } else if (logLevel == MessageHandler.INFO) {
    //        logHelper = new InformationLogHelper();
    //    } else {
    //        return;
    //    }
    //    logHelper.setExecutorName(FUNCTION_NAME);
    //    logHelper.setUserId(req.getUserId());
    //    logHelper.setMessageId(msgId);
    //    if (msgValues != null) {
    //        logHelper.setMessageValues(msgValues);
    //    }
    //    logHelper.writeLog();
    //}
    //CWK2-0054FC 削除終了

    //CWK2-0054FC 削除開始
    ///**
    // * <p>[概 要] ログを出力します。</p>
    // * <p>[詳 細] 特にありません。</p>
    // * <p>[備 考] 特にありません。</p>
    // * <p>[履 歴] CWK2-0319PT 対応により削除。</p>
    // * @param context 共有オブジェクト格納オブジェクト
    // * @param logLevel ログレベル
    // * @param msgId ログ出力メッセージID
    // */
    //private void writeLog(BusinessComponentContext context, int logLevel, String msgId) {
    //    writeLog(context, logLevel, msgId, null);
    //}
    //CWK2-0054FC 削除終了
}

/*
 * $Log: SComSupportHistoryEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
