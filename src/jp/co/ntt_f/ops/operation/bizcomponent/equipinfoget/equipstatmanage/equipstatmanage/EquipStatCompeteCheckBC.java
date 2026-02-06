package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.equipstatmanage.equipstatmanage;

import java.sql.SQLException;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.KeihouSbtCdConstants;
import jp.co.ntt_f.ops.common.constants.YoukyuSbtConstants;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;

/**
 * <p>[概 要] 設備状態管理機能共通競合チェック処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/4/13 CWK2-0097 SI4 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 広瀬 直之
 * @author 2006/4/13 藤本 薫 CWK2-0097 SI4 バグ修正
 */
final class EquipStatCompeteCheckBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatCompeteCheckBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "EquipStatCompeteCheckBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * 実行機能名（処理名）です。
     */
    private static final String FUNCTION_NAME = "設備状態管理機能";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EquipStatCompeteCheckBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] 初期処理を行います。</p>
     * <p>[詳 細] 開始ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 初期処理実行に失敗した場合
     * @throws EscapeBusinessComponentException 初期処理実行に失敗した場合
     */
    protected void init(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {
        // 処理なし
    }

    /**
     * <p>[概 要] 競合チェック共通処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 競合チェック共通に失敗した場合
     * @throws EscapeBusinessComponentException 競合チェック共通に失敗した場合
     */
    protected void doMain(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {

        DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

        EquipStatCompeteCheckBO reqBo = (EquipStatCompeteCheckBO) context.get(EquipStatCompeteCheckBO.PARAM_KEY);
        EquipStatCompeteCheckBO replyBo = new EquipStatCompeteCheckBO();

        try {
            int ret = 0;
            if (reqBo.getReqContents().equals(EquipStatCompeteCheckBO.REQCONTENTS_OPESTAT_REQ)) {
                ret = opeStatDoMain(conn, reqBo);
            } else if (reqBo.getReqContents().equals(EquipStatCompeteCheckBO.REQCONTENTS_MANUALREMOTE_REQ)) {
                ret = manualRemoteDoMain(conn, reqBo);
            } else if (reqBo.getReqContents().equals(EquipStatCompeteCheckBO.REQCONTENTS_AUTOREMOTE_REQ)) {
                ret = autoRemoteDoMain(conn, reqBo);
            } else if (reqBo.getReqContents().equals(EquipStatCompeteCheckBO.REQCONTENTS_REMOTECTRL_REQ)) {
                ret = remoteCtrlDoMain(conn, reqBo);
            }

            replyBo.setProcResult(ret);
            EquipStatManageUtil.setInformation(replyBo, this);
            context.put(EquipStatCompeteCheckBO.PARAM_KEY, replyBo);

        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 競合チェック(運転状態情報要求)です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo CompeteCheckBOオブジェクト
     * @return チェック結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int opeStatDoMain(DBConnection conn, EquipStatCompeteCheckBO reqBo) throws SQLException {

        int ret = EquipStatCompeteCheckBO.PROCRESULT_NORMAL;

        if (reqBo.getExclFlg()) {

            // ｶ DI発生中判定
            ret = judgeDiUdgen(conn, reqBo);
            if (ret != EquipStatCompeteCheckBO.PROCRESULT_NORMAL) {
                return ret;
            }

            // ｴ 手元試験中・遠隔試験中判定
            ret = judgeHandTestRemoteTest(conn, reqBo);
            if (ret != EquipStatCompeteCheckBO.PROCRESULT_NORMAL) {
                return ret;
            }

            // ｳ 自動遠隔試験中判定
            ret = judgeAutoRemoteTest(conn, reqBo);
            if (ret != EquipStatCompeteCheckBO.PROCRESULT_NORMAL) {
                return ret;
            }
        }
        return ret;
    }

    /**
     * <p>[概 要] 競合チェック(手動遠隔試験要求)です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo CompeteCheckBOオブジェクト
     * @return チェック結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int manualRemoteDoMain(DBConnection conn, EquipStatCompeteCheckBO reqBo) throws SQLException {

        int ret = EquipStatCompeteCheckBO.PROCRESULT_NORMAL;

        // ｶ DI発生中判定
        ret = judgeDiUdgen(conn, reqBo);
        if (ret != EquipStatCompeteCheckBO.PROCRESULT_NORMAL) {
            return ret;
        }

        if (reqBo.getExclFlg()) {

            // ｵ 運転状態情報採取中判定
            ret = judgeOpeStatInfoGet(conn, reqBo);
            if (ret != EquipStatCompeteCheckBO.PROCRESULT_NORMAL) {
                return ret;
            }
        }

        // ｴ 手元試験中・遠隔試験中判定
        ret = judgeHandTestRemoteTest(conn, reqBo);
        if (ret != EquipStatCompeteCheckBO.PROCRESULT_NORMAL) {
            return ret;
        }

        // ｳ 自動遠隔試験中判定
        ret = judgeAutoRemoteTest(conn, reqBo);
        if (ret != EquipStatCompeteCheckBO.PROCRESULT_NORMAL) {
            return ret;
        }

        // ｲ 遠隔制御中判定
        ret = judgeRemoteCtrl(conn, reqBo);
        if (ret != EquipStatCompeteCheckBO.PROCRESULT_NORMAL) {
            return ret;
        }

        return ret;
    }

    /**
     * <p>[概 要] 競合チェック(自動遠隔試験要求)です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo CompeteCheckBOオブジェクト
     * @return チェック結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int autoRemoteDoMain(DBConnection conn, EquipStatCompeteCheckBO reqBo) throws SQLException {

        int ret = EquipStatCompeteCheckBO.PROCRESULT_NORMAL;

        // ｶ DI発生中判定
        ret = judgeDiUdgen(conn, reqBo);
        if (ret != EquipStatCompeteCheckBO.PROCRESULT_NORMAL) {
            return ret;
        }

        if (reqBo.getExclFlg()) {

            // ｵ 運転状態情報採取中判定
            ret = judgeOpeStatInfoGet(conn, reqBo);
            if (ret != EquipStatCompeteCheckBO.PROCRESULT_NORMAL) {
                return ret;
            }
        }

        // ｴ 手元試験中・遠隔試験中判定
        ret = judgeHandTestRemoteTest(conn, reqBo);
        if (ret != EquipStatCompeteCheckBO.PROCRESULT_NORMAL) {
            return ret;
        }

        // ｲ 遠隔制御中判定
        ret = judgeRemoteCtrl(conn, reqBo);
        if (ret != EquipStatCompeteCheckBO.PROCRESULT_NORMAL) {
            return ret;
        }

        // ｱ RE試験中判定
        ret = judgeReTest(conn, reqBo);
        if (ret != EquipStatCompeteCheckBO.PROCRESULT_NORMAL) {
            return ret;
        }
        return ret;
    }

    /**
     * <p>[概 要] 競合チェック(遠隔制御要求)です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo CompeteCheckBOオブジェクト
     * @return チェック結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int remoteCtrlDoMain(DBConnection conn, EquipStatCompeteCheckBO reqBo) throws SQLException {

        int ret = EquipStatCompeteCheckBO.PROCRESULT_NORMAL;

        // ｴ 手元試験中・遠隔試験中判定
        ret = judgeHandTestRemoteTest(conn, reqBo);
        if (ret != EquipStatCompeteCheckBO.PROCRESULT_NORMAL) {
            return ret;
        }

        // ｳ 自動遠隔試験中判定
        ret = judgeAutoRemoteTest(conn, reqBo);
        if (ret != EquipStatCompeteCheckBO.PROCRESULT_NORMAL) {
            return ret;
        }

        // ｲ 遠隔制御中判定
        ret = judgeRemoteCtrl(conn, reqBo);
        if (ret != EquipStatCompeteCheckBO.PROCRESULT_NORMAL) {
            return ret;
        }

        return ret;
    }

    /**
     * <p>[概 要] ｱ RE試験中判定です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo CompeteCheckBOオブジェクト
     * @return チェック結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int judgeReTest(DBConnection conn, EquipStatCompeteCheckBO reqBo) throws SQLException {

        WhereClause where = new WhereClause();
        HintClause hint = new HintClause();
        hint.setComment(HINT_SEL);

        where.clear();
        where.stringColumn("A_XFER_ID").equal(reqBo.getXferId());
        where.intColumn("A_KEIHOUSBT_CD").equal(KeihouSbtCdConstants.RE_TESTING);
        int reCnt = SimpleSQLExecuter.selectCount(conn, "E_KEIHO", where, hint);
        if (reCnt > 0) {
            return EquipStatCompeteCheckBO.PROCRESULT_RE_TEST;
        }
        return EquipStatCompeteCheckBO.PROCRESULT_NORMAL;
    }

    /**
     * <p>[概 要] ｲ 遠隔制御中判定です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo CompeteCheckBOオブジェクト
     * @return チェック結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int judgeRemoteCtrl(DBConnection conn, EquipStatCompeteCheckBO reqBo) throws SQLException {
        EquipStatReqManageCountGetBO requestBo = new EquipStatReqManageCountGetBO();
        EquipStatReqManageCountGetDAO requestDao = new EquipStatReqManageCountGetDAO(reqBo.getUserId());

        requestBo.setSotiId(reqBo.getSotiId());
        requestBo.setYoukyuSbt(YoukyuSbtConstants.REMOTE_CONTROL);

        Iterator requestIt = requestDao.select(conn, requestBo).iterator();
        if (requestIt.hasNext()) {
            EquipStatReqManageCountGetBO row = (EquipStatReqManageCountGetBO) requestIt.next();
            if (row.getCount() > 0) {
                return EquipStatCompeteCheckBO.PROCRESULT_REMOTE_CTRL;
            }
        }
        return EquipStatCompeteCheckBO.PROCRESULT_NORMAL;
    }

    /**
     * <p>[概 要] ｳ 自動遠隔試験中判定です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo CompeteCheckBOオブジェクト
     * @return チェック結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int judgeAutoRemoteTest(DBConnection conn, EquipStatCompeteCheckBO reqBo) throws SQLException {

        EquipStatReqManageCountGetBO requestBo = new EquipStatReqManageCountGetBO();
        EquipStatReqManageCountGetDAO requestDao = new EquipStatReqManageCountGetDAO(reqBo.getUserId());

        requestBo.setSotiId(reqBo.getSotiId());
        requestBo.setYoukyuSbt(YoukyuSbtConstants.AUTOMATIC_REMOTE_TEST);

        Iterator requestIt = requestDao.select(conn, requestBo).iterator();
        if (requestIt.hasNext()) {
            EquipStatReqManageCountGetBO row = (EquipStatReqManageCountGetBO) requestIt.next();
            if (row.getCount() > 0) {
                return EquipStatCompeteCheckBO.PROCRESULT_AUTO_REMOTE_TEST;
            }
        }
        return EquipStatCompeteCheckBO.PROCRESULT_NORMAL;
    }

    /**
     * <p>[概 要] ｴ 手元試験中・遠隔試験中判定です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo CompeteCheckBOオブジェクト
     * @return チェック結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int judgeHandTestRemoteTest(DBConnection conn, EquipStatCompeteCheckBO reqBo) throws SQLException {

        // ①
        EquipStatUdgenAlarmCountGetBO alarmBo = new EquipStatUdgenAlarmCountGetBO();
        EquipStatUdgenAlarmCountGetDAO alarmDao = new EquipStatUdgenAlarmCountGetDAO(reqBo.getUserId());

        alarmBo.setSotiId(reqBo.getSotiId());
        alarmBo.setKeihoSibtCd(KeihoSibtCdConstants.CHANGE_GROUND);
        alarmBo.setKeihousbtCd(KeihouSbtCdConstants.DT);

        Iterator alarmIt = alarmDao.select(conn, alarmBo).iterator();
        int dtCnt = 0;
        if (alarmIt.hasNext()) {
            EquipStatUdgenAlarmCountGetBO row = (EquipStatUdgenAlarmCountGetBO) alarmIt.next();
            dtCnt = row.getCount();
        }

        // CWK2-0097 SI4 追加開始
        if (reqBo.getReqContents().equals(EquipStatCompeteCheckBO.REQCONTENTS_MANUALREMOTE_REQ)) {
            // 遠隔試験要求の場合
            if (dtCnt > 0) {
                // 手元試験中
                return EquipStatCompeteCheckBO.PROCRESULT_HAND_TEST;
            } else {
                return EquipStatCompeteCheckBO.PROCRESULT_NORMAL;
            }
        }
        // CWK2-0097 SI4 追加終了

        // ②
        EquipStatReqManageCountGetBO requestBo = new EquipStatReqManageCountGetBO();
        EquipStatReqManageCountGetDAO requestDao = new EquipStatReqManageCountGetDAO(reqBo.getUserId());

        requestBo.setSotiId(reqBo.getSotiId());
        requestBo.setYoukyuSbt(YoukyuSbtConstants.REMOTE_TEST);

        Iterator requestIt = requestDao.select(conn, requestBo).iterator();
        int remoteCnt = 0;
        if (requestIt.hasNext()) {
            EquipStatReqManageCountGetBO row = (EquipStatReqManageCountGetBO) requestIt.next();
            remoteCnt = row.getCount();
        }

        if (dtCnt > 0 && remoteCnt == 0) {
            // 手元試験中
            return EquipStatCompeteCheckBO.PROCRESULT_HAND_TEST;
        }

        if (dtCnt >= 0 && remoteCnt > 0) {
            // 遠隔試験中
            return EquipStatCompeteCheckBO.PROCRESULT_MANUAL_REMOTE_TEST;
        }

        return EquipStatCompeteCheckBO.PROCRESULT_NORMAL;
    }

    /**
     * <p>[概 要] ｵ 運転状態情報採取中判定です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo CompeteCheckBOオブジェクト
     * @return チェック結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int judgeOpeStatInfoGet(DBConnection conn, EquipStatCompeteCheckBO reqBo) throws SQLException {

        EquipStatReqManageCountGetBO requestBo = new EquipStatReqManageCountGetBO();
        EquipStatReqManageCountGetDAO requestDao = new EquipStatReqManageCountGetDAO(reqBo.getUserId());

        requestBo.setSotiId(reqBo.getSotiId());
        requestBo.setYoukyuSbt(YoukyuSbtConstants.OPE_STATE_INFO_COLLECT);

        Iterator requestIt = requestDao.select(conn, requestBo).iterator();
        if (requestIt.hasNext()) {
            EquipStatReqManageCountGetBO row = (EquipStatReqManageCountGetBO) requestIt.next();
            if (row.getCount() > 0) {
                return EquipStatCompeteCheckBO.PROCRESULT_OPE_STAT_INFO_GET;
            }
        }
        return EquipStatCompeteCheckBO.PROCRESULT_NORMAL;
    }

    /**
     * <p>[概 要] ｶ DI発生中判定です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBConnectionオブジェクト
     * @param reqBo CompeteCheckBOオブジェクト
     * @return チェック結果
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private int judgeDiUdgen(DBConnection conn, EquipStatCompeteCheckBO reqBo) throws SQLException {

        EquipStatUdgenAlarmCountGetBO alarmBo = new EquipStatUdgenAlarmCountGetBO();
        EquipStatUdgenAlarmCountGetDAO alarmDao = new EquipStatUdgenAlarmCountGetDAO(reqBo.getUserId());

        alarmBo.setSotiId(reqBo.getSotiId());
        alarmBo.setKeihoSibtCd(KeihoSibtCdConstants.CHANGE_GROUND);
        alarmBo.setKeihousbtCd(KeihouSbtCdConstants.DI);

        Iterator alarmIt = alarmDao.select(conn, alarmBo).iterator();
        if (alarmIt.hasNext()) {
            EquipStatUdgenAlarmCountGetBO row = (EquipStatUdgenAlarmCountGetBO) alarmIt.next();
            if (row.getCount() > 0) {
                return EquipStatCompeteCheckBO.PROCRESULT_DI_UDGEN;
            }
        }
        return EquipStatCompeteCheckBO.PROCRESULT_NORMAL;
    }

    /**
     * <p>[概 要] 終了処理を行います。</p>
     * <p>[詳 細] 終了ログを出力します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 終了処理の実行に失敗した場合
     * @throws EscapeBusinessComponentException 終了処理の実行に失敗した場合
     */
    protected void fin(BusinessComponentContext context) throws BusinessComponentException,
                    EscapeBusinessComponentException {
        // 処理なし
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
 * $Log: EquipStatCompeteCheckBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
