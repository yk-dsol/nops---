package jp.co.ntt_f.ops.operation.bizcomponent.monitoring.powerfailinfodisp.powerfailinfodisp;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.RecvElecTypeConstants;
import jp.co.ntt_f.ops.common.constants.PaddingCharConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailinfodisp.powerfailinfodisp.PowerfailInfoDispBO;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailinfodisp.powerfailinfodisp.PowerfailInfoDispReqMsgBO;
import jp.co.ntt_f.ops.message.cs.monitoring.powerfailinfodisp.powerfailinfodisp.PowerfailInfoDispRsltMsgBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 停電情報表示ビジネスコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 機能名称が「停電」→「受電形態」に変更されています。(v2_2-05)。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/08/23 CWK2-0082 FC2 対応。
 *            2007/01/26 v2_2-05 変更。
 *            2007/03/02   CW22-0071 SIバグ修正</p>
 * <p>Copyright(c) 2005,2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 田島 邦彦
 * @author 2006/08/23 鈴木 加奈 CWK2-0082 FC2 メッセージ変更
 * @author 2007/01/26 鄭林琳 v2_2-05 変更
 * @author 2007/03/02 鄭林琳 CW22-0071 SIバグ修正
 */
public class PowerfailInfoDispBC extends AbstractOperationBusinessComponent {
    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: PowerfailInfoDispBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "停電情報表示";

    /**
     * ビル情報の検索結果が 0 の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_NOTFOUND = "CZ00106";

    // v2_2-05 削除開始
    /**
     * 画面用のエラーメッセージＩＤ（該当ビルでは停電警報が既に復旧し、停電情報が取得できない状態）です。
     */
    //private static final String POWER_NO_DATA_FOUND = "CA01003";

    /**
     * ログ用のエラーメッセージＩＤ（該当ビルでは停電警報が既に復旧し、停電情報が取得できない状態）です。
     */
    // CWK2-0082 FC2 修正行
    //private static final String POWER_NO_DATA_FOUND_LOG = "CA01004";
    //private static final String POWER_NO_DATA_FOUND_LOG = "LA01004";
    // v2_2-05 削除終了

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
        .getMessageHandlingHelper(PowerfailInfoDispBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public PowerfailInfoDispBC(BusinessComponentContext context) {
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

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 停電情報表示要求電文取得
        PowerfailInfoDispReqMsgBO request = (PowerfailInfoDispReqMsgBO) context
            .get(ICsMessage.REQUEST_MESSAGE_KEY);

        // 結果電文を生成
        PowerfailInfoDispRsltMsgBO response = new PowerfailInfoDispRsltMsgBO(request);

        try {

            // コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // ビル情報の取得
            List bilList = getBillInfo(conn, request, response);
            PowerfailInfoDispBO powerfailBO = (PowerfailInfoDispBO)bilList.get(0);

            // 結果電文補助Hapクラスを生成 ビルランク用
            HashMap map = new HashMap();

            // ビルランク取得
            selectBillRank(conn, map);

            // ビルランク設定
            String powDispBillRank = getValueBillRank(
                    String.valueOf(powerfailBO.getBilRankCd()),
                    map);
            powerfailBO.setBilRankNm(powDispBillRank);

            //取得した結果(ビル情報)を格納
            response.setBilInfoBO(powerfailBO);

            // v2_2-05 削除開始
            //停電情報を取得
            //List powList = getPowerfailInfo(conn, request, response);
            //
            //取得した結果(停電情報)を格納
            //response.setPowerfailInfoBOList(powList);
            // v2_2-05 削除終了

            // v2_2-05 追加開始
            // 結果電文補助Hapクラスを生成「受電形態名称汎用」用
            HashMap jyudenMap = new HashMap();

            // 受電形態名称汎用取得
            selectJyudenKeitaiNmHanyou(conn, jyudenMap);
            // v2_2-05 追加終了

            //共有ビルを取得
            List comList = getComBillInfo(conn, request);

            List comListResult = new ArrayList();

            //v2_2-05 変更開始
            //for (int i = 0; i < comList.size(); i++) {
            //    PowerfailInfoDispBO powInfoSet = (PowerfailInfoDispBO)comList.get(i);
            //    // ビルランク設定
            //    String powDispBodyBillRank = getValueBillRank(
            //            String.valueOf(powInfoSet.getBilRankCd()),
            //            map);
            //    powInfoSet.setBilRankNm(powDispBodyBillRank);
            //
            //    comListResult.add(powInfoSet);
            //}

            if (comList.size() > 0) {
                for (int i = 0; i < comList.size(); i++) {
                    PowerfailInfoDispBO powInfoSet = (PowerfailInfoDispBO)comList.get(i);
                    // ビルランク設定
                    String powDispBodyBillRank = getValueBillRank(
                            String.valueOf(powInfoSet.getBilRankCd()),
                            map);
                    powInfoSet.setBilRankNm(powDispBodyBillRank);

                    //受電形態名称汎用設定
                    String powDispBodyJyudennNm = getValueBillRank(
                            String.valueOf(powInfoSet.getJyudennKeitaiNmCd()),
                            jyudenMap);
                    powInfoSet.setJyudennKeitai(powDispBodyJyudennNm);

                    comListResult.add(powInfoSet);
                }
            } else {

                //受電形態名称CD設定
                powerfailBO.setJyudennKeitaiNmCd(RecvElecTypeConstants.BUSINES_RECVELEC);
                //受電形態名称汎用設定
                powerfailBO.setJyudennKeitai((String)jyudenMap.
                        get(String.valueOf(RecvElecTypeConstants.BUSINES_RECVELEC)));
                comListResult.add(powerfailBO);
            }
            //v2_2-05 変更終了

            //取得した結果(共有ビル)を格納
            response.setCommonBilInfoList(comListResult);

            // 処理ステータスを結果電文へ格納
            response.setProcessResult(ProcessResultConstants.NORMAL);
            //値を設定 クライアント側へ送信
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, response);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

        } catch (EscapeBusinessComponentException e) {

            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, response);

            throw e;
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }

    /**
     * <p>[概 要] ビル情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param request 停電情報表示要求電文
     * @param response 停電情報表示結果電文
     * @return ビル情報
     * @throws SQLException ビル情報の取得に失敗した場合
     * @throws EscapeBusinessComponentException ビル情報の取得に失敗した場合
     */
    private List getBillInfo(
            DBConnection conn,
            PowerfailInfoDispReqMsgBO request,
            PowerfailInfoDispRsltMsgBO response)
    throws SQLException, EscapeBusinessComponentException {

        List ret = null;

        // ビル情報取得条件格納クラス
        PowerfailInfoDispBO dispBO = new PowerfailInfoDispBO();

        dispBO.setBilId(request.getBillId());

        //停電情報表示上部テキストボックス用データを検索しビル情報を取得
        PowerfailInfoDispBillDAO billDAO =
            new PowerfailInfoDispBillDAO(request.getUserId());

        ret = (List)billDAO.select(conn, dispBO);

        // 該当データなし
        if (ret.isEmpty()) {

            // 警告情報を結果電文へ格納
            response.setDialogMessageId(MESSAGE_ID_NOTFOUND);
            response.setDialogMessage(MessageHandlerUtil
                            .getMessage(MESSAGE_ID_NOTFOUND));
            response.setProcessResult(ProcessResultConstants.ERROR);

            throw new EscapeBusinessComponentException();
        }

        return ret;
    }

    /**
     * <p>[概 要] 停電情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-05 削除</p>
     * @param conn ＤＢコネクション
     * @param request 停電情報表示要求電文
     * @param response 停電情報表示結果電文
     * @return 停電情報
     * @throws SQLException 停電情報の取得に失敗した場合
     * @throws EscapeBusinessComponentException 停電情報の取得に失敗した場合
     */
    //private List getPowerfailInfo(
    //        DBConnection conn,
    //        PowerfailInfoDispReqMsgBO request,
    //        PowerfailInfoDispRsltMsgBO response)
    //throws SQLException, EscapeBusinessComponentException {
    //
    //    List ret = null;
    //
    //    // 停電情報取得条件格納クラス
    //    PowerfailInfoDispBO dispBO = new PowerfailInfoDispBO();
    //
    //    dispBO.setBilId(request.getBillId());
    //
    //    //停電情報表示上部テーブルを検索し「停電情報」を取得
    //    PowerfailInfoDispHeadDAO powerSelDao =
    //        new PowerfailInfoDispHeadDAO(request.getUserId());
    //
    //    ret = (List) powerSelDao.select(conn, dispBO);
    //
    //    // 該当データなし
    //    if (ret.isEmpty()) {
    //
    //        // エラー時のメッセージ
    //        String [] strErrMessageValues = new String[1];
    //        strErrMessageValues[0] = request.getBillId();
    //        // ログ出力
    //        InformationLogHelper logHelper = new InformationLogHelper();
    //        logHelper.setExecutorName(FUNCTION_NAME);
    //        logHelper.setUserId(request.getUserId());
    //        logHelper.setMessageId(POWER_NO_DATA_FOUND_LOG);
    //        logHelper.setMessageValues(strErrMessageValues);
    //        logHelper.writeLog();
    //
    //        // 警告情報を結果電文へ格納
    //        response.setDialogMessageId(POWER_NO_DATA_FOUND);
    //        response.setDialogMessage(MessageHandlerUtil
    //                            .getMessage(POWER_NO_DATA_FOUND));
    //        response.setProcessResult(MonitoringProcessResultConstants.POWER_NO_DATA_FOUND);
    //
    //        throw new EscapeBusinessComponentException();
    //    }
    //
    //    return ret;
    //}

