package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.termmanage.dispmonitorareaspareterm;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.AbstractCsMessage;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
//CWK2-0158MA 削除行
//import jp.co.ntt_f.ops.base.util.log.FatalErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
//CWK2-0043SP 追加開始
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
//CWK2-0043SP 追加開始
import jp.co.ntt_f.ops.message.cs.termmanage.termmanage.dispmonitorareaspareterm.DispMonitorAreaSpareTermBO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 監視区域表示画面初期表示情報取得ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/03/27 CWK2-0043SP 対応。
 *            2006/09/21 CWK2-0158MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 八木橋 学
 * @author 2006/03/27 上間 祐芳 CWK2-0043SP 非統制端末の基本監視区域表示廃止
 * @author 2006/09/21 重井 真   CWK2-0158MA 故障対応
 * @see AbstractPublishingBC
 */
public final class DispMonitorAreaSpareTermInitBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DispMonitorAreaSpareTermInitBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "DISP_MONITOR_AREA_SPARE_TERM_INIT_BC";

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "DispMonitorAreaSpareTermInitBC";

    /**
     * 1件も取得できなかった場合のダイアログメッセージIDです。
     */
    private static final String NOTHING_DATA = "CB20001";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PGNAME);

    /**
     * DBLINKアクセスを制限する為のフラグです。
     */
    private int opcSbtFlg = NullValueConstants.INT_NULL;

    /**
     * DBLINK名です。
     */
    private String dbLinkNm = null;

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DispMonitorAreaSpareTermInitBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DispMonitorAreaSpareTermInitBC(BusinessComponentContext context) {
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

            if (MHH.isDebug()) {
                MHH.debug("Start:" + FUNCTION_NAME);
            }

            //コネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
            //リクエストメッセージを取得
            AbstractCsMessage req = (AbstractCsMessage)context.get(ICsMessage.REQUEST_MESSAGE_KEY);
            //BOを作成
            DispMonitorAreaSpareTermBO resMessage = new DispMonitorAreaSpareTermBO();
            resMessage = (DispMonitorAreaSpareTermBO)req;
            //異常端末一覧データを取得
            resMessage.setDetailTable(getAbnomalTermInfo(conn, resMessage));

            //詳細行格納ワークコレクションを作成
            List workDetail = new ArrayList();
            //CWK2-0043SP 修正開始
            ////ユーザ区分と端末共通情報の端末管理IDをもとに
            ////個別監視フラグを取得
            //int kansiFlg = getTermInfo(conn, resMessage).getKansiFlg();
            ////ツリーデータを取得
            //workDetail = getSetUpArea(context, conn, resMessage, kansiFlg);

            //検索結果が0件でもエラーとしない(非統制端末の基本監視区域表示やお客さま端末の区域表示)
            boolean resultIsZeroOk = true;

            //ユーザ区分と監視状況表示画面で選択された端末管理IDをもとに
            //選択された端末の個別監視フラグとユーザ区分コードを取得
            DispMonitorAreaSpareTermBO termInfo = getTermInfo(conn, resMessage);
            int kansiFlg = termInfo.getKansiFlg();
            int userKbn  = termInfo.getSelectedUserKbnCd();

            //非統制端末の基本監視以外の場合、監視区域検索をおこなう。
            if (KansiFlagConstants.INDIVIDUAL == kansiFlg || UserDivCdConstants.REGULATION_TERMINAL_USER == userKbn) {
                //ツリーデータを取得
                workDetail = getSetUpArea(context, conn, resMessage, kansiFlg);
                resultIsZeroOk = false;
            }
            //CWK2-0043SP 修正終了

            //CWK2-0043SP 修正開始
            //if (workDetail.size() == 0) {
            //件数が0件かつ、非統制端末の基本監視以外の場合
            if (workDetail.size() == 0 && !resultIsZeroOk) {
            //CWK2-0043SP 修正終了
                //ツリーデータが０件だった場合のメッセージIDをセット
                DispMonitorAreaSpareTermBO res = new DispMonitorAreaSpareTermBO();
                res = resMessage;
                res.setDialogMessageId(NOTHING_DATA);
                res.setDialogMessage(MessageHandlerUtil.getMessage(NOTHING_DATA));
                res.setProcessResult(ProcessResultConstants.ERROR);
                context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);
                res.setMessageId(NOTHING_DATA);
                //CWK2-0158MA 削除行
                //writeFatalLog(resMessage);
                throw new EscapeBusinessComponentException();
            }

            //ツリーデータを電文に設定
            resMessage.setDetailTree(workDetail);

            //コンテキストに結果をセット
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, resMessage);

            if (MHH.isDebug()) {
                MHH.debug("End:" + FUNCTION_NAME);
            }

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 個別監視フラグを取得します。</p>
     * <p>[詳 細] ユーザ区分、端末管理ID(画面間パラメータ)をキーに端末管理Enから取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    conn コネクション
     * @param    bo   ビジネスオブジェクト
     * @return   個別監視フラグ
     * @throws   SQLException データベースアクセスエラーが発生した場合
     */
    private DispMonitorAreaSpareTermBO getTermInfo (DBConnection conn, DispMonitorAreaSpareTermBO bo)
            throws SQLException {

        //DAO戻り値用のIteratorオブジェクト
        Iterator result = null;
        //メソッド戻り値用のビジネスオブジェクト
        DispMonitorAreaSpareTermBO resultbo = new DispMonitorAreaSpareTermBO();

        /*
         * 端末管理情報取得DAO
         */
        SelectDispMonitorAreaSpareTermInfoDAO termInfoDao =
            new SelectDispMonitorAreaSpareTermInfoDAO(bo.getPersonalUserId());

        //情報取得
        result = termInfoDao.select(conn, bo).iterator();

        while (result.hasNext()) {
            resultbo = (DispMonitorAreaSpareTermBO)result.next();
        }

        return resultbo;

    }

    /**
     * <p>[概 要] DAOを呼び出して取得データを返却します。</p>
     * <p>[詳 細] 呼び出し元で設定した個別監視フラグによって、基本監視、個別監視用のデータを取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    context       共有オブジェクト格納オブジェクト
     * @param    conn          コネクション
     * @param    resMessage    ビジネスオブジェクト
     * @param    key           個別監視フラグ
     * @return   ツリー表示情報リスト
     * @throws   SQLException データベースアクセスエラーが発生した場合
     * @throws   EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    private List getSetUpArea(BusinessComponentContext context, DBConnection conn,
            DispMonitorAreaSpareTermBO resMessage, int key) throws SQLException, EscapeBusinessComponentException {

        // 戻り値用のListオブジェクト
        List workDetail = new ArrayList();
        // DAO戻り値用のIteratorオブジェクト
        Iterator result = null;

        // 個別監視の場合
        if (KansiFlagConstants.INDIVIDUAL == key) {

            //通常時、激甚時とも同じDAO
            SelectDispMonitorAreaSpareTermInfoNomalIndividualDAO areaInfoDao =
            new SelectDispMonitorAreaSpareTermInfoNomalIndividualDAO(resMessage.getPersonalUserId());

            //結果一覧取得
            result = areaInfoDao.select(conn, resMessage).iterator();

            while (result.hasNext()) {
                workDetail.add(result.next());
            }
        // 基本監視の場合
        } else if (KansiFlagConstants.BASIC == key) {
            // 監視区域一覧取得DAO(基本監視)
            // 通常時、激甚時とも同じDAO
            SelectDispMonitorAreaSpareTermInfoBasicDAO areaInfoDao =
                new SelectDispMonitorAreaSpareTermInfoBasicDAO(resMessage.getPersonalUserId(), resMessage);

            //結果一覧取得
            result = areaInfoDao.select(conn, resMessage).iterator();

            while (result.hasNext()) {
                workDetail.add(result.next());
            }
        }
        return workDetail;
    }

    /**
     * <p>[概 要] 異常端末一覧データを取得します。</p>
     * <p>[詳 細] ユーザ区分、端末管理ID(画面間パラメータ or 端末共通情報)をキーに端末管理Enから取得します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param    conn         コネクション
     * @param    resMessage   ビジネスオブジェクト
     * @return   異常端末一覧コレクション
     * @throws   SQLException データベースアクセスエラーが発生した場合
     */
    private List getAbnomalTermInfo (DBConnection conn, DispMonitorAreaSpareTermBO resMessage) throws SQLException {

        //異常端末一覧のDAOの呼び出し
        SelectDispMonitorAreaSpareTermTrblTermListInfoDAO abnomalList =
            new SelectDispMonitorAreaSpareTermTrblTermListInfoDAO(resMessage.getPersonalUserId());

        // 戻り値用のListオブジェクト
        List workDetail = new ArrayList();
        // DAO戻り値用のIteratorオブジェクト
        Iterator result = null;
        //結果一覧取得
        result = abnomalList.select(conn, resMessage).iterator();

        while (result.hasNext()) {
            workDetail.add(result.next());
        }

        return workDetail;

    }

    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return   実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0158MA 対応により削除。</p>
     * @param bo 共有オブジェクト格納オブジェクト
     */
//    private void writeFatalLog(DispMonitorAreaSpareTermBO bo) {
//        FatalErrorLogHelper logHelper = new FatalErrorLogHelper();
//        logHelper.setExecutorName(FUNCTION_NAME);
//        logHelper.setUserId(bo.getPersonalUserId());
//        logHelper.setMessageId(bo.getDialogMessageId());
//        logHelper.writeLog();
//    }
}

/*
 * $Log: DispMonitorAreaSpareTermInitBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */