package jp.co.ntt_f.ops.common.bizcomponent.alarm;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;

import jp.co.ntt_f.ops.base.bizcomponent.AbstractBusinessComponent;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SupportBasicJudgeBO;
import jp.co.ntt_f.ops.common.bizcomponent.supportbasic.SupportBasicJudgeDAO;
import jp.co.ntt_f.ops.common.constants.AlmSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] アラーム設定テーブル登録/更新を行います。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/06/14 CWK2-0159SP 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 * @author 2006/06/14 藤本 勇人 CWK2-0159SP 対応
 */
public class SComAlarmSetBC extends AbstractBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SComAlarmSetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "アラーム設定テーブル登録/更新機能";

    /**
     * 対応基本ＩＤが存在しない状態で登録・更新しようとした場合のメッセージＩＤ
     */
    private static final String NO_TAIOUID_ERR_MESSAGE = "CF15003";

    // CWK2-0159SP 削除開始
    ///**
    // * コネクションの取得ができない場合のメッセージＩＤ
    // */
    //private static final String NO_CONN_ERR_MESSAGE = "CZ00102";
    //
    ///**
    // * XMLファイルの取得ができない場合のメッセージＩＤ
    // */
    //private static final String CANT_GET_FILE_MESSAGE = "CZ00021";
    // CWK2-0159SP 削除終了

//    /**
//     * 設定ファイルのパスです。
//     */
//    private static final String CONFIG_PATH = "config";

