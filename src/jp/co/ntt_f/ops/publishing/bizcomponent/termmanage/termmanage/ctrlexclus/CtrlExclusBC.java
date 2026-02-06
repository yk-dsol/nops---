package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.ctrlexclus;

import java.sql.SQLException;
//CWK2-0126PT2 修正開始
//import java.util.ArrayList;
//import java.util.List;
//CWK2-0126PT2 修正終了

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.LogUtil;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingConstants;
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.severedestruction.SevereDestructionManager;
import jp.co.ntt_f.ops.common.constants.GekijinFlgConstants;
//CWK2-0126PT2 修正開始
import jp.co.ntt_f.ops.base.bizcomponent.IBusinessComponent;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
//CWK2-0126PT2 修正終了

/**
 * <p>[概 要] 統制排他制御機能のコンポーネントクラスです。</p>
 * <p>[詳 細] 統制端末使用画面権の登録、削除を行ロックによって管理
 *            し、整合性を保つクラスです。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/6/13 CWK2-0126PT2 対応。<br>
 *           2017/06/27 III-V1-5-1 変更。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.4 $</p>
 * @author 笹本 雅也
 * @author 2006/6/13 戸谷 孝太郎 CWK2-0126PT2 バグ修正
 * @author 2017/06/27 田頭 翼 III-V1-5-1 変更
 * @see AbstractPublishingBC
 */
