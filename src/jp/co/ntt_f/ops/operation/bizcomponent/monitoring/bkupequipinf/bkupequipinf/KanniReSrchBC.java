package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.bkupequipinf.bkupequipinf;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.HashMap;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.message.cs.monitoring.bkupequipinfo.bkupequipinfo.BkupEquipInfoReqMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.bkupequipinfo.bkupequipinfo.BkupEquipInfoRsltMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.bkupequipinfo.bkupequipinfo.BkupEquipInfoRsltMsgHeaderBO;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.misc.StringUtil;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;

/**
 * <p>[概 要] Ｂ系装置情報検索コンポーネントです。</p>
 * <p>[詳 細] Ｂ系装置情報検索を担うクラスです。
 *            各DAOクラスを呼び出し、検索結果を返します。</p>
 * <p>[備 考] Ｂ系装置情報検索トランザクションクラスから呼び出されます。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 橋本 浩一
 */
public class KanniReSrchBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: KanniReSrchBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "Ｂ系装置情報処理";

    /**
     * 画面用のエラーメッセージＩＤ（該当データ無し）です。
     */
    private static final String NODATA_ERROR = "CZ00106";

    /**
     * エラーメッセージＩＤ（該当データ無し）です。
     */
    private static final String NODATA_ERROR_LOG = "LZ00108";

    /**
     * エラーメッセージＩＤ（パラメータの設定誤り）です。
     */
    private static final String PARAM_ERROR_LOG = "LZ00111";

    /**
     * 該当データ無しの時のメインの対象テーブル名です。
     */
    private static final String E_KANNIRE = "E_KANNIRE";

    /**
     * パラメータの設定誤りの時のメインの変数名です。
     */
    private static final String SOTI_ID_NM = "SotiIdNm";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(KanniReSrchBC.class);

    /**
     * コネクションです。
     */
    private DBConnection conn;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public KanniReSrchBC(BusinessComponentContext context) {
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

        try {
            // 要求電文の取得
            BkupEquipInfoReqMsgBO req = (BkupEquipInfoReqMsgBO) context
                            .get(ICsMessage.REQUEST_MESSAGE_KEY);

            // 結果電文を生成
            BkupEquipInfoRsltMsgBO rslt = new BkupEquipInfoRsltMsgBO(req);

            // 結果電文補助クラスを生成
            BkupEquipInfoRsltMsgHeaderBO rsltHeaderBO = new BkupEquipInfoRsltMsgHeaderBO();

            // 結果電文補助Hapクラスを生成
            HashMap map = new HashMap();

            // コネクションの取得
            conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            if (MHH.isDebug()) {
                MHH.debug("簡易ＲＥ取得処理:selectKanniRe start");
            }
            // 簡易ＲＥ取得処理
            List lstRe = (List)selectKanniRe(context,
                        req,
                        rslt,
                        rsltHeaderBO,
                        map);
            rsltHeaderBO = (BkupEquipInfoRsltMsgHeaderBO)lstRe.get(0);
            if (MHH.isDebug()) {
                MHH.debug("簡易ＲＥ取得処理:selectKanniRe end");
            }
            // データ（ヘッダ）を応答に設定
            rslt.setBeInfoRsltHeaderBO(rsltHeaderBO);

            if (MHH.isDebug()) {
                MHH.debug("簡易ＲＥ収容情報取得処理:start");
            }
            // 簡易ＲＥ収容情報取得処理
            List preLstReSyuu = (List)selectKanniSyuu(context,
                        req,
                        rslt,
                        map);
            // 自ビル装置を先頭へ集める
            List preLstReSyuuWork = updMyBillSotiVal(rsltHeaderBO.getBillId(), preLstReSyuu);
            // SNMP装置を先頭へ集める
            List lstReSyuu = updSnmpSotiVal(preLstReSyuuWork);
            // 収容情報件数に初期値を設定
            rslt.setBeInfoRsltBodyCnt(0);
            // 簡易ＲＥ配下の情報で収容情報を作成
            createSyuuInfo(context,
                    req,
                    rslt,
                    map,
                    lstReSyuu);
            if (MHH.isDebug()) {
                MHH.debug("簡易ＲＥ配下の情報取得処理:end");
            }

            // 処理ステータスを結果電文へ格納
            rslt.setProcessResult(ProcessResultConstants.NORMAL);

            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, rslt);
            if (MHH.isDebug()) {
                MHH.debug("簡易ＲＥ情報取得処理:結果電文をコンポーネントコンテキストに格納");
            }

        } catch (ClassCastException e) {
            if (MHH.isDebug()) {
                MHH.debug("ClassCastException IN: Error:doMain " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (BusinessComponentException e) {
            if (MHH.isDebug()) {
                MHH.debug("BusinessComponentException IN:doMain Error: " + e.toString());
            }
            throw e;
        } catch (EscapeBusinessComponentException e) {
            if (MHH.isDebug()) {
                MHH.debug("EscapeBusinessComponentException IN:doMain Error: " + e.toString());
            }
            throw e;
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN: Error:doMain " + e.toString());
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
     * <p>[概 要] 簡易ＲＥ取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param rsltHeaderBO 結果電文補助オブジェクト格納オブジェクト
     * @param map 結果電文補助Hapオブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @return 簡易ＲＥ情報
     */
    private Collection selectKanniRe(
            BusinessComponentContext context,
            BkupEquipInfoReqMsgBO req,
            BkupEquipInfoRsltMsgBO rslt,
            BkupEquipInfoRsltMsgHeaderBO rsltHeaderBO,
            HashMap map) throws BusinessComponentException, EscapeBusinessComponentException
    {
        List array = new ArrayList();
        // 簡易ＲＥ取得処理
        try {

            // 共通情報取得
            String userId = req.getUserId();

            // 画面からの検索条件取得
            String sotiId = req.getSotiId();

            // エラー時のメッセージ
            String [] strErrMessageValues = new String[2];
            strErrMessageValues[0] = E_KANNIRE;
            strErrMessageValues[1] = sotiId;

            // ＤＢ検索オブジェクトを生成
            BEInfoSrchSotiIdBO beInfoSrchSotiIdBO = new BEInfoSrchSotiIdBO();

            // ログ出力情報格納
            beInfoSrchSotiIdBO.setUserId(userId);

            // 検索条件格納
            beInfoSrchSotiIdBO.setSotiId(sotiId);

            // 簡易ＲＥ取得処理実行
            KanniReGetDAO kanniReGetDAO = new KanniReGetDAO();
            if (MHH.isDebug()) {
                MHH.debug("簡易ＲＥ取得処理実行:start");
            }
            List kanniReGetList = (List) kanniReGetDAO.select(conn, beInfoSrchSotiIdBO);
            if (MHH.isDebug()) {
                MHH.debug("簡易ＲＥ取得処理実行:end");
            }
            // 簡易ＲＥ取得処理実行結果受け取り件数判定
            if (MHH.isDebug()) {
                MHH.debug("簡易ＲＥ取得処理実行結果受け取り件数判定:kanniReGetCnt: " + kanniReGetList.size());
            }
            if (kanniReGetList.size() > 0) {
                if (MHH.isDebug()) {
                    MHH.debug("簡易ＲＥ取得処理実行結果補助処理:Start ");
                }
                // 結果電文補助クラスで受け取り
                rsltHeaderBO = (BkupEquipInfoRsltMsgHeaderBO) kanniReGetList.get(0);

                // ＤＢ検索オブジェクトを生成
                // 資産管理会社名称（ビル）取得のためのＤＢ検索オブジェクト
                BEInfoSrchSisnCdBO beInfoSrchSisnCdBO = new BEInfoSrchSisnCdBO();

                // ログ出力情報格納
                beInfoSrchSisnCdBO.setUserId(userId);

                // ビルランク取得
                selectBillRank(map);

                // ビルランクの設定
                String getKey = Integer.toString(rsltHeaderBO.getBlRankCd());
                String sisnkaiCd = getValueBillRank(getKey, map);
                rsltHeaderBO.setSBlRankCd(sisnkaiCd);

                // 資産管理会社名称（ビル）取得のために資産管理会社CDを取得
                eSisnKaiGet(
                        context,
                        req,
                        rslt,
                        rsltHeaderBO);

                array.add(rsltHeaderBO);
                if (MHH.isDebug()) {
                    MHH.debug("簡易ＲＥ取得処理実行結果補助処理:End ");
                    MHH.debug("rsltHeaderBO =" + rsltHeaderBO.toString());
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug("簡易ＲＥ取得処理実行:DATA NOT FOUNT.");
                    MHH.debug("エラー情報を結果電文へ格納:start ");
                }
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
                throw new EscapeBusinessComponentException();
            }
        } catch (ClassCastException e) {
            if (MHH.isDebug()) {
                MHH.debug("ClassCastException IN:selectKanniRe Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("SQLException IN:selectKanniRe Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN:selectKanniRe Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug("selectKanniRe success");
        }
        return array;
    }

    /**
     * <p>[概 要] 簡易ＲＥ収容情報取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param map 結果電文補助Hapオブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @return 簡易ＲＥ情報
     */
    private Collection selectKanniSyuu(
            BusinessComponentContext context,
            BkupEquipInfoReqMsgBO req,
            BkupEquipInfoRsltMsgBO rslt,
            HashMap map) throws BusinessComponentException, EscapeBusinessComponentException
    {
        List kanniReGetList = new ArrayList();
        // 簡易ＲＥ収容情報処理
        try {

            // 共通情報取得
            String userId = req.getUserId();

            // 画面からの検索条件取得
            String sotiId = req.getSotiId();

            // ＤＢ検索オブジェクトを生成
            BEInfoSrchSotiIdBO beInfoSrchSotiIdBO = new BEInfoSrchSotiIdBO();

            // ログ出力情報格納
            beInfoSrchSotiIdBO.setUserId(userId);

            // 検索条件格納
            beInfoSrchSotiIdBO.setSotiId(sotiId);

            // 簡易ＲＥ収容情報取得処理実行
            KanniSyuuGetDAO kanniSyuuGetDAO = new KanniSyuuGetDAO();
            if (MHH.isDebug()) {
                MHH.debug("簡易ＲＥ収容情報取得処理実行:start");
            }
            kanniReGetList = (List) kanniSyuuGetDAO.select(conn, beInfoSrchSotiIdBO);
            if (MHH.isDebug()) {
                MHH.debug("簡易ＲＥ収容情報取得処理実行:end");
            }
        } catch (ClassCastException e) {
            if (MHH.isDebug()) {
                MHH.debug("ClassCastException IN:selectKanniSyuu Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("SQLException IN:selectKanniSyuu Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN:selectKanniSyuu Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug("selectKanniSyuu success");
        }
        return kanniReGetList;
    }

    /**
     * <p>[概 要] 簡易ＲＥ取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param map 結果電文補助Hapオブジェクト格納オブジェクト
     * @param lstReSyuu 簡易RE収容情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void createSyuuInfo(
            BusinessComponentContext context,
            BkupEquipInfoReqMsgBO req,
            BkupEquipInfoRsltMsgBO rslt,
            HashMap map,
            List lstReSyuu) throws BusinessComponentException, EscapeBusinessComponentException {
        // 簡易ＲＥ収容情報取得処理実行結果受け取り件数判定
        if (MHH.isDebug()) {
            MHH.debug("簡易ＲＥ収容情報取得処理実行結果受け取り件数判定:lstReSyuuCnt: " + lstReSyuu.size());
            MHH.debug("簡易ＲＥ配下の情報取得処理:start");
        }
        // 簡易ＲＥ配下の情報取得処理結果格納用
        LinkedHashMap syuuBodyBillMap = new LinkedHashMap();
        for (int i = 0; i < lstReSyuu.size(); i++) {
            BkupEquipInfoRsltMsgHeaderBO rsltHeaderSyuu =
                (BkupEquipInfoRsltMsgHeaderBO)lstReSyuu.get(i);
            if (MHH.isDebug()) {
                MHH.debug("SnmpSotiId =" + rsltHeaderSyuu.getSnmpSotiId());
                MHH.debug("XferId =" + rsltHeaderSyuu.getXferId());
            }
            // 簡易ＲＥ配下の情報取得処理のための判定
            if (rsltHeaderSyuu.getSnmpSotiId() != null) {
                if (MHH.isDebug()) {
                    MHH.debug("配下はSNMP:start");
                    MHH.debug("配下はSNMP:監視装置の取得:start:iSotiIdNm = 2");
                }
                // 配下はSNMP
                // 監視装置の取得
                List preESotiGetList = selectSotiGet(context,
                            req,
                            rslt,
                            rsltHeaderSyuu,
                            BEInfoSrchSotiIdBO.SNMP_NUM);
                // 自ビル装置を先頭へ集める
                List eSotiGetList = updMyBillSotiVal(rsltHeaderSyuu.getBillId(), preESotiGetList);
                if (MHH.isDebug()) {
                    MHH.debug("配下はSNMP:監視装置の取得:end");
                    MHH.debug("配下はSNMP:不足データ補足処理:start");
                }
                // 不足データを補うためにcreateBodyBill処理
                ArrayList resList = createBodyBill(
                        eSotiGetList,
                        context,
                        req,
                        rslt,
                        map);
                if (MHH.isDebug()) {
                    MHH.debug("配下はSNMP:不足データ補足処理:end");
                    MHH.debug("配下はSNMP:データ（ボディ）を応答に設定:start");
                }
                // データ（ボディ）件数判定
                if (MHH.isDebug()) {
                    MHH.debug("createSyuuInfo:i = " + i + ":配下はSNMP:iCnt = " + resList.size());
                }
                // データ（ボディ）を応答に設定
                for (int j = 0; j < resList.size(); j++) {
                    BkupEquipInfoRsltMsgHeaderBO rsltHeaderBO  = (BkupEquipInfoRsltMsgHeaderBO)resList.get(j);
                    // 重複データチェック
                    if (syuuBodyBillMap.get(rsltHeaderBO.getKeySotiId()) == null) {
                        // 重複データ出ない場合は追加を行なう
                        syuuBodyBillMap.put(rsltHeaderBO.getKeySotiId(), resList.get(j));
                    }
                }
                if (MHH.isDebug()) {
                    MHH.debug("配下はSNMP:データ（ボディ）を応答に設定:end");
                }
            } else if (rsltHeaderSyuu.getXferId() != null) {
                if (MHH.isDebug()) {
                    MHH.debug("配下は情報転送装置ないしは情報転送装置ユニットないしは監視装置:start");
                    MHH.debug("配下は情報転送装置ないしは情報転送装置ユニット:情報転送装置の取得処理:start");
                }
                // 配下は情報転送装置ないしは情報転送装置ユニットないしは監視装置
                // 情報転送装置ユニット配下の値の存在判定
                // 情報転送装置の取得処理
                List preESotiGetXferList = selectXferGet(context,
                            req,
                            rslt,
                            rsltHeaderSyuu);
                if (MHH.isDebug()) {
                    MHH.debug("配下は情報転送装置ないしは情報転送装置ユニット:情報転送装置の取得処理:end");
                    MHH.debug("配下は情報転送装置ないしは情報転送装置ユニット:情報転送装置の情報で情報転送装置ユニットの情報取得処理:start");
                }
                List eSotiUnitGetList = new ArrayList();
                if (preESotiGetXferList.size() > 0) {
                    // 自ビル装置を先頭へ集める
                    List eSotiGetList = updMyBillSotiVal(rsltHeaderSyuu.getBillId(), preESotiGetXferList);
                    // 情報転送装置の情報で情報転送装置ユニットの情報取得処理
                    eSotiUnitGetList = selectXferUnitGet(
                            eSotiGetList,
                            context,
                            req,
                            rslt,
                            rsltHeaderSyuu);
                }
                List resList = new ArrayList();
                if (eSotiUnitGetList.size() > 0) {
                    if (MHH.isDebug()) {
                        MHH.debug("配下は情報転送装置ないしは情報転送装置ユニット:情報転送装置の情報で情報転送装置ユニットの情報取得処理:end");
                        MHH.debug("配下は情報転送装置ないしは情報転送装置ユニット:不足データ補足処理:start");
                    }
                    // 不足データを補うためにcreateBodyBill処理
                    resList = createBodyBill(
                            eSotiUnitGetList,
                            context,
                            req,
                            rslt,
                            map);
                    if (MHH.isDebug()) {
                        MHH.debug("配下は情報転送装置ないしは情報転送装置ユニット:不足データ補足処理:end");
                        MHH.debug("配下は情報転送装置ないしは情報転送装置ユニット:データ（ボディ）を応答に設定:start");
                    }
                }
                // データ（ボディ）件数判定
                if (MHH.isDebug()) {
                    MHH.debug("createSyuuInfo:i = " + i + ":配下は情報転送装置ないしは情報転送装置ユニット:iCnt = " + resList.size());
                }
                for (int j = 0; j < resList.size(); j++) {
                    BkupEquipInfoRsltMsgHeaderBO rsltHeaderBO  = (BkupEquipInfoRsltMsgHeaderBO)resList.get(j);
                    // 重複データチェック
                    if (syuuBodyBillMap.get(rsltHeaderBO.getKeySotiId()) == null) {
                        // 重複データ出ない場合は追加を行なう
                        syuuBodyBillMap.put(rsltHeaderBO.getKeySotiId(), rsltHeaderBO);
                    }
                }
                if (MHH.isDebug()) {
                    MHH.debug("配下は情報転送装置ないしは情報転送装置ユニット:データ（ボディ）を応答に設定:end");
                }
            }
        }
        Collection lstUnitDataCol = syuuBodyBillMap.values();
        Iterator lstUnitDataIte = lstUnitDataCol.iterator();
        ArrayList mainUnitData = new ArrayList();
        while (lstUnitDataIte.hasNext()) {
            mainUnitData.add(lstUnitDataIte.next());
        }
        if (MHH.isDebug()) {
            MHH.debug("設定件数：setCnt = " + mainUnitData.size());
        }
        // 取得件数を設定
        rslt.setBeInfoRsltBodyCnt(mainUnitData.size());
        if (mainUnitData.size() > 0) {
            // 取得データを設定
            rslt.setArrayBeInfoRsltBody(mainUnitData);
        }
    }

    /**
     * <p>[概 要] 監視装置取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param rsltHeaderBO 結果電文補助オブジェクト格納オブジェクト
     * @param iSotiIdNm 処理番号
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @return 監視装置情報
     */
    private List selectSotiGet(
            BusinessComponentContext context,
            BkupEquipInfoReqMsgBO req,
            BkupEquipInfoRsltMsgBO rslt,
            BkupEquipInfoRsltMsgHeaderBO rsltHeaderBO,
            int iSotiIdNm) throws BusinessComponentException, EscapeBusinessComponentException
    {
        List mainList = new ArrayList();
        // 監視装置の取得処理
        try {
            // 共通情報取得
            String userId = req.getUserId();

            // ＤＢ検索オブジェクトを生成
            BEInfoSrchSotiIdBO beInfoSrchSotiIdBO = new BEInfoSrchSotiIdBO();

            // ログ出力情報格納
            beInfoSrchSotiIdBO.setUserId(userId);

            // 検索条件格納
            beInfoSrchSotiIdBO.setSotiIdNm(iSotiIdNm);
            // SQLのWHERE句のための振り分け
            switch (iSotiIdNm) {
                case BEInfoSrchSotiIdBO.XFER_NUM:
                    // 情報装置転送の場合
                    beInfoSrchSotiIdBO.setSotiId(rsltHeaderBO.getXferId());
                    if (MHH.isDebug()) {
                        MHH.debug("監視装置取得処理実行:xfer:soti_id = " + beInfoSrchSotiIdBO.getSotiId());
                    }
                    break;
                case BEInfoSrchSotiIdBO.XFERUNIT_NUM:
                    // 装置転送情報ユニットの場合
                    beInfoSrchSotiIdBO.setSotiId(rsltHeaderBO.getXferUnitId());
                    if (MHH.isDebug()) {
                        MHH.debug("監視装置取得処理実行:xfer_unit:soti_id = " + beInfoSrchSotiIdBO.getSotiId());
                    }
                    break;
                case BEInfoSrchSotiIdBO.SNMP_NUM:
                    // SNMPの場合
                    beInfoSrchSotiIdBO.setSotiId(rsltHeaderBO.getSnmpSotiId());
                    if (MHH.isDebug()) {
                        MHH.debug("監視装置取得処理実行:soti:soti_id = " + beInfoSrchSotiIdBO.getSotiId());
                    }
                    break;
                default:
                    if (MHH.isDebug()) {
                        MHH.debug("監視装置取得処理実行:case deafult:ありえない処理です。");
                        MHH.debug("監視装置取得処理実行:case deafult:setSotiIdNm = " + beInfoSrchSotiIdBO.getSotiIdNm());
                        MHH.debug("監視装置取得処理実行:case deafult:soti_id = " + beInfoSrchSotiIdBO.getSotiId());
                    }
                    // エラー時のメッセージ
                    String [] strErrMessageValues = new String[2];
                    strErrMessageValues[0] = SOTI_ID_NM;
                    strErrMessageValues[1] = String.valueOf(iSotiIdNm);
                    // ログ出力
                    ErrorLogHelper logHelper = new ErrorLogHelper();
                    logHelper.setExecutorName(FUNCTION_NAME);
                    logHelper.setUserId(req.getUserId());
                    logHelper.setMessageValues(strErrMessageValues);
                    logHelper.setMessageId(PARAM_ERROR_LOG);
                    logHelper.writeLog();
                    Exception e = new Exception("パラメータエラー");
                    throw new BusinessComponentException(e.getMessage(), e);
            }

            // 監視装置取得処理実行
            ESotiGetDAO eSotiGetDAO = new ESotiGetDAO();
            if (MHH.isDebug()) {
                MHH.debug("監視装置取得処理実行:IN ");
            }
            List eSotiGetList = (List) eSotiGetDAO.select(conn, beInfoSrchSotiIdBO);
            if (MHH.isDebug()) {
                MHH.debug("監視装置取得処理実行:OUT ");
            }

            // 監視装置取得処理実行結果受け取り件数判定
            if (MHH.isDebug()) {
                MHH.debug("監視装置取得処理実行結果受け取り件数判定:eSotiGetCnt = " + eSotiGetList.size());
            }
            if (eSotiGetList.size() > 0) {
                if (MHH.isDebug()) {
                    MHH.debug("監視装置取得処理実行結果受け取り件数判定:eSotiGetCnt > 0 IN ");
                }
                // ArrayListクラスで受け取り
                mainList = eSotiGetList;
            }
        } catch (ClassCastException e) {
            if (MHH.isDebug()) {
                MHH.debug("ClassCastException IN:selectSotiGet Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("SQLException IN:selectSotiGet Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN:selectSotiGet Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug("selectSotiGet success");
        }
        return mainList;
    }

    /**
     * <p>[概 要] 装置情報データ編集処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param getArrayData 処理結果格納オブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param map 結果電文補助Hapオブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @return 装置情報
     */
    private ArrayList createBodyBill(
            List getArrayData,
            BusinessComponentContext context,
            BkupEquipInfoReqMsgBO req,
            BkupEquipInfoRsltMsgBO rslt,
            HashMap map) throws BusinessComponentException, EscapeBusinessComponentException
    {
        ArrayList mainList = new ArrayList();
        // 監視装置の取得処理
        try {
            if (MHH.isDebug()) {
                MHH.debug("監視装置の取得処理:iCnt = " + getArrayData.size());
            }
            for (int i = 0; i < getArrayData.size(); i++) {
                BkupEquipInfoRsltMsgHeaderBO rsltHeaderBO  = (BkupEquipInfoRsltMsgHeaderBO) getArrayData.get(i);
                // ビルランクの設定
                rsltHeaderBO.getBlRankCd();
                String getKey = Integer.toString(rsltHeaderBO.getBlRankCd());
                String sisnkaiCd = getValueBillRank(getKey, map);
                rsltHeaderBO.setSBlRankCd(sisnkaiCd);

                // 資産管理会社名称（ビル）取得のために資産管理会社CDを取得
                eSisnKaiGet(
                        context,
                        req,
                        rslt,
                        rsltHeaderBO);

                // 戻すためにArrayListに詰める
                mainList.add(rsltHeaderBO);
            }
        } catch (ClassCastException e) {
            if (MHH.isDebug()) {
                MHH.debug("ClassCastException IN: Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN: Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug("createBodyBill success");
        }
        return mainList;
    }

    /**
     * <p>[概 要] 資産管理会社取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param rsltHeadBO 結果電文補助オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void eSisnKaiGet(
            BusinessComponentContext context,
            BkupEquipInfoReqMsgBO req,
            BkupEquipInfoRsltMsgBO rslt,
            BkupEquipInfoRsltMsgHeaderBO rsltHeadBO)
    throws BusinessComponentException, EscapeBusinessComponentException
    {
        // 資産管理会社取得処理
        try {
            // 共通情報取得
            String userId = req.getUserId();

            // ＤＢ検索オブジェクトを生成
            // 資産管理会社名称（ビル）取得のためのＤＢ検索オブジェクト
            BEInfoSrchSisnCdBO beInfoSrchSisnCdBO = new BEInfoSrchSisnCdBO();

            // ログ出力情報格納
            beInfoSrchSisnCdBO.setUserId(userId);

            // 資産管理会社名称（ビル）取得のために資産管理会社CDを取得
            beInfoSrchSisnCdBO.setSisnkaiCd(rsltHeadBO.getSisnkaiCd());
            if (MHH.isDebug()) {
                MHH.debug("資産管理会社名称（ビル）取得:資産管理会社CD = " + beInfoSrchSisnCdBO.getSisnkaiCd());
                MHH.debug("資産管理会社名称（ビル）取得処理実行 start ");
            }
            // 資産管理会社名称（ビル）取得処理実行
            ESisnKaiGetDAO eSisnKaiGetDAO = new ESisnKaiGetDAO();
            List eSisnKaiGetList = (List) eSisnKaiGetDAO.select(conn, beInfoSrchSisnCdBO);
            if (MHH.isDebug()) {
                MHH.debug("資産管理会社名称（ビル）取得処理実行 end ");
            }
            int eSisnKaiGetListCnt = ((Integer) eSisnKaiGetList.get(0)).intValue();
            if (MHH.isDebug()) {
                MHH.debug("全角？で資産管理会社名称（ビル）を埋める start ");
            }
            if (eSisnKaiGetListCnt > 0) {
                List eSisnKaiGetListNest = (List) eSisnKaiGetList.get(1);
                if (MHH.isDebug()) {
                    MHH.debug("資産管理会社取得処理:start");
                }
                beInfoSrchSisnCdBO = (BEInfoSrchSisnCdBO) eSisnKaiGetListNest.get(0);
                if (MHH.isDebug()) {
                    MHH.debug("資産管理会社取得処理:end");
                }
                // 取得した値で資産管理会社名称（ビル）を埋める
                rsltHeadBO.setSisnKaiCdBill(beInfoSrchSisnCdBO.getSisnKaiCdNm());
            } else {
                // 全角"？"で資産管理会社名称（ビル）を埋める
                if (MHH.isDebug()) {
                    MHH.debug("全角？で資産管理会社名称（ビル）を埋める");
                }
                rsltHeadBO.setSisnKaiCdBill(
                        StringUtil.rightPadding(
                                PaddingCharConstants.DOUBLE_QUEST, PaddingCharConstants.DOUBLE_QUEST, 40));
            }
            if (MHH.isDebug()) {
                MHH.debug("全角？で資産管理会社名称（ビル）を埋める end ");
            }

        } catch (ClassCastException e) {
            if (MHH.isDebug()) {
                MHH.debug("ClassCastException IN: Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("SQLException IN: Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN: Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug("eSisnKaiGet success");
        }
    }

    /**
     * <p>[概 要] 情報転送装置取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param rsltHeaderSyuu 簡易RE収容情報格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @return 装置情報
     */
    private List selectXferGet(
            BusinessComponentContext context,
            BkupEquipInfoReqMsgBO req,
            BkupEquipInfoRsltMsgBO rslt,
            BkupEquipInfoRsltMsgHeaderBO rsltHeaderSyuu)
    throws BusinessComponentException, EscapeBusinessComponentException
    {
        List xferGetList;
        // 情報転送装置取得処理
        try {
            // 共通情報取得
            String userId = req.getUserId();

            // ＤＢ検索オブジェクトを生成
            BEInfoSrchSotiIdBO beInfoSrchSotiIdBO = new BEInfoSrchSotiIdBO();

            // ログ出力情報格納
            beInfoSrchSotiIdBO.setUserId(userId);

            // 検索条件格納
            beInfoSrchSotiIdBO.setSotiId(rsltHeaderSyuu.getXferId());

            // 情報転送装置取得処理実行
            XferGetDAO xferGetDAO = new XferGetDAO();
            if (MHH.isDebug()) {
                MHH.debug("情報転送装置取得処理実行:start");
            }
            xferGetList = (List) xferGetDAO.select(conn, beInfoSrchSotiIdBO);
            if (MHH.isDebug()) {
                MHH.debug("情報転送装置取得処理実行:end");
            }

            // 監視装置取得処理実行結果受け取り件数判定
            if (MHH.isDebug()) {
                MHH.debug("監視装置取得処理実行結果受け取り件数判定:xferGetListCnt = " + xferGetList.size());
            }
        } catch (ClassCastException e) {
            if (MHH.isDebug()) {
                MHH.debug("ClassCastException IN:selectXferGet Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("SQLException IN:selectXferGet Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN:selectXferGet Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug("selectXferGet success");
        }
        return xferGetList;
    }

    /**
     * <p>[概 要] 情報転送装置ユニット、監視装置取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param getArrayData 取得オブジェクト格納オブジェクト
     * @param context 共有オブジェクト格納オブジェクト
     * @param req 要求電文オブジェクト格納オブジェクト
     * @param rslt 結果電文オブジェクト格納オブジェクト
     * @param rsltHeaderSyuu 簡易RE収容情報格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @return 装置ユニット情報
     */
    private List selectXferUnitGet(
            List getArrayData,
            BusinessComponentContext context,
            BkupEquipInfoReqMsgBO req,
            BkupEquipInfoRsltMsgBO rslt,
            BkupEquipInfoRsltMsgHeaderBO rsltHeaderSyuu)
    throws BusinessComponentException, EscapeBusinessComponentException {
        List returnList = new ArrayList();
        // 情報転送装置ユニット取得処理
        try {
            // 共通情報取得
            String userId = req.getUserId();

            // ＤＢ検索オブジェクトを生成
            BEInfoSrchSotiIdBO beInfoSrchSotiIdBO = new BEInfoSrchSotiIdBO();

            // ログ出力情報格納
            beInfoSrchSotiIdBO.setUserId(userId);

            if (MHH.isDebug()) {
                MHH.debug("情報転送装置ユニット、監視装置取得処理実行:start:xferGetListCnt = " + getArrayData.size());
            }
            for (int i = 0; i < getArrayData.size(); i++) {
                BkupEquipInfoRsltMsgHeaderBO rsltHeaderBO  = (BkupEquipInfoRsltMsgHeaderBO)getArrayData.get(i);
                // 戻すためにArrayListに詰める
                returnList.add(rsltHeaderBO);

                // 情報転送装置→監視装置データを取得
                if (MHH.isDebug()) {
                    MHH.debug("情報転送装置→監視装置データを取得:start:iSotiIdNmJt = 0");
                }
                List preESotiGetListJt = selectSotiGet(context,
                            req,
                            rslt,
                            rsltHeaderSyuu,
                            BEInfoSrchSotiIdBO.XFER_NUM);
                if (MHH.isDebug()) {
                    MHH.debug("情報転送装置→監視装置データを取得:end");
                }
                // 自ビル装置を先頭へ集める
                List eSotiGetListJt = updMyBillSotiVal(rsltHeaderBO.getBillId(), preESotiGetListJt);
                // 監視装置データ取得処理実行結果受け取り件数判定
                if (MHH.isDebug()) {
                    MHH.debug("情報転送装置→監視装置データ取得:監視装置件数判定:xferUESGetLCnt = " + eSotiGetListJt.size());
                }
                for (int j = 0; j < eSotiGetListJt.size(); j++) {
                    BkupEquipInfoRsltMsgHeaderBO rsltHeaderBOUnitSoti =
                        (BkupEquipInfoRsltMsgHeaderBO) eSotiGetListJt.get(j);
                    // 戻すためにArrayListに詰める
                    returnList.add(rsltHeaderBOUnitSoti);
                }

                // 検索条件取得と格納
                beInfoSrchSotiIdBO.setSotiId(rsltHeaderSyuu.getXferId());

                // 情報転送装置ユニット取得処理実行
                XferUnitGetDAO xferUnitGetDAO = new XferUnitGetDAO();
                if (MHH.isDebug()) {
                    MHH.debug("情報転送装置ユニット取得処理実行:start");
                }
                List preXferUnitGetList = (List) xferUnitGetDAO.select(conn, beInfoSrchSotiIdBO);
                if (MHH.isDebug()) {
                    MHH.debug("情報転送装置ユニット取得処理実行:end");
                }
                // 自ビル装置を先頭へ集める
                List xferUnitGetList = updMyBillSotiVal(rsltHeaderBO.getBillId(), preXferUnitGetList);
                // 情報転送装置ユニット取得処理実行結果受け取り件数判定
                for (int j = 0; j < xferUnitGetList.size(); j++) {
                    BkupEquipInfoRsltMsgHeaderBO rsltHeaderBUt =
                        (BkupEquipInfoRsltMsgHeaderBO) xferUnitGetList.get(j);
                    // 戻すためにArrayListに詰める
                    returnList.add(rsltHeaderBUt);
                    // 情報転送装置ユニット取得→監視装置データを取得
                    if (MHH.isDebug()) {
                        MHH.debug("情報転送装置ユニット取得→監視装置データを取得:start");
                    }
                    List preESotiGetList = selectSotiGet(context,
                                req,
                                rslt,
                                rsltHeaderBUt,
                                BEInfoSrchSotiIdBO.XFERUNIT_NUM);
                    if (MHH.isDebug()) {
                        MHH.debug("情報転送装置ユニット取得→監視装置データを取得:end");
                    }
                    // 自ビル装置を先頭へ集める
                    List eSotiGetList = updMyBillSotiVal(rsltHeaderBO.getBillId(), preESotiGetList);
                    // 監視装置取得処理実行結果受け取り件数判定
                    if (MHH.isDebug()) {
                        MHH.debug("情転装置U取得→監視装置Dを取得:情転装U取得結果件数:xFUEGetListCnt = " + eSotiGetList.size());
                    }
                    for (int k = 0; k < eSotiGetList.size(); k++) {
                        BkupEquipInfoRsltMsgHeaderBO rsltHeaderBOUnitSoti =
                            (BkupEquipInfoRsltMsgHeaderBO) eSotiGetList.get(k);
                        // 戻すためにArrayListに詰める
                        returnList.add(rsltHeaderBOUnitSoti);
                    }
                }
            }
        } catch (ClassCastException e) {
            if (MHH.isDebug()) {
                MHH.debug("ClassCastException IN: Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("SQLException IN: Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        } catch (Exception e) {
            if (MHH.isDebug()) {
                MHH.debug("Exception IN: Error: " + e.toString());
            }
            throw new BusinessComponentException(e.getMessage(), e);
        }
        if (MHH.isDebug()) {
            MHH.debug("selectXferUnitGet success");
        }
        return returnList;
    }

    /**
     * <p>[概 要] SNMP装置先頭行移動処理です。</p>
     * <p>[詳 細] 自ビル装置をリストの先頭のほうに集めます。</p>
     * <p>[備 考] 特にありません。</p>
     * @param sotiList 編集前装置情報
     * @return 編集後装置情報
     */
    private List updSnmpSotiVal(List sotiList) {
        List retValueList = new ArrayList();
        LinkedHashSet xferSoti = new LinkedHashSet();
        LinkedHashSet snmpSoti = new LinkedHashSet();

        for (int i = 0; i < sotiList.size(); i++) {
            BkupEquipInfoRsltMsgHeaderBO retValueBO = (BkupEquipInfoRsltMsgHeaderBO)sotiList.get(i);
            if ("".equals(StringUtil.toEmptyString(retValueBO.getSnmpSotiId()))) {
                // 情報転送装置
                xferSoti.add(retValueBO);
            } else {
                // SNMP装置
                snmpSoti.add(retValueBO);
            }
        }

        // まずSNMP装置を追加
        Iterator retValueListIte = snmpSoti.iterator();
        while (retValueListIte.hasNext()) {
            retValueList.add(retValueListIte.next());
        }
        // 情報転送装置を追加
        retValueListIte = xferSoti.iterator();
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
            BkupEquipInfoRsltMsgHeaderBO retValueBO = (BkupEquipInfoRsltMsgHeaderBO)sotiList.get(i);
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
        if (MHH.isDebug()) {
            MHH.debug("ビルランクの設定:start");
        }
        String sisnkaiCd = "";
        sisnkaiCd = (String)map.get(key);
        if (sisnkaiCd == null) {
            // 全角の"？"一文字代入
            sisnkaiCd = PaddingCharConstants.DOUBLE_QUEST;
            if (MHH.isDebug()) {
                MHH.debug("ビルランクの取得処理:全角の？一文字代入");
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("ビルランクの取得:end:" + sisnkaiCd);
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
    private void selectBillRank(HashMap map) throws SQLException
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

}

/*
 * $Log: KanniReSrchBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
