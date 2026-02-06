package jp.co.ntt_f.ops.operation.bizcomponent.equip.equip.equip.monitorreq;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.IInsertDataAccessObject;
import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataCreateNoticeDetailBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.common.bizcomponent.data.MonitorDataCreateSnmpMdbMessageBO;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
// III-V1-5-1 追加行
import jp.co.ntt_f.ops.common.util.db.OperatingSiteStateManager;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] SNMPの差分比較のビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2005/12/07 CWK2-0281 対応。<br>
 *            2005/12/09 CWK2-0279 対応。<br>
 *            2005/12/09 CWK2-0279 対応。<br>
 *            2006/01/10 CWK2-0386 対応。<br>
 *            2006/05/15 CWK2-0108SI4 対応。<br>
 *            2006/07/27 CWK2-0015MA 対応。<br>
 *            2007/07/04 故障管理ID:0000257 対応。<br>
 *            2017/07/10 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.2 $</p>
 * @author 坂田 一弘
 * @author 2006/05/15 広瀬 直之 CWK2-0108SI4 故障対応
 * @author 2006/07/27 広瀬 直之 CWK2-0015MA
 * @author 2007/07/04 井堀 亮佑 故障管理ID:0000257 対応
 * @author 2017/07/10 陳 ろ III-V1-5-1 変更。
 */
public final class MonitorDataMergeSnmpBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: MonitorDataMergeSnmpBC.java,v 1.2 2017/07/10 05:10:54 chin Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(MonitorDataMergeSnmpBC.class);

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
    private static final String FUNCTION_NAME = "SNMPの差分比較機能";

    /**
     * 要求通知情報Listです。
     */
    private List statusList;

    /**
     * ユーザーIDです。
     */
    private String userId;

    /**
     * 監視装置のエラーメッセージパラメータです。
     */
    private static final String SOTI_PRM = "監視装置";

    /**
     * 電文からのデータ作成フラグ（２：削除）です。
     */
    private static final int DATA_MAKING_DELETE = 2;

    /**
     * 電文からのデータ作成フラグです。
     */
    private int dataMakingFlg;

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
    public MonitorDataMergeSnmpBC(BusinessComponentContext context) {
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

        MonitorDataCreateSnmpMdbMessageBO req = (MonitorDataCreateSnmpMdbMessageBO) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);
        DataSakuseiBO dbo = req.getDataSakuseiBO();

        if (MHH.isDebug()) {
            MHH.debug("◎データ作成フラグ(BC)◎ = " + dbo.getDataSaFlg() + "◎");
        }

        dataMakingFlg = dbo.getDataSaFlg();

        statusList = new ArrayList();

        DBConnection conn = null;
        try {
            conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            userId = dbo.getDataYoukyuId();

            // 監視装置リスト
            List sotiList = null;

            // 追加分List
            List addList = new ArrayList();

            // 更新分List
            List modifyList = new ArrayList();

            // 削除分List
            List removeList = new ArrayList();

            // 資産管理情報リスト
            List esSotiBoUnq = new ArrayList();

            try {
                // 監視装置の差分
                doEsSoti(conn, dbo, addList, modifyList, removeList, esSotiBoUnq);

                if (MHH.isDebug()) {
                    MHH.debug("$$addList=" + addList.size());
                    MHH.debug("$$modifyList=" + modifyList.size());
                    MHH.debug("$$removeList=" + removeList.size());
                    MHH.debug("$$esSotiBoUnq=" + esSotiBoUnq.size());
                }
            } catch (EscapeBusinessComponentException e) {
                req.setProcessResult(ProcessResultConstants.ERROR);
                if (MHH.isDebug()) {
                    MHH.debug("パラメータ①=" + SOTI_PRM);
                    MHH.debug("パラメータ②=" + dbo.getDataSatblId());
                }
                ErrorLogHelper logHelper = new ErrorLogHelper();
                logHelper.setExecutorName(FUNCTION_NAME);
                logHelper.setUserId(dbo.getUserId());
                logHelper.setMessageId(SISNKANRI_NON_ERROR);
                logHelper.setMessageValues(new Object[] {SOTI_PRM, dbo.getDataSatblId()});
                logHelper.writeLog();

                dbo.setErrorNaiyo(MessageHandlerUtil.getMessage
                        (SISNKANRI_NON_ERROR, new Object[] {SOTI_PRM, dbo.getDataSatblId()}));
                req.setDataSakuseiBO(dbo);

                throw e;
            }

            sotiList = removeList;

            if (sotiList == null) {
                sotiList = new ArrayList();
            }

            if (dataMakingFlg != DATA_MAKING_DELETE) {
                if (MHH.isDebug()) {
                    MHH.debug("◎◎◎◎◎◎監視設備のＷＫデータ取得:START");
                }
                // 監視設備のＷＫデータ取得
                getTwKansi(conn, dbo, sotiList);
                if (MHH.isDebug()) {
                    MHH.debug("◎◎◎◎◎◎ＳＮＭＰ装置・通信サーバ管理の差分:START");
                }
                // ＳＮＭＰ装置・通信サーバ管理の差分
                doEsSnmpMed(conn, dbo, addList);

            }

            // ＳＮＭＰ装置・通信サーバ管理の差分（削除分）
            doEsSnmpMedDelete(conn, dbo);

            // ＳＮＭＰ装置運転状態の差分
            doEsSnmpOpe(conn, dbo);

            // 地気の差分
            doEsChiki(conn, dbo, sotiList);

            // 計測の差分
            doEsKeisoku(conn, dbo, sotiList);

            // マクロ警報の差分
            doEsMacroKeiho(conn, dbo, sotiList);

            if (dataMakingFlg != DATA_MAKING_DELETE) {
                // マクロ警報条件の差分(地気系)
                doEsMacroKeihjReferChiki(conn, dbo, sotiList);

                // マクロ警報条件の差分(計測系)
                doEsMacroKeihjReferKeisoku(conn, dbo, sotiList);
            }

            // マクロ警報条件の差分(共通系)
            doEsMacroKeihjReferChikiAndKeisoku(conn, dbo, sotiList);

            // 簡易ＲＥ収容情報の差分
            doEsKanniSyuu(conn, dbo, sotiList);

            if (dataMakingFlg != DATA_MAKING_DELETE) {
                // ビル・フロア対応の差分
                doEsBlfloorTaio(conn, dbo);

                // 設備運転状態の差分
                doEsUntenTm(conn, dbo);

                // 蓄電池名称の差分
                doEsBattNm(conn, dbo);
            }

            req.setNoticeList((ArrayList)statusList);

            if (MHH.isDebug()) {
                MHH.debug("＿▼" + FUNCTION_NAME + " 終了▼＿");
            }

        } catch (SQLException e) {
            req.setProcessResult(ProcessResultConstants.ERROR);
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 監視装置の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo    ビジネスオブジェクト
     * @param addList      追加分List
     * @param modifyList   更新分List
     * @param removeList   削除分List
     * @param esSotiBoUnq  資産管理情報List
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsSoti
        (DBConnection conn, DataSakuseiBO dbo, List addList, List modifyList, List removeList, List esSotiBoUnq)
            throws EscapeBusinessComponentException, SQLException {

        // 電文からのデータ作成フラグ != 2(削除)の場合
        if (dataMakingFlg != DATA_MAKING_DELETE) {
            if (MHH.isDebug()) {
                MHH.debug("◎監視装置◎差分比較します");
            }
            esSotiBoUnq = new ArrayList();

            // 資産管理情報の有無をチェック
            EsSotiSisInfoCheckDAO sisInfoCheckDao =
                new EsSotiSisInfoCheckDAO(getBusinessComponentContext(), userId);
            List sisInfoList = (List)sisInfoCheckDao.select(conn, dbo);

            if (MHH.isDebug()) {
                MHH.debug("●●●●●●sisInfoListのサイズ" + sisInfoList.size());
            }

            if (sisInfoList.size() > 0) {
                if (MHH.isDebug()) {
                    MHH.debug("監視装置にて、資産管理会社の取得ができませんでした。");
                }
                throw new EscapeBusinessComponentException();
            }

            // 装置情報を取得します**
            EsSotiSelectUniqeSnmpDAO esSotiSelUnqDao =
                    new EsSotiSelectUniqeSnmpDAO(getBusinessComponentContext(), userId, esSotiBoUnq);
            esSotiSelUnqDao.select(conn, dbo);

            if (MHH.isDebug()) {
                MHH.debug("●●●●●●esSotiBoUnqのサイズ" + esSotiBoUnq.size());
                for (int i = 0; i < esSotiBoUnq.size(); i++) {
                    MHH.debug("資産管理会社ＣＤ：" + ((EsSotiBO)esSotiBoUnq.get(i)).getSisnkaiCd());
                    MHH.debug("資産管理事業本部ＣＤ：" + ((EsSotiBO)esSotiBoUnq.get(i)).getSisnjghbCd());
                    MHH.debug("資産管理事業部ＣＤ：" + ((EsSotiBO)esSotiBoUnq.get(i)).getSisnjgbuCd());
                    MHH.debug("資産管理事業所ＣＤ：" + ((EsSotiBO)esSotiBoUnq.get(i)).getSisnjgshCd());
                }
            }

            if (esSotiBoUnq.size() != 0) {
                EsSotiBO esSotiBoUniqe = (EsSotiBO)esSotiBoUnq.get(0);
                esSotiBoUniqe.setDataSatblId(dbo.getDataSatblId());       // データ作成対象ＩＤ
                esSotiBoUniqe.setDataSaId(dbo.getDataSaId());             // データ作成要求ＩＤ
                esSotiBoUniqe.setKansiIraiId(dbo.getKansiIraiId());       // 監視依頼ＩＤ
                esSotiBoUniqe.setUserId(dbo.getUserId());                 // データ作成要求者ＩＤ
                esSotiBoUniqe.setKansiIraiDt(dbo.getKansiIraiDt());       // 監視依頼日時
                esSotiBoUniqe.setDataSakuseiId(dbo.getDataSakuseiId());

                // 監視装置差分データを追加します**
                EsSotiSelectAddSnmpDAO esSotiSelAddDao =
                        new EsSotiSelectAddSnmpDAO(getBusinessComponentContext(), userId, addList);
                esSotiSelAddDao.select(conn, esSotiBoUniqe);
                insertSoti(conn, addList, dbo);

                EsSotiSelectModifySnmpDAO  esSotiSelModifyDao =
                        new EsSotiSelectModifySnmpDAO(getBusinessComponentContext(), userId, modifyList);
                esSotiSelModifyDao.select(conn, esSotiBoUniqe);

                // 監視装置差分テーブルを更新前します
                EsSotiUpdateBeforSnmpDAO esSotiUpdBefDao =
                        new EsSotiUpdateBeforSnmpDAO(getBusinessComponentContext(), userId);
                esSotiUpdBefDao.insert(conn, esSotiBoUniqe);

                // 監視装置差分テーブルを更新後します**
                EsSotiUpdateAfterSelectSnmpDAO esSotiUpdAftSelectDao =
                        new EsSotiUpdateAfterSelectSnmpDAO(getBusinessComponentContext(), userId);
                ArrayList udpAfterData = (ArrayList)esSotiUpdAftSelectDao.select(conn, esSotiBoUniqe);
                insertSoti(conn, udpAfterData, dbo);
            }

            // 監視装置差分テーブルを削除（履歴）分します
            EsSotiSelectRemoveSnmpDAO esSotiselRemoveDao =
                    new EsSotiSelectRemoveSnmpDAO(getBusinessComponentContext(), userId, removeList);
            esSotiselRemoveDao.select(conn, dbo);

            EsSotiDeleteSelectSnmpDAO esSotiDelSelectDao =
                    new EsSotiDeleteSelectSnmpDAO(getBusinessComponentContext(), userId);
            ArrayList delData = (ArrayList)esSotiDelSelectDao.select(conn, dbo);
            insertSoti(conn, delData, dbo);

        // 電文からのデータ作成フラグ = 2(削除)の場合
        } else {
            if (MHH.isDebug()) {
                MHH.debug("◎監視装置◎削除処理のみ行います。");
            }
            //監視装置差分テーブルを削除（履歴）分します
            EsSotiSelectRemoveFromESotiSnmpDAO esSotiselRemoveFromESotiDao =
                    new EsSotiSelectRemoveFromESotiSnmpDAO(getBusinessComponentContext(), userId, removeList);
            esSotiselRemoveFromESotiDao.select(conn, dbo);

            EsSotiDeleteSelectFromESotiSnmpDAO esSotiDelSelectFromESotiDao =
                    new EsSotiDeleteSelectFromESotiSnmpDAO(getBusinessComponentContext(), userId);
            ArrayList delData = (ArrayList)esSotiDelSelectFromESotiDao.select(conn, dbo);
            insertSoti(conn, delData, dbo);
        }
    }

    /**
     * <p>[概 要] 監視装置テーブルに追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dataList  追加用List
     * @param dbo  データ作成要求管理テーブル格納クラス
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void insertSoti(DBConnection conn, List dataList, DataSakuseiBO dbo)
            throws SQLException {

        EsSotiInsertSnmpDAO insertDao =
                new EsSotiInsertSnmpDAO(getBusinessComponentContext(), userId);

        if (dataList.size() > 0) {
            for (int index = 0; index < dataList.size(); index++) {

                EsSotiBO sotiBo = (EsSotiBO)dataList.get(index);
                sotiBo.setDataSaId(dbo.getDataSaId());
                sotiBo.setKansiIraiId(dbo.getKansiIraiId());
                insertDao.insert(conn, sotiBo);

                DataCreateNoticeDetailBO noticDetailBo = new DataCreateNoticeDetailBO();

                noticDetailBo.setUpdFileNm("E_SOTI".toUpperCase()); // 更新テーブル名
                noticDetailBo.setDataTargetId(String.valueOf(sotiBo.getKsouchiRid())); // データ作成対象ID
                noticDetailBo.setIfSyubetu(String.valueOf(sotiBo.getSotiIfCd()));    // 設備Ｉ／Ｆ種別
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
    }

    /**
     * <p>[概 要] 監視設備ＷＫを取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @param sotiList 監視設備リスト
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    public void getTwKansi(DBConnection conn, DataSakuseiBO dbo, List sotiList)
        throws SQLException {

        TwKansiSelectAllSnmpDAO dao = new TwKansiSelectAllSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        List listTwKansiAll = (ArrayList) dao.select(conn, dbo);
        if (MHH.isDebug()) {
            MHH.debug("◇WK_KANSI◇件数 = " + listTwKansiAll.size());
        }
        sotiList.addAll(listTwKansiAll);
    }

    /**
     * <p>[概 要] ＳＮＭＰ装置・通信サーバ管理の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/07/10 III-V1-5-1 変更。</p>
     * @param conn データコネクション
     * @param dbo  ビジネスオブジェクト
     * @param addList 追加分List
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsSnmpMed(DBConnection conn, DataSakuseiBO dbo, List addList)
            throws SQLException {

        if (addList != null) {

            // サーバ管理情報の取得
            ServerManageIdSelectSnmpDAO manageIdSelectSnmpDAO = new ServerManageIdSelectSnmpDAO(dbo.getUserId());
            ArrayList list = (ArrayList)manageIdSelectSnmpDAO.select(conn, dbo);

            if (list.isEmpty()) {
                // III-V1-5-1 追加開始
                // BO内の東西OPC識別CDを一時保存
                int tempOpcSbtCd = dbo.getOpcSbtCd();
                int opcSbtCd = NullValueConstants.INT_NULL;
                // サーバ管理検索のため、自サーバの東西OPC識別CDを取得し、BOにセットする
                opcSbtCd = OperatingSiteStateManager.getSiteSbtCd(conn);
                dbo.setOpcSbtCd(opcSbtCd);
                // III-V1-5-1 追加終了
                // サーバ管理情報の取得
                EServerSelectSnmpDAO eServerSelectSnmpDAO =
                        new EServerSelectSnmpDAO(getBusinessComponentContext(), userId);
                list = (ArrayList)eServerSelectSnmpDAO.select(conn, dbo);
                // III-V1-5-1 追加行
                // サーバ管理検索後、一時保存された東西OPC識別CDをセットし直す
                dbo.setOpcSbtCd(tempOpcSbtCd);
            }
            if (!list.isEmpty()) {
                EServerBO eServerBO = (EServerBO)list.get(0);
                dbo.setServerManageId(eServerBO.getServerManageId());

                if (MHH.isDebug()) {
                    MHH.debug ("ＳＮＭＰ装置・サーバ管理情報取得：OK : (サーバ管理ID：" + dbo.getServerManageId());
                }

                for (int i = 0; i < addList.size(); i++) {
                    EsSotiBO esSotiBo = (EsSotiBO)addList.get(i);
                    esSotiBo.setDataSatblId(new String(dbo.getDataSatblId()));              // データ作成対象ＩＤ
                    esSotiBo.setKansiIraiId(dbo.getKansiIraiId());          // 監視依頼ＩＤ
                    esSotiBo.setDataSaId(dbo.getDataSaId());                // データ作成要求ＩＤ
                    esSotiBo.setServerManageId(dbo.getServerManageId());    // サーバ管理ＩＤ
                    esSotiBo.setDataSakuseiId(dbo.getDataSakuseiId());
                    // ＳＮＭＰ装置・通信サーバ管理差分テーブルを追加します
                    EsSnmpMedInsertSnmpDAO esSnmpMedInsDao =
                            new EsSnmpMedInsertSnmpDAO(getBusinessComponentContext(), userId);
                    esSnmpMedInsDao.insert(conn, esSotiBo);
                }
                if (MHH.isDebug()) {
                    MHH.debug ("ＳＮＭＰ装置・通信サーバ管理の差分情報判定（追加分）End   ");
                }
            } else {
                if (MHH.isDebug()) {
                    MHH.debug ("ＳＮＭＰ装置・サーバ管理情報なし   ");
                }
            }

        }
    }

    /**
     * <p>[概 要] ＳＮＭＰ装置・通信サーバ管理の削除分の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo ビジネスオブジェクト
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsSnmpMedDelete(DBConnection conn, DataSakuseiBO dbo)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("ＳＮＭＰ装置・通信サーバ管理の削除分の差分比較をします");
        }

        // ＳＮＭＰ装置・通信サーバ管理の削除分を差分テーブルに作成します
        EsSnmpMedDeleteSnmpDAO esSnmpOpeDelDao =
            new EsSnmpMedDeleteSnmpDAO(getBusinessComponentContext(), userId);
        esSnmpOpeDelDao.insert(conn, dbo);

        if (MHH.isDebug()) {
            MHH.debug("ＳＮＭＰ装置・通信サーバ管理の差分情報判定（削除分）End   ");
        }

    }

    /**
     * <p>[概 要] ＳＮＭＰ装置運転状態の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo ビジネスオブジェクト
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsSnmpOpe(DBConnection conn, DataSakuseiBO dbo)
            throws SQLException {
        if (MHH.isDebug()) {
            MHH.debug("ＳＮＭＰ装置運転状態の差分比較をします");
        }
        if (dataMakingFlg != DATA_MAKING_DELETE) {
            // ＳＮＭＰ装置運転状態差分テーブルを追加します
            EsSnmpOpeInsertSnmpDAO esSnmpOpeInsDao = new EsSnmpOpeInsertSnmpDAO(getBusinessComponentContext(), userId);
            esSnmpOpeInsDao.insert(conn, dbo);

            // ＳＮＭＰ装置運転状態差分テーブルを削除分します
            EsSnmpOpeDeleteSnmpDAO esSnmpOpeDelDao = new EsSnmpOpeDeleteSnmpDAO(getBusinessComponentContext(), userId);
            esSnmpOpeDelDao.insert(conn, dbo);
        } else {
            // ＳＮＭＰ装置運転状態差分テーブルを削除分します
            EsSnmpOpeDeleteFromESnmpOpeSnmpDAO esSnmpOpeDelDao =
                new EsSnmpOpeDeleteFromESnmpOpeSnmpDAO(getBusinessComponentContext(), userId);
            esSnmpOpeDelDao.insert(conn, dbo);
        }

    }

    /**
     * <p>[概 要] 地気の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo  ビジネスオブジェクト
     * @param sotiList 監視設備リスト
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsChiki(DBConnection conn, DataSakuseiBO dbo, List sotiList)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("地気Enの事前削除処理→→→→→→");
        }
        // 事前に、監視装置Enですでに履歴化されている装置の地気端子を削除
        EChikiPriDeleteSnmpDAO priDelDao = new EChikiPriDeleteSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = priDelDao.delete(conn, dbo);

        if (MHH.isDebug()) {
            MHH.debug("事前地気削除件数：" + count);
        }

        if (dataMakingFlg != DATA_MAKING_DELETE) {
            if (MHH.isDebug()) {
                MHH.debug("◎地気◎差分比較します");
            }
            doEsSubTables(conn, dbo, sotiList,
                    new EsChikiInsertSnmpDAO(getBusinessComponentContext(), userId),
                    new EsChikiUpdateBeforSnmpDAO(getBusinessComponentContext(), userId),
                    new EsChikiUpdateAfterSnmpDAO(getBusinessComponentContext(), userId),
                    new EsChikiDeleteSnmpDAO(getBusinessComponentContext(), userId)
                    );
        } else {
            if (MHH.isDebug()) {
                MHH.debug("◎地気◎削除処理のみ行います。");
            }
            doEsSubTables(conn, dbo, sotiList,
                    null,
                    null,
                    null,
                    new EsChikiDeleteFromEChikiSnmpDAO(getBusinessComponentContext(), userId)
                    );
        }

        if (MHH.isDebug()) {
            MHH.debug("地気の差分情報判定（追加・更新・削除分）End   ");
        }
    }

    /**
     * <p>[概 要] 計測の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo  ビジネスオブジェクト
     * @param sotiList 監視設備リスト
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsKeisoku(DBConnection conn, DataSakuseiBO dbo, List sotiList)
            throws SQLException {

        if (MHH.isDebug()) {
            MHH.debug("計測Enの事前削除処理→→→→→→");
        }
        // 事前に、監視装置Enですでに履歴化されている装置の計測端子を削除
        EKeisokuPriDeleteSnmpDAO priDelDao =
            new EKeisokuPriDeleteSnmpDAO(getBusinessComponentContext(), dbo.getUserId());
        int count = priDelDao.delete(conn, dbo);

        if (MHH.isDebug()) {
            MHH.debug("事前計測削除件数：" + count);
        }

        if (dataMakingFlg != DATA_MAKING_DELETE) {
            if (MHH.isDebug()) {
                MHH.debug("◎計測◎差分比較します");
            }
            doEsSubTables(conn, dbo, sotiList,
                    new EsKeisokuInsertSnmpDAO(getBusinessComponentContext(), userId),
                    new EsKeisokuUpdateBeforSnmpDAO(getBusinessComponentContext(), userId),
                    new EsKeisokuUpdateAfterSnmpDAO(getBusinessComponentContext(), userId),
                    new EsKeisokuDeleteSnmpDAO(getBusinessComponentContext(), userId));
        } else {
            if (MHH.isDebug()) {
                MHH.debug("◎計測◎削除処理のみ行います。");
            }
            doEsSubTables(conn, dbo, sotiList,
                    null,
                    null,
                    null,
                    new EsKeisokuDeleteFromEKeisokuSnmpDAO(getBusinessComponentContext(), userId));
        }

        if (MHH.isDebug()) {
            MHH.debug("計測の差分情報判定（追加・更新・削除分）End   ");
        }
    }

    /**
     * <p>[概 要] マクロ警報の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo  ビジネスオブジェクト
     * @param sotiList 監視設備リスト
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsMacroKeiho(DBConnection conn, DataSakuseiBO dbo, List sotiList)
            throws SQLException {

        if (dataMakingFlg != DATA_MAKING_DELETE) {
            if (MHH.isDebug()) {
                MHH.debug("◎マクロ警報◎差分比較します");
            }
            doEsSubTables(conn, dbo, sotiList,
                    new EsMacroKeihoInsertSnmpDAO(getBusinessComponentContext(), userId),
                    new EsMacroKeihoUpdateBeforSnmpDAO(getBusinessComponentContext(), userId),
                    new EsMacroKeihoUpdateAfterSnmpDAO(getBusinessComponentContext(), userId),
                    new EsMacroKeihoDeleteSnmpDAO(getBusinessComponentContext(), userId));
        } else {
            if (MHH.isDebug()) {
                MHH.debug("◎マクロ警報◎削除処理のみ行います。");
            }
            doEsSubTables(conn, dbo, sotiList,
                    null,
                    null,
                    null,
                    new EsMacroKeihoDeleteFromEMacroKeihoSnmpDAO(getBusinessComponentContext(), userId));
        }

        if (MHH.isDebug()) {
            MHH.debug("マクロ警報の差分情報判定（追加・更新・削除分）End   ");
        }
    }

    /**
     * <p>[概 要] マクロ警報条件(地気系)の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo  ビジネスオブジェクト
     * @param sotiList 監視設備リスト
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsMacroKeihjReferChiki(DBConnection conn, DataSakuseiBO dbo, List sotiList)
            throws SQLException {
        if (MHH.isDebug()) {
            MHH.debug("◎マクロ警報条件(地気系)◎の差分比較をします");
        }
        // CWK2-0108 SI4 修正開始
//        doEsSubTables(conn, dbo, sotiList,
//                        new EsMacroKeihjRefCkInsertSnmpDAO(getBusinessComponentContext(), userId),
//                        null,
//                        new EsMacroKeihjRefCkUpdateAfterSnmpDAO(getBusinessComponentContext(), userId),
//                        null);

        BusinessComponentContext context = getBusinessComponentContext();

        // 監視装置(監視依頼された情報転送装置配下)のループ
        TwKansiUnderRequestReGetDAO underDao = new TwKansiUnderRequestReGetDAO(context, userId);
        ArrayList underList = (ArrayList) underDao.select(conn, dbo);

        EsMacroKeihjRefCkUnderInsertDAO chikiUnderInsDao =
            new EsMacroKeihjRefCkUnderInsertDAO(context, userId);
        EsMacroKeihjRefCkUnderUpdateAfterDAO chikiUnderUpdAftDao =
            new EsMacroKeihjRefCkUnderUpdateAfterDAO(context, userId);

        doEsSubTables(conn, dbo, underList, chikiUnderInsDao, null, chikiUnderUpdAftDao, null);


        // 監視装置(監視依頼された情報転送装置配下以外)のループ
        TwKansiMacrojyokenNotUnderReqReGetDAO notUnderDao = new TwKansiMacrojyokenNotUnderReqReGetDAO(context, userId);
        ArrayList notUnderList = (ArrayList) notUnderDao.select(conn, dbo);

        // 故障管理ID:0000257 修正開始
        //EsMacroKeihjRefCkNotUnderInsertDAO chikiNotUnderInsDao =
        //    new EsMacroKeihjRefCkNotUnderInsertDAO(context, userId);
        //EsMacroKeihjRefCkNotUnderUpdateAfterDAO chikiNotUnderUpdAftDao =
        //    new EsMacroKeihjRefCkNotUnderUpdateAfterDAO(context, userId);
        EsMacroKeihjRefCkUnderInsertDAO chikiNotUnderInsDao =
            new EsMacroKeihjRefCkUnderInsertDAO(context, userId);
        EsMacroKeihjRefCkUnderUpdateAfterDAO chikiNotUnderUpdAftDao =
            new EsMacroKeihjRefCkUnderUpdateAfterDAO(context, userId);
        // 故障管理ID:0000257 修正終了

        doEsSubTables(conn, dbo, notUnderList, chikiNotUnderInsDao, null, chikiNotUnderUpdAftDao, null);

        // CWK2-0108 SI4 修正終了

        if (MHH.isDebug()) {
            MHH.debug("マクロ警報条件(地気系)の差分情報判定（追加・更新・削除分）End   ");
        }
    }

    /**
     * <p>[概 要] マクロ警報条件(計測系)の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo  ビジネスオブジェクト
     * @param sotiList 監視設備リスト
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsMacroKeihjReferKeisoku(DBConnection conn, DataSakuseiBO dbo, List sotiList)
            throws SQLException {
        if (MHH.isDebug()) {
            MHH.debug("◎マクロ警報条件(計測系)◎の差分比較をします");
        }
        // CWK2-0108 SI4 修正開始
//        doEsSubTables(conn, dbo, sotiList,
//                        new EsMacroKeihjRefKskInsertSnmpDAO(getBusinessComponentContext(), userId),
//                        null,
//                        new EsMacroKeihjRefKskUpdateAfterSnmpDAO(getBusinessComponentContext(), userId),
//                        null);

        BusinessComponentContext context = getBusinessComponentContext();

        // 監視装置(監視依頼された情報転送装置配下)のループ
        TwKansiUnderRequestReGetDAO underDao = new TwKansiUnderRequestReGetDAO(context, userId);
        ArrayList underList = (ArrayList) underDao.select(conn, dbo);

        EsMacroKeihjRefKskUnderInsertDAO kskUnderInsDao =
            new EsMacroKeihjRefKskUnderInsertDAO(context, userId);
        EsMacroKeihjRefKskUnderUpdateAfterDAO kskUnderUpdAftDao =
            new EsMacroKeihjRefKskUnderUpdateAfterDAO(context, userId);

        doEsSubTables(conn, dbo, underList, kskUnderInsDao, null, kskUnderUpdAftDao, null);


        // 監視装置(監視依頼された情報転送装置配下以外)のループ
        TwKansiMacrojyokenNotUnderReqReGetDAO notUnderDao = new TwKansiMacrojyokenNotUnderReqReGetDAO(context, userId);
        ArrayList notUnderList = (ArrayList) notUnderDao.select(conn, dbo);

        // 故障管理ID:0000257 修正開始
        //EsMacroKeihjRefKskNotUnderInsertDAO kskNotUnderInsDao =
        //    new EsMacroKeihjRefKskNotUnderInsertDAO(context, userId);
        //EsMacroKeihjRefKskNotUnderUpdateAfterDAO kskNotUnderUpdAftDao =
        //    new EsMacroKeihjRefKskNotUnderUpdateAfterDAO(context, userId);
        EsMacroKeihjRefKskUnderInsertDAO kskNotUnderInsDao =
            new EsMacroKeihjRefKskUnderInsertDAO(context, userId);
        EsMacroKeihjRefKskUnderUpdateAfterDAO kskNotUnderUpdAftDao =
            new EsMacroKeihjRefKskUnderUpdateAfterDAO(context, userId);
        // 故障管理ID:0000257 修正終了
        
        doEsSubTables(conn, dbo, notUnderList, kskNotUnderInsDao, null, kskNotUnderUpdAftDao, null);

        // CWK2-0108 SI4 修正終了

        if (MHH.isDebug()) {
            MHH.debug("マクロ警報条件(計測系)の差分情報判定（追加・更新・削除分）End   ");
        }
    }

    /**
     * <p>[概 要] マクロ警報条件(共通系)の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo  ビジネスオブジェクト
     * @param sotiList 監視設備リスト
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsMacroKeihjReferChikiAndKeisoku(DBConnection conn, DataSakuseiBO dbo, List sotiList)
            throws SQLException {

        if (dataMakingFlg != DATA_MAKING_DELETE) {
            if (MHH.isDebug()) {
                MHH.debug("◎マクロ警報条件(共通系)◎差分比較します");
            }
            // CWK2-0108 SI4 修正開始
//            doEsSubTables(conn, dbo, sotiList,
//                    null,
//                    new EsMacroKeihjRefCkAndKskUpdateBeforeSnmpDAO(getBusinessComponentContext(), userId),
//                    null,
//                    new EsMacroKeihjRefCkAndKskDeleteSnmpDAO(getBusinessComponentContext(), userId));

            BusinessComponentContext context = getBusinessComponentContext();

            // 監視装置(監視依頼された情報転送装置配下)のループ
            TwKansiUnderRequestReGetDAO underDao = new TwKansiUnderRequestReGetDAO(context, userId);
            ArrayList underList = (ArrayList) underDao.select(conn, dbo);

            EsMacroKeihjRefUnderUpdateBeforeDAO underUpdBefDao =
                new EsMacroKeihjRefUnderUpdateBeforeDAO(context, userId);

            doEsSubTables(conn, dbo, underList, null, underUpdBefDao, null, null);


            // 監視装置(監視依頼された情報転送装置配下以外)のループ
            TwKansiMacrojyokenNotUnderReqReGetDAO notUnderDao =
                new TwKansiMacrojyokenNotUnderReqReGetDAO(context, userId);
            ArrayList notUnderList = (ArrayList) notUnderDao.select(conn, dbo);

            EsMacroKeihjRefNotUnderUpdateBeforeDAO notUnderUpdBefDao =
                new EsMacroKeihjRefNotUnderUpdateBeforeDAO(context, userId);

            doEsSubTables(conn, dbo, notUnderList, null, notUnderUpdBefDao, null, null);

            // 監視装置のループ
            EsMacroKeihjRefCkAndKskDeleteReDAO deleteDao =
                new EsMacroKeihjRefCkAndKskDeleteReDAO(context, userId);

            doEsSubTables(conn, dbo, notUnderList, null, null, null, deleteDao);

            // CWK2-0108 SI4 修正終了
        } else {
            if (MHH.isDebug()) {
                MHH.debug("◎マクロ警報条件(共通系)◎データ作成フラグ = 2(削除)時の処理を選択します");
            }
            doEsSubTables(conn, dbo, sotiList,
                    null,
                    null,
                    null,
                    new EsMacroKeihjRefCkAndKskDeleteFromEMacroKeihjSnmpDAO(getBusinessComponentContext(), userId));
        }

        if (MHH.isDebug()) {
            MHH.debug("マクロ警報条件(共通系)の差分情報判定（追加・更新・削除分）End   ");
        }
    }

    /**
     * <p>[概 要] 簡易ＲＥ収容情報の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo  ビジネスオブジェクト
     * @param sotiList 監視設備リスト
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsKanniSyuu(DBConnection conn, DataSakuseiBO dbo, List sotiList)
            throws SQLException {

        if (dataMakingFlg != DATA_MAKING_DELETE) {
            if (MHH.isDebug()) {
                MHH.debug("◎簡易ＲＥ収容情報◎差分比較します");
            }
            // 追加・削除分
            doEsSubTables(conn, dbo, sotiList,
                            new EsKanniSyuuInsertSnmpDAO(getBusinessComponentContext(), userId),
                            null,
                            null,
                            new EsKanniSyuuDeleteSnmpDAO(getBusinessComponentContext(), userId));

            EsSotiBO sotiBo = new EsSotiBO(dbo);
            sotiBo.setDataSatblId(dbo.getDataSatblId());                 // データ作成対象ＩＤ
            sotiBo.setKansiIraiId(dbo.getKansiIraiId()); // 監視依頼ＩＤ
            sotiBo.setDataSaId(dbo.getDataSaId());       // データ作成要求ＩＤ

            // 更新前分
            EsKanniSyuuUpdateBeforSnmpDAO esKanniSyuuUpdBefDao =
                    new EsKanniSyuuUpdateBeforSnmpDAO(getBusinessComponentContext(), userId);
            esKanniSyuuUpdBefDao.insert(conn, sotiBo);

            // 更新後分
            EsKanniSyuuUpdateAfterSnmpDAO esKanniSyuuUpdAftDao =
                    new EsKanniSyuuUpdateAfterSnmpDAO(getBusinessComponentContext(), userId);
            esKanniSyuuUpdAftDao.insert(conn, sotiBo);

        } else {
            if (MHH.isDebug()) {
                MHH.debug("◎簡易ＲＥ収容情報◎削除処理のみ行います。");
            }
            // 削除分
            doEsSubTables(conn, dbo, sotiList,
                            null,
                            null,
                            null,
                            new EsKanniSyuuDeleteFromEKanniSyuuSnmpDAO(getBusinessComponentContext(), userId));
        }

        if (MHH.isDebug()) {
            MHH.debug("簡易ＲＥ収容情報の差分情報判定（追加・更新・削除分）End   ");
        }
    }

    /**
     * <p>[概 要] ビル・フロア対応の差分比較をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo  ビジネスオブジェクト
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsBlfloorTaio(DBConnection conn, DataSakuseiBO dbo)
            throws SQLException {
        if (MHH.isDebug()) {
            MHH.debug("◎ビル・フロア対応◎の差分比較をします。");
        }
        // ビル・フロア対応差分テーブルを削除分します
        EsBlfloorTaioDeleteSnmpDAO esBlfloorTaioDelDao =
                new EsBlfloorTaioDeleteSnmpDAO(getBusinessComponentContext(), userId);
        esBlfloorTaioDelDao.insert(conn, dbo);

        if (MHH.isDebug()) {
            MHH.debug("ビル・フロア対応の差分情報判定（削除分） End   ");
        }

        // ビル・フロア対応差分テーブルを追加します
        EsBlfloorTaioInsertSnmpDAO esBlfloorTaioInsDao =
                new EsBlfloorTaioInsertSnmpDAO(getBusinessComponentContext(), userId);
        esBlfloorTaioInsDao.insert(conn, dbo);

        if (MHH.isDebug()) {
            MHH.debug("ビル・フロア対応の差分情報判定（追加分）End   ");
        }
    }

    /**
     * <p>[概 要] 設備運転状態テーブルの差分更新をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsUntenTm(DBConnection conn, DataSakuseiBO dbo)
            throws SQLException {
        if (MHH.isDebug()) {
            MHH.debug("◎設備運転状態テーブル◎の差分更新をします");
        }
        // エンジン運転時間情報の検索A
        TwKansiSelectASnmpDAO twKansiSelADao = new TwKansiSelectASnmpDAO(getBusinessComponentContext(), userId);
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
                row.setDataSakuseiId(dbo.getDataSakuseiId());

                // 設備運転状態テーブルの追加A
                EsUntenTmInsertASnmpDAO esUntenTmInsADao =
                        new EsUntenTmInsertASnmpDAO(getBusinessComponentContext(), userId);
                int count = esUntenTmInsADao.insert(conn, row);
                if (MHH.isDebug()) {
                    MHH.debug("＠＠＠設備運転状態テーブルの追加AOK : (" + count + "件)" + (i + 1));
                }

                // エンジン運転時間情報の検索B
                TwSotiHSelectSnmpDAO sotiHSelDao =
                        new TwSotiHSelectSnmpDAO(getBusinessComponentContext(), userId);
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
                        EsUntenTmUpdateASnmpDAO esUntenTmUpdADao =
                                new EsUntenTmUpdateASnmpDAO(getBusinessComponentContext(), userId);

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
        TwKskSetteiSelectSnmpDAO twKskSetteiSelBDao =
                new TwKskSetteiSelectSnmpDAO(getBusinessComponentContext(), userId);
        ArrayList kansiBList = (ArrayList) twKskSetteiSelBDao.select(conn, dbo);

        if (!kansiBList.isEmpty()) {
            for (int i = 0; i < kansiBList.size(); i++) {
                EsUntenTmBO row = (EsUntenTmBO) kansiBList.get(i);
                if (MHH.isDebug()) {
                    MHH.debug("＃＃＃蓄電池耐用保持時間情報の検索A：" + (i + 1) + "件目" + (i + 1));
                    MHH.debug("レコードＩＤ: " + row.getCRecId());
                    MHH.debug("ビルＩＤ: " + row.getCBillId());
                    MHH.debug("エンジン・蓄電池ＣＤ: " + row.getAEngbatsbtCd());
                }

                row.setDataSaId(dbo.getDataSaId());         // データ作成要求ＩＤ
                row.setKansiIraiId(dbo.getKansiIraiId());   // 監視依頼ＩＤ
                row.setDataSaFlg(dbo.getDataSaFlg());       // データ作成フラグ
                row.setUserId(dbo.getDataYoukyuId());       // 作成要求者ＩＤ
                row.setDataSatblId(dbo.getDataSatblId());   // データ作成対象ＩＤ
                row.setDataSakuseiId(dbo.getDataSakuseiId());

                // 設備運転状態テーブルの追加B
                EsUntenTmInsertBSnmpDAO esUntenTmInsBDao =
                        new EsUntenTmInsertBSnmpDAO(getBusinessComponentContext(), userId);
                int count = esUntenTmInsBDao.insert(conn, row);
                if (MHH.isDebug()) {
                    MHH.debug("＠＠＠設備運転状態テーブルの追加BOK : (" + count + "件)" + (i + 1));
                }

                // 蓄電池耐用保持時間情報の検索B
                TwHojiKanriSelectSnmpDAO hojiKanriSelDao =
                        new TwHojiKanriSelectSnmpDAO(getBusinessComponentContext(), userId);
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
                        EsUntenTmUpdateBSnmpDAO esUntenTmUpdBDao =
                                new EsUntenTmUpdateBSnmpDAO(getBusinessComponentContext(), userId);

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
     * <p>[概 要] 蓄電池名称テーブルの差分更新をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn データコネクション
     * @param dbo 検索条件
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsBattNm(DBConnection conn, DataSakuseiBO dbo)
            throws SQLException {
        if (MHH.isDebug()) {
            MHH.debug("◎蓄電池名称テーブル◎の差分更新をします");
        }
        EsBattNmInsertSnmpDAO battNmInsDao =
                new EsBattNmInsertSnmpDAO(getBusinessComponentContext(), userId);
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
     * <p>[概 要] ES データを追加します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnection オブジェクト
     * @param dbo ビジネスオブジェクト
     * @param allList 監視装置の追加・更新・削除分リスト
     * @param insDao 追加用データアクセスオブジェクト
     * @param updBefDao 更新前用データアクセスオブジェク
     * @param updAftDao 更新後用データアクセスオブジェク
     * @param delDao 削除用データアクセスオブジェク
     * @throws SQLException データベースアクセスエラーの場合
     */
    public void doEsSubTables(DBConnection conn, DataSakuseiBO dbo, List allList, IInsertDataAccessObject insDao,
                    IInsertDataAccessObject updBefDao, IInsertDataAccessObject updAftDao,
                    IInsertDataAccessObject delDao) throws SQLException {

        for (int i = 0; i < allList.size(); i++) {
            EsSotiBO bo = (EsSotiBO) allList.get(i);
            bo.setKansiIraiId(dbo.getKansiIraiId());    // 監視依頼ID
            bo.setDataSaId(dbo.getDataSaId());          // データ作成要求ID
            bo.setDataSatblId(dbo.getDataSatblId());                    // データ作成対象ID
            bo.setDataSakuseiId(dbo.getDataSakuseiId());
            if (insDao != null) {
                insDao.insert(conn, bo);
            }
            if (updBefDao != null) {
                updBefDao.insert(conn, bo);
            }
            if (updAftDao != null) {
                updAftDao.insert(conn, bo);
            }
            if (delDao != null) {
                delDao.insert(conn, bo);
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
 * $Log: MonitorDataMergeSnmpBC.java,v $
 * Revision 1.2  2017/07/10 05:10:54  chin
 * III-V1-5-1 変更 コーディング完了
 *
 */
