package jp.co.ntt_f.ops.operation.bizcomponent.support.alarm.systemalarmsetup;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Collection;
import java.util.Date;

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
import jp.co.ntt_f.ops.common.constants.MukoFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.message.cs.support.alarm.systemalarmsetup.SystemAlarmSetupReqBO;
import jp.co.ntt_f.ops.message.cs.support.alarm.systemalarmsetup.SystemAlarmSetupResBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandler;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] システムシステムアラームの業務ロジッククラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/11 CWK2-0092FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 唐 俊輝 初版
 * @author 2006/09/11 山口 優 CWK2-0092FC2 対応
 */
public class SystemAlarmSetupEntryBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmSetupEntryBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
            .getMessageHandlingHelper(SystemAlarmSetupEntryBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "システムシステムアラーム業務ロジッククラス";

    /**
     * クラス名です。
     */
    private static final String CLASS_NAME = "SystemAlarmSetupEntryBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT = DBUtil
            .createSelHintComment(CLASS_NAME);

    /**
     * 登録済みのメッセージIDです。
     */
    private static final String TOUROKU_ZUMI = "CF41008";

    /**
     * 登録・更新件数が０件の場合のメッセージＩＤ
     */
    private static final String NO_UPDATE_DATA_MESSAGE = "CZ00014";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public SystemAlarmSetupEntryBC(BusinessComponentContext context) {
        super(context);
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

        // BO定義
        SystemAlarmSetupReqBO req = (SystemAlarmSetupReqBO) context
        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        SystemAlarmSetupResBO res = new SystemAlarmSetupResBO(req);

        int count = 0;
        try {
            //コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // システムアラーム設定ＩＤが存在するなら、ＤＢアクセスを行う。
            long sysAlmRid = req.getSysAlmRid();
            if (sysAlmRid == NullValueConstants.LONG_NULL) {
                // 追加します。
                count = insert(conn, req);
                // 追加できなかった場合、
                if (count < 1) {
                    // BusinessComponentContextにBOを登録します。
                    res.setProcessResult(ProcessResultConstants.ERROR);
                } else {
                    // BusinessComponentContextにBOを登録します。
                    res.setProcessResult(ProcessResultConstants.NORMAL);
                }
            } else if (!checkSystemAlarmId(conn, req)) {
                // 他で削除されている場合です。
                res.setProcessResult(ProcessResultConstants.ERROR);
                res.setDialogMessageId(NO_UPDATE_DATA_MESSAGE);
                // 終了
                return;
            } else {
                // 更新をします。
                count = update(conn, req);
                // 更新できなかった場合、
                if (count < 1) {
                    // BusinessComponentContextにBOを登録します。
                    res.setProcessResult(ProcessResultConstants.ERROR);
                } else {
                    // BusinessComponentContextにBOを登録します。
                    res.setProcessResult(ProcessResultConstants.NORMAL);
                }
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            context.put(ICsMessage.REQUEST_MESSAGE_KEY, req);
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, res);
        }
    }

    /**
     * <p>[概 要] システムアラーム設定テーブルに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqbo リクエストBO
     * @return 登録件数
     * @throws SQLException データベースアクセスエラー
     */
    private int insert(DBConnection conn,
            SystemAlarmSetupReqBO reqbo) throws SQLException {

        // 登録件数
        int count = 0;

        //ヒント句の設定
        HintClause hintClauseIns = new HintClause();
        hintClauseIns.setComment(HINT);

        // insert節
        InsertClause insClause = new InsertClause();

        // OracleSequenceを使ってシステムアラーム設定IDを発行する。
        long sysAlmsId = OracleSequenceGenerator.nextLongValue(conn,
                "A_SYS_ALM_RID_SEQ");

        // システムアラーム設定IDを設定
        insClause.longColumn("A_SYS_ALM_RID").setValue(sysAlmsId);

        // アラーム名称を設定
        if (reqbo.getAlmNm() != null) {
            insClause.stringColumn("A_ALM_NM").setValue(reqbo.getAlmNm());
        } else {
            insClause.stringColumn("A_ALM_NM").setNull();
        }

        // アラーム起動設定フラグを設定
        if (reqbo.getAlmKidoFlg() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_ALM_KIDO_FLG").setValue(
                    reqbo.getAlmKidoFlg());
        } else {
            insClause.intColumn("A_ALM_KIDO_FLG").setNull();
        }

        // 進捗状況区分ＣＤ（起動）を設定
        if (reqbo.getSincyokuSCd() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_SINCYOKU_S_CD").setValue(
                    reqbo.getSincyokuSCd());
        } else {
            insClause.intColumn("A_SINCYOKU_S_CD").setNull();
        }

        // 開始・完了フラグ（起動）を設定
        if (reqbo.getStEdSFlg() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_ST_ED_S_FLG").setValue(reqbo.getStEdSFlg());
        } else {
            insClause.intColumn("A_ST_ED_S_FLG").setNull();
        }

        // 進捗状況区分ＣＤ（解除）を設定
        if (reqbo.getSincyokuECd() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_SINCYOKU_E_CD").setValue(
                    reqbo.getSincyokuECd());
        } else {
            insClause.intColumn("A_SINCYOKU_E_CD").setNull();
        }

        // 開始・完了フラグ（解除）を設定
        if (reqbo.getStEdEFlg() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_ST_ED_E_FLG").setValue(reqbo.getStEdEFlg());
        } else {
            insClause.intColumn("A_ST_ED_E_FLG").setNull();
        }

        // 通知間隔を設定
        if (reqbo.getTuchiIntval() != null) {
            insClause.stringColumn("A_TUCHI_INTVAL").setValue(
                    reqbo.getTuchiIntval());
        } else {
            insClause.stringColumn("A_TUCHI_INTVAL").setNull();
        }

        // 繰り返し有効フラグを設定
        if (reqbo.getOrikaeFlg() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_ORIKAE_FLG").setValue(reqbo.getOrikaeFlg());
        } else {
            insClause.intColumn("A_ORIKAE_FLG").setNull();
        }

        // 通知端末種別ＣＤを設定
        if (reqbo.getTermTuchi() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_TERM_TUCHI").setValue(reqbo.getTermTuchi());
        } else {
            insClause.intColumn("A_TERM_TUCHI").setNull();
        }

        // 通知内容を設定
        if (reqbo.getTuchiNm() != null) {
            insClause.stringColumn("A_TUCHI_NM").setValue(reqbo.getTuchiNm());
        } else {
            insClause.stringColumn("A_TUCHI_NM").setNull();
        }

        // ブロック支店ＣＤを設定
        if (reqbo.getSitenCd() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_SITEN_CD").setValue(reqbo.getSitenCd());
        } else {
            insClause.intColumn("A_SITEN_CD").setNull();
        }

        // 県域支店ＣＤを設定
        if (reqbo.getEigyoCd() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_EIGYO_CD").setValue(reqbo.getEigyoCd());
        } else {
            insClause.intColumn("A_EIGYO_CD").setNull();
        }

        // サービスセンタＣＤを設定
        if (reqbo.getScCd() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_SC_CD").setValue(reqbo.getScCd());
        } else {
            insClause.intColumn("A_SC_CD").setNull();
        }

        // ビルＩＤを設定
        if (reqbo.getBillId() != null) {
            insClause.stringColumn("A_BILL_ID").setValue(reqbo.getBillId().trim());
        } else {
            insClause.stringColumn("A_BILL_ID").setNull();
        }

        // 監視装置ＩＤを設定
        if (reqbo.getSotiId() != null) {
            insClause.stringColumn("A_SOTI_ID").setValue(reqbo.getSotiId().trim());
        } else {
            insClause.stringColumn("A_SOTI_ID").setNull();
        }

        // 装置群ＣＤを設定
        if (reqbo.getSotignCd() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_SOTIGN_CD").setValue(reqbo.getSotignCd());
        } else {
            insClause.intColumn("A_SOTIGN_CD").setNull();
        }

        // 装置種別群ＣＤを設定
        if (reqbo.getSotisbtCd() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_SOTISBT_CD").setValue(reqbo.getSotisbtCd());
        } else {
            insClause.intColumn("A_SOTISBT_CD").setNull();
        }

        // 資産管理会社ＣＤを設定
        if (reqbo.getSisnkaiCd() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_SISNKAI_CD").setValue(reqbo.getSisnkaiCd());
        } else {
            insClause.intColumn("A_SISNKAI_CD").setNull();
        }

        // 警報内容CDを設定
        if (reqbo.getKeihouCd() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_KEIHOU_CD").setValue(reqbo.getKeihouCd());
        } else {
            insClause.intColumn("A_KEIHOU_CD").setNull();
        }

        // 警報種別CDを設定
        if (reqbo.getKeihousbtCd() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_KEIHOUSBT_CD").setValue(
                    reqbo.getKeihousbtCd());
        } else {
            insClause.intColumn("A_KEIHOUSBT_CD").setNull();
        }

        // 警報識別CDを設定
        if (reqbo.getKeihoSibtCd() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_KEIHO_SIBT_CD").setValue(
                    reqbo.getKeihoSibtCd());
        } else {
            insClause.intColumn("A_KEIHO_SIBT_CD").setNull();
        }

        // 警報識別詳細CDを設定
        if (reqbo.getKeihoSistCd() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_KEIHO_SIST_CD").setValue(
                    reqbo.getKeihoSistCd());
        } else {
            insClause.intColumn("A_KEIHO_SIST_CD").setNull();
        }

        // 開始日時を設定
        if (reqbo.getYukoFromMdt() != null) {
            insClause.timestampColumn("A_YUKO_FROM_MDT").setValue(
                    reqbo.getYukoFromMdt());
        } else {
            insClause.timestampColumn("A_YUKO_FROM_MDT").setNull();
        }

        // 終了日時を設定
        if (reqbo.getYukoEndMdt() != null) {
            insClause.timestampColumn("A_YUKO_END_MDT").setValue(
                    reqbo.getYukoEndMdt());
        } else {
            insClause.timestampColumn("A_YUKO_END_MDT").setNull();
        }

        // 無効化フラグを設定(有効を固定で設定)
        insClause.intColumn("A_MUKO_FLG").setValue(MukoFlgConstants.FLG_YUKO);

        // レコード更新者を設定
        if (reqbo.getUserId() != null) {
            insClause.stringColumn("A_REC_UPDATE_ID").setValue(
                    reqbo.getUserId());
        } else {
            insClause.stringColumn("A_REC_UPDATE_ID").setNull();
        }
        // レコード更新日時を設定
        insClause.timestampColumn("A_REC_TIMESTAMP").setValue(
                new Timestamp((new Date()).getTime()));

        count = SimpleSQLExecuter.insert(conn, "E_SYSALM", insClause, hintClauseIns);
        return count;
    }

    /**
     * <p>[概 要] システムアラーム設定テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqbo リクエストBO
     * @return 更新件数
     * @throws SQLException データベースアクセスエラー
     */
    private int update(DBConnection conn,
            SystemAlarmSetupReqBO reqbo) throws SQLException {
        // 更新件数
        int count = 0;

        //ヒント句の設定
        HintClause hintClauseUpd = new HintClause();
        hintClauseUpd.setComment(HINT);

        // update節
        UpdateClause updClause = new UpdateClause();

        // where節
        WhereClause whereClause = new WhereClause();

        // アラーム名称を設定
        if (reqbo.getAlmNm() != null) {
            updClause.stringColumn("A_ALM_NM").setValue(reqbo.getAlmNm());
        } else {
            updClause.stringColumn("A_ALM_NM").setNull();
        }

        // アラーム起動設定フラグを設定
        if (reqbo.getAlmKidoFlg() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_ALM_KIDO_FLG").setValue(
                    reqbo.getAlmKidoFlg());
        } else {
            updClause.intColumn("A_ALM_KIDO_FLG").setNull();
        }

        // 進捗状況区分ＣＤ（起動）を設定
        if (reqbo.getSincyokuSCd() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_SINCYOKU_S_CD").setValue(
                    reqbo.getSincyokuSCd());
        } else {
            updClause.intColumn("A_SINCYOKU_S_CD").setNull();
        }

        // 開始・完了フラグ（起動）を設定
        if (reqbo.getStEdSFlg() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_ST_ED_S_FLG").setValue(reqbo.getStEdSFlg());
        } else {
            updClause.intColumn("A_ST_ED_S_FLG").setNull();
        }

        // 進捗状況区分ＣＤ（解除）を設定
        if (reqbo.getSincyokuECd() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_SINCYOKU_E_CD").setValue(
                    reqbo.getSincyokuECd());
        } else {
            updClause.intColumn("A_SINCYOKU_E_CD").setNull();
        }

        // 開始・完了フラグ（解除）を設定
        if (reqbo.getStEdEFlg() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_ST_ED_E_FLG").setValue(reqbo.getStEdEFlg());
        } else {
            updClause.intColumn("A_ST_ED_E_FLG").setNull();
        }

        // 通知間隔を設定
        if (reqbo.getTuchiIntval() != null) {
            updClause.stringColumn("A_TUCHI_INTVAL").setValue(
                    reqbo.getTuchiIntval());
        } else {
            updClause.stringColumn("A_TUCHI_INTVAL").setNull();
        }

        // 繰り返し有効フラグを設定
        if (reqbo.getOrikaeFlg() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_ORIKAE_FLG").setValue(reqbo.getOrikaeFlg());
        } else {
            updClause.intColumn("A_ORIKAE_FLG").setNull();
        }

        // 通知端末種別ＣＤを設定
        if (reqbo.getTermTuchi() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_TERM_TUCHI").setValue(reqbo.getTermTuchi());
        } else {
            updClause.intColumn("A_TERM_TUCHI").setNull();
        }

        // 通知内容を設定
        if (reqbo.getTuchiNm() != null) {
            updClause.stringColumn("A_TUCHI_NM").setValue(reqbo.getTuchiNm());
        } else {
            updClause.stringColumn("A_TUCHI_NM").setNull();
        }

        // ブロック支店ＣＤを設定
        if (reqbo.getSitenCd() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_SITEN_CD").setValue(reqbo.getSitenCd());
        } else {
            updClause.intColumn("A_SITEN_CD").setNull();
        }

        // 県域支店ＣＤを設定
        if (reqbo.getEigyoCd() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_EIGYO_CD").setValue(reqbo.getEigyoCd());
        } else {
            updClause.intColumn("A_EIGYO_CD").setNull();
        }

        // サービスセンタＣＤを設定
        if (reqbo.getScCd() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_SC_CD").setValue(reqbo.getScCd());
        } else {
            updClause.intColumn("A_SC_CD").setNull();
        }

        // ビルＩＤを設定
        if (reqbo.getBillId() != null) {
            updClause.stringColumn("A_BILL_ID").setValue(reqbo.getBillId().trim());
        } else {
            updClause.stringColumn("A_BILL_ID").setNull();
        }

        // 監視装置ＩＤを設定
        if (reqbo.getSotiId() != null) {
            updClause.stringColumn("A_SOTI_ID").setValue(reqbo.getSotiId().trim());
        } else {
            updClause.stringColumn("A_SOTI_ID").setNull();
        }

        // 装置群ＣＤを設定
        if (reqbo.getSotignCd() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_SOTIGN_CD").setValue(reqbo.getSotignCd());
        } else {
            updClause.intColumn("A_SOTIGN_CD").setNull();
        }

        // 装置種別群ＣＤを設定
        if (reqbo.getSotisbtCd() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_SOTISBT_CD").setValue(reqbo.getSotisbtCd());
        } else {
            updClause.intColumn("A_SOTISBT_CD").setNull();
        }

        // 資産管理会社ＣＤを設定
        if (reqbo.getSisnkaiCd() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_SISNKAI_CD").setValue(reqbo.getSisnkaiCd());
        } else {
            updClause.intColumn("A_SISNKAI_CD").setNull();
        }

        // 警報内容CDを設定
        if (reqbo.getKeihouCd() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_KEIHOU_CD").setValue(reqbo.getKeihouCd());
        } else {
            updClause.intColumn("A_KEIHOU_CD").setNull();
        }

        // 警報種別CDを設定
        if (reqbo.getKeihousbtCd() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_KEIHOUSBT_CD").setValue(
                    reqbo.getKeihousbtCd());
        } else {
            updClause.intColumn("A_KEIHOUSBT_CD").setNull();
        }

        // 警報識別CDを設定
        if (reqbo.getKeihoSibtCd() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_KEIHO_SIBT_CD").setValue(
                    reqbo.getKeihoSibtCd());
        } else {
            updClause.intColumn("A_KEIHO_SIBT_CD").setNull();
        }

        // 警報識別詳細CDを設定
        if (reqbo.getKeihoSistCd() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_KEIHO_SIST_CD").setValue(
                    reqbo.getKeihoSistCd());
        } else {
            updClause.intColumn("A_KEIHO_SIST_CD").setNull();
        }

        // 開始日時を設定
        if (reqbo.getYukoFromMdt() != null) {
            updClause.timestampColumn("A_YUKO_FROM_MDT").setValue(
                    reqbo.getYukoFromMdt());
        } else {
            updClause.timestampColumn("A_YUKO_FROM_MDT").setNull();
        }

        // 終了日時を設定
        if (reqbo.getYukoEndMdt() != null) {
            updClause.timestampColumn("A_YUKO_END_MDT").setValue(
                    reqbo.getYukoEndMdt());
        } else {
            updClause.timestampColumn("A_YUKO_END_MDT").setNull();
        }

        // 無効化フラグを設定(有効を固定で設定)
        updClause.intColumn("A_MUKO_FLG").setValue(MukoFlgConstants.FLG_YUKO);

        // レコード更新者を設定
        if (reqbo.getUserId() != null) {
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(
                    reqbo.getUserId());
        } else {
            updClause.stringColumn("A_REC_UPDATE_ID").setNull();
        }
        // レコード更新日時を設定
        updClause.timestampColumn("A_REC_TIMESTAMP").setValue(
                new Timestamp((new Date()).getTime()));

        whereClause.longColumn("A_SYS_ALM_RID").equal(reqbo.getSysAlmRid());
        count = SimpleSQLExecuter.update(conn, "E_SYSALM", updClause,
                whereClause, hintClauseUpd, false);

        return count;
    }

    /**
     * <p>[概 要] システムアラーム設定ID の存在チェックを行うメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 存在チェック結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    private boolean checkSystemAlarmId(DBConnection conn,
            SystemAlarmSetupReqBO bo) throws SQLException {
        boolean rtnflg = false;

        long sysAlmRid = bo.getSysAlmRid();
        if (sysAlmRid == NullValueConstants.LONG_NULL) {
            return rtnflg;
        }

        // 簡易SQL
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hintClauseSel = new HintClause();

        // ヒント句です。
        hintClauseSel.setComment(HINT);

        // タイマー取得簡易SQL
        selClause.setDistinct(true);
        selClause.column("A_SYS_ALM_RID");
        where.longColumn("A_SYS_ALM_RID").equal(sysAlmRid);

        // SQL文を発行します。
        Collection result = SimpleSQLExecuter.select(conn, "E_SYSALM",
                selClause, where, hintClauseSel);
        if (result != null && result.size() > 0) {
            rtnflg = true;
        }
        return rtnflg;
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("Start [" + CLASS_NAME + "] " + FUNCTION_NAME);
            MHH.debug("req:" + context.get(ICsMessage.REQUEST_MESSAGE_KEY));
        }
    }

    // CWK2-0092FC2 削除開始
//    /**
//     * <p>[概 要] 例外発生時の処理を実行します。</p>
//     * <p>[詳 細] 例外発生時の処理を行います。</p>
//     * <p>[備 考] CWK2-0092FC2 対応により削除。</p>
//     * @param context 共有オブジェクト格納オブジェクト
//     * @param e Exceptionから派生した例外
//     * @throws BusinessComponentException 例外発生時処理の実行に失敗した場合
//     * @throws EscapeBusinessComponentException 例外発生時処理の実行に失敗した場合
//     */
//    protected void doCatch(BusinessComponentContext context, Exception e) throws BusinessComponentException,
//            EscapeBusinessComponentException {
//        AbstractCsMessage req = (AbstractCsMessage) context.get(ICsMessage.REQUEST_MESSAGE_KEY);
//        ErrorLogHelper logHelper = new ErrorLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(req.getUserId());
//        logHelper.setException(e);
//        logHelper.writeLog();
//    }
    // CWK2-0092FC2 削除終了

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context) throws BusinessComponentException,
            EscapeBusinessComponentException {
        if (MHH.isDebug()) {
            MHH.debug("res:" + context.get(ICsMessage.RESPONSE_MESSAGE_KEY));
            MHH.debug("End [" + CLASS_NAME + "] " + FUNCTION_NAME);
        }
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
    /**
     * <p>[概 要] ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param logLevel ログレベル
     * @param msgId ログ出力メッセージID
     */
    private void writeLog(BusinessComponentContext context, int logLevel, String msgId) {
        writeLog(context, logLevel, msgId, null);
    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: SystemAlarmSetupEntryBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
