package jp.co.ntt_f.ops.monitoring.bizcomponent.support.supportalarmanalyze.supportalarmanalyze;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
//CW32-0379SI 追加開始
import java.util.ArrayList;
//CW32-0379SI 追加終了

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
// CW32-0379SI 変更開始
// import jp.co.ntt_f.ops.common.constants.GyoukakuFlgConstants;
// import jp.co.ntt_f.ops.common.constants.JohoKbnCdConstants;
import jp.co.ntt_f.ops.message.cs.common.AlarmDetailBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmpublishing.changemonitoralarm.SelectSotiDAO;
// CW32-0379SI 変更終了
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 対応登録情報設定処理のビジネスクラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/06/05 CWK2-0030PT2 新規作成。
 *            2006/08/04 CWK2-0028MA 対応。
 *            2008/03/22 CW32-0379SI バグ修正。</p>
 * <p>Copyright(c) 2006,2008 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/05 内海 淳 初版
 * @author 2006/08/04 藤本 勇人 CWK2-0028MA 対応
 * @author 2008/03/22 井堀 亮佑 CW32-0379SI バグ修正
 */
public class SupportEntryInfoSetupBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: SupportEntryInfoSetupBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名を格納し、返却します。
     */
    private static final String FUNCTION_NAME = "対応登録情報設定処理のビジネスクラス";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL =
        DBUtil.createSelHintComment("SupportEntryInfoSetupBC");

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(SupportEntryInfoSetupBC.class);

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     */
    public SupportEntryInfoSetupBC(BusinessComponentContext componentContext) {
        super(componentContext);
    }

    /**
     * <p>[概 要] 対応登録情報設定処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext リクエストオブジェクト
     * @throws BusinessComponentException コンポーネント実行例外
     * @throws EscapeBusinessComponentException コンポーネント実行例外
     */
    protected void doMain(BusinessComponentContext componentContext)
            throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("SupportEntryInfoSetupBC:START");
        }

        SupportEntryInfoBO reqBo = (SupportEntryInfoBO)componentContext.get(SupportEntryInfoBO.REQUEST_MESSAGE_KEY);
        // データコネクション
        DBConnection conn = (DBConnection) componentContext.get(DB_CONNECTION_KEY);

        try {
            if (reqBo.getEigyoRid() != NullValueConstants.LONG_NULL) {
                // 県域情報の設定を行う。
                getEigyoInfo(conn, reqBo);
            }

            if (reqBo.getScRid() != NullValueConstants.LONG_NULL) {
                // サービスセンタ情報の設定を行う。
                getScInfo(conn, reqBo);
            }

            if (reqBo.getBillRid() != NullValueConstants.LONG_NULL) {
                // ビル情報の設定を行う。
                setBillInfo(conn, reqBo);
                if (reqBo.getEngineFlg() != NullValueConstants.INT_NULL) {
                    setEngineInfo(conn, reqBo);
                }
            }

            if (reqBo.getKsouchiRid() != NullValueConstants.LONG_NULL) {
                // CW32-0379SI変更開始
                // // 装置情報の設定を行う。
                // setSotiInfo(conn, reqBo);

                // 装置情報取得処理を行う。
                // 対応自動配信登録機能より呼ばれた場合
                if (reqBo.getSotiId() == null) {
                    setSotiInfo(conn, reqBo);
                // 対応基本登録機能（自動発行用）より呼ばれた場合
                } else {
                    setIssueSotiInfo(conn, reqBo);
                }
                // CW32-0379SI変更終了
            }

            if (reqBo.getSisnkaiSoRid() != NullValueConstants.LONG_NULL) {
                // 資産管理会社情報（装置）の設定を行う。
                setSisnKaiSoInfo(conn, reqBo);
            }

            if (reqBo.getSisnkaiBkRid() != NullValueConstants.LONG_NULL) {
                // 資産管理会社情報（ビル）の設定を行う。
                setSisnKaiBkInfo(conn, reqBo);
            }

            if (reqBo.getSisnjgshRid() != NullValueConstants.LONG_NULL) {
                // 資産管理事業所情報の設定を行う。
                setSisnJgshInfo(conn, reqBo);
            }

        } catch (BusinessComponentException e) {
            throw e;
        } finally {
            // 結果情報を返却します。
            componentContext.put(SupportEntryInfoBO.RESPONSE_MESSAGE_KEY, reqBo);
            if (MHH.isDebug()) {
                MHH.debug("SupportEntryInfoSetupBC:END");
            }
        }
    }

    /**
     * <p>[概 要] 県域情報の取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo 登録情報
     * @throws BusinessComponentException ロジック例外
     */
    private void getEigyoInfo(DBConnection conn, SupportEntryInfoBO reqBo)
            throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("■■県域情報取得処理 START");
        }

        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        Map workRslt = null;

        try {
            selClause.clear();
            where.clear();
            // 項目
            selClause.setDistinct(true);

            selClause.column("A_EIGYO_NM");

            // 検索条件
            where.longColumn("A_EIGYO_RID").equal(reqBo.getEigyoRid());
            // 処理実行
            Iterator it =
                SimpleSQLExecuter.select(conn, "E_EIGYO", selClause, where, hintClauseSel).iterator();

            while (it.hasNext()) {
                // 検索結果レコードをMAPに格納
                workRslt = (HashMap)it.next();
                reqBo.setEigyoNm(workRslt.get("A_EIGYO_NM").toString());
            }
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("□□県域情報取得処理異常");
            }
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("■■県域情報取得処理 END");
        }

    }

    /**
     * <p>[概 要] サービスセンタ情報の取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo 登録情報
     * @throws BusinessComponentException ロジック例外
     */
    private void getScInfo(DBConnection conn, SupportEntryInfoBO reqBo)
            throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("■■サービスセンタ情報取得処理 START");
        }

        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        Map workRslt = null;

        try {
            selClause.clear();
            where.clear();
            // 項目
            selClause.setDistinct(true);

            selClause.column("A_SC_NM");

            // 検索条件
            where.longColumn("A_SC_RID").equal(reqBo.getScRid());
            // 処理実行
            Iterator it =
                SimpleSQLExecuter.select(conn, "E_SC", selClause, where, hintClauseSel).iterator();

            while (it.hasNext()) {
                // 検索結果レコードをMAPに格納
                workRslt = (HashMap)it.next();
                reqBo.setScNm(workRslt.get("A_SC_NM").toString());
            }
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("□□サービスセンタ情報取得処理異常");
            }
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("■■サービスセンタ情報取得処理 END");
        }

    }

    /**
     * <p>[概 要] ビル情報の取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo 登録情報
     * @throws BusinessComponentException ロジック例外
     */
    private void setBillInfo(DBConnection conn, SupportEntryInfoBO reqBo)
            throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("■■ビル情報取得処理 START");
        }

        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        Map workRslt = null;

        try {
            selClause.clear();
            where.clear();
            // 項目
            selClause.setDistinct(true);

            selClause.column("A_BILL_NM");
            selClause.column("A_TOKUTEI_ON_FLG");
            selClause.column("A_ENGINE_FLG");

            // 検索条件
            where.longColumn("A_BILL_RID").equal(reqBo.getBillRid());
            // 処理実行
            Iterator it =
                SimpleSQLExecuter.select(conn, "E_KIKIBILL", selClause, where, hintClauseSel).iterator();

            while (it.hasNext()) {
                // 検索結果レコードをMAPに格納
                workRslt = (HashMap)it.next();
                reqBo.setBillNm(workRslt.get("A_BILL_NM").toString());
                if (workRslt.get("A_TOKUTEI_ON_FLG") == null) {
                    reqBo.setTokuteiFlg(NullValueConstants.INT_NULL);
                } else {
                    reqBo.setTokuteiFlg(Integer.parseInt(workRslt.get("A_TOKUTEI_ON_FLG").toString()));
                }
                if (workRslt.get("A_ENGINE_FLG") == null) {
                    reqBo.setEngineFlg(NullValueConstants.INT_NULL);
                } else {
                    reqBo.setEngineFlg(Integer.parseInt(workRslt.get("A_ENGINE_FLG").toString()));
                }
            }
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("□□ビル情報取得処理異常");
            }
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("■■ビル情報取得処理 END");
        }
    }

    /**
     * <p>[概 要] 装置情報の取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo 登録情報
     * @throws BusinessComponentException ロジック例外
     */
    private void setSotiInfo(DBConnection conn, SupportEntryInfoBO reqBo)
            throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("■■装置情報取得処理 START");
        }

        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        Map workRslt = null;

        try {
            selClause.clear();
            where.clear();
            // 項目
            selClause.setDistinct(true);

            selClause.column("A_SOT_NM1");
            selClause.column("A_SOT_NM2");
            selClause.column("A_GOKI");

            // 検索条件
            where.longColumn("A_KSOUCHI_RID").equal(reqBo.getKsouchiRid());
            // 処理実行
            Iterator it =
                SimpleSQLExecuter.select(conn, "E_SOTI", selClause, where, hintClauseSel).iterator();

            while (it.hasNext()) {
                // 検索結果レコードをMAPに格納
                workRslt = (HashMap)it.next();
                reqBo.setTaiouSotNm(workRslt.get("A_SOT_NM1").toString());
                if (workRslt.get("A_SOT_NM2") == null) {
                    reqBo.setSotNm2(null);
                } else {
                    reqBo.setSotNm2(workRslt.get("A_SOT_NM2").toString());
                }
                reqBo.setGoki(Integer.parseInt(workRslt.get("A_GOKI").toString()));
            }
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("□□装置情報取得処理異常");
            }
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("■■装置情報取得処理 END");
        }
    }

    /**
     * <p>[概 要] 装置情報取得処理を行います。</p>
     * <p>[詳 細] 対応基本登録機能（自動発行用）の時に呼ばれます。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2008/3/22 CW32-0379SI 対応により追加。</p>
     * @param conn DBコネクション
     * @param reqBo 登録情報
     * @throws BusinessComponentException ロジック例外
     */
    private void setIssueSotiInfo(DBConnection conn, SupportEntryInfoBO reqBo)
            throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("■■対応基本登録機能（自動発行用）　装置情報取得処理 START");
        }

        try {
            AlarmDetailBO param = new AlarmDetailBO();
            param.setSotiId(reqBo.getSotiId());
            param.setKeihousbtCd(reqBo.getKeihousbtCd());
            param.setKeihoSibtCd(reqBo.getKeihoSibtCd());
            param.setKeihoSistCd(reqBo.getKeihoSistCd());

            // 監視側の警報変換個別警報検索を実行する。
            SelectSotiDAO alarmDetail = new SelectSotiDAO();
            ArrayList result = (ArrayList)alarmDetail.select(conn, param);
            if (!result.isEmpty()) {
                AlarmDetailBO sotiNameBo = (AlarmDetailBO)result.get(0);
                reqBo.setTaiouSotNm(sotiNameBo.getSotNm1());
                reqBo.setSotNm2(sotiNameBo.getSotNm2());
                reqBo.setGoki(sotiNameBo.getGoki());
            }
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("□□対応基本登録機能（自動発行用）　装置情報取得処理異常");
            }
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("■■対応基本登録機能（自動発行用）　装置情報取得処理 END");
        }
    }

    /**
     * <p>[概 要] 資産管理会社情報の取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo 登録情報
     * @throws BusinessComponentException ロジック例外
     */
    private void setSisnKaiSoInfo(DBConnection conn, SupportEntryInfoBO reqBo)
            throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("■■資産管理会社情報（装置）取得処理 START");
        }

        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        Map workRslt = null;

        try {
            selClause.clear();
            where.clear();
            // 項目
            selClause.setDistinct(true);

            selClause.column("A_SISNKAI_NM");
            selClause.column("A_GYK_FLG");

            // 検索条件
            where.longColumn("A_SISNKAI_RID").equal(reqBo.getSisnkaiSoRid());
            // 処理実行
            Iterator it =
                SimpleSQLExecuter.select(conn, "E_SISNKAI", selClause, where, hintClauseSel).iterator();

            while (it.hasNext()) {
                // 検索結果レコードをMAPに格納
                workRslt = (HashMap)it.next();
                reqBo.setSisnkaiTaNm(workRslt.get("A_SISNKAI_NM").toString());
                // CWK2-0028MA 修正開始
                //if (Integer.parseInt(workRslt.get("A_GYK_FLG").toString())
                //        == GyoukakuFlgConstants.FLAG_ON) {
                //    reqBo.setJohoKbnCd(JohoKbnCdConstants.EXBIZ_MONITOR_ON);
                //} else if (Integer.parseInt(workRslt.get("A_GYK_FLG").toString())
                //        == GyoukakuFlgConstants.FLAG_OFF) {
                //    reqBo.setJohoKbnCd(JohoKbnCdConstants.BL_MONITOR_ON);
                //}
                if (workRslt.get("A_GYK_FLG") != null) {
                    reqBo.setGyoukakuFlgSoti(Integer.parseInt(workRslt.get("A_GYK_FLG").toString()));
                }
                // CWK2-0028MA 修正終了
            }
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("□□資産管理会社情報（装置）取得処理異常");
            }
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("■■資産管理会社情報（装置）取得処理 END");
        }
    }

    /**
     * <p>[概 要] 資産管理会社情報（ビル）の取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo 登録情報
     * @throws BusinessComponentException ロジック例外
     */
    private void setSisnKaiBkInfo(DBConnection conn, SupportEntryInfoBO reqBo)
            throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("■■資産管理会社情報（ビル）取得処理 START");
        }

        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        Map workRslt = null;

        try {
            selClause.clear();
            where.clear();
            // 項目
            selClause.setDistinct(true);

            selClause.column("A_SISNKAI_NM");
            // CWK2-0028MA 追加開始
            selClause.column("A_GYK_FLG");
            // CWK2-0028MA 追加終了

            // 検索条件
            where.longColumn("A_SISNKAI_RID").equal(reqBo.getSisnkaiBkRid());
            // 処理実行
            Iterator it =
                SimpleSQLExecuter.select(conn, "E_SISNKAI", selClause, where, hintClauseSel).iterator();

            while (it.hasNext()) {
                // 検索結果レコードをMAPに格納
                workRslt = (HashMap)it.next();
                reqBo.setSisnkaiBkNm(workRslt.get("A_SISNKAI_NM").toString());
                // CWK2-0028MA 追加開始
                if (workRslt.get("A_GYK_FLG") != null) {
                    reqBo.setGyoukakuFlgBill(Integer.parseInt(workRslt.get("A_GYK_FLG").toString()));
                }
                // CWK2-0028MA 追加終了
            }
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("□□資産管理会社情報（ビル）取得処理異常");
            }
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("■■資産管理会社情報（ビル）取得処理 END");
        }
    }

    /**
     * <p>[概 要] 資産管理事業所情報の取得処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo 登録情報
     * @throws BusinessComponentException ロジック例外
     */
    private void setSisnJgshInfo(DBConnection conn, SupportEntryInfoBO reqBo)
            throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("■■資産管理事業所情報取得処理 START");
        }

        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        Map workRslt = null;

        try {
            selClause.clear();
            where.clear();
            // 項目
            selClause.setDistinct(true);

            selClause.column("A_SISNJGSH_NM");

            // 検索条件
            where.longColumn("A_SISNJGSH_RID").equal(reqBo.getSisnjgshRid());
            // 処理実行
            Iterator it =
                SimpleSQLExecuter.select(conn, "E_SISNJGSH", selClause, where, hintClauseSel).iterator();

            while (it.hasNext()) {
                // 検索結果レコードをMAPに格納
                workRslt = (HashMap)it.next();
                reqBo.setSisnjgshNm(workRslt.get("A_SISNJGSH_NM").toString());
            }
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("□□資産管理事業所情報取得処理異常");
            }
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("■■資産管理事業所情報取得処理 END");
        }

    }

    /**
     * <p>[概 要] エンジンの取得処理を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param reqBo 登録情報
     * @throws BusinessComponentException ロジック例外
     */
    private void setEngineInfo(DBConnection conn, SupportEntryInfoBO reqBo)
            throws BusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("■■エンジン情報取得処理 START");
        }

        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        HintClause hintClauseSel = new HintClause();
        hintClauseSel.setComment(HINT_SEL);
        Map workRslt = null;

        try {
            selClause.clear();
            where.clear();
            // 項目
            selClause.setDistinct(true);

            selClause.column("A_ENGINE_NM");

            // 検索条件
            where.longColumn("A_ENGINE_FLG").equal(reqBo.getEngineFlg());
            // 処理実行
            Iterator it =
                SimpleSQLExecuter.select(conn, "E_ENGINE", selClause, where, hintClauseSel).iterator();

            while (it.hasNext()) {
                // 検索結果レコードをMAPに格納
                workRslt = (HashMap)it.next();
                reqBo.setEngineNm("ENG" + (String)workRslt.get("A_ENGINE_NM"));
            }
        } catch (SQLException e) {
            if (MHH.isDebug()) {
                MHH.debug("□□エンジン情報取得処理異常");
            }
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);
        }

        if (MHH.isDebug()) {
            MHH.debug("■■エンジン情報取得処理 END");
        }

    }

    /**
     * <p>[概 要] 実行機能名を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {
        return FUNCTION_NAME;
    }
}

/*
 * $Log: SupportEntryInfoSetupBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