//    /**
//     * 設定ファイルのパスです。
//     */
//    private static final String SERVER_PATH = "OperationServer";

    /**
     * キー項目（項目のテンプレート）です。
     */
    public static final String KEY_IP_ADDRESS = "ip_address";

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
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SComAlarmSetBC.class);

    /**
     * ヒント句
     */
    private static final String HINT = DBUtil.createInsHintComment("SComAlarmSetBC");

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SComAlarmSetBC(BusinessComponentContext componentContext) {
            super(componentContext);
    }

    /**
     * <p>[概 要] アラーム設定テーブルの登録、更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     * @see SComAlarmSetReqBO SComAlarmSetResBO
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext componentContext)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // BO定義
        SComAlarmSetReqBO reqBO = null;
        SComAlarmSetResBO resBO = null;

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection)componentContext.get(DB_CONNECTION_KEY);

            // 電文からリクエストBOを取得
            reqBO = (SComAlarmSetReqBO)componentContext.get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 対応基本ＩＤの存在チェックフラグ
            boolean taiouIdFlg = true;
            // 対応基本ＩＤの存在チェック
            taiouIdFlg = checkTaiouId(conn, reqBO);

            // 対応基本ＩＤが存在するなら、ＤＢアクセスを行う。
            if (taiouIdFlg) {
                // 登録・更新の判断
                if (reqBO.getAlmsId() == NullValueConstants.LONG_NULL) {
                    // アラームテーブルに登録
                    resBO = insert(conn, reqBO);
                } else {
                    // アラームテーブルを更新
                    resBO = update(conn, reqBO);
                }

                // 処理が正常完了。
                resBO.setProcessResult(ProcessResultConstants.NORMAL);
            } else {
                resBO = new SComAlarmSetResBO(reqBO);
                // 対応基本ＩＤがないならエラーとする。
                resBO.setDialogMessageId(NO_TAIOUID_ERR_MESSAGE);
                resBO.setProcessResult(ProcessResultConstants.ERROR);
                // 終了
                return;
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (Exception e) {
            throw new EscapeBusinessComponentException();
        } finally {
            componentContext.put(ICsMessage.REQUEST_MESSAGE_KEY, reqBO);
            componentContext.put(ICsMessage.RESPONSE_MESSAGE_KEY, resBO);
        }
    }

    /**
     * <p>[概 要] アラーム設定テーブルに登録します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn  DBコネクション
     * @param reqbo リクエストBO
     * @return 登録件数
     * @throws SQLException データベースアクセスエラー
     */
    public SComAlarmSetResBO insert(DBConnection conn, SComAlarmSetReqBO reqbo)
            throws SQLException {

        // レスポンスBOを作成
        SComAlarmSetResBO res = new SComAlarmSetResBO(reqbo);

        // 登録件数
        int count = 0;

        // ヒント句の設定
        HintClause hintClauseIns = new HintClause();
        hintClauseIns.setComment(HINT);

        // insert節
        InsertClause insClause = new InsertClause();

        // OracleSequenceを使ってアラーム設定IDを発行する。
        long almsId = OracleSequenceGenerator.nextLongValue(conn, "A_ALMS_ID_SEQ");
        // アラーム設定IDを設定
        insClause.longColumn("A_ALMS_ID").setValue(almsId);
        // 対応基本IDを設定
        if (reqbo.getTaiouId() != NullValueConstants.LONG_NULL) {
            insClause.longColumn("A_TAIOU_ID").setValue(reqbo.getTaiouId());
        } else {
            insClause.longColumn("A_TAIOU_ID").setNull();
        }
        // アラーム種別を設定
        if (reqbo.getAlmSbt() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_ALM_SBT").setValue(reqbo.getAlmSbt());
        } else {
            insClause.intColumn("A_ALM_SBT").setNull();
        }
        // アラーム名称を設定
        if (reqbo.getAlmNm() != null) {
            insClause.stringColumn("A_ALM_NM").setValue(reqbo.getAlmNm());
        } else {
            insClause.stringColumn("A_ALM_NM").setNull();
        }
        // アラーム起動設定フラグを設定
        if (reqbo.getAlmKidoFlg() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_ALM_KIDO_FLG").setValue(reqbo.getAlmKidoFlg());
        } else {
            insClause.intColumn("A_ALM_KIDO_FLG").setNull();
        }
        // 警報内容CDを設定
        if (reqbo.getKeihouCd() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_KEIHOU_CD").setValue(reqbo.getKeihouCd());
        } else {
            insClause.intColumn("A_KEIHOU_CD").setNull();
        }
        // 警報種別CDを設定
        if (reqbo.getKeihousbtCd() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_KEIHOUSBT_CD").setValue(reqbo.getKeihousbtCd());
        } else {
            insClause.intColumn("A_KEIHOUSBT_CD").setNull();
        }
        // 警報識別CDを設定
        if (reqbo.getKeihouSibtCd() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_KEIHO_SIBT_CD").setValue(reqbo.getKeihouSibtCd());
        } else {
            insClause.intColumn("A_KEIHO_SIBT_CD").setNull();
        }
        // 警報識別詳細CDを設定
        if (reqbo.getKeihouSistCd() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_KEIHO_SIST_CD").setValue(reqbo.getKeihouSistCd());
        } else {
            insClause.intColumn("A_KEIHO_SIST_CD").setNull();
        }
        // 進捗状況区分ＣＤ（起動）を設定
        if (reqbo.getSincyokuSCd() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_SINCYOKU_S_CD").setValue(reqbo.getSincyokuSCd());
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
            insClause.intColumn("A_SINCYOKU_E_CD").setValue(reqbo.getSincyokuECd());
        } else {
            insClause.intColumn("A_SINCYOKU_E_CD").setNull();
        }
        // 開始・完了フラグ（解除）を設定
        if (reqbo.getStEdEFlg() != NullValueConstants.INT_NULL) {
            insClause.intColumn("A_ST_ED_E_FLG").setValue(reqbo.getStEdEFlg());
        } else {
            insClause.intColumn("A_ST_ED_E_FLG").setNull();
        }
        // タイマ起動日時を設定
        if (reqbo.getKanniKidoMdt() != null) {
            insClause.timestampColumn("A_KANNI_KIDO_MDT").setValue(new Timestamp(reqbo.getKanniKidoMdt().getTime()));
        } else {
            insClause.timestampColumn("A_KANNI_KIDO_MDT").setNull();
        }
        // 通知時間を設定
        if (reqbo.getTuchiMtm() != null) {
            insClause.timestampColumn("A_TUCHI_MTM").setValue(new Timestamp(reqbo.getTuchiMtm().getTime()));
        } else {
            insClause.timestampColumn("A_TUCHI_MTM").setNull();
        }
        // 通知間隔を設定
        if (reqbo.getTuchiIntval() != null) {
            insClause.stringColumn("A_TUCHI_INTVAL").setValue(reqbo.getTuchiIntval());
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
        // 端末管理ＩＤを設定
        insClause.stringColumn("A_TERM_ID").setValue(reqbo.getTermId());
        // 通知内容を設定
        if (reqbo.getTuchiNm() != null) {
            insClause.stringColumn("A_TUCHI_NM").setValue(reqbo.getTuchiNm());
        } else {
            insClause.stringColumn("A_TUCHI_NM").setNull();
        }
        // タスクＩＤを設定
        if (reqbo.getTaskId() != null) {
            insClause.stringColumn("A_TASK_ID").setValue(reqbo.getTaskId());
        } else {
            insClause.stringColumn("A_TASK_ID").setNull();
        }
        // レコード更新者を設定
        if (reqbo.getUserId() != null) {
            insClause.stringColumn("A_REC_UPDATE_ID").setValue(reqbo.getUserId());
        } else {
            insClause.stringColumn("A_REC_UPDATE_ID").setNull();
        }
        // レコード更新日時を設定
        insClause.timestampColumn("A_REC_TIMESTAMP").setValue(new Timestamp((new Date()).getTime()));

        count = SimpleSQLExecuter.insert(conn, "E_ALM", insClause, hintClauseIns);

        // レスポンスBO設定
        res.setResultCount(count);
        res.setAlmsId(almsId);

        return res;
    }

    /**
     * <p>[概 要] アラーム設定テーブルを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn  DBコネクション
     * @param reqbo リクエストBO
     * @return 更新件数
     * @throws SQLException データベースアクセスエラー
     */
    public SComAlarmSetResBO update(DBConnection conn, SComAlarmSetReqBO reqbo)
            throws SQLException {

        // レスポンスBOを作成
        SComAlarmSetResBO res = new SComAlarmSetResBO(reqbo);
        // 更新件数
        int count = 0;

        // ヒント句の設定
        HintClause hintClauseUpd = new HintClause();
        hintClauseUpd.setComment(HINT);

        // update節
        UpdateClause updClause = new UpdateClause();

        // where節
        WhereClause whereClause = new WhereClause();

        // 対応基本IDを設定
        if (reqbo.getTaiouId() != NullValueConstants.LONG_NULL) {
            updClause.longColumn("A_TAIOU_ID").setValue(reqbo.getTaiouId());
        }
        // アラーム種別を設定
        if (reqbo.getAlmSbt() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_ALM_SBT").setValue(reqbo.getAlmSbt());
        }
        // アラーム名称を設定
        if (reqbo.getAlmNm() != null) {
            updClause.stringColumn("A_ALM_NM").setValue(reqbo.getAlmNm());
        }
        // アラーム起動設定フラグを設定
        if (reqbo.getAlmKidoFlg() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_ALM_KIDO_FLG").setValue(reqbo.getAlmKidoFlg());
        }
        // 警報内容CDを設定
        if (reqbo.getKeihouCd() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_KEIHOU_CD").setValue(reqbo.getKeihouCd());
        }
        // 警報種別CDを設定
        if (reqbo.getKeihousbtCd() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_KEIHOUSBT_CD").setValue(reqbo.getKeihousbtCd());
        }
        // 警報識別CDを設定
        if (reqbo.getKeihouSibtCd() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_KEIHO_SIBT_CD").setValue(reqbo.getKeihouSibtCd());
        }
        // 警報識別詳細CDを設定
        if (reqbo.getKeihouSistCd() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_KEIHO_SIST_CD").setValue(reqbo.getKeihouSistCd());
        }
        // 進捗状況区分ＣＤ（起動）を設定
        if (reqbo.getSincyokuSCd() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_SINCYOKU_S_CD").setValue(reqbo.getSincyokuSCd());
        }
        // 開始・完了フラグ（起動）を設定
        if (reqbo.getStEdSFlg() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_ST_ED_S_FLG").setValue(reqbo.getStEdSFlg());
        }
        // 進捗状況区分ＣＤ（解除）を設定
        if (reqbo.getSincyokuECd() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_SINCYOKU_E_CD").setValue(reqbo.getSincyokuECd());
        }
        // 開始・完了フラグ（解除）を設定
        if (reqbo.getStEdEFlg() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_ST_ED_E_FLG").setValue(reqbo.getStEdEFlg());
        }
        // タイマ起動日時を設定
        if (reqbo.getKanniKidoMdt() != null) {
            updClause.timestampColumn("A_KANNI_KIDO_MDT").setValue(new Timestamp(reqbo.getKanniKidoMdt().getTime()));
        }
        // 通知時間を設定
        if (reqbo.getTuchiMtm() != null) {
            updClause.timestampColumn("A_TUCHI_MTM").setValue(new Timestamp(reqbo.getTuchiMtm().getTime()));
        }
        // 通知間隔を設定
        if (reqbo.getTuchiIntval() != null) {
            updClause.stringColumn("A_TUCHI_INTVAL").setValue(reqbo.getTuchiIntval());
        } else {
            updClause.stringColumn("A_TUCHI_INTVAL").setNull();
        }
        // 繰り返し有効フラグを設定
        if (reqbo.getOrikaeFlg() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_ORIKAE_FLG").setValue(reqbo.getOrikaeFlg());
        }
        // 通知端末種別ＣＤを設定
        if (reqbo.getTermTuchi() != NullValueConstants.INT_NULL) {
            updClause.intColumn("A_TERM_TUCHI").setValue(reqbo.getTermTuchi());
        }
        // 端末管理ＩＤを設定
        if (reqbo.getTermId() != null) {
            // CWK2-0159SP 修正開始
            // 端末アラームの場合のみ、端末管理ＩＤを設定する
            if (reqbo.getAlmSbt() == AlmSbtCdConstants.CD_ALM) {
                updClause.stringColumn("A_TERM_ID").setValue(reqbo.getTermId());
            }
            // CWK2-0159SP 修正終了
        }
        // 通知内容を設定
        if (reqbo.getTuchiNm() != null) {
            updClause.stringColumn("A_TUCHI_NM").setValue(reqbo.getTuchiNm());
        }
        // タスクＩＤを設定
        if (reqbo.getTaskId() != null) {
            updClause.stringColumn("A_TASK_ID").setValue(reqbo.getTaskId());
        }
        // サーバ管理ＩＤを設定
        if (reqbo.getServermId() != NullValueConstants.LONG_NULL) {
            updClause.longColumn("A_SERVERM_ID").setValue(reqbo.getServermId());
        }
        // レコード更新者を設定
        if (reqbo.getUserId() != null) {
            updClause.stringColumn("A_REC_UPDATE_ID").setValue(reqbo.getUserId());
        }
        // レコード更新日時を設定
        updClause.timestampColumn("A_REC_TIMESTAMP").setValue(new Timestamp((new Date()).getTime()));

        whereClause.longColumn("A_ALMS_ID").equal(reqbo.getAlmsId());
        count = SimpleSQLExecuter.update(conn, "E_ALM", updClause, whereClause, hintClauseUpd, false);

        // レスポンスBO設定
        res.setResultCount(count);
        res.setAlmsId(reqbo.getAlmsId());

        return res;
    }

    /**
     * <p>[概 要] 対応基本ID の存在チェックを行うメソッドです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param bo ビジネスオブジェクト
     * @return 存在チェック結果
     * @throws SQLException データベースアクセスエラーの場合
     */
    public boolean checkTaiouId(DBConnection conn, SComAlarmSetReqBO bo)
            throws SQLException {

        SupportBasicJudgeDAO dao = new SupportBasicJudgeDAO();
        SupportBasicJudgeBO judgeBo = new SupportBasicJudgeBO();

        // リクエストに設定されている対応基本ＩＤをチェック用ＢＯに設定
        judgeBo.setTaiouId(bo.getTaiouId());
        judgeBo.setUserId(bo.getUserId());

        ArrayList lst = new ArrayList();
        lst = (ArrayList)dao.select(conn, judgeBo);
        return lst.size() != 0 ? true : false;
    }

//    /**
//     * <p>[概 要] システムアラーム変更のタイマ通知を行うメソッドです。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param conn DBConnection オブジェクト
//     * @param resBO レスポンスメッセージ
//     * @param reqBO リクエストメッセージ
//     * @throws SQLException データベースアクセスエラーの場合
//     * @throws BusinessComponentException コンポーネント実行例外
//     * @throws EscapeBusinessComponentException コンポーネント実行例外
//     */
//    private void alarmTimerNotice(DBConnection conn, SComAlarmSetResBO resBO, SComAlarmSetReqBO reqBO)
//            throws SQLException, BusinessComponentException, EscapeBusinessComponentException {
//
//        try {
//            // サーバ管理ＩＤを取得します。
//            long serverMId = getServerMId(conn, resBO.getAlmsId());
//            String ipAddress = null;
//            if (serverMId != NullValueConstants.LONG_NULL) {
//                // サーバ管理IDが存在している場合
//                // 該当サーバ情報を取得します。
//                Map serverInfo = getServerInfo(conn, serverMId);
//                if (serverInfo != null) {
//                    // 該当サーバの状態フラグを取得します。
//                    int serverStatus = Integer.parseInt((String) serverInfo.get("A_SVR_JOTAI_FLG"));
//                    if (serverStatus == SvrJotaiFlgConstants.NORMAL) {
//                        // 該当サーバのIPアドレスを取得します。
//                        ipAddress = (String) serverInfo.get("A_IP_ADDRESS");
//                    } else {
//                        long subId = NullValueConstants.LONG_NULL;
//                        // 該当サーバの代替サーバを取得します。
//                        if (serverInfo.get("A_SUB_ID") != null) {
//                            subId = Long.parseLong((String) serverInfo.get("A_SUB_ID"));
//                            // 代替サーバの情報を取得します。
//                            Map subInfo = getServerInfo(conn, subId);
//                            if (subInfo != null && subInfo.get("A_SVR_JOTAI_FLG") != null) {
//                                serverStatus = Integer.parseInt((String) subInfo.get("A_SVR_JOTAI_FLG"));
//                                if (serverStatus == SvrJotaiFlgConstants.NORMAL) {
//                                    // 該当サーバのIPアドレスを取得します。
//                                    ipAddress = (String) subInfo.get("A_IP_ADDRESS");
//                                }
//                            }
//                        }
//                    }
//                }
//            } else {
//                // サーバ管理IDが取得できない場合、ファイルからIPアドレスを取得します。
//                // XMLファイルを取得
//                String xmlFilePath = "SysAlarmDefSrv.xml";
//                String raspberryHome = System.getProperty("raspberry.home");
//                String configPath = raspberryHome + File.separator + SERVER_PATH
//                        + File.separator + CONFIG_PATH;
//                String initFinConfigPath = configPath + File.separator + xmlFilePath;
//                try {
//                    ConfigInformation config = ConfigManager.loadConfig(initFinConfigPath);
//
//                    // 要素数を取得
//                    ipAddress = config.getParameter(KEY_IP_ADDRESS);
//                } catch (ComwareConfigAccessException e) {
//                    resBO.setDialogMessageId(NO_CONN_ERR_MESSAGE);
//                    resBO.setProcessResult(ProcessResultConstants.ERROR);
//                    throw new EscapeBusinessComponentException();
//                }
//            }
//
//            // メッセージを送信します。
//            if (ipAddress != null && ipAddress.length() > 0) {
//                SystemAlaramChg bo = new SystemAlaramChg();
//                bo = (SystemAlaramChg) createPublishingEisMessage(bo);
//                // アラーム設定ID
//                if (resBO.getAlmsId() != NullValueConstants.LONG_NULL) {
//                    bo.setAlmsId(String.valueOf(resBO.getAlmsId()));
//                } else {
//                    bo.setAlmsId(null);
//                }
//                // 対応基本ID
//                if (reqBO.getTaiouId() != NullValueConstants.LONG_NULL) {
//                    bo.setAlmsId(String.valueOf(reqBO.getTaiouId()));
//                } else {
//                    bo.setAlmsId(null);
//                }
//                // 通知間隔
//                bo.setTuchiIntval(reqBO.getTuchiIntval());
//
//                // 通知時間
//                bo.setTuchiMtm(new java.sql.Date(reqBO.getTuchiMtm().getTime()));
//
//                // タイマ管理ID(タスクＩＤ)
//                bo.setTaskId(reqBO.getTaskId());
//                try {
//                    sendSpecificPublishing(ipAddress, bo);
//                } catch (EscapeBusinessComponentException e) {
//                    resBO.setDialogMessageId(NO_CONN_ERR_MESSAGE);
//                    resBO.setProcessResult(ProcessResultConstants.ERROR);
//                    throw new EscapeBusinessComponentException();
//                }
//            } else {
//                resBO.setDialogMessageId(NO_CONN_ERR_MESSAGE);
//                resBO.setProcessResult(ProcessResultConstants.ERROR);
//                throw new EscapeBusinessComponentException();
//            }
//        } catch (EscapeBusinessComponentException e) {
//            throw e;
//        } catch (SQLException e) {
//            throw new BusinessComponentException(e.getMessage(), e);
//        } catch (Exception e) {
//            throw new EscapeBusinessComponentException();
//        }
//    }

//    /**
//     * サーバ管理ＩＤを返却用メッセージにセットします。
//     * @param conn コネクションオブジェクト
//     * @param alarmsId アラーム設定ＩＤ
//     * @return サーバ管理ＩＤ
//     * @throws SQLException DB操作失敗時
//     */
//    private long getServerMId(DBConnection conn, long alarmsId) throws SQLException {
//
//        long rtn = NullValueConstants.LONG_NULL;
//        // シンプルSQLのインスタンスです。
//        SelectClause selClause = new SelectClause();
//
//        // シンプルSQLのインスタンスです。
//        WhereClause where = new WhereClause();
//
//        // シンプルSQLのインスタンスです。
//        OrderByClause ordClause = new OrderByClause();
//
//        // シンプルSQLのインスタンスです。
//        HintClause hintClauseSel = new HintClause();
//        hintClauseSel.setComment(HINT);
//
//        // SELECT項目です。
//        selClause.setDistinct(true);
//        selClause.column("A_SERVERM_ID");
//        where.longColumn("A_ALMS_ID").equal(alarmsId);
//        ordClause.column("A_SERVERM_ID");
//        List result = (List)SimpleSQLExecuter.select(conn, "E_ALM", selClause, where, ordClause, hintClauseSel);
//        if (result != null && result.size() > 0) {
//            Map wkMap = (Map) result.get(0);
//            if (wkMap.get("A_SERVERM_ID") != null) {
//                rtn = Long.parseLong((String) wkMap.get("A_SERVERM_ID"));
//            }
//        }
//        return rtn;
//    }
//
//    /**
//     * サーバ管理情報を返却用メッセージにセットします。
//     * @param conn コネクションオブジェクト
//     * @param serverMId サーバ管理ＩＤ
//     * @return 管理サーバ情報
//     * @throws SQLException DB操作失敗時
//     */
//    private Map getServerInfo(DBConnection conn, long serverMId) throws SQLException {
//
//        Map rtn = null;
//        // シンプルSQLのインスタンスです。
//        SelectClause selClause = new SelectClause();
//
//        // シンプルSQLのインスタンスです。
//        WhereClause where = new WhereClause();
//
//        // シンプルSQLのインスタンスです。
//        HintClause hintClauseSel = new HintClause();
//        hintClauseSel.setComment(HINT);
//
//        // シンプルSQLのインスタンスです。
//        OrderByClause ordClause = new OrderByClause();
//
//        // SELECT項目です。
//        selClause.setDistinct(true);
//        selClause.column("A_SERVERM_ID");
//        selClause.column("A_IP_ADDRESS");
//        selClause.column("A_SUB_ID");
//        selClause.column("A_SVR_JOTAI_FLG");
//        ordClause.column("A_IP_ADDRESS");
//        where.longColumn("A_SERVERM_ID").equal(serverMId);
//
//        List result = (List)SimpleSQLExecuter.select(conn, "E_SERVER", selClause, where, ordClause, hintClauseSel);
//        if (result != null && result.size() > 0) {
//            rtn = (Map) result.get(0);
//        }
//        return rtn;
//    }
//
//    /**
//     * <p>[概 要] 指定されたIPアドレスの配信サーバにメッセージを送信します。</p>
//     * <p>[詳 細] 特にありません。</p>
//     * <p>[備 考] 特にありません。</p>
//     * @param ipAdress  IPアドレス
//     * @param message   送信メッセージ
//     * @throws BusinessComponentException コンポーネントの実行に失敗した場合
//     * @throws EscapeBusinessComponentException コンポーネントの実行に失敗した場合
//     */
//    private final void sendSpecificPublishing(String ipAdress, IEisMessage message)
//            throws BusinessComponentException, EscapeBusinessComponentException  {
//
//        CommonEisManager eisManager = CommonEisManager.getInstance();
//        ISimpleEisConnection simpleConn = null;
//        message.refreshMessageLength();
//
//        try {
//            simpleConn = eisManager.getOutboundConnection(ipAdress);
//            simpleConn.send(message);
//        } catch (ComwareEisConnectionException connEx) {
//            String myAdress = AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS);
//            writeFatalErrorLog(
//                    null, "LZ00102", new String[] {"配信サーバ" + myAdress + "～配信サーバ" + ipAdress}, connEx);
//            throw new EscapeBusinessComponentException();
//        } finally {
//            if (simpleConn != null) {
//                simpleConn.disconnect();
//            }
//        }
//    }
//
//    /**
//     * <p>[概 要] EIS通信電文に共通ヘッダ情報を設定します。</p>
//     * <p>[詳 細] クライアントID、東西OPC識別フラグ、IPアドレス、総電文長を設定します。</p>
//     * <p>[備 考] 電文ID、送信元機能ID、送信元機能名は各サブクラスで設定しておいてください。</p>
//     * @param message EIS通信用メッセージ
//     * @return 共通ヘッダ情報を設定したEIS通信用メッセージ
//     */
//    private final IEisMessage createPublishingEisMessage(IEisMessage message) {
//
//        SystemAlaramChg eis = (SystemAlaramChg)message;
//        DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
//        int opcSbtCd = dscProxy.getPrimaryOpcSbtCd();
//
//        eis.setEisClientId(new EisClientId(ReceiptClientId.PUBLISHING));
//        eis.setOpcSbtCd(new OpcSbtCd(opcSbtCd));
//        eis.setSenderIpAddress(new SenderIpAddress(AdhocConfigMap.get(AdhocConfigMapKeys.HOST_ADDRESS)));
//        return eis;
//    }

    /**
     * <p>[概 要] システム異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザ ID
     * @param messageId メッセージ ID
     * @param messageValues メッセージのプレースホルダに設定する文字列
     * @param t システム異常ログの出力原因となった例外
     */
    protected final void writeFatalErrorLog(

        String userId,
        String messageId,
        String[] messageValues,
        Throwable t) {

        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
        logHelper.setExecutorName(getFunctionName());
        logHelper.setUserId(userId);
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(messageValues);
        logHelper.setException(t);
        logHelper.writeLog();
    }
}

/*
 * $Log: SComAlarmSetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
