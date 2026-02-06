package jp.co.ntt_f.ops.publishing.bizcomponent.termmanage.alarmpublishing.termconnect;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Arrays;

import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
// III-V1-5-1 削除行
//import jp.co.ntt_f.ops.base.util.db.DataSourceControllerProxy;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CWK2-0168MA 追加行
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.LockTermBO;
import jp.co.ntt_f.ops.common.bizcomponent.updatepublishinginfo.TerminalBO;
import jp.co.ntt_f.ops.common.constants.TermPosCdConstants;
import jp.co.ntt_f.ops.common.constants.KansiFlagConstants;
import jp.co.ntt_f.ops.common.constants.InitLoadKbnCdConstants;
import jp.co.ntt_f.ops.publishing.common.constants.PublishingConstants;
import jp.co.ntt_f.ops.publishing.common.services.util.PublishingUtil;
import jp.co.ntt_f.ops.message.cs.termmanage.alarmpublishing.publishingconnect.PublishingConnectReqBO;

/**
 * <p>[概 要] 災対、情報表示、お客様監視端末接続処理のコンポーネントクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッド互換 - このクラスのインスタンスを安全に並行して
 *            使用するためには外部での同期が必要になります。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1, WebLogic 12.2.1, Oracle JDBC Driver 12.1.0.2.0</p>
 * <p>[履 歴] 2006/02/27 CWK2-0136SI3 対応。<br>
 *            2006/09/07 CWK2-0168MA 対応。<br>
 *            2007/06/18 故障管理ID:0000356 対応。<br>
 *            2017/11/01 III-V1-5-1 変更。<br>
 *            2018/05/22 CWIII-0906 修正。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.11 $</p>
 * @author 戸谷 孝太郎
 * @author 2006/2/27 大藪 有理 CWK2-0136SI3 バグ修正
 * @author 2006/9/7 西田 淳 CWK2-0168MA 機能改善
 * @author 2007/6/18 山田 直樹 故障管理ID:0000356 対応
 * @author 2017/１1/01 田頭 翼 III-V1-5-1 変更
 * @author 2018/05/22 陳 ろ CWIII-0906 修正
 * @see AbstractTermConnectBC
 */
public final class TermConnectWholeCountryBC extends AbstractTermConnectBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: TermConnectWholeCountryBC.java,v 1.11 2017/06/28 08:41:38 t.tagashira Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "災対、情報表示、お客様監視端末接続処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(TermConnectWholeCountryBC.class);

    /**
     * コネクションです。
     */
    //CWK2-0136SI3 修正開始
    //private DBConnection conn;
    private DBConnection conn = null;
    //CWK2-0136SI3 修正終了

    /**
     * 逆OPCアクセス有無（全国端末以外）フラグです。
     */
    private boolean reverseAccessFlg = false;

    //CWK2-0136SI3 修正開始
    /**
     * 逆OPCアクセス有無フラグです。
     */
    boolean reverseAccessSuccessFlg = false;
    //CWK2-0136SI3 修正終了

    /**
     * プログラム名です。
     */
    private static final String PGNAME = "TermConnectWholeCountryBC";

    /**
     * ヒント句 (DELETE) です。
     */
    private static final String HINT_DEL =
            DBUtil.createDelHintComment(PGNAME);

    /**
     * 最新端末情報が存在しないことを示します。
     */
    private static final int LATEST_TERM_INFO_NO = 0;

    /**
     * 最新端末情報を接続OPCが保持することを示します。
     */
    private static final int LATEST_TERM_INFO_NORMAL = 1;

    /**
     * 最新端末情報を逆OPCが保持することを示します。
     */
    private static final int LATEST_TERM_INFO_REVERSE = 2;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public TermConnectWholeCountryBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 災対、情報表示、お客様監視端末接続処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("Start " + this.getClass().getName());
        }

        // コネクションの取得
        conn = (DBConnection)context.get(DB_CONNECTION_KEY);

        // 電文を解析
        PublishingConnectReqBO reqMessage = (PublishingConnectReqBO)context.get(ICsMessage.REQUEST_MESSAGE_KEY);


        // 東西の端末情報を取得
        SelectTermEastWestBC selTermEastWest = new SelectTermEastWestBC(context);
        selTermEastWest.action();

        HashMap termInfoMap = null;
        termInfoMap = (HashMap)context.get(SelectTermEastWestBC.EASTWEST_TERM_INFO);

        TerminalBO termInfoNormal = (TerminalBO)termInfoMap.get(SelectTermEastWestBC.NORMAL_OPC);
        TerminalBO termInfoReverse = (TerminalBO)termInfoMap.get(SelectTermEastWestBC.REVERSE_OPC);
        boolean reverseDbErrorFlg
// CWK2-0168MA 修正行
//                = ((Boolean)context.get(TermConnectLockTermBC.REVERSE_DB_ERROR_FLG)).booleanValue();
                = ((LockTermBO)context.get(LockTermBO.LOCK_INFO)).getDbLinkErrorFlg();

        //CWK2-0136SI3 修正開始
        //boolean reverseAccessSuccessFlg = false;
        //CWK2-0136SI3 修正終了

        // 激甚運用中でなく、且つ
        // 逆OPCへのDBアクセスが正常に行える場合
        if (!PublishingUtil.isSvreOpretion()
                && !reverseDbErrorFlg) {
            reverseAccessSuccessFlg = true;
        }

        // 全国端末で、
        // 激甚運用中でなく、且つ
        // 逆OPCへのDBアクセスが正常に行える場合
        // III-V1-5-1 修正行
        //if (!reqMessage.getWholeCountryFlg()
        if (reqMessage.getWholeCountryFlg()
                && reverseAccessSuccessFlg) {
            reverseAccessFlg = true;
            context.put(REVERSE_ACCESS_FLG, new Boolean(true));
        } else {
            reverseAccessFlg = false;
        }


        // 最新端末情報を保持するOPCを取得
        int latestOpc = getLatestOpc(termInfoNormal, termInfoReverse);

        // 最新の端末情報を取得
        TerminalBO latestTermInfo = null;

        // 東西に端末情報が登録されていない場合
        if (latestOpc == LATEST_TERM_INFO_NO) {
            // 端末を登録
            insertTermEastWest(reqMessage);

            // CWIII-0906 追加開始
            // ユーザに基本監視区域を再登録(逆OPC)
            if (reverseAccessFlg) {
                reqMessage.setTermId(PublishingUtil
                        .getZeroFillIpaddress(reqMessage.getSenderIpAddress()));
                reqMessage.setReverseOpcAccessFlg(true);
                PublishingUtil.remakeUser(reqMessage, conn);
            }
            // CWIII-0906 追加終了

            return;

        // 最新端末情報を接続OPCが保持する場合
        } else if (latestOpc == LATEST_TERM_INFO_NORMAL) {
            latestTermInfo = termInfoNormal;
            latestTermInfo.setReverseOpcAccessFlg(false);

        // 最新端末情報を逆OPCが保持する場合
        } else if (latestOpc == LATEST_TERM_INFO_REVERSE) {
            dblinkFlg = new Boolean(true);

            latestTermInfo = termInfoReverse;
            latestTermInfo.setReverseOpcAccessFlg(true);
        }


        boolean userDiffFlg = false;

        // 基本監視区域、もしくはユーザIDに差異がある場合
        //CWK2-0136SI3 修正開始
        //if (!checkArea(reqMessage, termInfoNormal)
        //        || !checkUserId(reqMessage, termInfoNormal)) {
        if (!checkArea(reqMessage, latestTermInfo)
                || !checkUserId(reqMessage, latestTermInfo)) {
        //CWK2-0136SI3 修正終了
            // 接続OPCの対象設定用監視設定を削除
            latestTermInfo.setReverseOpcAccessFlg(false);
            deleteTsEntity(latestTermInfo);

            if (reverseAccessSuccessFlg) {
                // 逆側OPCの対象設定用監視設定を削除
                dblinkFlg = new Boolean(true);

                latestTermInfo.setReverseOpcAccessFlg(true);
                deleteTsEntity(latestTermInfo);
            }

            userDiffFlg = true;
        }


        // 登録する端末情報を設定
        editTermInfo(reqMessage, latestTermInfo, userDiffFlg);

        InsertTermDAO insTerm
                = new InsertTermDAO(FUNCTION_NAME, reqMessage.getPersonalUserId());
        UpdateTermDAO updTerm
                = new UpdateTermDAO(FUNCTION_NAME, reqMessage.getPersonalUserId());

        // 接続OPCの端末情報を更新
        if (termInfoNormal == null) {
            try {
                latestTermInfo.setReverseOpcAccessFlg(false);
                insTerm.insert(conn, latestTermInfo);

            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }

        } else {
            try {
                latestTermInfo.setReverseOpcAccessFlg(false);
                updTerm.update(conn, latestTermInfo);

            } catch (SQLException sqlEx) {
                throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
            }
        }

        // 全国端末の場合は、差異がある場合のみ逆OPCを更新する
        if (reverseAccessFlg
                || (reqMessage.getWholeCountryFlg() && reverseAccessSuccessFlg && userDiffFlg)) {

            dblinkFlg = new Boolean(true);

            // 逆OPCの端末情報を更新
            if (termInfoReverse == null) {
                try {
                    latestTermInfo.setReverseOpcAccessFlg(true);
                    insTerm.insert(conn, latestTermInfo);

                } catch (SQLException sqlEx) {
                    throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
                }

            } else {
                try {
                    latestTermInfo.setReverseOpcAccessFlg(true);
                    updTerm.update(conn, latestTermInfo);

                } catch (SQLException sqlEx) {
                    throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
                }
            }

            // 要求電文に端末管理IDを設定
            reqMessage.setTermId(latestTermInfo.getTermId());

            // ユーザに基本監視区域を再登録(逆OPC)
            reqMessage.setReverseOpcAccessFlg(true);
            PublishingUtil.remakeUser(reqMessage, conn);
        }

        if (MHH.isDebug()) {
            MHH.debug("End " + this.getClass().getName());
        }
    }

    /**
     * <p>[概 要] 最新の端末情報を保持するOPCを判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param termInfoNormal 接続OPCの端末情報
     * @param termInfoReverse 逆OPCの端末情報
     * @return 最新端末情報を保持するOPC
     */
    private int getLatestOpc(TerminalBO termInfoNormal, TerminalBO termInfoReverse) {

        // 東西に端末情報が登録されていない場合
        if (termInfoNormal == null && termInfoReverse == null) {
            return LATEST_TERM_INFO_NO;

        // 接続OPCに端末情報が存在しない
        } else if (termInfoNormal == null) {
            return LATEST_TERM_INFO_REVERSE;

        // 逆OPCに端末情報が存在しない
        } else if (termInfoReverse == null) {
            return LATEST_TERM_INFO_NORMAL;

        // 接続OPCの端末情報が、逆OPCの端末情報と比べて新しい、もしくは同じの場合
        } else if (termInfoNormal.getRecTimestamp().compareTo(termInfoReverse.getRecTimestamp()) >= 0) {
            return LATEST_TERM_INFO_NORMAL;

        // 逆OPCの端末情報が、逆OPCの端末情報と比べて新しい場合
        } else {
            return LATEST_TERM_INFO_REVERSE;
        }
    }
    
    /**
     * <p>[概 要] 端末管理に端末を登録します。</p>
     * <p>[詳 細] 片側監視の全国端末の場合、東西に端末を登録します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void insertTermEastWest(PublishingConnectReqBO reqMessage)
            throws BusinessComponentException {

        try {
            // 登録情報を設定
            TerminalBO termInfo = new TerminalBO();

            termInfo.setTermId(PublishingUtil.getZeroFillIpaddress(reqMessage.getSenderIpAddress()));
            termInfo.setTermNm(" ");
            termInfo.setTermSbt(reqMessage.getUserKbnCd());
            termInfo.setKtermSbt(PublishingConstants.DB_INT_NULL);
            termInfo.setIpAddress(reqMessage.getSenderIpAddress());
            termInfo.setYobiTermId(PublishingConstants.DB_STRING_NULL);
            termInfo.setYobiTermSwId(PublishingConstants.DB_INT_NULL);
            termInfo.setInitLoadKbnCd(InitLoadKbnCdConstants.ALL);
            termInfo.setKansiFlg(KansiFlagConstants.BASIC);
            termInfo.setTermPosCd(TermPosCdConstants.BASIC);
            termInfo.setUserId(reqMessage.getUserId());
            termInfo.setRecUpdateId(reqMessage.getPersonalUserId());

            InsertTermDAO insTerm
                    = new InsertTermDAO(FUNCTION_NAME, reqMessage.getPersonalUserId());

            // 接続OPCに端末登録
            termInfo.setReverseOpcAccessFlg(false);
            insTerm.insert(conn, termInfo);

            // 片側監視の全国端末の場合
            //CWK2-0136SI3 修正開始
            //if (reverseAccessFlg) {
            if (reverseAccessSuccessFlg) {
            //CWK2-0136SI3 修正終了
                dblinkFlg = new Boolean(true);

                // 逆側OPCに端末登録
                termInfo.setReverseOpcAccessFlg(true);
                insTerm.insert(conn, termInfo);
            }

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
   }

    /**
     * <p>[概 要] ユーザIDの差異有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @param termInfo 端末情報
     * @return ユーザIDに差異が無い場合はtrue、そうでない場合はfalse
     */
    private boolean checkUserId(PublishingConnectReqBO reqMessage, TerminalBO termInfo) {

        // ユーザにユーザIDが設定されていない場合
        if (termInfo.getUserId() == null) {
            return false;
        }

        // ユーザと要求電文のユーザIDの差異をチェック
        if (reqMessage.getUserId().equals(termInfo.getUserId().trim())) {
            return true;
        }

        return false;
    }

    /**
     * <p>[概 要] 基本監視区域の変更有無を判断します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @param termInfo 端末情報
     * @return 基本監視区域に差異が無い場合はtrue、そうでない場合はfalse
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private boolean checkArea(PublishingConnectReqBO reqMessage, TerminalBO termInfo)
            throws BusinessComponentException {

        // ユーザ情報を取得
        ArrayList resultAl = null;
        SelectUserDAO selUser
                = new SelectUserDAO(FUNCTION_NAME, reqMessage.getPersonalUserId());
        try {
            resultAl = (ArrayList)selUser.select(conn, termInfo);

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        // ユーザに基本監視設定が無い場合は、基本監視区域の変更有りとする
        if (resultAl.size() == 0) {
            return false;
        }

        ArrayList sitenCdAl = (ArrayList)resultAl.get(0);
        ArrayList eigyoCdAl = (ArrayList)resultAl.get(1);
        ArrayList scCdAl = (ArrayList)resultAl.get(2);

        int size = sitenCdAl.size();

        int[] sitenCdEntity = new int[size];
        int[] eigyoCdEntity = new int[size];
        int[] scCdEntity = new int[size];

        for (int i = 0; i < size; i++) {
            sitenCdEntity[i] = ((Integer)sitenCdAl.get(i)).intValue();
            eigyoCdEntity[i] = ((Integer)eigyoCdAl.get(i)).intValue();
            scCdEntity[i] = ((Integer)scCdAl.get(i)).intValue();
        }


        // 電文の基本監視区域情報を取得
        int[] sitenCdMessage = reqMessage.getSitenCd();
        int[] eigyoCdMessage = reqMessage.getEigyoCd();
        int[] scCdMessage = reqMessage.getScCd();

        // nullデータを論理nullに変換
        if (sitenCdMessage == null) {
            sitenCdMessage = new int[1];
            sitenCdMessage[0] = PublishingConstants.DB_INT_NULL;

        }
        if (eigyoCdMessage == null) {
            eigyoCdMessage = new int[1];
            eigyoCdMessage[0] = PublishingConstants.DB_INT_NULL;

        }
        if (scCdMessage == null) {
            scCdMessage = new int[1];
            scCdMessage[0] = PublishingConstants.DB_INT_NULL;
        }


        // 基本監視区域情報をソート
        Arrays.sort(sitenCdMessage);
        Arrays.sort(eigyoCdMessage);
        Arrays.sort(scCdMessage);

        Arrays.sort(sitenCdEntity);
        Arrays.sort(eigyoCdEntity);
        Arrays.sort(scCdEntity);

        // ブロック支店、県域支店、サービスセンタの差異をチェック
        if (Arrays.equals(sitenCdMessage, sitenCdEntity)
                && Arrays.equals(eigyoCdMessage, eigyoCdEntity)
                && Arrays.equals(scCdMessage, scCdEntity)) {
            return true;
        }

        return false;
    }

    /**
     * <p>[概 要] 対象設定用監視設定を削除します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param termInfo 要求電文
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     */
    private void deleteTsEntity(TerminalBO termInfo)
            throws BusinessComponentException {

        HintClause hintClause = new HintClause();
        WhereClause where = new WhereClause();
        hintClause.setComment(HINT_DEL);
        where.clear();

        try {
            String dbLinkName = "";
            if (termInfo.getReverseOpcAccessFlg()) {
                // III-V1-5-1 修正開始
                // 逆側OPCにアクセス
                //DataSourceControllerProxy dscProxy = DataSourceControllerProxy.getInstance();
                //dbLinkName = "@" + dscProxy.getEastAndWestDbLinkName();
                //dbLinkName = "@" + dscProxy.getWestDbLinkName();
                dbLinkName = "@" + conn.getDbLinkName();
                // III-V1-5-1 修正終了
            }


            where.stringColumn("A_TERM_ID").equal(termInfo.getTermId());

                // 対象設定用新設中設備監視設定スナップを削除
            // 故障管理ID:0000356 変更行
            //SimpleSQLExecuter.delete(conn, "E_TS_SIN_SET_KAN_SNAP" + dbLinkName, where, hintClause);
            SimpleSQLExecuter.delete(conn, "E_TS_SIN_SET_KAN_SNAPS22" + dbLinkName, where, hintClause);

                // 対象設定用個別区域スナップを削除
            SimpleSQLExecuter.delete(conn, "E_TS_KOAREA_SNAP" + dbLinkName, where, hintClause);


                where.intColumn("A_USERKBN_CD").equal(termInfo.getTermSbt());

                // 対象設定用確認設備資産管理会社を削除
            SimpleSQLExecuter.delete(conn, "E_TS_KAKU_SET_SISN" + dbLinkName, where, hintClause);

                // 対象設定用確認資産管理会社を削除
            SimpleSQLExecuter.delete(conn, "E_TS_KAKU_SISN" + dbLinkName, where, hintClause);

                // 対象設定用確認ビル設定を削除
            SimpleSQLExecuter.delete(conn, "E_TS_KAKU_BILL" + dbLinkName, where, hintClause);

                // 対象設定用個別確認区域を削除
            SimpleSQLExecuter.delete(conn, "E_TS_KAAREA" + dbLinkName, where, hintClause);

                // 対象設定用確認区域設定を削除
            SimpleSQLExecuter.delete(conn, "E_TS_KAKU_AREA" + dbLinkName, where, hintClause);

                // 対象設定用新設中設備監視設定を削除
            // 故障管理ID:0000356 変更行
            //SimpleSQLExecuter.delete(conn, "E_TS_SIN_SET_KAN" + dbLinkName, where, hintClause);
            SimpleSQLExecuter.delete(conn, "E_TS_SIN_SET_KANS22" + dbLinkName, where, hintClause);

                // 対象設定用監視設備資産管理会社を削除
            SimpleSQLExecuter.delete(conn, "E_TS_KAN_SET_SISN" + dbLinkName, where, hintClause);

                // 対象設定用監視資産管理会社を削除
            SimpleSQLExecuter.delete(conn, "E_TS_KAN_SISN" + dbLinkName, where, hintClause);

                // 対象設定用監視ビル設定を削除
            SimpleSQLExecuter.delete(conn, "E_TS_KAN_BILL" + dbLinkName, where, hintClause);

                // 対象設定用監視区域設定を削除
            SimpleSQLExecuter.delete(conn, "E_TS_KAN_AREA" + dbLinkName, where, hintClause);

                // 対象設定用個別区域を削除
            SimpleSQLExecuter.delete(conn, "E_TS_KOAREA" + dbLinkName, where, hintClause);

                // 監視警報種別を削除
            SimpleSQLExecuter.delete(conn, "E_KANSI_KEIHOSBT" + dbLinkName, where, hintClause);

                // 監視端子種別を削除
            SimpleSQLExecuter.delete(conn, "E_KANSI_TIKISBT" + dbLinkName, where, hintClause);
            
        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }
    }

    /**
     * <p>[概 要] 端末管理に登録する端末情報を設定します。</p>
     * <p>[詳 細] 片側監視の全国端末の場合、東西の端末管理を更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param reqMessage 要求電文
     * @param latestTermInfo 端末情報
     * @param userDiffFlg ユーザ差異フラグ
     */
    private void editTermInfo(PublishingConnectReqBO reqMessage, TerminalBO latestTermInfo, boolean userDiffFlg) {

        latestTermInfo.setYobiTermSwId(PublishingConstants.DB_INT_NULL);
        latestTermInfo.setInitLoadKbnCd(InitLoadKbnCdConstants.ALL);
        if (userDiffFlg) {
            latestTermInfo.setKansiFlg(KansiFlagConstants.BASIC);
        }
        if (latestTermInfo.getKansiFlg() == KansiFlagConstants.INDIVIDUAL) {
            latestTermInfo.setTermPosCd(TermPosCdConstants.INDIVIDUAL);
        } else {
            latestTermInfo.setTermPosCd(TermPosCdConstants.BASIC);
        }
        latestTermInfo.setUserId(reqMessage.getUserId());
        latestTermInfo.setRecUpdateId(reqMessage.getPersonalUserId());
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
 * $Log: TermConnectWholeCountryBC.java,v $
 * Revision 1.11  2017/06/28 08:41:38  t.tagashira
 * コーディング完了
 * reverseAccessFlgの設定条件変更
 *
 */
