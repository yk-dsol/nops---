package jp.co.ntt_f.ops.mediation.bizcomponent.datareflect.messagecontrol.initinfogetrequest;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.MureTushinCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.PathFlgConstants;
import jp.co.ntt_f.ops.common.constants.ReTushinCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.mediation.bizcomponent.base.AbstractMediationBusinessComponent;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.message.eis.mure.UnitInitInfoReqBO;
import jp.co.ntt_f.ops.message.eis.node.InitInfoGetReqRequestBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 初期情報取得要求処理です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2007/01/19 CWK2-0045S後 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 瓦葺 圭介
 * @author 2007/01/19 中村 哲也 CWK2-0045S後 対応(解析ログ出力)
 */
public class InitInfoGetRequestBC extends AbstractMediationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitInfoGetRequestBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(InitInfoGetRequestBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初期情報取得要求処理";

    /**
     * 各処理の開始時に出力するログのメッセージIDです。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 各処理の終了時に出力するログのメッセージIDです。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "InitInfoGetRequestBC";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public InitInfoGetRequestBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 初期情報取得要求を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 初期情報要求依頼電文です。
        InitInfoGetReqRequestBO request = (InitInfoGetReqRequestBO)context.get(
                InitInfoGetReqRequestBO.MESSAGE_ID.getValue());

        try {
            // センタ接続装置・通信サーバ管理排他制御処理です。
            AbstractSelectDAO lockDAO = new CentTusinLockDAO();
            ArrayList lst = new ArrayList();
            lst = (ArrayList)lockDAO.select(conn, request);
            if (lst.isEmpty()) {
                if (MHH.isDebug()) {
                    MHH.debug("■■■■該当レコードが存在しない為、処理を終了します。");
                }
                return;
            } else if (!new Integer(PathFlgConstants.CONNECT).equals(lst.get(0))) {
                if (MHH.isDebug()) {
                    MHH.debug("■■■■MURE切断中の為、処理を終了します。");
                }
                return;
            }

            String xferId = request.getXferId().getValue();

            // 情報転送装置状態管理を検索します。
            int mureTushinCd = selectXferPos(conn, xferId);

            // 規制中
            if (mureTushinCd == MureTushinCdConstants.REGULATION) {
                // 情報転送装置状態管理を更新します。
                int count = updateXferPos(
                        conn, xferId, NullValueConstants.INT_NULL);
                if (MHH.isDebug()) {
                    MHH.debug("■■■■■規制中");
                    MHH.debug("■■■■■情報転送装置状態管理を更新 : (" + count + "件)");
                }
            // 接続済または未接続（RE追加の場合）
            } else if (mureTushinCd == MureTushinCdConstants.CONNECTED
                    || mureTushinCd == MureTushinCdConstants.DISCONNECT) {
                if (MHH.isDebug()) {
                    MHH.debug("■■■■■接続済");
                }
                // ユニット初期情報取得中のＲＥ件数取得処理です。
                AbstractSelectDAO reCountDAO = new UnitInitInfoReGetDAO();
                List reCountList = (List)reCountDAO.select(conn, request);
                Integer reCount = (Integer)reCountList.get(0);
                // REあり
                if (reCount.intValue() > 0) {
                    // 情報転送装置状態管理を更新します。
                    int count = updateXferPos(
                            conn, xferId, MureTushinCdConstants.WAIT_FOR_REQUEST);
                    if (MHH.isDebug()) {
                        MHH.debug("■■■■■RE件数：" + reCount);
                        MHH.debug("■■■■■情報転送装置状態管理を更新 : (" + count + "件)");
                    }
                // REなし
                } else {
                    // 情報転送装置状態管理を更新します。
                    int count = updateXferPos(
                            conn, xferId, MureTushinCdConstants.REQUEST);
                    if (MHH.isDebug()) {
                        MHH.debug("■■■■■RE件数：" + reCount);
                        MHH.debug("■■■■■情報転送装置状態管理を更新 : (" + count + "件)");
                    }
                    // ユニット初期情報要求電文です。
                    UnitInitInfoReqBO unitInitInfoReqBO  = new UnitInitInfoReqBO();
                    if (MHH.isDebug()) {
                        MHH.debug("■■■■■unitInitInfoReqBO >>> " +  unitInitInfoReqBO);
                    }

                    // CWK2-0045S後 追加開始
                    writeXferPosInfo(conn, xferId, PG_NAME, request.getUserId());
                    // CWK2-0045S後 追加終了

                    // ユニット初期情報要求電文を送信します。
                    sendToMureDirectly(request.getIpAddress().getValue(), unitInitInfoReqBO);
                }
            // その他
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("■■■■■処理対象外");
                }
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (ComwareEisConnectionException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } finally {
            if (MHH.isDebug()) {
                MHH.debug(FUNCTION_NAME + " 終了");
            }
        }
    }

    /**
     * <p>[概 要] 情報転送装置状態管理を検索します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param xferId 情報転送装置ID
     * @return ＭＵＲＥ通信状態判定ＣＤ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int selectXferPos(DBConnection conn, String xferId) throws SQLException {
        SelectClause select = new SelectClause();
        select.column("A_MURE_TUSHIN_CD");
        WhereClause where = new WhereClause();
        where.stringColumn("A_XFER_ID").equal(xferId);
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createSelHintComment(PG_NAME));
        List result = (List)SimpleSQLExecuter.select(
                conn, "E_XFER_POS", select, where, hint);
        if (result.size() > 0) {
            Map map = (HashMap)result.get(0);
            Number ret = (Number)map.get("A_MURE_TUSHIN_CD");
            return ret.intValue();
        }
        return NullValueConstants.INT_NULL;
    }

    /**
     * <p>[概 要] 情報転送装置状態管理を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param xferId 情報転送装置ID
     * @param mureTushinCd ＭＵＲＥ通信状態判定ＣＤ
     * @return 更新件数
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int updateXferPos(DBConnection conn, String xferId, int mureTushinCd) throws SQLException {
        UpdateClause update = new UpdateClause();
        if (mureTushinCd != NullValueConstants.INT_NULL) {
            update.intColumn("A_MURE_TUSHIN_CD").setValue(mureTushinCd);
        }
        update.intColumn("A_RE_TUSHIN_CD").setValue(ReTushinCdConstants.WAIT_FOR_REQUEST);
        update.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        update.stringColumn("A_REC_UPDATE_ID").setValue(FunctionConstants.INIT_INFO_GET_REQUEST_ID);
        WhereClause where = new WhereClause();
        where.stringColumn("A_XFER_ID").equal(xferId);
        HintClause hint = new HintClause();
        hint.setComment(DBUtil.createUpdHintComment(PG_NAME));
        return SimpleSQLExecuter.update(
                conn, "E_XFER_POS", update, where, hint, false);

    }

    // CWK2-0045S後 追加開始
    /**
     * <p>[概 要] 情報転送装置状態管理を検索して、結果をログ出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param xferId 情報転送装置ID
     * @param pgname プログラム名
     * @param userId ユーザーID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void writeXferPosInfo(DBConnection conn, String xferId, String pgname, String userId)
        throws SQLException {
        String sXferId = xferId;
        String sMureTusinCd = "-";
        String sReTusinCd = "-";
        String sRecTimeStamp = "-";
        String sRecUpdateId = "-";

        StringBuffer buffer = null;
        jp.co.ntt_f.ops.base.util.db.SelectClause select = null;
        jp.co.ntt_f.ops.base.util.db.WhereClause where = null;
        jp.co.ntt_f.ops.base.util.db.HintClause hint = null;
        try {
            select = new jp.co.ntt_f.ops.base.util.db.SelectClause();
            select.column("A_XFER_ID");
            select.column("A_MURE_TUSHIN_CD");
            select.column("A_RE_TUSHIN_CD");
            select.column("A_REC_TIMESTAMP");
            select.column("A_REC_UPDATE_ID");
            where = new jp.co.ntt_f.ops.base.util.db.WhereClause();
            where.stringColumn("A_XFER_ID").equal(xferId);

            hint = new jp.co.ntt_f.ops.base.util.db.HintClause();
            hint.setComment(DBUtil.createSelHintComment(pgname));
            java.util.Iterator result = jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter.select(
                    conn, "E_XFER_POS", select, where, hint).iterator();

            if (result.hasNext()) {
                Map map = (Map)result.next();
                sMureTusinCd = ((java.math.BigDecimal)map.get("A_MURE_TUSHIN_CD")).toString();
                sReTusinCd = ((java.math.BigDecimal)map.get("A_RE_TUSHIN_CD")).toString();
                sRecTimeStamp = ((java.util.Date)map.get("A_REC_TIMESTAMP")).toString();
                sRecUpdateId = (String)map.get("A_REC_UPDATE_ID");
            }

            buffer = new StringBuffer();
            buffer.append("CWK2-0045S後 解析ログ：");
            buffer.append("情報転送装置ID：");
            buffer.append(sXferId);
            buffer.append(" | ");
            buffer.append("MURE通信状態判定CD: ");
            buffer.append(sMureTusinCd);
            buffer.append(" | ");
            buffer.append("RE通信状態判定CD: ");
            buffer.append(sReTusinCd);
            buffer.append(" | ");
            buffer.append("レコード更新日時: ");
            buffer.append(sRecTimeStamp);
            buffer.append(" | ");
            buffer.append("レコード更新者: ");
            buffer.append(sRecUpdateId);

            writeInfoLog("LA00037", userId, buffer.toString());

        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("■■■解析ログ出力時、DBエラー発生！！■■■");
                MHH.debug("エラー内容 : " + e.toString());
            }

        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("■■■解析ログ出力時、エラー発生！！■■■");
                MHH.debug("エラー内容 : " + e.toString());
            }

        }

    }

    /**
     * <p>[概 要] インフォメーションログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId メッセージID
     * @param userId    ユーザーID
     * @param message   メッセージ内容
     */
    private void writeInfoLog(String messageId, String userId, String message) {
        jp.co.ntt_f.ops.base.util.log.InformationLogHelper infoLogHelper =
            new jp.co.ntt_f.ops.base.util.log.InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(userId);
        infoLogHelper.setMessageId(messageId);
        infoLogHelper.setMessageValues(new Object[] {message});
        infoLogHelper.writeLog();

    }
    // CWK2-0045S後 追加終了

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
 * $Log: InitInfoGetRequestBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */