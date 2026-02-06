package jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.mureimreconnect.mureimreconnect;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.eis.IEisListItem;
import jp.co.ntt_f.ops.base.message.eis.IEisMessage;
import jp.co.ntt_f.ops.base.message.eis.IValidatable;
import jp.co.ntt_f.ops.base.message.eis.items.node.EisMessageId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionId;
import jp.co.ntt_f.ops.base.message.eis.items.node.SenderFunctionName;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.RgltStateConstants;
import jp.co.ntt_f.ops.common.constants.GenyouFlgConstants;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.MureTushinCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ReSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.ReTushinCdConstants;
import jp.co.ntt_f.ops.common.constants.RgltStateProcessDivConstants;
// CWK2-0004 SP 追加行
import jp.co.ntt_f.ops.mediation.base.services.eis.mure.MureInitialLoadingManager;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.AbstractMonitorMediationBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util.RgltStateCheckBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.util.RgltStateCheckBO;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.xferpos.XferPosUpdateDAO;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.common.xferpos.XferPosUpdateInfoBO;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.bizrglt.RgltAlarmEditBC;
import jp.co.ntt_f.ops.mediation.bizcomponent.monitoring.msgctrl.bizrglt.RgltREInfoBO;
import jp.co.ntt_f.ops.mediation.common.constants.FunctionConstants;
import jp.co.ntt_f.ops.mediation.common.constants.MessageIdConstants;
import jp.co.ntt_f.ops.message.eis.common.items.ClockInfo;
import jp.co.ntt_f.ops.message.eis.common.items.REUANo;
import jp.co.ntt_f.ops.message.eis.mure.RgltNoticeBO;
// CWK2-0004 SP 削除行
//import jp.co.ntt_f.ops.message.eis.mure.UnitInitInfoReqBO;
import jp.co.ntt_f.ops.message.eis.node.MsgAlarmInfoBO;
import jp.co.ntt_f.ops.message.eis.node.group.AlarmInfoList;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.nttcom.raspberry.integration.systemconnection.ComwareEisConnectionException;

/**
 * <p>[概 要] 初期情報要求処理クラスです。</p>
 * <p>[詳 細] 業務規制通知電文によって取得できるＲＥの情報がＤＢに登録されている内容と
 *            一致しているかを検証し正しいＲＥについてのみ、ＭＵＲＥ立上げシーケンスに
 *            従い、初期情報要求電文を送信します。</p>
 * <p>[環 境] Java2SDK 1.4.2</p>
 * <p>[履 歴] 2006/05/15 CWK2-0004 SP 対応。
 *            2006/08/07 CWK2-0038 FC2 対応。
 *            2006/10/06 CWK2-0138 MA 対応。
 *            2007/01/19 CWK2-0045S後 対応。</p>
 * <p>Copyright(c) 2005, 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 榎本 只広
 * @author 2006/05/15 伴 宏瑛 CWK2-0004 SP バグ修正
 * @author 2006/08/07 鈴木 加奈 CWK2-0038 FC2 故障対応
 * @author 2006/10/06 野崎 啓史 CWK2-0138 MA 故障対応
 * @author 2007/01/19 中村 哲也 CWK2-0045S後 対応(解析ログ出力)
 */
public final class InitInfoReqBC extends AbstractMonitorMediationBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitInfoReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初期情報要求処理";

    // CWK2-0138MA 追加開始
    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "InitInfoReqBC";
    // CWK2-0138MA 追加終了

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(InitInfoReqBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public InitInfoReqBC(BusinessComponentContext context) {
        super(context);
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

    /**
     * <p>[概 要] 入力チェックを行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 必要に応じて実装して下さい。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 入力チェック実行に失敗した場合
     * @throws EscapeBusinessComponentException 入力チェック実行に失敗した場合
     */
    protected void validate(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {
        // BOの作成
        IValidatable receivedMessage = (IValidatable)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        // 電文の妥当性チェックを行う。
        if (!receivedMessage.isValid()) {
            writeMsgValidLog();
            throw new EscapeBusinessComponentException();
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

        try {
            // BOの作成
            RgltNoticeBO receivedMessage =
                    (RgltNoticeBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // センタ接続装置・通信サーバ管理テーブルをロック
            CenterTusinLockGetDAO centTusinLockDao = new CenterTusinLockGetDAO();
            centTusinLockDao.select(conn, receivedMessage);

            // 電文破棄対象外(処理対象）のリスト
            ArrayList targetList = new ArrayList();

            // 電文に含まれるREUA番号のリスト
            IEisListItem reuaNoList = receivedMessage.getREUANoList();

            // センタ接続装置IDを取得します
            String centDivId = receivedMessage.getCenterDivId().getValue();

            // ユーザIDを取得します
            String userId = receivedMessage.getUserId();

            int rgltCnt = 0; // 「規制中」更新数
            int connCnt = 0; // 「接続済」更新数
            for (int i = 0; i < reuaNoList.size(); i++) {
                // パラメータ作成
                RgltStateCheckBO rgltStatCkBo = new RgltStateCheckBO();
                rgltStatCkBo.setCenterDivId(centDivId);
                rgltStatCkBo.setXferuaNo(((REUANo)reuaNoList.get(i)).getValue());
                rgltStatCkBo.setProcessDiv(RgltStateProcessDivConstants.RE);          // 処理区分：1(ＲＥ単位)

                // MURE通信状態判定CDを取得
                MURETushinCdCheckSelectDAO mureTusinCdCk = new MURETushinCdCheckSelectDAO();
                ArrayList lst = new ArrayList();
                lst = (ArrayList)mureTusinCdCk.select(conn, rgltStatCkBo);

                int mureTushinCd = NullValueConstants.INT_NULL;
                if (lst.size() > 0) {
                    mureTushinCd = ((Integer)lst.get(0)).intValue();
                }
                // 業務規制中チェックを行います。
                context.put(RgltStateCheckBO.RGLTSTATE_MESSAGE_KEY, rgltStatCkBo);
                RgltStateCheckBC rgltCkBC = new RgltStateCheckBC(context);
                rgltCkBC.action();

                // 結果の取得
                RgltStateCheckBO rgltRtsBo =
                    (RgltStateCheckBO)context.get(RgltStateCheckBO.RGLTSTATE_MESSAGE_KEY);

                // 業務規制中以外
                if (rgltRtsBo.getRgltState() != RgltStateConstants.REGULATION) {
                    // 電文破棄対象外とする
                    targetList.add(reuaNoList.get(i));

                // 業務規制中
                // 電文の規制区分が『規制』の場合
                } else if (receivedMessage.getRgltDivision().isControl()) {

                    // 更新パラメータを設定します。
                    XferPosUpdateInfoBO param = new XferPosUpdateInfoBO();
                    param.setMureTushinCd(MureTushinCdConstants.REGULATION);       // MURE通信状態判定CD
                    param.setReTushinCd(ReTushinCdConstants.REGULATION);           // RE通信状態判定CD
                    param.setCenterDivId(centDivId);                               // センタ接続装置ID
                    param.setXferuaNo(((REUANo)reuaNoList.get(i)).getValue());     // 情報転送装置UA
                    param.setFunctionId(FunctionConstants.MURE_CONNECT_ID);        // 機能ID
                    // 情報転送装置状態管理Eを『規制中』に更新
                    rgltCnt += updXferPos(conn, param);

                // 業務規制中
                // 電文の業務規制が『解除』
                // MURE通信状態判定CDが『規制中』または『MURE接続中』の場合
                } else if (mureTushinCd == MureTushinCdConstants.REGULATION
                        || mureTushinCd == MureTushinCdConstants.MURE_CONNECT) {

                    // 更新パラメータを設定します。
                    XferPosUpdateInfoBO updParam = new XferPosUpdateInfoBO();
                    updParam.setMureTushinCd(MureTushinCdConstants.CONNECTED);     // MURE通信状態判定CD
                    updParam.setReTushinCd(ReTushinCdConstants.REGULATION);        // RE通信状態判定CD
                    updParam.setCenterDivId(centDivId);                            // センタ接続装置ID
                    updParam.setXferuaNo(((REUANo)reuaNoList.get(i)).getValue());  // 情報転送装置UA
                    updParam.setFunctionId(FunctionConstants.MURE_CONNECT_ID);     // 機能ID
                    // MURE通信状態判定CDを『接続済』へ更新
                    connCnt += updXferPos(conn, updParam);
                }
            }

            if (MHH.isDebug()) {
                MHH.debug("**チェック結果: 電文破棄対象");
                MHH.debug("* 情報転送装置状態管理E(規制中): " + rgltCnt + "件更新しました。");
                MHH.debug("* 情報転送装置状態管理E(接続済): " + connCnt + "件更新しました。");
            }

            // 電文のREが全てが業務規制中の場合は終了
            if (targetList.size() < 1) {
                // 処理対象外REのうち(1,1)について更新を行ないます。
                mureConnectUpdate(conn, centDivId, userId);
                if (MHH.isDebug()) {
                    MHH.debug("処理対象が全て業務規制中の為、処理を終了します。");
                }
                return;
            }

            // 電文の規制区分が『規制』の場合
            // 情報転送装置状態管理Eを更新し、処理を終了します。
            if (receivedMessage.getRgltDivision().isControl()) {
                int cnt = 0;
                int dataCnt = 0;
                // 規制中でないREのみ、情報転送装置状態管理Eを更新します。
                for (int i = 0; i < targetList.size(); i++) {

                        // 更新パラメータを設定します。
                        XferPosUpdateInfoBO param = new XferPosUpdateInfoBO();
                        param.setMureTushinCd(MureTushinCdConstants.REGULATION);    // MURE通信状態判定CD
                        param.setReTushinCd(ReTushinCdConstants.REGULATION);        // RE通信状態判定CD
                        param.setCenterDivId(centDivId);                            // センタ接続装置ID
                        param.setXferuaNo(((REUANo)targetList.get(i)).getValue());  // 情報転送装置UA
                        param.setFunctionId(FunctionConstants.MURE_CONNECT_ID);     // 機能ID
                        // 情報転送装置状態管理Eを『規制中』に更新
                        cnt += updXferPos(conn, param);

                        // データ作成要求管理.業務規制状態を更新します
                        dataCnt += new InitInfoReqDataSakuseiRgltUpdateDAO(userId).update(conn, param, true);
                }

                if (MHH.isDebug()) {
                    MHH.debug("情報転送装置状態管理E(規制中): " + cnt + "件更新しました。");
                    MHH.debug("データ作成要求管理E(業務規制): " + dataCnt + "件更新しました。");
                }

                // 業務規制中のログを出力します。
                // CWK2-0038 FC2 修正行
                //writeWarningLog("LA00011", new String[]{getFunctionName()});
                writeInfoLog("LA00011", new String[]{getFunctionName()});

                // CWK2-0045S後 追加開始
                writeXferPosInfoList(conn, centDivId, PG_NAME, userId);
                // CWK2-0045S後 追加終了

                // 処理対象REで情報転送装置テーブルに登録されていないREをデータ矛盾としてログ出力します。
                writeNoDataLog(conn, centDivId, targetList);

                // 警報情報の送信
                sendAlarmInfo(context, targetList);

                // トランザクションをcommitさせるため、例外は投げません。
                return;
            }

            // 処理対象REで情報転送装置テーブルに登録されていないREをデータ矛盾としてログ出力します。
            writeNoDataLog(conn, centDivId, targetList);

            // 情報転送装置状態管理の更新処理
            XferPosUpdateInfoBO param = new XferPosUpdateInfoBO();
            param.setCenterDivId(centDivId);                           // センタ接続装置ID
            param.setFunctionId(FunctionConstants.MURE_CONNECT_ID);    // 機能ID

            // 同一MURE配下にMURE通信状態判定CDが2:要求中のREが存在する場合
            param.setMureTushinCondition(MureTushinCdConstants.REQUEST);    // MURE通信状態条件=2:要求中
            if (!new XferPosSelectDAO(userId).select(conn, param).isEmpty()) {
                // 処理対象REを全て(7,7)に更新する。
                int cnt = 0;
                param.setMureTushinCd(MureTushinCdConstants.WAIT_FOR_REQUEST); // MURE通信状態判定CD=7:要求待ち
                param.setReTushinCd(ReTushinCdConstants.WAIT_FOR_REQUEST);     // RE通信状態判定CD=7:要求待ち
                param.setMureTushinCondition(NullValueConstants.INT_NULL); // MURE通信状態条件（設定無し）
                for (int i = 0; i < targetList.size(); i++) {
                    param.setXferuaNo(((REUANo)targetList.get(i)).getValue()); // 情報転送装置UA
                    cnt += updXferPos(conn, param);
                }
                if (MHH.isDebug()) {
                    MHH.debug("ユニット初期情報要求中のREが存在するため、処理を終了します。");
                    MHH.debug("情報転送装置状態管理E(要求待ち): " + cnt + "件更新しました。");
                }

                // CWK2-0045S後 追加開始
                writeXferPosInfoList(conn, centDivId, PG_NAME, userId);
                // CWK2-0045S後 追加終了

                return;
            }
            if (MHH.isDebug()) {
                MHH.debug("ユニット初期情報要求中のREは存在しません。");
            }
            // MURE通信状態条件の初期化を行ないます。
            param.setMureTushinCondition(NullValueConstants.INT_NULL);

            // 処理対象REを更新します。
            int reqCnt = 0;
            int regCnt = 0;
            for (int i = 0; i < targetList.size(); i++) {
                param.setXferuaNo(((REUANo)targetList.get(i)).getValue()); // REUA番号
                // データ作成要求管理.業務規制状態がNull(または0)の場合、1:規制中に更新します。
                int dataCnt = new InitInfoReqDataSakuseiRgltUpdateDAO(userId).update(conn, param, true);
                if (MHH.isDebug()) {
                    MHH.debug("データ作成要求管理E(業務規制): " + dataCnt + "件更新しました。");
                }
                if (dataCnt > 0) {
                    // 更新に成功した場合
                    // データ作成要求管理.業務規制状態=nullかつ業務規制解除電文が来るパターンは(1,1)のみです。
                    // 情報転送装置状態管理Eを(3,4)に更新します。(データ作成中)
                    param.setMureTushinCd(MureTushinCdConstants.CONNECTED);    // 3:接続済
                    param.setReTushinCd(ReTushinCdConstants.REGULATION);       // 4:規制中
                    regCnt += updXferPos(conn, param);

                } else {
                    // (1,1)(4,4)(4,7)の場合、(2,7)に更新します。(要求中)
                    reqCnt += new XferPosUpdateRequestDAO(userId).update(conn, param);
                }
                // (1,1)(4,4)(4,7)以外は更新しません。
            }

            // 処理対象外REのうち(1,1)を(4,4)に更新します。
            mureConnectUpdate(conn, centDivId, userId);

            if (MHH.isDebug()) {
                MHH.debug("情報転送装置状態管理E(データ作成中): " + regCnt + "件更新しました。");
                MHH.debug("情報転送装置状態管理E(要求中)      : " + reqCnt + "件更新しました。");
            }

            // CWK2-0045S後 追加開始
            writeXferPosInfoList(conn, centDivId, PG_NAME, userId);
            // CWK2-0045S後 追加終了

            // 処理対象REにMURE通信状態判定CD=1:接続中又は4:規制中が存在しない場合は処理を終了する。
            if (reqCnt == 0) {
                if (MHH.isDebug()) {
                    MHH.debug("ユニット初期情報要求対象REが存在しないため、処理を終了します。");
                }
                return;
            }


            // CWK2-0004 SP 修正開始
            //// ユニット初期情報要求電文の送信
            //UnitInitInfoReqBO unitInitInfoReqBO  = new UnitInitInfoReqBO();
            //if (MHH.isDebug()) {
            //    MHH.debug("unitInitInfoReqBO >>> " +  unitInitInfoReqBO);
            //}
            //sendToMureDirectly(receivedMessage.getIpAddress(), unitInitInfoReqBO);
            // ユニット初期情報要求電文の開始
            if (MHH.isDebug()) {
                MHH.debug("ユニット初期情報要求開始依頼 >>> " + receivedMessage.getIpAddress());
            }
            MureInitialLoadingManager.getInstance().startInitialLoading(receivedMessage.getIpAddress());
            // CWK2-0004 SP 修正終了

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (ComwareEisConnectionException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 情報転送装置状態管理を更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param bo 情報転送装置状態更新情報
     * @throws SQLException データベースアクセスエラーの場合
     * @return 更新件数
     */
    private int updXferPos(DBConnection conn, XferPosUpdateInfoBO bo) throws SQLException {
        XferPosUpdateDAO xferUpdDao = new XferPosUpdateDAO();
        return xferUpdDao.update(conn, bo);
    }
    /**
     * <p>[概 要] 業務規制警報情報を送信します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param targetList 電文破棄対象外のreuaNoのリスト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void sendAlarmInfo(BusinessComponentContext context, ArrayList targetList)
                     throws BusinessComponentException, EscapeBusinessComponentException {

        // BOの作成
        RgltNoticeBO receivedMessage =
                (RgltNoticeBO)context.get(IEisMessage.RECEIVED_MESSAGE_KEY);

        RgltREInfoBO rgltREInfoBo = new RgltREInfoBO();
        rgltREInfoBo.setCenterDivId(receivedMessage.getCenterDivId().getValue());

        short[] reuaNoArrayList = new short[targetList.size()];
        for (int i = 0; i < targetList.size(); i++) {
            reuaNoArrayList[i] = ((REUANo)targetList.get(i)).getValue();
        }

        rgltREInfoBo.setXferuaNoArray(reuaNoArrayList);
        // 発生・復旧フラグに『発生』をセット
        rgltREInfoBo.setHehuFlg(HeHuFlgConstants.GENERATING);
        // 警報日時識別に『変化情報』をセット
        rgltREInfoBo.setKeihodtSbt(KeihoDtSbtFlgConstants.CHG_INFO);
        rgltREInfoBo.setCenterDivId(receivedMessage.getCenterDivId().getValue());
        // 業務規制警報情報取得処理
        context.put(RgltREInfoBO.RGLT_RE_KEY, rgltREInfoBo);

        RgltAlarmEditBC rgltArarmEditBC = new RgltAlarmEditBC(context);
        rgltArarmEditBC.action();

        // 警報情報送信処理
        AlarmInfoList alarmInfoList = (AlarmInfoList)context.get(RgltAlarmEditBC.RGLT_ALARM_LIST_KEY);

        // 業務規制警報の警報情報リストが取得できた場合のみ処理
        if (alarmInfoList != null) {

            if (MHH.isDebug()) {
                MHH.debug("障害影響ＭＵＲＥ:" + receivedMessage.getCenterDivId() + ":業務規制数=" + alarmInfoList.size());
            }

            MsgAlarmInfoBO msgAlarmInfoBO = new MsgAlarmInfoBO();

            msgAlarmInfoBO.setAlarmInfoList(alarmInfoList);

            SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
            msgAlarmInfoBO.setEisMessageId(new EisMessageId(MessageIdConstants.REGULATION));
            msgAlarmInfoBO.setClockInfo(new ClockInfo(formatter.format(new Date())));
            msgAlarmInfoBO.setMsgKind(MsgKind.REGULATION_KIND);
            msgAlarmInfoBO.setOpcSbtCd(receivedMessage.getOpcSbtCd());
            msgAlarmInfoBO.setSenderFunctionId(new SenderFunctionId(FunctionConstants.MURE_CONNECT_ID));
            msgAlarmInfoBO.setSenderFunctionName(new SenderFunctionName(FunctionConstants.MURE_CONNECT_NM));
            sendToMonitoringServer(receivedMessage.getIpAddress(), msgAlarmInfoBO);

        } else {

            if (MHH.isDebug()) {
                MHH.debug("障害影響ＭＵＲＥ:" + receivedMessage.getCenterDivId() + ":配下に情報転送装置が無いため、業務規制は送信しませんでした。");
            }

        }
    }

    /**
     * <p>[概 要] MURE配下REの情報転送装置状態管理Enとデータ作成要求管理Enを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param centDivId センタ接続装置ID
     * @param userId ユーザID
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void mureConnectUpdate(DBConnection conn, String centDivId, String userId) throws SQLException {
        XferPosUpdateInfoBO param = new XferPosUpdateInfoBO();
        param.setCenterDivId(centDivId);                                  // センタ接続装置ID
        param.setMureTushinCondition(MureTushinCdConstants.MURE_CONNECT); // MURE通信状態条件＝1:MURE接続中

        // 情報転送装置状態管理E(1,1)のREUA番号を取得します。
        List lst = new ArrayList();
        lst = (List)new XferPosSelectDAO(userId).select(conn, param);

        if (lst.isEmpty()) {
            if (MHH.isDebug()) {
                MHH.debug("MURE接続中のREは存在しません。");
            }
            return;
        } else {
            // 取得したREに対して処理を行ないます。

            // CWK2-0138MA 追加開始
            // ELCEを接続済に更新
            param.setFunctionId(FunctionConstants.MURE_CONNECT_ID);

            int elceNo = getELCEReXferuaNo(conn, centDivId);
            if (elceNo != 0) {
                XferPosUpdateDAO xferUpdDao = new XferPosUpdateDAO();
                param.setMureTushinCd(MureTushinCdConstants.CONNECTED);
                param.setReTushinCd(ReTushinCdConstants.CONNECTED);
                param.setXferuaNo(elceNo);
                int elceCnt = xferUpdDao.update(conn, param);

                if (MHH.isDebug()) {
                    MHH.debug("情報転送装置状態管理E(ELCE接続済): " + elceCnt + "件更新しました。");
                }
                lst.remove(new Integer(elceNo));
                if (lst.isEmpty()) {
                    if (MHH.isDebug()) {
                        MHH.debug("MURE接続中のREは存在しません。");
                    }
                    return;
                }
            }
            // CWK2-0138MA 追加終了

            int dataCnt = 0;
            int xferCnt = 0;
            InitInfoReqDataSakuseiRgltUpdateDAO dataSaUpdDao = new InitInfoReqDataSakuseiRgltUpdateDAO(userId);
            XferPosUpdateDAO xferUpdDao = new XferPosUpdateDAO();
            param.setMureTushinCd(MureTushinCdConstants.REGULATION); // MURE通信状態判定CD=4:業務規制
            param.setReTushinCd(ReTushinCdConstants.REGULATION);     // RE通信状態判定CD=4:業務規制
            param.setFunctionId(FunctionConstants.MURE_CONNECT_ID);  // 機能ID
            for (int i = 0; i < lst.size(); i++) {
                param.setXferuaNo(((Integer)lst.get(i)).intValue());  // 取得したREUA番号
                // param以下の項目が設定されています。
                // センタ接続装置ID、MURE通信状態、RE通信状態、MURE通信状態条件、REUA番号

                // データ作成要求管理.業務規制状態がNull(もしくは0)の場合、規制中に更新します。
                dataCnt += dataSaUpdDao.update(conn, param, true);
                // 情報転送装置状態管理Eを（4,4）に更新します。
                xferCnt += xferUpdDao.update(conn, param);
            }

            if (MHH.isDebug()) {
                MHH.debug("データ作成要求管理E(業務規制)  : " + dataCnt + "件更新しました。");
                MHH.debug("情報転送装置状態管理E(規制継続): " + xferCnt + "件更新しました。");
            }
        }
    }

    /**
     * <p>[概 要] ＲＥＵＡ番号が取得できなかった場合のログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param centerDivId センタ接続装置ＩＤ
     * @param targetList 処理対象REリスト
     * @throws SQLException DBアクセスエラー
     */
    private void writeNoDataLog(DBConnection conn, String centerDivId, ArrayList targetList) throws SQLException {
        // DBのREUANo取得
        MURESrchCondBO mureSrchCondBO = new MURESrchCondBO();
        mureSrchCondBO.setCenterDivId(centerDivId);

        REUAAllSelectDAO reuaAllSelectDAO = new REUAAllSelectDAO(null);
        List lst = (List)reuaAllSelectDAO.select(conn, mureSrchCondBO);

        // 受信したＲＥＵＡＮｏをソート
        short[] reuaNoArray = new short[targetList.size()];
        for (int i = 0; i < targetList.size(); i++) {
            reuaNoArray[i] = ((REUANo)targetList.get(i)).getValue();
        }

        Arrays.sort(reuaNoArray);

        // 通信異常なのかを判定し、該当ＲＥグループを取得する。
        Iterator itrREUANo = lst.iterator();
        short xferuaNo = 0;
        short reuaNo = 0;
        int reuaNoArrayPos = 0;   // 電文のＲＥＵＡ番号配列のカウント値

        for (int i = 1; i <= reuaNoArray[reuaNoArray.length - 1]; i++) {
            // ＤＢのＲＥＵＡ番号取得
            if (itrREUANo.hasNext()) {
                if (xferuaNo < i) {
                    xferuaNo = ((REUABO)itrREUANo.next()).getXferuaNo();
                }
            }
            // 電文のＲＥＵＡ番号取得
            if (reuaNoArrayPos < reuaNoArray.length) {
                if (reuaNo < i) {
                    reuaNo = reuaNoArray[reuaNoArrayPos];
                    reuaNoArrayPos++;
                }
            }
            // ＤＢになく、電文に有る場合
            if (i != xferuaNo && i == reuaNo) {
                // ログ出力
                String[] messageValue = new String[]{
                        "情報転送装置ＵＡ情報（センタ接続装置,情報転送装置）"
                      , "センタ接続装置ＩＤ = " + centerDivId
                      + ",情報転送装置ＵＡ = " + reuaNo};
                writeNoDataLog(messageValue);
            }
        }

    }

    /**
     * <p>[概 要] ELCE装置のReUa番号を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2006/10/06 CWK2-0138 MA 対応により追加。</p>
     * @param conn DBコネクション
     * @param centDivId センタ接続装置ID
     * @return ELCE装置のReUa番号
     * @throws SQLException DBアクセスエラー
     */
    private int getELCEReXferuaNo(DBConnection conn, String centDivId) throws SQLException {

        SelectClause select = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();

        select.column("A_XFERUA_NO");

        hint.setComment(DBUtil.createSelHintComment(PG_NAME)); // ←複数実行するなら上で作っておく。

        where.stringColumn("A_CENTER_DIV_ID").equal(centDivId);
        where.intColumn("A_RESBT_CD").equal(ReSbtCdConstants.ELCE);
        where.intColumn("A_GENYOU_FLG").equal(GenyouFlgConstants.FLAG_ON);
        Iterator it = SimpleSQLExecuter.select(conn, "E_XFER", select, where, hint).iterator();

        if (it.hasNext()) {
            HashMap map = (HashMap)it.next();
            return ((BigDecimal)map.get("A_XFERUA_NO")).intValue();
        } else {
            return 0;
        }
    }

    // CWK2-0045S後 追加開始
    /**
     * <p>[概 要] 情報転送装置状態管理を検索して、結果をログ出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param centerDivId センタ接続装置ID
     * @param pgname プログラム名
     * @param userId ユーザーID
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void writeXferPosInfoList(DBConnection conn, String centerDivId, String pgname, String userId)
        throws SQLException {
        String sXferId = "";
        String sMureTusinCd = "";
        String sReTusinCd = "";
        String sRecTimeStamp = "";
        String sRecUpdateId = "";

        StringBuffer buffer = null;
        jp.co.ntt_f.ops.base.util.db.SelectClause select = null;
        jp.co.ntt_f.ops.base.util.db.WhereClause where = null;
        jp.co.ntt_f.ops.base.util.db.HintClause hint = null;
        jp.co.ntt_f.ops.base.util.db.OrderByClause order = null;
        java.util.List result = null;
        java.util.Map map = null;
        try {
            hint = new jp.co.ntt_f.ops.base.util.db.HintClause();
            hint.setComment(DBUtil.createSelHintComment(pgname));

            // 情報転送装置よりセンタ接続装置に紐づく情報転装置IDを取得する
            select = new jp.co.ntt_f.ops.base.util.db.SelectClause();
            select.column("A_XFER_ID");
            where = new jp.co.ntt_f.ops.base.util.db.WhereClause();
            where.stringColumn("A_CENTER_DIV_ID").equal(centerDivId);
            where.intColumn("A_GENYOU_FLG").equal(1);
            result = (java.util.List)jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter.select(
                    conn, "E_XFER", select, where, hint);

            if (result.size() <= 0) {
                // 情報転送装置が取得できなかった場合、処理を抜ける
                return;
            }

            map = null;
            String[] arrayIn = new String[result.size()];
            for (int i = 0; i < result.size(); i++) {
                map = (java.util.Map)result.get(i);
                arrayIn[i] = (String)map.get("A_XFER_ID");
            }

            select = null;
            where = null;
            hint = null;
            result = null;
            // E_XFERに存在する情報転送装置数
            int xferAriCnt = arrayIn.length;

            // 情報転送装置状態管理よりセンタ接続装置に紐づく情報を取得する
            select = new jp.co.ntt_f.ops.base.util.db.SelectClause();
            select.column("A_XFER_ID");
            select.column("A_MURE_TUSHIN_CD");
            select.column("A_RE_TUSHIN_CD");
            select.column("A_REC_TIMESTAMP");
            select.column("A_REC_UPDATE_ID");
            where = new jp.co.ntt_f.ops.base.util.db.WhereClause();
            where.stringColumn("A_XFER_ID").in(arrayIn);
            hint = new jp.co.ntt_f.ops.base.util.db.HintClause();
            hint.setComment(DBUtil.createSelHintComment(pgname));
            order = new jp.co.ntt_f.ops.base.util.db.OrderByClause();
            order.column("A_MURE_TUSHIN_CD");
            order.column("A_RE_TUSHIN_CD");
            order.desc();

            result = (java.util.List)jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter.select(
                    conn, "E_XFER_POS", select, where, order, hint);

            // E_XFERに存在する情報転送装置 - E_XFER_POSに存在する情報転送装置数
            int xferNasiCnt = xferAriCnt - result.size();

            // E_XFERにあって、E_XFER_POSに存在しないXFER_IDを取得
            map = null;
            String[] arrayNot = new String[xferNasiCnt];
            int ari = 0;
            int index = 0;
            for (int l = 0; l < arrayIn.length; l++) {
                ari = 0;
                for (int c = 0; c < result.size(); c++) {
                    map = (java.util.Map)result.get(c);
                    sXferId = (String)map.get("A_XFER_ID");
                    if (sXferId.equals(arrayIn[l])) {
                        ari = 1;
                    }
                }
                if (ari == 0) {
                    arrayNot[index] = arrayIn[l];
                    index++;
                }
            }

            map = null;
            // 情報転送装置管理に存在する情報転送装置について出力
            for (int i = 0; i < result.size(); i++) {
                map = (java.util.Map)result.get(i);
                sXferId = (String)map.get("A_XFER_ID");
                sMureTusinCd = ((java.math.BigDecimal)map.get("A_MURE_TUSHIN_CD")).toString();
                sReTusinCd = ((java.math.BigDecimal)map.get("A_RE_TUSHIN_CD")).toString();
                sRecTimeStamp = ((java.util.Date)map.get("A_REC_TIMESTAMP")).toString();
                sRecUpdateId = (String)map.get("A_REC_UPDATE_ID");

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

            }

            sXferId = "";
            sMureTusinCd = "-";
            sReTusinCd = "-";
            sRecTimeStamp = "-";
            sRecUpdateId = "-";

            // 情報転送装置管理に存在しない情報転送装置について出力
            for (int i = 0; i < xferNasiCnt; i++) {
                sXferId = arrayNot[i];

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

            }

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

}

/*
 * $Log: InitInfoReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