public final class CtrlExclusBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CtrlExclusBC.java,v 1.4 2017/06/27 01:09:43 t.tagashira Exp $";

    /**
     * 監視端末の統制権限であることを示します。
     */
    public static final int CTRLEXCLUS = 1;

    /**
     * お客様端末の統制権限であることを示します。
     */
    public static final int CTRLEXCLUSCUST = 2;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(CtrlExclusBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "統制排他制御処理";

    /**
     * DBLINK名です。
     */
    private final String dblinkName;

    /**
     * DB 障害オラクルエラーコードです。
     */
    private static final int[] DB_PROBLEM_ORACLE_ERROR_CODES = {28, 17002, 17008, 17410, 2068, 3113};

    /**
     * DB 障害オラクルエラーメッセージです。
     */
    private static final String[] DB_PROBLEM_ORACLE_ERROR_MESSAGES = {"OALL8 is in an inconsistent state"};

    //CWK2-0126PT2 修正開始
    /**
     * 激甚状態です。
     */
    private int svreStatFlg = NullValueConstants.INT_NULL;

    /**
     * DBコネクションです。
     */
    private final DBConnection conn;
    //CWK2-0126PT2 修正終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public CtrlExclusBC(BusinessComponentContext componentContext) {
        super(componentContext);
        // III-V1-5-1 修正開始
        //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
        //dblinkName = "@" + dscProxy.getEastAndWestDbLinkName();
        //CWK2-0126PT2 修正行
        conn = (DBConnection)componentContext.get(IBusinessComponent.DB_CONNECTION_KEY);
        dblinkName = "@" + conn.getDbLinkName();
        // III-V1-5-1 修正終了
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

        //CWK2-0126PT2 修正開始
//        if (MHH.isDebug()) {
//            MHH.debug("Start " + this.getClass().getName());
//        }
//
//        // コネクションの取得
//        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
//
//        // 統制排他機能パラメータクラスを取得
//        CtrlExclusBO req = (CtrlExclusBO)context.get(CtrlExclusBO.CTRLEXCLUS);
//
//        // 激甚フラグ取得用インスタンス取得処理
//        SevereDestructionManager severeDestruction = SevereDestructionManager.getInstance();
//
//        // 配信端末を検索
//        List result = new ArrayList();
//        int checkLockNum = 0;
//        req.setCtrlExclusFlg(true);
//
//        // 対象行ロック取得処理
//        req.setDblinkNm(" ");
//        SelectCtrlExclusDAO locksql = new SelectCtrlExclusDAO();
//        if (req.getGamenCd() == CTRLEXCLUS) {
//            try {
//                result = (ArrayList)locksql.select(conn, req);
//            } catch (SQLException e) {
//                // 対象行にロック出来なかった場合です
//                if (e.getErrorCode() == PublishingConstants.CTRL_EXCLUS_ERR_CODE) {
//                    checkLockNum++;
//                } else {
//                    throw new BusinessComponentException(e.getMessage(), e);
//                }
//            }
//            if (result.size() == 0) {
//                checkLockNum++;
//            }
//        } else {
//            try {
//                result = (ArrayList)locksql.select(conn, req);
//                if (result.size() == 0) {
//                    checkLockNum++;
//                }
//
//                try {
//                    if (severeDestruction.getGekijinFlg() == GekijinFlgConstants.USUALLY_OPERATION) {
//                        dblinkFlg = new Boolean(true);
//                        req.setDblinkNm(dblinkName);
//                        result = (ArrayList)locksql.select(conn, req);
//                    }
//
//                    if (result.size() == 0) {
//                        checkLockNum++;
//                    }
//
//                } catch (SQLException sqlEx) {
//                    dbLinkAccessErrorCatch(sqlEx);
//                }
//
//            } catch (SQLException e) {
//                //（行ロック中）のエラーコードになります。
//                if (e.getErrorCode() == PublishingConstants.CTRL_EXCLUS_ERR_CODE) {
//                    checkLockNum++;
//                } else {
//                    throw new BusinessComponentException(e.getMessage(), e);
//                }
//            }
//        }
//
//        // 対象行がロック出来たかどうかを判定します。（１以上: 失敗  ０: 取得）
//        if (checkLockNum == 0) {
//            // 初期化の為DBLINK名を一度クリアします。
//            req.setDblinkNm(" ");
//            UpdateCtrlExclusDAO updatesql = new UpdateCtrlExclusDAO();
//            if (req.getGamenCd() == CTRLEXCLUS) {
//                try {
//                    updatesql.update(conn, req);
//                } catch (SQLException e) {
//                    throw new BusinessComponentException(e.getMessage(), e);
//                }
//            } else {
//                try {
//                    updatesql.update(conn, req);
//
//                } catch (SQLException e) {
//                    throw new BusinessComponentException(e.getMessage(), e);
//                }
//
//                try {
//                    if (severeDestruction.getGekijinFlg() == GekijinFlgConstants.USUALLY_OPERATION) {
//                        dblinkFlg = new Boolean(true);
//                        req.setDblinkNm(dblinkName);
//                        updatesql.update(conn, req);
//                    }
//
//                } catch (SQLException sqlEx) {
//                    dbLinkAccessErrorCatch(sqlEx);
//                }
//            }
//
//            //引渡すオブジェクトに処理成功結果を格納します
//            req.setCtrlExclusFlg(false);
//            context.put(CtrlExclusBO.CTRLEXCLUS, req);
//        }
//        if (MHH.isDebug()) {
//            MHH.debug("統制排他フラグ＝" + req.getCtrlExclusFlg());
//            MHH.debug("End " + this.getClass().getName());
//        }



        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        // 統制排他制御情報を取得
        CtrlExclusBO param = (CtrlExclusBO)context.get(CtrlExclusBO.CTRLEXCLUS);
        // 激甚状態を取得
        svreStatFlg = SevereDestructionManager.getInstance().getGekijinFlg();

        if (MHH.isDebug()) {
            MHH.debug(param.toString());
            MHH.debug("svreStatFlg = " + svreStatFlg);
        }

        boolean result = false;

        if (param.getProcCd() == CtrlExclusBO.GETPROC) {
            // 監視端末の統制権限を取得する場合
            if (param.getGamenCd() == CTRLEXCLUS) {
                result = getCtrlExclusMonitor(param);

            // お客様端末の統制権限を取得する場合
            } else {
                result = getCtrlExclusCust(param);
            }

        } else {
            // 監視端末の統制権限を返却する場合
            if (param.getGamenCd() == CTRLEXCLUS) {
                result = returnCtrlExclusMonitor(param);

            // お客様端末の統制権限を返却する場合
            } else {
                result = returnCtrlExclusCust(param);
            }
        }

        // 処理異常有無フラグを設定
        if (result) {
            param.setCtrlExclusFlg(false);

        } else {
            param.setCtrlExclusFlg(true);
        }

        context.put(CtrlExclusBO.CTRLEXCLUS, param);


        if (MHH.isDebug()) {
            MHH.debug("ctrlexclusFlg = " + param.getCtrlExclusFlg());
            MHH.debug("End " + this.getClass().getName());
        }
        //CWK2-0126PT2 修正終了
    }

    /**
     * <p>[概 要] SQLException がデータベース障害ならTrueを返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param e 調査する SQLException
     * @return SQLException がデータベース障害どうか
     */
    private boolean isDbProblemSQLException(SQLException e) {

        int errCode = e.getErrorCode();
        String errMessage = e.getMessage();
        for (int i = 0; i < DB_PROBLEM_ORACLE_ERROR_CODES.length; i++) {
            if (errCode == DB_PROBLEM_ORACLE_ERROR_CODES[i]) {
                return true;
            }
        }
        for (int i = 0; i < DB_PROBLEM_ORACLE_ERROR_MESSAGES.length; i++) {
            if (errMessage.indexOf(DB_PROBLEM_ORACLE_ERROR_MESSAGES[i]) != -1) {
                return true;
            }
        }
        return false;

    }

    /**
     * <p>[概 要] 対向センタへのDBアクセス例外発生時の処理を実行します。</p>
     * <p>[詳 細] 例外発生時の処理を行います。</p>
     * <p>[備 考] 必要に応じて実装して下さい。</p>
     * @param sqlEx SQL例外
     * @throws BusinessComponentException 例外発生時処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 例外発生時処理の実行に失敗した場合
     */
    private void dbLinkAccessErrorCatch(SQLException sqlEx)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (isDbProblemSQLException(sqlEx)) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        Object obj = getBusinessComponentContext().get(ICsMessage.REQUEST_MESSAGE_KEY);
        String userId = null;
        if (obj != null) {
            userId = ((AbstractCsMessage)obj).getUserId();
        }

        FatalErrorLogHelper logHelper = LogUtil.createFatalErrorLogHelper(
                FUNCTION_NAME, userId, new BusinessComponentException(sqlEx.getMessage(), sqlEx));
        logHelper.writeLog();
    }

    /**
     * <p>[概 要] 監視端末の統制権限を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
   　* <p>[履 歴] CWK2-0126PT2 対応により追加。</p>
     * @param param 統制排他制御情報
     * @return 権限が取得できた場合はtrue、取得できなかった場合はfalse
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean getCtrlExclusMonitor(CtrlExclusBO param)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("監視端末の統制権限を取得");
        }

        int count = 0;
        SelectCtrlExclusDAO selCtrlExclus = new SelectCtrlExclusDAO();

        try {
            param.setReverseOpcAccessFlg(false);
            count = selCtrlExclus.select(conn, param).size();

        } catch (SQLException sqlEx) {
            if (sqlEx.getErrorCode() == PublishingConstants.CTRL_EXCLUS_ERR_CODE) {
                if (MHH.isDebug()) {
                    MHH.debug("リソースビジーが発生");
                }
                return false;

            } else {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }
        }

        if (count > 0) {
            UpdateCtrlExclusDAO updCtrlExclus = new UpdateCtrlExclusDAO();

            try {
                param.setReverseOpcAccessFlg(false);
                updCtrlExclus.update(conn, param);

            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }

            return true;

        } else {

            return false;
        }
    }

    /**
     * <p>[概 要] 監視端末の統制権限を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
   　* <p>[履 歴] CWK2-0126PT2 対応により追加。</p>
     * @param param 統制排他制御情報
     * @return 権限を返却した場合はtrue、返却する権限が存在しない場合はfalse
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean returnCtrlExclusMonitor(CtrlExclusBO param)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("監視端末の統制権限を返却");
        }

        int count = 0;
        SelectCtrlExclusDAO selCtrlExclus = new SelectCtrlExclusDAO();

        try {
            param.setReverseOpcAccessFlg(false);
            count = selCtrlExclus.select(conn, param).size();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (count > 0) {
            UpdateCtrlExclusDAO updCtrlExclus = new UpdateCtrlExclusDAO();

            try {
                param.setReverseOpcAccessFlg(false);
                updCtrlExclus.update(conn, param);

            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }

            return true;

        } else {

            return false;
        }
    }

    /**
     * <p>[概 要] お客様端末の統制権限を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
   　* <p>[履 歴] CWK2-0126PT2 対応により追加。</p>
     * @param param 統制排他制御情報
     * @return 権限が取得できた場合はtrue、取得できなかった場合はfalse
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean getCtrlExclusCust(CtrlExclusBO param)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("お客様端末の統制権限を取得");
        }

        int count = 0;
        int countReverse = 0;

        SelectCtrlExclusDAO selCtrlExclus = new SelectCtrlExclusDAO();

        try {
            param.setReverseOpcAccessFlg(false);
            count = selCtrlExclus.select(conn, param).size();

            if ((count > 0)
                    && svreStatFlg == GekijinFlgConstants.USUALLY_OPERATION) {

                dblinkFlg = new Boolean(true);

                try {
                    param.setReverseOpcAccessFlg(true);
                    countReverse = selCtrlExclus.select(conn, param).size();

                } catch (SQLException sqlEx) {
                    if (sqlEx.getErrorCode() == PublishingConstants.CTRL_EXCLUS_ERR_CODE) {
                        MHH.debug("リソースビジーが発生");
                        return false;

                    } else {
                        dbLinkAccessErrorCatch(sqlEx);
                        return false;
                    }
                }
            }

        } catch (SQLException sqlEx) {
            if (sqlEx.getErrorCode() == PublishingConstants.CTRL_EXCLUS_ERR_CODE) {
                MHH.debug("リソースビジーが発生");
                return false;

            } else {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }
        }


        if (count > 0 && countReverse > 0) {

            dblinkFlg = new Boolean(true);

            try {
                UpdateCtrlExclusDAO updCtrlExclus = new UpdateCtrlExclusDAO();

                param.setReverseOpcAccessFlg(false);
                updCtrlExclus.update(conn, param);

                param.setReverseOpcAccessFlg(true);
                updCtrlExclus.update(conn, param);

            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }

            return true;

        } else if (svreStatFlg != GekijinFlgConstants.USUALLY_OPERATION && count > 0) {

            try {
                UpdateCtrlExclusDAO updCtrlExclus = new UpdateCtrlExclusDAO();

                param.setReverseOpcAccessFlg(false);
                updCtrlExclus.update(conn, param);

            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }

            return true;

        } else {

            return false;
        }
    }

    /**
     * <p>[概 要] お客様端末の統制権限を返却します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
   　* <p>[履 歴] CWK2-0126PT2 対応により追加。</p>
     * @param param 統制排他制御情報
     * @return 権限を返却した場合はtrue、返却する権限が存在しない場合はfalse
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean returnCtrlExclusCust(CtrlExclusBO param)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("お客様端末の統制権限を返却");
        }

        SelectCtrlExclusDAO selCtrlExclus = new SelectCtrlExclusDAO();
        UpdateCtrlExclusDAO updCtrlExclus = new UpdateCtrlExclusDAO();


        int countSel = 0;
        int countUpd = 0;

        try {
            param.setReverseOpcAccessFlg(false);
            countSel = selCtrlExclus.select(conn, param).size();

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        if (countSel > 0) {
            try {
                param.setReverseOpcAccessFlg(false);
                countUpd = updCtrlExclus.update(conn, param);

            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }
        }


        int countReverseSel = 0;
        int countReverseUpd = 0;

        if (svreStatFlg == GekijinFlgConstants.USUALLY_OPERATION) {

            dblinkFlg = new Boolean(true);

            try {
                param.setReverseOpcAccessFlg(true);
                countReverseSel = selCtrlExclus.select(conn, param).size();

            } catch (SQLException sqlEx) {
                dbLinkAccessErrorCatch(sqlEx);
            }

            if (countReverseSel > 0) {
                try {
                    param.setReverseOpcAccessFlg(true);
                    countReverseUpd = updCtrlExclus.update(conn, param);

                } catch (SQLException sqlEx) {
                    dbLinkAccessErrorCatch(sqlEx);
                }
            }
        }

        return countUpd > 0 || countReverseUpd > 0;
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
 * $Log: CtrlExclusBC.java,v $
 * Revision 1.4  2017/06/27 01:09:43  t.tagashira
 * DBLink名取得方法の変更
 *
 */
