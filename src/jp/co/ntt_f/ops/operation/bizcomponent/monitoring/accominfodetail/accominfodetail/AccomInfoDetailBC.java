package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.accominfodetail.accominfodetail;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.OBLineFlgConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.ReSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.SotiIfCdConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.monitoring.accominfodetail.accominfodetail.AccomInfoDetailBO;
import jp.co.ntt_f.ops.message.cs.monitoring.accominfodetail.accominfodetail.AccomInfoDetailReqMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.accominfodetail.accominfodetail.AccomInfoDetailRsltMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 収容情報詳細ビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/07/26 CWK2-0023 MA 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田島 邦彦
 * @author 2006/07/26 原口 雅則 CWK2-0023 MA バグ修正
 *
 */
public class AccomInfoDetailBC extends AbstractOperationBusinessComponent {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: AccomInfoDetailBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "収容情報詳細ビジネスコンポーネント";

    /**
     * 該当データ無しの時の画面用のエラーメッセージＩＤです。
     */
    private static final String NODATA_ERROR = "CZ00106";

    /**
     * 該当データ無しの時のエラーメッセージＩＤです。
     */
    private static final String NODATA_ERROR_LOG = "LZ00108";

    /**
     * 該当データ無しの時の対象テーブル名です。
     */
    private static final String E_SOTI = "E_SOTI";

    /**
     * OPCの場合の代替文字です。
     */
    private static final String RES_OPC = "ＯＰＣ";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(AccomInfoDetailBC.class);

    /**
     * コネクションです。
     */
    private DBConnection conn;

    /**
     * センタ接続装置Ｅｎ検索判定フラグです。
     */
    private boolean bCenterFlag = false;

    /**
     * セルの背景色を識別するフラグです。
     */
    private static final int CELL_YELLOW = 1;

    /**
     * 編集キー装置ＩＤです。
     */
    private HashMap keySotiIdMap = new HashMap();

    /**
     * 区間情報（至）のビルＩＤ（自ビルのビルＩＤ）です。
     */
    private String keyItaSotiId = "";

    /**
     * センタ接続装置のＢ系装置情報です。
     */
    AccomInfoDetailBO bkupRECentData = null;

    /**
     * センタ接続装置のＢ系装置情報設定フラグです。
     */
    boolean bkupRECentDataFlag = false;

    /**
     * センタ接続装置のＢ系装置情報取得フラグです。
     */
    boolean bkupCentGetFlag = false;

    /**
     * 情報転送装置のＢ系装置情報です。
     */
    AccomInfoDetailBO bkupREXferData = null;

    /**
     * 情報転送装置ユニットのＢ系装置情報です。
     */
    AccomInfoDetailBO bkupREXferUnitData = null;

    /**
     * 情報転送装置ユニットのＢ系装置情報取得フラグです。
     */
    boolean bkupXferUnitGetFlag = false;

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public AccomInfoDetailBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     *  <p>[概 要] コンポーネントのメイン処理です。 </p>
     *  <p>[詳 細] 特にありません。</P>
     *  <p>[備 考] 特にありません。 </p>
     *  @param context 共有オブジェクト格納オブジェクト
     *  @throws BusinessComponentException 業務ロジック実行に失敗した場合
     *  @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws
                        BusinessComponentException, EscapeBusinessComponentException {
        try {
            // 要求電文の取得
            AccomInfoDetailReqMsgBO req = (AccomInfoDetailReqMsgBO) context
                .get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 結果電文を生成
            AccomInfoDetailRsltMsgBO rslt = new AccomInfoDetailRsltMsgBO(req);

            // コネクションの取得
            conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // ビルランク格納用MAP
            HashMap map = new HashMap();
            // ビルランク取得
            selectBillRank(map);

            // 監視装置格納用
            StringBuffer sbSotiId = new StringBuffer();
            // 区間情報
            if (MHH.isDebug()) {
                MHH.debug("区間情報作成開始");
                MHH.debug("区間情報（至）作成開始");
            }
            // 収容情報詳細検索条件格納BOの作成
            ReceptInfoBO xferUnitSelectBO = new ReceptInfoBO();
            // 区間情報（至）取得
            createItaSectionInfo(context,
                    req,
                    rslt,
                    map,
                    sbSotiId,
                    xferUnitSelectBO);
            if (MHH.isDebug()) {
                MHH.debug("区間情報（至）作成終了");
                MHH.debug("区間情報（自）作成開始");
            }
            // 収容情報詳細検索条件格納BOの作成
            createSelfSectionInfo(context,
                    req,
                    rslt,
                    map,
                    sbSotiId,
                    xferUnitSelectBO);
            if (MHH.isDebug()) {
                MHH.debug("区間情報（自）作成終了");
                MHH.debug("区間情報作成終了");
            }

            // 収容情報の上位装置ＩＤ取得
            if (MHH.isDebug()) {
                MHH.debug("収容情報の上位装置ＩＤ取得開始");
            }
            highRankDevice(context,
                    req,
                    rslt,
                    sbSotiId,
                    map);
            if (MHH.isDebug()) {
                MHH.debug("収容情報の上位装置ＩＤ取得終了");
            }

            // 区間情報(自)を取得
            AccomInfoDetailBO sectionInfoSelfBtnFlag = rslt.getAcInfoRsltHeaderBOhere();
            // 監視装置名称(共有)で区間情報(自)がOPCかどうか判定
            if (RES_OPC.equals(sectionInfoSelfBtnFlag.getMonitorEquipNm1())) {
              // 区間情報(自)がOPCなので通信状況確認ボタンフラグ設定
              rslt.setCommBtnFlag(true);
            }

            // 処理ステータスを結果電文へ格納
            rslt.setProcessResult(ProcessResultConstants.NORMAL);
            // 値を設定 クライアント側へ送信
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);
            if (MHH.isDebug()) {
                MHH.debug("取得情報を送信しました。");
            }

        } catch (SQLException sqlEx) {
            if (MHH.isDebug()) {
                MHH.debug("doMain:SQLException: " + sqlEx.toString());
            }
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("doMain:Exception: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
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
     * <p>[概 要] 区間情報（至）取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param map ビルランクオブジェクト格納オブジェクト
     * @param sbSotiId 監視装置ID
     * @param xferUnitSelectBO 収容情報詳細検索条件格納BO
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException SQL異常
     */
    private void createItaSectionInfo(BusinessComponentContext context,
            AccomInfoDetailReqMsgBO req,
            AccomInfoDetailRsltMsgBO rslt,
            HashMap map,
            StringBuffer sbSotiId,
            ReceptInfoBO xferUnitSelectBO)
        throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        // エラー時のメッセージ
        String [] strErrMessageValues = new String[2];

        ReceptInfoBO monEquipIdSet = new ReceptInfoBO();
        // ユーザIDを設定
        monEquipIdSet.setUserId(req.getUserId());

        // 画面から送信された監視装置IDを設定する
        monEquipIdSet.setSotiId(req.getSotiId());
        String sotiId = monEquipIdSet.getSotiId();

        if (MHH.isDebug()) {
            MHH.debug("監視装置ＩＤ(BC)=" + sotiId);
            MHH.debug("monEquipIdSet =" + monEquipIdSet.toString());
        }
        // 監視装置ＩＤを、収容情報の上位装置ＩＤ取得処理のために設定
        sbSotiId.append(sotiId);
        // 監視装置En,センタ接続装置En,情報転送装置En,情報転送装置ユニットEn,簡易ＲＥEn
        // 設置フロアEn, ビルEn, 資産管理会社Enを検索し区間情報（至）を取得
        AccomInfoDetailMonitorEquipDAO sotiSelDao = new AccomInfoDetailMonitorEquipDAO();

        strErrMessageValues[0] = E_SOTI;
        strErrMessageValues[1] = sotiId;

        // 区間情報（至）取得
        List sotiList = (List)sotiSelDao.select(conn, monEquipIdSet);
        int resSotiCnt = sotiList.size();
        if (MHH.isDebug()) {
            MHH.debug("区間情報（至）:件数 =" + resSotiCnt);
        }
        if (resSotiCnt < 1) {
            if (MHH.isDebug()) {
                MHH.debug("区間情報（至）:DATA Not FOUNT");
                MHH.debug("エラー情報を結果電文へ格納:start ");
            }
            errMsgWrite(context,
                    req,
                    rslt,
                    strErrMessageValues);
            throw new BusinessComponentException("区間情報（至）:件数0件");
        }

        // 区間情報（至）から値を取得
        AccomInfoDetailBO sectionInfoIta = (AccomInfoDetailBO)sotiList.get(0);
        // 区間情報（至）からビルＩＤを取得
        keyItaSotiId = sectionInfoIta.getBillId();
        // 区間情報（至）にビルランクの設定
        String getItaKey = Integer.toString(sectionInfoIta.getBilRankCd());
        String sisnkaiItaCd = getValueBillRank(getItaKey, map);
        // ビルランクの設定
        sectionInfoIta.setBilRank(sisnkaiItaCd);
        // 区間情報(至)を返答用ＢＯに格納
        rslt.setAcInfoRsltHeaderBOover(sectionInfoIta);
        if (MHH.isDebug()) {
            MHH.debug("区間情報（至）sectionInfoIta =" + sectionInfoIta.toString());
        }
    }

    /**
     * <p>[概 要] エラー情報出力処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param strErrMessageValues エラーメッセージ
     */
    private void errMsgWrite(BusinessComponentContext context,
            AccomInfoDetailReqMsgBO req,
            AccomInfoDetailRsltMsgBO rslt,
            String [] strErrMessageValues) {
        // ログ出力
        ErrorLogHelper logHelper = new ErrorLogHelper();
        logHelper.setExecutorName(FUNCTION_NAME);
        logHelper.setUserId(req.getUserId());
        logHelper.setMessageId(NODATA_ERROR_LOG);
        logHelper.setMessageValues(strErrMessageValues);
        logHelper.writeLog();
        // エラー情報を結果電文へ格納
        rslt.setDialogMessageId(NODATA_ERROR);
        rslt.setDialogMessage(MessageHandlerUtil.getMessage(NODATA_ERROR));
        rslt.setProcessResult(ProcessResultConstants.ERROR);
        // 結果電文をコンポーネントコンテキストに格納
        context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);
        if (MHH.isDebug()) {
            MHH.debug("エラー情報を結果電文へ格納:end ");
        }
    }

    /**
     * <p>[概 要] 区間情報(自)取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param map ビルランクオブジェクト格納オブジェクト
     * @param sbSotiId 監視装置ID
     * @param xferUnitSelectBO 収容情報詳細検索条件格納BO
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException SQL異常
     */
    private void createSelfSectionInfo(BusinessComponentContext context,
            AccomInfoDetailReqMsgBO req,
            AccomInfoDetailRsltMsgBO rslt,
            HashMap map,
            StringBuffer sbSotiId,
            ReceptInfoBO xferUnitSelectBO)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
        try {
            // IPアドレスデフォルト値(空文字)設定
            rslt.setIpAddress("");
            // 区間情報(至)を返答用BOから取得
            AccomInfoDetailBO sectionInfoIta = rslt.getAcInfoRsltHeaderBOover();
            // 区間情報（自）返答用BO
            AccomInfoDetailBO sectionInfoSelf = new AccomInfoDetailBO();
            // 検索用にユーザIDを設定
            xferUnitSelectBO.setUserId(req.getUserId());
            // 検索用にセンタ接続装置ＩＤを区間情報(至)から設定
            xferUnitSelectBO.setCenterConEquipId(sectionInfoIta.getCenterConEquipId());
            // 検索用に情報転送装置IDを区間情報(至)から設定
            xferUnitSelectBO.setInfoTransEquipId(sectionInfoIta.getInfoTransEquipId());
            // 検索用に情報転送装置ユニットIDを区間情報(至)から設定
            xferUnitSelectBO.setInfoTransEquipUnitId(sectionInfoIta.getInfoTransEquipUnitId());
            // En識別IDを区間情報(至)から設定
            xferUnitSelectBO.setEnDistingId(sectionInfoIta.getEnDistingId());
            // センタ接続装置IDないしは情報転送装置ID
            // ないしは情報転送装置ユニットIDが設定されているので判定
            if (MHH.isDebug()) {
                MHH.debug("データ検索用情報：" + xferUnitSelectBO.toString());
                MHH.debug("データ判定用情報：sectionInfoIta.getEnDistingId() = " + sectionInfoIta.getEnDistingId());
                MHH.debug("データ判定用情報：sectionInfoIta.getSotiIFCD() = " + sectionInfoIta.getSotiIFCD());
            }
            // データを取得したＥｎを判定
            // センタ接続装置、簡易ＲＥ、監視装置でかつ設備Ｉ／Ｆ種別が４のとき
            if (sectionInfoIta.getEnDistingId() == ReceptInfoBO.ID_CENT
                    || sectionInfoIta.getEnDistingId() == ReceptInfoBO.ID_KANNIRE
                    || (sectionInfoIta.getEnDistingId() == ReceptInfoBO.ID_MONITOR
                            && sectionInfoIta.getSotiIFCD() == SotiIfCdConstants.SNMP)
                    ) {
                if (MHH.isDebug()) {
                    MHH.debug("最上位装置は" + RES_OPC + "です。");
                }
                // 区間情報にＯＰＣ設定
                sectionInfoSelf = accomInfoOPC();
                // IPアドレス設定
                rslt.setIpAddress(sectionInfoIta.getIpAddress());
                // センタ接続装置Ｅｎ検索判定フラグをＯＮに設定
                bCenterFlag = true;
            // 情報転送装置ユニットIDが設定されていたとき
            } else if (xferUnitSelectBO.getInfoTransEquipUnitId() != null) {
                if (MHH.isDebug()) {
                    MHH.debug("情報転送装置ユニットIDで情報転送装置ユニットEnを検索:");
                }
                // 情報転送装置ユニットIDで情報転送装置ユニットEnを検索
                AccomInfoDetailXferUnitDAO exUniSelDao = new AccomInfoDetailXferUnitDAO();
                List exferUniList = (List)exUniSelDao.select(conn, xferUnitSelectBO);
                sectionInfoSelf = (AccomInfoDetailBO)exferUniList.get(0);
            // 情報転送装置IDが設定されていたとき
            } else if (xferUnitSelectBO.getInfoTransEquipId() != null) {
                if (MHH.isDebug()) {
                    MHH.debug("情報転送装置IDで情報転送装置Enを検索");
                }
                // 情報転送装置ＩＤで情報転送装置Enを検索
                AccomInfoDetailXferDAO exSelDao = new AccomInfoDetailXferDAO();
                List exferList = (List)exSelDao.select(conn, xferUnitSelectBO);
                sectionInfoSelf = (AccomInfoDetailBO)exferList.get(0);

                // 情報転送装置Enの結果件数を取得
                int resXferCnt = exferList.size();
                if (MHH.isDebug()) {
                    MHH.debug("情報転送装置En:区間情報(自)データ resXferCnt = " + resXferCnt);
                    MHH.debug("ＲＥ種別CD：" + sectionInfoSelf.getReKindCd());
                }
                if (resXferCnt > 0 && sectionInfoSelf.getReKindCd() == ReSbtCdConstants.TEMP_RE) {
                    // ＲＥ種別CDが仮想ＲＥのためセンタ接続装置ＩＤでセンタ接続装置を検索
                    if (MHH.isDebug()) {
                        MHH.debug("仮想ＲＥ:センタ接続装置ＩＤでセンタ接続装置を検索");
                    }
                    // 情報転送装置Enで取得したセンタ接続装置ＩＤでセンタ接続装置を検索
                    xferUnitSelectBO.setCenterConEquipId(sectionInfoSelf.getCenterConEquipId());
                    AccomInfoDetailCenterDivDAO ecReSelDao = new AccomInfoDetailCenterDivDAO();
                    List ecReList = (List)ecReSelDao.select(conn, xferUnitSelectBO);

                    // センタ接続装置Enの結果件数を取得
                    int resEcReCnt = ecReList.size();
                    if (MHH.isDebug()) {
                        MHH.debug("仮想ＲＥ:区間情報(自)データ resEcCnt = " + resEcReCnt);
                    }
                    if (resEcReCnt > 0) {
                        // 区間情報(自)にセンタ接続装置Enの結果を格納
                        sectionInfoSelf = (AccomInfoDetailBO)ecReList.get(0);
                        // IPアドレス設定
                        rslt.setIpAddress(sectionInfoSelf.getIpAddress());
                        // センタ接続装置Ｅｎ検索判定フラグをＯＮに設定
                        bCenterFlag = true;
                    } else {
                        if (MHH.isDebug()) {
                            MHH.debug("仮想ＲＥ:区間情報(自)データ0件");
                        }
                        // データ0件時の区間情報(自)データを作成
                        sectionInfoSelf = accomInfoZero();
                    }
                }
            // センタ接続装置IDが設定されていたとき
            } else if (xferUnitSelectBO.getCenterConEquipId() != null) {
                if (MHH.isDebug()) {
                    MHH.debug("センタ接続装置ＩＤでセンタ接続装置を検索");
                }
                // センタ接続装置ＩＤでセンタ接続装置を検索
                AccomInfoDetailCenterDivDAO ecSelDao = new AccomInfoDetailCenterDivDAO();
                List ecList = (List)ecSelDao.select(conn, xferUnitSelectBO);

                // センタ接続装置Enの結果件数を取得
                int resEcCnt = ecList.size();
                if (MHH.isDebug()) {
                    MHH.debug("センタ接続装置:区間情報(自)データ resEcCnt = " + resEcCnt);
                }
                if (resEcCnt > 0) {
                    // 区間情報(自)にセンタ接続装置Enの結果を格納
                    sectionInfoSelf = (AccomInfoDetailBO)ecList.get(0);
                    // IPアドレス設定
                    rslt.setIpAddress(sectionInfoSelf.getIpAddress());
                    // センタ接続装置Ｅｎ検索判定フラグをＯＮに設定
                    bCenterFlag = true;
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("センタ接続装置:区間情報(自)データ0件");
                    }
                    // データ0件時の区間情報(自)データを作成
                    sectionInfoSelf = accomInfoZero();
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("センタ接続装置ID(null)情報転送装置ID(null)情報転送装置ユニットID(null):区間情報(自)データ0件");
                }
                // データ0件時の区間情報(自)データを作成
                sectionInfoSelf = accomInfoZero();
            }
            if (MHH.isDebug()) {
                MHH.debug("区間情報(自) =" + sectionInfoSelf.toString());
            }
            // ビルランクの設定
            String getKeySelf = Integer.toString(sectionInfoSelf.getBilRankCd());
            String sisnkaiSelfCd = getValueBillRank(getKeySelf, map);
            // ビルランクの設定
            sectionInfoSelf.setBilRank(sisnkaiSelfCd);
            // 区間情報(自)を返答用BOに格納
            rslt.setAcInfoRsltHeaderBOhere(sectionInfoSelf);
        } catch (SQLException sqlEx) {
            if (MHH.isDebug()) {
                MHH.debug("doMain:SQLException: " + sqlEx.toString());
            }
            throw sqlEx;
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("doMain:Exception: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 区間情報（至）から対象設備一覧先頭行取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param map ビルランクオブジェクト格納オブジェクト
     * @param sbSotiId 監視装置ID
     * @param processNum 処理番号
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException SQL異常
     * @return 対象設備一覧
     */
    private AccomInfoDetailBO createforAccomInfoTop(BusinessComponentContext context,
            AccomInfoDetailReqMsgBO req,
            AccomInfoDetailRsltMsgBO rslt,
            HashMap map,
            StringBuffer sbSotiId,
            int processNum)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
        if (MHH.isDebug()) {
            MHH.debug("区間情報（至）から対象設備一覧先頭行取得作成開始");
        }
        // 対象設備一覧先頭行
        AccomInfoDetailBO accomInfoTop = null;
        try {
            // 編集キー装置ＩＤ設定
            keySotiIdMap.put(StringUtil.rtrim(req.getSotiId()),
                    req.getSotiId());
            // 区間情報(至)を返答用BOから取得
            AccomInfoDetailBO sectionInfoIta = rslt.getAcInfoRsltHeaderBOover();
            ReceptInfoBO accomInfoTopSelectBO = new ReceptInfoBO();
            // 検索用にユーザIDを設定
            accomInfoTopSelectBO.setUserId(req.getUserId());
            // 検索用にセンタ接続装置ＩＤを区間情報(至)から設定
            accomInfoTopSelectBO.setCenterConEquipId(sectionInfoIta.getCenterConEquipId());
            // 検索用に情報転送装置IDを区間情報(至)から設定
            accomInfoTopSelectBO.setInfoTransEquipId(sectionInfoIta.getInfoTransEquipId());
            // 検索用に情報転送装置ユニットIDを区間情報(至)から設定
            accomInfoTopSelectBO.setInfoTransEquipUnitId(sectionInfoIta.getInfoTransEquipUnitId());
            // En識別IDを区間情報(至)から設定
            accomInfoTopSelectBO.setEnDistingId(sectionInfoIta.getEnDistingId());
            // センタ接続装置IDないしは情報転送装置ID
            // ないしは情報転送装置ユニットIDが設定されているので判定
            if (MHH.isDebug()) {
                MHH.debug("データ検索用情報：" + accomInfoTopSelectBO.toString());
                MHH.debug("データ判定用情報：sectionInfoIta.getEnDistingId() = " + sectionInfoIta.getEnDistingId());
                MHH.debug("データ判定用情報：sectionInfoIta.getSotiIFCD() = " + sectionInfoIta.getSotiIFCD());
            }
            // データを取得したＥｎを判定
            // センタ接続装置、簡易ＲＥ、監視装置でかつ設備Ｉ／Ｆ種別が４のとき
            if (sectionInfoIta.getEnDistingId() == ReceptInfoBO.ID_CENT
                    || sectionInfoIta.getEnDistingId() == ReceptInfoBO.ID_KANNIRE
                    || (sectionInfoIta.getEnDistingId() == ReceptInfoBO.ID_MONITOR
                            && sectionInfoIta.getSotiIFCD() == SotiIfCdConstants.SNMP)) {
                // 簡易ＲＥ、監視装置でかつ設備Ｉ／Ｆ種別が４のとき
                if (sectionInfoIta.getEnDistingId() == ReceptInfoBO.ID_KANNIRE
                        || (sectionInfoIta.getEnDistingId() == ReceptInfoBO.ID_MONITOR
                                && sectionInfoIta.getSotiIFCD() == SotiIfCdConstants.SNMP)
                        ) {
                    if (MHH.isDebug()) {
                        MHH.debug("対象設備一覧先頭行は簡易ＲＥ、監視装置でかつ設備Ｉ／Ｆ種別が４の装置です。");
                    }
                    // 対象設備一覧に自装置を設定
                    accomInfoTop = createAccomInfoTopSnmpSiru(
                            context,
                            req,
                            map,
                            sbSotiId,
                            sectionInfoIta);
                } else {
                    if (MHH.isDebug()) {
                        MHH.debug("対象設備一覧先頭行はセンタ接続装置(En)です。");
                    }
                    // 対象設備一覧に自装置を設定するための処理の呼出し
                    accomInfoTop = createAccomInfoTopCent(
                            context,
                            req,
                            map,
                            sbSotiId,
                            sectionInfoIta);
                }

            // 情報転送装置ユニットIDが設定されていたとき
            } else if (processNum == ReceptInfoBO.ID_XFERUNIT) {
                if (MHH.isDebug()) {
                    MHH.debug("対象設備一覧先頭行は情報転送装置ユニットです。");
                }
                accomInfoTop = createAccomInfoTopUnitSoti(
                        context,
                        req,
                        map,
                        sbSotiId,
                        ReceptInfoBO.ID_XFERUNIT,
                        sectionInfoIta);

            // 情報転送装置IDが設定されていたとき
            } else if (processNum == ReceptInfoBO.ID_XFER) {
                if (MHH.isDebug()) {
                    MHH.debug("対象設備一覧先頭行は情報転送装置です。");
                }
                // 対象設備一覧に自装置を設定するための処理の呼出し
                accomInfoTop = createAccomInfoTopXfer(
                        context,
                        req,
                        map,
                        sbSotiId,
                        sectionInfoIta);

            // センタ接続装置IDが設定されていたとき
            } else if (processNum == ReceptInfoBO.ID_CENT) {
                if (MHH.isDebug()) {
                    MHH.debug("対象設備一覧先頭行はセンタ接続装置です。");
                }
                // 対象設備一覧に自装置を設定するための処理の呼出し
                accomInfoTop = createAccomInfoTopCent(
                        context,
                        req,
                        map,
                        sbSotiId,
                        sectionInfoIta);
            } else { // processNum == ReceptInfoBO.ID_MONITOR
                if (MHH.isDebug()) {
                    MHH.debug("対象設備一覧先頭行は監視装置です。");
                }
                // 対象設備一覧に自装置を設定するための処理の呼出し
                accomInfoTop = createAccomInfoTopUnitSoti(
                        context,
                        req,
                        map,
                        sbSotiId,
                        ReceptInfoBO.ID_MONITOR,
                        sectionInfoIta);
                // セルの背景色識別
                accomInfoTop.setCellColor(CELL_YELLOW);
            }
        } catch (SQLException sqlEx) {
            if (MHH.isDebug()) {
                MHH.debug("doMain:SQLException: " + sqlEx.toString());
            }
            throw sqlEx;
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("doMain:Exception: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug("区間情報（至）から対象設備一覧先頭行取得作成終了");
        }
        return accomInfoTop;
    }

    /**
     * <p>[概 要] 区間情報（至）の対象設備一覧設定共通処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sectionInfoIta 区間情報(至)
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException SQL異常
     * @return 区間情報（至）の対象設備一覧設定共通項目設定オブジェクト
     */
    private AccomInfoDetailBO createAccomInfoTopComm(
            AccomInfoDetailBO sectionInfoIta)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
        AccomInfoDetailBO accomInfoTopWk = new AccomInfoDetailBO();
        // 監視装置名称(共有)
        accomInfoTopWk.setMonitorEquipNm1(sectionInfoIta.getMonitorEquipNm1());
        // 監視装置名称(個別)
        accomInfoTopWk.setMonitorEquipNm2(sectionInfoIta.getMonitorEquipNm2());
        // 設置フロア名称
        accomInfoTopWk.setFloorNm(sectionInfoIta.getFloorNm());
        // ビル名称
        accomInfoTopWk.setBilNm(sectionInfoIta.getBilNm());
        // 資産管理会社名称(設備)
        accomInfoTopWk.setAsstManageNmEquip(sectionInfoIta.getAsstManageNmEquip());
        // 資産管理会社名称(ビル)
        accomInfoTopWk.setAsstManageNmBill(sectionInfoIta.getAsstManageNmBill());
        // ビルランクの設定
        accomInfoTopWk.setBilRank(sectionInfoIta.getBilRank());
        // ビルランクCDの設定
        accomInfoTopWk.setBilRankCd(sectionInfoIta.getBilRankCd());
        // 号器
        accomInfoTopWk.setNum(sectionInfoIta.getNum());

        return accomInfoTopWk;
    }

    /**
     * <p>[概 要] 情報転送装置の場合の区間情報（至）の対象設備一覧設定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param map ビルランクオブジェクト格納オブジェクト
     * @param sbSotiId 監視装置ID
     * @param sectionInfoIta 区間情報(至)
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException SQL異常
     * @return 対象設備一覧
     */
    private AccomInfoDetailBO createAccomInfoTopXfer(
            BusinessComponentContext context,
            AccomInfoDetailReqMsgBO req,
            HashMap map,
            StringBuffer sbSotiId,
            AccomInfoDetailBO sectionInfoIta)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
        AccomInfoDetailBO accomInfoTop = createAccomInfoTopComm(sectionInfoIta);
        // Ｂ系装置情報は既に取得済み
        // 監視装置名称(共有)
        accomInfoTop.setMonitorEquipNm1Bkup(bkupREXferData.getMonitorEquipNm1Bkup());
        // 監視装置名称(個別)
        accomInfoTop.setMonitorEquipNm2Bkup(bkupREXferData.getMonitorEquipNm2Bkup());
        // 設置フロア名称
        accomInfoTop.setFloorNmBkup(bkupREXferData.getFloorNmBkup());
        // ビル名称
        accomInfoTop.setBilNmBkup(bkupREXferData.getBilNmBkup());
        // ビルランク
        accomInfoTop.setBilRankBkup(bkupREXferData.getBilRankBkup());
        // 号器
        accomInfoTop.setNumBkup(bkupREXferData.getNumBkup());

        return accomInfoTop;
    }

    /**
     * <p>[概 要] センタ接続装置の場合の区間情報（至）の対象設備一覧設定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param map ビルランクオブジェクト格納オブジェクト
     * @param sbSotiId 監視装置ID
     * @param sectionInfoIta 区間情報(至)
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException SQL異常
     * @return 対象設備一覧
     */
    private AccomInfoDetailBO createAccomInfoTopCent(
            BusinessComponentContext context,
            AccomInfoDetailReqMsgBO req,
            HashMap map,
            StringBuffer sbSotiId,
            AccomInfoDetailBO sectionInfoIta)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
        AccomInfoDetailBO accomInfoTop = createAccomInfoTopComm(sectionInfoIta);
        AccomInfoDetailBO bkupREData = null;
        // Ｂ系装置情報
        if (bkupRECentDataFlag) {
            // 既に取得済み
            bkupREData = bkupRECentData;
        } else if (bkupCentGetFlag) {
            // 収容情報詳細検索条件格納BOの作成
            ReceptInfoBO receptInfoBO = new ReceptInfoBO();
            // 監視装置ＩＤを設定
            receptInfoBO.setInfoTransEquipId(sbSotiId.toString());
            // ユーザIDを設定
            receptInfoBO.setUserId(req.getUserId());
            // 簡易REデータ取得
            List bkupREList = selectBkupXferGet(
                    req,
                    receptInfoBO,
                    map);
            bkupREData = (AccomInfoDetailBO)bkupREList.get(0);
            if (MHH.isDebug()) {
                MHH.debug("情報転送装置→簡易REデータ:bkupREData = " + bkupREData.toString());
            }
        } else {
            // 空データのＢ系装置情報を設定
            bkupREData = accomInfoBillMinusBkup();
        }
        // 監視装置名称(共有)
        accomInfoTop.setMonitorEquipNm1Bkup(bkupREData.getMonitorEquipNm1Bkup());
        // 監視装置名称(個別)
        accomInfoTop.setMonitorEquipNm2Bkup(bkupREData.getMonitorEquipNm2Bkup());
        // 設置フロア名称
        accomInfoTop.setFloorNmBkup(bkupREData.getFloorNmBkup());
        // ビル名称
        accomInfoTop.setBilNmBkup(bkupREData.getBilNmBkup());
        // ビルランク
        accomInfoTop.setBilRankBkup(bkupREData.getBilRankBkup());
        // 号器
        accomInfoTop.setNumBkup(bkupREData.getNumBkup());

        return accomInfoTop;
    }

    /**
     * <p>[概 要] 情報転送装置ユニット、監視装置の場合の区間情報（至）の対象設備一覧設定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param map ビルランクオブジェクト格納オブジェクト
     * @param sbSotiId 監視装置ID
     * @param enDistingId En判定用オブジェクト
     * @param sectionInfoIta 区間情報(至)
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException SQL異常
     * @return 対象設備一覧
     */
    private AccomInfoDetailBO createAccomInfoTopUnitSoti(
            BusinessComponentContext context,
            AccomInfoDetailReqMsgBO req,
            HashMap map,
            StringBuffer sbSotiId,
            int enDistingId,
            AccomInfoDetailBO sectionInfoIta)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
        AccomInfoDetailBO accomInfoTop = createAccomInfoTopComm(sectionInfoIta);
        // Ｂ系装置情報を設定
        ReceptInfoBO receptInfoBO = new ReceptInfoBO();
        receptInfoBO.setSotiId(sbSotiId.toString());
        receptInfoBO.setInfoTransEquipUnitId(sbSotiId.toString());
        AccomInfoDetailBO dataBkup = null;
        if (enDistingId == ReceptInfoBO.ID_XFERUNIT) {
            if (bkupXferUnitGetFlag) {
                // 情報転送装置ユニットの場合で既に取得済み
                dataBkup = bkupREXferUnitData;
            } else {
                // 未取得の場合は取得を行なう
                dataBkup = accomInfoUnitBkup(req,
                        receptInfoBO,
                        enDistingId,
                        map);
            }
        } else {
            // 監視装置の場合取得を行なう
            dataBkup = accomInfoUnitBkup(req,
                    receptInfoBO,
                    enDistingId,
                    map);
        }
        // 監視装置名称(共有)
        accomInfoTop.setMonitorEquipNm1Bkup(dataBkup.getMonitorEquipNm1Bkup());
        // 監視装置名称(個別)
        accomInfoTop.setMonitorEquipNm2Bkup(dataBkup.getMonitorEquipNm2Bkup());
        // 設置フロア名称
        accomInfoTop.setFloorNmBkup(dataBkup.getFloorNmBkup());
        // ビル名称
        accomInfoTop.setBilNmBkup(dataBkup.getBilNmBkup());
        // ビルランク
        accomInfoTop.setBilRankBkup(dataBkup.getBilRankBkup());
        // 号器
        accomInfoTop.setNumBkup(dataBkup.getNumBkup());

        return accomInfoTop;
    }

    /**
     * <p>[概 要] ＳＮＭＰ、ＳＩＲＵの場合の区間情報（至）の対象設備一覧設定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param map ビルランクオブジェクト格納オブジェクト
     * @param sbSotiId 監視装置ID
     * @param sectionInfoIta 区間情報(至)
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException SQL異常
     * @return 対象設備一覧
     */
    private AccomInfoDetailBO createAccomInfoTopSnmpSiru(
            BusinessComponentContext context,
            AccomInfoDetailReqMsgBO req,
            HashMap map,
            StringBuffer sbSotiId,
            AccomInfoDetailBO sectionInfoIta)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
        AccomInfoDetailBO accomInfoTop = createAccomInfoTopComm(sectionInfoIta);
        // セルの背景色識別
        accomInfoTop.setCellColor(CELL_YELLOW);

        // 簡易ＲＥのとき
        if (sectionInfoIta.getEnDistingId() == ReceptInfoBO.ID_KANNIRE) {
            // 収容情報詳細検索条件格納BOの作成
            ReceptInfoBO receptInfoBO = new ReceptInfoBO();
            // 監視装置ＩＤを設定
            receptInfoBO.setInfoTransEquipId(sbSotiId.toString());
            // ユーザIDを設定
            receptInfoBO.setUserId(req.getUserId());
            // 簡易REデータ取得
            List bkupREList = selectBkupXferGet(
                    req,
                    receptInfoBO,
                    map);
            AccomInfoDetailBO bkupREData = (AccomInfoDetailBO)bkupREList.get(0);
            if (MHH.isDebug()) {
                MHH.debug("情報転送装置→簡易REデータ:bkupREData = " + bkupREData.toString());
            }
            // 監視装置名称(共有)
            accomInfoTop.setMonitorEquipNm1Bkup(bkupREData.getMonitorEquipNm1Bkup());
            // 監視装置名称(個別)
            accomInfoTop.setMonitorEquipNm2Bkup(bkupREData.getMonitorEquipNm2Bkup());
            // 設置フロア名称
            accomInfoTop.setFloorNmBkup(bkupREData.getFloorNmBkup());
            // ビル名称
            accomInfoTop.setBilNmBkup(bkupREData.getBilNmBkup());
            // ビルランク
            accomInfoTop.setBilRankBkup(bkupREData.getBilRankBkup());
            // 号器
            accomInfoTop.setNumBkup(bkupREData.getNumBkup());
        } else {
            //監視装置でかつ設備Ｉ／Ｆ種別が４のとき
            // Ｂ系装置情報を設定
            List bkupSnmpList = selectBkupSnmpGet(
                    req,
                    sbSotiId,
                    map);
            AccomInfoDetailBO bkupSnmpData = (AccomInfoDetailBO)bkupSnmpList.get(0);
            if (MHH.isDebug()) {
                MHH.debug("ＳＮＭＰ,ＳＩＲＵ→簡易REデータ:bkupREData = " + bkupSnmpData.toString());
            }
            AccomInfoDetailBO dataSnmpBkup = (AccomInfoDetailBO)bkupSnmpList.get(0);
            // 監視装置名称(共有)
            accomInfoTop.setMonitorEquipNm1Bkup(dataSnmpBkup.getMonitorEquipNm1Bkup());
            // 監視装置名称(個別)
            accomInfoTop.setMonitorEquipNm2Bkup(dataSnmpBkup.getMonitorEquipNm2Bkup());
            // 設置フロア名称
            accomInfoTop.setFloorNmBkup(dataSnmpBkup.getFloorNmBkup());
            // ビル名称
            accomInfoTop.setBilNmBkup(dataSnmpBkup.getBilNmBkup());
            // ビルランク
            accomInfoTop.setBilRankBkup(dataSnmpBkup.getBilRankBkup());
            // 号器
            accomInfoTop.setNumBkup(dataSnmpBkup.getNumBkup());
        }

        return accomInfoTop;
    }

    /**
     * <p>[概 要] 区間情報(自)空データ設定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 区間情報(自)空データ設定値
     */
    private AccomInfoDetailBO accomInfoZero() {
        AccomInfoDetailBO accomInfoZeroSet = new AccomInfoDetailBO();

        // 監視装置名称(共有)
        accomInfoZeroSet.setMonitorEquipNm1(StringUtil.rightPadding(
                PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 30));
        // 監視装置名称(個別)
        accomInfoZeroSet.setMonitorEquipNm2(PaddingCharConstants.DOUBLE_HYPHEN);
        // 設置フロア名称
        accomInfoZeroSet.setFloorNm(StringUtil.rightPadding(
                PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10));
        // ビル名称
        accomInfoZeroSet.setBilNm(StringUtil.rightPadding(
                PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 24));
        // 資産管理会社名称(設備)
        accomInfoZeroSet.setAsstManageNmEquip(StringUtil.rightPadding(
                PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40));
        // 資産管理会社名称(ビル)
        accomInfoZeroSet.setAsstManageNmBill(StringUtil.rightPadding(
                PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40));
        // ビルランクの設定
        accomInfoZeroSet.setBilRank(PaddingCharConstants.DOUBLE_QUEST);
        // ビルランクCDの設定
        accomInfoZeroSet.setBilRankCd(NullValueConstants.INT_NULL);
        // 号器
        accomInfoZeroSet.setNum(NullValueConstants.INT_NULL);

        return accomInfoZeroSet;
    }

    /**
     * <p>[概 要] 区間情報ＯＰＣ設定処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 区間情報ＯＰＣデータ設定値
     */
    private AccomInfoDetailBO accomInfoOPC() {
        AccomInfoDetailBO accomInfoOPCSet = new AccomInfoDetailBO();

        // 監視装置名称(共有)
        accomInfoOPCSet.setMonitorEquipNm1(RES_OPC);
        // 監視装置名称(個別)
        accomInfoOPCSet.setMonitorEquipNm2(PaddingCharConstants.DOUBLE_HYPHEN);
        // 設置フロア名称
        accomInfoOPCSet.setFloorNm(PaddingCharConstants.DOUBLE_HYPHEN);
        // ビル名称
        accomInfoOPCSet.setBilNm(PaddingCharConstants.DOUBLE_HYPHEN);
        // 資産管理会社名称(設備)
        accomInfoOPCSet.setAsstManageNmEquip(PaddingCharConstants.DOUBLE_HYPHEN);
        // 資産管理会社名称(ビル)
        accomInfoOPCSet.setAsstManageNmBill(PaddingCharConstants.DOUBLE_HYPHEN);
        // ビルランクの設定
        accomInfoOPCSet.setBilRank(PaddingCharConstants.DOUBLE_QUEST);

        return accomInfoOPCSet;
    }

    /**
     * <p>[概 要] 収容情報の上位装置ＩＤ取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param sbSotiId 監視装置ID
     * @param map ビルランクオブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException SQL異常
     */
    private void highRankDevice(BusinessComponentContext context,
            AccomInfoDetailReqMsgBO req,
            AccomInfoDetailRsltMsgBO rslt,
            StringBuffer sbSotiId,
            HashMap map)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
        try {
            // 処理番号
            int processNum;
            // 収容情報詳細検索
            AccomInfoDetailDivergeDAO eaDivSelDao = new AccomInfoDetailDivergeDAO();
            // 収容情報詳細検索条件格納BOの作成
            ReceptInfoBO receptInfoBO = new ReceptInfoBO();
            // 監視装置ＩＤを次処理に設定
            receptInfoBO.setSotiId(sbSotiId.toString());
            // ユーザIDを設定
            receptInfoBO.setUserId(req.getUserId());
            // センタ接続装置、情報転送装置、情報転送装置ユニット判定
            List eaDivList = (List)eaDivSelDao.select(conn, receptInfoBO);
            // センタ接続装置
            int resCentCnt = ((Integer)eaDivList.get(0)).intValue();
            // 情報転送装置
            int resXferCnt = ((Integer)eaDivList.get(1)).intValue();
            // 情報転送装置ユニット
            int resXferUnitCnt = ((Integer)eaDivList.get(2)).intValue();
            // 簡易ＲＥ
            int resRECnt = ((Integer)eaDivList.get(4)).intValue();
            // 収容情報返答用BO
            List mainUnitData = new ArrayList();
            // 収容情報編集返答用BO
            List lstUnitData = new ArrayList();
            if (MHH.isDebug()) {
                MHH.debug("センタ接続装置、情報転送装置、情報転送装置ユニット、監視装置、簡易ＲＥ判定:" + eaDivList.toString());
            }
            if (resCentCnt > 0) {
                // センタ接続装置
                receptInfoBO.setSotiDistingId(ReceptInfoBO.ID_CENT);
                receptInfoBO.setCenterConEquipId(sbSotiId.toString());
                receptInfoBO.setEnDistingIdBkup(true);
                if (MHH.isDebug()) {
                    MHH.debug("最上位装置はセンタ接続装置です。");
                }
                // センタ接続装置Ｅｎ検索したかどうかを判定
                String ipAddress = sbSotiId.toString();
                if (!bCenterFlag) {
                    ipAddress = selectIpAddress(req, sbSotiId);
                    // IPアドレス設定
                    rslt.setIpAddress(ipAddress);
                }
                // 区間情報（自）返答用BO OPCデータを作成
                AccomInfoDetailBO sectionInfoSelfOPC = accomInfoOPC();
                // 区間情報(自)を返答用BOに格納
                rslt.setAcInfoRsltHeaderBOhere(sectionInfoSelfOPC);
                lstUnitData = selectCentGet (
                        receptInfoBO,
                        context,
                        req,
                        map,
                        resXferCnt);
                if (resXferCnt > 0 || resRECnt > 0) {
                    bkupCentGetFlag = true;
                }
                // 処理番号
                processNum = ReceptInfoBO.ID_CENT;
            } else if (resXferCnt > 0) {
                // 情報転送装置
                receptInfoBO.setSotiDistingId(ReceptInfoBO.ID_XFER);
                receptInfoBO.setInfoTransEquipId(sbSotiId.toString());
                // 自ビルIDを設定
                receptInfoBO.setBillId(keyItaSotiId);
                if (MHH.isDebug()) {
                    MHH.debug("最上位装置は情報転送装置です。装置識別ID = " + receptInfoBO.getSotiDistingId());
                }
                // 配下の情報を取得
                lstUnitData = selectXferGet (
                        receptInfoBO,
                        context,
                        req,
                        map);
                // 処理番号
                processNum = ReceptInfoBO.ID_XFER;
            } else if (resXferUnitCnt > 0) {
                // 情報転送装置ユニット情報を設定
                receptInfoBO.setSotiDistingId(ReceptInfoBO.ID_XFERUNIT);
                receptInfoBO.setInfoTransEquipUnitId(sbSotiId.toString());
                // 自ビルIDを設定
                receptInfoBO.setBillId(keyItaSotiId);
                if (MHH.isDebug()) {
                    MHH.debug("最上位装置は情報転送装置ユニットです。");
                }
                // 配下の情報を取得
                List sublstUnitData = selectSotiGet(
                        context,
                        req,
                        receptInfoBO);
                int sublstUnitDataSize = sublstUnitData.size();
                if (sublstUnitDataSize > 0) {
                    // Ｂ系装置情報を設定
                    // 対象設備一覧先頭行用に保持を行なう
                    bkupREXferUnitData = accomInfoUnitBkup(req,
                            receptInfoBO,
                            ReceptInfoBO.ID_XFERUNIT,
                            map);
                    bkupXferUnitGetFlag = true;
                } else {
                    // 対象設備一覧先頭行用に保持を行なう
                    bkupREXferUnitData = accomInfoBillMinusBkup();
                }
                bkupREXferUnitData.setEnDistingIdBkup(false); // Ｂ系情報付加設定済み
                for (int i = 0; i < sublstUnitDataSize; i++) {
                    AccomInfoDetailBO rsltUnitSoti =
                        (AccomInfoDetailBO) sublstUnitData.get(i);
                    // Ｂ系情報付加
                    rsltUnitSoti.setMonitorEquipNm1Bkup(bkupREXferUnitData.getMonitorEquipNm1Bkup()); // 監視装置名称(共有)
                    rsltUnitSoti.setMonitorEquipNm2Bkup(bkupREXferUnitData.getMonitorEquipNm2Bkup()); // 監視装置名称(個別)
                    rsltUnitSoti.setFloorNmBkup(bkupREXferUnitData.getFloorNmBkup()); // 設置フロア名称
                    rsltUnitSoti.setBilNmBkup(bkupREXferUnitData.getBilNmBkup()); // ビル名称
                    rsltUnitSoti.setBilRankBkup(bkupREXferUnitData.getBilRankBkup()); // ビルランク
                    rsltUnitSoti.setNumBkup(bkupREXferUnitData.getNumBkup()); // 号器
                    rsltUnitSoti.setEnDistingIdBkup(bkupREXferUnitData.getEnDistingIdBkup()); // Ｂ系情報付加設定済み

                    // 配下として戻すためにサイズ分ArrayListに詰める
                    lstUnitData.add(rsltUnitSoti);
                }
                // 処理番号
                processNum = ReceptInfoBO.ID_XFERUNIT;
            } else {
                // 監視装置
                receptInfoBO.setSotiDistingId(ReceptInfoBO.ID_MONITOR);
                if (MHH.isDebug()) {
                    MHH.debug("最上位装置は監視装置ないしは簡易ＲＥです。");
                }
                // 設備対象一覧なし
                // 空の情報を作成
                lstUnitData = new ArrayList();
                // 処理番号
                processNum = ReceptInfoBO.ID_MONITOR;
            }
            int mainDataSize = lstUnitData.size();
            LinkedHashMap lstUnitDataMap = new LinkedHashMap();
            // 先頭行に区間情報（至）を設定する
            AccomInfoDetailBO accomInfoTop = createforAccomInfoTop(context,
                    req,
                    rslt,
                    map,
                    sbSotiId,
                    processNum);
            lstUnitDataMap.put(StringUtil.rtrim(accomInfoTop.getKeySotiId()), accomInfoTop);
            for (int i = 0; i < mainDataSize; i++) {
                AccomInfoDetailBO rsltMainData =
                    (AccomInfoDetailBO) lstUnitData.get(i);
                String rsltKeySotiId = StringUtil.rtrim(rsltMainData.getKeySotiId());
                if (keySotiIdMap.get(rsltKeySotiId) == null
                        && lstUnitDataMap.get(rsltKeySotiId) == null) {
                    // ビルランクを設定する
                    // ビルランクの取得
                    String getKeySelf = Integer.toString(rsltMainData.getBilRankCd());
                    String sisnkaiSelfCd = getValueBillRank(getKeySelf, map);
                    // ビルランクの設定
                    rsltMainData.setBilRank(sisnkaiSelfCd);
                    if (rsltMainData.getEnDistingIdBkup()) {
                        // Ｂ系装置情報付加がされていない場合にＢ系装置情報付加
                        // 監視装置名称(共有)
                        rsltMainData.setMonitorEquipNm1Bkup(accomInfoTop.getMonitorEquipNm1Bkup());
                        // 監視装置名称(個別)
                        rsltMainData.setMonitorEquipNm2Bkup(accomInfoTop.getMonitorEquipNm2Bkup());
                        // 設置フロア名称
                        rsltMainData.setFloorNmBkup(accomInfoTop.getFloorNmBkup());
                        // ビル名称
                        rsltMainData.setBilNmBkup(accomInfoTop.getBilNmBkup());
                        // ビルランクの設定
                        rsltMainData.setBilRankBkup(accomInfoTop.getBilRankBkup());
                        // ビルランクCDの設定
                        rsltMainData.setBilRankCdBkup(accomInfoTop.getBilRankCdBkup());
                        // 号器
                        rsltMainData.setNumBkup(accomInfoTop.getNumBkup());
                    }
                    // 重複データは追加しないように設定
                    lstUnitDataMap.put(StringUtil.rtrim(rsltMainData.getKeySotiId()), rsltMainData);
                }
            }

            // 挿入順でリストに取り出す処理を行なう
            Collection lstUnitDataCol = lstUnitDataMap.values();
            Iterator lstUnitDataIte = lstUnitDataCol.iterator();
            while (lstUnitDataIte.hasNext()) {
                mainUnitData.add(lstUnitDataIte.next());
            }

            // 結果を返信用BOに設定
            rslt.setArrayAccomInfoRsltBody(mainUnitData);
        } catch (SQLException sqlEx) {
            if (MHH.isDebug()) {
                MHH.debug("doMain:SQLException: " + sqlEx.toString());
            }
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("doMain:Exception: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] センタ接続装置→装置情報の情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param receptInfoBO 検索判定用オブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param map ビルランクオブジェクト格納オブジェクト
     * @param xferCnt 情報転送装置登録件数
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException SQL異常
     * @return 装置情報
     */
    private List selectCentGet(
            ReceptInfoBO receptInfoBO,
            BusinessComponentContext context,
            AccomInfoDetailReqMsgBO req,
            HashMap map,
            int xferCnt)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        List mainList = new ArrayList();
        // 情報転送装置ユニット排除用HashMap
        HashMap xferUnitMap = new HashMap();
        // センタ接続装置→装置情報
        try {
            String centSotiId = receptInfoBO.getCenterConEquipId();
            // センタ．→情報．→情報．ユニット→監視装置データ取得
            // 配下の情報転送装置情報をまず取得
            if (MHH.isDebug()) {
                MHH.debug("selectCentGet start. センタ接続装置→情報転送装置");
            }
            // 情報転送装置取得処理実行
            AccomInfoDetailCenterDivXferDAO xferGetDAO = new AccomInfoDetailCenterDivXferDAO();

            List preXferGetList = (List) xferGetDAO.select(conn, receptInfoBO);

            // センタ接続装置が情報転送装置としても登録されているかどうか判定
            if (xferCnt > 0) {
                // センタ接続装置が情報転送装置としても登録されている場合は
                // その情報転送装置を先頭に持ってきておく
                preXferGetList = updSectionInfoItaVal(req.getSotiId(), preXferGetList);
            }
            // 自ビル装置を先頭にもってきておく
            List xferGetList = updMyBillSotiVal(keyItaSotiId, preXferGetList);

            // 監視装置取得処理実行結果受け取り件数判定
            int xferGetCnt = xferGetList.size();
            if (MHH.isDebug()) {
                MHH.debug("情報転送装置取得件数判定:xferGetCnt = " + xferGetCnt);
            }
            for (int i = 0; i < xferGetCnt; i++) {
                AccomInfoDetailBO infoTrEquipUnitSet = (AccomInfoDetailBO) xferGetList.get(i);
                // 情報転送装置IDを設定
                receptInfoBO.setInfoTransEquipId(infoTrEquipUnitSet.getInfoTransEquipId());
                // 装置識別IDを設定
                receptInfoBO.setSotiDistingId(ReceptInfoBO.ID_XFER);
                // CWK2-0023 MA 修正開始
                //AccomInfoDetailBO bkupREData = null;
                //// 旧Ｂ系接続有無判定
                //if (infoTrEquipUnitSet.getOblineFlg() == OBLineFlgConstants.FLAG_ON) {
                //    // TBSE-B監視対象
                //    bkupREData = accomInfoTbseBBkup();
                //} else if (infoTrEquipUnitSet.getOblineFlg() == OBLineFlgConstants.FLAG_OFF) {
                //    // 簡易REデータ取得
                //    List bkupREList = selectBkupXferGet(
                //            req,
                //            receptInfoBO,
                //            map);
                //    bkupREData = (AccomInfoDetailBO)bkupREList.get(0);
                //} else {
                //    if (MHH.isDebug()) {
                //        MHH.debug("情報転送装置→簡易REデータでも" + AccomInfoDetailBO.TBSE_B + "でもないデータです。");
                //    }
                //    bkupREData = accomInfoBillMinusBkup();
                //}
                // 簡易ＲＥデータを取得する
                AccomInfoDetailBO bkupREData = getBkupReDataByCenterDiv(req, infoTrEquipUnitSet, receptInfoBO, map);
                // CWK2-0023 MA 修正終了

                if (infoTrEquipUnitSet.getInfoTransEquipId().equals(centSotiId) && !bkupRECentDataFlag) {
                    // Ｂ系情報付加
                    bkupRECentData = bkupREData;
                    bkupRECentData.setEnDistingIdBkup(false); // Ｂ系情報付加設定済み
                    bkupRECentDataFlag = true;
                }
                // Ｂ系情報付加
                infoTrEquipUnitSet.setMonitorEquipNm1Bkup(bkupREData.getMonitorEquipNm1Bkup()); // 監視装置名称(共有)
                infoTrEquipUnitSet.setMonitorEquipNm2Bkup(bkupREData.getMonitorEquipNm2Bkup()); // 監視装置名称(個別)
                infoTrEquipUnitSet.setFloorNmBkup(bkupREData.getFloorNmBkup()); // 設置フロア名称
                infoTrEquipUnitSet.setBilNmBkup(bkupREData.getBilNmBkup()); // ビル名称
                infoTrEquipUnitSet.setBilRankBkup(bkupREData.getBilRankBkup()); // ビルランク
                infoTrEquipUnitSet.setNumBkup(bkupREData.getNumBkup()); // 号器
                infoTrEquipUnitSet.setEnDistingIdBkup(false); // Ｂ系情報付加設定済み
                // 情報転送装置情報を詰める
                mainList.add(infoTrEquipUnitSet);

                if (MHH.isDebug()) {
                    MHH.debug("センタ→情報転送装置→監視装置:receptInfoBO = " + receptInfoBO.toString());
                }
                // 自ビルIDを設定
                receptInfoBO.setBillId(infoTrEquipUnitSet.getBillId());
                // 情報転送装置配下の監視装置をまず取得
                List sotiXferList = selectSotiGet(
                        context,
                        req,
                        receptInfoBO);
                // 監視装置データ取得処理実行結果受け取り件数判定
                int lstSotiXferCnt = sotiXferList.size();
                if (MHH.isDebug()) {
                    MHH.debug("監視装置データ取得:lstSotiDataCnt = " + lstSotiXferCnt);
                }
                for (int j = 0; j < lstSotiXferCnt; j++) {
                    AccomInfoDetailBO rsltXferSoti =
                        (AccomInfoDetailBO) sotiXferList.get(j);
                    // Ｂ系情報付加
                    rsltXferSoti.setMonitorEquipNm1Bkup(bkupREData.getMonitorEquipNm1Bkup()); // 監視装置名称(共有)
                    rsltXferSoti.setMonitorEquipNm2Bkup(bkupREData.getMonitorEquipNm2Bkup()); // 監視装置名称(個別)
                    rsltXferSoti.setFloorNmBkup(bkupREData.getFloorNmBkup()); // 設置フロア名称
                    rsltXferSoti.setBilNmBkup(bkupREData.getBilNmBkup()); // ビル名称
                    rsltXferSoti.setBilRankBkup(bkupREData.getBilRankBkup()); // ビルランク
                    rsltXferSoti.setNumBkup(bkupREData.getNumBkup()); // 号器
                    rsltXferSoti.setEnDistingIdBkup(false); // Ｂ系情報付加設定済み
                    // 配下として戻すためにArrayListに詰める
                    mainList.add(rsltXferSoti);
                }

                // 情報転送装置→情報転送装置ユニット取得処理実行
                AccomInfoDetailCenterDivXferUnitDAO xferUnitGetDAO = new AccomInfoDetailCenterDivXferUnitDAO();
                List preXferUnitGetList = (List) xferUnitGetDAO.select(conn, receptInfoBO);
                // 自ビル装置を先頭にもってきておく
                List xferUnitGetList = updMyBillSotiVal(infoTrEquipUnitSet.getBillId(), preXferUnitGetList);

                // 情報転送装置ユニット取得処理実行結果受け取り件数判定
                int xferUnitGetCnt = xferUnitGetList.size();
                if (MHH.isDebug()) {
                    MHH.debug("情報転送装置ユニット取得件数判定:xferUnitGetCnt = " + xferUnitGetCnt);
                }
                String idXferUnit = String.valueOf(ReceptInfoBO.ID_XFERUNIT);
                for (int j = 0; j < xferUnitGetCnt; j++) {
                    AccomInfoDetailBO xferUnitMapBO = (AccomInfoDetailBO)xferUnitGetList.get(j);
                    // 情報転送装置ユニットIDを設定
                    xferUnitMap.put(StringUtil.rtrim(xferUnitMapBO.getInfoTransEquipUnitId()), idXferUnit);
                }

                // ユニット配下の情報を取得
                List lstUnitData = selectXferUnitGet(
                        xferUnitGetList,
                        receptInfoBO,
                        context,
                        req);
                // ユニット配下の監視装置データ取得処理実行結果受け取り件数判定
                int lstUnitDataCnt = lstUnitData.size();
                if (MHH.isDebug()) {
                    MHH.debug("センタ．→情報．→情報．ユニット→監視装置データ取得:lstUnitDataCnt = " + lstUnitDataCnt);
                }
                for (int j = 0; j < lstUnitDataCnt; j++) {
                    AccomInfoDetailBO rsltUnitSoti =
                        (AccomInfoDetailBO) lstUnitData.get(j);
                    // Ｂ系情報付加
                    rsltUnitSoti.setMonitorEquipNm1Bkup(bkupREData.getMonitorEquipNm1Bkup()); // 監視装置名称(共有)
                    rsltUnitSoti.setMonitorEquipNm2Bkup(bkupREData.getMonitorEquipNm2Bkup()); // 監視装置名称(個別)
                    rsltUnitSoti.setFloorNmBkup(bkupREData.getFloorNmBkup()); // 設置フロア名称
                    rsltUnitSoti.setBilNmBkup(bkupREData.getBilNmBkup()); // ビル名称
                    rsltUnitSoti.setBilRankBkup(bkupREData.getBilRankBkup()); // ビルランク
                    rsltUnitSoti.setNumBkup(bkupREData.getNumBkup()); // 号器
                    rsltUnitSoti.setEnDistingIdBkup(false); // Ｂ系情報付加設定済み
                    // 配下として戻すためにサイズ分ArrayListに詰める
                    mainList.add(rsltUnitSoti);
                }
                // センタ．→情報．→情報．ユニット→監視装置データ取得終わり
            }

            // センタ．→情報．ユニット→監視装置データ取得
            receptInfoBO.setSotiDistingId(ReceptInfoBO.ID_CENT);
            receptInfoBO.setCenterConEquipId(centSotiId);
            // センタ．→情報転送装置ユニット取得処理実行
            AccomInfoDetailCenterDivXferUnitDAO xferUnitGetDAO = new AccomInfoDetailCenterDivXferUnitDAO();
            List preXferUnitGetList = (List) xferUnitGetDAO.select(conn, receptInfoBO);
            // 自ビル装置を先頭にもってきておく
            List xferUnitGetList = updMyBillSotiVal(keyItaSotiId, preXferUnitGetList);

            // 重複データ排除処理
            List xferUnitWorkList = repetDataDelete(xferUnitGetList, xferUnitMap);

            // ユニット配下の情報を取得
            List lstUnitData = selectXferUnitGet(
                    xferUnitWorkList,
                    receptInfoBO,
                    context,
                    req);
            // ユニット配下の監視装置データ取得処理実行結果受け取り件数判定
            int lstUnitDataCnt = lstUnitData.size();
            if (MHH.isDebug()) {
                MHH.debug("センタ．→情報．ユニット→監視装置データ取得:lstUnitDataCnt = " + lstUnitDataCnt);
            }
            AccomInfoDetailBO dataUnitBkup = null;
            if (lstUnitDataCnt > 0) {
                // Ｂ系装置情報を設定
                dataUnitBkup = accomInfoUnitBkup(req,
                        receptInfoBO,
                        ReceptInfoBO.ID_XFERUNIT,
                        map);
            } else {
                dataUnitBkup = accomInfoBillMinusBkup();
            }
            for (int i = 0; i < lstUnitDataCnt; i++) {
                AccomInfoDetailBO rsltUnitSoti =
                    (AccomInfoDetailBO) lstUnitData.get(i);
                // Ｂ系情報付加
                rsltUnitSoti.setMonitorEquipNm1Bkup(dataUnitBkup.getMonitorEquipNm1Bkup()); // 監視装置名称(共有)
                rsltUnitSoti.setMonitorEquipNm2Bkup(dataUnitBkup.getMonitorEquipNm2Bkup()); // 監視装置名称(個別)
                rsltUnitSoti.setFloorNmBkup(dataUnitBkup.getFloorNmBkup()); // 設置フロア名称
                rsltUnitSoti.setBilNmBkup(dataUnitBkup.getBilNmBkup()); // ビル名称
                rsltUnitSoti.setBilRankBkup(dataUnitBkup.getBilRankBkup()); // ビルランク
                rsltUnitSoti.setNumBkup(dataUnitBkup.getNumBkup()); // 号器
                rsltUnitSoti.setEnDistingIdBkup(false); // Ｂ系情報付加設定済み

                // 配下として戻すためにサイズ分ArrayListに詰める
                mainList.add(rsltUnitSoti);
            }
            // センタ．→情報．ユニット→監視装置データ取得終わり

        } catch (SQLException sqlEx) {
            if (MHH.isDebug()) {
                MHH.debug("SQLException IN: Error: " + sqlEx.toString());
            }
            throw sqlEx;
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN: Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug("selectCentGet success");
        }
        return mainList;
    }

    /**
     * <p>[概 要] 重複データ排除処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param xferUnitGetList 情報転送装置ユニットリスト
     * @param xferUnitMap 情報転送装置ユニット排除用HashMap
     * @return 重複データ排除後の情報転送装置ユニットリスト
     */
    private List repetDataDelete(
            List xferUnitGetList,
            HashMap xferUnitMap)
    {
      // 情報転送装置ユニット取得処理実行結果受け取り件数判定
      int xferUnitGetCnt = xferUnitGetList.size();
      if (MHH.isDebug()) {
          MHH.debug("情報転送装置ユニット取得件数判定:xferUnitGetCnt = " + xferUnitGetCnt);
          MHH.debug("重複データ排除処理：xferUnitMap = " + xferUnitMap.toString());
      }
      List xferUnitWorkList = new ArrayList();
        // 重複データ排除処理
        for (int i = 0; i < xferUnitGetCnt; i++) {
            AccomInfoDetailBO xferUnitMapBO = (AccomInfoDetailBO)xferUnitGetList.get(i);
            // 情報転送装置ユニットIDを設定
            if (xferUnitMap.get(StringUtil.rtrim(xferUnitMapBO.getInfoTransEquipUnitId())) == null) {
                if (MHH.isDebug()) {
                    MHH.debug("重複しない情報転送装置ユニット = " + xferUnitMapBO.getInfoTransEquipUnitId());
                }
                xferUnitWorkList.add(xferUnitMapBO);
            }
        }
        return xferUnitWorkList;
    }

    /**
     * <p>[概 要] 情報転送装置→装置情報と配下の情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param receptInfoBO 検索判定用
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param map ビルランクオブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException SQL異常
     * @return 装置情報
     */
    private List selectXferGet(
            ReceptInfoBO receptInfoBO,
            BusinessComponentContext context,
            AccomInfoDetailReqMsgBO req,
            HashMap map)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        List mainList = new ArrayList();
        // 情報転送装置→装置情報
        try {

            // 簡易REデータ取得
            List bkupREList = selectBkupXferGet(
                    req,
                    receptInfoBO,
                    map);
            // Ｂ系情報
            // 対象設備一覧先頭行用に保持を行なう
            bkupREXferData = (AccomInfoDetailBO)bkupREList.get(0);
            bkupREXferData.setEnDistingIdBkup(false); // Ｂ系情報付加設定済み

            if (MHH.isDebug()) {
                MHH.debug("情報転送装置→簡易REデータ:bkupREData = " + bkupREXferData.toString());
            }
            // 自ビルIDは設定済み
            // 情報転送装置配下の装置情報をまず取得
            List sotiList = selectSotiGet(
                    context,
                    req,
                    receptInfoBO);
            // 監視装置データ取得処理実行結果受け取り件数判定
            int lstSotiDataCnt = sotiList.size();
            if (MHH.isDebug()) {
                MHH.debug("情報転送装置→監視装置データ取得:lstSotiDataCnt = " + lstSotiDataCnt);
            }
            for (int i = 0; i < lstSotiDataCnt; i++) {
                AccomInfoDetailBO rsltUnitSoti =
                    (AccomInfoDetailBO) sotiList.get(i);
                // Ｂ系情報付加
                rsltUnitSoti.setMonitorEquipNm1Bkup(bkupREXferData.getMonitorEquipNm1Bkup()); // 監視装置名称(共有)
                rsltUnitSoti.setMonitorEquipNm2Bkup(bkupREXferData.getMonitorEquipNm2Bkup()); // 監視装置名称(個別)
                rsltUnitSoti.setFloorNmBkup(bkupREXferData.getFloorNmBkup()); // 設置フロア名称
                rsltUnitSoti.setBilNmBkup(bkupREXferData.getBilNmBkup()); // ビル名称
                rsltUnitSoti.setBilRankBkup(bkupREXferData.getBilRankBkup()); // ビルランク
                rsltUnitSoti.setNumBkup(bkupREXferData.getNumBkup()); // 号器
                rsltUnitSoti.setEnDistingIdBkup(bkupREXferData.getEnDistingIdBkup()); // Ｂ系情報付加設定済み
                // 配下として戻すためにサイズ分ArrayListに詰める
                mainList.add(rsltUnitSoti);
            }
            // ダミーのListを作成
            List dummyArray = new ArrayList();
            // 自ビルIDは設定済み
            // 情報転送装置配下のユニット以下の情報を取得
            List lstUnitData = selectXferUnitGet(
                    dummyArray,
                    receptInfoBO,
                    context,
                    req);
            // 監視装置データ取得処理実行結果受け取り件数判定
            int lstUnitDataCnt = lstUnitData.size();
            if (MHH.isDebug()) {
                MHH.debug("情報．→情報．ユニット→監視装置データ取得:lstUnitDataCnt = " + lstUnitDataCnt);
            }
            for (int i = 0; i < lstUnitDataCnt; i++) {
                AccomInfoDetailBO rsltUnitSoti =
                    (AccomInfoDetailBO) lstUnitData.get(i);
                // Ｂ系情報付加
                rsltUnitSoti.setMonitorEquipNm1Bkup(bkupREXferData.getMonitorEquipNm1Bkup()); // 監視装置名称(共有)
                rsltUnitSoti.setMonitorEquipNm2Bkup(bkupREXferData.getMonitorEquipNm2Bkup()); // 監視装置名称(個別)
                rsltUnitSoti.setFloorNmBkup(bkupREXferData.getFloorNmBkup()); // 設置フロア名称
                rsltUnitSoti.setBilNmBkup(bkupREXferData.getBilNmBkup()); // ビル名称
                rsltUnitSoti.setBilRankBkup(bkupREXferData.getBilRankBkup()); // ビルランク
                rsltUnitSoti.setNumBkup(bkupREXferData.getNumBkup()); // 号器
                rsltUnitSoti.setEnDistingIdBkup(bkupREXferData.getEnDistingIdBkup()); // Ｂ系情報付加設定済み
                // 配下として戻すためにサイズ分ArrayListに詰める
                mainList.add(rsltUnitSoti);
            }

        } catch (SQLException sqlEx) {
            if (MHH.isDebug()) {
                MHH.debug("SQLException IN: Error: " + sqlEx.toString());
            }
            throw sqlEx;
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN: Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug("selectXferGet success");
        }
        return mainList;
    }

    /**
     * <p>[概 要] 上位装置→情報転送装置ユニット→監視装置取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param arrayData 取得オブジェクト格納オブジェクト
     * @param receptInfoBO 検索判定用オブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException SQL異常
     * @return 装置情報
     */
    private List selectXferUnitGet(
            List arrayData,
            ReceptInfoBO receptInfoBO,
            BusinessComponentContext context,
            AccomInfoDetailReqMsgBO req)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        List mainList = new ArrayList();
        // 情報転送装置ユニット→監視装置取得処理
        try {

            // 監視装置ＤＢ検索オブジェクトを生成
            ReceptInfoBO centSelectBO = new ReceptInfoBO();
            // ユーザIDを設定
            centSelectBO.setUserId(req.getUserId());

            List xferUnitList = new ArrayList();
            if (receptInfoBO.getSotiDistingId() == ReceptInfoBO.ID_CENT) {
                // センタ接続装置
                // 情報転送装置ユニット情報は取得済みで引数で取得
                xferUnitList = arrayData;
                // 装置識別IDを情報転送装置ユニットに変更し、設定
                centSelectBO.setSotiDistingId(ReceptInfoBO.ID_XFERUNIT);
            } else if (receptInfoBO.getSotiDistingId() == ReceptInfoBO.ID_XFER) {
                // 情報転送装置の場合
                // 情報転送装置ユニット情報はダミー情報
                // 引数の検索判定用オブジェクトで情報転送装置ユニット取得
                if (MHH.isDebug()) {
                    MHH.debug("情報転送装置ユニット取得");
                }
                AccomInfoDetailCenterDivXferUnitDAO xferUnitDAO = new AccomInfoDetailCenterDivXferUnitDAO();
                List preXferUnitList = (List) xferUnitDAO.select(conn, receptInfoBO);
                // 自ビル装置を先頭にもってきておく
                xferUnitList = updMyBillSotiVal(receptInfoBO.getBillId(), preXferUnitList);
                // 装置識別IDを情報転送装置ユニットに設定
                centSelectBO.setSotiDistingId(ReceptInfoBO.ID_XFERUNIT);
            } else {
                // 何もしないで空のArrayListを返す
                return new ArrayList();
            }
            // 監視装置取得処理実行結果受け取り件数判定
            int xferUnitCnt = xferUnitList.size();
            if (MHH.isDebug()) {
                MHH.debug("情報転送装置ユニット取得件数判定:xferUnitCnt = " + xferUnitCnt);
            }
            for (int i = 0; i < xferUnitCnt; i++) {
                // 戻り値のArrayListに詰める
                AccomInfoDetailBO rsltInfoDetail = (AccomInfoDetailBO)xferUnitList.get(i);
                mainList.add(rsltInfoDetail);

                // 情報転送装置ユニットIDを設定
                centSelectBO.setInfoTransEquipUnitId(rsltInfoDetail.getInfoTransEquipUnitId());
                // 情報転送装置IDを設定
                centSelectBO.setInfoTransEquipId(rsltInfoDetail.getInfoTransEquipId());

                // 上位装置→監視装置データを取得
                if (MHH.isDebug()) {
                    MHH.debug("上位装置→監視装置データを取得:start:centSelectBO = " + centSelectBO.toString());
                }
                // 自ビルIDを設定
                centSelectBO.setBillId(rsltInfoDetail.getBillId());
                List sotiGetList = selectSotiGet(context,
                        req,
                        centSelectBO);
                if (MHH.isDebug()) {
                    MHH.debug("上位装置→監視装置データを取得:end");
                }
                // 監視装置データ取得処理実行結果受け取り件数判定
                int sotiGetListCnt = sotiGetList.size();
                if (MHH.isDebug()) {
                    MHH.debug("上位装置→監視装置データ取得:xferUESGetLCnt = " + sotiGetListCnt);
                }
                for (int j = 0; j < sotiGetListCnt; j++) {
                    AccomInfoDetailBO rsltSoti =
                        (AccomInfoDetailBO) sotiGetList.get(j);
                    // 配下として戻すためにサイズ分ArrayListに詰める
                    mainList.add(rsltSoti);
                }
            }
        } catch (SQLException sqlEx) {
            if (MHH.isDebug()) {
                MHH.debug("SQLException IN: Error: " + sqlEx.toString());
            }
            throw sqlEx;
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN: Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug("selectXferUnitGet success");
        }
        return mainList;
    }

    /**
     * <p>[概 要] 監視装置取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param receptInfoBO 検索判定用
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException SQL異常
     * @return 監視装置情報
     */
    private List selectSotiGet(
            BusinessComponentContext context,
            AccomInfoDetailReqMsgBO req,
            ReceptInfoBO receptInfoBO)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
        List mainList = new ArrayList();
        // 監視装置の取得処理
        try {
            if (MHH.isDebug()) {
                MHH.debug("selectSotiGet start");
            }
            // 監視装置取得処理実行
            AccomInfoDetailCenterDivMonitorDAO sotiGetDAO = new AccomInfoDetailCenterDivMonitorDAO();

            List sotiList = (List) sotiGetDAO.select(conn, receptInfoBO);
            // 自ビル装置を先頭にもってきておく
            mainList = updMyBillSotiVal(receptInfoBO.getBillId(), sotiList);

            // 監視装置取得処理実行結果受け取り件数判定
            int sotiGetCnt = mainList.size();
            if (MHH.isDebug()) {
                MHH.debug("監視装置取得件数判定:sotiGetCnt = " + sotiGetCnt);
            }
        } catch (SQLException sqlEx) {
            if (MHH.isDebug()) {
                MHH.debug("SQLException IN: Error: " + sqlEx.toString());
            }
            throw sqlEx;
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN: Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug("selectSotiGet success");
        }
        return mainList;
    }

    /**
     * <p>[概 要] 区間情報装置先頭行移動処理です。</p>
     * <p>[詳 細] 区間情報装置をリストの先頭にします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keySotiId 区間情報装置ID
     * @param sotiList 編集前装置情報
     * @return 編集後装置情報
     */
    private List updSectionInfoItaVal(String keySotiId,
            List sotiList) {
        List retValueList = new ArrayList();
        LinkedHashSet sectionInfoItaSoti = new LinkedHashSet();
        LinkedHashSet otherSoti = new LinkedHashSet();

        for (int i = 0; i < sotiList.size(); i++) {
            AccomInfoDetailBO retValueBO = (AccomInfoDetailBO)sotiList.get(i);
            if (!keySotiId.equals(retValueBO.getBillId())) {
                // それ以外の装置
                otherSoti.add(retValueBO);
            } else {
                // 区間情報装置
                sectionInfoItaSoti.add(retValueBO);
            }
        }

        // 区間情報装置を追加
        Iterator retValueListIte = sectionInfoItaSoti.iterator();
        while (retValueListIte.hasNext()) {
            retValueList.add(retValueListIte.next());
        }
        // それ以外の装置を追加
        retValueListIte = otherSoti.iterator();
        while (retValueListIte.hasNext()) {
            retValueList.add(retValueListIte.next());
        }

        return retValueList;
    }

    /**
     * <p>[概 要] 自ビル装置先頭行移動処理です。</p>
     * <p>[詳 細] 自ビル装置をリストの先頭のほうに集めます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param keyBillId 比較対象ビルID
     * @param sotiList 編集前装置情報
     * @return 編集後装置情報
     */
    private List updMyBillSotiVal(String keyBillId,
            List sotiList) {
        List retValueList = new ArrayList();
        LinkedHashSet myBillSoti = new LinkedHashSet();
        LinkedHashSet otherBillSoti = new LinkedHashSet();

        for (int i = 0; i < sotiList.size(); i++) {
            AccomInfoDetailBO retValueBO = (AccomInfoDetailBO)sotiList.get(i);
            if (keyBillId.equals(retValueBO.getBillId())) {
                // 自ビル装置
                myBillSoti.add(retValueBO);
            } else {
                // 他ビル装置
                otherBillSoti.add(retValueBO);
            }
        }

        // まず自ビル装置を追加
        Iterator retValueListIte = myBillSoti.iterator();
        while (retValueListIte.hasNext()) {
            retValueList.add(retValueListIte.next());
        }
        // 他ビル装置を追加
        retValueListIte = otherBillSoti.iterator();
        while (retValueListIte.hasNext()) {
            retValueList.add(retValueListIte.next());
        }

        return retValueList;
    }

    /**
     * <p>[概 要] IPアドレス取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param sbSotiId 装置ＩＤ
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException SQL異常
     * @return IPアドレス
     */
    private String selectIpAddress(
            AccomInfoDetailReqMsgBO req,
            StringBuffer sbSotiId)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
        String ipAddress = "";
        // センタ接続装置EnからIPアドレスの取得処理
        try {
            if (MHH.isDebug()) {
                MHH.debug("selectIpAddress start:sotiId = " + req.getSotiId());
            }
            // 収容情報詳細検索条件格納クラス
            ReceptInfoBO receptInfoBO = new ReceptInfoBO();
            // 監視装置ＩＤを次処理に設定
            receptInfoBO.setSotiId(sbSotiId.toString());
            // ユーザIDを設定
            receptInfoBO.setUserId(req.getUserId());
            // センタ接続装置EnからIPアドレスの取得処理実行
            AccomInfoDetailIpAddressDAO ipAddressDAO = new AccomInfoDetailIpAddressDAO();
            List  subList = (List) ipAddressDAO.select(conn, receptInfoBO);

            // センタ接続装置EnからIPアドレスの取得処理結果受け取り件数判定
            int ipAddressCnt = subList.size();
            if (MHH.isDebug()) {
                MHH.debug("IPアドレス件数:ipAddressCnt = " + ipAddressCnt);
            }
            if (ipAddressCnt > 0) {
                AccomInfoDetailBO dataIpAddress = (AccomInfoDetailBO)subList.get(0);
                ipAddress = dataIpAddress.getIpAddress();
            }
        } catch (SQLException sqlEx) {
            if (MHH.isDebug()) {
                MHH.debug("SQLException IN: Error: " + sqlEx.toString());
            }
            throw sqlEx;
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN: Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug("selectIpAddress success");
        }
        return ipAddress;
    }

    /**
     * <p>[概 要] Ｂ系装置情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param receptInfoBO 検索判定用オブジェクト
     * @param enDistingId En判定用オブジェクト
     * @param map ビルランクオブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException SQL異常
     * @return Ｂ系装置情報
     */
    private AccomInfoDetailBO accomInfoUnitBkup(AccomInfoDetailReqMsgBO req,
            ReceptInfoBO receptInfoBO,
            int enDistingId,
            HashMap map)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
        AccomInfoDetailBO bkupInfoUnit = null;
        // 簡易ＲＥEnからＢ系装置情報の取得処理
        try {
            // 上位の情報転送装置情報をまず取得
            if (MHH.isDebug()) {
                MHH.debug("accomInfoUnitBkup start. 情報転送装置");
            }
            List xferGetList = new ArrayList();
            if (enDistingId == ReceptInfoBO.ID_XFERUNIT) {
                // 情報転送装置ユニット取得処理実行
                AccomInfoDetailCenterDivXferUnitDAO xferUnitGetDAO = new AccomInfoDetailCenterDivXferUnitDAO();
                receptInfoBO.setSotiDistingId(ReceptInfoBO.ID_XFERUNIT);
                xferGetList = (List) xferUnitGetDAO.select(conn, receptInfoBO);
            } else if (enDistingId == ReceptInfoBO.ID_MONITOR) {
                // 監視装置取得処理実行
                AccomInfoDetailCenterDivMonitorDAO sotiGetDAO = new AccomInfoDetailCenterDivMonitorDAO();
                receptInfoBO.setSotiDistingId(ReceptInfoBO.ID_MONITOR);
                xferGetList = (List) sotiGetDAO.select(conn, receptInfoBO);
            } else {
                return accomInfoBillMinusBkup();
            }

            // 情報転送装置ID取得処理実行結果受け取り件数判定
            int xferGetCnt = xferGetList.size();
            if (MHH.isDebug()) {
                MHH.debug("情報転送装置取得件数判定:xferGetCnt = " + xferGetCnt);
            }
            if (xferGetCnt > 0) {
                AccomInfoDetailBO infoTrEquipUnitSet = (AccomInfoDetailBO) xferGetList.get(0);
                // 情報転送装置IDを設定
                receptInfoBO.setInfoTransEquipId(infoTrEquipUnitSet.getInfoTransEquipId());
                // CWK2-0023 MA 修正開始
                //// 旧Ｂ系接続有無取得
                //AccomInfoDetailXferOblineFlgDAO xferOblineFlg = new AccomInfoDetailXferOblineFlgDAO();
                //List xferOblineList = (List)xferOblineFlg.select(conn, receptInfoBO);
                //// 情報転送装置ID取得処理実行結果受け取り件数判定
                //int xferOblineListCnt = xferOblineList.size();
                //if (MHH.isDebug()) {
                //    MHH.debug("旧Ｂ系接続有無取得件数判定:xferOblineListCnt = " + xferOblineListCnt);
                //}
                //if (xferOblineListCnt > 0) {
                //    // 旧Ｂ系接続有無判定
                //    if (infoTrEquipUnitSet.getOblineFlg() == OBLineFlgConstants.FLAG_ON) {
                //        // TBSE-B監視対象
                //        bkupInfoUnit = accomInfoTbseBBkup();
                //    } else if (infoTrEquipUnitSet.getOblineFlg() == OBLineFlgConstants.FLAG_OFF) {
                //        // 簡易REデータ取得
                //        List bkupREList = selectBkupXferGet(
                //                req,
                //                receptInfoBO,
                //                map);
                //        bkupInfoUnit = (AccomInfoDetailBO)bkupREList.get(0);
                //    } else {
                //        if (MHH.isDebug()) {
                //            MHH.debug("情報転送装置→簡易REデータでも" + AccomInfoDetailBO.TBSE_B + "でもないデータです。");
                //        }
                //        // 空データのＢ系装置情報を設定
                //        bkupInfoUnit = accomInfoBillMinusBkup();
                //    }
                //} else {
                //    // 空データのＢ系装置情報を設定
                //    bkupInfoUnit = accomInfoBillMinusBkup();
                //}
                // 簡易ＲＥデータを取得する
                bkupInfoUnit = getBkupReDataBySoti(req, receptInfoBO, map);
                // CWK2-0023 MA 修正終了
            } else {
                // 空データのＢ系装置情報を設定
                bkupInfoUnit = accomInfoBillMinusBkup();
            }
        } catch (SQLException sqlEx) {
            if (MHH.isDebug()) {
                MHH.debug("SQLException IN: Error: " + sqlEx.toString());
            }
            throw sqlEx;
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN: Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug("accomInfoUnitBkup success");
        }
        return bkupInfoUnit;
    }

    /**
     * <p>[概 要] Ｂ系装置情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param receptInfoBO 検索判定用
     * @param map ビルランクオブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException SQL異常
     * @return Ｂ系装置情報
     */
    private List selectBkupREGet(
            AccomInfoDetailReqMsgBO req,
            ReceptInfoBO receptInfoBO,
            HashMap map)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
        List mainList = new ArrayList();
        // 簡易ＲＥEnからＢ系装置情報の取得処理
        try {
            if (MHH.isDebug()) {
                MHH.debug("selectBkupREGet start");
            }
            // 簡易ＲＥEnからＢ系装置情報取得処理実行
            AccomInfoDetailBkupREDAO bkupREGetDAO = new AccomInfoDetailBkupREDAO();

            List  subList = (List) bkupREGetDAO.select(conn, receptInfoBO);

            // 簡易ＲＥEnからＢ系装置情報結果受け取り件数判定
            int bkupREGetCnt = subList.size();
            if (MHH.isDebug()) {
                MHH.debug("簡易ＲＥEnからＢ系装置情報:bkupREGetCnt = " + bkupREGetCnt);
            }
            if (bkupREGetCnt < 1) {
                // 空データのＢ系装置情報を設定
                AccomInfoDetailBO dataZeroBkup = accomInfoZeroBkup();
                mainList.add(dataZeroBkup);
            } else {
                AccomInfoDetailBO dataBkup = (AccomInfoDetailBO)subList.get(0);
                // ビルランクの設定
                String getItaKey = Integer.toString(dataBkup.getBilRankCdBkup());
                String sisnkaiItaCd = getValueBillRank(getItaKey, map);
                // ビルランクの設定
                dataBkup.setBilRankBkup(sisnkaiItaCd);
                mainList.add(dataBkup);
            }
        } catch (SQLException sqlEx) {
            if (MHH.isDebug()) {
                MHH.debug("SQLException IN: Error: " + sqlEx.toString());
            }
            throw sqlEx;
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN: Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug("selectBkupREGet success");
        }
        return mainList;
    }

    /**
     * <p>[概 要] Ｂ系装置情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param receptInfoBO 検索判定用
     * @param map ビルランクオブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException SQL異常
     * @return 監視装置情報
     */
    private List selectBkupXferGet(
            AccomInfoDetailReqMsgBO req,
            ReceptInfoBO receptInfoBO,
            HashMap map)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
        List mainList = new ArrayList();
        // 簡易ＲＥEnからＢ系装置情報の取得処理
        try {
            if (MHH.isDebug()) {
                MHH.debug("selectBkupXferGet start:sotiId = " + req.getSotiId());
            }
            // CWK2-0023 MA 修正開始
            // 簡易ＲＥ収容情報Enから簡易ＲＥ収容情報取得処理実行
            //AccomInfoDetailBkupXferDAO bkupXferGetDAO = new AccomInfoDetailBkupXferDAO();
            //List  subList = (List) bkupXferGetDAO.select(conn, receptInfoBO);
            //
            //// 簡易ＲＥ収容情報Enから簡易ＲＥ収容情報受け取り件数判定
            //int bkupXferGetCnt = subList.size();
            //if (MHH.isDebug()) {
            //    MHH.debug("簡易ＲＥ収容情報Enから簡易ＲＥ収容情報:bkupXferGetCnt = " + bkupXferGetCnt);
            //}
            //if (bkupXferGetCnt < 1) {
            //    // 空データのＢ系装置情報を設定
            //    AccomInfoDetailBO dataZeroBkup = accomInfoBillMinusBkup();
            //    mainList.add(dataZeroBkup);
            //} else {
            //    // 簡易ＲＥEnからＢ系装置情報結果取得処理実行
            //    ReceptInfoBO kanReBO = (ReceptInfoBO)subList.get(0);
            //    // ユーザIDを設定
            //    kanReBO.setUserId(req.getUserId());
            //    mainList = selectBkupREGet(
            //            req,
            //            kanReBO,
            //            map);
            //}
            // 簡易ＲＥデータを取得する
            AccomInfoDetailBO bo = getBkupReDataBySoti(req, receptInfoBO, map);
            mainList.add(bo);
            // CWK2-0023 MA 修正終了
        } catch (SQLException sqlEx) {
            if (MHH.isDebug()) {
                MHH.debug("SQLException IN: Error: " + sqlEx.toString());
            }
            throw sqlEx;
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN: Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug("selectBkupXferGet success");
        }
        return mainList;
    }

    /**
     * <p>[概 要] Ｂ系装置情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param sbSotiId 監視装置ID
     * @param map ビルランクオブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException SQL異常
     * @return 監視装置情報
     */
    private List selectBkupSnmpGet(
            AccomInfoDetailReqMsgBO req,
            StringBuffer sbSotiId,
            HashMap map)
    throws BusinessComponentException, EscapeBusinessComponentException, SQLException {
        List mainList = new ArrayList();
        // 簡易ＲＥEnからＢ系装置情報の取得処理
        try {
            if (MHH.isDebug()) {
                MHH.debug("selectBkupSnmpGet start:sotiId = " + sbSotiId.toString());
            }
            // 収容情報詳細検索条件格納クラス
            ReceptInfoBO receptInfoBO = new ReceptInfoBO();
            // 監視装置ＩＤを次処理に設定
            receptInfoBO.setSotiId(sbSotiId.toString());
            // ユーザIDを設定
            receptInfoBO.setUserId(req.getUserId());

            // 簡易ＲＥ収容情報Enから簡易ＲＥ収容情報取得処理実行
            AccomInfoDetailBkupSnmpDAO bkupSnmpGetDAO = new AccomInfoDetailBkupSnmpDAO();
            List subList = (List) bkupSnmpGetDAO.select(conn, receptInfoBO);

            // 簡易ＲＥ収容情報Enから簡易ＲＥ収容情報受け取り件数判定
            int bkupSnmpGetCnt = subList.size();
            if (MHH.isDebug()) {
                MHH.debug("簡易ＲＥ収容情報Enから簡易ＲＥ収容情報:bkupSnmpGetCnt = " + bkupSnmpGetCnt);
            }
            if (bkupSnmpGetCnt < 1) {
                // Ｂ系装置情報ビル名称全角マイナスデータを設定
                AccomInfoDetailBO dataZeroBkup = accomInfoBillMinusBkup();
                mainList.add(dataZeroBkup);
            } else {
                // 簡易ＲＥEnからＢ系装置情報結果取得処理実行
                ReceptInfoBO kanReBO = (ReceptInfoBO)subList.get(0);
                // ユーザIDを設定
                kanReBO.setUserId(req.getUserId());
                mainList = selectBkupREGet(
                        req,
                        kanReBO,
                        map);
            }
        } catch (SQLException sqlEx) {
            if (MHH.isDebug()) {
                MHH.debug("SQLException IN: Error: " + sqlEx.toString());
            }
            throw sqlEx;
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN: Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug("selectBkupSnmpGet success");
        }
        return mainList;
    }

    /**
     * <p>[概 要] Ｂ系装置情報0件用データ設定処理です。</p>
     * <p>[詳 細] データが取得出来なかった場合の値を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系装置情報0件用データ設定値
     */
    private AccomInfoDetailBO accomInfoZeroBkup() {
        // ＢＯに空データを格納
        AccomInfoDetailBO accomInfoZeroSet = new AccomInfoDetailBO();

        // 監視装置名称(共有)
        accomInfoZeroSet.setMonitorEquipNm1Bkup(StringUtil.rightPadding(
                PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 30));
        // 監視装置名称(個別)
        accomInfoZeroSet.setMonitorEquipNm2Bkup(PaddingCharConstants.DOUBLE_HYPHEN);
        // 設置フロア名称
        accomInfoZeroSet.setFloorNmBkup(StringUtil.rightPadding(
                PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 10));
        // ビル名称
        accomInfoZeroSet.setBilNmBkup(StringUtil.rightPadding(
                PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 24));
        // ビルランクの設定
        accomInfoZeroSet.setBilRankBkup(PaddingCharConstants.DOUBLE_QUEST);
        // 号器
        accomInfoZeroSet.setNumBkup(NullValueConstants.INT_NULL);
        return accomInfoZeroSet;
    }

    /**
     * <p>[概 要] Ｂ系装置情報ＴＢＳＥ－Ｂ監視対象データ設定処理です。</p>
     * <p>[詳 細] データに空文字を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系装置情報ＴＢＳＥ－Ｂ監視対象データ設定値
     */
    private AccomInfoDetailBO accomInfoTbseBBkup() {
        if (MHH.isDebug()) {
            MHH.debug(AccomInfoDetailBO.TBSE_B + "のデータです。");
        }
        // ＢＯに空データを格納
        AccomInfoDetailBO accomInfoZeroSet = new AccomInfoDetailBO();

        // 監視装置名称(共有)
        accomInfoZeroSet.setMonitorEquipNm1Bkup("");
        // 監視装置名称(個別)
        accomInfoZeroSet.setMonitorEquipNm2Bkup("");
        // 設置フロア名称
        accomInfoZeroSet.setFloorNmBkup("");
        // ビル名称
        accomInfoZeroSet.setBilNmBkup(AccomInfoDetailBO.TBSE_B);
        // ビルランクの設定
        accomInfoZeroSet.setBilRankBkup("");

        return accomInfoZeroSet;
    }

    /**
     * <p>[概 要] Ｂ系装置情報ビル名称全角マイナスデータ設定処理です。</p>
     * <p>[詳 細] データが取得出来なかった場合の値を設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @return Ｂ系装置情報ビル名称全角マイナスデータ設定値
     */
    private AccomInfoDetailBO accomInfoBillMinusBkup() {
        // ＢＯに空データを格納
        AccomInfoDetailBO accomInfoZeroSet = new AccomInfoDetailBO();

        // 監視装置名称(共有)
        accomInfoZeroSet.setMonitorEquipNm1Bkup("");
        // 監視装置名称(個別)
        accomInfoZeroSet.setMonitorEquipNm2Bkup("");
        // 設置フロア名称
        accomInfoZeroSet.setFloorNmBkup("");
        // ビル名称
        accomInfoZeroSet.setBilNmBkup(PaddingCharConstants.DOUBLE_HYPHEN);
        // ビルランクの設定
        accomInfoZeroSet.setBilRankBkup("");

        return accomInfoZeroSet;
    }

    /**
     * <p>[概 要] ビルランク取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param key 抽出キー
     * @param map ビルランクHapオブジェクト格納オブジェクト
     * @return ビルランク
     */
    private String getValueBillRank(
            String key,
            HashMap map)
    {
        String sisnkaiCd = "";
        sisnkaiCd = (String)map.get(key);
        if (sisnkaiCd == null) {
            // 全角の"？"一文字代入
            sisnkaiCd = PaddingCharConstants.DOUBLE_QUEST;
            if (MHH.isDebug()) {
                MHH.debug("ビルランクの取得処理:全角の？一文字代入");
            }
        }
        return sisnkaiCd;
    }

    /**
     * <p>[概 要] ビルランク取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param map ビルランクHapオブジェクト格納オブジェクト
     * @throws SQLException ＳＱＬ実行に失敗した場合
     */
    private void selectBillRank(
            HashMap map) throws SQLException
    {
        // ビルランク取得処理
        Iterator it = MultipurpCodeManager.getMultipurpCodeIt(conn, MultipurpCodeManager.BILL_RANK);
        HashMap data = null;

        if (it != null) {
            while (it.hasNext()) {
                data = (HashMap) it.next();
                map.put(data.get(MultipurpCodeManager.CODE_PROP),
                        data.get(MultipurpCodeManager.CODE_PROP_NM));
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("mapBlrank = " + map.toString());
        }
    }

    /**
     * <p>[概 要] 簡易ＲＥ情報取得処理です。</p>
     * <p>[詳 細] センタ接続装置からの情報転送装置検索時に使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0023 MA 対応により追加。</p>
     * @param request 収容情報詳細要求電文
     * @param infoTrEquipUnitSet Ｂ系収容情報格納クラス
     * @param receptInfoBO 収容情報詳細検索条件格納クラス
     * @param map ビルランク格納ハッシュマップ
     * @return Ｂ系収容情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException ＳＱＬの実行に失敗した場合
     */
    private AccomInfoDetailBO getBkupReDataByCenterDiv(
            AccomInfoDetailReqMsgBO request,
            AccomInfoDetailBO infoTrEquipUnitSet,
            ReceptInfoBO receptInfoBO,
            HashMap map)
    throws BusinessComponentException,
    EscapeBusinessComponentException,
    SQLException {

        List kanniSyuu = selectKanniSyuu(receptInfoBO);

        if (kanniSyuu.isEmpty()) {
            // 簡易ＲＥ収容情報が取得できなかった場合

            if (infoTrEquipUnitSet.getOblineFlg() == OBLineFlgConstants.FLAG_ON) {
                // 旧Ｂ系接続有無が "有" の場合

                return accomInfoTbseBBkup();
            }

            // 旧Ｂ系接続有無が "無" の場合
            return accomInfoBillMinusBkup();
        }

        // 簡易ＲＥ収容情報が取得できた場合

        // 簡易ＲＥデータを取得する
        ReceptInfoBO kanReBO = (ReceptInfoBO)kanniSyuu.get(0);
        kanReBO.setUserId(request.getUserId());

        List bkupReList = selectBkupREGet(request, kanReBO, map);

        return (AccomInfoDetailBO)bkupReList.get(0);
    }

    /**
     * <p>[概 要] 簡易ＲＥ情報取得処理です。</p>
     * <p>[詳 細] 情報転送装置ユニット、監視装置の場合に使用します。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0023 MA 対応により追加。</p>
     * @param request 収容情報詳細要求電文
     * @param receptInfoBO 収容情報詳細検索条件格納クラス
     * @param map ビルランク格納ハッシュマップ
     * @return Ｂ系収容情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException ＳＱＬの実行に失敗した場合
     */
    private AccomInfoDetailBO getBkupReDataBySoti(
            AccomInfoDetailReqMsgBO request,
            ReceptInfoBO receptInfoBO,
            HashMap map)
    throws BusinessComponentException,
    EscapeBusinessComponentException,
    SQLException {

        List kanniSyuu = selectKanniSyuu(receptInfoBO);

        if (kanniSyuu.isEmpty()) {
            // 簡易ＲＥ収容情報が取得できなかった場合

            // 旧Ｂ系接続有無を取得
            List obLineList = selectObLineFlg(receptInfoBO);
            // 取得できなかったときは空データのＢ系装置情報を設定
            if (obLineList.isEmpty()) {
                return accomInfoBillMinusBkup();
            }

            // 旧Ｂ系接続有無は１件しか存在しないはず
            AccomInfoDetailBO obLine = (AccomInfoDetailBO) obLineList.get(0);

            if (obLine.getOblineFlg() == OBLineFlgConstants.FLAG_ON) {
                // 旧Ｂ系接続有無が "有" の場合

                return accomInfoTbseBBkup();
            }

            // 旧Ｂ系接続有無が "無" の場合
            return accomInfoBillMinusBkup();
        }

        // 簡易ＲＥ収容情報が取得できた場合

        // 簡易ＲＥデータを取得する
        ReceptInfoBO kanReBO = (ReceptInfoBO)kanniSyuu.get(0);
        kanReBO.setUserId(request.getUserId());

        List bkupReList = selectBkupREGet(request, kanReBO, map);

        return  (AccomInfoDetailBO)bkupReList.get(0);
    }

    /**
     * <p>[概 要] 簡易ＲＥ収容情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0023 MA 対応により追加。</p>
     * @param receptInfoBO 収容情報詳細検索条件格納クラス
     * @return 検索結果
     * @throws SQLException ＳＱＬの実行に失敗した場合
     */
    private List selectKanniSyuu(ReceptInfoBO receptInfoBO)
    throws SQLException {

        // 簡易ＲＥ収容情報Enから簡易ＲＥ収容情報取得処理実行
        AccomInfoDetailBkupXferDAO bkupXferGetDAO = new AccomInfoDetailBkupXferDAO();
        return (List) bkupXferGetDAO.select(conn, receptInfoBO);
    }

    /**
     * <p>[概 要] 旧Ｂ系接続有無取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0023 MA 対応により追加。</p>
     * @param receptInfoBO 収容情報詳細検索条件格納クラス
     * @return 検索結果
     * @throws SQLException ＳＱＬの実行に失敗した場合
     */
    private List selectObLineFlg(ReceptInfoBO receptInfoBO)
    throws SQLException {

        // 簡易ＲＥ収容情報Enから簡易ＲＥ収容情報取得処理実行
        AccomInfoDetailXferOblineFlgDAO dao = new AccomInfoDetailXferOblineFlgDAO();
        return (List) dao.select(conn, receptInfoBO);
    }
}

/*
 * $Log: AccomInfoDetailBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