    /**
     * <p>[概 要] 共有ビル情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param request 受電形態情報表示要求電文
     * @return 共有ビル情報
     * @throws SQLException ビル情報の取得に失敗した場合
     */
    private List getComBillInfo(
            DBConnection conn,
            PowerfailInfoDispReqMsgBO request)
    throws SQLException {

        // ビル情報取得条件格納クラス
        PowerfailInfoDispBO commonBO = new PowerfailInfoDispBO();

        commonBO.setBilId(request.getBillId());

        // 受電形態情報表示下部テーブルを検索し「共有ビル」を取得
        PowerfailInfoDispBodyDAO commonSelDao =
            new PowerfailInfoDispBodyDAO(request.getUserId());

        // v2_2-05 変更開始
        //return (List) commonSelDao.select(conn, commonBO);

        // 共有親ビル情報リストを取得する
        List oyaBilList = (List) commonSelDao.select(conn, commonBO);

        List comList = new ArrayList();
        // 子ビル情報DAOを取得する
        PowerfailInfoDispBodySubBilDAO comSelSubBilDao =
            new PowerfailInfoDispBodySubBilDAO(request.getUserId());
        // 子ビル情報リスト
        List comSubBilList;
        if (oyaBilList != null && oyaBilList.size() > 0) {

            for (int i = 0; i < oyaBilList.size(); i++) {
                // 親ビル情報取得
                PowerfailInfoDispBO oyaBilInfo = (PowerfailInfoDispBO)oyaBilList.get(i);
                // 親ビル情報を共有ビル情報リストへ格納
                comList.add(oyaBilInfo);
                // 親ビルの受電形態名称CDに"0"を設定する
                oyaBilInfo.setJyudennKeitaiNmCd(RecvElecTypeConstants.BUSINES_RECVELEC);
                // 子ビル情報取得処理(新規DAOを呼び出す)
                comSubBilList = new ArrayList();
                comSubBilList = (List)comSelSubBilDao.select(conn, oyaBilInfo);
                // 子ビル情報を共有ビル情報リストへ格納
                comList.addAll(comSubBilList);
            }
        }

        return comList;
        // v2_2-05 変更終了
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
     * <p>[概 要] ビルランク取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param key 抽出キー
     * @param map ビルランクHapオブジェクト格納オブジェクト
     * @return ビルランク
     */
    private String getValueBillRank(
            String key,
            HashMap map) {

        String sisnkaiCd = "";
        sisnkaiCd = (String)map.get(key);
        if (sisnkaiCd == null) {
            // 全角の"？"一文字代入
            sisnkaiCd = PaddingCharConstants.DOUBLE_QUEST;
        }
        return sisnkaiCd;
    }

    /**
     * <p>[概 要] ビルランク取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param map ビルランクHapオブジェクト格納オブジェクト
     * @throws SQLException ＳＱＬ実行に失敗した場合
     */
    private void selectBillRank(
            DBConnection conn,
            HashMap map)
    throws SQLException {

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
     * <p>[概 要] 受電形態名称汎用取得処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] v2_2-05 追加</p>
     * @param conn ＤＢコネクション
     * @param map 受電形態名称汎用Mapオブジェクト格納オブジェクト
     * @throws SQLException ＳＱＬ実行に失敗した場合
     */
    private void selectJyudenKeitaiNmHanyou(
            DBConnection conn,
            HashMap map)
    throws SQLException {

        // 受電形態名称汎用取得処理
        Iterator it = MultipurpCodeManager.getMultipurpCodeIt(conn, MultipurpCodeManager.RECEIVED_TYPE);
        HashMap data = null;

        if (it != null) {
            while (it.hasNext()) {
                data = (HashMap) it.next();
                map.put(data.get(MultipurpCodeManager.CODE_PROP),
                        // CW22-0071 SI変更開始
                        //data.get(MultipurpCodeManager.CODE_PROP_NM));
                        data.get(MultipurpCodeManager.CODE_PROP1));
                        // CW22-0071 SI変更終了
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("mapJyudenKeitaiNmHanyou = " + map.toString());
        }
    }
}

/*
 * $Log: PowerfailInfoDispBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
