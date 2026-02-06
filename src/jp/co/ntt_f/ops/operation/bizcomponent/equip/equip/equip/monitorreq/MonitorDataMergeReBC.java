package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataCreateNoticeDetailBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateReMdbMessageBO;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] REの差分比較のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2005/12/07 CWK2-0281 対応。
 *            2006/01/10 CWK2-0386 対応。
 *            2006/01/10 CWK2-0292 対応。
 *            2006/02/15 CWK2-0292 対応。
 *            2006/05/15 CWK2-0108SI4 対応。
 *            2006/07/27 CWK2-0015MA 対応。
 *            2007/07/04 故障管理ID:0000257 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 坂田 一弘
 * @author 2006/05/15 広瀬 直之 CWK2-0108SI4 故障対応
 * @author 2006/06/06 広瀬 直之 CWK2-0117FC
 * @author 2006/07/27 広瀬 直之 CWK2-0015MA
 * @author 2007/07/04 井堀 亮佑 故障管理ID:0000257 対応
 */
public final class MonitorDataMergeReBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataMergeReBC.java,v 1.1.1.1 2017/04/26 10:02:10 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(MonitorDataMergeReBC.class);

    /**
     * 処理開始時のメッセージ ID です。
     */
    private static final String INFO_START = "LZ00106";

    /**
     * 処理終了時のメッセージ ID です。
     */
    private static final String INFO_END = "LZ00107";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "REの差分比較機能";

    /**
     * 要求通知情報Listです。
     */
    private List statusList;

    /**
     * WK_KANSI の全リストです。
     */
    List listTwKansiAll = new ArrayList();

    /**
     * 情報転送装置の追加検索条件List(ビル･フロア対応用）です。
     */
    List listEsXferIns = new ArrayList();

    /**
     * 情報転送装置の更検索条件List(ビル･フロア対応用）です。
     */
    List listEsXferUpd = new ArrayList();

    /**
     * 情報転送装置の削除検索条件List(ビル･フロア対応用）です。
     */
    List listEsXferDel = new ArrayList();

    /**
     * 資産管理情報リストです。
     */
    List esSotiBoUnq = new ArrayList();

    /**
     * 監視装置のエラーメッセージパラメータです。
     */
    private static final String SOTI_PRM = "監視装置";

    /**
     * 情報転送装置のエラーメッセージパラメータです。
     */
    private static final String XFER_PRM = "情報転送装置";

    /**
     * 情報転送装置ユニットのエラーメッセージパラメータです。
     */
    private static final String XFERUNIT_PRM = "情報転送装置ユニット";

    /**
     * エラーメッセージに格納するパラメータの配列です。
     */
    Object[] messageParam;

    /**
     * 資産管理情報の取得に失敗した場合に出力する異常ログのメッセージ ID です。
     */
    private static final String SISNKANRI_NON_ERROR = "LA00030";

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public MonitorDataMergeReBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("＿▲" + FUNCTION_NAME + " 開始▲＿");
        }

        MonitorDataCreateReMdbMessageBO req = (MonitorDataCreateReMdbMessageBO) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        DataSakuseiBO dbo = req.getDataSakuseiBO();

        statusList = new ArrayList();

        DBConnection conn = null;
        try {
            conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 監視装置取得
            getTwKansi(conn, dbo);

            try {
                // 情報転送装置の差分
                doEsXfer(conn, dbo);
                // センタ接続装置の差分
                doEsCenterdiv(conn, dbo);
                // 情報転送装置ユニットの差分
                doEsXferunit(conn, dbo);

                // 差分 監視装置
                doEsSoti(conn, dbo);
            } catch (EscapeBusinessComponentException e) {
                req.setProcessResult(ProcessResultConstants.ERROR);
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(dbo.getUserId());
                logHelper.setMessageId(SISNKANRI_NON_ERROR);
                logHelper.setMessageValues(messageParam);
                logHelper.writeLog();

                dbo.setErrorNaiyo(MessageHandlerUtil.getMessage(SISNKANRI_NON_ERROR, messageParam));
                req.setDataSakuseiBO(dbo);
                throw e;
            }

            // 差分 装置階層情報管理
            doEsSouciTree(conn, dbo);
            // 差分 リレー制御
            doEsRelay(conn, dbo);
            // 差分 シリアル制御
            doEsSerial(conn, dbo);
            // 差分 センサー情報
            doEsSensor(conn, dbo);
            // 差分 マクロ警報
            doEsMacroKeiho(conn, dbo);
            // 差分 マクロ警報条件
            doEsMacroKeihj(conn, dbo);
            // 差分 簡易RE収容情報
            doEsKanniSyuu(conn, dbo);
            // 差分 ビル･フロア対応
            doEsBlfloorTaio(conn, dbo);
            // 差分 地気
            doEsChiki(conn, dbo);
            // 差分 計測
            doEsKeisoku(conn, dbo);
            // 差分 設備運転状態
            doEsUntenTm(conn, dbo);
            // 差分 蓄電池名称
            doEsBattNm(conn, dbo);

            req.setNoticeList((ArrayList) statusList);

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (SQLException e) {
            req.setProcessResult(ProcessResultConstants.ERROR);
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] WK_KANSI を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public void getTwKansi(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        TwKansiSelectAllReDAO dao = new TwKansiSelectAllReDAO(getBusinessComponentContext(), dbo.getUserId());
        listTwKansiAll = (ArrayList) dao.select(conn, dbo);
        if (MHH.isDebug()) {
            MHH.debug("◇WK_KANSI◇件数 = " + listTwKansiAll.size());
        }
    }

    /**
     * <p>[概 要] 情報転送装置の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsXfer(DBConnection conn, DataSakuseiBO dbo)
            throws EscapeBusinessComponentException, SQLException {

        // 資産管理情報の有無をチェック
        EsXferSisInfoCheckDAO sisInfoCheckDao
            = new EsXferSisInfoCheckDAO(getBusinessComponentContext(), dbo.getUserId());
        List sisInfoList = (List)sisInfoCheckDao.select(conn, dbo);

        if (sisInfoList.size() > 0) {
            if (MHH.isDebug()) {
                MHH.debug("情報転送装置にて、資産管理会社の取得ができませんでした。");
            }
            EsXferBO esferBO = (EsXferBO)sisInfoList.get(0);
            messageParam = new Object[]{XFER_PRM, esferBO.getXferId()};
            throw new EscapeBusinessComponentException();
        }

        // 情報転送装置の差分情報判定（追加分）
        EsXferInsertSelectReDAO selectDao =
                new EsXferInsertSelectReDAO(getBusinessComponentContext(), dbo.getUserId());

        listEsXferIns = (ArrayList) selectDao.select(conn, dbo);
        insertEsXfer(conn, dbo, listEsXferIns);
        if (MHH.isDebug()) {
            MHH.debug("情報転送装置の差分情報判定（追加分）End   ");
        }

        // 情報転送装置の差分情報判（更新分)_更新前
        EsXferUpdateBeforeReDAO udpBefore =
                new EsXferUpdateBeforeReDAO(getBusinessComponentContext(), dbo.getUserId());
        udpBefore.insert(conn, dbo);
        if (MHH.isDebug()) {
            MHH.debug("情報転送装置の差分情報判定（更新分)_更新前 End   ");
        }

        // 情報転送装置の差分情報判定（更新分)_更新後
        EsXferUpdateAfterSelectReDAO updateAfterDao =
                new EsXferUpdateAfterSelectReDAO(getBusinessComponentContext(), dbo.getUserId());
        listEsXferUpd = (ArrayList) updateAfterDao.select(conn, dbo);
        insertEsXfer(conn, dbo, listEsXferUpd);
        if (MHH.isDebug()) {
            MHH.debug("情報転送装置の差分情報判定（更新分)_更新後 End   ");
        }

        // 情報転送装置の差分情報判定（削除（履歴）分
        EsXferDeleteSelectReDAO delSelectDao =
                new EsXferDeleteSelectReDAO(getBusinessComponentContext(), dbo.getUserId());
        listEsXferDel = (ArrayList) delSelectDao.select(conn, dbo);
        insertEsXfer(conn, dbo, listEsXferDel);
        if (MHH.isDebug()) {
            MHH.debug("情報転送装置の差分情報判定（削除（履歴）分 End   ");
        }
    }

    /**
     * <p>[概 要] 情報転送装置テーブルに追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @param dataList  追加用List
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insertEsXfer(DBConnection conn, DataSakuseiBO dbo, List dataList) throws SQLException {

        EsXferInsertReDAO insertDao = new EsXferInsertReDAO(getBusinessComponentContext(), dbo.getUserId());

        for (int index = 0; index < dataList.size(); index++) {
            EsXferBO xferBo = (EsXferBO) dataList.get(index);
            xferBo.setUserId(dbo.getDataYoukyuId()); // データ作成要求者ＩＤ
            insertDao.insert(conn, xferBo);

            DataCreateNoticeDetailBO noticDetailBo = new DataCreateNoticeDetailBO();

            noticDetailBo.setUpdFileNm("e_xfer".toUpperCase()); // 更新テーブル名
            noticDetailBo.setDataTargetId(String.valueOf(xferBo.getXferRid())); // データ作成対象ID

            if (xferBo.getDataSaFlg() == 4) {
                noticDetailBo.setDataMakingFlag("1"); // データ作成フラグ
            } else if (xferBo.getDataSaFlg() == 6) {
                noticDetailBo.setDataMakingFlag("2"); // データ作成フラグ
            } else {
                noticDetailBo.setDataMakingFlag("9"); // データ作成フラグ
            }

            statusList.add(noticDetailBo);
        }
    }

    /**
     * <p>[概 要] センタ接続装置差分センタ接続装置の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsCenterdiv(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // センタ接続装置の差分情報判定（追加分）
        EsCenterDivInsertSelectReDAO insertSelectDao =
                new EsCenterDivInsertSelectReDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList insData = (ArrayList) insertSelectDao.select(conn, dbo);
        insertEsCenterDiv(conn, dbo, insData);

        if (MHH.isDebug()) {
            MHH.debug("センタ接続装置の差分情報判定（追加分）End   ");
        }

        // センタ接続装置の差分情報判定（更新分)_更新前
        EsCenterDivUpdateBeforeReDAO udpBefore =
                new EsCenterDivUpdateBeforeReDAO(getBusinessComponentContext(), dbo.getUserId());
        udpBefore.insert(conn, dbo);
        if (MHH.isDebug()) {
            MHH.debug("センタ接続装置の差分情報判定（更新分)_更新前 End   ");
        }

        // センタ接続装置の差分情報判定（更新分)_更新後
        EsCenterDivUpdateAfterSelectReDAO updateAfterSelect =
                new EsCenterDivUpdateAfterSelectReDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList udpAfterData = (ArrayList) updateAfterSelect.select(conn, dbo);
        insertEsCenterDiv(conn, dbo, udpAfterData);
        if (MHH.isDebug()) {
            MHH.debug("センタ接続装置の差分情報判定（更新分)_更新後 End   ");
        }

        // センタ接続装置の差分情報判定（削除（履歴）分
        EsCenterDivDeleteSelectReDAO deleteSelectDao =
                new EsCenterDivDeleteSelectReDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList delData = (ArrayList) deleteSelectDao.select(conn, dbo);
        insertEsCenterDiv(conn, dbo, delData);
        if (MHH.isDebug()) {
            MHH.debug("センタ接続装置の差分情報判定（削除（履歴）分 End   ");
        }
    }

    /**
     * <p>[概 要] センタ接続装置テーブルに追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @param dataList  追加用List
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insertEsCenterDiv(DBConnection conn, DataSakuseiBO dbo, List dataList) throws SQLException {

        EsCenterDivInsertReDAO insertDao = new EsCenterDivInsertReDAO(getBusinessComponentContext(), dbo.getUserId());

        for (int index = 0; index < dataList.size(); index++) {
            EsCenterDivBO centerBo = (EsCenterDivBO) dataList.get(index);
            centerBo.setUserId(dbo.getDataYoukyuId()); // データ作成要求者ＩＤ
            insertDao.insert(conn, centerBo);

            DataCreateNoticeDetailBO noticDetailBo = new DataCreateNoticeDetailBO();
            noticDetailBo.setUpdFileNm("e_center_div".toUpperCase()); // 更新テーブル名
            noticDetailBo.setDataTargetId(String.valueOf(centerBo.getCenterDivRid())); // データ作成対象ID
            if (centerBo.getDataSaFlg() == 4) {
                noticDetailBo.setDataMakingFlag("1"); // データ作成フラグ
            } else if (centerBo.getDataSaFlg() == 6) {
                noticDetailBo.setDataMakingFlag("2"); // データ作成フラグ
            } else {
                noticDetailBo.setDataMakingFlag("9"); // データ作成フラグ
            }
            statusList.add(noticDetailBo);
        }
    }

    /**
     * <p>[概 要] 情報転送装置ユニット差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsXferunit(DBConnection conn, DataSakuseiBO dbo)
            throws EscapeBusinessComponentException, SQLException {

        // 資産管理情報の有無をチェック
        EsXferunitSisInfoCheckDAO sisInfoCheckDao =
            new EsXferunitSisInfoCheckDAO(getBusinessComponentContext(), dbo.getUserId());
        List sisInfoList = (List)sisInfoCheckDao.select(conn, dbo);

        if (sisInfoList.size() > 0) {
            if (MHH.isDebug()) {
                MHH.debug("情報転送装置ユニットにて、資産管理会社の取得ができませんでした。");
            }
            EsXferunitBO exferunitBO = (EsXferunitBO)sisInfoList.get(0);
            messageParam = new Object[]{XFERUNIT_PRM, exferunitBO.getXferunitId()};
            throw new EscapeBusinessComponentException();
        }

        TwIfunitSelectDAO ifunitSelectDao = new TwIfunitSelectDAO(getBusinessComponentContext(), dbo.getUserId());
        List ifunitList = (List)ifunitSelectDao.select(conn, dbo);

        for (int i = 0; i < ifunitList.size(); i++) {

            EsXferunitBO unitBO = (EsXferunitBO)ifunitList.get(i);
            EsXferunitExistenceCheckDAO existenceCheckDao = new EsXferunitExistenceCheckDAO(unitBO.getUserId());

            if ((existenceCheckDao.select(conn, unitBO)).size() == 0) {
                // 情報転送装置ユニットの差分情報判定（追加分）
                EsXferunitInsertReDAO insertDao =
                    new EsXferunitInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
                insertDao.insert(conn, unitBO);
                if (MHH.isDebug()) {
                    MHH.debug("情報転送装置ユニットの差分情報判定（追加分）End   ");
                }
            } else {
                // 情報転送装置ユニットの差分情報判定（更新分)_更新前
                EsXferunitUpdateBeforeReDAO updateBeforeDao =
                        new EsXferunitUpdateBeforeReDAO(getBusinessComponentContext(), dbo.getUserId());
                updateBeforeDao.insert(conn, unitBO);
                if (MHH.isDebug()) {
                    MHH.debug("情報転送装置ユニットの差分情報判定（更新分)_更新前 End   ");
                }

                // 情報転送装置ユニットの差分情報判定（更新分)_更新後
                EsXferunitUpdateAfterReDAO updateAfterDao =
                        new EsXferunitUpdateAfterReDAO(getBusinessComponentContext(), dbo.getUserId());
                updateAfterDao.insert(conn, unitBO);
                if (MHH.isDebug()) {
                    MHH.debug("情報転送装置ユニットの差分情報判定（更新分)_更新後 End   ");
                }
            }
        }

        // 情報転送装置ユニットの差分情報判定（削除（履歴）分
        EsXferunitDeleteReDAO deleteDao = new EsXferunitDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());
        deleteDao.insert(conn, dbo);
        if (MHH.isDebug()) {
            MHH.debug("情報転送装置ユニットの差分情報判定（削除（履歴）分 End   ");
        }
    }

    /**
     * <p>[概 要] 計測の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsKeisoku(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("計測Enの事前削除処理→→→→→→");
        }
        // 事前に、監視装置Enですでに履歴化されている装置の計測端子を削除
        EKeisokuPriDeleteReDAO priDelDao = new EKeisokuPriDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = priDelDao.delete(conn, dbo);

        if (MHH.isDebug()) {
            MHH.debug("事前計測削除件数：" + count);
        }

        // 計測の差分情報判定（追加分）
        EsKeiSokuInsertReDAO insertDao = new EsKeiSokuInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        // 計測の差分情報判定（更新分)_更新前
        EsKeiSokuUpdateBeforeReDAO updateBeforeDao =
                new EsKeiSokuUpdateBeforeReDAO(getBusinessComponentContext(), dbo.getUserId());
        // 計測の差分情報判定（更新分)_更新後
        EsKeiSokuUpdateAfterReDAO updateAfterDao =
                new EsKeiSokuUpdateAfterReDAO(getBusinessComponentContext(), dbo.getUserId());
        // 計測の差分情報判定（削除)分
        EsKeiSokuDeleteReDAO deleteDao = new EsKeiSokuDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());

        for (int i = 0; i < listTwKansiAll.size(); i++) {
            EsSotiBO bo = (EsSotiBO) listTwKansiAll.get(i);
            insertDao.insert(conn, bo);
            updateBeforeDao.insert(conn, bo);
            updateAfterDao.insert(conn, bo);
            deleteDao.insert(conn, bo);
        }
        if (MHH.isDebug()) {
            MHH.debug("計測の差分情報判定 End   ");
        }
    }

    /**
     * <p>[概 要] 地気の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsChiki(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("地気Enの事前削除処理→→→→→→");
        }

        // 事前に、監視装置Enですでに履歴化されている装置の地気端子を削除
        EChikiPriDeleteReDAO priDelDao = new EChikiPriDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = priDelDao.delete(conn, dbo);

        if (MHH.isDebug()) {
            MHH.debug("事前地気削除件数：" + count);
        }

        // 地気の差分情報判定（追加分）
        EsChikiInsertReDAO insertDao = new EsChikiInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        // 地気の差分情報判定（更新分)_更新前
        EsChikiUpdateBeforeReDAO updateBeforeDao =
                new EsChikiUpdateBeforeReDAO(getBusinessComponentContext(), dbo.getUserId());
        // 地気の差分情報判定（更新分)_更新後
        EsChikiUpdateAfterReDAO updateAfterDao =
                new EsChikiUpdateAfterReDAO(getBusinessComponentContext(), dbo.getUserId());
        // 地気の差分情報判定（削除)分
        EsChikiDeleteReDAO deleteDao = new EsChikiDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());

        for (int i = 0; i < listTwKansiAll.size(); i++) {
            EsSotiBO bo = (EsSotiBO) listTwKansiAll.get(i);
            insertDao.insert(conn, bo);
            updateBeforeDao.insert(conn, bo);
            updateAfterDao.insert(conn, bo);
            deleteDao.insert(conn, bo);
        }
        if (MHH.isDebug()) {
            MHH.debug("地気の差分情報判定 End   ");
        }
    }

    /**
     * <p>[概 要] 監視装置の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsSoti(DBConnection conn, DataSakuseiBO dbo)
            throws EscapeBusinessComponentException, SQLException {

        // 資産管理情報取得DAO
        EsSotiSelectUniqeReDAO esSotiSelUnqReDao =
                new EsSotiSelectUniqeReDAO(getBusinessComponentContext(), dbo.getUserId());
        // 監視装置の差分情報判定（追加分）
        EsSotiInsertSelectReDAO insSelectDao =
                new EsSotiInsertSelectReDAO(getBusinessComponentContext(), dbo.getUserId());
        // 監視装置の差分情報判定（更新分)_更新前
        EsSotiUpdateBeforeReDAO updBefore =
                new EsSotiUpdateBeforeReDAO(getBusinessComponentContext(), dbo.getUserId());
        // 監視装置の差分情報判定（更新分)_更新後
        EsSotiUpdateAfterSelectReDAO udpAfterselectDao =
                new EsSotiUpdateAfterSelectReDAO(getBusinessComponentContext(), dbo.getUserId());
        // 監視装置の差分情報判定（削除（履歴）分
        EsSotiDeleteSelectReDAO delSelectDao =
                new EsSotiDeleteSelectReDAO(getBusinessComponentContext(), dbo.getUserId());

        for (int i = 0; i < listTwKansiAll.size(); i++) {
            EsSotiBO sotiBo = (EsSotiBO) listTwKansiAll.get(i);
            if (MHH.isDebug()) {
                MHH.debug("★★監視装置 " + i + " ID = " + sotiBo.getSotiId());
            }

            // 資産管理情報の取得
            esSotiBoUnq = (ArrayList) esSotiSelUnqReDao.select(conn, sotiBo);

            if (MHH.isDebug()) {
                MHH.debug("資産管理情報のリストサイズ：" + esSotiBoUnq.size());
            }

            // 資産管理情報がなかった場合
            if (esSotiBoUnq.size() == 0) {
                // 差分判定 削除分
                List listEsSotiDel = (ArrayList) delSelectDao.select(conn, sotiBo);
                insertSoti(conn, dbo, listEsSotiDel);
                if (MHH.isDebug()) {
                    MHH.debug("監視装置の差分情報判定（削除（履歴）分 End   ");
                }
                // 削除データがない場合はエラーとします
                if (listEsSotiDel.size() == 0) {
                    messageParam = new Object[] {SOTI_PRM, sotiBo.getSotiId()};
                    throw new EscapeBusinessComponentException();
                } else {
                    continue;
                }
            }

            EsSotiBO esSotiBoUniqe = (EsSotiBO) esSotiBoUnq.get(0);
            esSotiBoUniqe.setSotiId(sotiBo.getSotiId());                            // 監視装置ＩＤ
            esSotiBoUniqe.setDataSatblId(dbo.getDataSatblId());                     // データ作成対象ＩＤ
            esSotiBoUniqe.setDataSaId(dbo.getDataSaId());                           // データ作成要求ＩＤ
            esSotiBoUniqe.setKansiIraiId(dbo.getKansiIraiId());                     // 監視依頼ＩＤ
            esSotiBoUniqe.setUserId(dbo.getUserId());                               // データ作成要求者ＩＤ
            esSotiBoUniqe.setKansiIraiDt(dbo.getKansiIraiDt());                     // 監視依頼日時

            // 差分判定 追加分
            List listEsSotiIns = (ArrayList) insSelectDao.select(conn, esSotiBoUniqe);
            insertSoti(conn, dbo, listEsSotiIns);
            if (MHH.isDebug()) {
                MHH.debug("監視装置の差分情報判定（追加分）End   ");
            }

            // 差分判定 更新前
            updBefore.insert(conn, esSotiBoUniqe);
            if (MHH.isDebug()) {
                MHH.debug("監視装置の差分情報判定（更新分)_更新前 End   ");
            }

            // 差分判定 更新後
            List listEsSotiUdp = (ArrayList) udpAfterselectDao.select(conn, esSotiBoUniqe);
            insertSoti(conn, dbo, listEsSotiUdp);
            if (MHH.isDebug()) {
                MHH.debug("監視装置の差分情報判定（更新分)_更新後 End   ");
            }

            // 差分判定 削除分
            List listEsSotiDel = (ArrayList) delSelectDao.select(conn, esSotiBoUniqe);
            insertSoti(conn, dbo, listEsSotiDel);
            if (MHH.isDebug()) {
                MHH.debug("監視装置の差分情報判定（削除（履歴）分 End   ");
            }
        }
    }

    /**
     * 監視装置テーブルに追加します。
     * @param conn データコネクション
     * @param dbo 検索条件
     * @param dataList  追加用List
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insertSoti(DBConnection conn, DataSakuseiBO dbo, List dataList) throws SQLException {

        EsSotiInsertReDAO insertDao = new EsSotiInsertReDAO(getBusinessComponentContext(), dbo.getUserId());

        for (int index = 0; index < dataList.size(); index++) {
            EsSotiBO sotiBo = (EsSotiBO) dataList.get(index);
            sotiBo.setUserId(dbo.getDataYoukyuId()); // データ作成要求者ＩＤ

            insertDao.insert(conn, sotiBo);

            DataCreateNoticeDetailBO noticDetailBo = new DataCreateNoticeDetailBO();

            noticDetailBo.setUpdFileNm("E_SOTI".toUpperCase()); // 更新テーブル名
            noticDetailBo.setDataTargetId(String.valueOf(sotiBo.getKsouchiRid())); // データ作成対象ID
            noticDetailBo.setIfSyubetu(String.valueOf(sotiBo.getSotiIfCd())); // 設備Ｉ／Ｆ種別
            if (sotiBo.getDataSaFlg() == 4) {
                noticDetailBo.setDataMakingFlag("1"); // データ作成フラグ
            } else if (sotiBo.getDataSaFlg() == 6) {
                noticDetailBo.setDataMakingFlag("2"); // データ作成フラグ
            } else {
                noticDetailBo.setDataMakingFlag("9"); // データ作成フラグ
            }

            statusList.add(noticDetailBo);
        }
    }

    /**
     * <p>[概 要] 装置階層情報管理の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void doEsSouciTree(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // 装置階層情報管理の差分情報判定（追加分）
        EsSouciTreeInsertReDAO insertDao = new EsSouciTreeInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        // 装置階層情報管理の差分情報判定（更新分)_更新前
        EsSouciTreeUpdateBeforeReDAO updateBeforeDao =
                new EsSouciTreeUpdateBeforeReDAO(getBusinessComponentContext(), dbo.getUserId());
        // 装置階層情報管理の差分情報判定（更新分)_更新後
        EsSouciTreeUpdateAfterReDAO updateAfterDao =
                new EsSouciTreeUpdateAfterReDAO(getBusinessComponentContext(), dbo.getUserId());
        // 装置階層情報管理の差分情報判定（削除）分
        EsSouciTreeDeleteReDAO deleteDao = new EsSouciTreeDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());

        for (int i = 0; i < listTwKansiAll.size(); i++) {
            EsSotiBO bo = (EsSotiBO) listTwKansiAll.get(i);
            insertDao.insert(conn, bo);
            updateBeforeDao.insert(conn, bo);
            updateAfterDao.insert(conn, bo);
            deleteDao.insert(conn, bo);
        }
        if (MHH.isDebug()) {
            MHH.debug("装置階層情報管理の差分情報判定 End   ");
        }
    }

    /**
     * <p>[概 要] リレー制御の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void doEsRelay(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // リレー制御
        EsRelayInsertReDAO insertDao = new EsRelayInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        EsRelayDeleteReDAO deleteDao = new EsRelayDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());

        for (int i = 0; i < listTwKansiAll.size(); i++) {
            EsSotiBO bo = (EsSotiBO) listTwKansiAll.get(i);
            deleteDao.insert(conn, bo); // 削除 = 7
            insertDao.insert(conn, bo); // 追加 = 4
        }
        if (MHH.isDebug()) {
            MHH.debug("リレー制御の差分情報判定 End   ");
        }
    }

    /**
     * <p>[概 要] シリアル制御の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void doEsSerial(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // シリアル制御
        EsSerialInsertReDAO insertDao = new EsSerialInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        EsSerialDeleteReDAO deleteDao = new EsSerialDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());

        for (int i = 0; i < listTwKansiAll.size(); i++) {
            EsSotiBO bo = (EsSotiBO) listTwKansiAll.get(i);
            deleteDao.insert(conn, bo); // 削除 = 7
            insertDao.insert(conn, bo); // 追加 = 4
        }
        if (MHH.isDebug()) {
            MHH.debug("シリアル制御の差分情報判定 End   ");
        }
    }

    /**
     * <p>[概 要] センサー情報の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void doEsSensor(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // センサー情報
        EsSensorInsertReDAO insertDao = new EsSensorInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        EsSensorDeleteReDAO deleteDao = new EsSensorDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());

        for (int i = 0; i < listTwKansiAll.size(); i++) {
            EsSotiBO bo = (EsSotiBO) listTwKansiAll.get(i);
            deleteDao.insert(conn, bo); // 削除 = 7
            insertDao.insert(conn, bo); // 追加 = 4
        }
        if (MHH.isDebug()) {
            MHH.debug("センサー情報の差分情報判定 End   ");
        }
    }

    /**
     * <p>[概 要] 情報転送装置差分情報転送装置の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void doEsMacroKeiho(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // マクロ警報の差分 追加分
        EsMacroKeihoInsertReDAO insertDao =
                new EsMacroKeihoInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        // マクロ警報の差分 更新分_前
        EsMacroKeihoUpdateBeforeReDAO updateBeforeDao =
                new EsMacroKeihoUpdateBeforeReDAO(getBusinessComponentContext(), dbo.getUserId());
        // マクロ警報の差分 更新分_後
        EsMacroKeihoUpdateAfterReDAO updateAfterDao =
                new EsMacroKeihoUpdateAfterReDAO(getBusinessComponentContext(), dbo.getUserId());
        // マクロ警報の差分 削除分
        EsMacroKeihoDeleteReDAO deleteDao =
                new EsMacroKeihoDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());

        for (int i = 0; i < listTwKansiAll.size(); i++) {
            EsSotiBO bo = (EsSotiBO) listTwKansiAll.get(i);
            insertDao.insert(conn, bo);
            updateBeforeDao.insert(conn, bo);
            updateAfterDao.insert(conn, bo);
            deleteDao.insert(conn, bo);
        }
        if (MHH.isDebug()) {
            MHH.debug("マクロ警報の差分情報判定 End   ");
        }
    }

    /**
     * <p>[概 要] マクロ警報条件の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void doEsMacroKeihj(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // CWK2-0108 SI4 修正開始
//        // ★閾値警報区分１～３ 地気En系
//        // 追加分
//        EsMacroKeihjRefCkInsertReDAO refChikiInsertDao =
//                new EsMacroKeihjRefCkInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
//        // 更新後
//        EsMacroKeihjRefCkUpdateAfterReDAO refChikiUpdateAfterDao =
//                new EsMacroKeihjRefCkUpdateAfterReDAO(getBusinessComponentContext(), dbo.getUserId());
//
//        // ★閾値警報区分４～７ 計測En系
//        // 追加分
//        EsMacroKeihjRefKskInsertReDAO refKeisokuInsertDao =
//                new EsMacroKeihjRefKskInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
//        // 更新後
//        EsMacroKeihjRefKskUpdateAfterReDAO refKeisokuUpdateAfterDao =
//                new EsMacroKeihjRefKskUpdateAfterReDAO(getBusinessComponentContext(), dbo.getUserId());
//
//        // ★全閾値警報区分 地気En・計測En共通系
//        // 更新前
//        EsMacroKeihjRefCkAndKskUpdateBeforeReDAO refChikiUpdateBeforeDao =
//                new EsMacroKeihjRefCkAndKskUpdateBeforeReDAO(getBusinessComponentContext(), dbo.getUserId());
//        // 削除分
//        EsMacroKeihjRefCkAndKskDeleteReDAO refKeisokuDeleteDao =
//                new EsMacroKeihjRefCkAndKskDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());
//
//        for (int i = 0; i < listTwKansiAll.size(); i++) {
//            // 地気系
//            EsSotiBO bo = (EsSotiBO) listTwKansiAll.get(i);
//            bo.setKansiIraiId(dbo.getKansiIraiId());
//            bo.setDataSaId(dbo.getDataSaId());
//
//            refChikiInsertDao.insert(conn, bo);
//            refChikiUpdateAfterDao.insert(conn, bo);
//            // 計測系
//            refKeisokuInsertDao.insert(conn, bo);
//            refKeisokuUpdateAfterDao.insert(conn, bo);
//            // 共通系
//            refChikiUpdateBeforeDao.insert(conn, bo);
//            refKeisokuDeleteDao.insert(conn, bo);
//        }

        BusinessComponentContext context = getBusinessComponentContext();
        String userId = dbo.getUserId();

        // 監視装置(監視依頼された情報転送装置配下)のループ
        // 地気系(しきい値警報区分1～3)
        EsMacroKeihjRefCkUnderInsertDAO chikiUnderInsDao =
                new EsMacroKeihjRefCkUnderInsertDAO(context, userId);
        EsMacroKeihjRefCkUnderUpdateAfterDAO chikiUnderUpdAftDao =
                new EsMacroKeihjRefCkUnderUpdateAfterDAO(context, userId);

        // 計測系(しきい値警報区分4～7)
        EsMacroKeihjRefKskUnderInsertDAO kskUnderInsDao =
                new EsMacroKeihjRefKskUnderInsertDAO(context, userId);
        EsMacroKeihjRefKskUnderUpdateAfterDAO kskUnderUpdAftDao =
                new EsMacroKeihjRefKskUnderUpdateAfterDAO(context, userId);

        // 地気・計測系
        EsMacroKeihjRefUnderUpdateBeforeDAO underUpdBefDao =
                new EsMacroKeihjRefUnderUpdateBeforeDAO(context, userId);

        TwKansiUnderRequestReGetDAO underDao = new TwKansiUnderRequestReGetDAO(context, userId);
        ArrayList underList = (ArrayList) underDao.select(conn, dbo);
        for (int i = 0; i < underList.size(); i++) {
            EsSotiBO bo = (EsSotiBO) underList.get(i);
            bo.setKansiIraiId(dbo.getKansiIraiId());
            bo.setDataSaId(dbo.getDataSaId());

            // 地気系
            chikiUnderInsDao.insert(conn, bo);
            chikiUnderUpdAftDao.insert(conn, bo);
            // 計測系
            kskUnderInsDao.insert(conn, bo);
            kskUnderUpdAftDao.insert(conn, bo);
            // 地気・計測系
            underUpdBefDao.insert(conn, bo);
        }

        // 監視装置(監視依頼された情報転送装置配下以外)のループ
        // 地気系(しきい値警報区分1～3)
        // 地気系(しきい値警報区分1～3)
        // 故障管理ID:0000257 修正開始
        //EsMacroKeihjRefCkNotUnderInsertDAO chikiNotUnderInsDao =
        //        new EsMacroKeihjRefCkNotUnderInsertDAO(context, userId);
        //EsMacroKeihjRefCkNotUnderUpdateAfterDAO chikiNotUnderUpdAftDao =
        //        new EsMacroKeihjRefCkNotUnderUpdateAfterDAO(context, userId);
        EsMacroKeihjRefCkUnderInsertDAO chikiNotUnderInsDao =
            new EsMacroKeihjRefCkUnderInsertDAO(context, userId);
        EsMacroKeihjRefCkUnderUpdateAfterDAO chikiNotUnderUpdAftDao =
            new EsMacroKeihjRefCkUnderUpdateAfterDAO(context, userId);
        // 故障管理ID:0000257 修正終了

        // 故障管理ID:0000257 修正開始
        // 計測系(しきい値警報区分4～7)
        //EsMacroKeihjRefKskNotUnderInsertDAO kskNotUnderInsDao =
        //        new EsMacroKeihjRefKskNotUnderInsertDAO(context, userId);
        //EsMacroKeihjRefKskNotUnderUpdateAfterDAO kskNotUnderUpdAftDao =
        //        new EsMacroKeihjRefKskNotUnderUpdateAfterDAO(context, userId);
        EsMacroKeihjRefKskUnderInsertDAO kskNotUnderInsDao =
            new EsMacroKeihjRefKskUnderInsertDAO(context, userId);
        EsMacroKeihjRefKskUnderUpdateAfterDAO kskNotUnderUpdAftDao =
            new EsMacroKeihjRefKskUnderUpdateAfterDAO(context, userId);
        // 故障管理ID:0000257 修正終了

        // 地気・計測系
        EsMacroKeihjRefNotUnderUpdateBeforeDAO notUnderUpdBefDao =
                new EsMacroKeihjRefNotUnderUpdateBeforeDAO(context, userId);

        TwKansiMacrojyokenNotUnderReqReGetDAO notUnderDao =
                new TwKansiMacrojyokenNotUnderReqReGetDAO(context, userId);
        ArrayList notUnderList = (ArrayList) notUnderDao.select(conn, dbo);
        for (int i = 0; i < notUnderList.size(); i++) {
            EsSotiBO bo = (EsSotiBO) notUnderList.get(i);
            bo.setKansiIraiId(dbo.getKansiIraiId());
            bo.setDataSaId(dbo.getDataSaId());

            // 地気系
            chikiNotUnderInsDao.insert(conn, bo);
            chikiNotUnderUpdAftDao.insert(conn, bo);
            // 計測系
            kskNotUnderInsDao.insert(conn, bo);
            kskNotUnderUpdAftDao.insert(conn, bo);
            // 地気・計測系
            notUnderUpdBefDao.insert(conn, bo);
        }

        // 削除用ループ
        // 地気系＆計測系(全しきい値警報区分)
        EsMacroKeihjRefCkAndKskDeleteReDAO deleteDao =
            new EsMacroKeihjRefCkAndKskDeleteReDAO(context, userId);

        for (int i = 0; i < listTwKansiAll.size(); i++) {
            EsSotiBO bo = (EsSotiBO) listTwKansiAll.get(i);
            bo.setKansiIraiId(dbo.getKansiIraiId());
            bo.setDataSaId(dbo.getDataSaId());

            deleteDao.insert(conn, bo);
        }
        // CWK2-0108 SI4 修正開始

        if (MHH.isDebug()) {
            MHH.debug("マクロ警報条件の差分情報判定 End   ");
        }
    }

    /**
     * <p>[概 要] 簡易RE収容情報の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void doEsKanniSyuu(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // 簡易RE収容情報の差分 追加分
        EsKanniSyuuInsertReDAO insertDao = new EsKanniSyuuInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        insertDao.insert(conn, dbo);
        if (MHH.isDebug()) {
            MHH.debug("簡易RE収容情報の差分情報判定（追加分）End   ");
        }

        // 簡易RE収容情報の差分 更新分_前 なし
        EsKanniSyuuUpdateBeforeReDAO updateBeforeDao =
                new EsKanniSyuuUpdateBeforeReDAO(getBusinessComponentContext(), dbo.getUserId());
        updateBeforeDao.insert(conn, dbo);
        if (MHH.isDebug()) {
            MHH.debug("簡易RE収容情報の差分情報判定（更新分_前）End   ");
        }

        // 簡易RE収容情報の差分 更新分_後 なし
        EsKanniSyuuUpdateAfterReDAO updateAfterDao =
                new EsKanniSyuuUpdateAfterReDAO(getBusinessComponentContext(), dbo.getUserId());
        updateAfterDao.insert(conn, dbo);
        if (MHH.isDebug()) {
            MHH.debug("簡易RE収容情報の差分情報判定（更新分_後）End   ");
        }

        // 簡易RE収容情報の差分 削除分
        EsKanniSyuuDeleteReDAO deleteDao = new EsKanniSyuuDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());
        deleteDao.insert(conn, dbo);
        if (MHH.isDebug()) {
            MHH.debug("簡易RE収容情報の差分情報判定（削除分）End   ");
        }
    }

    /**
     * <p>[概 要] ビル･フロア対応の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    private void doEsBlfloorTaio(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // ビル･フロアの差分 追加・更新分
        EsBlfloorTaioInsertReDAO insertDao =
                new EsBlfloorTaioInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        EsBlfloorTaioDeleteReDAO deleteDao =
                new EsBlfloorTaioDeleteReDAO(getBusinessComponentContext(), dbo.getUserId());

        insertDao.insert(conn, dbo); // 追加 = 4

        if (MHH.isDebug()) {
            MHH.debug("ビル･フロアの差分情報判定（追加分）End   ");
        }

        deleteDao.insert(conn, dbo); // 削除 = 7

        if (MHH.isDebug()) {
            MHH.debug("ビル･フロアの差分情報判定（削除分）End   ");
        }
    }

    /**
     * <p>[概 要] 設備運転状態テーブルを差分します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsUntenTm(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        // エンジン運転時間情報の検索A
        TwKansiSelectAReDAO twKansiSelADao = new TwKansiSelectAReDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList kansiAList = (ArrayList) twKansiSelADao.select(conn, dbo);

        if (!kansiAList.isEmpty()) {
            for (int i = 0; i < kansiAList.size(); i++) {
                EsUntenTmBO row = (EsUntenTmBO) kansiAList.get(i);
                if (MHH.isDebug()) {
                    MHH.debug("＃＃＃エンジン運転時間情報の検索A：" + (i + 1) + "件目" + (i + 1));
                    MHH.debug("レコードＩＤ: " + row.getCRecId());
                    MHH.debug("ビルＩＤ: " + row.getCBillId());
                }

                row.setDataSaId(dbo.getDataSaId()); // データ作成要求ＩＤ
                row.setKansiIraiId(dbo.getKansiIraiId()); // 監視依頼ＩＤ
                row.setDataSaFlg(dbo.getDataSaFlg()); // データ作成フラグ
                row.setUserId(dbo.getDataYoukyuId()); // 作成要求者ＩＤ

                // 設備運転状態テーブルの追加A
                EsUntenTmInsertAReDAO esUntenTmInsADao =
                        new EsUntenTmInsertAReDAO(getBusinessComponentContext(), dbo.getUserId());
                int count = esUntenTmInsADao.insert(conn, row);
                if (MHH.isDebug()) {
                    MHH.debug("＠＠＠設備運転状態テーブルの追加AOK : (" + count + "件)" + (i + 1));
                }

                // エンジン運転時間情報の検索B
                TwSotiHSelectReDAO sotiHSelDao =
                        new TwSotiHSelectReDAO(getBusinessComponentContext(), dbo.getUserId());
                ArrayList sotiHList = (ArrayList) sotiHSelDao.select(conn, row);

                if (!sotiHList.isEmpty()) {
                    for (int j = 0; j < sotiHList.size(); j++) {
                        row = (EsUntenTmBO) sotiHList.get(j);
                        if (MHH.isDebug()) {
                            MHH.debug("＃＃＃エンジン運転時間情報の検索B：" + (j + 1) + "件目" + (i + 1));
                            MHH.debug("監視設備ＩＤ: " + row.getCKansiId());
                            MHH.debug("運転可能時間: " + row.getCRunTm());
                        }
                        row.setUserId(dbo.getDataYoukyuId()); // 作成要求者ＩＤ

                        // 設備運転状態テーブルの更新A
                        EsUntenTmUpdateAReDAO esUntenTmUpdADao =
                                new EsUntenTmUpdateAReDAO(getBusinessComponentContext(), dbo.getUserId());

                        // 検索（LOCK）
                        ArrayList list = esUntenTmUpdADao.select(conn, row);

                        if (!list.isEmpty()) {
                            // 更新
                            count = esUntenTmUpdADao.update(conn, row);
                        }
                        if (MHH.isDebug()) {
                            MHH.debug("＠＠＠設備運転状態テーブルの更新AOK : (" + count + "件)" + (i + 1));
                        }
                    }
                }
            }
        }

        // 蓄電池耐用保持時間情報の検索A
        TwKansiSelectBReDAO twKansiSelBDao = new TwKansiSelectBReDAO(getBusinessComponentContext(), dbo.getUserId());
        ArrayList kansiBList = (ArrayList) twKansiSelBDao.select(conn, dbo);

        if (!kansiBList.isEmpty()) {
            for (int i = 0; i < kansiBList.size(); i++) {
                EsUntenTmBO row = (EsUntenTmBO) kansiBList.get(i);
                if (MHH.isDebug()) {
                    MHH.debug("＃＃＃蓄電池耐用保持時間情報の検索A：" + (i + 1) + "件目" + (i + 1));
                    MHH.debug("レコードＩＤ: " + row.getCRecId());
                    MHH.debug("ビルＩＤ: " + row.getCBillId());
                    MHH.debug("エンジン・蓄電池ＣＤ: " + row.getAEngbatsbtCd());
                }

                row.setDataSaId(dbo.getDataSaId()); // データ作成要求ＩＤ
                row.setKansiIraiId(dbo.getKansiIraiId()); // 監視依頼ＩＤ
                row.setDataSaFlg(dbo.getDataSaFlg()); // データ作成フラグ
                row.setUserId(dbo.getDataYoukyuId()); // 作成要求者ＩＤ
                // CWK2-0117FC 修正開始
                row.setDataSatblId(dbo.getDataSatblId());
                // CWK2-0117FC 修正終了

                // 設備運転状態テーブルの追加B
                EsUntenTmInsertBReDAO esUntenTmInsBDao =
                        new EsUntenTmInsertBReDAO(getBusinessComponentContext(), dbo.getUserId());
                int count = esUntenTmInsBDao.insert(conn, row);
                if (MHH.isDebug()) {
                    MHH.debug("＠＠＠設備運転状態テーブルの追加BOK : (" + count + "件)" + (i + 1));
                }

                // 蓄電池耐用保持時間情報の検索B
                TwHojiKanriSelectReDAO hojiKanriSelDao =
                        new TwHojiKanriSelectReDAO(getBusinessComponentContext(), dbo.getUserId());
                ArrayList hojiKanriList = (ArrayList) hojiKanriSelDao.select(conn, row);

                if (!hojiKanriList.isEmpty()) {
                    for (int j = 0; j < hojiKanriList.size(); j++) {
                        row = (EsUntenTmBO) hojiKanriList.get(j);
                        if (MHH.isDebug()) {
                            MHH.debug("＃＃＃蓄電池耐用保持時間情報の検索B：" + (j + 1) + "件目" + (i + 1));
                            MHH.debug("監視設備ＩＤ: " + row.getCKansiId());
                            MHH.debug("運転可能時間: " + row.getCRunTm());
                        }
                        row.setUserId(dbo.getDataYoukyuId()); // 作成要求者ＩＤ

                        // 設備運転状態テーブルの更新B
                        EsUntenTmUpdateBReDAO esUntenTmUpdBDao =
                                new EsUntenTmUpdateBReDAO(getBusinessComponentContext(), dbo.getUserId());

                        // 検索（LOCK）
                        ArrayList list = esUntenTmUpdBDao.select(conn, row);

                        if (!list.isEmpty()) {
                            // 更新
                            count = esUntenTmUpdBDao.update(conn, row);
                        }
                        if (MHH.isDebug()) {
                            MHH.debug("＠＠＠設備運転状態テーブルの更新BOK : (" + count + "件)" + (i + 1));
                        }
                    }
                }
            }
        }

        // CWK2-0015MA 追加開始

        // 設備運転状態(蓄電池)重複分削除
        EsUntenTmDblBattDeleteDAO delDao =
            new EsUntenTmDblBattDeleteDAO(getBusinessComponentContext(), dbo.getUserId());
        delDao.delete(conn, dbo);

        // CWK2-0015MA 追加終了
    }

    /**
     * <p>[概 要] 蓄電池名称テーブルの差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsBattNm(DBConnection conn, DataSakuseiBO dbo) throws SQLException {

        EsBattNmInsertReDAO battNmInsDao =
                new EsBattNmInsertReDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = battNmInsDao.insert(conn, dbo);
        if (count > 0) {
            if (MHH.isDebug()) {
                MHH.debug("＠＠＠差分の蓄電池名称に追加OK : (" + count + "件)");
            }
        } else {
            if (MHH.isDebug()) {
                MHH.debug("＊＊＊差分の蓄電池名称に追加なし");
            }
        }
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログ、サーバ実行ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(null);
        infoLogHelper.setMessageId(INFO_START);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context)
                    throws BusinessComponentException, EscapeBusinessComponentException {
        InformationLogHelper infoLogHelper = new InformationLogHelper();
        infoLogHelper.setExecutorName(FUNCTION_NAME);
        infoLogHelper.setUserId(null);
        infoLogHelper.setMessageId(INFO_END);
        infoLogHelper.setMessageValues(new Object[] {FUNCTION_NAME});
        infoLogHelper.writeLog();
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
 * $Log: MonitorDataMergeReBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:10  cvs
 *
 *
 */
