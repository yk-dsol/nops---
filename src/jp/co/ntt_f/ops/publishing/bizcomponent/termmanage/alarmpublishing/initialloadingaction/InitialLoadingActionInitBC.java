package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.initialloadingaction;

import java.sql.SQLException;
import java.util.ArrayList;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.IUpdateDataAccessObject;
import jp.co.ntt_f.ops.base.util.db.ISelectDataAccessObject;
//CWK2-0051FC2 修正開始
//import jp.co.ntt_f.ops.base.util.log.ErrorLogHelper;
import jp.co.ntt_f.ops.base.util.log.InformationLogHelper;
//CWK2-0051FC2 修正終了
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.InitLoadKbnCdConstants;
//CWK2-0051FC2 追加行
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
// CWK2-0046SP 追加行
import jp.co.ntt_f.ops.common.constants.UserDivCdConstants;
import jp.co.ntt_f.ops.publishing.common.services.station.AlarmPublisherManager;
import jp.co.ntt_f.ops.publishing.common.services.station.InitialLoadingManager;
// CWK2-0046SP 追加行
import jp.co.ntt_f.ops.publishing.common.constants.PublishingConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingFunctionIdConstants;
import jp.co.ntt_f.ops.publishing.common.services.db.SelectTermDAO;
import jp.co.ntt_f.ops.publishing.bizcomponent.base.AbstractPublishingBC;
// CWK2-0046SP 追加行
import jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termconnect.SelectUserDAO;

/**
 * <p>[概 要] 初期ロード初期処理のコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J, Oracle JDBC Driver 10.1.0</p>
 * <p>[履 歴] 2006/02/27 CWK2-0136SI3 対応。
 *            2006/04/06 CWK2-0046SP 対応。
 *            2006/8/7   CWK2-0051FC2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 大藪 有理
 * @author 2006/2/27 大藪 有理 CWK2-0136SI3 バグ修正
 * @author 2006/4/6 西田 淳 CWK2-0046SP 性能改善
 * @author 2006/8/7 上間 祐芳 CWK2-0051FC2 メッセージ種別修正
 * @see AbstractPublishingBC
 */
public final class InitialLoadingActionInitBC extends AbstractPublishingBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: InitialLoadingActionInitBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(InitialLoadingActionInitBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "初期ロード初期処理";

    /**
     * DBコネクションです。
     */
    private final DBConnection conn;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public InitialLoadingActionInitBC(BusinessComponentContext context) {
        super(context);
        conn = (DBConnection)context.get(DB_CONNECTION_KEY);
    }

    /**
     * <p>[概 要] 初期ロード実行初期処理を実行します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 開始<<<<<<<<");
        }

        // 初期ロード情報を取得
        InitialLoadingBO initLoadInfo = (InitialLoadingBO)context.get(InitialLoadingManager.LOAD_BO);

        if (MHH.isDebug()) {
            MHH.debug("入力情報                  = " + initLoadInfo.toString());
        }

        // 端末管理IDを取得
        String termId = initLoadInfo.getTermId();

        // ユーザ区分CDを取得
        AlarmPublisherManager publisherManager = AlarmPublisherManager.getInstance();
        int userkbnCd = publisherManager.getUserkbnCd(termId);

        //CWK2-0051FC2 追加開始
        if (userkbnCd == NullValueConstants.INT_NULL) {
            if (MHH.isDebug()) {
                MHH.debug("初期ロード実行初期処理時、ユーザ区分CD取得失敗");
            }
            writeInformationLog("LB03001", new String[]{termId});
            throw new EscapeBusinessComponentException();
        }
        //CWK2-0051FC2 追加終了

        if (MHH.isDebug()) {
            MHH.debug("端末配信管理機能／ユーザ区分CD = " + userkbnCd);
        }

        // 初期ロード対象の端末情報を取得
        ArrayList resultAl = null;

        TerminalBO param = new TerminalBO();
        param.setTermId(termId);
        param.setTermSbt(userkbnCd);

        ISelectDataAccessObject selTerm = new SelectTermDAO(FUNCTION_NAME, null);
        try {
            resultAl = (ArrayList)selTerm.select(conn, param);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        TerminalBO termInfo = null;
        if (resultAl.size() > 0) {
            termInfo = (TerminalBO)resultAl.get(0);

        } else {
            //CWK2-0051FC2 修正開始
//            writeErrorLog("LB03001", new String[]{termId});
            if (MHH.isDebug()) {
                MHH.debug("初期ロード対象の端末情報取得失敗");
            }
            writeInformationLog("LB03001", new String[]{termId});
            //CWK2-0051FC2 修正終了
            throw new EscapeBusinessComponentException();
        }

        // 初期ロード情報に端末情報を設定
        initLoadInfo.setUserkbnCd(termInfo.getTermSbt());
        initLoadInfo.setKtermSbt(termInfo.getKtermSbt());
        initLoadInfo.setKansiFlg(termInfo.getKansiFlg());
        initLoadInfo.setInitLoadKbnCd(termInfo.getInitLoadKbnCd());
// CWK2-00046SP 追加開始
        initLoadInfo.setKansiFlg(termInfo.getKansiFlg());

        // 災対、情報、お客様監視の場合、ユーザ検索し、全国ロードフラグを設定
        if (initLoadInfo.getUserkbnCd() == UserDivCdConstants.RESCUE_TERMINAL_USER
                || initLoadInfo.getUserkbnCd() == UserDivCdConstants.INFO_TERMINAL_USER
                || initLoadInfo.getUserkbnCd() == UserDivCdConstants.CUSTOMER_MONITORING_TERMINAL_USER) {
            ArrayList reultUser = null;
            ISelectDataAccessObject selUser = new SelectUserDAO(FUNCTION_NAME, null);
            try {
                reultUser = (ArrayList)selUser.select(conn, param);
            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }
            if (reultUser.size() > 0) {
                ArrayList sitenCdList = (ArrayList)reultUser.get(0);
                if (sitenCdList.size() > 0) {
                    Integer firstSitenCd = (Integer)sitenCdList.get(0);
                    if (MHH.isDebug()) {
                        MHH.debug("ブロック支店ＣＤ：" + firstSitenCd);
                    }
                    initLoadInfo.setAllLoadFlg(firstSitenCd.intValue() == PublishingConstants.DB_INT_NULL);
                }
            }
        }
// CWK2-00046SP 追加終了

        // 編集後の初期ロード情報をコンテキストに設定
        context.put(InitialLoadingManager.LOAD_BO, initLoadInfo);

        if (MHH.isDebug()) {
            MHH.debug("入力情報（端末管理検索後）= " + initLoadInfo.toString());
        }


        // 初期ロード区分CDを更新
        //CWK2-0136SI3 修正開始
        //updateInitLoadKbnCd(initLoadInfo);
        if (!initLoadInfo.isRestLoadRank()) {
            updateInitLoadKbnCd(initLoadInfo);
        }
        //CWK2-0136SI3 修正終了

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + " 終了>>>>>>>>");
        }
    }

    /**
     * <p>[概 要] 初期ロード区分CDを更新します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param initLoadInfo 初期ロード情報
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void updateInitLoadKbnCd(InitialLoadingBO initLoadInfo)
            throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("<<初期ロード区分CD更新処理>> " + initLoadInfo.getTermId());
        }

        TerminalBO termInfo = new TerminalBO();

        termInfo.setTermId(initLoadInfo.getTermId());
        termInfo.setTermSbt(initLoadInfo.getUserkbnCd());
        termInfo.setInitLoadKbnCd(InitLoadKbnCdConstants.DIFFERENCE);
        termInfo.setRecUpdateId(PublishingFunctionIdConstants.LOADER_ACTION);

        IUpdateDataAccessObject updInitLoadKbnCd = new UpdateInitLoadKbnCdDAO(null);
        try {
            updInitLoadKbnCd.update(conn, termInfo);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 異常ログを出力します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param messageId エラーメッセージID
     * @param strList 置換文字列
     */
     //CWK2-0051FC2 修正開始
//    private void writeErrorLog(String messageId, String[] strList) {
     private void writeInformationLog(String messageId, String[] strList) {
     //CWK2-0051FC2 修正終了

        //CWK2-0051FC2 修正開始
//        ErrorLogHelper logHelper = new ErrorLogHelper();
        InformationLogHelper logHelper = new InformationLogHelper();
        //CWK2-0051FC2 修正終了
        logHelper.setExecutorName(getFunctionName());
        logHelper.setMessageId(messageId);
        logHelper.setMessageValues(strList);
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
 * $Log: InitialLoadingActionInitBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */