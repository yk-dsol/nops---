package jp.co.ntt_f.ops.operation.bizcomponent.test.systemalarmtest.systemalarmtest;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Calendar;
// v3_1-56 追加行
import java.util.Date;
import java.util.List;

import javax.jms.JMSException;
import javax.naming.NamingException;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.OracleSequenceGenerator;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.ErrorCdConstants;
import jp.co.ntt_f.ops.common.constants.JmsConnectionFactoryConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMjbFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMjmFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMnbFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoMnmFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoSmjmFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoTeiMFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.MbFlgConstants;
import jp.co.ntt_f.ops.common.constants.OBLineFlgConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SikenKBCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractSelectDAO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.AbstractSystemAlarmTestRequestMsgBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.InfoTransEquipInfoBO;
// v3_1-56 追加行
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.KeihorInfoBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.ServcntInfoBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.SystemAlarmTestActReplyMsgBO;
import jp.co.ntt_f.ops.message.cs.test.systemalarmtest.systemalarmtest.SystemAlarmTestActReqMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.ntt_f.ops.operation.mdb.test.systemalarmtest.systemalarmtestctrl.SystemAlarmTestReqInfoBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] システム警報試験実施依頼処理ビジネスコンポネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/04/03 CWK2-0084 SI4 対応。</p>
 * <p>[履 歴] 2006/05/17 伊藤正顕 CWK2-0260SI4 対応。</p>
 * <p>[履 歴] 2007/11/08 v3_1-56 変更</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 鎌田 佳代子
 * @author 2006/04/03 藤本 薫 CWK2-0084 SI4 バグ修正
 * @author 2006/05/17 伊藤正顕 CWK2-0260SI4 故障改修
 * @author 2007/11/08 原口 雅則 v3_1-56 変更
 */
public class SystemAlarmTestActReqBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SystemAlarmTestActReqBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(SystemAlarmTestActReqBC.class);

    /**
     * 実行機能IDです。
     */
    private static final String FUNCTION_ID = "E0101";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "システム警報試験実施依頼処理ビジネスコンポネント";

    // v3_1-56 削除開始
    ///**
    // * 強制実行フラグ（通常）です。
    // */
    //private static final int COMPULACTFLAG_NORMAL = 0;
    // v3_1-56 削除終了

    /**
     * 新Ｂ系接続有無フラグ（無）です。
     */
    private static final int NBLINE_FLAG_OFF = 0;

    /**
     * 新Ｂ系接続有無フラグ（有）です。
     */
    private static final int NBLINE_FLAG_ON = 1;

    /**
     * 試験結果ＣＤ（旧Ｂ系接続）です。
     */
    private static final int SIKENKCD_OBLINE = 5;

    /**
     * 試験結果ＣＤ（ＭＮ警報発生中）です。
     */
    private static final int SIKENKCD_KEIHO_MN = 6;

    /**
     * 試験結果ＣＤ（ＭＪ警報発生中）です。
     */
    private static final int SIKENKCD_KEIHO_MJ = 7;

    /**
     * 試験結果ＣＤ（ＭＪ／ＭＮ警報発生中）です。
     */
    private static final int SIKENKCD_KEIHO_MJ_MN = 8;

    /**
     * 試験結果ＣＤ（通信異常）です。
     */
    private static final int SIKENKCD_COMMTRBL = 9;

    /**
     * システム警報試験実施依頼応答電文です。
     */
    private SystemAlarmTestActReplyMsgBO responseBO;


    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext ビジネスコンポネントコンテキスト
     */
    public SystemAlarmTestActReqBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] システム警報試験実施依頼処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
                    throws BusinessComponentException,
                    EscapeBusinessComponentException {

        try {

            if (MHH.isDebug()) {
                MHH.debug("システム警報試験実施依頼処理ビジネスコンポネント開始");
            }

            // システム警報試験実施依頼要求電文取得
            SystemAlarmTestActReqMsgBO requestBO = (SystemAlarmTestActReqMsgBO) context
                            .get(ICsMessage.REQUEST_MESSAGE_KEY);

            // システム警報試験実施依頼応答電文取得
            responseBO = (SystemAlarmTestActReplyMsgBO) context
                            .get(ICsMessage.RESPONSE_MESSAGE_KEY);

            // システム警報試験実施依頼応答電文設定
            setSystemAlarmTestActReplyMsgBO();

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 汎用コードマスタ排他取得
            SystemAlarmTestMultipurpCodeExclusGetBO exclusBO = new SystemAlarmTestMultipurpCodeExclusGetBO();
            exclusBO.setOpcSbtCd(requestBO.getOpcSbtCd());
            exclusBO.setYoukyuSbt(YoukyuSbtConstants.SYSTEM_TEST_REQUEST);
            new SystemAlarmTestMultipurpCodeExclusGetDAO(requestBO.getUserId()).select(conn, exclusBO);

            // select データアクセスオブジェクト
            AbstractSelectDAO selectDAO;

            // select 結果のコレクション
            List result;

            // データアクセスオブジェクトの作成
            selectDAO = new BkupConnectExistInfoGetDAO(requestBO.getUserId());

            // パラメータの作成
            SystemAlarmTestActSrchReqBO paramBO = new SystemAlarmTestActSrchReqBO();
            paramBO.setXferId(requestBO.getInfoTransEquipInfoBO().getXferId());

            if (MHH.isDebug()) {
                MHH.debug("Ｂ系接続有無情報取得パラメータ [" + paramBO.toString() + "]");
                MHH.debug("Ｂ系接続有無情報取得 開始");
            }

            // Ｂ系接続有無情報取得実行
            result = (List) selectDAO.select(conn, paramBO);

            if (MHH.isDebug()) {
                MHH.debug("Ｂ系接続有無情報取得 終了");
                MHH.debug("Ｂ系接続有無情報取得結果 " + result.toString());
            }

            int size = result.size();

            if (MHH.isDebug()) {
                MHH.debug("Ｂ系接続有無情報取得 件数[" + size + "]");
            }

            if (size < 1) {
                // Ｂ系接続有無情報取得 該当データなしの場合

                // 試験状態ＣＤ(データ不整合)を設定
                responseBO.setSknjisCd(ErrorCdConstants.RE_NONE);
                // 処理結果(情報転送装置なし)を設定
                responseBO.setProcessResult(AbstractSystemAlarmTestRequestMsgBO.RESULT_NO_XFER);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

                throw new EscapeBusinessComponentException();
            }

            BkupConnectExistInfoSrchRsltBO bkupConnectExistInfoSrchRsltBO
                            = (BkupConnectExistInfoSrchRsltBO)result.toArray()[0];

            if (bkupConnectExistInfoSrchRsltBO.getOblineFlg()
                                            == OBLineFlgConstants.FLAG_OFF
                && bkupConnectExistInfoSrchRsltBO.getKannireId() == null) {
                // 旧Ｂ系接続有無が"0"(接続なし)、
                // かつ簡易ＲＥＩＤが設定されていない場合

                // 試験状態ＣＤ(Ｂ系接続なし)を設定
                responseBO.setSknjisCd(ErrorCdConstants.MURE_BIZ_RGLT);
                // 処理結果(Ｂ系接続なし)を設定
                responseBO.setProcessResult(AbstractSystemAlarmTestRequestMsgBO.RESULT_NO_BKUPCONNECT);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

                throw new EscapeBusinessComponentException();
            }

            // 旧Ｂ系接続有無を設定
            responseBO.setOblineFlg(bkupConnectExistInfoSrchRsltBO.getOblineFlg());

            if (bkupConnectExistInfoSrchRsltBO.getKannireId() != null) {
                // 簡易ＲＥＩＤが設定されている場合

                // 新Ｂ系接続有無(有り)を設定
                responseBO.setNblineFlg(NBLINE_FLAG_ON);

            } else {
                // 簡易ＲＥＩＤが設定されていない場合

                // 新Ｂ系接続有無(なし)を設定
                responseBO.setNblineFlg(NBLINE_FLAG_OFF);
            }

            // v3_1-56 追加開始
            // 試験をスキップするかどうかの判定
            judgeSystemAlarmTestSkip(context, conn, requestBO, bkupConnectExistInfoSrchRsltBO);
            // v3_1-56 追加終了

            int mainCommTrblUdgenChkNum = 0;    // Ｍ系通信異常発生中チェック結果・件数
            int bkupCommTrblUdgenChkNum = 0;    // Ｂ系通信異常発生中チェック結果・件数

            // データアクセスオブジェクトの作成
            selectDAO = new MainCommTrblUdgenChkDAO(requestBO.getUserId());

            // パラメータの作成
            paramBO.setCenterDivId(bkupConnectExistInfoSrchRsltBO.getCenterDivId());
            paramBO.setKannireId(bkupConnectExistInfoSrchRsltBO.getKannireId());

            if (MHH.isDebug()) {
                MHH.debug("Ｍ系通信異常発生中チェックパラメータ [" + paramBO.toString() + "]");
                MHH.debug("Ｍ系通信異常発生中チェック 開始");
            }

            // Ｍ系通信異常発生中チェック実行
            result = (List) selectDAO.select(conn, paramBO);

            if (MHH.isDebug()) {
                MHH.debug("Ｍ系通信異常発生中チェック 終了");
            }

            mainCommTrblUdgenChkNum = ((Integer) result.get(0)).intValue();

            if (MHH.isDebug()) {
                MHH.debug("Ｍ系通信異常発生中チェック 結果[" + mainCommTrblUdgenChkNum + "]");
            }


            if (bkupConnectExistInfoSrchRsltBO.getKannireId() != null) {
                // 簡易ＲＥＩＤが設定されている場合

                // データアクセスオブジェクトの作成
                selectDAO = new BkupCommTrblUdgenChkDAO(requestBO.getUserId());

                if (MHH.isDebug()) {
                    MHH.debug("Ｂ系通信異常発生中チェックパラメータ [" + paramBO.toString() + "]");
                    MHH.debug("Ｂ系通信異常発生中チェック 開始");
                }

                // Ｂ系通信異常発生中チェック実行
                result = (List) selectDAO.select(conn, paramBO);

                if (MHH.isDebug()) {
                    MHH.debug("Ｂ系通信異常発生中チェック 終了");
                }

                bkupCommTrblUdgenChkNum = ((Integer) result.get(0)).intValue();

                if (MHH.isDebug()) {
                    MHH.debug("Ｂ系通信異常発生中チェック 結果[" + bkupCommTrblUdgenChkNum + "]");
                }
            }

            if (bkupCommTrblUdgenChkNum > 0) {
                // Ｂ系通信異常発生中チェック 件数>０件の場合

                // 試験結果（Ｂ系）ＣＤ(通信異常)を設定
                responseBO.setSikenkbCd(SIKENKCD_COMMTRBL);
            }

            if (mainCommTrblUdgenChkNum > 0) {
                // Ｍ系通信異常発生中チェック 件数>０件の場合

                // 試験結果（Ｍ系）ＣＤ(通信異常)を設定
                responseBO.setSikenkmCd(SIKENKCD_COMMTRBL);

                // 処理結果(通信異常)を設定
                responseBO.setProcessResult(AbstractSystemAlarmTestRequestMsgBO.RESULT_COMMTRBL);
                // 結果電文をコンポーネントコンテキストに格納
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

                throw new EscapeBusinessComponentException();
            }


            // データアクセスオブジェクトの作成
            selectDAO = new UdgenTrblNumGetDAO(requestBO.getUserId());

            if (MHH.isDebug()) {
                MHH.debug("発生中警報件数取得パラメータ [" + paramBO.toString() + "]");
                MHH.debug("発生中警報件数取得 開始");
            }

            // 発生中警報件数取得実行
            result = (List) selectDAO.select(conn, paramBO);

            if (MHH.isDebug()) {
                MHH.debug("発生中警報件数取得 終了");
                MHH.debug("発生中警報件数取得結果 " + result.toString());
            }

            size = result.size();

            if (MHH.isDebug()) {
                MHH.debug("発生中警報件数取得 件数[" + size + "]");
            }

            if (size > 0) {

                Object[] obj = result.toArray();
                int length = obj.length;

                UdgenTrblNumSrchRsltBO[] udgenTrblNumSrchRsltBO
                        = new UdgenTrblNumSrchRsltBO[length];
                for (int i = 0; i < length; i++) {
                    udgenTrblNumSrchRsltBO[i] = (UdgenTrblNumSrchRsltBO)obj[i];

                    if (responseBO.getSikenkbCd() != SIKENKCD_COMMTRBL) {
                        // 試験結果（Ｂ系）ＣＤが"通信異常"以外の場合

                        // 発生中警報有無を設定
                        setKeiho(udgenTrblNumSrchRsltBO[i]);
                    }
                }
            }


            // システム警報試験要求情報電文を設定
            SystemAlarmTestReqInfoBO systemAlarmTestReqInfoBO = setSystemAlarmTestReqInfoBO
                    (conn, requestBO, bkupConnectExistInfoSrchRsltBO, bkupCommTrblUdgenChkNum);

            try {
                // システム警報試験制御要求受付処理にメッセージを送信
                sendJmsQueueMessage(JmsConnectionFactoryConstants.JMS_CONNECTION_FACTORY,
                        SystemAlarmTestReqInfoBO.QUEUE, systemAlarmTestReqInfoBO);
            } catch (NamingException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            } catch (JMSException e) {
                throw new BusinessComponentException(e.getMessage(), e);
            }

            // 結果電文を編集
            if (responseBO.getSikenkbCd() != SIKENKCD_COMMTRBL) {
                // 試験結果（Ｂ系）ＣＤが"通信異常"以外の場合

                // 試験結果（Ｂ系）ＣＤを設定
                if (responseBO.getNblineFlg() == NBLINE_FLAG_OFF
                    && responseBO.getOblineFlg() == OBLineFlgConstants.FLAG_ON) {
                    // 新Ｂ系接続有無がなし、かつ旧Ｂ系接続有無が有りの場合

                    // 試験結果（Ｂ系）ＣＤ(旧Ｂ系接続)を設定
                    responseBO.setSikenkbCd(SIKENKCD_OBLINE);

                } else if (responseBO.getKeihoMjbFlg() == KeihoMjbFlgConstants.FLAG_OFF
                    && responseBO.getKeihoMnbFlg() == KeihoMnbFlgConstants.FLAG_ON) {
                    // 発生中警報有無のＢ系（ＭＪ）がなし、かつＢ系（ＭＮ）が有りの場合

                    // 試験結果（Ｂ系）ＣＤ(ＭＮ警報発生中)を設定
                    responseBO.setSikenkbCd(SIKENKCD_KEIHO_MN);

                } else if (responseBO.getKeihoMjbFlg() == KeihoMjbFlgConstants.FLAG_ON
                    && responseBO.getKeihoMnbFlg() == KeihoMnbFlgConstants.FLAG_OFF) {
                    // 発生中警報有無のＢ系（ＭＪ）が有り、かつＢ系（ＭＮ）がなしの場合

                    // 試験結果（Ｂ系）ＣＤ(ＭＪ警報発生中)を設定
                    responseBO.setSikenkbCd(SIKENKCD_KEIHO_MJ);

                } else if (responseBO.getKeihoMjbFlg() == KeihoMjbFlgConstants.FLAG_ON
                    && responseBO.getKeihoMnbFlg() == KeihoMnbFlgConstants.FLAG_ON) {
                    // 発生中警報有無のＢ系（ＭＪ）が有り、かつＢ系（ＭＮ）が有りの場合

                    // 試験結果（Ｂ系）ＣＤ(ＭＪ／ＭＮ警報発生中)を設定
                    responseBO.setSikenkbCd(SIKENKCD_KEIHO_MJ_MN);
                }
            }

            // 試験要求開始日時を設定
            responseBO.setSikenYokyuDt(systemAlarmTestReqInfoBO.getSikenYokyuDt());

            // システム警報試験管理IDを設定
            responseBO.setSytskId(systemAlarmTestReqInfoBO.getSytskId());

            // 処理結果(正常)を設定
            responseBO.setProcessResult(ProcessResultConstants.NORMAL);

            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException("SQLException", e);
        }

        if (MHH.isDebug()) {
            MHH.debug("システム警報試験実施依頼処理ビジネスコンポネント終了");
        }
    }


    /**
     * <p>[概 要] システム警報試験実施依頼応答電文を設定します。</p>
     * <p>[詳 細] 初期値を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     */
    private void setSystemAlarmTestActReplyMsgBO() {

        // 新Ｂ系接続有無に"なし"を設定
        responseBO.setNblineFlg(NBLINE_FLAG_OFF);

        // 旧Ｂ系接続有無に"なし"を設定
        responseBO.setOblineFlg(OBLineFlgConstants.FLAG_OFF);

        // 発生中警報有無 Ｍ系（ＳＭＪ）に"なし"を設定
        responseBO.setKeihoSmjmFlg(KeihoSmjmFlgConstants.FLAG_OFF);

        // 発生中警報有無 Ｍ系（ＭＪ）に"なし"を設定
        responseBO.setKeihoMjmFlg(KeihoMjmFlgConstants.FLAG_OFF);

        // 発生中警報有無 Ｍ系（停電）に"なし"を設定
        responseBO.setKeihoTeimFlg(KeihoTeiMFlgConstants.FLAG_OFF);

        // 発生中警報有無 Ｍ系（ＭＮ）に"なし"を設定
        responseBO.setKeihoMnmFlg(KeihoMnmFlgConstants.FLAG_OFF);

        // 発生中警報有無 Ｂ系（ＭＪ）に"なし"を設定
        responseBO.setKeihoMjbFlg(KeihoMjbFlgConstants.FLAG_OFF);

        // 発生中警報有無 Ｂ系（ＭＮ）に"なし"を設定
        responseBO.setKeihoMnbFlg(KeihoMnbFlgConstants.FLAG_OFF);

    }


    /**
     * <p>[概 要] 発生中警報有無を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param udgenTrblNumSrchRsltBO 発生中警報件数検索結果
     */
    private void setKeiho(UdgenTrblNumSrchRsltBO udgenTrblNumSrchRsltBO) {

        if (udgenTrblNumSrchRsltBO.getKeihoIdNum() > 0) {
            // 件数>0の場合

            if (udgenTrblNumSrchRsltBO.getMbFlg() == MbFlgConstants.M) {
                // Ｍ系・簡易ＲＥ識別フラグが"0"(Ｍ系)の場合

                if (udgenTrblNumSrchRsltBO.getKeihousbtCd() == KeihouSbtCdConstants.SMJ) {
                    // 警報種別ＣＤが"1"(ＳＭＪ)の場合

                    // 発生中警報有無 Ｍ系（ＳＭＪ）に"有り"を設定
                    responseBO.setKeihoSmjmFlg(KeihoSmjmFlgConstants.FLAG_ON);

                } else if (udgenTrblNumSrchRsltBO.getKeihousbtCd() == KeihouSbtCdConstants.MJ) {
                    // 警報種別ＣＤが"2"(ＭＪ)の場合

                    // 発生中警報有無 Ｍ系（ＭＪ）に"有り"を設定
                    responseBO.setKeihoMjmFlg(KeihoMjmFlgConstants.FLAG_ON);

                } else if (udgenTrblNumSrchRsltBO.getKeihousbtCd() == KeihouSbtCdConstants.COMM_TROUBLE) {
                    // 警報種別ＣＤが"3"(通信異常)の場合

                    // 発生中警報有無 Ｍ系（ＭＪ）に"有り"を設定
                    responseBO.setKeihoMjmFlg(KeihoMjmFlgConstants.FLAG_ON);

                } else if (udgenTrblNumSrchRsltBO.getKeihousbtCd() == KeihouSbtCdConstants.POWER_FAILURE) {
                    // 警報種別ＣＤが"4"(停電)の場合

                    // 発生中警報有無 Ｍ系（停電）に"有り"を設定
                    responseBO.setKeihoTeimFlg(KeihoTeiMFlgConstants.FLAG_ON);

                } else if (udgenTrblNumSrchRsltBO.getKeihousbtCd() == KeihouSbtCdConstants.MN) {
                    // 警報種別ＣＤが"5"(ＭＮ)の場合

                    // 発生中警報有無 Ｍ系（ＭＮ）に"有り"を設定
                    responseBO.setKeihoMnmFlg(KeihoMnmFlgConstants.FLAG_ON);
                }

            } else if (udgenTrblNumSrchRsltBO.getMbFlg() == MbFlgConstants.BKUPRE) {
                // Ｍ系・簡易ＲＥ識別フラグが"1"(簡易ＲＥ)の場合

                if (udgenTrblNumSrchRsltBO.getKeihousbtCd() == KeihouSbtCdConstants.MJ) {
                    // 警報種別ＣＤが"2"(ＭＪ)の場合

                    // 発生中警報有無 Ｂ系（ＭＪ）に"有り"を設定
                    responseBO.setKeihoMjbFlg(KeihoMjbFlgConstants.FLAG_ON);

                } else if (udgenTrblNumSrchRsltBO.getKeihousbtCd() == KeihouSbtCdConstants.MN) {
                    // 警報種別ＣＤが"5"(ＭＮ)の場合

                    // 発生中警報有無 Ｂ系（ＭＮ）に"有り"を設定
                    responseBO.setKeihoMnbFlg(KeihoMnbFlgConstants.FLAG_ON);
                }
            }
        }

    }


    /**
     * <p>[概 要] システム警報試験要求情報電文を設定します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param requestBO システム警報試験実施依頼要求電文
     * @param bkupConnectExistInfoSrchRsltBO Ｂ系接続有無情報検索結果
     * @param bkupCommTrblUdgenChkNum Ｂ系通信異常発生中チェック結果・件数
     * @return システム警報試験要求情報電文
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private SystemAlarmTestReqInfoBO setSystemAlarmTestReqInfoBO(
                    DBConnection conn,
                    SystemAlarmTestActReqMsgBO requestBO,
                    BkupConnectExistInfoSrchRsltBO bkupConnectExistInfoSrchRsltBO,
                    int bkupCommTrblUdgenChkNum) throws SQLException {

        ServcntInfoBO servcntInfoBO = requestBO.getServcntInfoBO();
        InfoTransEquipInfoBO infoTransEquipInfoBO =
                                requestBO.getInfoTransEquipInfoBO();

        SystemAlarmTestReqInfoBO bo = new SystemAlarmTestReqInfoBO(requestBO);

        bo.setSenderFunctionId(FUNCTION_ID);
        bo.setSenderFunctionName(FUNCTION_NAME);

        bo.setSitenCd(servcntInfoBO.getSitenCd());
        bo.setSitenRid(servcntInfoBO.getSitenRid());
        bo.setEigyoCd(servcntInfoBO.getEigyoCd());
        bo.setEigyoRid(servcntInfoBO.getEigyoRid());
        bo.setScCd(servcntInfoBO.getScCd());
        bo.setScRid(servcntInfoBO.getScRid());
        bo.setCenterDivId(bkupConnectExistInfoSrchRsltBO.getCenterDivId());
        bo.setXferId(infoTransEquipInfoBO.getXferId());
        bo.setXferRid(infoTransEquipInfoBO.getXferRid());

        Calendar cal = Calendar.getInstance();
        Timestamp time = new Timestamp(cal.getTimeInMillis());

        bo.setSikenYokyuDt(time);
        bo.setBillId(infoTransEquipInfoBO.getBillId());
        bo.setBillRid(infoTransEquipInfoBO.getBillRid());
        bo.setSisnkaiBiCd(infoTransEquipInfoBO.getSisnkaiBiCd());
        bo.setSisnkaiBkRid(infoTransEquipInfoBO.getSisnkaiBiRid());
        bo.setFloorCd(infoTransEquipInfoBO.getFloorCd());
        bo.setFloorNm(infoTransEquipInfoBO.getFloorNm());
        bo.setSisnkaiSoCd(infoTransEquipInfoBO.getSisnkaiSoCd());
        bo.setSisnkaiSoRid(infoTransEquipInfoBO.getSisnkaiSoRid());
        bo.setSisnjgshCd(infoTransEquipInfoBO.getSisnjgshCd());
        bo.setSisnjgshRid(infoTransEquipInfoBO.getSisnjgshRid());
        bo.setKeihoSmjm(responseBO.getKeihoSmjmFlg());
        bo.setKeihoMjm(responseBO.getKeihoMjmFlg());
        bo.setKeihoTeim(responseBO.getKeihoTeimFlg());
        bo.setKeihoMnm(responseBO.getKeihoMnmFlg());
        bo.setKeihoMjb(responseBO.getKeihoMjbFlg());
        bo.setKeihoMnb(responseBO.getKeihoMnbFlg());
        bo.setUserkbnNm(requestBO.getUserkbnNm());
        if (bkupConnectExistInfoSrchRsltBO.getKannireId() == null
            && bkupConnectExistInfoSrchRsltBO.getOblineFlg() == OBLineFlgConstants.FLAG_ON) {
            // 旧Ｂ系接続有無が“１”（有り）かつ簡易ＲＥＩＤが未設定の場合
            // 旧Ｂ系接続を設定
            bo.setSikenkbCd(SikenKBCdConstants.OLD_BSYSTEM);
        } else if (bkupCommTrblUdgenChkNum > 0) {
            // Ｂ系通信異常件数＞０件の場合
            // 通信異常を設定
            bo.setSikenkbCd(SikenKBCdConstants.COMM_TROUBLE);
        } else {
            // 上記以外の場合（Ｂ系が無い場合）
            // ＭＪ／ＭＮ試験異常
            bo.setSikenkbCd(SikenKBCdConstants.MJ_MN);
        }

        // システム警報試験管理IDをシーケンスから取得
        bo.setSytskId(OracleSequenceGenerator.nextLongValue(conn, "A_SYTSK_ID_SEQ"));

        if (MHH.isDebug()) {
            MHH.debug("システム警報試験要求情報電文 [" + bo.toString() + "]");
        }

        return bo;
    }

    /**
     * <p>[概 要] システム警報試験をスキップするかどうかの判定を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param context コンテキスト
     * @param conn ＤＢコネクション
     * @param request システム警報試験実施依頼要求電文
     * @param bkupConnectExistInfoSrchRsltBO Ｂ系接続有無情報検索結果格納クラス
     * @throws EscapeBusinessComponentException 試験をスキップする場合
     * @throws SQLException 警報履歴情報の取得に失敗した場合
     */
    private void judgeSystemAlarmTestSkip(BusinessComponentContext context,
            DBConnection conn,
            SystemAlarmTestActReqMsgBO request,
            BkupConnectExistInfoSrchRsltBO bkupConnectExistInfoSrchRsltBO)
    throws EscapeBusinessComponentException, SQLException {

        if (request.isAlarmNoticeTestSkipFlg()) {
            // M/Bの警報通知があるREは試験をスキップするが選択されている場合

            // Ｍ系警報通知情報を取得
            List keihorMkei = getMKeiKeihorInfoGet(conn, request);

            if (!keihorMkei.isEmpty()) {

                KeihorInfoGetBO getBo = (KeihorInfoGetBO) keihorMkei.get(0);
                KeihorInfoBO bo = new KeihorInfoBO();

                bo.setHeHuFlg(getBo.getHeHuFlg());
                bo.setKhafuDt(new Date(getBo.getKhafuDt().getTime()));
                bo.setKeihodtSbt(getBo.getKeihodtSbt());
                bo.setKeihousbtNm(getBo.getKeihousbtNm());

                responseBO.setKeihorInfoMKei(bo);
            }

            if (bkupConnectExistInfoSrchRsltBO.getKannireId() != null) {
                // 簡易ＲＥＩＤが設定されている場合

                // Ｂ系警報通知情報を取得
                List keihorBkei = getBKeiKeihorInfoGet(conn, request);

                if (!keihorBkei.isEmpty()) {

                    KeihorInfoGetBO getBo = (KeihorInfoGetBO) keihorBkei.get(0);
                    KeihorInfoBO bo = new KeihorInfoBO();

                    bo.setHeHuFlg(getBo.getHeHuFlg());
                    bo.setKhafuDt(new Date(getBo.getKhafuDt().getTime()));
                    bo.setKeihodtSbt(getBo.getKeihodtSbt());
                    bo.setKeihousbtNm(getBo.getKeihousbtNm());

                    responseBO.setKeihorInfoBKei(bo);
                }

                if (!keihorMkei.isEmpty() && !keihorBkei.isEmpty()) {
                    // Ｍ系・Ｂ系ともにデータ有りの場合

                    // 処理結果（試験スキップ）を設定
                    responseBO.setProcessResult(AbstractSystemAlarmTestRequestMsgBO.RESULT_SKIP);
                    // 結果電文をコンポーネントコンテキストに格納
                    context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

                    throw new EscapeBusinessComponentException();
                }

            } else {
                // 簡易ＲＥＩＤが未設定の場合

                if (bkupConnectExistInfoSrchRsltBO.getOblineFlg() == OBLineFlgConstants.FLAG_ON) {
                    // 旧Ｂ系接続有無が "接続有り" の場合

                    // Ｍ系にデータ有り、かつ　TBSE-B警報通知有無が "有り" の場合
                    if (!keihorMkei.isEmpty() && request.isTbseBAlarmNoticeUm()) {

                        // 処理結果（試験スキップ）を設定
                        responseBO.setProcessResult(AbstractSystemAlarmTestRequestMsgBO.RESULT_SKIP);
                        // 結果電文をコンポーネントコンテキストに格納
                        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, responseBO);

                        throw new EscapeBusinessComponentException();
                    }
                }
            }
        }
    }

    /**
     * <p>[概 要] Ｍ系警報履歴情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param conn ＤＢコネクション
     * @param request システム警報試験実施依頼要求電文
     * @return Ｍ系警報履歴情報
     * @throws SQLException 警報履歴情報の取得に失敗した場合
     */
    private List getMKeiKeihorInfoGet(DBConnection conn, SystemAlarmTestActReqMsgBO request)
    throws SQLException {

        // 警報履歴情報取得条件格納クラス
        KeihorInfoGetBO bo = new KeihorInfoGetBO();

        bo.setXferId(request.getInfoTransEquipInfoBO().getXferId());
        bo.setSrchRangeDate(request.getYukoFromDate());

        MKeiKeihorInfoGetDAO getDao = new MKeiKeihorInfoGetDAO(request.getUserId());
        return (List) getDao.select(conn, bo);
    }

    /**
     * <p>[概 要] Ｂ系警報履歴情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2007/11/08 v3_1-56 追加</p>
     * @param conn ＤＢコネクション
     * @param request システム警報試験実施依頼要求電文
     * @return Ｂ系警報履歴情報
     * @throws SQLException 警報履歴情報の取得に失敗した場合
     */
    private List getBKeiKeihorInfoGet(DBConnection conn, SystemAlarmTestActReqMsgBO request)
    throws SQLException {

        // 警報履歴情報取得条件格納クラス
        KeihorInfoGetBO bo = new KeihorInfoGetBO();

        bo.setKanniReId(request.getInfoTransEquipInfoBO().getKanniReId());
        bo.setSrchRangeDate(request.getYukoFromDate());

        BKeiKeihorInfoGetDAO getDao = new BKeiKeihorInfoGetDAO(request.getUserId());
        return (List) getDao.select(conn, bo);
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
 * $Log: SystemAlarmTestActReqBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */