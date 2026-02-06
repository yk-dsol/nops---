package jp.co.ntt_f.ops.operation.bizcomponent.remotectrl.remotectrlsetup.generalequipremotectrloutsdconnect;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.InsertClause;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.UpdateClause;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
//CWK2-0130FC2 削除開始
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
//CWK2-0130FC2 削除終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
//CWK2-0130FC2 追加開始
import jp.co.ntt_f.ops.base.util.log.WarningLogHelper;
//CWK2-0130FC2 追加終了
import jp.co.ntt_f.ops.common.constants.ContlKbnCdConstants;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.JmsConnectionFactoryConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.message.cs.remotectrl.remotectrlsetup.generalequipremotectrl.GeneralEquipRemoteCtrlDialogMsgSetter;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.EquipStatManageDistrbBC;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.RemoteCtrlSetupStatGetReqBO;
import jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage.RemoteCtrlSetupStatGetReplyBO;
import jp.co.ntt_f.ops.operation.common.bizcomponent.util.SendJmsQueueBO;
import jp.co.ntt_f.ops.operation.mdb.remotectrl.remotectrl.remotectrl.GeneralEquipRemoteCtrlReqBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 一般設備遠隔制御要求受付処理コンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/09/12 CWK2-0130FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 伊藤 正顕 初版
 * @author 2006/09/12 内海 淳 CWK2-0130FC2 対応
 */
public class GeneralEquipRemoteCtrlReqAcceptBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: GeneralEquipRemoteCtrlReqAcceptBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "一般設備遠隔制御要求受付処理";

    /**
     * 実行機能IDです。
     */
    private static final String FUNCTION_ID = "D0105";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment("GeneralEquipRemoteCtrlReqAcceptBC");

    /**
     * ヒント句 (UPDATE) です。
     */
    private static final String HINT_UPD = DBUtil.createUpdHintComment("GeneralEquipRemoteCtrlReqAcceptBC");

    /**
     * ヒント句 (INSERT) です。
     */
    private static final String HINT_INS = DBUtil.createInsHintComment("GeneralEquipRemoteCtrlReqAcceptBC");

    /**
     * ログエラーメッセージＩＤ（該当データ無し）です。
     */
    private static final String NODATA_ERROR = "LZ00108";

    /**
     * エンコーディング名です。
     */
    private static final String ENCODING = "MS932";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil.getMessageHandlingHelper(GeneralEquipRemoteCtrlReqAcceptBC.class);


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public GeneralEquipRemoteCtrlReqAcceptBC(BusinessComponentContext context) {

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

        // ログ出力
        if (MHH.isDebug()) {
            MHH.debug("***** " + FUNCTION_NAME + "(START) *****");
        }

        try {
            // コネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 一般設備遠隔制御要求受付要求電文の取得
            GeneralEquipRemoteCtrlReqAcceptReqBO generalEquipRemoteCtrlReqAcceptReqBO =
                (GeneralEquipRemoteCtrlReqAcceptReqBO) context.get(GeneralEquipRemoteCtrlReqAcceptReqBO.PARAM_KEY);
            String userId = generalEquipRemoteCtrlReqAcceptReqBO.getUserId(); // ユーザＩＤ
            long youkyukId = generalEquipRemoteCtrlReqAcceptReqBO.getYoukyukId(); // 要求管理ＩＤ
            String sotiId = generalEquipRemoteCtrlReqAcceptReqBO.getSotiId(); // 監視装置ＩＤ
            String gamenId = generalEquipRemoteCtrlReqAcceptReqBO.getGamenId(); // 画面ＩＤ
            int ctrlKbn = generalEquipRemoteCtrlReqAcceptReqBO.getContlKbn(); // 制御区分
            int seigyoRelayNo = generalEquipRemoteCtrlReqAcceptReqBO.getSeigyoRelayNo(); // 制御・リレー番号
            int compulActFlg = generalEquipRemoteCtrlReqAcceptReqBO.getCompulActFlg(); // 強制フラグ
            int divSbtFlg = generalEquipRemoteCtrlReqAcceptReqBO.getDivSbtFlg(); // デバイス識別フラグ
            int hWebFlg = generalEquipRemoteCtrlReqAcceptReqBO.getHWebFlg(); // 保守Web識別フラグ

            // 遠隔制御設定ＩＤの検索（Simple）
            Iterator it = this.searchEnkseId(conn, youkyukId);
            HashMap data = null;
            long enkseId = NullValueConstants.LONG_NULL; // 遠隔制御設定ＩＤ
            if (it.hasNext()) {
                data = (HashMap) it.next();
                enkseId = ((BigDecimal) data.get("A_ENKSE_ID")).longValue();
            } else {
                // ０件の場合

                // ログ出力
                writeErrorLog(userId, new String[] {
                                "E_REQUEST a",
                                "a.A_YOUKYUK_ID = " + youkyukId + ",a.A_YOUKYU_SBT = "
                                                + YoukyuSbtConstants.REMOTE_CONTROL});
                // ログ出力
                if (MHH.isDebug()) {
                    MHH.debug("***** " + FUNCTION_NAME + "(ERROR) *****");
                }
                throw new EscapeBusinessComponentException();
            }

            // 制御項目取得の検索条件格納オブジェクトを生成
            CtrlItemSrchBO ctrlItemSrchBO = new CtrlItemSrchBO();
            ctrlItemSrchBO.setYoukyukId(youkyukId);
            ctrlItemSrchBO.setSeigyoRelayNo(seigyoRelayNo);

            String seigyoKomokuNm = null; // 制御項目名称
            if (ctrlKbn == ContlKbnCdConstants.SERIAL) {
                // シリアル一般の場合

                // シリアル制御項目名称の取得
                SerialCtrlItemNameGetDAO serialCtrlItemNameGetDAO = new SerialCtrlItemNameGetDAO(
                                userId);
                List list = (List) serialCtrlItemNameGetDAO.select(conn, ctrlItemSrchBO);

                if (list.size() > 0) {
                    // 制御項目名称
                    seigyoKomokuNm = (String) list.get(0);

                } else {
                    // ０件の場合

                    // ログ出力
                    writeErrorLog(userId, new String[] {
                                    "E_REQUEST a, E_SERIAL b, E_SEIGYOKOMOKU c",
                                    "a.A_YOUKYUK_ID = " + youkyukId
                                                    + ", a.A_YOUKYU_SBT = "
                                                    + YoukyuSbtConstants.REMOTE_CONTROL
                                                    + ", b.A_GENYOU_FLG = "
                                                    + GenyouFlgConstants.FLAG_ON
                                                    + ", c.A_SEIGYO_NO = "
                                                    + seigyoRelayNo});
                    // ダイアログ出力
                    GeneralEquipRemoteCtrlDialogMsgSetter.setDialogMessage(
                            context,
                            GeneralEquipRemoteCtrlDialogMsgSetter.ITEM_GET_ERROR,
                            ProcessResultConstants.ERROR);
                    throw new EscapeBusinessComponentException();
                }
            } else if (ctrlKbn == ContlKbnCdConstants.RELAY) {
                // リレー一般の場合

                // リレー制御名称の取得
                RelayCtrlNameGetDAO relayCtrlNameGetDAO = new RelayCtrlNameGetDAO(userId);
                List list = (List) relayCtrlNameGetDAO.select(conn, ctrlItemSrchBO);

                if (list.size() > 0) {
                    // 制御項目名称
                    seigyoKomokuNm = (String) list.get(0);

                } else {
                    // ０件の場合{

                    // ログ出力
                    writeErrorLog(userId, new String[] {
                                    "E_REQUEST a, E_RELAY b",
                                    "a.A_YOUKYUK_ID = " + youkyukId
                                                    + ", a.A_YOUKYU_SBT = "
                                                    + YoukyuSbtConstants.REMOTE_CONTROL
                                                    + ", b.A_RELAY_NO＝" + seigyoRelayNo});
                    // ダイアログ出力
                    GeneralEquipRemoteCtrlDialogMsgSetter.setDialogMessage(
                            context,
                            GeneralEquipRemoteCtrlDialogMsgSetter.ITEM_GET_ERROR,
                            ProcessResultConstants.ERROR);
                    throw new EscapeBusinessComponentException();
                }
            }

            // 遠隔制御設定の更新（Simple）
            int count = this.updateRemcontl(conn, enkseId, ctrlKbn, seigyoRelayNo,
                            seigyoKomokuNm, divSbtFlg);
            if (count == 0) {
                // ０件の場合

                // ログ出力
                writeErrorLog(userId, new String[] {"E_REMCONTL a",
                                "a.A_ENKSE_ID = " + enkseId});
                // ログ出力
                if (MHH.isDebug()) {
                    MHH.debug("***** " + FUNCTION_NAME + "(ERROR) *****");
                }
                throw new EscapeBusinessComponentException();
            }

            // 遠隔制御設定状態取得要求電文の生成
            RemoteCtrlSetupStatGetReqBO remoteCtrlSetupStatGetReqBO =
                new RemoteCtrlSetupStatGetReqBO(generalEquipRemoteCtrlReqAcceptReqBO);
            remoteCtrlSetupStatGetReqBO.setYoukyuSbt(YoukyuSbtConstants.REMOTE_CONTROL); // 要求種別
            remoteCtrlSetupStatGetReqBO.setProcSbt(RemoteCtrlSetupStatGetReqBO.PROCSBT_STATGET); // 処理種別
            remoteCtrlSetupStatGetReqBO.setGamenId(gamenId); // 画面ＩＤ
            remoteCtrlSetupStatGetReqBO.setSotiId(sotiId); // 監視装置ＩＤ
            remoteCtrlSetupStatGetReqBO.setSenderFunctionId(FUNCTION_ID); // 送信元機能ＩＤ
            remoteCtrlSetupStatGetReqBO.setSenderFunctionName(FUNCTION_NAME); // 送信元機能名
            context.put(RemoteCtrlSetupStatGetReqBO.PARAM_KEY,
                            remoteCtrlSetupStatGetReqBO);

            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** 遠隔制御設定状態取得要求電文 ***** [" + remoteCtrlSetupStatGetReqBO.toString() + "]");
            }

            // 設備状態管理機能 設備状態管理振分処理へ
            EquipStatManageDistrbBC equipStatManageDistrbBC = new EquipStatManageDistrbBC(
                            context);
            equipStatManageDistrbBC.action();

            // 遠隔制御設定状態取得結果電文の取得
            RemoteCtrlSetupStatGetReplyBO remoteCtrlSetupStatGetReplyBO =
                (RemoteCtrlSetupStatGetReplyBO) context.get(RemoteCtrlSetupStatGetReplyBO.PARAM_KEY);

            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** 遠隔制御設定状態取得応答電文 ***** [" + remoteCtrlSetupStatGetReplyBO.toString() + "]");
            }

            int procResult = remoteCtrlSetupStatGetReplyBO.getProcResult(); // 処理結果
            boolean reqExecFlg = false; // 一般設備遠隔制御要求実行フラグ
            if (procResult == RemoteCtrlSetupStatGetReplyBO.PROCRESULT_NORMAL) {
                // 処理結果が正常の場合

                reqExecFlg = true;

            } else {
                // 処理結果が正常以外の場合

                if (compulActFlg == GeneralEquipRemoteCtrlReqAcceptReqBO.COMPULACTFLAG_COMPUL) {
                    // 強制実行の場合

                    reqExecFlg = true;
                }
            }

            if (reqExecFlg) {

                // 一般設備遠隔制御要求受付応答電文の生成
                GeneralEquipRemoteCtrlReqAcceptReplyBO generalEquipRemoteCtrlReqAcceptReplyBO =
                    new GeneralEquipRemoteCtrlReqAcceptReplyBO(generalEquipRemoteCtrlReqAcceptReqBO);
                generalEquipRemoteCtrlReqAcceptReplyBO.setStatus(
                                GeneralEquipRemoteCtrlReqAcceptReplyBO.STATUS_NORMAL); // 正常終了
                generalEquipRemoteCtrlReqAcceptReplyBO.setEnkseId(enkseId); // 遠隔制御設定ＩＤ
                generalEquipRemoteCtrlReqAcceptReplyBO.setSenderFunctionId(FUNCTION_ID); // 送信元機能ＩＤ
                generalEquipRemoteCtrlReqAcceptReplyBO.setSenderFunctionName(FUNCTION_NAME); // 送信元機能名
                context.put(GeneralEquipRemoteCtrlReqAcceptReplyBO.PARAM_KEY,
                                generalEquipRemoteCtrlReqAcceptReplyBO);

                // 一般設備遠隔制御結果の登録
                this.insertIpanRemcontlK(conn, enkseId);

                // 一般設備遠隔制御実行要求電文の生成
                GeneralEquipRemoteCtrlReqBO generalEquipRemoteCtrlReqBO = new GeneralEquipRemoteCtrlReqBO(
                                generalEquipRemoteCtrlReqAcceptReqBO);
                generalEquipRemoteCtrlReqBO.setSotiId(sotiId); // 監視装置ＩＤ
                generalEquipRemoteCtrlReqBO.setContlKbn(ctrlKbn); // 制御区分
                generalEquipRemoteCtrlReqBO.setYoukyukId(youkyukId); // 要求管理ＩＤ
                generalEquipRemoteCtrlReqBO.setEnkseId(enkseId); // 遠隔制御設定ＩＤ
                generalEquipRemoteCtrlReqBO.setSeigyoRelayNo(seigyoRelayNo); // 制御・リレー番号
                generalEquipRemoteCtrlReqBO.setTextNo(0); // テキスト管理番号
                generalEquipRemoteCtrlReqBO.setHwebFlg(hWebFlg); // 保守Web識別フラグ
                generalEquipRemoteCtrlReqBO.setSenderFunctionId(FUNCTION_ID); // 送信元機能ＩＤ
                generalEquipRemoteCtrlReqBO.setSenderFunctionName(FUNCTION_NAME); // 送信元機能名

                // ログ出力
                if (MHH.isDebug()) {
                    MHH.debug("***** 一般設備遠隔制御実行要求電文 ***** [" + generalEquipRemoteCtrlReqBO.toString() + "]");
                }

                // JMSキューに送信する電文の編集
                SendJmsQueueBO sendBO = new SendJmsQueueBO();
                sendBO.setUserId(generalEquipRemoteCtrlReqBO.getUserId());
                sendBO.setConnectionFactory(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY);
                sendBO.setQueueName(GeneralEquipRemoteCtrlReqBO.QUEUE);
                sendBO.setMessage(generalEquipRemoteCtrlReqBO);

                // JMSキュー送信用電文をコンテキストに設定する。
                context.put(SendJmsQueueBO.PARAM_KEY, sendBO);

            } else {

                // 一般設備遠隔制御要求受付応答電文の生成
                GeneralEquipRemoteCtrlReqAcceptReplyBO generalEquipRemoteCtrlReqAcceptReplyBO =
                    new GeneralEquipRemoteCtrlReqAcceptReplyBO(generalEquipRemoteCtrlReqAcceptReqBO);
                generalEquipRemoteCtrlReqAcceptReplyBO.setStatus(
                                GeneralEquipRemoteCtrlReqAcceptReplyBO.STATUS_COMPULACT); // 異常（強制実行確認）
                generalEquipRemoteCtrlReqAcceptReplyBO.setStatusKbn(procResult); // 状態区分
                generalEquipRemoteCtrlReqAcceptReplyBO.setSenderFunctionId(FUNCTION_ID); // 送信元機能ＩＤ
                generalEquipRemoteCtrlReqAcceptReplyBO.setSenderFunctionName(FUNCTION_NAME); // 送信元機能名
                context.put(GeneralEquipRemoteCtrlReqAcceptReplyBO.PARAM_KEY,
                                generalEquipRemoteCtrlReqAcceptReplyBO);

            }
            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** " + FUNCTION_NAME + "(END) *****");
            }
        } catch (SQLException e) {
            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** " + FUNCTION_NAME + "(ERROR) *****");
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (UnsupportedEncodingException e) {
            // ログ出力
            if (MHH.isDebug()) {
                MHH.debug("***** " + FUNCTION_NAME + "(ERROR) *****");
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }


    /**
     * <p>[概 要] 遠隔制御設定ＩＤの検索を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param youkyukId 要求管理ＩＤ
     * @return 検索結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private Iterator searchEnkseId(DBConnection conn, long youkyukId) throws SQLException {

        // 各Clauseの生成
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hintClauseSel = new HintClause();
        // ヒント句設定
        hintClauseSel.setComment(HINT_SEL);
        // 項目
        selClause.column("A_ENKSE_ID");
        // 検索条件
        where.longColumn("A_YOUKYUK_ID").equal(youkyukId);
        where.intColumn("A_YOUKYU_SBT").equal(YoukyuSbtConstants.REMOTE_CONTROL);
        // 処理実行
        Iterator it = SimpleSQLExecuter.select(conn, "E_REQUEST", selClause, where,
                        hintClauseSel).iterator();

        return it;
    }


    /**
     * <p>[概 要] 遠隔制御設定の更新を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param enkseId 遠隔制御設定ＩＤ
     * @param ctrlKbn 制御区分
     * @param seigyoRelayNo 制御・リレー番号
     * @param seigyoKomokuNm 制御項目名称
     * @param divSbtFlg デバイス識別フラグ
     * @return 更新レコード数
     * @throws SQLException データベースアクセスエラーが発生した場合
     * @throws UnsupportedEncodingException エンコードエラーが発生した場合
     */
    private int updateRemcontl(DBConnection conn, long enkseId, int ctrlKbn,
                    int seigyoRelayNo, String seigyoKomokuNm, int divSbtFlg)
                    throws SQLException, UnsupportedEncodingException {

        // 各Clauseの生成
        UpdateClause updClause = new UpdateClause();
        WhereClause where = new WhereClause();
        HintClause hintClauseUpd = new HintClause();

        // ヒント句の設定
        hintClauseUpd.setComment(HINT_UPD);

        // 更新値
        updClause.intColumn("A_CONTL_KBN").setValue(ctrlKbn);
        updClause.intColumn("A_SEIGYO_RELAY_NO").setValue(seigyoRelayNo);
        updClause.stringColumn("A_SEIGYOKOMOKU").setValue(getByteSubString(seigyoKomokuNm, 22));
        updClause.timestampColumn("A_JIKKOU_DT").setSysdate();
        updClause.intColumn("A_DIV_SBT_FLG").setValue(divSbtFlg);
        updClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        updClause.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);
        // 更新条件
        where.longColumn("A_ENKSE_ID").equal(enkseId);
        // 処理実行
        int count = SimpleSQLExecuter.update(conn, "E_REMCONTL", updClause, where,
                        hintClauseUpd, true);

        return count;
    }


    /**
     * <p>[概 要] バイト長指定による文字列切捨てを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 対象文字列のバイト長が指定よりも短い場合はそのまま返します。</p>
     * @param targetString 対象文字列
     * @param length 文字列長(バイト)
     * @return 切捨て後文字列
     * @throws UnsupportedEncodingException エンコードエラーが発生した場合
     */
    private String getByteSubString(String targetString, int length)
            throws UnsupportedEncodingException {

        String retString = "";
        int byteLen = NullValueConstants.INT_NULL;

        for (int i = targetString.length(); i >= 0; i--) {
            retString = targetString.substring(0, i);
            byteLen = retString.getBytes(ENCODING).length;
            if (byteLen <= length) {
                return retString;
            }
        }

        return "";
    }


    /**
     * <p>[概 要] 一般設備遠隔制御結果の登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param enkseId 遠隔制御設定ＩＤ
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void insertIpanRemcontlK(DBConnection conn, long enkseId) throws SQLException {

        // 各Clauseの生成
        InsertClause insClause = new InsertClause();
        HintClause hintClauseUpd = new HintClause();

        // ヒント句の設定
        hintClauseUpd.setComment(HINT_INS);

        // 登録値
        // 一般設備遠隔制御結果をシーケンスより取得
        long ipanRemcontlId = OracleSequenceGenerator.nextLongValue(conn,
                        "A_IPAN_REMCONTL_ID_SEQ"); // 要求 ID をシーケンスから取得
        insClause.longColumn("A_IPAN_REMCONTL_ID").setValue(ipanRemcontlId);
        insClause.longColumn("A_ENKSE_ID").setValue(enkseId);
        insClause.timestampColumn("A_TIME").setSysdate();
        insClause.stringColumn("A_ERROR_CD").setValue(ErrorCdConstants.ERROR_CD_UNSET);
        insClause.timestampColumn("A_REC_TIMESTAMP").setSysdate();
        insClause.stringColumn("A_REC_UPDATE_ID").setValue(FUNCTION_ID);

        // 処理実行
        SimpleSQLExecuter.insert(conn, "E_IPAN_REMCONTL_K", insClause, hintClauseUpd);
    }


    /**
     * <p>[概 要] 警告ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param userId ユーザＩＤ
     * @param msgValues 埋め込む文字
     */
    private void writeErrorLog(String userId, String[] msgValues) {

        //CWK2-0130FC2 修正開始
        //ErrorLogHelper logHelper = new ErrorLogHelper();
        WarningLogHelper logHelper = new WarningLogHelper();
        //CWK2-0130FC2 修正終了
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(userId);
        logHelper.setMessageId(NODATA_ERROR);
        logHelper.setMessageValues(msgValues);
        logHelper.writeLog();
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
 * $Log: GeneralEquipRemoteCtrlReqAcceptBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
